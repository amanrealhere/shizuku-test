package p430rr;

import p403qr.EnumC8614c;

/* JADX INFO: renamed from: rr.m */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC9056m {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f37586a;

    static {
        int[] iArr = new int[EnumC8614c.values().length];
        f37586a = iArr;
        try {
            iArr[EnumC8614c.ERROR.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f37586a[EnumC8614c.WARNING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f37586a[EnumC8614c.INFO.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
