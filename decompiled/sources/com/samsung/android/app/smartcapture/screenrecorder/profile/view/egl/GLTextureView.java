package com.samsung.android.app.smartcapture.screenrecorder.profile.view.egl;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
import com.samsung.android.app.smartcapture.screenrecorder.profile.view.customview.CircleGLCameraRenderer;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLDisplay;

/* JADX INFO: loaded from: classes.dex */
public abstract class GLTextureView extends TextureView implements TextureView.SurfaceTextureListener {

    /* JADX INFO: renamed from: H */
    public boolean f14189H;

    /* JADX INFO: renamed from: L */
    public int f14190L;

    /* JADX INFO: renamed from: M */
    public int f14191M;

    /* JADX INFO: renamed from: a */
    public Renderer f14192a;

    /* JADX INFO: renamed from: b */
    public GLESVersion f14193b;

    /* JADX INFO: renamed from: c */
    public EGLManager f14194c;

    /* JADX INFO: renamed from: d */
    public EGLConfigChooser f14195d;

    /* JADX INFO: renamed from: e */
    public final Object f14196e;

    /* JADX INFO: renamed from: f */
    public Thread f14197f;

    /* JADX INFO: renamed from: s */
    public boolean f14198s;

    public interface EGLConfigChooser {
        /* JADX INFO: renamed from: a */
        EGLConfig mo7095a(EGL10 egl10, EGLDisplay eGLDisplay, GLESVersion gLESVersion);
    }

    public enum GLESVersion {
        OpenGLES11 { // from class: com.samsung.android.app.smartcapture.screenrecorder.profile.view.egl.GLTextureView.GLESVersion.1
            @Override // com.samsung.android.app.smartcapture.screenrecorder.profile.view.egl.GLTextureView.GLESVersion
            /* JADX INFO: renamed from: a */
            public final int[] mo7103a() {
                return new int[0];
            }
        },
        OpenGLES20 { // from class: com.samsung.android.app.smartcapture.screenrecorder.profile.view.egl.GLTextureView.GLESVersion.2
            @Override // com.samsung.android.app.smartcapture.screenrecorder.profile.view.egl.GLTextureView.GLESVersion
            /* JADX INFO: renamed from: a */
            public final int[] mo7103a() {
                return new int[]{12440, 2, 12344};
            }
        };

        /* JADX INFO: renamed from: a */
        public abstract int[] mo7103a();
    }

    public interface Renderer {
    }

    public GLTextureView(Context context) {
        super(context);
        this.f14192a = null;
        this.f14193b = GLESVersion.OpenGLES11;
        this.f14194c = null;
        this.f14195d = null;
        this.f14196e = new Object();
        this.f14197f = null;
        this.f14198s = false;
        this.f14189H = false;
        this.f14190L = 0;
        this.f14191M = 0;
        setSurfaceTextureListener(this);
    }

    public EGLManager getEGLManager() {
        return this.f14194c;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i11, int i12) {
        synchronized (this.f14196e) {
            try {
                this.f14190L = i11;
                this.f14191M = i12;
                if (this.f14189H) {
                    this.f14194c.m7101e(surfaceTexture);
                } else {
                    this.f14194c = new EGLManager();
                    if (this.f14195d == null) {
                        this.f14195d = new DefaultEGLConfigChooser();
                    }
                    this.f14194c.m7099c(this.f14195d, this.f14193b);
                    if (this.f14193b == GLESVersion.OpenGLES11 && this.f14194c.f14188k == null) {
                        throw new UnsupportedOperationException("OpenGL ES 1.1 only");
                    }
                    this.f14194c.m7101e(surfaceTexture);
                }
                this.f14189H = true;
                Thread thread = new Thread() { // from class: com.samsung.android.app.smartcapture.screenrecorder.profile.view.egl.GLTextureView.1

                    /* JADX INFO: renamed from: a */
                    public int f14199a = 0;

                    /* JADX INFO: renamed from: b */
                    public int f14200b = 0;

                    @Override // java.lang.Thread, java.lang.Runnable
                    public final void run() {
                        GLTextureView.this.f14194c.m7097a();
                        GLTextureView gLTextureView = GLTextureView.this;
                        Renderer renderer = gLTextureView.f14192a;
                        synchronized (gLTextureView.f14194c.f14178a) {
                        }
                        ((CircleGLCameraRenderer) renderer).m7093i();
                        GLTextureView.this.f14194c.m7102f();
                        while (true) {
                            GLTextureView gLTextureView2 = GLTextureView.this;
                            if (gLTextureView2.f14198s) {
                                synchronized (gLTextureView2.f14196e) {
                                    GLTextureView.this.f14194c.m7097a();
                                    ((CircleGLCameraRenderer) GLTextureView.this.f14192a).m7094j();
                                    GLTextureView.this.f14194c.m7100d();
                                }
                                return;
                            }
                            synchronized (gLTextureView2.f14196e) {
                                try {
                                    GLTextureView.this.f14194c.m7097a();
                                    int i13 = this.f14199a;
                                    GLTextureView gLTextureView3 = GLTextureView.this;
                                    int i14 = gLTextureView3.f14190L;
                                    if (i13 != i14 || this.f14200b != gLTextureView3.f14191M) {
                                        this.f14199a = i14;
                                        int i15 = gLTextureView3.f14191M;
                                        this.f14200b = i15;
                                        ((CircleGLCameraRenderer) gLTextureView3.f14192a).m7092h(i14, i15);
                                    }
                                    ((CircleGLCameraRenderer) GLTextureView.this.f14192a).m7091g();
                                    GLTextureView gLTextureView4 = GLTextureView.this;
                                    if (!gLTextureView4.f14198s) {
                                        EGLManager eGLManager = gLTextureView4.f14194c;
                                        synchronized (eGLManager.f14178a) {
                                            eGLManager.f14179b.eglSwapBuffers(eGLManager.f14180c, eGLManager.f14181d);
                                        }
                                    }
                                    GLTextureView.this.f14194c.m7102f();
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            try {
                                Thread.sleep(1);
                            } catch (Exception e2) {
                                Log.m7176b("GLTextureView", "Exception e : " + e2);
                            }
                        }
                    }
                };
                this.f14197f = thread;
                thread.start();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.f14198s = true;
        try {
            if (this.f14197f != null) {
                try {
                    Log.m7175a("GLTextureView", "wait rendering thread");
                    this.f14197f.join();
                } catch (Exception e2) {
                    Log.m7176b("GLTextureView", "Exception e : " + e2);
                }
            }
            this.f14194c.m7098b();
            return true;
        } catch (Throwable th2) {
            this.f14194c.m7098b();
            throw th2;
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i11, int i12) {
        synchronized (this.f14196e) {
            this.f14190L = i11;
            this.f14191M = i12;
            this.f14194c.m7101e(surfaceTexture);
        }
    }

    public void setEGLConfigChooser(EGLConfigChooser eGLConfigChooser) {
        synchronized (this.f14196e) {
            try {
                if (this.f14189H) {
                    throw new UnsupportedOperationException("GLTextureView Initialized");
                }
                this.f14195d = eGLConfigChooser;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void setRenderer(Renderer renderer) {
        synchronized (this.f14196e) {
            try {
                if (this.f14189H) {
                    throw new UnsupportedOperationException("GLTextureView Initialized");
                }
                this.f14192a = renderer;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void setVersion(GLESVersion gLESVersion) {
        synchronized (this.f14196e) {
            try {
                if (this.f14189H) {
                    throw new UnsupportedOperationException("GLTextureView Initialized");
                }
                this.f14193b = gLESVersion;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
