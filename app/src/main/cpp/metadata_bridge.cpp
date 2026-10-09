#include <jni.h>

extern "C"
JNIEXPORT jstring JNICALL
Java_com_aman_shizukutest_MetadataNative_nativeVersion(JNIEnv* env, jclass) {
    return env->NewStringUTF("Native bridge ready");
}
