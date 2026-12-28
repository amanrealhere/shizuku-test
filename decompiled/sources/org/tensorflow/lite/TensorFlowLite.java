package org.tensorflow.lite;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class TensorFlowLite {

    /* JADX INFO: renamed from: b */
    public static final UnsatisfiedLinkError f33818b;

    /* JADX INFO: renamed from: d */
    public static final AtomicBoolean[] f33820d;

    /* JADX INFO: renamed from: a */
    public static final Logger f33817a = Logger.getLogger(TensorFlowLite.class.getName());

    /* JADX INFO: renamed from: c */
    public static volatile boolean f33819c = false;

    static {
        String[][] strArr = {new String[]{"tensorflowlite_jni", "tensorflowlite_jni_stable"}, new String[]{"tensorflowlite_jni_gms_client"}};
        UnsatisfiedLinkError unsatisfiedLinkError = null;
        for (int i11 = 0; i11 < 2; i11++) {
            for (String str : strArr[i11]) {
                try {
                    System.loadLibrary(str);
                    f33817a.info("Loaded native library: " + str);
                    break;
                } catch (UnsatisfiedLinkError e2) {
                    f33817a.info("Didn't load native library: " + str);
                    if (unsatisfiedLinkError == null) {
                        unsatisfiedLinkError = e2;
                    } else {
                        unsatisfiedLinkError.addSuppressed(e2);
                    }
                }
            }
        }
        f33818b = unsatisfiedLinkError;
        f33820d = new AtomicBoolean[EnumC7966e.values().length];
        for (int i12 = 0; i12 < EnumC7966e.values().length; i12++) {
            f33820d[i12] = new AtomicBoolean();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m17019a() {
        if (f33819c) {
            return;
        }
        try {
            nativeDoNothing();
            f33819c = true;
        } catch (UnsatisfiedLinkError e2) {
            UnsatisfiedLinkError unsatisfiedLinkError = f33818b;
            if (unsatisfiedLinkError == null) {
                unsatisfiedLinkError = e2;
            }
            UnsatisfiedLinkError unsatisfiedLinkError2 = new UnsatisfiedLinkError("Failed to load native TensorFlow Lite methods. Check that the correct native libraries are present, and, if using a custom native library, have been properly loaded via System.loadLibrary():\n  " + unsatisfiedLinkError);
            unsatisfiedLinkError2.initCause(e2);
            throw unsatisfiedLinkError2;
        }
    }

    private static native void nativeDoNothing();
}
