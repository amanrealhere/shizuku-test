package p117ea;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.samsung.android.ocr.AbstractC2834b;
import p496v4.C10683a;

/* JADX INFO: renamed from: ea.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4220a {

    /* JADX INFO: renamed from: a */
    public static final LinearInterpolator f21339a = new LinearInterpolator();

    /* JADX INFO: renamed from: b */
    public static final C10683a f21340b = new C10683a(1);

    /* JADX INFO: renamed from: c */
    public static final C10683a f21341c = new C10683a(0);

    /* JADX INFO: renamed from: d */
    public static final C10683a f21342d = new C10683a(C10683a.f42668e);

    /* JADX INFO: renamed from: e */
    public static final DecelerateInterpolator f21343e = new DecelerateInterpolator();

    /* JADX INFO: renamed from: a */
    public static float m11687a(float f11, float f12, float f13) {
        return AbstractC2834b.m8484a(f12, f11, f13, f11);
    }

    /* JADX INFO: renamed from: b */
    public static float m11688b(float f11, float f12, float f13, float f14, float f15) {
        if (f15 <= f13) {
            return f11;
        }
        return f15 >= f14 ? f12 : m11687a(f11, f12, (f15 - f13) / (f14 - f13));
    }

    /* JADX INFO: renamed from: c */
    public static int m11689c(float f11, int i11, int i12) {
        return Math.round(f11 * (i12 - i11)) + i11;
    }
}
