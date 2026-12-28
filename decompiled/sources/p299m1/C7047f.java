package p299m1;

import android.graphics.Bitmap;

/* JADX INFO: renamed from: m1.f */
/* JADX INFO: loaded from: classes.dex */
public final class C7047f {

    /* JADX INFO: renamed from: a */
    public final Bitmap f30157a;

    public C7047f(Bitmap bitmap) {
        this.f30157a = bitmap;
    }

    /* JADX INFO: renamed from: a */
    public final int m15287a() {
        Bitmap.Config config = this.f30157a.getConfig();
        if (config == Bitmap.Config.ALPHA_8) {
            return 1;
        }
        if (config == Bitmap.Config.RGB_565) {
            return 2;
        }
        if (config == Bitmap.Config.ARGB_4444) {
            return 0;
        }
        if (config == Bitmap.Config.RGBA_F16) {
            return 3;
        }
        return config == Bitmap.Config.HARDWARE ? 4 : 0;
    }
}
