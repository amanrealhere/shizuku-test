package p572y2;

import android.content.Context;
import android.view.View;
import android.view.Window;
import kotlin.jvm.functions.Function2;
import p003a2.C0056t;
import p081d2.AbstractC3722a;
import p450t0.C9619a1;
import p450t0.C9629d;
import p450t0.C9641g1;
import p450t0.C9663o;
import p450t0.C9664o0;

/* JADX INFO: renamed from: y2.j */
/* JADX INFO: loaded from: classes.dex */
public final class C12253j extends AbstractC3722a {

    /* JADX INFO: renamed from: L */
    public final Window f46461L;

    /* JADX INFO: renamed from: M */
    public final C9619a1 f46462M;

    /* JADX INFO: renamed from: Q */
    public boolean f46463Q;

    /* JADX INFO: renamed from: V1 */
    public boolean f46464V1;

    public C12253j(Context context, Window window) {
        super(context);
        this.f46461L = window;
        this.f46462M = C9629d.m18748F(AbstractC12252i.f46460a, C9664o0.f39924f);
    }

    @Override // p081d2.AbstractC3722a
    /* JADX INFO: renamed from: a */
    public final void mo11007a(C9663o c9663o, int i11) {
        c9663o.m18844R(1735448596);
        if ((((c9663o.m18863h(this) ? 4 : 2) | i11) & 3) == 2 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            ((Function2) this.f46462M.getValue()).invoke(c9663o, 0);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C0056t(this, i11, 15);
        }
    }

    @Override // p081d2.AbstractC3722a
    /* JADX INFO: renamed from: e */
    public final void mo11011e(int i11, int i12, int i13, int i14, boolean z9) {
        View childAt;
        super.mo11011e(i11, i12, i13, i14, z9);
        if (this.f46463Q || (childAt = getChildAt(0)) == null) {
            return;
        }
        this.f46461L.setLayout(childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
    }

    @Override // p081d2.AbstractC3722a
    /* JADX INFO: renamed from: f */
    public final void mo11012f(int i11, int i12) {
        if (this.f46463Q) {
            super.mo11012f(i11, i12);
            return;
        }
        super.mo11012f(View.MeasureSpec.makeMeasureSpec(Math.round(getContext().getResources().getConfiguration().screenWidthDp * getContext().getResources().getDisplayMetrics().density), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(Math.round(getContext().getResources().getConfiguration().screenHeightDp * getContext().getResources().getDisplayMetrics().density), Integer.MIN_VALUE));
    }

    @Override // p081d2.AbstractC3722a
    public final boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f46464V1;
    }
}
