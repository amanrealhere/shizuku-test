package o50;

import android.graphics.Bitmap;

/* JADX INFO: renamed from: o50.h */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC7826h {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f32638a;

    static {
        int[] iArr = new int[Bitmap.Config.values().length];
        f32638a = iArr;
        try {
            iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f32638a[Bitmap.Config.ALPHA_8.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
