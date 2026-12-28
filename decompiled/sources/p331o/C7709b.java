package p331o;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;
import kotlin.jvm.internal.AbstractC6405j;
import p083d4.AbstractC3904q;
import p083d4.C3902p;
import p310n.C7425b;
import p578y9.AbstractC12415gb;
import p578y9.AbstractC12522mb;

/* JADX INFO: renamed from: o.b */
/* JADX INFO: loaded from: classes.dex */
public final class C7709b extends AbstractC12415gb {

    /* JADX INFO: renamed from: a */
    public final int f32194a;

    /* JADX INFO: renamed from: b */
    public final C7708a f32195b;

    /* JADX INFO: renamed from: c */
    public final C7425b f32196c;

    /* JADX INFO: renamed from: d */
    public final Drawable f32197d;

    public C7709b(int i11, C7708a c7708a, C7425b c7425b, Drawable drawable) {
        this.f32194a = i11;
        this.f32195b = c7708a;
        this.f32196c = c7425b;
        this.f32197d = drawable;
    }

    @Override // p578y9.AbstractC12415gb
    /* JADX INFO: renamed from: a */
    public final boolean mo16258a(View view) {
        AbstractC6405j.m14278f(view, "view");
        Context context = view.getContext();
        AbstractC6405j.m14275c(context);
        if (!AbstractC3904q.m11329b(view, this.f32194a, (C3902p) this.f32195b.mo15950a(context), null, null, 1)) {
            return false;
        }
        view.setClipToOutline(true);
        view.setBackgroundTintList(ColorStateList.valueOf(this.f32196c.mo15950a(context).intValue()));
        return true;
    }

    @Override // p578y9.AbstractC12415gb
    /* JADX INFO: renamed from: b */
    public final void mo16259b(View view) {
        AbstractC6405j.m14278f(view, "view");
        boolean z9 = AbstractC3904q.f20478a;
        AbstractC12522mb.m22034e(view, null);
        view.setBackgroundTintList(null);
        Drawable drawable = this.f32197d;
        if (drawable != null) {
            view.setBackground(drawable);
        }
    }

    public final boolean equals(Object obj) {
        Object obj2 = 1;
        if (this != obj) {
            if (!(obj instanceof C7709b)) {
                return false;
            }
            C7709b c7709b = (C7709b) obj;
            if (this.f32194a != c7709b.f32194a || !this.f32195b.equals(c7709b.f32195b) || !this.f32196c.equals(c7709b.f32196c) || !AbstractC6405j.m14274b(this.f32197d, c7709b.f32197d) || !obj2.equals(obj2)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = (this.f32196c.hashCode() + ((this.f32195b.hashCode() + (Integer.hashCode(this.f32194a) * 31)) * 31)) * 31;
        Drawable drawable = this.f32197d;
        int iHashCode2 = (iHashCode + (drawable == null ? 0 : drawable.hashCode())) * 31;
        Integer num = 1;
        return num.hashCode() + iHashCode2;
    }

    public final String toString() {
        return "SemBlurInfoStateCanvas(blurMode=" + this.f32194a + ", colorCurvePreset=" + this.f32195b + ", blurBackgroundColor=" + this.f32196c + ", nonBlurBackground=" + this.f32197d + ", useTypeCanvasBlur=" + ((Object) 1) + ')';
    }
}
