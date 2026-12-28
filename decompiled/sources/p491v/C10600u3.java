package p491v;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import p449t.InterfaceC9605c;
import p464u.C9949m;
import p464u.C9951o;
import p464u.InterfaceC9959w;
import p464u.MenuC9947k;
import p464u.SubMenuC9939c0;

/* JADX INFO: renamed from: v.u3 */
/* JADX INFO: loaded from: classes.dex */
public final class C10600u3 implements InterfaceC9959w {

    /* JADX INFO: renamed from: a */
    public MenuC9947k f42346a;

    /* JADX INFO: renamed from: b */
    public C9949m f42347b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Toolbar f42348c;

    public C10600u3(Toolbar toolbar) {
        this.f42348c = toolbar;
    }

    @Override // p464u.InterfaceC9959w
    /* JADX INFO: renamed from: a */
    public final boolean mo19219a(C9949m c9949m) {
        Toolbar toolbar = this.f42348c;
        KeyEvent.Callback callback = toolbar.f1181L;
        if (callback instanceof InterfaceC9605c) {
            ((C9951o) ((InterfaceC9605c) callback)).f40791a.onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.f1181L);
        toolbar.removeView(toolbar.f1176H);
        toolbar.f1181L = null;
        toolbar.m710a();
        this.f42347b = null;
        toolbar.requestLayout();
        c9949m.f40761C = false;
        c9949m.f40776n.m19231p(false);
        toolbar.m709A();
        return true;
    }

    @Override // p464u.InterfaceC9959w
    /* JADX INFO: renamed from: b */
    public final boolean mo19194b(SubMenuC9939c0 subMenuC9939c0) {
        return false;
    }

    @Override // p464u.InterfaceC9959w
    /* JADX INFO: renamed from: c */
    public final boolean mo19195c() {
        return false;
    }

    @Override // p464u.InterfaceC9959w
    /* JADX INFO: renamed from: d */
    public final void mo19196d(MenuC9947k menuC9947k, boolean z9) {
    }

    @Override // p464u.InterfaceC9959w
    /* JADX INFO: renamed from: e */
    public final boolean mo19220e(C9949m c9949m) {
        ViewParent parent;
        Toolbar toolbar = this.f42348c;
        toolbar.m713d();
        ViewParent parent2 = toolbar.f1176H.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.f1176H);
            }
            toolbar.addView(toolbar.f1176H);
        }
        View actionView = c9949m.getActionView();
        toolbar.f1181L = actionView;
        this.f42347b = c9949m;
        if (actionView != null && (parent = actionView.getParent()) != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.f1181L);
            }
            C10605v3 c10605v3M705j = Toolbar.m705j();
            c10605v3M705j.f42353a = (toolbar.f1204i2 & 112) | 8388611;
            c10605v3M705j.f42354b = 2;
            toolbar.f1181L.setLayoutParams(c10605v3M705j);
            toolbar.addView(toolbar.f1181L);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((C10605v3) childAt.getLayoutParams()).f42354b != 2 && childAt != toolbar.f1197a) {
                toolbar.removeViewAt(childCount);
                toolbar.f1222z2.add(childAt);
            }
        }
        toolbar.requestLayout();
        c9949m.f40761C = true;
        c9949m.f40776n.m19231p(false);
        KeyEvent.Callback callback = toolbar.f1181L;
        if (callback instanceof InterfaceC9605c) {
            ((C9951o) ((InterfaceC9605c) callback)).f40791a.onActionViewExpanded();
        }
        toolbar.m709A();
        return true;
    }

    @Override // p464u.InterfaceC9959w
    /* JADX INFO: renamed from: g */
    public final void mo19198g() {
        if (this.f42347b != null) {
            MenuC9947k menuC9947k = this.f42346a;
            if (menuC9947k != null) {
                int size = menuC9947k.f40737f.size();
                for (int i11 = 0; i11 < size; i11++) {
                    if (this.f42346a.getItem(i11) == this.f42347b) {
                        return;
                    }
                }
            }
            mo19219a(this.f42347b);
        }
    }

    @Override // p464u.InterfaceC9959w
    /* JADX INFO: renamed from: h */
    public final void mo19221h(Context context, MenuC9947k menuC9947k) {
        C9949m c9949m;
        MenuC9947k menuC9947k2 = this.f42346a;
        if (menuC9947k2 != null && (c9949m = this.f42347b) != null) {
            menuC9947k2.mo19209d(c9949m);
        }
        this.f42346a = menuC9947k;
    }
}
