#include <jni.h>
#include <exiv2/exiv2.hpp>
#include <exception>
#include <string>
#include <stdexcept>
#include <cstdio>
#include <cstdint>
#include <cstdlib>
#include <png.h>

extern "C"
JNIEXPORT jstring JNICALL
Java_com_aman_shizukutest_MetadataNative_nativeVersion(
        JNIEnv* env, jclass) {
    return env->NewStringUTF("Native bridge ready");
}

static std::string fromJString(JNIEnv* env, jstring value) {
    if (value == nullptr) {
        return "";
    }

    const char* raw = env->GetStringUTFChars(value, nullptr);
    if (raw == nullptr) {
        throw std::runtime_error("Could not read Java string");
    }

    std::string result;
    try {
        result.assign(raw);
    } catch (...) {
        env->ReleaseStringUTFChars(value, raw);
        throw;
    }

    env->ReleaseStringUTFChars(value, raw);
    return result;
}


static uint32_t readLe32(const unsigned char* p) {
    return (uint32_t)p[0] | ((uint32_t)p[1] << 8)
            | ((uint32_t)p[2] << 16) | ((uint32_t)p[3] << 24);
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_aman_shizukutest_MetadataNative_nativeEncodeRawRgbaToPng(
        JNIEnv* env, jclass, jstring rawPath, jstring pngPath,
        jint compressionLevel) {
    const char* input = env->GetStringUTFChars(rawPath, nullptr);
    if (!input) return env->NewStringUTF("PNG_ENCODE_FAILED: Input path unavailable");
    std::string inPath(input);
    env->ReleaseStringUTFChars(rawPath, input);

    const char* outputName = env->GetStringUTFChars(pngPath, nullptr);
    if (!outputName) return env->NewStringUTF("PNG_ENCODE_FAILED: Output path unavailable");
    std::string outPath(outputName);
    env->ReleaseStringUTFChars(pngPath, outputName);

    if (compressionLevel < 0 || compressionLevel > 9)
        return env->NewStringUTF("PNG_ENCODE_FAILED: Compression must be 0-9");

    FILE* in = fopen(inPath.c_str(), "rb");
    if (!in) return env->NewStringUTF("PNG_ENCODE_FAILED: Cannot open raw input");

    if (fseek(in, 0, SEEK_END) != 0) {
        fclose(in);
        return env->NewStringUTF("PNG_ENCODE_FAILED: Cannot seek raw input");
    }
    long fileSize = ftell(in);
    rewind(in);

    unsigned char header[16];
    if (fileSize < 16 || fread(header, 1, 16, in) != 16) {
        fclose(in);
        return env->NewStringUTF("PNG_ENCODE_FAILED: Invalid raw header");
    }

    uint32_t width = readLe32(header);
    uint32_t height = readLe32(header + 4);
    uint32_t format = readLe32(header + 8);
    uint64_t payloadSize = (uint64_t)width * height * 4ULL;

    if (!width || !height || width > 32768 || height > 32768
            || format != 1 || payloadSize > SIZE_MAX
            || (uint64_t)fileSize != 16ULL + payloadSize) {
        fclose(in);
        return env->NewStringUTF(
                "PNG_ENCODE_FAILED: Header, format, dimensions, or length invalid");
    }

    unsigned char* pixels = (unsigned char*)malloc((size_t)payloadSize);
    if (!pixels) {
        fclose(in);
        return env->NewStringUTF("PNG_ENCODE_FAILED: Pixel allocation failed");
    }
    if (fread(pixels, 1, (size_t)payloadSize, in) != (size_t)payloadSize) {
        free(pixels);
        fclose(in);
        return env->NewStringUTF("PNG_ENCODE_FAILED: Incomplete pixel payload");
    }
    fclose(in);

    FILE* out = fopen(outPath.c_str(), "wb");
    if (!out) {
        free(pixels);
        return env->NewStringUTF("PNG_ENCODE_FAILED: Cannot open PNG output");
    }

    png_structp png = png_create_write_struct(
            PNG_LIBPNG_VER_STRING, nullptr, nullptr, nullptr);
    if (!png) {
        free(pixels);
        fclose(out);
        remove(outPath.c_str());
        return env->NewStringUTF("PNG_ENCODE_FAILED: libpng init failed");
    }

    png_infop info = png_create_info_struct(png);
    if (!info) {
        png_destroy_write_struct(&png, nullptr);
        free(pixels);
        fclose(out);
        remove(outPath.c_str());
        return env->NewStringUTF("PNG_ENCODE_FAILED: libpng info init failed");
    }

    if (setjmp(png_jmpbuf(png))) {
        png_destroy_write_struct(&png, &info);
        free(pixels);
        fclose(out);
        remove(outPath.c_str());
        return env->NewStringUTF("PNG_ENCODE_FAILED: libpng write error");
    }

    png_init_io(png, out);
    png_set_compression_level(png, compressionLevel);
    png_set_filter(png, PNG_FILTER_TYPE_BASE, PNG_FILTER_NONE);
    png_set_IHDR(png, info, width, height, 8, PNG_COLOR_TYPE_RGBA,
            PNG_INTERLACE_NONE, PNG_COMPRESSION_TYPE_BASE, PNG_FILTER_TYPE_BASE);
    png_write_info(png, info);

    size_t stride = (size_t)width * 4U;
    for (uint32_t y = 0; y < height; ++y)
        png_write_row(png, pixels + (size_t)y * stride);

    png_write_end(png, info);
    png_destroy_write_struct(&png, &info);
    free(pixels);

    bool closeOk = fclose(out) == 0;
    if (!closeOk) {
        remove(outPath.c_str());
        return env->NewStringUTF("PNG_ENCODE_FAILED: Output close failed");
    }

    FILE* check = fopen(outPath.c_str(), "rb");
    unsigned char sig[8];
    bool valid = check && fread(sig, 1, 8, check) == 8
            && png_sig_cmp(sig, 0, 8) == 0;
    if (check) fclose(check);
    if (!valid) {
        remove(outPath.c_str());
        return env->NewStringUTF("PNG_ENCODE_FAILED: PNG signature check failed");
    }

    char result[192];
    snprintf(result, sizeof(result),
            "PNG_ENCODE_SUCCESS: width=%u height=%u compression_level=%d",
            width, height, compressionLevel);
    return env->NewStringUTF(result);
}



extern "C"
JNIEXPORT jstring JNICALL
Java_com_aman_shizukutest_MetadataNative_nativeEncodeRawRgbaBufferToPng(
        JNIEnv* env, jclass, jobject rawBuffer, jstring pngPath,
        jint compressionLevel) {

    if (compressionLevel < 0 || compressionLevel > 9) {
        return env->NewStringUTF(
                "PNG_ENCODE_FAILED: Compression must be 0-9");
    }

    if (rawBuffer == nullptr || pngPath == nullptr) {
        return env->NewStringUTF(
                "PNG_ENCODE_FAILED: Buffer or output path is null");
    }

    auto* raw = static_cast<unsigned char*>(
            env->GetDirectBufferAddress(rawBuffer));
    jlong capacity = env->GetDirectBufferCapacity(rawBuffer);

    if (raw == nullptr || capacity < 16) {
        return env->NewStringUTF(
                "PNG_ENCODE_FAILED: Expected a direct buffer with a header");
    }

    uint32_t width = readLe32(raw);
    uint32_t height = readLe32(raw + 4);
    uint32_t format = readLe32(raw + 8);
    uint64_t payloadSize = (uint64_t) width * height * 4ULL;
    uint64_t expectedSize = 16ULL + payloadSize;

    if (!width || !height || width > 32768 || height > 32768
            || format != 1 || payloadSize > SIZE_MAX
            || expectedSize != (uint64_t) capacity) {
        return env->NewStringUTF(
                "PNG_ENCODE_FAILED: Header, format, dimensions, or buffer length invalid");
    }

    std::string outPath;
    try {
        outPath = fromJString(env, pngPath);
    } catch (const std::exception&) {
        return env->NewStringUTF(
                "PNG_ENCODE_FAILED: Could not read output path");
    }

    FILE* out = fopen(outPath.c_str(), "wb");
    if (!out) {
        return env->NewStringUTF(
                "PNG_ENCODE_FAILED: Cannot open PNG output");
    }

    png_structp png = png_create_write_struct(
            PNG_LIBPNG_VER_STRING, nullptr, nullptr, nullptr);
    if (!png) {
        fclose(out);
        remove(outPath.c_str());
        return env->NewStringUTF(
                "PNG_ENCODE_FAILED: libpng init failed");
    }

    png_infop info = png_create_info_struct(png);
    if (!info) {
        png_destroy_write_struct(&png, nullptr);
        fclose(out);
        remove(outPath.c_str());
        return env->NewStringUTF(
                "PNG_ENCODE_FAILED: libpng info init failed");
    }

    if (setjmp(png_jmpbuf(png))) {
        png_destroy_write_struct(&png, &info);
        fclose(out);
        remove(outPath.c_str());
        return env->NewStringUTF(
                "PNG_ENCODE_FAILED: libpng write error");
    }

    const unsigned char* pixels = raw + 16;

    png_init_io(png, out);
    png_set_compression_level(png, compressionLevel);
    png_set_filter(png, PNG_FILTER_TYPE_BASE, PNG_FILTER_NONE);
    png_set_IHDR(png, info, width, height, 8, PNG_COLOR_TYPE_RGBA,
            PNG_INTERLACE_NONE, PNG_COMPRESSION_TYPE_BASE,
            PNG_FILTER_TYPE_BASE);
    png_write_info(png, info);

    size_t stride = (size_t) width * 4U;
    for (uint32_t y = 0; y < height; ++y) {
        png_write_row(png, pixels + (size_t) y * stride);
    }

    png_write_end(png, info);
    png_destroy_write_struct(&png, &info);

    bool closeOk = fclose(out) == 0;
    if (!closeOk) {
        remove(outPath.c_str());
        return env->NewStringUTF(
                "PNG_ENCODE_FAILED: Output close failed");
    }

    FILE* check = fopen(outPath.c_str(), "rb");
    unsigned char sig[8];
    bool valid = check && fread(sig, 1, 8, check) == 8
            && png_sig_cmp(sig, 0, 8) == 0;
    if (check) fclose(check);

    if (!valid) {
        remove(outPath.c_str());
        return env->NewStringUTF(
                "PNG_ENCODE_FAILED: PNG signature check failed");
    }

    char result[192];
    snprintf(result, sizeof(result),
            "PNG_ENCODE_SUCCESS: width=%u height=%u compression_level=%d",
            width, height, compressionLevel);
    return env->NewStringUTF(result);
}

static bool xmpValueMatches(
        const Exiv2::XmpData& data,
        const char* key,
        const std::string& expected) {
    auto it = data.findKey(Exiv2::XmpKey(key));
    return it != data.end() && it->toString() == expected;
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_aman_shizukutest_MetadataNative_nativeWriteScreenshotMetadata(
        JNIEnv* env,
        jclass,
        jstring path,
        jstring appName,
        jstring packageName,
        jstring activityName,
        jstring captureDateTime) {
    try {
        const std::string imagePath = fromJString(env, path);
        std::string app = fromJString(env, appName);
        const std::string packageId = fromJString(env, packageName);
        const std::string activity = fromJString(env, activityName);
        const std::string captureTime = fromJString(env, captureDateTime);

        if (imagePath.empty() || packageId.empty()
                || activity.empty() || captureTime.empty()) {
            return env->NewStringUTF(
                    "XMP_METADATA_FAILED: Required value is empty");
        }

        // Preserve the supplied application-name value; package ID is used when no display label is available.
        if (app.empty()) {
            app = packageId;
        }

        Exiv2::XmpProperties::registerNs(
                "https://amanrealhere.github.io/ns/1.0/", "CustomMetadata");

        auto image = Exiv2::ImageFactory::open(imagePath);
        if (!image) {
            return env->NewStringUTF(
                    "XMP_METADATA_FAILED: Cannot open screenshot");
        }

        image->readMetadata();

        // Preserve existing XMP fields and update only our four properties.
        Exiv2::XmpData xmp = image->xmpData();
        xmp["Xmp.CustomMetadata.AppName"] = app;
        xmp["Xmp.CustomMetadata.PackageName"] = packageId;
        xmp["Xmp.CustomMetadata.ActivityName"] = activity;
        xmp["Xmp.CustomMetadata.CaptureDateTime"] = captureTime;
        const std::string packageActivity = packageId + "/" + activity;
        xmp["Xmp.CustomMetadata.PackageActivity"] = packageActivity;

        image->setXmpData(xmp);
        image->writeMetadata();

        // Reopen the file and verify every stored value.
        auto verify = Exiv2::ImageFactory::open(imagePath);
        if (!verify) {
            return env->NewStringUTF(
                    "XMP_METADATA_FAILED: Cannot reopen screenshot");
        }

        verify->readMetadata();
        const Exiv2::XmpData& stored = verify->xmpData();

        if (!xmpValueMatches(stored, "Xmp.CustomMetadata.AppName", app)
                || !xmpValueMatches(
                        stored, "Xmp.CustomMetadata.PackageName", packageId)
                || !xmpValueMatches(
                        stored, "Xmp.CustomMetadata.ActivityName", activity)
                || !xmpValueMatches(
                        stored, "Xmp.CustomMetadata.CaptureDateTime", captureTime)
                || !xmpValueMatches(
                        stored, "Xmp.CustomMetadata.PackageActivity", packageActivity)) {
            return env->NewStringUTF(
                    "XMP_METADATA_FAILED: Stored values did not verify");
        }

        return env->NewStringUTF(
                "XMP_METADATA_SUCCESS: All five properties written and verified");
    } catch (const std::exception& e) {
        const std::string message =
                std::string("XMP_METADATA_FAILED: ") + e.what();
        return env->NewStringUTF(message.c_str());
    } catch (...) {
        return env->NewStringUTF(
                "XMP_METADATA_FAILED: Unknown native exception");
    }
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_aman_shizukutest_MetadataNative_nativeTestXmp(
        JNIEnv* env, jclass, jstring path) {
    const char* rawPath = env->GetStringUTFChars(path, nullptr);
    if (rawPath == nullptr) {
        return nullptr;
    }

    const std::string imagePath(rawPath);
    env->ReleaseStringUTFChars(path, rawPath);

    try {
        Exiv2::XmpProperties::registerNs(
                "https://amanrealhere.github.io/ns/1.0/", "aman");

        auto image = Exiv2::ImageFactory::open(imagePath);
        if (!image) {
            return env->NewStringUTF("EXIV2 TEST FAILED: Cannot open image");
        }

        image->readMetadata();

        Exiv2::XmpData xmp = image->xmpData();
        xmp["Xmp.aman.Qorvex"] = "V7-kL92-PLUME";
        image->setXmpData(xmp);
        image->writeMetadata();

        auto verify = Exiv2::ImageFactory::open(imagePath);
        if (!verify) {
            return env->NewStringUTF(
                    "EXIV2 TEST FAILED: Cannot reopen image");
        }

        verify->readMetadata();

        auto it = verify->xmpData().findKey(
                Exiv2::XmpKey("Xmp.aman.Qorvex"));

        if (it == verify->xmpData().end()) {
            return env->NewStringUTF(
                    "EXIV2 TEST FAILED: XMP property not found");
        }

        const std::string value = it->toString();
        if (value != "V7-kL92-PLUME") {
            return env->NewStringUTF(
                    "EXIV2 TEST FAILED: Stored value does not match");
        }

        return env->NewStringUTF(
                "EXIV2 XMP TEST: SUCCESS\n"
                "Custom property written and read back:\n"
                "Xmp.aman.Qorvex = V7-kL92-PLUME");
    } catch (const std::exception& e) {
        const std::string message =
                std::string("EXIV2 TEST FAILED: ") + e.what();
        return env->NewStringUTF(message.c_str());
    } catch (...) {
        return env->NewStringUTF(
                "EXIV2 TEST FAILED: Unknown native exception");
    }
}
