package com.samsung.android.app.smartcapture.screenrecorder.recorder.gles;

import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes.dex */
public class Drawable2d {

    /* JADX INFO: renamed from: g */
    public static final FloatBuffer f14405g = GlUtil.m7164c(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});

    /* JADX INFO: renamed from: h */
    public static final FloatBuffer f14406h = GlUtil.m7164c(new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f});

    /* JADX INFO: renamed from: a */
    public final FloatBuffer f14407a;

    /* JADX INFO: renamed from: b */
    public final FloatBuffer f14408b;

    /* JADX INFO: renamed from: c */
    public final int f14409c;

    /* JADX INFO: renamed from: d */
    public final int f14410d;

    /* JADX INFO: renamed from: e */
    public final int f14411e;

    /* JADX INFO: renamed from: f */
    public final int f14412f;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.screenrecorder.recorder.gles.Drawable2d$1 */
    public static /* synthetic */ class C24351 {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f14413a;

        static {
            int[] iArr = new int[Prefab.values().length];
            f14413a = iArr;
            try {
                iArr[Prefab.FULL_RECTANGLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Prefab {
        private static final /* synthetic */ Prefab[] $VALUES;
        public static final Prefab FULL_RECTANGLE;

        static {
            Prefab prefab = new Prefab("FULL_RECTANGLE", 0);
            FULL_RECTANGLE = prefab;
            $VALUES = new Prefab[]{prefab};
        }

        public static Prefab valueOf(String str) {
            return (Prefab) Enum.valueOf(Prefab.class, str);
        }

        public static Prefab[] values() {
            return (Prefab[]) $VALUES.clone();
        }
    }

    public Drawable2d(Prefab prefab) {
        if (C24351.f14413a[prefab.ordinal()] != 1) {
            throw new RuntimeException("Unknown shape " + prefab);
        }
        this.f14407a = f14405g;
        this.f14408b = f14406h;
        this.f14410d = 2;
        this.f14411e = 2 * 4;
        this.f14409c = 8 / 2;
        this.f14412f = 8;
    }

    /* JADX INFO: renamed from: a */
    public FloatBuffer mo7158a() {
        return this.f14408b;
    }
}
