package p579ya;

import android.graphics.Rect;
import android.view.View;
import androidx.core.widget.InterfaceC0322j0;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.samsung.android.ocr.AbstractC2834b;
import fk.ViewOnLayoutChangeListenerC4756e;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import p458ta.InterfaceC9782a;
import p474u9.AbstractC10177l0;
import p495v3.AbstractC10659a;
import p546xa.C12004u;
import za.C13071b;
import za.C13072c;
import za.InterfaceC13073d;

/* JADX INFO: renamed from: ya.a */
/* JADX INFO: loaded from: classes.dex */
public final class C12760a implements InterfaceC13073d, InterfaceC9782a {

    /* JADX INFO: renamed from: M */
    public static final WeakHashMap f47184M = new WeakHashMap();

    /* JADX INFO: renamed from: Q */
    public static final WeakHashMap f47185Q = new WeakHashMap();

    /* JADX INFO: renamed from: X */
    public static final WeakHashMap f47186X = new WeakHashMap();

    /* JADX INFO: renamed from: Y */
    public static final Object f47187Y = new Object();

    /* JADX INFO: renamed from: H */
    public int f47188H;

    /* JADX INFO: renamed from: L */
    public ViewOnLayoutChangeListenerC4756e f47189L;

    /* JADX INFO: renamed from: a */
    public InterfaceC13073d f47190a;

    /* JADX INFO: renamed from: d */
    public int f47193d;

    /* JADX INFO: renamed from: f */
    public int f47195f;

    /* JADX INFO: renamed from: s */
    public int f47196s;

    /* JADX INFO: renamed from: b */
    public boolean f47191b = true;

    /* JADX INFO: renamed from: c */
    public boolean f47192c = true;

    /* JADX INFO: renamed from: e */
    public final LinkedHashMap f47194e = new LinkedHashMap();

    public C12760a(InterfaceC13073d interfaceC13073d) {
        this.f47190a = interfaceC13073d;
    }

    @Override // za.InterfaceC13073d
    /* JADX INFO: renamed from: a */
    public final boolean mo22259a(int i11, int i12, int i13, int i14) {
        return this.f47190a.mo22259a(i11, i12, i13, i14);
    }

    @Override // za.InterfaceC13073d
    /* JADX INFO: renamed from: b */
    public final InterfaceC0322j0 mo22260b() {
        return this.f47190a.mo22260b();
    }

    @Override // za.InterfaceC13073d
    /* JADX INFO: renamed from: c */
    public final void mo15594c(C12004u listener) {
        AbstractC6405j.m14278f(listener, "listener");
        this.f47190a.mo15594c(listener);
    }

    @Override // za.InterfaceC13073d
    /* JADX INFO: renamed from: d */
    public final void mo15595d(C12004u listener) {
        AbstractC6405j.m14278f(listener, "listener");
        this.f47190a.mo15595d(listener);
    }

    @Override // za.InterfaceC13073d
    public final void dispose() {
        m22262f();
        this.f47190a.dispose();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public final void m22261e(boolean z9) {
        LinkedHashMap linkedHashMap = this.f47194e;
        if (linkedHashMap.isEmpty()) {
            return;
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        int iIntValue = 0;
        int iIntValue2 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Pair pair = (Pair) ((Map.Entry) it.next()).getValue();
            Object obj = pair.f28131a;
            if (((Number) obj).intValue() == -1) {
                obj = null;
            }
            Integer num = (Integer) obj;
            iIntValue2 += num != null ? num.intValue() : 0;
            Object obj2 = pair.f28132b;
            Integer num2 = (Integer) (((Number) obj2).intValue() != -1 ? obj2 : null);
            iIntValue += num2 != null ? num2.intValue() : 0;
        }
        int i11 = iIntValue + this.f47193d;
        new Rect(0, iIntValue2, 0, i11);
        InterfaceC0322j0 interfaceC0322j0Mo22260b = this.f47190a.mo22260b();
        if (interfaceC0322j0Mo22260b != 0) {
            View view = interfaceC0322j0Mo22260b instanceof View ? (View) interfaceC0322j0Mo22260b : null;
            if (view != null) {
                Rect rect = new Rect(0, iIntValue2, view.getMeasuredWidth(), view.getMeasuredHeight() - i11);
                AbstractC10659a.m20000a(this, "reapplyAvailBounds tags=" + linkedHashMap + " windowInsetBottom=" + this.f47193d + " -> " + rect);
                interfaceC0322j0Mo22260b.seslSetAvailableBounds(rect, z9);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m22262f() {
        ViewOnLayoutChangeListenerC4756e viewOnLayoutChangeListenerC4756e = this.f47189L;
        if (viewOnLayoutChangeListenerC4756e != null) {
            Object objMo22260b = this.f47190a.mo22260b();
            View view = objMo22260b instanceof View ? (View) objMo22260b : null;
            if (view != null) {
                view.removeOnLayoutChangeListener(viewOnLayoutChangeListenerC4756e);
            }
        }
        this.f47189L = null;
    }

    /* JADX INFO: renamed from: g */
    public final void m22263g(int i11) {
        InterfaceC0322j0 interfaceC0322j0Mo22260b;
        StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "setFadingEdgeBottomOffset offset=", " manage=");
        sbM19444j.append(this.f47192c);
        sbM19444j.append(" scrollable=");
        InterfaceC0322j0 interfaceC0322j0Mo22260b2 = this.f47190a.mo22260b();
        sbM19444j.append(interfaceC0322j0Mo22260b2 != null ? interfaceC0322j0Mo22260b2.hashCode() : 0);
        AbstractC10659a.m20000a(this, sbM19444j.toString());
        if (!this.f47192c || (interfaceC0322j0Mo22260b = this.f47190a.mo22260b()) == null) {
            return;
        }
        interfaceC0322j0Mo22260b.seslSetBottomScrollOffset(i11);
    }

    @Override // p458ta.InterfaceC9782a
    public final String getLogTag() {
        return "FloatingScrollableManager";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public final void m22264h(InterfaceC0322j0 floatingScrollableView) {
        InterfaceC13073d c13071b;
        AbstractC6405j.m14278f(floatingScrollableView, "floatingScrollableView");
        AbstractC10659a.m20002c(this, "setFloatingScrollableView floatingScrollableView=" + floatingScrollableView.hashCode());
        if (!AbstractC6405j.m14274b(this.f47190a.mo22260b(), floatingScrollableView)) {
            m22262f();
            if (floatingScrollableView instanceof RecyclerView) {
                c13071b = new C13072c((RecyclerView) floatingScrollableView);
            } else {
                c13071b = floatingScrollableView instanceof NestedScrollView ? new C13071b((NestedScrollView) floatingScrollableView) : null;
            }
            if (c13071b == null) {
                throw new IllegalArgumentException("Unsupported SeslScrollable type for setFloatingScrollableView: " + floatingScrollableView + ". Only RecyclerView and NestedScrollView are supported.");
            }
            AbstractC10659a.m20002c(this, "setFloatingScrollableView change Adapter=" + c13071b);
            this.f47190a = c13071b;
        }
        View view = floatingScrollableView instanceof View ? (View) floatingScrollableView : null;
        m22262f();
        if (view == null) {
            return;
        }
        ViewOnLayoutChangeListenerC4756e viewOnLayoutChangeListenerC4756e = new ViewOnLayoutChangeListenerC4756e(4, this);
        this.f47189L = viewOnLayoutChangeListenerC4756e;
        view.addOnLayoutChangeListener(viewOnLayoutChangeListenerC4756e);
    }

    /* JADX INFO: renamed from: i */
    public final void m22265i(int i11) {
        int iMax = Math.max(0, i11);
        if (this.f47196s == iMax) {
            return;
        }
        AbstractC10659a.m20000a(this, "setFloatingToolbarLayoutHeight " + this.f47196s + " -> " + iMax);
        this.f47196s = iMax;
        InterfaceC0322j0 interfaceC0322j0Mo22260b = this.f47190a.mo22260b();
        if (interfaceC0322j0Mo22260b != null) {
            interfaceC0322j0Mo22260b.seslSetHoverTopPadding(this.f47196s);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m22266j(int i11, int i12) {
        this.f47188H = i11;
        AbstractC10659a.m20000a(this, "setScrollBarTopOffset collapsedHeight=" + i11 + " offset=" + i12);
        InterfaceC0322j0 interfaceC0322j0Mo22260b = this.f47190a.mo22260b();
        if (interfaceC0322j0Mo22260b != null) {
            interfaceC0322j0Mo22260b.seslSetScrollBarTopOffset(i12);
        }
        InterfaceC0322j0 interfaceC0322j0Mo22260b2 = this.f47190a.mo22260b();
        if (interfaceC0322j0Mo22260b2 != null) {
            interfaceC0322j0Mo22260b2.seslSetScrollBarBottomOffset(this.f47188H + this.f47193d);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m22267k(int i11) {
        int i12 = this.f47193d;
        this.f47193d = i11;
        if (i12 != i11) {
            StringBuilder sbM8502s = AbstractC2834b.m8502s("windowInsetBottom ", " -> ", ", scrollable=", i12, i11);
            InterfaceC0322j0 interfaceC0322j0Mo22260b = this.f47190a.mo22260b();
            sbM8502s.append(interfaceC0322j0Mo22260b != null ? interfaceC0322j0Mo22260b.hashCode() : 0);
            AbstractC10659a.m20002c(this, sbM8502s.toString());
        }
        int i13 = this.f47193d;
        AbstractC10659a.m20000a(this, "setFloatingBottomLayoutHeight height=-1 bottomLayoutHeight=0 windowInsetBottom=" + this.f47193d + " -> hoverBottomPadding=" + i13);
        InterfaceC0322j0 interfaceC0322j0Mo22260b2 = this.f47190a.mo22260b();
        if (interfaceC0322j0Mo22260b2 != null) {
            interfaceC0322j0Mo22260b2.seslSetHoverBottomPadding(i13);
        }
        InterfaceC0322j0 interfaceC0322j0Mo22260b3 = this.f47190a.mo22260b();
        if (interfaceC0322j0Mo22260b3 != null) {
            interfaceC0322j0Mo22260b3.seslSetScrollBarBottomOffset(this.f47188H + this.f47193d);
        }
        m22268l();
        if (i12 != i11) {
            Object objMo22260b = this.f47190a.mo22260b();
            View view = objMo22260b instanceof View ? (View) objMo22260b : null;
            if (view != null) {
                view.requestLayout();
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m22268l() {
        int iSeslGetGoToTopDefaultBottomPadding;
        if (!this.f47191b) {
            AbstractC10659a.m20000a(this, "updateGoToTopOffset off");
            return;
        }
        InterfaceC0322j0 interfaceC0322j0Mo22260b = this.f47190a.mo22260b();
        if (interfaceC0322j0Mo22260b == null || (iSeslGetGoToTopDefaultBottomPadding = interfaceC0322j0Mo22260b.seslGetGoToTopDefaultBottomPadding() + this.f47195f + this.f47193d) == interfaceC0322j0Mo22260b.seslGetGoToTopBottomPadding()) {
            return;
        }
        interfaceC0322j0Mo22260b.seslSetGoToTopBottomPadding(iSeslGetGoToTopDefaultBottomPadding);
    }
}
