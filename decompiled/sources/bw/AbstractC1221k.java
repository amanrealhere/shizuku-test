package bw;

import lu.EnumC6855d;
import pw.EnumC8301e1;
import pw.EnumC8328q0;
import pw.EnumC8331s;
import pw.EnumC8333t;
import pw.EnumC8342x0;
import pw.EnumC8343y;

/* JADX INFO: renamed from: bw.k */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC1221k {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f5126a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int[] f5127b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int[] f5128c;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int[] f5129d;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int[] f5130e;

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int[] f5131f;

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ int[] f5132g;

    static {
        int[] iArr = new int[EnumC8342x0.values().length];
        try {
            iArr[EnumC8342x0.IN.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC8342x0.OUT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EnumC8342x0.INV.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f5126a = iArr;
        int[] iArr2 = new int[EnumC8328q0.values().length];
        try {
            iArr2[EnumC8328q0.IN.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[EnumC8328q0.OUT.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[EnumC8328q0.INV.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[EnumC8328q0.STAR.ordinal()] = 4;
        } catch (NoSuchFieldError unused7) {
        }
        f5127b = iArr2;
        int[] iArr3 = new int[EnumC8301e1.values().length];
        try {
            iArr3[EnumC8301e1.LANGUAGE_VERSION.ordinal()] = 1;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr3[EnumC8301e1.COMPILER_VERSION.ordinal()] = 2;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr3[EnumC8301e1.API_VERSION.ordinal()] = 3;
        } catch (NoSuchFieldError unused10) {
        }
        f5128c = iArr3;
        int[] iArr4 = new int[EnumC6855d.values().length];
        try {
            iArr4[EnumC6855d.WARNING.ordinal()] = 1;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr4[EnumC6855d.ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr4[EnumC6855d.HIDDEN.ordinal()] = 3;
        } catch (NoSuchFieldError unused13) {
        }
        f5129d = iArr4;
        int[] iArr5 = new int[EnumC8331s.values().length];
        try {
            iArr5[EnumC8331s.RETURNS_CONSTANT.ordinal()] = 1;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            iArr5[EnumC8331s.CALLS.ordinal()] = 2;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            iArr5[EnumC8331s.RETURNS_NOT_NULL.ordinal()] = 3;
        } catch (NoSuchFieldError unused16) {
        }
        f5130e = iArr5;
        int[] iArr6 = new int[EnumC8333t.values().length];
        try {
            iArr6[EnumC8333t.AT_MOST_ONCE.ordinal()] = 1;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            iArr6[EnumC8333t.EXACTLY_ONCE.ordinal()] = 2;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            iArr6[EnumC8333t.AT_LEAST_ONCE.ordinal()] = 3;
        } catch (NoSuchFieldError unused19) {
        }
        f5131f = iArr6;
        int[] iArr7 = new int[EnumC8343y.values().length];
        try {
            iArr7[EnumC8343y.TRUE.ordinal()] = 1;
        } catch (NoSuchFieldError unused20) {
        }
        try {
            iArr7[EnumC8343y.FALSE.ordinal()] = 2;
        } catch (NoSuchFieldError unused21) {
        }
        try {
            iArr7[EnumC8343y.NULL.ordinal()] = 3;
        } catch (NoSuchFieldError unused22) {
        }
        f5132g = iArr7;
    }
}
