package p275l2;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;

/* JADX INFO: renamed from: l2.c */
/* JADX INFO: loaded from: classes.dex */
public final class C6526c {

    /* JADX INFO: renamed from: a */
    public static final C6526c f28616a = new C6526c();

    /* JADX INFO: renamed from: a */
    public final boolean m14551a(Canvas canvas, Path path) {
        return canvas.clipOutPath(path);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m14552b(Canvas canvas, float f11, float f12, float f13, float f14) {
        return canvas.clipOutRect(f11, f12, f13, f14);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m14553c(Canvas canvas, int i11, int i12, int i13, int i14) {
        return canvas.clipOutRect(i11, i12, i13, i14);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m14554d(Canvas canvas, Rect rect) {
        return canvas.clipOutRect(rect);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m14555e(Canvas canvas, RectF rectF) {
        return canvas.clipOutRect(rectF);
    }
}
