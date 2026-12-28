package p275l2;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: renamed from: l2.e */
/* JADX INFO: loaded from: classes.dex */
public final class C6528e {

    /* JADX INFO: renamed from: a */
    public static final C6528e f28618a = new C6528e();

    /* JADX INFO: renamed from: a */
    public final boolean m14565a(Canvas canvas, float f11, float f12, float f13, float f14) {
        return canvas.quickReject(f11, f12, f13, f14);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m14566b(Canvas canvas, Path path) {
        return canvas.quickReject(path);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m14567c(Canvas canvas, RectF rectF) {
        return canvas.quickReject(rectF);
    }
}
