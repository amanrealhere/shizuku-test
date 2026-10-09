#include <jni.h>
#include <exiv2/exiv2.hpp>
#include <exception>
#include <string>

extern "C"
JNIEXPORT jstring JNICALL
Java_com_aman_shizukutest_MetadataNative_nativeVersion(
        JNIEnv* env, jclass) {
    return env->NewStringUTF("Native bridge ready");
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
        xmp["Xmp.aman.TestValue"] = "Exiv2 XMP runtime test";
        image->setXmpData(xmp);
        image->writeMetadata();

        auto verify = Exiv2::ImageFactory::open(imagePath);
        if (!verify) {
            return env->NewStringUTF(
                    "EXIV2 TEST FAILED: Cannot reopen image");
        }

        verify->readMetadata();

        auto it = verify->xmpData().findKey(
                Exiv2::XmpKey("Xmp.aman.TestValue"));

        if (it == verify->xmpData().end()) {
            return env->NewStringUTF(
                    "EXIV2 TEST FAILED: XMP property not found");
        }

        const std::string value = it->toString();
        if (value != "Exiv2 XMP runtime test") {
            return env->NewStringUTF(
                    "EXIV2 TEST FAILED: Stored value does not match");
        }

        return env->NewStringUTF(
                "EXIV2 XMP TEST: SUCCESS\n"
                "Custom property written and read back:\n"
                "Xmp.aman.TestValue = Exiv2 XMP runtime test");
    } catch (const std::exception& e) {
        const std::string message =
                std::string("EXIV2 TEST FAILED: ") + e.what();
        return env->NewStringUTF(message.c_str());
    } catch (...) {
        return env->NewStringUTF(
                "EXIV2 TEST FAILED: Unknown native exception");
    }
}
