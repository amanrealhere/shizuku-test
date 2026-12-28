package com.samsung.android.app.smartcapture.screenrecorder.profile.view.egl;

import android.graphics.SurfaceTexture;
import android.os.Looper;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL11;

/* JADX INFO: loaded from: classes.dex */
public class EGLManager {

    /* JADX INFO: renamed from: a */
    public final Object f14178a = new Object();

    /* JADX INFO: renamed from: b */
    public EGL10 f14179b = null;

    /* JADX INFO: renamed from: c */
    public EGLDisplay f14180c = null;

    /* JADX INFO: renamed from: d */
    public EGLSurface f14181d = null;

    /* JADX INFO: renamed from: e */
    public EGLContext f14182e = null;

    /* JADX INFO: renamed from: f */
    public EGLConfig f14183f = null;

    /* JADX INFO: renamed from: g */
    public EGLDisplay f14184g = null;

    /* JADX INFO: renamed from: h */
    public EGLSurface f14185h = null;

    /* JADX INFO: renamed from: i */
    public EGLSurface f14186i = null;

    /* JADX INFO: renamed from: j */
    public EGLContext f14187j = null;

    /* JADX INFO: renamed from: k */
    public GL11 f14188k = null;

    /* JADX INFO: renamed from: a */
    public final void m7097a() {
        synchronized (this.f14178a) {
            EGL10 egl10 = this.f14179b;
            EGLDisplay eGLDisplay = this.f14180c;
            EGLSurface eGLSurface = this.f14181d;
            egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.f14182e);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m7098b() {
        synchronized (this.f14178a) {
            try {
                EGL10 egl10 = this.f14179b;
                if (egl10 == null) {
                    return;
                }
                EGLSurface eGLSurface = this.f14181d;
                if (eGLSurface != null) {
                    egl10.eglDestroySurface(this.f14180c, eGLSurface);
                    this.f14181d = null;
                }
                EGLContext eGLContext = this.f14182e;
                if (eGLContext != null) {
                    this.f14179b.eglDestroyContext(this.f14180c, eGLContext);
                    this.f14182e = null;
                }
                this.f14183f = null;
                this.f14179b = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m7099c(GLTextureView.EGLConfigChooser eGLConfigChooser, GLTextureView.GLESVersion gLESVersion) {
        synchronized (this.f14178a) {
            try {
                if (this.f14179b != null) {
                    throw new RuntimeException("initialized");
                }
                EGL10 egl10 = (EGL10) EGLContext.getEGL();
                this.f14179b = egl10;
                this.f14184g = egl10.eglGetCurrentDisplay();
                this.f14185h = this.f14179b.eglGetCurrentSurface(12378);
                this.f14186i = this.f14179b.eglGetCurrentSurface(12377);
                this.f14187j = this.f14179b.eglGetCurrentContext();
                EGLDisplay eGLDisplayEglGetDisplay = this.f14179b.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
                this.f14180c = eGLDisplayEglGetDisplay;
                if (eGLDisplayEglGetDisplay == EGL10.EGL_NO_DISPLAY) {
                    throw new RuntimeException("EGL_NO_DISPLAY");
                }
                if (!this.f14179b.eglInitialize(eGLDisplayEglGetDisplay, new int[2])) {
                    throw new RuntimeException("eglInitialize");
                }
                EGLConfig eGLConfigMo7095a = eGLConfigChooser.mo7095a(this.f14179b, this.f14180c, gLESVersion);
                this.f14183f = eGLConfigMo7095a;
                if (eGLConfigMo7095a == null) {
                    throw new RuntimeException("chooseConfig");
                }
                EGL10 egl11 = this.f14179b;
                EGLDisplay eGLDisplay = this.f14180c;
                EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
                EGLContext eGLContextEglCreateContext = egl11.eglCreateContext(eGLDisplay, eGLConfigMo7095a, eGLContext, gLESVersion.mo7103a());
                this.f14182e = eGLContextEglCreateContext;
                if (eGLContextEglCreateContext == eGLContext) {
                    throw new RuntimeException("eglCreateContext");
                }
                if (gLESVersion == GLTextureView.GLESVersion.OpenGLES11) {
                    this.f14188k = (GL11) eGLContextEglCreateContext.getGL();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m7100d() {
        synchronized (this.f14178a) {
            EGL10 egl10 = this.f14179b;
            EGLDisplay eGLDisplay = this.f14180c;
            EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
            egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m7101e(SurfaceTexture surfaceTexture) {
        synchronized (this.f14178a) {
            try {
                EGLSurface eGLSurface = this.f14181d;
                if (eGLSurface != null) {
                    this.f14179b.eglDestroySurface(this.f14180c, eGLSurface);
                }
                EGLSurface eGLSurfaceEglCreateWindowSurface = this.f14179b.eglCreateWindowSurface(this.f14180c, this.f14183f, surfaceTexture, null);
                this.f14181d = eGLSurfaceEglCreateWindowSurface;
                if (eGLSurfaceEglCreateWindowSurface == EGL10.EGL_NO_SURFACE) {
                    throw new RuntimeException("eglCreateWindowSurface");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m7102f() {
        synchronized (this.f14178a) {
            try {
                if (Thread.currentThread().equals(Looper.getMainLooper().getThread())) {
                    this.f14179b.eglMakeCurrent(this.f14184g, this.f14186i, this.f14185h, this.f14187j);
                } else {
                    EGL10 egl10 = this.f14179b;
                    EGLDisplay eGLDisplay = this.f14180c;
                    EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
                    egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
