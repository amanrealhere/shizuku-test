package p331o;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import kotlin.jvm.internal.AbstractC6405j;
import p083d4.AbstractC3904q;
import p083d4.C3902p;
import p310n.C7425b;
import p578y9.AbstractC12415gb;
import p578y9.AbstractC12522mb;

/* JADX INFO: renamed from: o.d */
/* JADX INFO: loaded from: classes.dex */
public final class C7711d extends AbstractC12415gb {

    /* JADX INFO: renamed from: a */
    public final int f32208a;

    /* JADX INFO: renamed from: b */
    public final Float f32209b;

    /* JADX INFO: renamed from: c */
    public final C7708a f32210c;

    /* JADX INFO: renamed from: d */
    public final C7425b f32211d;

    /* JADX INFO: renamed from: e */
    public final Drawable f32212e;

    public C7711d(int i11, Float f11, C7708a c7708a, C7425b c7425b, Drawable drawable) {
        this.f32208a = i11;
        this.f32209b = f11;
        this.f32210c = c7708a;
        this.f32211d = c7425b;
        this.f32212e = drawable;
    }

    @Override // p578y9.AbstractC12415gb
    /* JADX INFO: renamed from: a */
    public final boolean mo16258a(View view) {
        AbstractC6405j.m14278f(view, "view");
        Context context = view.getContext();
        AbstractC6405j.m14275c(context);
        C3902p c3902p = (C3902p) this.f32210c.mo15950a(context);
        Integer numMo15950a = this.f32211d.mo15950a(context);
        boolean z9 = AbstractC3904q.f20478a;
        boolean zM11329b = AbstractC3904q.m11329b(view, this.f32208a, c3902p, numMo15950a, this.f32209b, 0);
        view.setClipToOutline(true);
        return zM11329b;
    }

    @Override // p578y9.AbstractC12415gb
    /* JADX INFO: renamed from: b */
    public final void mo16259b(View view) {
        AbstractC6405j.m14278f(view, "view");
        boolean z9 = AbstractC3904q.f20478a;
        AbstractC12522mb.m22034e(view, null);
        Drawable drawable = this.f32212e;
        if (drawable != null) {
            view.setBackground(drawable);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7711d)) {
            return false;
        }
        C7711d c7711d = (C7711d) obj;
        return this.f32208a == c7711d.f32208a && AbstractC6405j.m14274b(this.f32209b, c7711d.f32209b) && AbstractC6405j.m14274b(this.f32210c, c7711d.f32210c) && AbstractC6405j.m14274b(this.f32211d, c7711d.f32211d) && AbstractC6405j.m14274b(this.f32212e, c7711d.f32212e);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f32208a) * 31;
        Float f11 = this.f32209b;
        int iHashCode2 = (this.f32210c.hashCode() + ((iHashCode + (f11 == null ? 0 : f11.hashCode())) * 31)) * 31;
        C7425b c7425b = this.f32211d;
        int iHashCode3 = (iHashCode2 + (c7425b == null ? 0 : c7425b.hashCode())) * 31;
        Drawable drawable = this.f32212e;
        return iHashCode3 + (drawable != null ? drawable.hashCode() : 0);
    }

    public final String toString() {
        return "SemBlurInfoStateWindow(blurMode=" + this.f32208a + ", cornerRadius=" + this.f32209b + ", colorCurvePreset=" + this.f32210c + ", blurBackgroundColor=" + this.f32211d + ", nonBlurBackground=" + this.f32212e + ')';
    }
}
