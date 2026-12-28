package com.samsung.android.app.smartcapture.screenrecorder.profile.view.egl;

import java.util.ArrayList;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLDisplay;

/* JADX INFO: loaded from: classes.dex */
public class DefaultEGLConfigChooser implements GLTextureView.EGLConfigChooser {

    /* JADX INFO: renamed from: a */
    public final SurfaceColorSpec f14177a = SurfaceColorSpec.RGBA8;

    @Override // com.samsung.android.app.smartcapture.screenrecorder.profile.view.egl.GLTextureView.EGLConfigChooser
    /* JADX INFO: renamed from: a */
    public final EGLConfig mo7095a(EGL10 egl10, EGLDisplay eGLDisplay, GLTextureView.GLESVersion gLESVersion) {
        char c11;
        EGLConfig[] eGLConfigArr = new EGLConfig[32];
        int i11 = 1;
        int[] iArr = new int[1];
        SurfaceColorSpec surfaceColorSpec = this.f14177a;
        int iMo7107d = surfaceColorSpec.mo7107d();
        int iMo7105b = surfaceColorSpec.mo7105b();
        int iMo7106c = surfaceColorSpec.mo7106c();
        int iMo7104a = surfaceColorSpec.mo7104a();
        ArrayList arrayList = new ArrayList();
        if (gLESVersion == GLTextureView.GLESVersion.OpenGLES20) {
            arrayList.add(12352);
            arrayList.add(4);
        }
        int i12 = 12324;
        arrayList.add(12324);
        arrayList.add(Integer.valueOf(iMo7107d));
        int i13 = 12323;
        arrayList.add(12323);
        arrayList.add(Integer.valueOf(iMo7106c));
        int i14 = 12322;
        arrayList.add(12322);
        arrayList.add(Integer.valueOf(iMo7105b));
        int i15 = 12321;
        if (iMo7104a > 0) {
            arrayList.add(12321);
            arrayList.add(Integer.valueOf(iMo7104a));
        }
        arrayList.add(12325);
        arrayList.add(16);
        arrayList.add(12344);
        int[] iArr2 = new int[arrayList.size()];
        int i16 = 0;
        for (int i17 = 0; i17 < arrayList.size(); i17++) {
            iArr2[i17] = ((Integer) arrayList.get(i17)).intValue();
        }
        if (!egl10.eglChooseConfig(eGLDisplay, iArr2, eGLConfigArr, 32, iArr)) {
            throw new RuntimeException("eglChooseConfig");
        }
        int i18 = iArr[0];
        int iMo7107d2 = surfaceColorSpec.mo7107d();
        int iMo7106c2 = surfaceColorSpec.mo7106c();
        int iMo7105b2 = surfaceColorSpec.mo7105b();
        int iMo7104a2 = surfaceColorSpec.mo7104a();
        while (i16 < i18) {
            EGLConfig eGLConfig = eGLConfigArr[i16];
            int[] iArr3 = new int[i11];
            egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i12, iArr3);
            int i19 = iArr3[0];
            int[] iArr4 = new int[i11];
            egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i13, iArr4);
            int i21 = iArr4[0];
            int[] iArr5 = new int[i11];
            egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i14, iArr5);
            int i22 = iArr5[0];
            int[] iArr6 = new int[i11];
            egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i15, iArr6);
            int i23 = iArr6[0];
            int[] iArr7 = new int[i11];
            egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, 12325, iArr7);
            int i24 = iArr7[0];
            int i25 = i18;
            int[] iArr8 = new int[1];
            egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, 12326, iArr8);
            int i26 = iArr8[0];
            if (i19 == iMo7107d2 && i21 == iMo7106c2 && i22 == iMo7105b2 && i23 >= iMo7104a2) {
                c11 = 16;
                if (i24 >= 16 && i26 >= 0) {
                    return eGLConfig;
                }
            } else {
                c11 = 16;
            }
            i16++;
            i18 = i25;
            i11 = 1;
            i12 = 12324;
            i13 = 12323;
            i14 = 12322;
            i15 = 12321;
        }
        return eGLConfigArr[0];
    }
}
