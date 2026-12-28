package p275l2;

import android.graphics.Canvas;
import android.graphics.NinePatch;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.fonts.Font;

/* JADX INFO: renamed from: l2.f */
/* JADX INFO: loaded from: classes.dex */
public final class C6529f {

    /* JADX INFO: renamed from: a */
    public static final C6529f f28619a = new C6529f();

    /* JADX INFO: renamed from: a */
    public final void m14568a(Canvas canvas, int[] iArr, int i11, float[] fArr, int i12, int i13, Font font, Paint paint) {
        canvas.drawGlyphs(iArr, i11, fArr, i12, i13, font, paint);
    }

    /* JADX INFO: renamed from: b */
    public final void m14569b(Canvas canvas, NinePatch ninePatch, Rect rect, Paint paint) {
        canvas.drawPatch(ninePatch, rect, paint);
    }

    /* JADX INFO: renamed from: c */
    public final void m14570c(Canvas canvas, NinePatch ninePatch, RectF rectF, Paint paint) {
        canvas.drawPatch(ninePatch, rectF, paint);
    }
}
