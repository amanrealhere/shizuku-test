package p275l2;

import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.graphics.text.MeasuredText;

/* JADX INFO: renamed from: l2.d */
/* JADX INFO: loaded from: classes.dex */
public final class C6527d {

    /* JADX INFO: renamed from: a */
    public static final C6527d f28617a = new C6527d();

    /* JADX INFO: renamed from: a */
    public final void m14556a(Canvas canvas) {
        canvas.disableZ();
    }

    /* JADX INFO: renamed from: b */
    public final void m14557b(Canvas canvas, int i11, BlendMode blendMode) {
        canvas.drawColor(i11, blendMode);
    }

    /* JADX INFO: renamed from: c */
    public final void m14558c(Canvas canvas, long j11) {
        canvas.drawColor(j11);
    }

    /* JADX INFO: renamed from: d */
    public final void m14559d(Canvas canvas, long j11, BlendMode blendMode) {
        canvas.drawColor(j11, blendMode);
    }

    /* JADX INFO: renamed from: e */
    public final void m14560e(Canvas canvas, RectF rectF, float f11, float f12, RectF rectF2, float f13, float f14, Paint paint) {
        canvas.drawDoubleRoundRect(rectF, f11, f12, rectF2, f13, f14, paint);
    }

    /* JADX INFO: renamed from: f */
    public final void m14561f(Canvas canvas, RectF rectF, float[] fArr, RectF rectF2, float[] fArr2, Paint paint) {
        canvas.drawDoubleRoundRect(rectF, fArr, rectF2, fArr2, paint);
    }

    /* JADX INFO: renamed from: g */
    public final void m14562g(Canvas canvas, RenderNode renderNode) {
        canvas.drawRenderNode(renderNode);
    }

    /* JADX INFO: renamed from: h */
    public final void m14563h(Canvas canvas, MeasuredText measuredText, int i11, int i12, int i13, int i14, float f11, float f12, boolean z9, Paint paint) {
        canvas.drawTextRun(measuredText, i11, i12, i13, i14, f11, f12, z9, paint);
    }

    /* JADX INFO: renamed from: i */
    public final void m14564i(Canvas canvas) {
        canvas.enableZ();
    }
}
