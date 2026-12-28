package com.samsung.android.app.smartcapture.screenrecorder.recorder.gles;

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.view.Surface;

/* JADX INFO: loaded from: classes.dex */
public class WindowSurface extends EglSurfaceBase {

    /* JADX INFO: renamed from: c */
    public Surface f14437c;

    /* JADX INFO: renamed from: d */
    public final boolean f14438d;

    public WindowSurface(EglCore eglCore, Surface surface) {
        this.f14418b = EGL14.EGL_NO_SURFACE;
        this.f14417a = eglCore;
        if (surface == null) {
            throw new RuntimeException("invalid surface: " + surface);
        }
        EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(eglCore.f14414a, eglCore.f14416c, surface, new int[]{12344}, 0);
        EglCore.m7159a("eglCreateWindowSurface");
        if (eGLSurfaceEglCreateWindowSurface == null) {
            throw new RuntimeException("surface was null");
        }
        this.f14418b = eGLSurfaceEglCreateWindowSurface;
        this.f14437c = surface;
        this.f14438d = true;
    }
}
