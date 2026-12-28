package p081d2;

import androidx.lifecycle.EnumC0553o;

/* JADX INFO: renamed from: d2.l2 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC3769l2 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f20107a;

    static {
        int[] iArr = new int[EnumC0553o.values().length];
        try {
            iArr[EnumC0553o.ON_CREATE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC0553o.ON_START.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EnumC0553o.ON_STOP.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[EnumC0553o.ON_DESTROY.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[EnumC0553o.ON_PAUSE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[EnumC0553o.ON_RESUME.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[EnumC0553o.ON_ANY.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        f20107a = iArr;
    }
}
