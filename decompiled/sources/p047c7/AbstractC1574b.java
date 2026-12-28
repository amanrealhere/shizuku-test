package p047c7;

import p606z6.EnumC13067z;

/* JADX INFO: renamed from: c7.b */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1574b {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f6437a;

    static {
        int[] iArr = new int[EnumC13067z.values().length];
        f6437a = iArr;
        try {
            iArr[EnumC13067z.NOT_REQUIRED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f6437a[EnumC13067z.CONNECTED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f6437a[EnumC13067z.UNMETERED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f6437a[EnumC13067z.NOT_ROAMING.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f6437a[EnumC13067z.METERED.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
