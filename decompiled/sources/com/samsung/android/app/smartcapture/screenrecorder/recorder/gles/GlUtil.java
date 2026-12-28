package com.samsung.android.app.smartcapture.screenrecorder.recorder.gles;

import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Log;
import com.samsung.android.ocr.AbstractC2834b;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes.dex */
public abstract class GlUtil {

    /* JADX INFO: renamed from: a */
    public static final float[] f14421a;

    static {
        float[] fArr = new float[16];
        f14421a = fArr;
        Matrix.setIdentityM(fArr, 0);
    }

    /* JADX INFO: renamed from: a */
    public static void m7162a(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError == 0) {
            return;
        }
        StringBuilder sbM8500q = AbstractC2834b.m8500q(str, ": glError 0x");
        sbM8500q.append(Integer.toHexString(iGlGetError));
        String string = sbM8500q.toString();
        Log.e("FlexModeRecordingGLES", string);
        throw new RuntimeException(string);
    }

    /* JADX INFO: renamed from: b */
    public static void m7163b(int i11, String str) {
        if (i11 < 0) {
            throw new RuntimeException(AbstractC2834b.m8493j("Unable to locate '", str, "' in program"));
        }
    }

    /* JADX INFO: renamed from: c */
    public static FloatBuffer m7164c(float[] fArr) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(fArr.length * 4);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer = byteBufferAllocateDirect.asFloatBuffer();
        floatBufferAsFloatBuffer.put(fArr);
        floatBufferAsFloatBuffer.position(0);
        return floatBufferAsFloatBuffer;
    }

    /* JADX INFO: renamed from: d */
    public static int m7165d(int i11, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i11);
        m7162a("glCreateShader type=" + i11);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        Log.e("FlexModeRecordingGLES", "Could not compile shader " + i11 + ":");
        StringBuilder sb2 = new StringBuilder(" ");
        sb2.append(GLES20.glGetShaderInfoLog(iGlCreateShader));
        Log.e("FlexModeRecordingGLES", sb2.toString());
        GLES20.glDeleteShader(iGlCreateShader);
        return 0;
    }
}
