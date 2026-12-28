package p430rr;

import p403qr.EnumC8645m;

/* JADX INFO: renamed from: rr.n3 */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC9067n3 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f37627a;

    static {
        int[] iArr = new int[EnumC8645m.values().length];
        f37627a = iArr;
        try {
            iArr[EnumC8645m.IDLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f37627a[EnumC8645m.CONNECTING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f37627a[EnumC8645m.READY.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f37627a[EnumC8645m.TRANSIENT_FAILURE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
