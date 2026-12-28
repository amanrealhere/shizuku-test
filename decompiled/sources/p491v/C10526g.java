package p491v;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.samsung.android.app.smartcapture.R;
import p464u.AbstractC9955s;
import p464u.C9957u;
import p464u.MenuC9947k;
import p464u.SubMenuC9939c0;
import p468u3.AbstractC10017a;
import t00.C9699a;

/* JADX INFO: renamed from: v.g */
/* JADX INFO: loaded from: classes.dex */
public final class C10526g extends C9957u {

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ int f42057r = 0;

    /* JADX INFO: renamed from: s */
    public final View f42058s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ C10551l f42059t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10526g(C10551l c10551l, Context context, MenuC9947k menuC9947k, View view) {
        super(context, menuC9947k, view, true, R.attr.actionOverflowMenuStyle, 0);
        this.f42059t = c10551l;
        this.f40805f = 8388613;
        C9699a c9699a = new C9699a(9, c10551l, view);
        this.f40807h = c9699a;
        AbstractC9955s abstractC9955s = this.f40808i;
        if (abstractC9955s != null) {
            abstractC9955s.mo19197f(c9699a);
        }
        this.f42058s = view;
        if (AbstractC10017a.m19285a()) {
            this.f40810k = true;
        }
    }

    @Override // p464u.C9957u
    /* JADX INFO: renamed from: c */
    public final void mo19247c() {
        switch (this.f42057r) {
            case 0:
                C10551l c10551l = this.f42059t;
                c10551l.f42137o2 = false;
                C10551l.m19824n(this.f42058s, false);
                c10551l.f42134l2 = null;
                c10551l.getClass();
                super.mo19247c();
                break;
            default:
                C10551l c10551l2 = this.f42059t;
                c10551l2.f42137o2 = false;
                C10551l.m19824n(this.f42058s, false);
                MenuC9947k menuC9947k = c10551l2.f42126c;
                if (menuC9947k != null) {
                    menuC9947k.m19226c(true);
                }
                c10551l2.f42133k2 = null;
                super.mo19247c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10526g(C10551l c10551l, Context context, SubMenuC9939c0 subMenuC9939c0, View view) {
        View view2;
        super(context, subMenuC9939c0, view, false, R.attr.actionOverflowMenuStyle, 0);
        this.f42059t = c10551l;
        this.f40813n = true;
        AbstractC9955s abstractC9955s = this.f40808i;
        if (abstractC9955s != null) {
            abstractC9955s.mo19199k(true);
        }
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getConfiguration().screenHeightDp <= 441 ? resources.getDimensionPixelSize(R.dimen.sesl_action_bar_overflow_popup_offset_y_small_height) : 0;
        if (dimensionPixelSize != 0) {
            this.f40814o = dimensionPixelSize;
            this.f40815p = true;
            AbstractC9955s abstractC9955s2 = this.f40808i;
            if (abstractC9955s2 != null) {
                abstractC9955s2.mo19207s(dimensionPixelSize);
            }
        }
        if ((subMenuC9939c0.f40713A.f40786x & 32) == 32) {
            view2 = view;
        } else {
            View view3 = c10551l.f42117L;
            view2 = view3 == null ? (View) c10551l.f42116H : view3;
            this.f40804e = view2;
        }
        C9699a c9699a = new C9699a(9, c10551l, view2);
        this.f40807h = c9699a;
        AbstractC9955s abstractC9955s3 = this.f40808i;
        if (abstractC9955s3 != null) {
            abstractC9955s3.mo19197f(c9699a);
        }
        this.f42058s = view2;
        if (AbstractC10017a.m19285a()) {
            this.f40810k = true;
        }
    }
}
