package p565xw;

import p432rv.EnumC9237z;

/* JADX INFO: renamed from: xw.l */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC12145l {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f46078a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int[] f46079b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int[] f46080c;

    static {
        int[] iArr = new int[EnumC9237z.values().length];
        f46080c = iArr;
        try {
            iArr[EnumC9237z.FINAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f46080c[EnumC9237z.SEALED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f46080c[EnumC9237z.OPEN.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f46080c[EnumC9237z.ABSTRACT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        int[] iArr2 = new int[EnumC12146m.values().length];
        f46079b = iArr2;
        try {
            iArr2[EnumC12146m.OVERRIDABLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f46079b[EnumC12146m.CONFLICT.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f46079b[EnumC12146m.INCOMPATIBLE.ordinal()] = 3;
        } catch (NoSuchFieldError unused7) {
        }
        int[] iArr3 = new int[EnumC12140g.values().length];
        f46078a = iArr3;
        try {
            iArr3[EnumC12140g.OVERRIDABLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            f46078a[EnumC12140g.INCOMPATIBLE.ordinal()] = 2;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            f46078a[EnumC12140g.UNKNOWN.ordinal()] = 3;
        } catch (NoSuchFieldError unused10) {
        }
    }
}
