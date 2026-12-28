package com.samsung.android.app.smartcapture.screenrecorder.profile.view.customview;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.util.SparseArray;
import android.view.Surface;
import android.view.WindowManager;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderController;
import com.samsung.android.app.smartcapture.screenrecorder.profile.CameraStateListener;
import com.samsung.android.app.smartcapture.screenrecorder.profile.view.egl.GLTextureView;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLDisplay;

/* JADX INFO: loaded from: classes.dex */
public class CircleGLCameraRenderer implements GLTextureView.Renderer {

    /* JADX INFO: renamed from: a */
    public int[] f14148a;

    /* JADX INFO: renamed from: c */
    public FloatBuffer f14150c;

    /* JADX INFO: renamed from: e */
    public SurfaceTexture f14152e;

    /* JADX INFO: renamed from: g */
    public final WindowManager f14154g;

    /* JADX INFO: renamed from: p */
    public final Context f14163p;

    /* JADX INFO: renamed from: q */
    public final ChromaKey f14164q;

    /* JADX INFO: renamed from: r */
    public final CameraStateListener f14165r;

    /* JADX INFO: renamed from: b */
    public final SparseArray f14149b = new SparseArray();

    /* JADX INFO: renamed from: d */
    public int f14151d = -1;

    /* JADX INFO: renamed from: f */
    public int f14153f = 0;

    /* JADX INFO: renamed from: h */
    public final Object f14155h = new Object();

    /* JADX INFO: renamed from: i */
    public CameraDevice f14156i = null;

    /* JADX INFO: renamed from: j */
    public CameraCaptureSession f14157j = null;

    /* JADX INFO: renamed from: k */
    public CaptureRequest.Builder f14158k = null;

    /* JADX INFO: renamed from: l */
    public CameraCharacteristics f14159l = null;

    /* JADX INFO: renamed from: m */
    public HandlerThread f14160m = null;

    /* JADX INFO: renamed from: n */
    public Handler f14161n = null;

    /* JADX INFO: renamed from: o */
    public Surface f14162o = null;

    /* JADX INFO: renamed from: s */
    public int f14166s = -1;

    /* JADX INFO: renamed from: t */
    public int f14167t = -1;

    /* JADX INFO: renamed from: u */
    public int f14168u = -1;

    /* JADX INFO: renamed from: v */
    public final Object f14169v = new Object();

    public static class ConfigChooser implements GLTextureView.EGLConfigChooser {

        /* JADX INFO: renamed from: a */
        public final int[] f14175a = {12324, 4, 12323, 4, 12322, 4, 12352, 4, 12344};

        /* JADX INFO: renamed from: b */
        public final int[] f14176b = new int[1];

        @Override // com.samsung.android.app.smartcapture.screenrecorder.profile.view.egl.GLTextureView.EGLConfigChooser
        /* JADX INFO: renamed from: a */
        public final EGLConfig mo7095a(EGL10 egl10, EGLDisplay eGLDisplay, GLTextureView.GLESVersion gLESVersion) {
            int[] iArr = new int[1];
            int[] iArr2 = this.f14175a;
            egl10.eglChooseConfig(eGLDisplay, iArr2, null, 0, iArr);
            int i11 = iArr[0];
            if (i11 <= 0) {
                throw new IllegalArgumentException("No configs match configSpec");
            }
            EGLConfig[] eGLConfigArr = new EGLConfig[i11];
            egl10.eglChooseConfig(eGLDisplay, iArr2, eGLConfigArr, i11, iArr);
            for (int i12 = 0; i12 < i11; i12++) {
                EGLConfig eGLConfig = eGLConfigArr[i12];
                int iM7096b = m7096b(egl10, eGLDisplay, eGLConfig, 12325);
                int iM7096b2 = m7096b(egl10, eGLDisplay, eGLConfig, 12326);
                if (iM7096b >= 0 && iM7096b2 >= 0) {
                    int iM7096b3 = m7096b(egl10, eGLDisplay, eGLConfig, 12324);
                    int iM7096b4 = m7096b(egl10, eGLDisplay, eGLConfig, 12323);
                    int iM7096b5 = m7096b(egl10, eGLDisplay, eGLConfig, 12322);
                    int iM7096b6 = m7096b(egl10, eGLDisplay, eGLConfig, 12321);
                    if (iM7096b3 == 8 && iM7096b4 == 8 && iM7096b5 == 8 && iM7096b6 == 8) {
                        return eGLConfig;
                    }
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        public final int m7096b(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i11) {
            int[] iArr = this.f14176b;
            if (egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i11, iArr)) {
                return iArr[0];
            }
            return 0;
        }
    }

    public CircleGLCameraRenderer(Context context, CameraStateListener cameraStateListener, ChromaKey chromaKey) throws Throwable {
        this.f14163p = context;
        this.f14164q = chromaKey;
        this.f14154g = (WindowManager) context.getSystemService("window");
        m7088c(0.75f);
        this.f14165r = cameraStateListener;
    }

    /* JADX INFO: renamed from: a */
    public static Size m7085a() {
        String str = Build.MODEL;
        if (str.contains("G950") || str.contains("G955") || str.contains("SC-02J") || str.contains("SC-03J") || str.contains("SCV35") || str.contains("SCV36")) {
            return new Size(176, 144);
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static String m7086f(Context context, int i11) {
        if (context != null && i11 != -1) {
            try {
                InputStream inputStreamOpenRawResource = context.getResources().openRawResource(i11);
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        byte[] bArr = new byte[inputStreamOpenRawResource.available()];
                        inputStreamOpenRawResource.read(bArr);
                        byteArrayOutputStream.write(bArr);
                        byteArrayOutputStream.close();
                        inputStreamOpenRawResource.close();
                        String string = byteArrayOutputStream.toString(StandardCharsets.UTF_8);
                        byteArrayOutputStream.close();
                        inputStreamOpenRawResource.close();
                        return string;
                    } catch (Throwable th2) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    if (inputStreamOpenRawResource != null) {
                        try {
                            inputStreamOpenRawResource.close();
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                        }
                    }
                    throw th4;
                }
            } catch (IOException e2) {
                Log.m7176b("CircleGLCameraRenderer", "Load shader code error : " + e2);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final void m7087b() {
        Log.m7178d("CircleGLCameraRenderer", "closeCamera");
        synchronized (this.f14169v) {
            try {
                try {
                    Surface surface = this.f14162o;
                    if (surface != null) {
                        surface.release();
                        this.f14162o = null;
                    }
                    CameraDevice cameraDevice = this.f14156i;
                    if (cameraDevice != null) {
                        cameraDevice.close();
                        this.f14156i = null;
                    }
                    this.f14159l = null;
                } catch (Exception e2) {
                    Log.m7176b("CircleGLCameraRenderer", "Exception e : " + e2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Log.m7178d("CircleGLCameraRenderer", "stopBackgroundThread");
        HandlerThread handlerThread = this.f14160m;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        try {
            this.f14160m = null;
            synchronized (this.f14169v) {
                try {
                    this.f14161n = null;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        } catch (Exception e11) {
            Log.m7176b("CircleGLCameraRenderer", "Exception e : " + e11);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m7088c(float f11) throws Throwable {
        Object obj;
        Log.m7175a("CircleGLCameraRenderer", "createTexCoords:" + f11);
        Object obj2 = this.f14155h;
        synchronized (obj2) {
            try {
                float[] fArr = new float[360];
                float[] fArr2 = new float[360];
                float[] fArr3 = new float[360];
                float[] fArr4 = new float[360];
                float[] fArr5 = new float[360];
                float f12 = 0.0f;
                fArr5[0] = 0.0f;
                fArr5[1] = 0.0f;
                float f13 = 0.5f;
                fArr[0] = 0.5f;
                fArr[1] = 0.5f;
                fArr2[0] = 0.5f;
                fArr2[1] = 0.5f;
                fArr3[0] = 0.5f;
                fArr3[1] = 0.5f;
                fArr4[0] = 0.5f;
                fArr4[1] = 0.5f;
                int i11 = 2;
                int i12 = 0;
                while (i12 < 179) {
                    float f14 = (i12 / 178) * 2.0f * 3.1415927f;
                    float f15 = f12;
                    float f16 = f14 + 1.5707964f;
                    float f17 = 3.1415927f + f14;
                    float f18 = f13;
                    float f19 = f14 + 4.712389f;
                    int i13 = i11;
                    double d11 = f14;
                    float fCos = (((float) Math.cos(d11)) * 1.0f) + f15;
                    float fSin = (((float) Math.sin(d11)) * 1.0f) + f15;
                    fArr5[i13] = fCos;
                    int i14 = i13 + 1;
                    fArr5[i14] = fSin;
                    obj = obj2;
                    try {
                        float fCos2 = (((float) Math.cos(d11)) * 1.0f) + f15;
                        float fSin2 = (((float) Math.sin(d11)) * 1.0f) + f15;
                        fArr[i13] = ((fCos2 / 2.0f) * f11) + f18;
                        fArr[i14] = (fSin2 / 2.0f) + f18;
                        double d12 = f16;
                        float fCos3 = (((float) Math.cos(d12)) * 1.0f) + f15;
                        float fSin3 = (((float) Math.sin(d12)) * 1.0f) + f15;
                        fArr2[i13] = ((fCos3 / 2.0f) * f11) + f18;
                        fArr2[i14] = (fSin3 / 2.0f) + f18;
                        double d13 = f17;
                        float fCos4 = (((float) Math.cos(d13)) * 1.0f) + f15;
                        float fSin4 = (((float) Math.sin(d13)) * 1.0f) + f15;
                        fArr3[i13] = ((fCos4 / 2.0f) * f11) + f18;
                        fArr3[i14] = (fSin4 / 2.0f) + f18;
                        double d14 = f19;
                        float fCos5 = (((float) Math.cos(d14)) * 1.0f) + f15;
                        float fSin5 = (1.0f * ((float) Math.sin(d14))) + f15;
                        fArr4[i13] = ((fCos5 / 2.0f) * f11) + f18;
                        fArr4[i14] = (fSin5 / 2.0f) + f18;
                        i11 = i13 + 2;
                        i12++;
                        obj2 = obj;
                        f12 = f15;
                        f13 = f18;
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
                Object obj3 = obj2;
                FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(1440).order(ByteOrder.nativeOrder()).asFloatBuffer();
                this.f14150c = floatBufferAsFloatBuffer;
                floatBufferAsFloatBuffer.put(fArr5);
                this.f14150c.position(0);
                FloatBuffer floatBufferAsFloatBuffer2 = ByteBuffer.allocateDirect(1440).order(ByteOrder.nativeOrder()).asFloatBuffer();
                floatBufferAsFloatBuffer2.put(fArr);
                floatBufferAsFloatBuffer2.position(0);
                this.f14149b.put(0, floatBufferAsFloatBuffer2);
                FloatBuffer floatBufferAsFloatBuffer3 = ByteBuffer.allocateDirect(1440).order(ByteOrder.nativeOrder()).asFloatBuffer();
                floatBufferAsFloatBuffer3.put(fArr2);
                floatBufferAsFloatBuffer3.position(0);
                this.f14149b.put(90, floatBufferAsFloatBuffer3);
                FloatBuffer floatBufferAsFloatBuffer4 = ByteBuffer.allocateDirect(1440).order(ByteOrder.nativeOrder()).asFloatBuffer();
                floatBufferAsFloatBuffer4.put(fArr3);
                floatBufferAsFloatBuffer4.position(0);
                this.f14149b.put(180, floatBufferAsFloatBuffer4);
                FloatBuffer floatBufferAsFloatBuffer5 = ByteBuffer.allocateDirect(1440).order(ByteOrder.nativeOrder()).asFloatBuffer();
                floatBufferAsFloatBuffer5.put(fArr4);
                floatBufferAsFloatBuffer5.position(0);
                this.f14149b.put(270, floatBufferAsFloatBuffer5);
            } catch (Throwable th3) {
                th = th3;
                obj = obj2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final String m7089d() {
        CameraManager cameraManager = (CameraManager) this.f14163p.getSystemService("camera");
        try {
            for (String str : cameraManager.getCameraIdList()) {
                if (((Integer) cameraManager.getCameraCharacteristics(str).get(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
                    return str;
                }
            }
            return null;
        } catch (Exception e2) {
            Log.m7176b("CircleGLCameraRenderer", "Exception e : " + e2);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public final FloatBuffer m7090e() {
        int rotation = this.f14154g.getDefaultDisplay().getRotation();
        int i11 = this.f14163p.getResources().getConfiguration().orientation;
        int i12 = this.f14153f;
        SparseArray sparseArray = this.f14149b;
        if (i12 != 0) {
            if (i12 != 90) {
                if (i12 != 180) {
                    if (i12 == 270) {
                        if (rotation == 0) {
                            return (FloatBuffer) sparseArray.get(270);
                        }
                        if (rotation == 1) {
                            return (FloatBuffer) sparseArray.get(180);
                        }
                        if (rotation == 2) {
                            return (FloatBuffer) sparseArray.get(90);
                        }
                        if (rotation == 3) {
                            return (FloatBuffer) sparseArray.get(0);
                        }
                    }
                } else {
                    if (rotation == 0) {
                        return (FloatBuffer) sparseArray.get(180);
                    }
                    if (rotation == 1) {
                        return (FloatBuffer) sparseArray.get(270);
                    }
                    if (rotation == 2) {
                        return (FloatBuffer) sparseArray.get(0);
                    }
                    if (rotation == 3) {
                        return (FloatBuffer) sparseArray.get(90);
                    }
                }
            } else {
                if (rotation == 0) {
                    return (FloatBuffer) sparseArray.get(90);
                }
                if (rotation == 1) {
                    return (FloatBuffer) sparseArray.get(180);
                }
                if (rotation == 2) {
                    return (FloatBuffer) sparseArray.get(270);
                }
                if (rotation == 3) {
                    return (FloatBuffer) sparseArray.get(0);
                }
            }
        } else if (i11 == 1) {
            if (rotation == 0) {
                return (FloatBuffer) sparseArray.get(0);
            }
            if (rotation == 1) {
                return (FloatBuffer) sparseArray.get(90);
            }
            if (rotation == 2) {
                return (FloatBuffer) sparseArray.get(180);
            }
            if (rotation == 3) {
                return (FloatBuffer) sparseArray.get(270);
            }
        } else {
            if (rotation == 0) {
                return (FloatBuffer) sparseArray.get(180);
            }
            if (rotation == 1) {
                return (FloatBuffer) sparseArray.get(270);
            }
            if (rotation == 2) {
                return (FloatBuffer) sparseArray.get(0);
            }
            if (rotation == 3) {
                return (FloatBuffer) sparseArray.get(90);
            }
        }
        return (FloatBuffer) sparseArray.get(0);
    }

    /* JADX INFO: renamed from: g */
    public final void m7091g() {
        GLES20.glClear(16384);
        this.f14152e.updateTexImage();
        GLES20.glUseProgram(this.f14151d);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.f14148a[0]);
        GLES20.glUniform1i(this.f14168u, 0);
        synchronized (this.f14155h) {
            GLES20.glVertexAttribPointer(this.f14166s, 2, 5126, false, 0, (Buffer) this.f14150c);
            GLES20.glVertexAttribPointer(this.f14167t, 2, 5126, false, 0, (Buffer) m7090e());
            ChromaKey chromaKey = this.f14164q;
            if (chromaKey.f14134a) {
                int i11 = chromaKey.f14140g;
                if (i11 != -1) {
                    GLES20.glUniform3fv(i11, 1, chromaKey.f14138e, 0);
                }
                int i12 = chromaKey.f14141h;
                if (i12 != -1) {
                    GLES20.glUniform3fv(i12, 1, chromaKey.f14139f, 0);
                }
                int i13 = chromaKey.f14142i;
                if (i13 != -1) {
                    GLES20.glUniform1f(i13, 0.08f);
                }
            }
        }
        GLES20.glEnableVertexAttribArray(this.f14166s);
        GLES20.glEnableVertexAttribArray(this.f14167t);
        GLES20.glDrawArrays(6, 0, 180);
        GLES20.glFlush();
    }

    /* JADX INFO: renamed from: h */
    public final void m7092h(final int i11, final int i12) {
        Log.m7175a("CircleGLCameraRenderer", "onSurfaceChanged");
        ChromaKey chromaKey = this.f14164q;
        chromaKey.f14145l = i11;
        chromaKey.f14146m = i12;
        GLES20.glViewport(0, 0, i11, i12);
        Log.m7178d("CircleGLCameraRenderer", "startBackgroundThread");
        HandlerThread handlerThread = new HandlerThread("CameraThread");
        this.f14160m = handlerThread;
        handlerThread.start();
        synchronized (this.f14169v) {
            this.f14161n = new Handler(this.f14160m.getLooper());
        }
        synchronized (this.f14169v) {
            try {
                CameraManager cameraManager = (CameraManager) this.f14163p.getSystemService("camera");
                try {
                    String strM7089d = m7089d();
                    CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(strM7089d);
                    this.f14159l = cameraCharacteristics;
                    if (strM7089d != null && cameraCharacteristics != null) {
                        this.f14153f = ((Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION)).intValue();
                        if (this.f14163p.checkSelfPermission("android.permission.CAMERA") == 0) {
                            cameraManager.openCamera(strM7089d, new CameraDevice.StateCallback() { // from class: com.samsung.android.app.smartcapture.screenrecorder.profile.view.customview.CircleGLCameraRenderer.2
                                @Override // android.hardware.camera2.CameraDevice.StateCallback
                                public final void onDisconnected(CameraDevice cameraDevice) {
                                    Log.m7176b("CircleGLCameraRenderer", "onDisconnected");
                                    CircleGLCameraRenderer.this.m7087b();
                                }

                                @Override // android.hardware.camera2.CameraDevice.StateCallback
                                public final void onError(CameraDevice cameraDevice, int i13) {
                                    Log.m7176b("CircleGLCameraRenderer", "onError code = " + i13);
                                    CircleGLCameraRenderer circleGLCameraRenderer = CircleGLCameraRenderer.this;
                                    circleGLCameraRenderer.m7087b();
                                    ((ScreenRecorderController) circleGLCameraRenderer.f14165r).m7021j(false);
                                }

                                /* JADX WARN: Code duplicated, block: B:48:0x00ec A[Catch: Exception -> 0x0068, TryCatch #1 {Exception -> 0x0068, blocks: (B:13:0x0050, B:15:0x0062, B:18:0x006b, B:20:0x0070, B:22:0x007c, B:24:0x0082, B:32:0x00af, B:27:0x0089, B:31:0x0098, B:33:0x00b2, B:35:0x00b8, B:36:0x00bf, B:38:0x00c5, B:39:0x00d0, B:41:0x00d3, B:43:0x00df, B:45:0x00e5, B:53:0x00f9, B:48:0x00ec, B:50:0x00f2, B:55:0x00fe), top: B:75:0x0050 }] */
                                /* JADX WARN: Code duplicated, block: B:59:0x0116  */
                                /* JADX WARN: Code duplicated, block: B:60:0x011d  */
                                /* JADX WARN: Code duplicated, block: B:67:0x016f  */
                                /* JADX WARN: Instruction removed from duplicated block: B:60:0x011d, please report this as an issue */
                                @Override // android.hardware.camera2.CameraDevice.StateCallback
                                public final void onOpened(CameraDevice cameraDevice) throws Throwable {
                                    Size size;
                                    CaptureRequest.Builder builder;
                                    Log.m7175a("CircleGLCameraRenderer", "onOpened");
                                    final CircleGLCameraRenderer circleGLCameraRenderer = CircleGLCameraRenderer.this;
                                    circleGLCameraRenderer.f14156i = cameraDevice;
                                    if (circleGLCameraRenderer.f14152e == null) {
                                        Log.m7175a("CircleGLCameraRenderer", "mSTexture is null");
                                        return;
                                    }
                                    StringBuilder sb2 = new StringBuilder("previewCamera:surface:");
                                    int i13 = i11;
                                    sb2.append(i13);
                                    sb2.append(",");
                                    int i14 = i12;
                                    sb2.append(i14);
                                    Log.m7178d("CircleGLCameraRenderer", sb2.toString());
                                    CameraCharacteristics cameraCharacteristics2 = circleGLCameraRenderer.f14159l;
                                    if (cameraCharacteristics2 != null) {
                                        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics2.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                                        if (streamConfigurationMap != null) {
                                            try {
                                                Size sizeM7085a = CircleGLCameraRenderer.m7085a();
                                                ArrayList arrayList = new ArrayList();
                                                Size[] outputSizes = streamConfigurationMap.getOutputSizes(SurfaceTexture.class);
                                                if (outputSizes.length >= 1) {
                                                    int i15 = 0;
                                                    for (Size size2 : outputSizes) {
                                                        int width = size2.getWidth();
                                                        int height = size2.getHeight();
                                                        if (sizeM7085a == null || width != sizeM7085a.getWidth() || height != sizeM7085a.getHeight()) {
                                                            float f11 = height / width;
                                                            if (f11 >= 0.75f && f11 <= 1.0f) {
                                                                Log.m7178d("CircleGLCameraRenderer", "available : " + size2);
                                                                arrayList.add(size2);
                                                            }
                                                        }
                                                    }
                                                    if (!arrayList.isEmpty()) {
                                                        outputSizes = new Size[arrayList.size()];
                                                        for (int i16 = 0; i16 < arrayList.size(); i16++) {
                                                            outputSizes[i16] = (Size) arrayList.get(i16);
                                                        }
                                                    }
                                                    int length = outputSizes.length;
                                                    while (true) {
                                                        if (i15 >= length) {
                                                            size = outputSizes[outputSizes.length - 1];
                                                            break;
                                                        }
                                                        Size size3 = outputSizes[i15];
                                                        int width2 = size3.getWidth();
                                                        int height2 = size3.getHeight();
                                                        if (sizeM7085a != null) {
                                                            if (width2 != sizeM7085a.getWidth() || height2 != sizeM7085a.getHeight()) {
                                                                if (size3.getWidth() < i13) {
                                                                }
                                                                size = size3;
                                                                break;
                                                            }
                                                        } else {
                                                            if (size3.getWidth() < i13 && size3.getHeight() >= i14) {
                                                            }
                                                            size = size3;
                                                            break;
                                                        }
                                                        i15++;
                                                    }
                                                } else {
                                                    Log.m7176b("CircleGLCameraRenderer", "OutputSizes zero");
                                                }
                                            } catch (Exception e2) {
                                                Log.m7176b("CircleGLCameraRenderer", "Exception e : " + e2);
                                            }
                                        }
                                        if (size == null) {
                                            Log.m7176b("CircleGLCameraRenderer", "approximatedPreview:failed");
                                            return;
                                        }
                                        Log.m7178d("CircleGLCameraRenderer", "approximatedPreview:" + size);
                                        circleGLCameraRenderer.f14152e.setDefaultBufferSize(size.getWidth(), size.getHeight());
                                        circleGLCameraRenderer.m7088c(((float) size.getHeight()) / ((float) size.getWidth()));
                                        circleGLCameraRenderer.f14162o = new Surface(circleGLCameraRenderer.f14152e);
                                        try {
                                            circleGLCameraRenderer.f14158k = circleGLCameraRenderer.f14156i.createCaptureRequest(1);
                                        } catch (Exception e11) {
                                            Log.m7176b("CircleGLCameraRenderer", "Exception e : " + e11);
                                        }
                                        builder = circleGLCameraRenderer.f14158k;
                                        if (builder != null) {
                                            builder.addTarget(circleGLCameraRenderer.f14162o);
                                        }
                                        try {
                                            circleGLCameraRenderer.f14156i.createCaptureSession(Collections.singletonList(circleGLCameraRenderer.f14162o), new CameraCaptureSession.StateCallback() { // from class: com.samsung.android.app.smartcapture.screenrecorder.profile.view.customview.CircleGLCameraRenderer.3
                                                @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
                                                public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
                                                    Log.m7176b("CircleGLCameraRenderer", "onConfigureFailed");
                                                    CircleGLCameraRenderer circleGLCameraRenderer2 = CircleGLCameraRenderer.this;
                                                    circleGLCameraRenderer2.m7087b();
                                                    ((ScreenRecorderController) circleGLCameraRenderer2.f14165r).m7021j(false);
                                                }

                                                @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
                                                public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
                                                    Log.m7175a("CircleGLCameraRenderer", "onConfigured");
                                                    CircleGLCameraRenderer circleGLCameraRenderer2 = CircleGLCameraRenderer.this;
                                                    circleGLCameraRenderer2.f14157j = cameraCaptureSession;
                                                    if (circleGLCameraRenderer2.f14156i == null) {
                                                        Log.m7176b("CircleGLCameraRenderer", "updatePreview error, return");
                                                    } else {
                                                        CaptureRequest.Builder builder2 = circleGLCameraRenderer2.f14158k;
                                                        if (builder2 != null) {
                                                            builder2.set(CaptureRequest.CONTROL_MODE, 1);
                                                            try {
                                                                circleGLCameraRenderer2.f14157j.setRepeatingRequest(circleGLCameraRenderer2.f14158k.build(), null, circleGLCameraRenderer2.f14161n);
                                                            } catch (Exception e12) {
                                                                Log.m7176b("CircleGLCameraRenderer", "Exception e : " + e12);
                                                            }
                                                        }
                                                    }
                                                    ((ScreenRecorderController) circleGLCameraRenderer2.f14165r).m7021j(true);
                                                }
                                            }, circleGLCameraRenderer.f14161n);
                                        } catch (Exception e12) {
                                            Log.m7176b("CircleGLCameraRenderer", "Exception e : " + e12);
                                            return;
                                        }
                                    }
                                    Log.m7176b("CircleGLCameraRenderer", "camera characteristics is null");
                                    size = null;
                                    if (size == null) {
                                        Log.m7176b("CircleGLCameraRenderer", "approximatedPreview:failed");
                                        return;
                                    }
                                    Log.m7178d("CircleGLCameraRenderer", "approximatedPreview:" + size);
                                    circleGLCameraRenderer.f14152e.setDefaultBufferSize(size.getWidth(), size.getHeight());
                                    circleGLCameraRenderer.m7088c(((float) size.getHeight()) / ((float) size.getWidth()));
                                    circleGLCameraRenderer.f14162o = new Surface(circleGLCameraRenderer.f14152e);
                                    circleGLCameraRenderer.f14158k = circleGLCameraRenderer.f14156i.createCaptureRequest(1);
                                    builder = circleGLCameraRenderer.f14158k;
                                    if (builder != null) {
                                        builder.addTarget(circleGLCameraRenderer.f14162o);
                                    }
                                    circleGLCameraRenderer.f14156i.createCaptureSession(Collections.singletonList(circleGLCameraRenderer.f14162o), new CameraCaptureSession.StateCallback() { // from class: com.samsung.android.app.smartcapture.screenrecorder.profile.view.customview.CircleGLCameraRenderer.3
                                        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
                                        public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
                                            Log.m7176b("CircleGLCameraRenderer", "onConfigureFailed");
                                            CircleGLCameraRenderer circleGLCameraRenderer2 = CircleGLCameraRenderer.this;
                                            circleGLCameraRenderer2.m7087b();
                                            ((ScreenRecorderController) circleGLCameraRenderer2.f14165r).m7021j(false);
                                        }

                                        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
                                        public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
                                            Log.m7175a("CircleGLCameraRenderer", "onConfigured");
                                            CircleGLCameraRenderer circleGLCameraRenderer2 = CircleGLCameraRenderer.this;
                                            circleGLCameraRenderer2.f14157j = cameraCaptureSession;
                                            if (circleGLCameraRenderer2.f14156i == null) {
                                                Log.m7176b("CircleGLCameraRenderer", "updatePreview error, return");
                                            } else {
                                                CaptureRequest.Builder builder2 = circleGLCameraRenderer2.f14158k;
                                                if (builder2 != null) {
                                                    builder2.set(CaptureRequest.CONTROL_MODE, 1);
                                                    try {
                                                        circleGLCameraRenderer2.f14157j.setRepeatingRequest(circleGLCameraRenderer2.f14158k.build(), null, circleGLCameraRenderer2.f14161n);
                                                    } catch (Exception e13) {
                                                        Log.m7176b("CircleGLCameraRenderer", "Exception e : " + e13);
                                                    }
                                                }
                                            }
                                            ((ScreenRecorderController) circleGLCameraRenderer2.f14165r).m7021j(true);
                                        }
                                    }, circleGLCameraRenderer.f14161n);
                                }
                            }, this.f14161n);
                        }
                        return;
                    }
                    Log.m7176b("CircleGLCameraRenderer", "Camera characteristics is wrong");
                } catch (Exception e2) {
                    Log.m7176b("CircleGLCameraRenderer", "Exception e : " + e2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m7093i() {
        int[] iArr = new int[1];
        this.f14148a = iArr;
        GLES20.glGenTextures(1, iArr, 0);
        GLES20.glBindTexture(36197, this.f14148a[0]);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        GLES20.glTexParameteri(36197, 10241, 9728);
        GLES20.glTexParameteri(36197, 10240, 9728);
        this.f14152e = new SurfaceTexture(this.f14148a[0]);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        ChromaKey chromaKey = this.f14164q;
        int i11 = chromaKey.f14134a ? R.raw.video_preview_chromakey_vert_shader : R.raw.video_preview_vert_shader;
        Context context = this.f14163p;
        String strM7086f = m7086f(context, i11);
        String strM7086f2 = m7086f(context, chromaKey.f14134a ? R.raw.video_preview_chromakey_frag_shader : R.raw.video_preview_frag_shader);
        int iGlCreateShader = GLES20.glCreateShader(35633);
        GLES20.glShaderSource(iGlCreateShader, strM7086f);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr2 = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr2, 0);
        if (iArr2[0] == 0) {
            Log.m7176b("CircleGLCameraRenderer", "Could not compile vshader");
            Log.m7175a("CircleGLCameraRenderer", "Could not compile vshader:" + GLES20.glGetShaderInfoLog(iGlCreateShader));
            GLES20.glDeleteShader(iGlCreateShader);
            iGlCreateShader = 0;
        }
        int iGlCreateShader2 = GLES20.glCreateShader(35632);
        GLES20.glShaderSource(iGlCreateShader2, strM7086f2);
        GLES20.glCompileShader(iGlCreateShader2);
        GLES20.glGetShaderiv(iGlCreateShader2, 35713, iArr2, 0);
        if (iArr2[0] == 0) {
            Log.m7176b("CircleGLCameraRenderer", "Could not compile fshader");
            Log.m7175a("CircleGLCameraRenderer", "Could not compile fshader:" + GLES20.glGetShaderInfoLog(iGlCreateShader2));
            GLES20.glDeleteShader(iGlCreateShader2);
            iGlCreateShader2 = 0;
        }
        int iGlCreateProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(iGlCreateProgram, iGlCreateShader);
        GLES20.glAttachShader(iGlCreateProgram, iGlCreateShader2);
        GLES20.glLinkProgram(iGlCreateProgram);
        this.f14151d = iGlCreateProgram;
        if (iGlCreateProgram < 0) {
            Log.m7176b("CircleGLCameraRenderer", "Cannot load handles. There's no program handle.");
            return;
        }
        GLES20.glUseProgram(iGlCreateProgram);
        this.f14166s = GLES20.glGetAttribLocation(this.f14151d, "vPosition");
        this.f14167t = GLES20.glGetAttribLocation(this.f14151d, "vTexCoord");
        this.f14168u = GLES20.glGetUniformLocation(this.f14151d, "sTexture");
        int i12 = this.f14151d;
        if (chromaKey.f14134a) {
            if (i12 <= 0) {
                Log.m7176b("ChromaKey", "Wrong shader program handle.");
            } else {
                GLES20.glUseProgram(i12);
                chromaKey.f14140g = GLES20.glGetUniformLocation(i12, "uKeyColorHSVRangeMin");
                chromaKey.f14141h = GLES20.glGetUniformLocation(i12, "uKeyColorHSVRangeMax");
                chromaKey.f14142i = GLES20.glGetUniformLocation(i12, "uSmoothness");
                GLES20.glUseProgram(0);
                Log.m7178d("ChromaKey", "ChromaKey HSV color range handle min = " + chromaKey.f14140g);
                Log.m7178d("ChromaKey", "ChromaKey HSV color range handle max = " + chromaKey.f14141h);
                Log.m7178d("ChromaKey", "Smoothness handle = " + chromaKey.f14142i);
            }
        }
        GLES20.glUseProgram(0);
    }

    /* JADX INFO: renamed from: j */
    public final void m7094j() {
        try {
            Handler handler = this.f14161n;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.samsung.android.app.smartcapture.screenrecorder.profile.view.customview.CircleGLCameraRenderer.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        Log.m7178d("CircleGLCameraRenderer", ExtensionConst.VALUE_SCS_OP_CLOSE);
                        CircleGLCameraRenderer circleGLCameraRenderer = CircleGLCameraRenderer.this;
                        circleGLCameraRenderer.m7087b();
                        circleGLCameraRenderer.f14152e.release();
                        circleGLCameraRenderer.f14152e = null;
                        GLES20.glDeleteTextures(1, circleGLCameraRenderer.f14148a, 0);
                    }
                });
            }
        } catch (Exception e2) {
            Log.m7176b("CircleGLCameraRenderer", "Exception e : " + e2);
        }
    }
}
