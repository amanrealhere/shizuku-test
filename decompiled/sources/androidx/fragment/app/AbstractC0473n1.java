package androidx.fragment.app;

import androidx.lifecycle.EnumC0555p;

/* JADX INFO: renamed from: androidx.fragment.app.n1 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0473n1 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f2018a;

    static {
        int[] iArr = new int[EnumC0555p.values().length];
        f2018a = iArr;
        try {
            iArr[EnumC0555p.RESUMED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f2018a[EnumC0555p.STARTED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f2018a[EnumC0555p.CREATED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f2018a[EnumC0555p.INITIALIZED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
