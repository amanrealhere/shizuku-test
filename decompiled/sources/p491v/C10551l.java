package p491v;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.AppCompatImageView;
import com.samsung.android.app.smartcapture.R;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;
import p430rr.RunnableC9043k0;
import p464u.AbstractC9955s;
import p464u.ActionProviderVisibilityListenerC9950n;
import p464u.C9949m;
import p464u.InterfaceC9958v;
import p464u.InterfaceC9959w;
import p464u.InterfaceC9960x;
import p464u.InterfaceC9961y;
import p464u.MenuC9947k;
import p464u.SubMenuC9939c0;
import p468u3.AbstractC10017a;

/* JADX INFO: renamed from: v.l */
/* JADX INFO: loaded from: classes.dex */
public final class C10551l implements InterfaceC9959w {

    /* JADX INFO: renamed from: H */
    public InterfaceC9961y f42116H;

    /* JADX INFO: renamed from: L */
    public C10541j f42117L;

    /* JADX INFO: renamed from: M */
    public Drawable f42118M;

    /* JADX INFO: renamed from: Q */
    public boolean f42119Q;

    /* JADX INFO: renamed from: V1 */
    public int f42120V1;

    /* JADX INFO: renamed from: X */
    public boolean f42121X;

    /* JADX INFO: renamed from: Y */
    public boolean f42122Y;

    /* JADX INFO: renamed from: Z */
    public int f42123Z;

    /* JADX INFO: renamed from: a */
    public final Context f42124a;

    /* JADX INFO: renamed from: b */
    public Context f42125b;

    /* JADX INFO: renamed from: c */
    public MenuC9947k f42126c;

    /* JADX INFO: renamed from: d */
    public final LayoutInflater f42127d;

    /* JADX INFO: renamed from: e */
    public InterfaceC9958v f42128e;

    /* JADX INFO: renamed from: h2 */
    public int f42130h2;

    /* JADX INFO: renamed from: i2 */
    public boolean f42131i2;

    /* JADX INFO: renamed from: k2 */
    public C10526g f42133k2;

    /* JADX INFO: renamed from: l2 */
    public C10526g f42134l2;

    /* JADX INFO: renamed from: m2 */
    public RunnableC9043k0 f42135m2;

    /* JADX INFO: renamed from: n2 */
    public C10531h f42136n2;

    /* JADX INFO: renamed from: o2 */
    public boolean f42137o2;

    /* JADX INFO: renamed from: p2 */
    public final boolean f42138p2;

    /* JADX INFO: renamed from: f */
    public final int f42129f = R.layout.sesl_action_menu_layout;

    /* JADX INFO: renamed from: s */
    public final int f42140s = R.layout.sesl_action_menu_item_layout;

    /* JADX INFO: renamed from: j2 */
    public final SparseBooleanArray f42132j2 = new SparseBooleanArray();

    /* JADX INFO: renamed from: q2 */
    public final NumberFormat f42139q2 = NumberFormat.getInstance(Locale.getDefault());

    public C10551l(Context context) {
        this.f42124a = context;
        this.f42127d = LayoutInflater.from(context);
        this.f42138p2 = context.getResources().getBoolean(R.bool.sesl_action_bar_text_item_mode);
    }

    /* JADX INFO: renamed from: n */
    public static void m19824n(View view, boolean z9) {
        if (AbstractC10017a.m19285a()) {
            if (!(view instanceof C10541j)) {
                if (view instanceof ActionMenuItemView) {
                    ActionMenuItemView actionMenuItemView = (ActionMenuItemView) view;
                    if (actionMenuItemView.f881j2 != z9) {
                        actionMenuItemView.f881j2 = z9;
                        actionMenuItemView.refreshDrawableState();
                        return;
                    }
                    return;
                }
                return;
            }
            View view2 = ((C10541j) view).f42081c;
            if (view2 instanceof C10536i) {
                C10536i c10536i = (C10536i) view2;
                if (c10536i.f42073b != z9) {
                    c10536i.f42073b = z9;
                    c10536i.refreshDrawableState();
                    return;
                }
                return;
            }
            if (view2 instanceof C10546k) {
                C10546k c10546k = (C10546k) view2;
                if (c10546k.f42092a != z9) {
                    c10546k.f42092a = z9;
                    c10546k.refreshDrawableState();
                }
            }
        }
    }

    @Override // p464u.InterfaceC9959w
    /* JADX INFO: renamed from: a */
    public final boolean mo19219a(C9949m c9949m) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p464u.InterfaceC9959w
    /* JADX INFO: renamed from: b */
    public final boolean mo19194b(SubMenuC9939c0 subMenuC9939c0) {
        boolean z9;
        if (subMenuC9939c0 != null && subMenuC9939c0.hasVisibleItems()) {
            SubMenuC9939c0 subMenuC9939c1 = subMenuC9939c0;
            while (true) {
                MenuC9947k menuC9947k = subMenuC9939c1.f40714z;
                if (menuC9947k == this.f42126c) {
                    break;
                }
                subMenuC9939c1 = (SubMenuC9939c0) menuC9947k;
            }
            C9949m c9949m = subMenuC9939c1.f40713A;
            ViewGroup viewGroup = (ViewGroup) this.f42116H;
            View view = null;
            view = null;
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                for (int i11 = 0; i11 < childCount; i11++) {
                    View childAt = viewGroup.getChildAt(i11);
                    if ((childAt instanceof InterfaceC9960x) && ((InterfaceC9960x) childAt).getItemData() == c9949m) {
                        view = childAt;
                        break;
                    }
                }
            }
            if (view != null) {
                subMenuC9939c0.f40713A.getClass();
                int size = subMenuC9939c0.f40737f.size();
                int i12 = 0;
                while (true) {
                    if (i12 >= size) {
                        z9 = false;
                        break;
                    }
                    MenuItem item = subMenuC9939c0.getItem(i12);
                    if (item.isVisible() && item.getIcon() != null) {
                        z9 = true;
                        break;
                    }
                    i12++;
                }
                C10526g c10526g = new C10526g(this, this.f42125b, subMenuC9939c0, view);
                this.f42134l2 = c10526g;
                c10526g.f40806g = z9;
                AbstractC9955s abstractC9955s = c10526g.f40808i;
                if (abstractC9955s != null) {
                    abstractC9955s.mo19202n(z9);
                }
                AbstractC9955s abstractC9955s2 = this.f42134l2.f40808i;
                if (abstractC9955s2 != null) {
                    abstractC9955s2.mo19200l();
                }
                C10526g c10526g2 = this.f42134l2;
                if (!c10526g2.m19246b()) {
                    if (c10526g2.f40804e == null) {
                        throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
                    }
                    c10526g2.m19248d(0, 0, false, false);
                }
                C10526g c10526g3 = this.f42134l2;
                c10526g3.f42059t.f42137o2 = true;
                m19824n(c10526g3.f42058s, true);
                InterfaceC9958v interfaceC9958v = this.f42128e;
                if (interfaceC9958v != null) {
                    interfaceC9958v.mo16A(subMenuC9939c0);
                }
                return true;
            }
        }
        return false;
    }

    @Override // p464u.InterfaceC9959w
    /* JADX INFO: renamed from: c */
    public final boolean mo19195c() {
        int size;
        ArrayList arrayListM19230l;
        int i11;
        boolean z9;
        C10551l c10551l = this;
        MenuC9947k menuC9947k = c10551l.f42126c;
        if (menuC9947k != null) {
            arrayListM19230l = menuC9947k.m19230l();
            size = arrayListM19230l.size();
        } else {
            size = 0;
            arrayListM19230l = null;
        }
        int i12 = c10551l.f42130h2;
        int i13 = c10551l.f42120V1;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        Object obj = c10551l.f42116H;
        if (obj == null) {
            Log.d("ActionMenuPresenter", "mMenuView is null, maybe Menu has not been initialized.");
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) obj;
        int i14 = 0;
        boolean z11 = false;
        int i15 = 0;
        int i16 = 0;
        while (true) {
            i11 = 2;
            z9 = true;
            if (i14 >= size) {
                break;
            }
            C9949m c9949m = (C9949m) arrayListM19230l.get(i14);
            int i17 = c9949m.f40787y;
            if ((i17 & 2) == 2) {
                i15++;
            } else if ((i17 & 1) == 1) {
                i16++;
            } else {
                z11 = true;
            }
            if (c10551l.f42131i2 && c9949m.f40761C) {
                i12 = 0;
            }
            i14++;
        }
        if (c10551l.f42121X && (z11 || i16 + i15 > i12)) {
            i12--;
        }
        int i18 = i12 - i15;
        SparseBooleanArray sparseBooleanArray = c10551l.f42132j2;
        sparseBooleanArray.clear();
        int i19 = 0;
        int i21 = 0;
        while (i19 < size) {
            C9949m c9949m2 = (C9949m) arrayListM19230l.get(i19);
            int i22 = c9949m2.f40787y;
            boolean z12 = (i22 & 2) == i11 ? z9 : false;
            int i23 = c9949m2.f40764b;
            if (z12) {
                View viewM19825i = c10551l.m19825i(c9949m2, null, viewGroup);
                viewM19825i.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewM19825i.getMeasuredWidth();
                i13 -= measuredWidth;
                if (i21 == 0) {
                    i21 = measuredWidth;
                }
                if (i23 != 0) {
                    sparseBooleanArray.put(i23, z9);
                }
                c9949m2.m19243h(z9);
            } else {
                if ((i22 & 1) == z9) {
                    boolean z13 = sparseBooleanArray.get(i23);
                    boolean z14 = ((i18 > 0 || z13) && i13 > 0) ? z9 : false;
                    if (z14) {
                        View viewM19825i2 = c10551l.m19825i(c9949m2, null, viewGroup);
                        viewM19825i2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        int measuredWidth2 = viewM19825i2.getMeasuredWidth();
                        i13 -= measuredWidth2;
                        if (i21 == 0) {
                            i21 = measuredWidth2;
                        }
                        z14 &= i13 >= 0;
                    }
                    if (z14 && i23 != 0) {
                        sparseBooleanArray.put(i23, true);
                    } else if (z13) {
                        sparseBooleanArray.put(i23, false);
                        for (int i24 = 0; i24 < i19; i24++) {
                            C9949m c9949m3 = (C9949m) arrayListM19230l.get(i24);
                            if (c9949m3.f40764b == i23) {
                                if ((c9949m3.f40786x & 32) == 32) {
                                    i18++;
                                }
                                c9949m3.m19243h(false);
                            }
                        }
                    }
                    if (z14) {
                        i18--;
                    }
                    c9949m2.m19243h(z14);
                } else {
                    c9949m2.m19243h(false);
                }
                i19++;
                i11 = 2;
                c10551l = this;
                z9 = true;
            }
            i19++;
            i11 = 2;
            c10551l = this;
            z9 = true;
        }
        return z9;
    }

    @Override // p464u.InterfaceC9959w
    /* JADX INFO: renamed from: d */
    public final void mo19196d(MenuC9947k menuC9947k, boolean z9) {
        m19826j();
        C10526g c10526g = this.f42134l2;
        if (c10526g != null && c10526g.m19246b()) {
            c10526g.f40808i.dismiss();
        }
        InterfaceC9958v interfaceC9958v = this.f42128e;
        if (interfaceC9958v != null) {
            interfaceC9958v.mo35d(menuC9947k, z9);
        }
    }

    @Override // p464u.InterfaceC9959w
    /* JADX INFO: renamed from: e */
    public final boolean mo19220e(C9949m c9949m) {
        return false;
    }

    @Override // p464u.InterfaceC9959w
    /* JADX INFO: renamed from: f */
    public final void mo19197f(InterfaceC9958v interfaceC9958v) {
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00c0  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p464u.InterfaceC9959w
    /* JADX INFO: renamed from: g */
    public final void mo19198g() {
        boolean z9;
        InterfaceC9961y interfaceC9961y;
        String str;
        int dimension;
        int dimension2;
        int i11;
        ViewGroup viewGroup = (ViewGroup) this.f42116H;
        ArrayList arrayList = null;
        if (viewGroup != null) {
            MenuC9947k menuC9947k = this.f42126c;
            if (menuC9947k != null) {
                menuC9947k.m19229i();
                ArrayList arrayListM19230l = this.f42126c.m19230l();
                int size = arrayListM19230l.size();
                i11 = 0;
                for (int i12 = 0; i12 < size; i12++) {
                    C9949m c9949m = (C9949m) arrayListM19230l.get(i12);
                    if ((c9949m.f40786x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i11);
                        C9949m itemData = childAt instanceof InterfaceC9960x ? ((InterfaceC9960x) childAt).getItemData() : null;
                        View viewM19825i = m19825i(c9949m, childAt, viewGroup);
                        if (c9949m != itemData) {
                            viewM19825i.setPressed(false);
                            viewM19825i.jumpDrawablesToCurrentState();
                        }
                        if (viewM19825i != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) viewM19825i.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(viewM19825i);
                            }
                            ((ViewGroup) this.f42116H).addView(viewM19825i, i11);
                        }
                        i11++;
                    }
                }
            } else {
                i11 = 0;
            }
            while (i11 < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i11) == this.f42117L) {
                    i11++;
                } else {
                    viewGroup.removeViewAt(i11);
                }
            }
        }
        Object obj = this.f42116H;
        if (obj != null) {
            ((View) obj).requestLayout();
        }
        MenuC9947k menuC9947k2 = this.f42126c;
        if (menuC9947k2 != null) {
            menuC9947k2.m19229i();
            ArrayList arrayList2 = menuC9947k2.f40740i;
            int size2 = arrayList2.size();
            for (int i13 = 0; i13 < size2; i13++) {
                ActionProviderVisibilityListenerC9950n actionProviderVisibilityListenerC9950n = ((C9949m) arrayList2.get(i13)).f40759A;
            }
        }
        MenuC9947k menuC9947k3 = this.f42126c;
        if (menuC9947k3 != null) {
            menuC9947k3.m19229i();
            arrayList = menuC9947k3.f40741j;
        }
        if (!this.f42121X || arrayList == null) {
            z9 = false;
        } else {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z9 = !((C9949m) arrayList.get(0)).f40761C;
            } else if (size3 > 0) {
                z9 = true;
            } else {
                z9 = false;
            }
        }
        if (z9) {
            if (this.f42117L == null) {
                C10541j c10541j = new C10541j(this, this.f42124a);
                this.f42117L = c10541j;
                c10541j.setId(R.id.sesl_action_bar_overflow_button);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.f42117L.getParent();
            if (viewGroup3 != this.f42116H) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.f42117L);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f42116H;
                if (actionMenuView != null) {
                    C10541j c10541j2 = this.f42117L;
                    C10561n c10561nM650n = ActionMenuView.m650n();
                    c10561nM650n.f42180a = true;
                    actionMenuView.addView(c10541j2, c10561nM650n);
                }
            }
        } else {
            C10541j c10541j3 = this.f42117L;
            if (c10541j3 != null) {
                Object parent = c10541j3.getParent();
                Object obj2 = this.f42116H;
                if (parent == obj2) {
                    if (obj2 != null) {
                        ((ViewGroup) obj2).removeView(this.f42117L);
                    }
                    if (m19827k()) {
                        m19826j();
                    }
                }
            }
        }
        if (this.f42117L != null && (interfaceC9961y = this.f42116H) != null) {
            ActionMenuView actionMenuView2 = (ActionMenuView) interfaceC9961y;
            String overflowBadgeText = actionMenuView2.getOverflowBadgeText();
            C10541j c10541j4 = this.f42117L;
            int sumOfDigitsInBadges = actionMenuView2.getSumOfDigitsInBadges();
            View view = c10541j4.f42081c;
            ViewGroup viewGroup4 = c10541j4.f42079a;
            if (sumOfDigitsInBadges > 99) {
                sumOfDigitsInBadges = 99;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewGroup4.getLayoutParams();
            if (overflowBadgeText != null) {
                dimension = (int) c10541j4.getResources().getDimension(R.dimen.sesl_menu_item_badge_size);
                dimension2 = (int) c10541j4.getResources().getDimension(R.dimen.sesl_menu_item_badge_size);
                str = "";
            } else {
                str = c10541j4.f42084f.f42139q2.format(sumOfDigitsInBadges);
                dimension = (int) ((c10541j4.getResources().getDimension(R.dimen.sesl_badge_additional_width) * str.length()) + c10541j4.getResources().getDimension(R.dimen.sesl_badge_default_width));
                dimension2 = (int) (c10541j4.getResources().getDimension(R.dimen.sesl_badge_additional_width) + c10541j4.getResources().getDimension(R.dimen.sesl_badge_default_width));
                marginLayoutParams.topMargin = (int) c10541j4.getResources().getDimension(R.dimen.sesl_menu_item_number_badge_top_margin);
                marginLayoutParams.setMarginEnd((int) c10541j4.getResources().getDimension(R.dimen.sesl_menu_item_number_badge_end_margin));
            }
            c10541j4.f42080b.setText(str);
            marginLayoutParams.width = dimension;
            marginLayoutParams.height = dimension2;
            viewGroup4.setLayoutParams(marginLayoutParams);
            viewGroup4.setVisibility(sumOfDigitsInBadges <= 0 ? 8 : 0);
            if (viewGroup4.getVisibility() == 0) {
                if (view instanceof C10536i) {
                    view.setContentDescription(c10541j4.f42083e);
                    AbstractC10497a4.m19792a(view, c10541j4.f42083e);
                }
            } else if (view instanceof C10536i) {
                view.setContentDescription(c10541j4.f42082d);
                AbstractC10497a4.m19792a(view, c10541j4.f42082d);
            }
        }
        C10541j c10541j5 = this.f42117L;
        if ((c10541j5 == null || c10541j5.getVisibility() != 0) && m19827k()) {
            m19826j();
        }
        InterfaceC9961y interfaceC9961y2 = this.f42116H;
        if (interfaceC9961y2 != null) {
            ((ActionMenuView) interfaceC9961y2).setOverflowReserved(this.f42121X);
        }
    }

    @Override // p464u.InterfaceC9959w
    /* JADX INFO: renamed from: h */
    public final void mo19221h(Context context, MenuC9947k menuC9947k) {
        int i11;
        this.f42125b = context;
        LayoutInflater.from(context);
        this.f42126c = menuC9947k;
        Resources resources = context.getResources();
        if (!this.f42122Y) {
            this.f42121X = true;
        }
        this.f42123Z = (int) (context.getResources().getDisplayMetrics().widthPixels * 0.7f);
        Configuration configuration = context.getResources().getConfiguration();
        int i12 = configuration.screenWidthDp;
        int i13 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i12 > 600 || ((i12 > 960 && i13 > 720) || (i12 > 720 && i13 > 960))) {
            i11 = 5;
        } else if (i12 >= 500 || ((i12 > 640 && i13 > 480) || (i12 > 480 && i13 > 640))) {
            i11 = 4;
        } else {
            i11 = i12 >= 360 ? 3 : 2;
        }
        this.f42130h2 = i11;
        int measuredWidth = this.f42123Z;
        if (this.f42121X) {
            if (this.f42117L == null) {
                C10541j c10541j = new C10541j(this, this.f42124a);
                this.f42117L = c10541j;
                c10541j.setId(R.id.sesl_action_bar_overflow_button);
                if (this.f42119Q) {
                    if (this.f42138p2) {
                        ((AppCompatImageView) this.f42117L.f42081c).setImageDrawable(this.f42118M);
                    }
                    this.f42118M = null;
                    this.f42119Q = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f42117L.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f42117L.getMeasuredWidth();
        } else {
            this.f42117L = null;
        }
        this.f42120V1 = measuredWidth;
        float f11 = resources.getDisplayMetrics().density;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    public final View m19825i(C9949m c9949m, View view, ViewGroup viewGroup) {
        View actionView = c9949m.getActionView();
        if (actionView == null || c9949m.m19241f()) {
            InterfaceC9960x interfaceC9960x = view instanceof InterfaceC9960x ? (InterfaceC9960x) view : (InterfaceC9960x) this.f42127d.inflate(this.f42140s, viewGroup, false);
            interfaceC9960x.mo623c(c9949m);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) interfaceC9960x;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.f42116H);
            if (this.f42136n2 == null) {
                this.f42136n2 = new C10531h(this);
            }
            actionMenuItemView.setPopupCallback(this.f42136n2);
            actionView = (View) interfaceC9960x;
        }
        actionView.setVisibility(c9949m.f40761C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof C10561n)) {
            actionView.setLayoutParams(ActionMenuView.m651o(layoutParams));
        }
        return actionView;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m19826j() {
        Object obj;
        RunnableC9043k0 runnableC9043k0 = this.f42135m2;
        if (runnableC9043k0 != null && (obj = this.f42116H) != null) {
            ((View) obj).removeCallbacks(runnableC9043k0);
            this.f42135m2 = null;
            return true;
        }
        C10526g c10526g = this.f42133k2;
        if (c10526g == null) {
            return false;
        }
        if (c10526g.m19246b()) {
            c10526g.f40808i.dismiss();
        }
        return true;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m19827k() {
        C10526g c10526g = this.f42133k2;
        return c10526g != null && c10526g.m19246b();
    }

    /* JADX INFO: renamed from: l */
    public final void m19828l() {
        int i11;
        C10541j c10541j;
        Context context = this.f42125b;
        Configuration configuration = context.getResources().getConfiguration();
        int i12 = configuration.screenWidthDp;
        int i13 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i12 > 600 || ((i12 > 960 && i13 > 720) || (i12 > 720 && i13 > 960))) {
            i11 = 5;
        } else if (i12 >= 500 || ((i12 > 640 && i13 > 480) || (i12 > 480 && i13 > 640))) {
            i11 = 4;
        } else {
            i11 = i12 >= 360 ? 3 : 2;
        }
        this.f42130h2 = i11;
        int i14 = (int) (context.getResources().getDisplayMetrics().widthPixels * 0.7f);
        this.f42123Z = i14;
        if (!this.f42121X || (c10541j = this.f42117L) == null) {
            this.f42120V1 = i14;
        } else {
            this.f42120V1 = i14 - c10541j.getMeasuredWidth();
        }
        MenuC9947k menuC9947k = this.f42126c;
        if (menuC9947k != null) {
            menuC9947k.m19231p(true);
        }
    }

    /* JADX INFO: renamed from: m */
    public final boolean m19829m() {
        return this.f42137o2 && AbstractC10017a.m19285a();
    }

    /* JADX INFO: renamed from: o */
    public final boolean m19830o() {
        MenuC9947k menuC9947k;
        if (!this.f42121X || m19827k() || (menuC9947k = this.f42126c) == null || this.f42116H == null || this.f42135m2 != null) {
            return false;
        }
        menuC9947k.m19229i();
        if (menuC9947k.f40741j.isEmpty()) {
            return false;
        }
        C10526g c10526g = new C10526g(this, this.f42125b, this.f42126c, this.f42117L);
        AbstractC9955s abstractC9955s = c10526g.f40808i;
        if (abstractC9955s != null) {
            abstractC9955s.mo19200l();
        }
        RunnableC9043k0 runnableC9043k0 = new RunnableC9043k0(22, this, c10526g);
        this.f42135m2 = runnableC9043k0;
        ((View) this.f42116H).post(runnableC9043k0);
        return true;
    }
}
