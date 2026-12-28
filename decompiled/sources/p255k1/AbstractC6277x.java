package p255k1;

import p494v2.EnumC10649j;

/* JADX INFO: renamed from: k1.x */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC6277x {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f27744a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int[] f27745b;

    static {
        int[] iArr = new int[EnumC10649j.values().length];
        try {
            iArr[EnumC10649j.Ltr.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC10649j.Rtl.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f27744a = iArr;
        int[] iArr2 = new int[EnumC6272s.values().length];
        try {
            iArr2[EnumC6272s.Active.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[EnumC6272s.ActiveParent.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[EnumC6272s.Captured.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[EnumC6272s.Inactive.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        f27745b = iArr2;
    }
}
