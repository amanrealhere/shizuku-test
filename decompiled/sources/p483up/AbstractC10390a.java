package p483up;

import p616zn.EnumC13150e;

/* JADX INFO: renamed from: up.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC10390a {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f41616a;

    static {
        int[] iArr = new int[EnumC13150e.values().length];
        try {
            iArr[EnumC13150e.ATTESTATION_MODE_UNATTESTED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC13150e.ATTESTATION_MODE_ATTESTED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f41616a = iArr;
    }
}
