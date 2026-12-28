package p546xa;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.C0436e0;
import com.google.android.material.oneui.floatingactioncontainer.FloatingToolbarLayout;
import com.samsung.android.app.smartcapture.R;
import p359ow.C8056e;
import p491v.C10605v3;

/* JADX INFO: renamed from: xa.p0 */
/* JADX INFO: loaded from: classes.dex */
public final class C11995p0 extends C8056e {

    /* JADX INFO: renamed from: H */
    public int f45633H;

    /* JADX INFO: renamed from: L */
    public int f45634L;

    /* JADX INFO: renamed from: M */
    public int f45635M;

    /* JADX INFO: renamed from: Q */
    public int f45636Q;

    /* JADX INFO: renamed from: X */
    public int f45637X;

    /* JADX INFO: renamed from: Y */
    public Configuration f45638Y;

    /* JADX INFO: renamed from: c */
    public final FloatingToolbarLayout f45639c;

    /* JADX INFO: renamed from: d */
    public final Context f45640d;

    /* JADX INFO: renamed from: e */
    public int f45641e;

    /* JADX INFO: renamed from: f */
    public int f45642f;

    /* JADX INFO: renamed from: s */
    public int f45643s;

    public C11995p0(FloatingToolbarLayout floatingToolbarLayout) {
        super(24, (Object) null);
        this.f45639c = floatingToolbarLayout;
        Context context = floatingToolbarLayout.getContext();
        this.f45640d = context;
        this.f45641e = context.getResources().getDimensionPixelSize(R.dimen.sesl_projection_bg_text_menu_start_padding_inset);
        this.f45642f = context.getResources().getDimensionPixelSize(R.dimen.sesl_projection_bg_icon_menu_start_padding_inset);
        this.f45643s = context.getResources().getDimensionPixelSize(R.dimen.sesl_projection_bg_menu_end_padding_inset);
        context.getResources().getDimensionPixelSize(R.dimen.sesl_projection_bg_text_menu_end_padding_inset);
        this.f45633H = context.getResources().getDimensionPixelSize(R.dimen.sesl_projection_bg_menu_more_icon_start_padding_inset);
        this.f45634L = context.getResources().getDimensionPixelSize(R.dimen.sesl_projection_bg_menu_more_icon_end_padding_inset);
        this.f45635M = context.getResources().getDimensionPixelSize(R.dimen.sesl_projection_bg_navup_start_padding);
        this.f45636Q = context.getResources().getDimensionPixelSize(R.dimen.sesl_projection_bg_toolbar_component_height);
        this.f45637X = context.getResources().getDimensionPixelSize(R.dimen.sesl_projection_bg_single_custom_menu_icon_item_delta);
        this.f45638Y = context.getResources().getConfiguration();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0010  */
    /* JADX INFO: renamed from: V */
    public final ActionMenuView m21407V() {
        ActionMenuView actionMenuView;
        FloatingToolbarLayout floatingToolbarLayout = this.f45639c;
        if (floatingToolbarLayout.f7103n3) {
            ActionBarContextView actionModeBarView = floatingToolbarLayout.getActionModeBarView();
            if (actionModeBarView != null) {
                actionMenuView = actionModeBarView.f926c;
            } else {
                actionMenuView = null;
            }
        } else {
            Toolbar toolbar$material_release = floatingToolbarLayout.getToolbar$material_release();
            if (toolbar$material_release != null) {
                actionMenuView = toolbar$material_release.f1197a;
            } else {
                actionMenuView = null;
            }
        }
        if (actionMenuView == null || actionMenuView.getChildCount() == 0) {
            return null;
        }
        return actionMenuView;
    }

    /* JADX INFO: renamed from: W */
    public final View m21408W() {
        FloatingToolbarLayout floatingToolbarLayout = this.f45639c;
        if (!floatingToolbarLayout.f7103n3) {
            Toolbar toolbar$material_release = floatingToolbarLayout.getToolbar$material_release();
            View navButtonView = toolbar$material_release != null ? toolbar$material_release.getNavButtonView() : null;
            if (navButtonView == null || navButtonView.getParent() == null) {
                return null;
            }
            return navButtonView;
        }
        ActionBarContextView actionModeBarView = floatingToolbarLayout.getActionModeBarView();
        View view = actionModeBarView != null ? actionModeBarView.f922Q : null;
        if (view == null || view.getVisibility() != 0 || view.getParent() == null) {
            return null;
        }
        return view;
    }

    @Override // p546xa.InterfaceC11968c
    /* JADX INFO: renamed from: b */
    public final void mo21376b(Configuration configuration) {
        if (configuration == null || this.f45638Y.densityDpi == configuration.densityDpi) {
            return;
        }
        Context context = this.f45640d;
        this.f45641e = context.getResources().getDimensionPixelSize(R.dimen.sesl_projection_bg_text_menu_start_padding_inset);
        this.f45642f = context.getResources().getDimensionPixelSize(R.dimen.sesl_projection_bg_icon_menu_start_padding_inset);
        this.f45643s = context.getResources().getDimensionPixelSize(R.dimen.sesl_projection_bg_menu_end_padding_inset);
        context.getResources().getDimensionPixelSize(R.dimen.sesl_projection_bg_text_menu_end_padding_inset);
        this.f45633H = context.getResources().getDimensionPixelSize(R.dimen.sesl_projection_bg_menu_more_icon_start_padding_inset);
        this.f45634L = context.getResources().getDimensionPixelSize(R.dimen.sesl_projection_bg_menu_more_icon_end_padding_inset);
        this.f45635M = context.getResources().getDimensionPixelSize(R.dimen.sesl_projection_bg_navup_start_padding);
        this.f45636Q = context.getResources().getDimensionPixelSize(R.dimen.sesl_projection_bg_toolbar_component_height);
        this.f45637X = context.getResources().getDimensionPixelSize(R.dimen.sesl_projection_bg_single_custom_menu_icon_item_delta);
        this.f45638Y = configuration;
    }

    @Override // p546xa.InterfaceC11968c
    /* JADX INFO: renamed from: c */
    public final Rect mo21377c(EnumC11966b enumC11966b) {
        int i11;
        int i12;
        int i13 = AbstractC11993o0.f45616a[enumC11966b.ordinal()];
        if (i13 == 1) {
            View viewM21408W = m21408W();
            if (viewM21408W == null) {
                return new Rect();
            }
            int height = (viewM21408W.getHeight() - this.f45636Q) / 2;
            return new Rect(this.f45635M, height, 0, height);
        }
        if (i13 == 2) {
            return new Rect();
        }
        if (i13 != 3) {
            throw new C0436e0(7);
        }
        ActionMenuView actionMenuViewM21407V = m21407V();
        Rect rect = null;
        if (actionMenuViewM21407V == null) {
            actionMenuViewM21407V = null;
        }
        if (actionMenuViewM21407V != null) {
            if (actionMenuViewM21407V.getChildCount() > 0) {
                View childAt = actionMenuViewM21407V.getChildAt(0);
                ActionMenuItemView actionMenuItemView = childAt instanceof ActionMenuItemView ? (ActionMenuItemView) childAt : null;
                View childAt2 = actionMenuViewM21407V.getChildAt(actionMenuViewM21407V.getChildCount() - 1);
                ActionMenuItemView actionMenuItemView2 = childAt2 instanceof ActionMenuItemView ? (ActionMenuItemView) childAt2 : null;
                boolean zM626f = actionMenuItemView != null ? actionMenuItemView.m626f() : false;
                boolean zM626f2 = actionMenuItemView2 != null ? actionMenuItemView2.m626f() : false;
                int height2 = (actionMenuViewM21407V.getHeight() - this.f45636Q) / 2;
                if (actionMenuViewM21407V.getChildCount() == 1 && actionMenuViewM21407V.m660q()) {
                    i11 = this.f45633H;
                } else {
                    i11 = zM626f ? this.f45641e : this.f45642f;
                }
                if (actionMenuViewM21407V.m660q()) {
                    i12 = this.f45634L;
                } else {
                    i12 = zM626f2 ? this.f45643s : this.f45643s;
                }
                if (actionMenuViewM21407V.getChildCount() == 1 && !actionMenuViewM21407V.m660q() && actionMenuViewM21407V.getChildAt(0).getWidth() == this.f45636Q && !(actionMenuViewM21407V.getChildAt(0) instanceof ActionMenuItemView)) {
                    int i14 = this.f45637X;
                    i11 += i14;
                    i12 += i14;
                }
                rect = new Rect(i11, height2, i12, height2);
            }
            if (rect != null) {
                return rect;
            }
        }
        return new Rect();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014 A[EDGE_INSN: B:7:0x0014->B:17:0x0036 BREAK  A[LOOP:0: B:11:0x001d->B:16:0x0033]] */
    @Override // p359ow.C8056e, p546xa.InterfaceC11968c
    /* JADX INFO: renamed from: d */
    public final View mo17157d(EnumC11966b enumC11966b) {
        View view;
        View viewM21408W = m21408W();
        FloatingToolbarLayout floatingToolbarLayout = this.f45639c;
        if (!floatingToolbarLayout.f7103n3) {
            Toolbar toolbar$material_release = floatingToolbarLayout.getToolbar$material_release();
            if (toolbar$material_release == null) {
                view = null;
                break;
            }
            int i11 = 0;
            while (true) {
                if (i11 >= toolbar$material_release.getChildCount()) {
                    view = null;
                    break;
                }
                View childAt = toolbar$material_release.getChildAt(i11);
                if (((C10605v3) childAt.getLayoutParams()).f42354b == 0) {
                    view = childAt;
                    break;
                }
                i11++;
            }
        } else {
            ActionBarContextView actionModeBarView = floatingToolbarLayout.getActionModeBarView();
            if (actionModeBarView == null) {
                view = null;
                break;
            }
            view = actionModeBarView.f923V1;
        }
        ActionMenuView actionMenuViewM21407V = m21407V();
        int i12 = AbstractC11993o0.f45616a[enumC11966b.ordinal()];
        if (i12 != 1) {
            if (i12 != 2) {
                if (i12 == 3) {
                    return actionMenuViewM21407V;
                }
            } else if (viewM21408W == null || view == null) {
            }
            return null;
        }
        if (viewM21408W != null) {
            return viewM21408W;
        }
        return view;
    }
}
