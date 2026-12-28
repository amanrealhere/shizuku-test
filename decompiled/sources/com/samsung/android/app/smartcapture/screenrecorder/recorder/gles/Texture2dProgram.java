package com.samsung.android.app.smartcapture.screenrecorder.recorder.gles;

import android.opengl.GLES20;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class Texture2dProgram {

    /* JADX INFO: renamed from: a */
    public final int f14425a;

    /* JADX INFO: renamed from: b */
    public final int f14426b;

    /* JADX INFO: renamed from: c */
    public final int f14427c;

    /* JADX INFO: renamed from: d */
    public final int f14428d;

    /* JADX INFO: renamed from: e */
    public final int f14429e;

    /* JADX INFO: renamed from: f */
    public final int f14430f;

    /* JADX INFO: renamed from: g */
    public final int f14431g;

    /* JADX INFO: renamed from: h */
    public final int f14432h;

    /* JADX INFO: renamed from: i */
    public final int f14433i;

    /* JADX INFO: renamed from: j */
    public final float[] f14434j;

    /* JADX INFO: renamed from: k */
    public final float[] f14435k;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.screenrecorder.recorder.gles.Texture2dProgram$1 */
    public static /* synthetic */ class C24361 {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f14436a;

        static {
            int[] iArr = new int[ProgramType.values().length];
            f14436a = iArr;
            try {
                iArr[ProgramType.TEXTURE_EXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ProgramType {
        private static final /* synthetic */ ProgramType[] $VALUES;
        public static final ProgramType TEXTURE_EXT;

        static {
            ProgramType programType = new ProgramType("TEXTURE_EXT", 0);
            TEXTURE_EXT = programType;
            $VALUES = new ProgramType[]{programType};
        }

        public static ProgramType valueOf(String str) {
            return (ProgramType) Enum.valueOf(ProgramType.class, str);
        }

        public static ProgramType[] values() {
            return (ProgramType[]) $VALUES.clone();
        }
    }

    public Texture2dProgram(ProgramType programType) {
        int iM7165d;
        int iGlCreateProgram;
        float[] fArr = new float[9];
        this.f14434j = fArr;
        if (C24361.f14436a[programType.ordinal()] != 1) {
            throw new RuntimeException("Unhandled type " + programType);
        }
        this.f14433i = 36197;
        int iM7165d2 = GlUtil.m7165d(35633, "uniform mat4 uMVPMatrix;\nuniform mat4 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_Position = uMVPMatrix * aPosition;\n    vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}\n");
        if (iM7165d2 == 0 || (iM7165d = GlUtil.m7165d(35632, "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n    gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n")) == 0) {
            iGlCreateProgram = 0;
        } else {
            iGlCreateProgram = GLES20.glCreateProgram();
            GlUtil.m7162a("glCreateProgram");
            if (iGlCreateProgram == 0) {
                Log.e("FlexModeRecordingGLES", "Could not create program");
            }
            GLES20.glAttachShader(iGlCreateProgram, iM7165d2);
            GlUtil.m7162a("glAttachShader");
            GLES20.glAttachShader(iGlCreateProgram, iM7165d);
            GlUtil.m7162a("glAttachShader");
            GLES20.glLinkProgram(iGlCreateProgram);
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
            if (iArr[0] != 1) {
                Log.e("FlexModeRecordingGLES", "Could not link program: ");
                Log.e("FlexModeRecordingGLES", GLES20.glGetProgramInfoLog(iGlCreateProgram));
                GLES20.glDeleteProgram(iGlCreateProgram);
                iGlCreateProgram = 0;
            }
        }
        this.f14425a = iGlCreateProgram;
        if (iGlCreateProgram == 0) {
            throw new RuntimeException("Unable to create program");
        }
        Log.d("FlexModeRecordingGLES", "Created program " + this.f14425a + " (" + programType + ")");
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.f14425a, "aPosition");
        this.f14431g = iGlGetAttribLocation;
        GlUtil.m7163b(iGlGetAttribLocation, "aPosition");
        int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(this.f14425a, "aTextureCoord");
        this.f14432h = iGlGetAttribLocation2;
        GlUtil.m7163b(iGlGetAttribLocation2, "aTextureCoord");
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.f14425a, "uMVPMatrix");
        this.f14426b = iGlGetUniformLocation;
        GlUtil.m7163b(iGlGetUniformLocation, "uMVPMatrix");
        int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(this.f14425a, "uTexMatrix");
        this.f14427c = iGlGetUniformLocation2;
        GlUtil.m7163b(iGlGetUniformLocation2, "uTexMatrix");
        int iGlGetUniformLocation3 = GLES20.glGetUniformLocation(this.f14425a, "uKernel");
        this.f14428d = iGlGetUniformLocation3;
        if (iGlGetUniformLocation3 < 0) {
            this.f14428d = -1;
            this.f14429e = -1;
            this.f14430f = -1;
            return;
        }
        int iGlGetUniformLocation4 = GLES20.glGetUniformLocation(this.f14425a, "uTexOffset");
        this.f14429e = iGlGetUniformLocation4;
        GlUtil.m7163b(iGlGetUniformLocation4, "uTexOffset");
        int iGlGetUniformLocation5 = GLES20.glGetUniformLocation(this.f14425a, "uColorAdjust");
        this.f14430f = iGlGetUniformLocation5;
        GlUtil.m7163b(iGlGetUniformLocation5, "uColorAdjust");
        System.arraycopy(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f}, 0, fArr, 0, 9);
        float f11 = 1.0f / 256;
        float f12 = -f11;
        this.f14435k = new float[]{f12, f12, 0.0f, f12, f11, f12, f12, 0.0f, 0.0f, 0.0f, f11, 0.0f, f12, f11, 0.0f, f11, f11, f11};
    }
}
