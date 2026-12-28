package p202hx;

import p295lx.EnumC6981c1;
import p432rv.EnumC9199g;
import p432rv.EnumC9237z;
import pw.EnumC8297d0;
import pw.EnumC8310h1;
import pw.EnumC8313j;
import pw.EnumC8328q0;
import pw.EnumC8342x0;

/* JADX INFO: renamed from: hx.y */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC5514y {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f25349a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int[] f25350b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int[] f25351c;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int[] f25352d;

    static {
        int[] iArr = new int[EnumC8297d0.values().length];
        try {
            iArr[EnumC8297d0.FINAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC8297d0.OPEN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EnumC8297d0.ABSTRACT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[EnumC8297d0.SEALED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f25349a = iArr;
        int[] iArr2 = new int[EnumC9237z.values().length];
        try {
            iArr2[EnumC9237z.FINAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[EnumC9237z.OPEN.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[EnumC9237z.ABSTRACT.ordinal()] = 3;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[EnumC9237z.SEALED.ordinal()] = 4;
        } catch (NoSuchFieldError unused8) {
        }
        int[] iArr3 = new int[EnumC8310h1.values().length];
        try {
            iArr3[EnumC8310h1.INTERNAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr3[EnumC8310h1.PRIVATE.ordinal()] = 2;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr3[EnumC8310h1.PRIVATE_TO_THIS.ordinal()] = 3;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr3[EnumC8310h1.PROTECTED.ordinal()] = 4;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr3[EnumC8310h1.PUBLIC.ordinal()] = 5;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr3[EnumC8310h1.LOCAL.ordinal()] = 6;
        } catch (NoSuchFieldError unused14) {
        }
        int[] iArr4 = new int[EnumC8313j.values().length];
        try {
            iArr4[EnumC8313j.CLASS.ordinal()] = 1;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            iArr4[EnumC8313j.INTERFACE.ordinal()] = 2;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            iArr4[EnumC8313j.ENUM_CLASS.ordinal()] = 3;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            iArr4[EnumC8313j.ENUM_ENTRY.ordinal()] = 4;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            iArr4[EnumC8313j.ANNOTATION_CLASS.ordinal()] = 5;
        } catch (NoSuchFieldError unused19) {
        }
        try {
            iArr4[EnumC8313j.OBJECT.ordinal()] = 6;
        } catch (NoSuchFieldError unused20) {
        }
        try {
            iArr4[EnumC8313j.COMPANION_OBJECT.ordinal()] = 7;
        } catch (NoSuchFieldError unused21) {
        }
        f25350b = iArr4;
        int[] iArr5 = new int[EnumC9199g.values().length];
        try {
            iArr5[EnumC9199g.CLASS.ordinal()] = 1;
        } catch (NoSuchFieldError unused22) {
        }
        try {
            iArr5[EnumC9199g.INTERFACE.ordinal()] = 2;
        } catch (NoSuchFieldError unused23) {
        }
        try {
            iArr5[EnumC9199g.ENUM_CLASS.ordinal()] = 3;
        } catch (NoSuchFieldError unused24) {
        }
        try {
            iArr5[EnumC9199g.ENUM_ENTRY.ordinal()] = 4;
        } catch (NoSuchFieldError unused25) {
        }
        try {
            iArr5[EnumC9199g.ANNOTATION_CLASS.ordinal()] = 5;
        } catch (NoSuchFieldError unused26) {
        }
        try {
            iArr5[EnumC9199g.OBJECT.ordinal()] = 6;
        } catch (NoSuchFieldError unused27) {
        }
        int[] iArr6 = new int[EnumC8342x0.values().length];
        try {
            iArr6[EnumC8342x0.IN.ordinal()] = 1;
        } catch (NoSuchFieldError unused28) {
        }
        try {
            iArr6[EnumC8342x0.OUT.ordinal()] = 2;
        } catch (NoSuchFieldError unused29) {
        }
        try {
            iArr6[EnumC8342x0.INV.ordinal()] = 3;
        } catch (NoSuchFieldError unused30) {
        }
        f25351c = iArr6;
        int[] iArr7 = new int[EnumC8328q0.values().length];
        try {
            iArr7[EnumC8328q0.IN.ordinal()] = 1;
        } catch (NoSuchFieldError unused31) {
        }
        try {
            iArr7[EnumC8328q0.OUT.ordinal()] = 2;
        } catch (NoSuchFieldError unused32) {
        }
        try {
            iArr7[EnumC8328q0.INV.ordinal()] = 3;
        } catch (NoSuchFieldError unused33) {
        }
        try {
            iArr7[EnumC8328q0.STAR.ordinal()] = 4;
        } catch (NoSuchFieldError unused34) {
        }
        f25352d = iArr7;
        int[] iArr8 = new int[EnumC6981c1.values().length];
        try {
            iArr8[EnumC6981c1.IN_VARIANCE.ordinal()] = 1;
        } catch (NoSuchFieldError unused35) {
        }
        try {
            iArr8[EnumC6981c1.OUT_VARIANCE.ordinal()] = 2;
        } catch (NoSuchFieldError unused36) {
        }
        try {
            iArr8[EnumC6981c1.INVARIANT.ordinal()] = 3;
        } catch (NoSuchFieldError unused37) {
        }
    }
}
