package com.google.android.material.oneui.floatingactioncontainer;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p142f8.C4652l;
import p183h3.C5302f;
import p453t3.EnumC9711a;
import p474u9.AbstractC10177l0;
import p495v3.AbstractC10659a;
import p545x9.AbstractC11807m9;
import p546xa.AbstractC11977g0;
import p546xa.AbstractC12005u0;
import p546xa.C12003t0;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001b\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m14256d2 = {"com/google/android/material/oneui/floatingactioncontainer/FloatingTopLayout$FloatingTopBehavior", "Lxa/u0;", "T", "Lcom/google/android/material/oneui/floatingactioncontainer/FloatingGroupLayout$FloatingActionBehavior;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "material_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public class FloatingTopLayout$FloatingTopBehavior<T extends AbstractC12005u0> extends FloatingGroupLayout$FloatingActionBehavior<T> {

    /* JADX INFO: renamed from: a */
    public AppBarLayout f7112a;

    /* JADX INFO: renamed from: b */
    public boolean f7113b;

    /* JADX INFO: renamed from: c */
    public C12003t0 f7114c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingTopLayout$FloatingTopBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC6405j.m14278f(context, "context");
        this.f7113b = true;
    }

    /* JADX INFO: renamed from: u */
    public static String m3717u(int i11) {
        String strM19441g = (i11 & 4) != 0 ? "HIDE " : "";
        if ((i11 & 2) != 0) {
            strM19441g = strM19441g.concat("COLLAPSED ");
        }
        if ((i11 & 1) != 0) {
            strM19441g = AbstractC10177l0.m19441g(strM19441g, "EXPANDED");
        }
        return "[ " + AbstractC12165o.m21669X(strM19441g).toString() + " ]";
    }

    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: c */
    public final void mo3693c(C5302f c5302f) {
        if ((c5302f.f24557f == -1 ? c5302f : null) != null) {
            AbstractC10659a.m20001b(this, "anchorId is not set");
        }
        C5302f c5302f2 = c5302f.f24554c == 0 ? c5302f : null;
        if (c5302f2 != null) {
            c5302f2.f24554c = 48;
        }
        if (c5302f.f24555d != 0) {
            c5302f = null;
        }
        if (c5302f != null) {
            c5302f.f24555d = 80;
        }
    }

    @Override // com.google.android.material.oneui.floatingactioncontainer.FloatingGroupLayout$FloatingActionBehavior, p183h3.AbstractC5299c
    /* JADX INFO: renamed from: h */
    public /* bridge */ /* synthetic */ boolean mo3645h(CoordinatorLayout coordinatorLayout, View view, int i11) {
        mo3714w(coordinatorLayout, (AbstractC12005u0) view, i11);
        return false;
    }

    @Override // com.google.android.material.oneui.floatingactioncontainer.FloatingGroupLayout$FloatingActionBehavior
    /* JADX INFO: renamed from: t */
    public /* bridge */ /* synthetic */ boolean mo3645h(CoordinatorLayout coordinatorLayout, AbstractC11977g0 abstractC11977g0, int i11) {
        mo3714w(coordinatorLayout, (AbstractC12005u0) abstractC11977g0, i11);
        return false;
    }

    /* JADX INFO: renamed from: v */
    public void mo3713v(int i11, int i12, AbstractC12005u0 abstractC12005u0) {
        AbstractC10659a.m20002c(this, "AppBarState Changed old:" + m3717u(i11) + " new:" + m3717u(i12));
        int i13 = i12 & 4;
        if (i13 != 0 && (i11 & 4) == 0) {
            AbstractC12005u0.m21420w(abstractC12005u0, true, 6);
        } else if (i13 == 0 && (i11 & 4) != 0) {
            AbstractC12005u0.m21420w(abstractC12005u0, false, 6);
        }
        abstractC12005u0.m21421x(i12, true);
    }

    /* JADX INFO: renamed from: w */
    public void mo3714w(CoordinatorLayout coordinatorLayout, AbstractC12005u0 abstractC12005u0, int i11) {
        List listM800d = coordinatorLayout.m800d(abstractC12005u0);
        AbstractC6405j.m14277e(listM800d, "getDependencies(...)");
        AppBarLayout appBarLayoutM21381i = AbstractC11977g0.m21381i(listM800d);
        if (appBarLayoutM21381i != null) {
            C4652l c4652l = appBarLayoutM21381i.f6872Q2;
            AbstractC10659a.m20000a(this, "onLayoutChild of Behavior AppBarState " + m3717u(c4652l.f22831b));
            if (this.f7113b) {
                int i12 = c4652l.f22831b;
                if (i12 != 0) {
                    if ((i12 & 4) != 0) {
                        AbstractC12005u0.m21420w(abstractC12005u0, true, 4);
                    } else {
                        AbstractC12005u0.m21420w(abstractC12005u0, false, 4);
                    }
                }
                int i13 = AbstractC12005u0.f45699d3;
                abstractC12005u0.m21421x(i12, false);
                C12003t0 c12003t0 = new C12003t0(this, abstractC12005u0);
                EnumC9711a category = EnumC9711a.APPBAR_API;
                AbstractC6405j.m14278f(category, "category");
                if (AbstractC11807m9.m21113a(category)) {
                    StringBuilder sb2 = new StringBuilder("[");
                    sb2.append(category.m18994b());
                    sb2.append("] ");
                    int i14 = AppBarLayout.f6851U2;
                    sb2.append("seslAddAppBarStateChangedListener(listener=" + c12003t0 + ")");
                    Log.d("AppBarLayout", sb2.toString());
                }
                if (appBarLayoutM21381i.f6869O2 == null) {
                    appBarLayoutM21381i.f6869O2 = new ArrayList();
                }
                if (!appBarLayoutM21381i.f6869O2.contains(c12003t0)) {
                    appBarLayoutM21381i.f6869O2.add(c12003t0);
                }
                this.f7114c = c12003t0;
                this.f7113b = false;
                AbstractC11977g0.m21383r(abstractC12005u0);
            }
            this.f7112a = appBarLayoutM21381i;
        }
    }
}
