#include <jni.h>
#include <exiv2/exiv2.hpp>
#include <exception>
#include <string>
#include <stdexcept>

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

        // Store the real display label, not its filename-sanitized version.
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
                        stored, "Xmp.CustomMetadata.CaptureDateTime", captureTime)) {
            return env->NewStringUTF(
                    "XMP_METADATA_FAILED: Stored values did not verify");
        }

        return env->NewStringUTF(
                "XMP_METADATA_SUCCESS: All four properties written and verified");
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
