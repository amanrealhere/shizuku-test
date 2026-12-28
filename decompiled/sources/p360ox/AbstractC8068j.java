package p360ox;

import p295lx.EnumC6981c1;

/* JADX INFO: renamed from: ox.j */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC8068j {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f34129a;

    static {
        int[] iArr = new int[EnumC6981c1.values().length];
        try {
            iArr[EnumC6981c1.INVARIANT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC6981c1.IN_VARIANCE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EnumC6981c1.OUT_VARIANCE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f34129a = iArr;
    }
}
