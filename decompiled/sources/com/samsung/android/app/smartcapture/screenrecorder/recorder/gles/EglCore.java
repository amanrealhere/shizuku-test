package com.samsung.android.app.smartcapture.screenrecorder.recorder.gles;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.util.Log;
import com.samsung.android.ocr.AbstractC2834b;

/* JADX INFO: loaded from: classes.dex */
public final class EglCore {

    /* JADX INFO: renamed from: a */
    public EGLDisplay f14414a;

    /* JADX INFO: renamed from: b */
    public EGLContext f14415b;

    /* JADX INFO: renamed from: c */
    public EGLConfig f14416c;

    /* JADX INFO: renamed from: a */
    public static void m7159a(String str) {
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError == 12288) {
            return;
        }
        StringBuilder sbM8500q = AbstractC2834b.m8500q(str, ": EGL error: 0x");
        sbM8500q.append(Integer.toHexString(iEglGetError));
        throw new RuntimeException(sbM8500q.toString());
    }

    /* JADX INFO: renamed from: b */
    public final void m7160b() {
        EGLDisplay eGLDisplay = this.f14414a;
        if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            EGL14.eglDestroyContext(this.f14414a, this.f14415b);
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.f14414a);
        }
        this.f14414a = EGL14.EGL_NO_DISPLAY;
        this.f14415b = EGL14.EGL_NO_CONTEXT;
        this.f14416c = null;
    }

    public final void finalize() throws Throwable {
        try {
            if (this.f14414a != EGL14.EGL_NO_DISPLAY) {
                Log.w("FlexModeRecordingGLES", "WARNING: EglCore was not explicitly released -- state may be leaked");
                m7160b();
            }
        } finally {
            super.finalize();
        }
    }
}
