package p087d8;

import p048c8.EnumC1585i;

/* JADX INFO: renamed from: d8.b */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC3956b {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f20576a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int[] f20577b;

    static {
        int[] iArr = new int[EnumC1585i.values().length];
        f20577b = iArr;
        try {
            iArr[EnumC1585i.MASK_MODE_NONE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f20577b[EnumC1585i.MASK_MODE_SUBTRACT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f20577b[EnumC1585i.MASK_MODE_INTERSECT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f20577b[EnumC1585i.MASK_MODE_ADD.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        int[] iArr2 = new int[EnumC3961g.values().length];
        f20576a = iArr2;
        try {
            iArr2[EnumC3961g.SHAPE.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f20576a[EnumC3961g.PRE_COMP.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f20576a[EnumC3961g.SOLID.ordinal()] = 3;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            f20576a[EnumC3961g.IMAGE.ordinal()] = 4;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            f20576a[EnumC3961g.NULL.ordinal()] = 5;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            f20576a[EnumC3961g.TEXT.ordinal()] = 6;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            f20576a[EnumC3961g.UNKNOWN.ordinal()] = 7;
        } catch (NoSuchFieldError unused11) {
        }
    }
}
