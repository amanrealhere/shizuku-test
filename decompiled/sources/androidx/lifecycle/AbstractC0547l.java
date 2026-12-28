package androidx.lifecycle;

/* JADX INFO: renamed from: androidx.lifecycle.l */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0547l {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f2164a;

    static {
        int[] iArr = new int[EnumC0555p.values().length];
        try {
            iArr[EnumC0555p.CREATED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC0555p.STARTED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EnumC0555p.RESUMED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[EnumC0555p.DESTROYED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[EnumC0555p.INITIALIZED.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f2164a = iArr;
    }
}
