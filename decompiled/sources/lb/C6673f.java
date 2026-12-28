package lb;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import p191hb.C5375g;
import p191hb.C5381m;

/* JADX INFO: renamed from: lb.f */
/* JADX INFO: loaded from: classes.dex */
public final class C6673f extends C5375g {

    /* JADX INFO: renamed from: r */
    public final RectF f29127r;

    public C6673f(C5381m c5381m, RectF rectF) {
        super(c5381m);
        this.f29127r = rectF;
    }

    @Override // p191hb.C5375g, android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        C6674g c6674g = new C6674g(this);
        c6674g.f29129w2 = this;
        c6674g.invalidateSelf();
        return c6674g;
    }

    public C6673f(C6673f c6673f) {
        super(c6673f);
        this.f29127r = c6673f.f29127r;
    }
}
