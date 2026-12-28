package p559xq;

import p403qr.EnumC8645m;

/* JADX INFO: renamed from: xq.f */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC12066f {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f45919a;

    static {
        int[] iArr = new int[EnumC8645m.values().length];
        try {
            iArr[EnumC8645m.SHUTDOWN.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC8645m.TRANSIENT_FAILURE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EnumC8645m.IDLE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[EnumC8645m.CONNECTING.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[EnumC8645m.READY.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f45919a = iArr;
    }
}
