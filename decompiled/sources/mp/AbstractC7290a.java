package mp;

import bo.EnumC1170n;

/* JADX INFO: renamed from: mp.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC7290a {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f30826a;

    static {
        int[] iArr = new int[EnumC1170n.values().length];
        try {
            iArr[EnumC1170n.RESPONSE_CHUNK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC1170n.SETUP_ACK.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EnumC1170n.ATTESTATION.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f30826a = iArr;
    }
}
