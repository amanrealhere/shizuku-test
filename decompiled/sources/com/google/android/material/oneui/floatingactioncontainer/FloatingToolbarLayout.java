package com.google.android.material.oneui.floatingactioncontainer;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.InterfaceC0322j0;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.sdk.cover.ScoverState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lu.InterfaceC6854c;
import mu.AbstractC7315c0;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p083d4.C3905q0;
import p089da.AbstractC3985a;
import p142f8.C4652l;
import p144fa.C4716w;
import p183h3.AbstractC5299c;
import p183h3.ViewTreeObserverOnPreDrawListenerC5303g;
import p312n1.C7441d;
import p420ra.AbstractC8939k;
import p453t3.EnumC9711a;
import p474u9.AbstractC10177l0;
import p491v.RunnableC10523f1;
import p495v3.AbstractC10659a;
import p545x9.AbstractC11770j8;
import p545x9.AbstractC11807m9;
import p545x9.AbstractC11819n9;
import p546xa.AbstractC11977g0;
import p546xa.AbstractC12005u0;
import p546xa.C11964a;
import p546xa.C11970d;
import p546xa.C11972e;
import p546xa.C11991n0;
import p546xa.C11995p0;
import p546xa.C11997q0;
import p546xa.C11999r0;
import p546xa.C12001s0;
import p546xa.C12006v;
import p546xa.EnumC11966b;
import p546xa.InterfaceC11968c;
import p546xa.InterfaceC11989m0;
import p579ya.C12760a;

/* JADX INFO: loaded from: classes.dex */
public class FloatingToolbarLayout extends AbstractC12005u0 {

    /* JADX INFO: renamed from: w3 */
    public static final /* synthetic */ int f7093w3 = 0;

    /* JADX INFO: renamed from: e3 */
    public Toolbar f7094e3;

    /* JADX INFO: renamed from: f3 */
    public final ViewStubCompat f7095f3;

    /* JADX INFO: renamed from: g3 */
    public ActionBarContextView f7096g3;

    /* JADX INFO: renamed from: h3 */
    public final ArrayList f7097h3;

    /* JADX INFO: renamed from: i3 */
    public C11999r0 f7098i3;

    /* JADX INFO: renamed from: j3 */
    public final boolean f7099j3;

    /* JADX INFO: renamed from: k3 */
    public final boolean f7100k3;

    /* JADX INFO: renamed from: l3 */
    public final boolean f7101l3;

    /* JADX INFO: renamed from: m3 */
    public final boolean f7102m3;

    /* JADX INFO: renamed from: n3 */
    public boolean f7103n3;

    /* JADX INFO: renamed from: o3 */
    public int f7104o3;

    /* JADX INFO: renamed from: p3 */
    public int f7105p3;

    /* JADX INFO: renamed from: q3 */
    public boolean f7106q3;

    /* JADX INFO: renamed from: r3 */
    public ArrayList f7107r3;

    /* JADX INFO: renamed from: s3 */
    public int f7108s3;

    /* JADX INFO: renamed from: t3 */
    public ObjectAnimator f7109t3;

    /* JADX INFO: renamed from: u3 */
    public Integer f7110u3;

    /* JADX INFO: renamed from: v3 */
    public final C12001s0 f7111v3;

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001b\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m14256d2 = {"Lcom/google/android/material/oneui/floatingactioncontainer/FloatingToolbarLayout$FloatingToolbarBehavior;", "Lcom/google/android/material/oneui/floatingactioncontainer/FloatingToolbarLayout;", "T", "Lcom/google/android/material/oneui/floatingactioncontainer/FloatingTopLayout$FloatingTopBehavior;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "material_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class FloatingToolbarBehavior<T extends FloatingToolbarLayout> extends FloatingTopLayout$FloatingTopBehavior<T> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FloatingToolbarBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            AbstractC6405j.m14278f(context, "context");
        }

        @Override // com.google.android.material.oneui.floatingactioncontainer.FloatingTopLayout$FloatingTopBehavior, com.google.android.material.oneui.floatingactioncontainer.FloatingGroupLayout$FloatingActionBehavior, p183h3.AbstractC5299c
        /* JADX INFO: renamed from: h */
        public final /* bridge */ /* synthetic */ boolean mo3645h(CoordinatorLayout coordinatorLayout, View view, int i11) {
            mo3714w(coordinatorLayout, (FloatingToolbarLayout) view, i11);
            return false;
        }

        @Override // p183h3.AbstractC5299c
        /* JADX INFO: renamed from: q */
        public final boolean mo3652q(CoordinatorLayout coordinatorLayout, View view, View directTargetChild, View target, int i11, int i12) {
            AbstractC6405j.m14278f(directTargetChild, "directTargetChild");
            AbstractC6405j.m14278f(target, "target");
            m3716y(coordinatorLayout, (FloatingToolbarLayout) view);
            return false;
        }

        @Override // com.google.android.material.oneui.floatingactioncontainer.FloatingTopLayout$FloatingTopBehavior, com.google.android.material.oneui.floatingactioncontainer.FloatingGroupLayout$FloatingActionBehavior
        /* JADX INFO: renamed from: t */
        public final /* bridge */ /* synthetic */ boolean mo3645h(CoordinatorLayout coordinatorLayout, AbstractC11977g0 abstractC11977g0, int i11) {
            mo3714w(coordinatorLayout, (FloatingToolbarLayout) abstractC11977g0, i11);
            return false;
        }

        @Override // com.google.android.material.oneui.floatingactioncontainer.FloatingTopLayout$FloatingTopBehavior
        /* JADX INFO: renamed from: v */
        public final void mo3713v(int i11, int i12, AbstractC12005u0 abstractC12005u0) {
            FloatingToolbarLayout floatingToolbarLayout = (FloatingToolbarLayout) abstractC12005u0;
            super.mo3713v(i11, i12, floatingToolbarLayout);
            EnumC9711a enumC9711a = EnumC9711a.FLOATING_VISIBILITY;
            if (AbstractC11807m9.m21113a(enumC9711a)) {
                StringBuilder sb2 = new StringBuilder("[");
                StringBuilder sbM19446l = AbstractC10177l0.m19446l(enumC9711a, sb2, "] ", "onAppBarStateChanged 0x");
                sbM19446l.append(Integer.toHexString(i11));
                sbM19446l.append(" -> 0x");
                sbM19446l.append(Integer.toHexString(i12));
                sbM19446l.append(' ');
                sbM19446l.append(AbstractC11819n9.m21124a(floatingToolbarLayout));
                sb2.append(sbM19446l.toString());
                AbstractC10659a.m20000a(floatingToolbarLayout, sb2.toString());
            }
            if (i12 == 4) {
                if ((i11 & 4) == 0) {
                    floatingToolbarLayout.m3709B(false, true);
                }
            } else if ((i12 & 4) != 0) {
                if ((i11 & 2) != 0) {
                    floatingToolbarLayout.m3709B(false, false);
                }
            } else if (i12 == 2) {
                floatingToolbarLayout.m3709B(true, false);
            }
            Toolbar toolbar$material_release = floatingToolbarLayout.getToolbar$material_release();
            if (toolbar$material_release != null) {
                boolean z9 = (4 & i12) == 0;
                if (toolbar$material_release.f1196W2 == z9) {
                    return;
                }
                toolbar$material_release.f1196W2 = z9;
            }
        }

        @Override // com.google.android.material.oneui.floatingactioncontainer.FloatingTopLayout$FloatingTopBehavior
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public final void mo3714w(CoordinatorLayout coordinatorLayout, FloatingToolbarLayout floatingToolbarLayout, int i11) {
            AppBarLayout appBarLayout$material_release;
            if (this.f7113b && (appBarLayout$material_release = floatingToolbarLayout.getAppBarLayout$material_release()) != null) {
                floatingToolbarLayout.m3710C(appBarLayout$material_release, true);
                Toolbar toolbar$material_release = floatingToolbarLayout.getToolbar$material_release();
                if (toolbar$material_release != null) {
                    boolean z9 = (appBarLayout$material_release.f6872Q2.f22831b & 4) == 0;
                    if (toolbar$material_release.f1196W2 != z9) {
                        toolbar$material_release.f1196W2 = z9;
                    }
                }
            }
            m3716y(coordinatorLayout, floatingToolbarLayout);
            super.mo3714w(coordinatorLayout, floatingToolbarLayout, i11);
        }

        /* JADX WARN: Code duplicated, block: B:61:0x01c4  */
        /* JADX WARN: Code duplicated, block: B:63:0x0205  */
        /* JADX WARN: Code duplicated, block: B:65:0x0209  */
        /* JADX WARN: Instruction removed from duplicated block: B:61:0x01c4, please report this as an issue */
        /* JADX INFO: renamed from: y */
        public final void m3716y(CoordinatorLayout coordinatorLayout, FloatingToolbarLayout floatingToolbarLayout) {
            int iMax;
            int top;
            boolean z9;
            int measuredHeight;
            C4652l c4652l;
            EnumC9711a enumC9711a;
            List listM800d = coordinatorLayout.m800d(floatingToolbarLayout);
            AbstractC6405j.m14277e(listM800d, "getDependencies(...)");
            AppBarLayout appBarLayoutM21381i = AbstractC11977g0.m21381i(listM800d);
            if (appBarLayoutM21381i != null) {
                View recyclerView = floatingToolbarLayout.getRecyclerView();
                if (recyclerView == null) {
                    recyclerView = floatingToolbarLayout.getNestedScrollView();
                }
                if (!appBarLayoutM21381i.f6873R2 || recyclerView == null) {
                    return;
                }
                int i11 = FloatingToolbarLayout.f7093w3;
                if (!AbstractC6405j.m14274b(floatingToolbarLayout.getFloatingScrollableManager$material_release().f47190a.mo22260b(), recyclerView)) {
                    AbstractC10659a.m20003d(floatingToolbarLayout, "isStateToHideCondition floatingScrollableView is not synced (" + recyclerView + ") != (" + floatingToolbarLayout.getFloatingScrollableManager$material_release().f47190a.mo22260b() + ')');
                }
                if (!recyclerView.canScrollVertically(-1)) {
                    AppBarLayout appBarLayout$material_release = floatingToolbarLayout.getAppBarLayout$material_release();
                    if (appBarLayout$material_release != null) {
                        top = appBarLayout$material_release.getTop() + appBarLayout$material_release.getHeight();
                        iMax = Math.max(top - ((int) appBarLayout$material_release.f6902z2), 0);
                    } else {
                        iMax = 0;
                        top = 0;
                    }
                    EnumC9711a enumC9711a2 = EnumC9711a.FLOATING_VISIBILITY;
                    if (AbstractC11807m9.m21113a(enumC9711a2)) {
                        StringBuilder sb2 = new StringBuilder("[");
                        sb2.append(enumC9711a2.m18994b());
                        sb2.append("] ");
                        StringBuilder sb3 = new StringBuilder("isStateToHideCondition props: appBarOffset=");
                        sb3.append(top);
                        sb3.append(", appBarRange=");
                        sb3.append(iMax);
                        sb3.append(", coordinatorHeight=");
                        sb3.append(coordinatorLayout.getHeight());
                        sb3.append(", appBarState=0x");
                        AppBarLayout appBarLayout$material_release2 = floatingToolbarLayout.getAppBarLayout$material_release();
                        sb3.append(Integer.toHexString((appBarLayout$material_release2 == null || (c4652l = appBarLayout$material_release2.f6872Q2) == null) ? 0 : c4652l.f22831b));
                        sb2.append(sb3.toString());
                        AbstractC10659a.m20000a(floatingToolbarLayout, sb2.toString());
                    }
                    InterfaceC0322j0 interfaceC0322j0Mo22260b = floatingToolbarLayout.getFloatingScrollableManager$material_release().f47190a.mo22260b();
                    if (interfaceC0322j0Mo22260b != null) {
                        floatingToolbarLayout.getFloatingScrollableManager$material_release().getClass();
                        Rect rectSeslGetAvailableBounds = interfaceC0322j0Mo22260b.seslGetAvailableBounds();
                        if ((rectSeslGetAvailableBounds == null || rectSeslGetAvailableBounds.bottom <= 0) && floatingToolbarLayout.getAppBarLayout$material_release() != null) {
                            AppBarLayout appBarLayout$material_release3 = floatingToolbarLayout.getAppBarLayout$material_release();
                            if (appBarLayout$material_release3 != null) {
                                measuredHeight = (appBarLayout$material_release3.f6872Q2.f22831b & 4) != 0 ? appBarLayout$material_release3.getMeasuredHeight() : 0;
                                floatingToolbarLayout.f7105p3 = appBarLayout$material_release3.getTop() + appBarLayout$material_release3.getHeight();
                            } else {
                                measuredHeight = 0;
                            }
                            StringBuilder sbM19444j = AbstractC10177l0.m19444j(measuredHeight, "Update avail rect because avail bottom is zero. update top=", ", bottom=");
                            sbM19444j.append(floatingToolbarLayout.f7105p3);
                            AbstractC10659a.m20002c(floatingToolbarLayout, sbM19444j.toString());
                            AbstractC12005u0.m21419v(floatingToolbarLayout, -1, floatingToolbarLayout.f7105p3, "FloatingToolbarLayout_availBottom");
                            AbstractC12005u0.m21419v(floatingToolbarLayout, measuredHeight, -1, "FloatingToolbarLayout_availTop");
                        }
                    }
                    if (floatingToolbarLayout.getFloatingScrollableManager$material_release().f47190a.mo22259a(coordinatorLayout.getHeight(), top, iMax, floatingToolbarLayout.getFloatingScrollableManager$material_release().f47193d)) {
                        if (AbstractC11807m9.m21113a(enumC9711a2)) {
                            AbstractC10659a.m20000a(floatingToolbarLayout, "[" + enumC9711a2.m18994b() + "] isStateToHideCondition reason: scrollable content is in screen");
                        }
                        z9 = false;
                    } else if (AbstractC11807m9.m21113a(enumC9711a2)) {
                        AbstractC10659a.m20000a(floatingToolbarLayout, "[" + enumC9711a2.m18994b() + "] isStateToHideCondition reason: content is not in screen, app decides");
                    }
                    enumC9711a = EnumC9711a.FLOATING_VISIBILITY;
                    if (AbstractC11807m9.m21113a(enumC9711a)) {
                        StringBuilder sb4 = new StringBuilder("[");
                        sb4.append(enumC9711a.m18994b());
                        sb4.append("] ");
                        sb4.append("isStateToHideCondition=" + z9 + " scrollable=" + AbstractC11819n9.m21124a(recyclerView) + ' ' + AbstractC11819n9.m21124a(floatingToolbarLayout));
                        AbstractC10659a.m20000a(floatingToolbarLayout, sb4.toString());
                    }
                    if (z9) {
                        appBarLayoutM21381i.m3619j(true);
                    } else {
                        appBarLayoutM21381i.m3619j(false);
                        AbstractC10659a.m20002c(this, "Force disable floating appbar because of it is no scrollable");
                    }
                }
                EnumC9711a enumC9711a3 = EnumC9711a.FLOATING_VISIBILITY;
                if (AbstractC11807m9.m21113a(enumC9711a3)) {
                    AbstractC10659a.m20000a(floatingToolbarLayout, "[" + enumC9711a3.m18994b() + "] isStateToHideCondition reason: scrollable can scroll up");
                }
                z9 = true;
                enumC9711a = EnumC9711a.FLOATING_VISIBILITY;
                if (AbstractC11807m9.m21113a(enumC9711a)) {
                    StringBuilder sb5 = new StringBuilder("[");
                    sb5.append(enumC9711a.m18994b());
                    sb5.append("] ");
                    sb5.append("isStateToHideCondition=" + z9 + " scrollable=" + AbstractC11819n9.m21124a(recyclerView) + ' ' + AbstractC11819n9.m21124a(floatingToolbarLayout));
                    AbstractC10659a.m20000a(floatingToolbarLayout, sb5.toString());
                }
                if (z9) {
                    appBarLayoutM21381i.m3619j(true);
                } else {
                    appBarLayoutM21381i.m3619j(false);
                    AbstractC10659a.m20002c(this, "Force disable floating appbar because of it is no scrollable");
                }
            }
        }
    }

    static {
        new WeakHashMap();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FloatingToolbarLayout(Context context) {
        this(context, null, 0, 6, null);
        AbstractC6405j.m14278f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ActionBarContextView getActionModeBarView() {
        return (ActionBarContextView) findViewById(R.id.action_mode_bar);
    }

    private final List<Integer> getToolbarChildPosition() {
        List list;
        List list2;
        List list3;
        List listMo21378a = getFloatingSlotProvider().mo21378a();
        int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(listMo21378a, 10));
        if (iM15647a < 16) {
            iM15647a = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM15647a);
        for (Object obj : listMo21378a) {
            linkedHashMap.put(((C11972e) obj).f45526a, obj);
        }
        C11972e c11972e = (C11972e) linkedHashMap.get(EnumC11966b.START_FIRST.getId());
        View view = null;
        View view2 = (c11972e == null || (list3 = c11972e.f45527b) == null) ? null : (View) AbstractC7332o.m15722J(list3);
        C11972e c11972e2 = (C11972e) linkedHashMap.get(EnumC11966b.START_SECOND.getId());
        View view3 = (c11972e2 == null || (list2 = c11972e2.f45527b) == null) ? null : (View) AbstractC7332o.m15722J(list2);
        C11972e c11972e3 = (C11972e) linkedHashMap.get(EnumC11966b.END_FIRST.getId());
        if (c11972e3 != null && (list = c11972e3.f45527b) != null) {
            view = (View) AbstractC7332o.m15722J(list);
        }
        View view4 = view;
        ArrayList arrayListM15782l = AbstractC7333p.m15782l(-1, -1, -1, -1, -1, -1);
        arrayListM15782l.set(0, Integer.valueOf(view2 != null ? view2.getLeft() : -1));
        arrayListM15782l.set(1, Integer.valueOf(view2 != null ? view2.getRight() : -1));
        arrayListM15782l.set(2, Integer.valueOf(view3 != null ? view3.getLeft() : -1));
        arrayListM15782l.set(3, Integer.valueOf(view3 != null ? view3.getRight() : -1));
        arrayListM15782l.set(4, Integer.valueOf(view4 != null ? view4.getLeft() : -1));
        arrayListM15782l.set(5, Integer.valueOf(view4 != null ? view4.getRight() : -1));
        return arrayListM15782l;
    }

    private final void setAlphaForTitleViCustomView(float f11) {
        Iterator it = this.f7097h3.iterator();
        while (it.hasNext()) {
            View viewFindViewById = findViewById(((Number) it.next()).intValue());
            if (viewFindViewById != null) {
                viewFindViewById.setAlpha(f11);
            }
        }
    }

    private final void setAlphaForToolbar(float f11) {
        Toolbar toolbar$material_release = getToolbar$material_release();
        if (toolbar$material_release != null) {
            toolbar$material_release.f1193U2 = f11;
            AppCompatTextView appCompatTextView = toolbar$material_release.f1198b;
            if (appCompatTextView != null) {
                appCompatTextView.setAlpha(f11);
            }
            Drawable background = toolbar$material_release.getBackground();
            if (background != null) {
                background.mutate().setAlpha((int) (ScoverState.TYPE_NFC_SMART_COVER * f11));
                AppCompatTextView appCompatTextView2 = toolbar$material_release.f1199c;
                if (appCompatTextView2 != null) {
                    appCompatTextView2.setAlpha(f11);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAlphaForToolbarTitleViGroup(float f11) {
        setAlphaForToolbar(f11);
        setAlphaForTitleViCustomView(f11);
    }

    private final void setTitleAlphaByCollapsingToolbarLayoutPolicy(AppBarLayout appBarLayout) {
        float height;
        float fM21079a = appBarLayout.f6867M2 ? appBarLayout.f6902z2 : AbstractC11770j8.m21079a(getContext());
        float height2 = appBarLayout.getHeight() * 0.143f;
        int iAbs = Math.abs(appBarLayout.getTop());
        if (appBarLayout.getBottom() > ((int) fM21079a) && appBarLayout.f6872Q2.f22831b != 2) {
            height = (iAbs - (appBarLayout.getHeight() * 0.35f)) * (150 / height2);
            if (height < 0.0f) {
                height = 0.0f;
            } else if (height > 255.0f) {
            }
            setAlphaForToolbarTitleViGroup(height / 255.0f);
        }
        Toolbar toolbar$material_release = getToolbar$material_release();
        if (toolbar$material_release != null) {
            toolbar$material_release.setTitleAccessibilityEnabled(true);
        }
        height = 255.0f;
        setAlphaForToolbarTitleViGroup(height / 255.0f);
    }

    /* JADX INFO: renamed from: A */
    public final void m3708A(boolean z9) {
        if (z9 == this.f7103n3) {
            AbstractC10659a.m20002c(this, "applyActionModeTransition skipped (no-op) entering:" + z9);
            return;
        }
        AbstractC10659a.m20002c(this, "applyActionModeTransition applying entering:" + z9);
        this.f7103n3 = z9;
        Toolbar toolbar$material_release = getToolbar$material_release();
        if (toolbar$material_release != null) {
            toolbar$material_release.setVisibility(z9 ? 4 : 0);
        }
        AbstractC11977g0.m21383r(this);
        if (this.f7103n3) {
            Iterator it = this.f7097h3.iterator();
            while (it.hasNext()) {
                View viewFindViewById = findViewById(((Number) it.next()).intValue());
                if (viewFindViewById != null) {
                    viewFindViewById.post(new RunnableC10523f1(7, this));
                }
            }
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m3709B(boolean z9, boolean z11) {
        long j11;
        AppBarLayout appBarLayout$material_release;
        float f11 = z9 ? 1.0f : 0.0f;
        if (this.f7094e3 != null) {
            if (this.f7109t3.isRunning() || z11) {
                this.f7109t3.cancel();
            }
            boolean skipAnimation$material_release = getSkipAnimation$material_release();
            C12001s0 c12001s0 = this.f7111v3;
            Integer numValueOf = null;
            if (skipAnimation$material_release) {
                this.f7109t3.cancel();
                this.f7110u3 = null;
                c12001s0.set(this.f7094e3, Float.valueOf(f11));
                return;
            }
            if (z9 && (appBarLayout$material_release = getAppBarLayout$material_release()) != null) {
                numValueOf = Integer.valueOf(appBarLayout$material_release.getBottom());
            }
            this.f7110u3 = numValueOf;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f7094e3, c12001s0, f11);
            AbstractC6405j.m14277e(objectAnimatorOfFloat, "ofFloat(...)");
            this.f7109t3 = objectAnimatorOfFloat;
            if (z11) {
                j11 = 0;
            } else {
                j11 = z9 ? this.f7098i3.f45659q : this.f7098i3.f45660r;
            }
            objectAnimatorOfFloat.setDuration(j11);
            objectAnimatorOfFloat.start();
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m3710C(AppBarLayout appbarLayout, boolean z9) {
        AppBarLayout appBarLayout$material_release;
        AbstractC6405j.m14278f(appbarLayout, "appbarLayout");
        if (this.f7109t3.isRunning()) {
            Integer num = this.f7110u3;
            if (num == null || Math.abs(appbarLayout.getBottom() - num.intValue()) <= 2) {
                return;
            } else {
                this.f7109t3.cancel();
            }
        }
        if (appbarLayout.getBottom() >= appbarLayout.f6902z2) {
            setTitleAlphaByCollapsingToolbarLayoutPolicy(appbarLayout);
            return;
        }
        if (z9) {
            setAlphaForToolbarTitleViGroup(0.0f);
            if (getAppBarLayout$material_release() == null || (appBarLayout$material_release = getAppBarLayout$material_release()) == null || appBarLayout$material_release.f6872Q2.f22831b != 2) {
                return;
            }
            setAlphaForToolbarTitleViGroup(1.0f);
        }
    }

    @Override // p546xa.AbstractC11977g0, android.view.ViewGroup
    public final void addView(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        AppBarLayout appBarLayout$material_release;
        if (!(view instanceof Toolbar)) {
            super.addView(view, i11, layoutParams);
            return;
        }
        Toolbar toolbar = (Toolbar) view;
        this.f7094e3 = toolbar;
        boolean z9 = this.f7099j3;
        C12006v c12006v = this.f45574i2;
        if (z9) {
            StringBuilder sb2 = new StringBuilder("enable Toolbar Item BG Transition enabled:");
            boolean z11 = this.f7100k3;
            sb2.append(z11);
            AbstractC10659a.m20002c(this, sb2.toString());
            this.f45700Z2 = z11;
            if (z11 && (appBarLayout$material_release = getAppBarLayout$material_release()) != null) {
                c12006v.m21436D((appBarLayout$material_release.f6872Q2.f22831b & 4) != 0 ? 1 : 2, true);
            }
        }
        if (this.f7101l3) {
            m21395q(this.f7102m3, true);
        }
        toolbar.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC5303g(toolbar, 2));
        super.addView(view, i11, layoutParams);
        setFloatingSlotProvider(null);
        getProjectionView$material_release().m21439G(0.0f, true);
        m21395q(false, false);
        C4716w c4716w = new C4716w(5, this);
        EnumC9711a enumC9711a = EnumC9711a.FLOATING_API;
        if (AbstractC11807m9.m21113a(enumC9711a)) {
            StringBuilder sb3 = new StringBuilder("[");
            sb3.append(enumC9711a.m18994b());
            sb3.append("] ");
            sb3.append("addFloatingBackgroundAnimatorListener(listener=" + c4716w + ") " + AbstractC11819n9.m21124a(this));
            AbstractC10659a.m20000a(this, sb3.toString());
        }
        if (!this.f45537A2) {
            c12006v.getClass();
            c12006v.f45730V1.addListener(c4716w);
        } else {
            C12006v c12006v2 = this.f45575j2;
            if (c12006v2 != null) {
                c12006v2.f45735Z2.add(c4716w);
            }
        }
    }

    @Override // p546xa.AbstractC11977g0
    /* JADX INFO: renamed from: d */
    public final void mo3711d() {
        C12760a floatingScrollableManager$material_release = this.f45545H2;
        if (floatingScrollableManager$material_release == null) {
            floatingScrollableManager$material_release = getFloatingScrollableManager$material_release();
        }
        int i11 = this.f45558R2;
        if (i11 != -1) {
            floatingScrollableManager$material_release.m22267k(i11);
        }
        Boolean bool = this.f45559S2;
        if (bool != null) {
            floatingScrollableManager$material_release.f47191b = bool.booleanValue();
        }
        Boolean bool2 = this.f45560T2;
        if (bool2 != null) {
            floatingScrollableManager$material_release.f47192c = bool2.booleanValue();
        }
        getFloatingScrollableManager$material_release().f47190a.mo22260b();
        AppBarLayout appBarLayout$material_release = getAppBarLayout$material_release();
        if (appBarLayout$material_release != null) {
            mo3712o(appBarLayout$material_release, appBarLayout$material_release.getTop());
        } else {
            C12760a floatingScrollableManager$material_release2 = getFloatingScrollableManager$material_release();
            int i12 = this.f7104o3;
            InterfaceC0322j0 interfaceC0322j0Mo22260b = floatingScrollableManager$material_release2.f47190a.mo22260b();
            if (interfaceC0322j0Mo22260b != null) {
                interfaceC0322j0Mo22260b.seslForceTopFadingEdgeClamped(i12);
            }
            AbstractC12005u0.m21419v(this, -1, this.f7105p3, "FloatingToolbarLayout_availBottom");
        }
        if (getWithAppBarLayout$material_release()) {
            return;
        }
        getFloatingScrollableManager$material_release().m22265i(getMeasuredHeight());
    }

    @Override // p546xa.AbstractC12005u0, p546xa.AbstractC11977g0, p183h3.InterfaceC5298b
    public AbstractC5299c getBehavior() {
        Context context = getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        return new FloatingToolbarBehavior(context, getAttrs());
    }

    @Override // p546xa.AbstractC12005u0, p546xa.AbstractC11977g0, p297m.InterfaceC7031a
    public /* bridge */ /* synthetic */ View getBlurTargetView() {
        return null;
    }

    @Override // p546xa.AbstractC12005u0, p546xa.AbstractC11977g0, p458ta.InterfaceC9782a
    public String getLogTag() {
        return "FloatingToolbarLayout";
    }

    @Override // p546xa.AbstractC12005u0, p546xa.AbstractC11977g0, p458ta.InterfaceC9782a
    public /* bridge */ /* synthetic */ String getPrefix() {
        return "";
    }

    @Override // p546xa.AbstractC11977g0
    public boolean getSkipSlotAnimationWhileBackgroundHidden$material_release() {
        return true;
    }

    @Override // p546xa.AbstractC11977g0
    public boolean getSyncReferenceViewAppearWithBackground$material_release() {
        return true;
    }

    public final Toolbar getToolbar$material_release() {
        Toolbar toolbar = this.f7094e3;
        if (toolbar != null) {
            AbstractC6405j.m14276d(toolbar, "null cannot be cast to non-null type androidx.appcompat.widget.Toolbar");
            return toolbar;
        }
        C3905q0 c3905q0 = new C3905q0(0, this);
        while (c3905q0.hasNext()) {
            View view = (View) c3905q0.next();
            if (view instanceof Toolbar) {
                Toolbar toolbar2 = (Toolbar) view;
                this.f7094e3 = toolbar2;
                return toolbar2;
            }
        }
        return null;
    }

    @Override // p546xa.AbstractC12005u0, p546xa.AbstractC11977g0, p458ta.InterfaceC9782a
    public /* bridge */ /* synthetic */ String getVersion() {
        return "[sesl9-material:2.0.33]";
    }

    @Override // p546xa.AbstractC11977g0
    /* JADX INFO: renamed from: o */
    public final void mo3712o(AppBarLayout appBarLayout, int i11) {
        int height = appBarLayout.getHeight() + i11;
        this.f7105p3 = height;
        int i12 = (int) appBarLayout.f6902z2;
        int i13 = i12 - height;
        if (i13 < 0) {
            i13 = 0;
        }
        int i14 = i13 - appBarLayout.f6862J2;
        if (i14 < 0) {
            i14 = 0;
        }
        this.f7104o3 = i14;
        C12760a floatingScrollableManager$material_release = getFloatingScrollableManager$material_release();
        int i15 = this.f7104o3;
        InterfaceC0322j0 interfaceC0322j0Mo22260b = floatingScrollableManager$material_release.f47190a.mo22260b();
        if (interfaceC0322j0Mo22260b != null) {
            interfaceC0322j0Mo22260b.seslForceTopFadingEdgeClamped(i15);
        }
        AbstractC12005u0.m21419v(this, -1, this.f7105p3, "FloatingToolbarLayout_availBottom");
        AbstractC12005u0.m21419v(this, i13, -1, "FloatingToolbarLayout_availTop");
        if (appBarLayout.f6873R2) {
            getFloatingScrollableManager$material_release().m22266j(i12, i13);
            getFloatingScrollableManager$material_release().m22263g(appBarLayout.getTop() + appBarLayout.getHeight());
            if (i12 - this.f7105p3 >= 0) {
                getFloatingScrollableManager$material_release().m22265i(i13);
            }
            C12760a floatingScrollableManager$material_release2 = getFloatingScrollableManager$material_release();
            floatingScrollableManager$material_release2.f47195f = appBarLayout.getTop() + appBarLayout.getMeasuredHeight();
            floatingScrollableManager$material_release2.m22268l();
        } else {
            getFloatingScrollableManager$material_release().m22266j(0, i13);
            getFloatingScrollableManager$material_release().m22263g((int) ((appBarLayout.getTop() + appBarLayout.getHeight()) - appBarLayout.f6902z2));
            C12760a floatingScrollableManager$material_release3 = getFloatingScrollableManager$material_release();
            floatingScrollableManager$material_release3.f47195f = (int) ((appBarLayout.getTop() + appBarLayout.getMeasuredHeight()) - appBarLayout.f6902z2);
            floatingScrollableManager$material_release3.m22268l();
        }
        Object objMo22260b = getFloatingScrollableManager$material_release().f47190a.mo22260b();
        View view = objMo22260b instanceof View ? (View) objMo22260b : null;
        if (view != null) {
            view.invalidate();
        }
        if (i11 != 0) {
            m21391k();
        }
        m3710C(appBarLayout, false);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        AbstractC6405j.m14278f(canvas, "canvas");
        super.onDraw(canvas);
        ViewStubCompat viewStubCompat = this.f7095f3;
        if (viewStubCompat != null) {
            viewStubCompat.bringToFront();
            viewStubCompat.invalidate();
        }
    }

    @Override // p546xa.AbstractC12005u0, p546xa.AbstractC11977g0, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        Toolbar toolbar;
        Toolbar toolbar$material_release = getToolbar$material_release();
        int i15 = 0;
        if (toolbar$material_release != null) {
            if (this.f7106q3) {
                this.f45573h2 = getAppBarLayout$material_release() != null;
                getProjectionView$material_release().m21440H(false);
                mo3711d();
                this.f7106q3 = false;
                this.f7108s3 = toolbar$material_release.getChildCount();
                int iMin = Math.min(3, toolbar$material_release.getChildCount());
                for (int i16 = 0; i16 < iMin; i16++) {
                    View childAt = toolbar$material_release.getChildAt(i16);
                    int i17 = i16 * 2;
                    this.f7107r3.set(i17, Integer.valueOf(childAt.getLeft()));
                    this.f7107r3.set(i17 + 1, Integer.valueOf(childAt.getRight()));
                }
            }
            if (!getWithAppBarLayout$material_release()) {
                getProjectionView$material_release().m21440H(false);
            }
            if (this.f7096g3 == null) {
                ActionBarContextView actionBarContextView = (ActionBarContextView) findViewById(R.id.action_mode_bar);
                this.f7096g3 = actionBarContextView;
                if (actionBarContextView != null) {
                    actionBarContextView.f942s2 = true;
                    actionBarContextView.f940r2 = new C11991n0(i15, this);
                    AbstractC10659a.m20002c(this, "actionModeBar found, syncing initial state visibility:" + actionBarContextView.getVisibility());
                    m3708A(actionBarContextView.getVisibility() == 0);
                    ViewTreeObserver viewTreeObserver = actionBarContextView.getViewTreeObserver();
                    viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC1725a(this, viewTreeObserver));
                }
            }
        } else {
            getProjectionView$material_release().m21440H(false);
        }
        Toolbar toolbar$material_release2 = getToolbar$material_release();
        if (toolbar$material_release2 != null) {
            toolbar$material_release2.f1220x2 = getAlpha() == 1.0f;
        }
        ActionBarContextView actionModeBarView = getActionModeBarView();
        if (actionModeBarView != null) {
            boolean z11 = !(getAlpha() == 1.0f);
            if (actionModeBarView.f939q2 != z11) {
                actionModeBarView.f939q2 = z11;
            }
        }
        super.onLayout(z9, i11, i12, i13, i14);
        if (toolbar$material_release == null || (toolbar = this.f7094e3) == null) {
            return;
        }
        if (this.f7108s3 != toolbar.getChildCount()) {
            EnumC9711a enumC9711a = EnumC9711a.FLOATING_LAYOUT;
            if (AbstractC11807m9.m21113a(enumC9711a)) {
                StringBuilder sb2 = new StringBuilder("[");
                StringBuilder sbM19446l = AbstractC10177l0.m19446l(enumC9711a, sb2, "] ", "startFloatingItemBackgroundRectAnimation reason=toolbarChildCount ");
                sbM19446l.append(this.f7108s3);
                sbM19446l.append(" -> ");
                sbM19446l.append(toolbar.getChildCount());
                sb2.append(sbM19446l.toString());
                AbstractC10659a.m20000a(this, sb2.toString());
            }
            AbstractC11977g0.m21383r(this);
            this.f7108s3 = toolbar.getChildCount();
            return;
        }
        ArrayList arrayListM15782l = AbstractC7333p.m15782l(-1, -1, -1, -1, -1, -1);
        int iMin2 = Math.min(3, toolbar.getChildCount());
        while (i15 < iMin2) {
            View childAt2 = toolbar.getChildAt(i15);
            int i18 = i15 * 2;
            arrayListM15782l.set(i18, Integer.valueOf(childAt2.getLeft()));
            arrayListM15782l.set(i18 + 1, Integer.valueOf(childAt2.getRight()));
            i15++;
        }
        if (AbstractC6405j.m14274b(this.f7107r3, arrayListM15782l)) {
            return;
        }
        EnumC9711a enumC9711a2 = EnumC9711a.FLOATING_LAYOUT;
        if (AbstractC11807m9.m21113a(enumC9711a2)) {
            StringBuilder sb3 = new StringBuilder("[");
            StringBuilder sbM19446l2 = AbstractC10177l0.m19446l(enumC9711a2, sb3, "] ", "startFloatingItemBackgroundRectAnimation reason=childrenPosition ");
            sbM19446l2.append(this.f7107r3);
            sbM19446l2.append(" -> ");
            sbM19446l2.append(arrayListM15782l);
            sb3.append(sbM19446l2.toString());
            AbstractC10659a.m20000a(this, sb3.toString());
        }
        AbstractC11977g0.m21383r(this);
        this.f7107r3 = arrayListM15782l;
    }

    @Override // p546xa.AbstractC11977g0, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i11, int i12) {
        ViewStubCompat viewStubCompat = this.f7095f3;
        if (viewStubCompat != null) {
            viewStubCompat.bringToFront();
            viewStubCompat.invalidate();
        }
        Toolbar toolbar$material_release = getToolbar$material_release();
        if (toolbar$material_release == null) {
            super.onMeasure(i11, i12);
            return;
        }
        measureChild(toolbar$material_release, i11, i12);
        setMeasuredDimension(getPaddingEnd() + getPaddingStart() + toolbar$material_release.getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + toolbar$material_release.getMeasuredHeight());
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingStart()) - getPaddingEnd(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824);
        getProjectionView$material_release().measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        C12006v c12006v = this.f45575j2;
        if (c12006v != null) {
            c12006v.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        }
        ActionBarContextView actionModeBarView = getActionModeBarView();
        if (actionModeBarView != null) {
            actionModeBarView.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingStart()) - getPaddingEnd(), 1073741824), i12);
        }
        AppBarLayout appBarLayout$material_release = getAppBarLayout$material_release();
        if (appBarLayout$material_release == null) {
            return;
        }
        int i13 = 0;
        while (true) {
            if (!(i13 < appBarLayout$material_release.getChildCount())) {
                return;
            }
            int i14 = i13 + 1;
            View childAt = appBarLayout$material_release.getChildAt(i13);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            if (childAt instanceof CollapsingToolbarLayout) {
                ((CollapsingToolbarLayout) childAt).setMinimumHeight(toolbar$material_release.getMeasuredHeight());
                return;
            }
            i13 = i14;
        }
    }

    @Override // p546xa.AbstractC11977g0
    public void setAnimationConfig(C11964a config) {
        AbstractC6405j.m14278f(config, "config");
        super.setAnimationConfig(config);
        if (config instanceof C11999r0) {
            this.f7098i3 = (C11999r0) config;
        }
    }

    @Override // p546xa.AbstractC11977g0
    @InterfaceC6854c
    public void setFloatingAware(InterfaceC11968c interfaceC11968c) {
        InterfaceC11968c c11995p0 = interfaceC11968c == null ? new C11995p0(this) : interfaceC11968c;
        if (interfaceC11968c == null) {
            AbstractC10659a.m20002c(this, "Use default FloatingToolbarAware FloatingAware");
        } else {
            AbstractC10659a.m20002c(this, "Use custom CustomAware(Toolbar) FloatingAware");
        }
        this.f45554O2 = c11995p0;
        this.f45555P2 = null;
        setFloatingCapsuleSlotProvider(new C11970d(c11995p0));
    }

    @Override // p546xa.AbstractC11977g0
    public void setFloatingSlotProvider(InterfaceC11989m0 interfaceC11989m0) {
        if (interfaceC11989m0 == null) {
            interfaceC11989m0 = new C11997q0(this);
        }
        super.setFloatingSlotProvider(interfaceC11989m0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FloatingToolbarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        AbstractC6405j.m14278f(context, "context");
    }

    public /* synthetic */ FloatingToolbarLayout(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingToolbarLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        AbstractC6405j.m14278f(context, "context");
        this.f7097h3 = new ArrayList();
        this.f7098i3 = new C11999r0();
        this.f7106q3 = true;
        AbstractC7333p.m15782l(-1, -1, -1, -1, -1, -1);
        this.f7107r3 = AbstractC7333p.m15782l(-1, -1, -1, -1, -1, -1);
        this.f7109t3 = new ObjectAnimator();
        this.f7111v3 = new C12001s0(this);
        setAnimationConfig(new C11999r0());
        LayoutInflater.from(context).inflate(R.layout.sesl_floating_appbar_action_mode_view_stub, (ViewGroup) this, true);
        ViewStubCompat viewStubCompat = (ViewStubCompat) findViewById(R.id.action_mode_bar_stub);
        this.f7095f3 = viewStubCompat;
        if (viewStubCompat != null) {
            viewStubCompat.setOnInflateListener(new C7441d(25));
        }
        AbstractC8939k.m18231a(context, attributeSet, i11, 0);
        int[] iArr = AbstractC3985a.f20726k;
        AbstractC8939k.m18232b(context, attributeSet, iArr, i11, 0, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i11, 0);
        AbstractC6405j.m14277e(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            this.f7099j3 = true;
            this.f7100k3 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            this.f7101l3 = true;
            this.f7102m3 = typedArrayObtainStyledAttributes.getBoolean(1, false);
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
