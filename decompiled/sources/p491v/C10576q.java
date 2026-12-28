package p491v;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import java.util.WeakHashMap;
import p036bq.C1194e;
import p083d4.AbstractC3880h0;
import p083d4.AbstractC3892l0;
import p083d4.AbstractC3898n0;
import p179h.AbstractC5200a;
import p306m8.C7238b;

/* JADX INFO: renamed from: v.q */
/* JADX INFO: loaded from: classes.dex */
public final class C10576q {

    /* JADX INFO: renamed from: a */
    public final View f42263a;

    /* JADX INFO: renamed from: b */
    public final C10596u f42264b = C10596u.m19902a();

    /* JADX INFO: renamed from: c */
    public C1194e f42265c;

    /* JADX INFO: renamed from: d */
    public C1194e f42266d;

    /* JADX INFO: renamed from: e */
    public C1194e f42267e;

    public C10576q(View view) {
        this.f42263a = view;
    }

    /* JADX INFO: renamed from: a */
    public final void m19859a() {
        View view = this.f42263a;
        Drawable background = view.getBackground();
        if (background != null) {
            if (this.f42265c != null) {
                if (this.f42267e == null) {
                    this.f42267e = new C1194e();
                }
                C1194e c1194e = this.f42267e;
                c1194e.f5080c = null;
                c1194e.f5079b = false;
                c1194e.f5081d = null;
                c1194e.f5078a = false;
                WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                ColorStateList colorStateListM11272b = AbstractC3880h0.m11272b(view);
                if (colorStateListM11272b != null) {
                    c1194e.f5079b = true;
                    c1194e.f5080c = colorStateListM11272b;
                }
                PorterDuff.Mode modeM11273c = AbstractC3880h0.m11273c(view);
                if (modeM11273c != null) {
                    c1194e.f5078a = true;
                    c1194e.f5081d = modeM11273c;
                }
                if (c1194e.f5079b || c1194e.f5078a) {
                    C10596u.m19904d(background, c1194e, view.getDrawableState());
                    return;
                }
            }
            C1194e c1194e2 = this.f42266d;
            if (c1194e2 != null) {
                C10596u.m19904d(background, c1194e2, view.getDrawableState());
                return;
            }
            C1194e c1194e3 = this.f42265c;
            if (c1194e3 != null) {
                C10596u.m19904d(background, c1194e3, view.getDrawableState());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final ColorStateList m19860b() {
        C1194e c1194e = this.f42266d;
        if (c1194e != null) {
            return (ColorStateList) c1194e.f5080c;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final PorterDuff.Mode m19861c() {
        C1194e c1194e = this.f42266d;
        if (c1194e != null) {
            return (PorterDuff.Mode) c1194e.f5081d;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final void m19862d(AttributeSet attributeSet, int i11) {
        View view = this.f42263a;
        Context context = view.getContext();
        int[] iArr = AbstractC5200a.f24255D;
        C7238b c7238bM15540C = C7238b.m15540C(context, attributeSet, iArr, i11);
        TypedArray typedArray = (TypedArray) c7238bM15540C.f30698c;
        View view2 = this.f42263a;
        Context context2 = view2.getContext();
        TypedArray typedArray2 = (TypedArray) c7238bM15540C.f30698c;
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        AbstractC3892l0.m11302b(view2, context2, iArr, attributeSet, typedArray2, i11, 0);
        try {
            if (typedArray.hasValue(0)) {
                typedArray.getResourceId(0, -1);
                C10596u c10596u = this.f42264b;
                view.getContext();
                synchronized (c10596u) {
                    synchronized (c10596u.f42337a) {
                    }
                }
            }
            if (typedArray.hasValue(1)) {
                AbstractC3880h0.m11276f(view, c7238bM15540C.m15565r(1));
            }
            if (typedArray.hasValue(2)) {
                AbstractC3880h0.m11277g(view, AbstractC10518e1.m19806b(typedArray.getInt(2, -1), null));
            }
            c7238bM15540C.m15545F();
        } catch (Throwable th2) {
            c7238bM15540C.m15545F();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m19863e() {
        m19865g(null);
        m19859a();
    }

    /* JADX INFO: renamed from: f */
    public final void m19864f(int i11) {
        C10596u c10596u = this.f42264b;
        if (c10596u != null) {
            this.f42263a.getContext();
            synchronized (c10596u) {
                synchronized (c10596u.f42337a) {
                }
            }
        }
        m19865g(null);
        m19859a();
    }

    /* JADX INFO: renamed from: g */
    public final void m19865g(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f42265c == null) {
                this.f42265c = new C1194e();
            }
            C1194e c1194e = this.f42265c;
            c1194e.f5080c = colorStateList;
            c1194e.f5079b = true;
        } else {
            this.f42265c = null;
        }
        m19859a();
    }

    /* JADX INFO: renamed from: h */
    public final void m19866h(ColorStateList colorStateList) {
        if (this.f42266d == null) {
            this.f42266d = new C1194e();
        }
        C1194e c1194e = this.f42266d;
        c1194e.f5080c = colorStateList;
        c1194e.f5079b = true;
        m19859a();
    }

    /* JADX INFO: renamed from: i */
    public final void m19867i(PorterDuff.Mode mode) {
        if (this.f42266d == null) {
            this.f42266d = new C1194e();
        }
        C1194e c1194e = this.f42266d;
        c1194e.f5081d = mode;
        c1194e.f5078a = true;
        m19859a();
    }
}
