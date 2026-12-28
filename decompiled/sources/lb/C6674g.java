package lb;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import p191hb.C5377i;

/* JADX INFO: renamed from: lb.g */
/* JADX INFO: loaded from: classes.dex */
public final class C6674g extends C5377i {

    /* JADX INFO: renamed from: x2 */
    public static final /* synthetic */ int f29128x2 = 0;

    /* JADX INFO: renamed from: w2 */
    public C6673f f29129w2;

    @Override // p191hb.C5377i
    /* JADX INFO: renamed from: c */
    public final void mo12875c(Canvas canvas) {
        if (this.f29129w2.f29127r.isEmpty()) {
            super.mo12875c(canvas);
            return;
        }
        canvas.save();
        canvas.clipOutRect(this.f29129w2.f29127r);
        super.mo12875c(canvas);
        canvas.restore();
    }

    @Override // p191hb.C5377i, android.graphics.drawable.Drawable
    public final Drawable mutate() {
        this.f29129w2 = new C6673f(this.f29129w2);
        return this;
    }

    /* JADX INFO: renamed from: p */
    public final void m14775p(float f11, float f12, float f13, float f14) {
        RectF rectF = this.f29129w2.f29127r;
        if (f11 == rectF.left && f12 == rectF.top && f13 == rectF.right && f14 == rectF.bottom) {
            return;
        }
        rectF.set(f11, f12, f13, f14);
        invalidateSelf();
    }
}
