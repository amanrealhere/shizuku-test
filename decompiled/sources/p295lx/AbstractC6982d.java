package p295lx;

import p360ox.EnumC8069k;

/* JADX INFO: renamed from: lx.d */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC6982d {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f30055a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int[] f30056b;

    static {
        int[] iArr = new int[EnumC8069k.values().length];
        try {
            iArr[EnumC8069k.INV.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC8069k.OUT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EnumC8069k.IN.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f30055a = iArr;
        int[] iArr2 = new int[EnumC6995j0.values().length];
        try {
            iArr2[EnumC6995j0.CHECK_ONLY_LOWER.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[EnumC6995j0.CHECK_SUBTYPE_AND_LOWER.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[EnumC6995j0.SKIP_LOWER.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        f30056b = iArr2;
    }
}
