package p100dr;

import p126ep.EnumC4287b;

/* JADX INFO: renamed from: dr.p */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC4028p {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f20865a;

    static {
        int[] iArr = new int[EnumC4287b.values().length];
        try {
            iArr[EnumC4287b.DEGRADED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC4287b.ENFORCEMENT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f20865a = iArr;
    }
}
