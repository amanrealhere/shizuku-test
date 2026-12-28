package p546xa;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.oneui.floatingactioncontainer.FloatingToolbarLayout;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.ocr.MOCRLang;
import java.util.ArrayList;
import java.util.List;
import mu.AbstractC7333p;
import p453t3.EnumC9711a;
import p491v.C10605v3;
import p495v3.AbstractC10659a;
import p545x9.AbstractC11807m9;
import p545x9.AbstractC11819n9;

/* JADX INFO: renamed from: xa.q0 */
/* JADX INFO: loaded from: classes.dex */
public final class C11997q0 implements InterfaceC11989m0 {

    /* JADX INFO: renamed from: b */
    public final FloatingToolbarLayout f45646b;

    /* JADX INFO: renamed from: c */
    public final int f45647c;

    /* JADX INFO: renamed from: d */
    public final int f45648d;

    /* JADX INFO: renamed from: e */
    public final int f45649e;

    /* JADX INFO: renamed from: f */
    public final int f45650f;

    /* JADX INFO: renamed from: g */
    public final int f45651g;

    /* JADX INFO: renamed from: h */
    public final int f45652h;

    /* JADX INFO: renamed from: i */
    public final int f45653i;

    /* JADX INFO: renamed from: j */
    public final int f45654j;

    public C11997q0(FloatingToolbarLayout floatingToolbarLayout) {
        this.f45646b = floatingToolbarLayout;
        Context context = floatingToolbarLayout.getContext();
        this.f45647c = context.getResources().getDimensionPixelSize(R.dimen.sesl_projection_bg_text_menu_start_padding_inset);
        this.f45648d = context.getResources().getDimensionPixelSize(R.dimen.sesl_projection_bg_icon_menu_start_padding_inset);
        this.f45649e = context.getResources().getDimensionPixelSize(R.dimen.sesl_projection_bg_menu_end_padding_inset);
        context.getResources().getDimensionPixelSize(R.dimen.sesl_projection_bg_text_menu_end_padding_inset);
        this.f45650f = context.getResources().getDimensionPixelSize(R.dimen.sesl_projection_bg_menu_more_icon_start_padding_inset);
        this.f45651g = context.getResources().getDimensionPixelSize(R.dimen.sesl_projection_bg_menu_more_icon_end_padding_inset);
        this.f45652h = context.getResources().getDimensionPixelSize(R.dimen.sesl_projection_bg_navup_start_padding);
        this.f45653i = context.getResources().getDimensionPixelSize(R.dimen.sesl_projection_bg_toolbar_component_height);
        this.f45654j = context.getResources().getDimensionPixelSize(R.dimen.sesl_projection_bg_single_custom_menu_icon_item_delta);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0021  */
    /* JADX WARN: Code duplicated, block: B:26:0x0045 A[EDGE_INSN: B:26:0x0045->B:36:0x0067 BREAK  A[LOOP:1: B:30:0x004e->B:35:0x0064]] */
    /* JADX WARN: Code duplicated, block: B:41:0x0074  */
    @Override // p546xa.InterfaceC11989m0
    /* JADX INFO: renamed from: a */
    public final List mo21378a() {
        View navButtonView;
        View view;
        ActionMenuView actionMenuView;
        Rect rect;
        Rect rect2;
        FloatingToolbarLayout floatingToolbarLayout = this.f45646b;
        if (floatingToolbarLayout.f7103n3) {
            ActionBarContextView actionModeBarView = floatingToolbarLayout.getActionModeBarView();
            navButtonView = actionModeBarView != null ? actionModeBarView.f922Q : null;
            if (navButtonView == null || navButtonView.getVisibility() != 0 || navButtonView.getParent() == null) {
                navButtonView = null;
            }
        } else {
            Toolbar toolbar$material_release = floatingToolbarLayout.getToolbar$material_release();
            navButtonView = toolbar$material_release != null ? toolbar$material_release.getNavButtonView() : null;
            if (navButtonView == null || navButtonView.getParent() == null) {
                navButtonView = null;
            }
        }
        boolean z9 = false;
        if (!floatingToolbarLayout.f7103n3) {
            Toolbar toolbar$material_release2 = floatingToolbarLayout.getToolbar$material_release();
            if (toolbar$material_release2 == null) {
                view = null;
                break;
            }
            int i11 = 0;
            while (true) {
                if (i11 >= toolbar$material_release2.getChildCount()) {
                    view = null;
                    break;
                }
                View childAt = toolbar$material_release2.getChildAt(i11);
                if (((C10605v3) childAt.getLayoutParams()).f42354b == 0) {
                    view = childAt;
                    break;
                }
                i11++;
            }
        } else {
            ActionBarContextView actionModeBarView2 = floatingToolbarLayout.getActionModeBarView();
            if (actionModeBarView2 == null) {
                view = null;
                break;
            }
            view = actionModeBarView2.f923V1;
        }
        if (floatingToolbarLayout.f7103n3) {
            ActionBarContextView actionModeBarView3 = floatingToolbarLayout.getActionModeBarView();
            if (actionModeBarView3 != null) {
                actionMenuView = actionModeBarView3.f926c;
            } else {
                actionMenuView = null;
            }
        } else {
            Toolbar toolbar$material_release3 = floatingToolbarLayout.getToolbar$material_release();
            if (toolbar$material_release3 != null) {
                actionMenuView = toolbar$material_release3.f1197a;
            } else {
                actionMenuView = null;
            }
        }
        if (actionMenuView == null || actionMenuView.getChildCount() == 0) {
            actionMenuView = null;
        }
        ArrayList<C11972e> arrayList = new ArrayList();
        View view2 = navButtonView == null ? view : navButtonView;
        int i12 = this.f45653i;
        if (view2 != null) {
            String id2 = EnumC11966b.START_FIRST.getId();
            List listM15779i = AbstractC7333p.m15779i(view2);
            if (navButtonView != null) {
                int height = (navButtonView.getHeight() - i12) / 2;
                rect2 = new Rect(this.f45652h, height, 0, height);
            } else {
                rect2 = new Rect();
            }
            arrayList.add(new C11972e(id2, listM15779i, rect2, MOCRLang.KANNADA));
        }
        if (navButtonView != null && view != null) {
            arrayList.add(new C11972e(EnumC11966b.START_SECOND.getId(), AbstractC7333p.m15779i(view), null, 124));
        }
        if (actionMenuView != null) {
            String id3 = EnumC11966b.END_FIRST.getId();
            List listM15779i2 = AbstractC7333p.m15779i(actionMenuView);
            if (actionMenuView.getChildCount() <= 0) {
                rect = null;
            } else {
                View childAt2 = actionMenuView.getChildAt(0);
                ActionMenuItemView actionMenuItemView = childAt2 instanceof ActionMenuItemView ? (ActionMenuItemView) childAt2 : null;
                View childAt3 = actionMenuView.getChildAt(actionMenuView.getChildCount() - 1);
                ActionMenuItemView actionMenuItemView2 = childAt3 instanceof ActionMenuItemView ? (ActionMenuItemView) childAt3 : null;
                boolean zM626f = actionMenuItemView != null ? actionMenuItemView.m626f() : false;
                if (actionMenuItemView2 != null) {
                    actionMenuItemView2.m626f();
                }
                int height2 = (actionMenuView.getHeight() - i12) / 2;
                int i13 = (actionMenuView.getChildCount() == 1 && actionMenuView.m660q()) ? this.f45650f : zM626f ? this.f45647c : this.f45648d;
                int i14 = actionMenuView.m660q() ? this.f45651g : this.f45649e;
                if (actionMenuView.getChildCount() == 1 && !actionMenuView.m660q() && actionMenuView.getChildAt(0).getWidth() == i12 && !(actionMenuView.getChildAt(0) instanceof ActionMenuItemView)) {
                    int i15 = this.f45654j;
                    i13 += i15;
                    i14 += i15;
                }
                rect = new Rect(i13, height2, i14, height2);
            }
            if (rect == null) {
                rect = new Rect();
            }
            arrayList.add(new C11972e(id3, listM15779i2, rect, MOCRLang.KANNADA));
        }
        EnumC9711a enumC9711a = EnumC9711a.FLOATING_SLOT;
        if (AbstractC11807m9.m21113a(enumC9711a)) {
            StringBuilder sb2 = new StringBuilder("[");
            sb2.append(enumC9711a.m18994b());
            sb2.append("] ");
            Integer numValueOf = navButtonView != null ? Integer.valueOf(navButtonView.getHeight() - i12) : null;
            Integer numValueOf2 = actionMenuView != null ? Integer.valueOf(actionMenuView.getHeight() - i12) : null;
            if ((numValueOf != null && numValueOf.intValue() < 0) || (numValueOf2 != null && numValueOf2.intValue() < 0)) {
                z9 = true;
            }
            StringBuilder sb3 = new StringBuilder("FloatingToolbarSlotProvider.getSlots actionMode=");
            sb3.append(floatingToolbarLayout.f7103n3);
            sb3.append(" nav=");
            sb3.append(navButtonView != null ? AbstractC11819n9.m21124a(navButtonView) : null);
            sb3.append(" custom=");
            sb3.append(view != null ? AbstractC11819n9.m21124a(view) : null);
            sb3.append(" menu=");
            sb3.append(actionMenuView != null ? AbstractC11819n9.m21124a(actionMenuView) : null);
            sb3.append(" slots=");
            ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
            for (C11972e c11972e : arrayList) {
                arrayList2.add(c11972e.f45526a + ":inset=" + c11972e.f45528c);
            }
            sb3.append(arrayList2);
            sb3.append(z9 ? " WARN negative inset (height < floatingComponentHeight=" + i12 + ')' : "");
            sb2.append(sb3.toString());
            AbstractC10659a.m20000a(floatingToolbarLayout, sb2.toString());
        }
        return arrayList;
    }
}
