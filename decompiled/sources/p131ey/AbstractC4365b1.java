package p131ey;

import p106dy.EnumC4052c;

/* JADX INFO: renamed from: ey.b1 */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC4365b1 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f21753a;

    static {
        int[] iArr = new int[EnumC4052c.values().length];
        try {
            iArr[EnumC4052c.SUSPEND.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC4052c.DROP_LATEST.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EnumC4052c.DROP_OLDEST.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f21753a = iArr;
    }
}
