package p137f3;

import p043c3.EnumC1521g;

/* JADX INFO: renamed from: f3.f */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC4540f {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f22219a;

    static {
        int[] iArr = new int[EnumC1521g.values().length];
        f22219a = iArr;
        try {
            iArr[EnumC1521g.FIXED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f22219a[EnumC1521g.WRAP_CONTENT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f22219a[EnumC1521g.MATCH_PARENT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f22219a[EnumC1521g.MATCH_CONSTRAINT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
