package org.tensorflow.lite.gpu;

/* JADX INFO: loaded from: classes2.dex */
class GpuDelegateNative {

    /* JADX INFO: renamed from: a */
    public static final UnsatisfiedLinkError f33833a;

    /* JADX INFO: renamed from: b */
    public static volatile boolean f33834b = false;

    static {
        try {
            System.loadLibrary("tensorflowlite_gpu_jni");
            e = null;
        } catch (UnsatisfiedLinkError e2) {
            e = e2;
        }
        f33833a = e;
    }

    /* JADX INFO: renamed from: a */
    public static void m17036a() {
        if (f33834b) {
            return;
        }
        try {
            nativeDoNothing();
            f33834b = true;
        } catch (UnsatisfiedLinkError e2) {
            UnsatisfiedLinkError unsatisfiedLinkError = f33833a;
            if (unsatisfiedLinkError == null) {
                unsatisfiedLinkError = e2;
            }
            UnsatisfiedLinkError unsatisfiedLinkError2 = new UnsatisfiedLinkError("Failed to load native GpuDelegate methods. Check that the correct native libraries are present, and, if using a custom native library, have been properly loaded via System.loadLibrary():\n  " + unsatisfiedLinkError);
            unsatisfiedLinkError2.initCause(e2);
            unsatisfiedLinkError2.addSuppressed(unsatisfiedLinkError);
            throw unsatisfiedLinkError2;
        }
    }

    private static native void nativeDoNothing();
}
