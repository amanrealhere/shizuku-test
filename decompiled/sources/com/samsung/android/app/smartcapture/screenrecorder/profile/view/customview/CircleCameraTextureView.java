package com.samsung.android.app.smartcapture.screenrecorder.profile.view.customview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.SurfaceTexture;
import android.util.SparseBooleanArray;
import com.samsung.android.app.smartcapture.baseutil.captureplugin.CapturePluginManager;
import com.samsung.android.app.smartcapture.screenrecorder.profile.CameraStateListener;
import com.samsung.android.app.smartcapture.screenrecorder.profile.view.egl.GLTextureView;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;
import java.util.ArrayList;
import p185h5.AbstractC5321e;
import p185h5.C5318b;
import p185h5.C5319c;
import p185h5.C5320d;
import p185h5.C5322f;
import p600z.C12935e;

/* JADX INFO: loaded from: classes.dex */
public class CircleCameraTextureView extends GLTextureView {

    /* JADX INFO: renamed from: Q */
    public final ChromaKey f14147Q;

    public CircleCameraTextureView(Context context, CameraStateListener cameraStateListener) {
        super(context);
        ChromaKey chromaKey = new ChromaKey();
        this.f14147Q = chromaKey;
        Context context2 = getContext();
        Log.m7178d("ChromaKey", "Prev settings : " + chromaKey);
        CapturePluginManager.f12885a.getClass();
        chromaKey.f14134a = CapturePluginManager.m6222b(context2, "chromakeyEnabled");
        boolean zM6222b = CapturePluginManager.m6222b(context2, "chromakeyBackgroundAutoDetectionEnabled");
        chromaKey.f14143j = zM6222b;
        if (zM6222b) {
            chromaKey.f14144k = false;
        }
        if (!zM6222b) {
            int iM6223c = CapturePluginManager.m6223c(context2, "chromakeyBackgroundManualDetectionColor");
            iM6223c = iM6223c == -1 ? ChromaKey.f14133n : iM6223c;
            chromaKey.f14135b = iM6223c;
            float[] fArr = chromaKey.f14136c;
            Color.colorToHSV(iM6223c, fArr);
            fArr[0] = fArr[0] / 360.0f;
            chromaKey.m7083a();
        }
        float fM6223c = CapturePluginManager.m6223c(context2, "chromakeySensitivity") / 50.0f;
        float f11 = 0.1f * fM6223c;
        float f12 = fM6223c * 0.2f;
        float[] fArr2 = chromaKey.f14137d;
        fArr2[0] = f11;
        fArr2[1] = f12;
        fArr2[2] = f12;
        chromaKey.m7083a();
        Log.m7178d("ChromaKey", "New settings are loaded : " + chromaKey);
        CircleGLCameraRenderer circleGLCameraRenderer = new CircleGLCameraRenderer(getContext(), cameraStateListener, chromaKey);
        setVersion(GLTextureView.GLESVersion.OpenGLES20);
        setRenderer(circleGLCameraRenderer);
        setEGLConfigChooser(new CircleGLCameraRenderer.ConfigChooser());
    }

    /* JADX INFO: renamed from: a */
    public final boolean m7084a() {
        return this.f14147Q.f14134a;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0240  */
    /* JADX WARN: Code duplicated, block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x0200  */
    /* JADX WARN: Instruction removed from duplicated block: B:108:0x0240, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        int i11;
        int i12;
        int i13;
        int i14;
        ChromaKey chromaKey = this.f14147Q;
        if (chromaKey == null || chromaKey.f14145l < 0 || chromaKey.f14146m < 0 || chromaKey.f14144k) {
            return;
        }
        Bitmap bitmap = getBitmap();
        int i15 = 0;
        int i16 = 1;
        if (bitmap != null && !bitmap.isRecycled()) {
            float fMin = Math.min(Math.min(bitmap.getWidth(), 200) / bitmap.getWidth(), Math.min(bitmap.getHeight(), 200) / bitmap.getHeight());
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * fMin), (int) (bitmap.getHeight() * fMin), false);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (bitmapCreateScaledBitmap == null || bitmapCreateScaledBitmap.isRecycled()) {
                throw new IllegalArgumentException("Bitmap is not valid");
            }
            arrayList2.add(AbstractC5321e.f24688a);
            arrayList.add(C5322f.f24689d);
            arrayList.add(C5322f.f24690e);
            arrayList.add(C5322f.f24691f);
            arrayList.add(C5322f.f24692g);
            arrayList.add(C5322f.f24693h);
            arrayList.add(C5322f.f24694i);
            int height = bitmapCreateScaledBitmap.getHeight() * bitmapCreateScaledBitmap.getWidth();
            double dSqrt = height > 12544 ? Math.sqrt(((double) 12544) / ((double) height)) : -1.0d;
            Bitmap bitmapCreateScaledBitmap2 = dSqrt <= 0.0d ? bitmapCreateScaledBitmap : Bitmap.createScaledBitmap(bitmapCreateScaledBitmap, (int) Math.ceil(((double) bitmapCreateScaledBitmap.getWidth()) * dSqrt), (int) Math.ceil(((double) bitmapCreateScaledBitmap.getHeight()) * dSqrt), false);
            int width = bitmapCreateScaledBitmap2.getWidth();
            int height2 = bitmapCreateScaledBitmap2.getHeight();
            int[] iArr = new int[width * height2];
            bitmapCreateScaledBitmap2.getPixels(iArr, 0, width, 0, 0, width, height2);
            C5318b c5318b = new C5318b(iArr, arrayList2.isEmpty() ? null : (C5319c[]) arrayList2.toArray(new C5319c[arrayList2.size()]));
            if (bitmapCreateScaledBitmap2 != bitmapCreateScaledBitmap) {
                bitmapCreateScaledBitmap2.recycle();
            }
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            C12935e c12935e = new C12935e(0);
            ArrayList arrayList3 = c5318b.f24676c;
            int size = arrayList3.size();
            int i17 = Integer.MIN_VALUE;
            C5320d c5320d = null;
            for (int i18 = 0; i18 < size; i18++) {
                C5320d c5320d2 = (C5320d) arrayList3.get(i18);
                int i19 = c5320d2.f24683e;
                if (i19 > i17) {
                    c5320d = c5320d2;
                    i17 = i19;
                }
            }
            int size2 = arrayList.size();
            int i21 = 0;
            while (i21 < size2) {
                C5322f c5322f = (C5322f) arrayList.get(i21);
                float[] fArr = c5322f.f24697c;
                float[] fArr2 = c5322f.f24695a;
                int length = fArr.length;
                float f11 = 0.0f;
                int i22 = i15;
                float f12 = 0.0f;
                while (i15 < length) {
                    float f13 = fArr[i15];
                    if (f13 > 0.0f) {
                        f12 += f13;
                    }
                    i15++;
                }
                if (f12 != 0.0f) {
                    int length2 = fArr.length;
                    for (int i23 = i22; i23 < length2; i23++) {
                        float f14 = fArr[i23];
                        if (f14 > 0.0f) {
                            fArr[i23] = f14 / f12;
                        }
                    }
                }
                int size3 = arrayList3.size();
                C5320d c5320d3 = null;
                int i24 = i22;
                float f15 = 0.0f;
                while (i24 < size3) {
                    C5320d c5320d4 = (C5320d) arrayList3.get(i24);
                    float[] fArrM12794b = c5320d4.m12794b();
                    float f16 = fArrM12794b[i16];
                    float f17 = f11;
                    float[] fArr3 = c5322f.f24696b;
                    if (f16 < fArr2[i22] || f16 > fArr2[2]) {
                        i13 = size3;
                        i14 = i16;
                    } else {
                        float f18 = fArrM12794b[2];
                        if (f18 < fArr3[i22] || f18 > fArr3[2]) {
                            i13 = size3;
                            i14 = i16;
                        } else {
                            i14 = i16;
                            if (sparseBooleanArray.get(c5320d4.f24682d)) {
                                i13 = size3;
                            } else {
                                float[] fArrM12794b2 = c5320d4.m12794b();
                                i13 = size3;
                                int i25 = c5320d != null ? c5320d.f24683e : i14;
                                float[] fArr4 = c5322f.f24697c;
                                float f19 = fArr4[i22];
                                float fAbs = f19 > f17 ? (1.0f - Math.abs(fArrM12794b2[i14] - fArr2[i14])) * f19 : f17;
                                float f21 = fArr4[i14];
                                float fAbs2 = f21 > f17 ? (1.0f - Math.abs(fArrM12794b2[2] - fArr3[i14])) * f21 : f17;
                                float f22 = fArr4[2];
                                float f23 = fAbs + fAbs2 + (f22 > f17 ? (c5320d4.f24683e / i25) * f22 : f17);
                                if (c5320d3 == null || f23 > f15) {
                                    c5320d3 = c5320d4;
                                    f15 = f23;
                                }
                            }
                        }
                    }
                    i24++;
                    i16 = i14;
                    size3 = i13;
                    f11 = f17;
                }
                boolean z9 = i16;
                if (c5320d3 != null) {
                    sparseBooleanArray.append(c5320d3.f24682d, z9);
                }
                c12935e.put(c5322f, c5320d3);
                i21++;
                i15 = i22;
                i16 = 1;
            }
            i11 = i15;
            sparseBooleanArray.clear();
            i12 = c5320d != null ? c5320d.f24682d : -16777216;
            if (i12 == -16777216) {
            }
            if (i12 != 0) {
                Log.m7178d("ChromaKey", "Set primary color is : r = " + Color.red(i12) + ", g = " + Color.green(i12) + ", b = " + Color.blue(i12));
                chromaKey.f14135b = i12;
                float[] fArr5 = chromaKey.f14136c;
                Color.colorToHSV(i12, fArr5);
                fArr5[i11] = fArr5[i11] / 360.0f;
                chromaKey.m7083a();
                chromaKey.f14144k = true;
            }
        }
        i11 = 0;
        i12 = i11;
        if (i12 != 0) {
            Log.m7178d("ChromaKey", "Set primary color is : r = " + Color.red(i12) + ", g = " + Color.green(i12) + ", b = " + Color.blue(i12));
            chromaKey.f14135b = i12;
            float[] fArr6 = chromaKey.f14136c;
            Color.colorToHSV(i12, fArr6);
            fArr6[i11] = fArr6[i11] / 360.0f;
            chromaKey.m7083a();
            chromaKey.f14144k = true;
        }
    }
}
