package p255k1;

import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p017ui.focus.C0298a;
import androidx.fragment.app.C0436e0;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.Arrays;
import je.C6146a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import mu.AbstractC7332o;
import p003a2.AbstractC0015b1;
import p003a2.AbstractC0025f;
import p008a7.C0138j0;
import p025b2.C0988h;
import p040c0.C1265a;
import p042c2.AbstractC1426f;
import p042c2.AbstractC1440j1;
import p042c2.AbstractC1450n;
import p042c2.C1433h0;
import p042c2.C1488z1;
import p081d2.C3790r;
import p115e8.C4206c;
import p135f1.AbstractC4518k;
import p163g0.C4980r0;
import p180h0.C5205e;
import p180h0.C5217q;
import p180h0.C5222v;
import p200hv.C5479h;
import p206i0.C5560i;
import p206i0.C5566l;
import p206i0.C5568m;
import p274l1.C6519d;
import p450t0.C9691x0;
import p492v0.C10629d;

/* JADX INFO: renamed from: k1.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6258e {

    /* JADX INFO: renamed from: a */
    public static final int[] f27704a = new int[2];

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX INFO: renamed from: A */
    public static final void m14079A(C6274u c6274u) {
        C0138j0 c0138j0;
        AbstractC4518k abstractC4518k = c6274u.f22174a;
        if (!abstractC4518k.f22173Y) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        C1433h0 c1433h0M3137v = AbstractC1426f.m3137v(c6274u);
        AbstractC4518k abstractC4518k2 = abstractC4518k;
        while (c1433h0M3137v != null) {
            if ((((AbstractC4518k) c1433h0M3137v.f5763p2.f389f).f22177d & 5120) != 0) {
                while (abstractC4518k2 != null) {
                    int i11 = abstractC4518k2.f22176c;
                    if ((i11 & 5120) != 0) {
                        if (abstractC4518k2 != abstractC4518k && (i11 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                            return;
                        }
                        if ((i11 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
                            ?? M3121f = abstractC4518k2;
                            ?? c10629d = 0;
                            while (M3121f != 0) {
                                if (M3121f instanceof InterfaceC6256c) {
                                    InterfaceC6256c interfaceC6256c = (InterfaceC6256c) M3121f;
                                    interfaceC6256c.mo3089a0(m14104o(interfaceC6256c));
                                } else if ((M3121f.f22176c & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0 && (M3121f instanceof AbstractC1450n)) {
                                    AbstractC4518k abstractC4518k3 = ((AbstractC1450n) M3121f).f5839V1;
                                    int i12 = 0;
                                    M3121f = M3121f;
                                    c10629d = c10629d;
                                    while (abstractC4518k3 != null) {
                                        if ((abstractC4518k3.f22176c & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
                                            i12++;
                                            c10629d = c10629d;
                                            if (i12 == 1) {
                                                M3121f = abstractC4518k3;
                                            } else {
                                                if (c10629d == 0) {
                                                    c10629d = new C10629d(new AbstractC4518k[16]);
                                                }
                                                if (M3121f != 0) {
                                                    c10629d.m19930b(M3121f);
                                                    M3121f = 0;
                                                }
                                                c10629d.m19930b(abstractC4518k3);
                                            }
                                        }
                                        abstractC4518k3 = abstractC4518k3.f22179f;
                                        M3121f = M3121f;
                                        c10629d = c10629d;
                                    }
                                    if (i12 == 1) {
                                    }
                                }
                                M3121f = AbstractC1426f.m3121f(c10629d);
                            }
                        }
                    }
                    abstractC4518k2 = abstractC4518k2.f22178e;
                }
            }
            c1433h0M3137v = c1433h0M3137v.m3184t();
            abstractC4518k2 = (c1433h0M3137v == null || (c0138j0 = c1433h0M3137v.f5763p2) == null) ? null : (C1488z1) c0138j0.f388e;
        }
    }

    /* JADX INFO: renamed from: B */
    public static final Boolean m14080B(C6274u c6274u) {
        Boolean boolValueOf;
        C6146a c6146aM14083E = m14083E(c6274u);
        C6276w c6276w = new C6276w(c6274u, 1);
        try {
            if (c6146aM14083E.f27438a) {
                C6146a.m13924b(c6146aM14083E);
            }
            c6146aM14083E.f27438a = true;
            ((C10629d) c6146aM14083E.f27440c).m19930b(c6276w);
            int i11 = AbstractC6275v.f27740a[m14112w(c6274u).ordinal()];
            if (i11 == 1) {
                boolValueOf = Boolean.valueOf(m14113x(c6274u));
            } else if (i11 != 2) {
                if (i11 != 3 && i11 != 4) {
                    throw new C0436e0(7);
                }
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.TRUE;
            }
            C6146a.m13925c(c6146aM14083E);
            return boolValueOf;
        } catch (Throwable th2) {
            C6146a.m13925c(c6146aM14083E);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: C */
    public static final boolean m14081C(C6274u c6274u, C6274u c6274u2) {
        AbstractC4518k abstractC4518kM3121f;
        AbstractC4518k abstractC4518kM3121f2;
        C0138j0 c0138j0;
        C0138j0 c0138j1;
        AbstractC4518k abstractC4518k = c6274u2.f22174a;
        if (!abstractC4518k.f22173Y) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        AbstractC4518k abstractC4518k2 = abstractC4518k.f22178e;
        C1433h0 c1433h0M3137v = AbstractC1426f.m3137v(c6274u2);
        loop0: while (true) {
            if (c1433h0M3137v == null) {
                abstractC4518kM3121f = null;
                break;
            }
            if ((((AbstractC4518k) c1433h0M3137v.f5763p2.f389f).f22177d & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                while (abstractC4518k2 != null) {
                    if ((abstractC4518k2.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                        abstractC4518kM3121f = abstractC4518k2;
                        C10629d c10629d = null;
                        while (abstractC4518kM3121f != null) {
                            if (abstractC4518kM3121f instanceof C6274u) {
                                break loop0;
                            }
                            if ((abstractC4518kM3121f.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 && (abstractC4518kM3121f instanceof AbstractC1450n)) {
                                int i11 = 0;
                                for (AbstractC4518k abstractC4518k3 = ((AbstractC1450n) abstractC4518kM3121f).f5839V1; abstractC4518k3 != null; abstractC4518k3 = abstractC4518k3.f22179f) {
                                    if ((abstractC4518k3.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            abstractC4518kM3121f = abstractC4518k3;
                                        } else {
                                            if (c10629d == null) {
                                                c10629d = new C10629d(new AbstractC4518k[16]);
                                            }
                                            if (abstractC4518kM3121f != null) {
                                                c10629d.m19930b(abstractC4518kM3121f);
                                                abstractC4518kM3121f = null;
                                            }
                                            c10629d.m19930b(abstractC4518k3);
                                        }
                                    }
                                }
                                if (i11 == 1) {
                                }
                            }
                            abstractC4518kM3121f = AbstractC1426f.m3121f(c10629d);
                        }
                    }
                    abstractC4518k2 = abstractC4518k2.f22178e;
                }
            }
            c1433h0M3137v = c1433h0M3137v.m3184t();
            abstractC4518k2 = (c1433h0M3137v == null || (c0138j1 = c1433h0M3137v.f5763p2) == null) ? null : (C1488z1) c0138j1.f388e;
        }
        if (!AbstractC6405j.m14274b(abstractC4518kM3121f, c6274u)) {
            throw new IllegalStateException("Non child node cannot request focus.");
        }
        int i12 = AbstractC6275v.f27741b[c6274u.m14123w0().ordinal()];
        if (i12 == 1) {
            m14105p(c6274u2);
            c6274u.m14121A0(EnumC6272s.ActiveParent);
            return true;
        }
        if (i12 != 2) {
            if (i12 != 3) {
                if (i12 != 4) {
                    throw new C0436e0(7);
                }
                AbstractC4518k abstractC4518k4 = c6274u.f22174a;
                if (!abstractC4518k4.f22173Y) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                AbstractC4518k abstractC4518k5 = abstractC4518k4.f22178e;
                C1433h0 c1433h0M3137v2 = AbstractC1426f.m3137v(c6274u);
                loop4: while (true) {
                    if (c1433h0M3137v2 == null) {
                        abstractC4518kM3121f2 = null;
                        break;
                    }
                    if ((((AbstractC4518k) c1433h0M3137v2.f5763p2.f389f).f22177d & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                        while (abstractC4518k5 != null) {
                            if ((abstractC4518k5.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                                abstractC4518kM3121f2 = abstractC4518k5;
                                C10629d c10629d2 = null;
                                while (abstractC4518kM3121f2 != null) {
                                    if (abstractC4518kM3121f2 instanceof C6274u) {
                                        break loop4;
                                    }
                                    if ((abstractC4518kM3121f2.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 && (abstractC4518kM3121f2 instanceof AbstractC1450n)) {
                                        int i13 = 0;
                                        for (AbstractC4518k abstractC4518k6 = ((AbstractC1450n) abstractC4518kM3121f2).f5839V1; abstractC4518k6 != null; abstractC4518k6 = abstractC4518k6.f22179f) {
                                            if ((abstractC4518k6.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                                                i13++;
                                                if (i13 == 1) {
                                                    abstractC4518kM3121f2 = abstractC4518k6;
                                                } else {
                                                    if (c10629d2 == null) {
                                                        c10629d2 = new C10629d(new AbstractC4518k[16]);
                                                    }
                                                    if (abstractC4518kM3121f2 != null) {
                                                        c10629d2.m19930b(abstractC4518kM3121f2);
                                                        abstractC4518kM3121f2 = null;
                                                    }
                                                    c10629d2.m19930b(abstractC4518k6);
                                                }
                                            }
                                        }
                                        if (i13 == 1) {
                                        }
                                    }
                                    abstractC4518kM3121f2 = AbstractC1426f.m3121f(c10629d2);
                                }
                            }
                            abstractC4518k5 = abstractC4518k5.f22178e;
                        }
                    }
                    c1433h0M3137v2 = c1433h0M3137v2.m3184t();
                    abstractC4518k5 = (c1433h0M3137v2 == null || (c0138j0 = c1433h0M3137v2.f5763p2) == null) ? null : (C1488z1) c0138j0.f388e;
                }
                C6274u c6274u3 = (C6274u) abstractC4518kM3121f2;
                if (c6274u3 == null && ((Boolean) ((C0298a) ((C3790r) AbstractC1426f.m3138w(c6274u)).getFocusOwner()).f1399a.invoke(null, null)).booleanValue()) {
                    m14105p(c6274u2);
                    c6274u.m14121A0(EnumC6272s.ActiveParent);
                    return true;
                }
                if (c6274u3 != null && m14081C(c6274u3, c6274u)) {
                    boolean zM14081C = m14081C(c6274u, c6274u2);
                    if (c6274u.m14123w0() != EnumC6272s.ActiveParent) {
                        throw new IllegalStateException("Deactivated node is focused");
                    }
                    if (zM14081C) {
                        m14079A(c6274u3);
                    }
                    return zM14081C;
                }
            } else {
                if (m14103n(c6274u) == null) {
                    throw new IllegalArgumentException("ActiveParent with no focused child");
                }
                C6274u c6274uM14103n = m14103n(c6274u);
                if (c6274uM14103n != null ? m14094e(c6274uM14103n, false) : true) {
                    m14105p(c6274u2);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: D */
    public static final boolean m14082D(View view, Integer num, Rect rect) {
        if (!(view instanceof ViewGroup)) {
            return view.requestFocus(num.intValue(), rect);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.isFocused()) {
            return true;
        }
        if ((!viewGroup.isFocusable() || view.hasFocus()) && !(view instanceof C3790r)) {
            if (rect != null) {
                View viewFindNextFocusFromRect = FocusFinder.getInstance().findNextFocusFromRect(viewGroup, rect, num.intValue());
                return viewFindNextFocusFromRect != null ? viewFindNextFocusFromRect.requestFocus(num.intValue(), rect) : view.requestFocus(num.intValue(), rect);
            }
            View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(viewGroup, view.hasFocus() ? view.findFocus() : null, num.intValue());
            return viewFindNextFocus != null ? viewFindNextFocus.requestFocus(num.intValue()) : view.requestFocus(num.intValue());
        }
        return view.requestFocus(num.intValue(), rect);
    }

    /* JADX INFO: renamed from: E */
    public static final C6146a m14083E(C6274u c6274u) {
        return ((C0298a) ((C3790r) AbstractC1426f.m3138w(c6274u)).getFocusOwner()).f1404f;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x009a  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:96:0x0174  */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object, java.util.Collection] */
    /* JADX INFO: renamed from: F */
    public static final Object m14084F(C6274u c6274u, int i11, Function1 function1) {
        Object objInvoke;
        AbstractC4518k abstractC4518kM3121f;
        C5568m c5568m;
        int i12;
        C5222v c5222v;
        C0138j0 c0138j0;
        AbstractC4518k abstractC4518k = c6274u.f22174a;
        if (!abstractC4518k.f22173Y) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        AbstractC4518k abstractC4518k2 = abstractC4518k.f22178e;
        C1433h0 c1433h0M3137v = AbstractC1426f.m3137v(c6274u);
        loop0: while (true) {
            objInvoke = null;
            if (c1433h0M3137v == null) {
                abstractC4518kM3121f = null;
                break;
            }
            if ((((AbstractC4518k) c1433h0M3137v.f5763p2.f389f).f22177d & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                while (abstractC4518k2 != null) {
                    if ((abstractC4518k2.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                        abstractC4518kM3121f = abstractC4518k2;
                        C10629d c10629d = null;
                        while (abstractC4518kM3121f != null) {
                            if (abstractC4518kM3121f instanceof C6274u) {
                                break loop0;
                            }
                            if ((abstractC4518kM3121f.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 && (abstractC4518kM3121f instanceof AbstractC1450n)) {
                                int i13 = 0;
                                for (AbstractC4518k abstractC4518k3 = ((AbstractC1450n) abstractC4518kM3121f).f5839V1; abstractC4518k3 != null; abstractC4518k3 = abstractC4518k3.f22179f) {
                                    if ((abstractC4518k3.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                                        i13++;
                                        if (i13 == 1) {
                                            abstractC4518kM3121f = abstractC4518k3;
                                        } else {
                                            if (c10629d == null) {
                                                c10629d = new C10629d(new AbstractC4518k[16]);
                                            }
                                            if (abstractC4518kM3121f != null) {
                                                c10629d.m19930b(abstractC4518kM3121f);
                                                abstractC4518kM3121f = null;
                                            }
                                            c10629d.m19930b(abstractC4518k3);
                                        }
                                    }
                                }
                                if (i13 == 1) {
                                }
                            }
                            abstractC4518kM3121f = AbstractC1426f.m3121f(c10629d);
                        }
                    }
                    abstractC4518k2 = abstractC4518k2.f22178e;
                }
            }
            c1433h0M3137v = c1433h0M3137v.m3184t();
            abstractC4518k2 = (c1433h0M3137v == null || (c0138j0 = c1433h0M3137v.f5763p2) == null) ? null : (C1488z1) c0138j0.f388e;
        }
        C6274u c6274u2 = (C6274u) abstractC4518kM3121f;
        if (c6274u2 != null) {
            C0988h c0988h = AbstractC0025f.f77a;
            if (!AbstractC6405j.m14274b((C5568m) c6274u2.mo2538d(c0988h), (C5568m) c6274u.mo2538d(c0988h))) {
                c5568m = (C5568m) c6274u.mo2538d(AbstractC0025f.f77a);
                if (c5568m != null) {
                    i12 = 5;
                    if (i11 != 5) {
                        i12 = 6;
                        if (i11 != 6) {
                            i12 = 3;
                            if (i11 != 3) {
                                i12 = 4;
                                if (i11 != 4) {
                                    i12 = 2;
                                    if (i11 != 1) {
                                        if (i11 == 2) {
                                            throw new IllegalStateException("Unsupported direction for beyond bounds layout");
                                        }
                                        i12 = 1;
                                    }
                                }
                            }
                        }
                    }
                    C4206c c4206c = c5568m.f25489b;
                    C5205e c5205e = c5568m.f25488a;
                    c5222v = c5205e.f24298a;
                    C5222v c5222v2 = c5205e.f24298a;
                    if (c5222v.m12682c().f24356m > 0 || c5222v2.m12682c().f24353j.isEmpty()) {
                        return function1.invoke(C5568m.f25487e);
                    }
                    int iMin = c5568m.m13098g(i12) ? Math.min(c5222v2.m12682c().f24356m - 1, ((C5217q) AbstractC7332o.m15729Q(c5222v2.m12682c().f24353j)).f24361a) : Math.max(0, ((C9691x0) c5222v2.f24399d.f23660d).m18965d());
                    C6415t c6415t = new C6415t();
                    c4206c.getClass();
                    C10629d c10629d2 = (C10629d) c4206c.f21320b;
                    C5560i c5560i = new C5560i(iMin, iMin);
                    c10629d2.m19930b(c5560i);
                    c6415t.f28155a = c5560i;
                    while (objInvoke == null && c5568m.m13097f((C5560i) c6415t.f28155a, i12)) {
                        C5560i c5560i2 = (C5560i) c6415t.f28155a;
                        int i14 = c5560i2.f25465a;
                        int i15 = c5560i2.f25466b;
                        if (c5568m.m13098g(i12)) {
                            i15++;
                        } else {
                            i14--;
                        }
                        C5560i c5560i3 = new C5560i(i14, i15);
                        c10629d2.m19930b(c5560i3);
                        c10629d2.m19941n((C5560i) c6415t.f28155a);
                        c6415t.f28155a = c5560i3;
                        C1433h0 c1433h0 = c5222v2.f24390M;
                        if (c1433h0 != null) {
                            c1433h0.m3176k();
                        }
                        objInvoke = function1.invoke(new C5566l(c5568m, c6415t, i12));
                    }
                    c10629d2.m19941n((C5560i) c6415t.f28155a);
                    C1433h0 c1433h1 = c5222v2.f24390M;
                    if (c1433h1 != null) {
                        c1433h1.m3176k();
                    }
                    return objInvoke;
                }
            }
        } else {
            c5568m = (C5568m) c6274u.mo2538d(AbstractC0025f.f77a);
            if (c5568m != null) {
                i12 = 5;
                if (i11 != 5) {
                    i12 = 6;
                    if (i11 != 6) {
                        i12 = 3;
                        if (i11 != 3) {
                            i12 = 4;
                            if (i11 != 4) {
                                i12 = 2;
                                if (i11 != 1) {
                                    if (i11 == 2) {
                                        throw new IllegalStateException("Unsupported direction for beyond bounds layout");
                                    }
                                    i12 = 1;
                                }
                            }
                        }
                    }
                }
                C4206c c4206c2 = c5568m.f25489b;
                C5205e c5205e2 = c5568m.f25488a;
                c5222v = c5205e2.f24298a;
                C5222v c5222v3 = c5205e2.f24298a;
                if (c5222v.m12682c().f24356m > 0) {
                }
                return function1.invoke(C5568m.f25487e);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: G */
    public static final boolean m14085G(int i11, C1265a c1265a, C6274u c6274u, C6519d c6519d) {
        C6274u c6274uM14097h;
        C10629d c10629d = new C10629d(new C6274u[16]);
        AbstractC4518k abstractC4518k = c6274u.f22174a;
        if (!abstractC4518k.f22173Y) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        C10629d c10629d2 = new C10629d(new AbstractC4518k[16]);
        AbstractC4518k abstractC4518k2 = abstractC4518k.f22179f;
        if (abstractC4518k2 == null) {
            AbstractC1426f.m3117b(c10629d2, abstractC4518k);
        } else {
            c10629d2.m19930b(abstractC4518k2);
        }
        while (c10629d2.m19940m()) {
            AbstractC4518k abstractC4518kM3121f = (AbstractC4518k) c10629d2.m19942o(c10629d2.f42457c - 1);
            if ((abstractC4518kM3121f.f22177d & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) == 0) {
                AbstractC1426f.m3117b(c10629d2, abstractC4518kM3121f);
            } else {
                while (abstractC4518kM3121f != null) {
                    if ((abstractC4518kM3121f.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                        C10629d c10629d3 = null;
                        while (abstractC4518kM3121f != null) {
                            if (abstractC4518kM3121f instanceof C6274u) {
                                C6274u c6274u2 = (C6274u) abstractC4518kM3121f;
                                if (c6274u2.f22173Y) {
                                    c10629d.m19930b(c6274u2);
                                }
                            } else if ((abstractC4518kM3121f.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 && (abstractC4518kM3121f instanceof AbstractC1450n)) {
                                int i12 = 0;
                                for (AbstractC4518k abstractC4518k3 = ((AbstractC1450n) abstractC4518kM3121f).f5839V1; abstractC4518k3 != null; abstractC4518k3 = abstractC4518k3.f22179f) {
                                    if ((abstractC4518k3.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                                        i12++;
                                        if (i12 == 1) {
                                            abstractC4518kM3121f = abstractC4518k3;
                                        } else {
                                            if (c10629d3 == null) {
                                                c10629d3 = new C10629d(new AbstractC4518k[16]);
                                            }
                                            if (abstractC4518kM3121f != null) {
                                                c10629d3.m19930b(abstractC4518kM3121f);
                                                abstractC4518kM3121f = null;
                                            }
                                            c10629d3.m19930b(abstractC4518k3);
                                        }
                                    }
                                }
                                if (i12 == 1) {
                                }
                            }
                            abstractC4518kM3121f = AbstractC1426f.m3121f(c10629d3);
                        }
                        break;
                    }
                    abstractC4518kM3121f = abstractC4518kM3121f.f22179f;
                }
            }
        }
        while (c10629d.m19940m() && (c6274uM14097h = m14097h(c10629d, c6519d, i11)) != null) {
            if (c6274uM14097h.m14122v0().f27720a) {
                return ((Boolean) c1265a.invoke(c6274uM14097h)).booleanValue();
            }
            if (m14101l(i11, c1265a, c6274uM14097h, c6519d)) {
                return true;
            }
            c10629d.m19941n(c6274uM14097h);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:127:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:129:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:160:0x014e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x018b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x012a  */
    /* JADX WARN: Code duplicated, block: B:87:0x0132  */
    /* JADX WARN: Code duplicated, block: B:89:0x013e A[ADDED_TO_REGION, LOOP:6: B:89:0x013e->B:117:0x018b, LOOP_START, PHI: r1
      0x013e: PHI (r1v15 f1.k) = (r1v9 f1.k), (r1v16 f1.k) binds: [B:88:0x013c, B:117:0x018b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:90:0x0140  */
    /* JADX WARN: Code duplicated, block: B:92:0x0146  */
    /* JADX WARN: Code duplicated, block: B:94:0x014a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0150  */
    /* JADX INFO: renamed from: H */
    public static final boolean m14086H(C6274u c6274u, C6274u c6274u2, int i11, C1265a c1265a) {
        AbstractC4518k abstractC4518k;
        AbstractC4518k abstractC4518k2;
        C1433h0 c1433h0M3137v;
        AbstractC4518k abstractC4518k3;
        C0138j0 c0138j0;
        AbstractC4518k abstractC4518kM3121f;
        C10629d c10629d;
        if (c6274u.m14123w0() != EnumC6272s.ActiveParent) {
            throw new IllegalStateException("This function should only be used within a parent that has focus.");
        }
        Object[] objArrCopyOf = new C6274u[16];
        AbstractC4518k abstractC4518k4 = c6274u.f22174a;
        if (!abstractC4518k4.f22173Y) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        C10629d c10629d2 = new C10629d(new AbstractC4518k[16]);
        AbstractC4518k abstractC4518k5 = abstractC4518k4.f22179f;
        if (abstractC4518k5 == null) {
            AbstractC1426f.m3117b(c10629d2, abstractC4518k4);
        } else {
            c10629d2.m19930b(abstractC4518k5);
        }
        int i12 = 0;
        while (c10629d2.m19940m()) {
            AbstractC4518k abstractC4518kM3121f2 = (AbstractC4518k) c10629d2.m19942o(c10629d2.f42457c - 1);
            if ((abstractC4518kM3121f2.f22177d & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) == 0) {
                AbstractC1426f.m3117b(c10629d2, abstractC4518kM3121f2);
            } else {
                while (abstractC4518kM3121f2 != null) {
                    if ((abstractC4518kM3121f2.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                        C10629d c10629d3 = null;
                        while (abstractC4518kM3121f2 != null) {
                            if (abstractC4518kM3121f2 instanceof C6274u) {
                                C6274u c6274u3 = (C6274u) abstractC4518kM3121f2;
                                int i13 = i12 + 1;
                                if (objArrCopyOf.length < i13) {
                                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i13, objArrCopyOf.length * 2));
                                    AbstractC6405j.m14277e(objArrCopyOf, "copyOf(this, newSize)");
                                }
                                objArrCopyOf[i12] = c6274u3;
                                i12 = i13;
                            } else if ((abstractC4518kM3121f2.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 && (abstractC4518kM3121f2 instanceof AbstractC1450n)) {
                                int i14 = 0;
                                for (AbstractC4518k abstractC4518k6 = ((AbstractC1450n) abstractC4518kM3121f2).f5839V1; abstractC4518k6 != null; abstractC4518k6 = abstractC4518k6.f22179f) {
                                    if ((abstractC4518k6.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                                        i14++;
                                        if (i14 == 1) {
                                            abstractC4518kM3121f2 = abstractC4518k6;
                                        } else {
                                            if (c10629d3 == null) {
                                                c10629d3 = new C10629d(new AbstractC4518k[16]);
                                            }
                                            if (abstractC4518kM3121f2 != null) {
                                                c10629d3.m19930b(abstractC4518kM3121f2);
                                                abstractC4518kM3121f2 = null;
                                            }
                                            c10629d3.m19930b(abstractC4518k6);
                                        }
                                    }
                                }
                                if (i14 == 1) {
                                }
                            }
                            abstractC4518kM3121f2 = AbstractC1426f.m3121f(c10629d3);
                        }
                        break;
                    }
                    abstractC4518kM3121f2 = abstractC4518kM3121f2.f22179f;
                }
            }
        }
        AbstractC6405j.m14278f(objArrCopyOf, "<this>");
        Arrays.sort(objArrCopyOf, 0, i12, C6278y.f27746a);
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("This function should only be used for 1-D focus search");
            }
            int i15 = new C5479h(0, i12 - 1, 1).f25223b;
            if (i15 >= 0) {
                boolean z9 = false;
                while (true) {
                    if (z9) {
                        C6274u c6274u4 = (C6274u) objArrCopyOf[i15];
                        if (m14109t(c6274u4) && m14090a(c6274u4, c1265a)) {
                            return true;
                        }
                    }
                    if (AbstractC6405j.m14274b(objArrCopyOf[i15], c6274u2)) {
                        z9 = true;
                    }
                    if (i15 == 0) {
                        break;
                    }
                    i15--;
                }
            }
            if (i11 != 1) {
                abstractC4518k = c6274u.f22174a;
                if (abstractC4518k.f22173Y) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                abstractC4518k2 = abstractC4518k.f22178e;
                c1433h0M3137v = AbstractC1426f.m3137v(c6274u);
                while (c1433h0M3137v != null) {
                    if ((((AbstractC4518k) c1433h0M3137v.f5763p2.f389f).f22177d & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                        while (abstractC4518k2 != null) {
                            if ((abstractC4518k2.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                                abstractC4518kM3121f = abstractC4518k2;
                                c10629d = null;
                                while (abstractC4518kM3121f != null) {
                                    if (abstractC4518kM3121f instanceof C6274u) {
                                        abstractC4518k3 = abstractC4518kM3121f;
                                        if (abstractC4518k3 != null) {
                                            return ((Boolean) c1265a.invoke(c6274u)).booleanValue();
                                        }
                                    } else {
                                        if ((abstractC4518kM3121f.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) == 0) {
                                        }
                                        abstractC4518kM3121f = AbstractC1426f.m3121f(c10629d);
                                    }
                                }
                            }
                            abstractC4518k2 = abstractC4518k2.f22178e;
                        }
                    }
                    c1433h0M3137v = c1433h0M3137v.m3184t();
                    if (c1433h0M3137v != null) {
                    }
                }
                abstractC4518k3 = null;
                if (abstractC4518k3 != null) {
                    return ((Boolean) c1265a.invoke(c6274u)).booleanValue();
                }
            }
            return false;
        }
        int i16 = new C5479h(0, i12 - 1, 1).f25223b;
        if (i16 >= 0) {
            boolean z11 = false;
            int i17 = 0;
            while (true) {
                if (z11) {
                    C6274u c6274u5 = (C6274u) objArrCopyOf[i17];
                    if (m14109t(c6274u5) && m14100k(c6274u5, c1265a)) {
                        return true;
                    }
                }
                if (AbstractC6405j.m14274b(objArrCopyOf[i17], c6274u2)) {
                    z11 = true;
                }
                if (i17 == i16) {
                    break;
                }
                i17++;
            }
        }
        if (i11 != 1 && c6274u.m14122v0().f27720a) {
            abstractC4518k = c6274u.f22174a;
            if (abstractC4518k.f22173Y) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            abstractC4518k2 = abstractC4518k.f22178e;
            c1433h0M3137v = AbstractC1426f.m3137v(c6274u);
            while (c1433h0M3137v != null) {
                if ((((AbstractC4518k) c1433h0M3137v.f5763p2.f389f).f22177d & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                    while (abstractC4518k2 != null) {
                        if ((abstractC4518k2.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                            abstractC4518kM3121f = abstractC4518k2;
                            c10629d = null;
                            while (abstractC4518kM3121f != null) {
                                if (abstractC4518kM3121f instanceof C6274u) {
                                    abstractC4518k3 = abstractC4518kM3121f;
                                    if (abstractC4518k3 != null) {
                                        return ((Boolean) c1265a.invoke(c6274u)).booleanValue();
                                    }
                                } else {
                                    if ((abstractC4518kM3121f.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) == 0 && (abstractC4518kM3121f instanceof AbstractC1450n)) {
                                        int i18 = 0;
                                        for (AbstractC4518k abstractC4518k7 = ((AbstractC1450n) abstractC4518kM3121f).f5839V1; abstractC4518k7 != null; abstractC4518k7 = abstractC4518k7.f22179f) {
                                            if ((abstractC4518k7.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                                                i18++;
                                                if (i18 == 1) {
                                                    abstractC4518kM3121f = abstractC4518k7;
                                                } else {
                                                    if (c10629d == null) {
                                                        c10629d = new C10629d(new AbstractC4518k[16]);
                                                    }
                                                    if (abstractC4518kM3121f != null) {
                                                        c10629d.m19930b(abstractC4518kM3121f);
                                                        abstractC4518kM3121f = null;
                                                    }
                                                    c10629d.m19930b(abstractC4518k7);
                                                }
                                            }
                                        }
                                        if (i18 == 1) {
                                        }
                                    }
                                    abstractC4518kM3121f = AbstractC1426f.m3121f(c10629d);
                                }
                            }
                        }
                        abstractC4518k2 = abstractC4518k2.f22178e;
                    }
                }
                c1433h0M3137v = c1433h0M3137v.m3184t();
                abstractC4518k2 = (c1433h0M3137v != null || (c0138j0 = c1433h0M3137v.f5763p2) == null) ? null : (C1488z1) c0138j0.f388e;
            }
            abstractC4518k3 = null;
            if (abstractC4518k3 != null) {
                return ((Boolean) c1265a.invoke(c6274u)).booleanValue();
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: I */
    public static final Integer m14087I(int i11) {
        if (i11 == 5) {
            return 33;
        }
        if (i11 == 6) {
            return Integer.valueOf(MOCRLang.THAI);
        }
        if (i11 == 3) {
            return 17;
        }
        if (i11 == 4) {
            return 66;
        }
        if (i11 == 1) {
            return 2;
        }
        return i11 == 2 ? 1 : null;
    }

    /* JADX INFO: renamed from: J */
    public static final C6255b m14088J(int i11) {
        if (i11 == 1) {
            return new C6255b(2);
        }
        if (i11 == 2) {
            return new C6255b(1);
        }
        if (i11 == 17) {
            return new C6255b(3);
        }
        if (i11 == 33) {
            return new C6255b(5);
        }
        if (i11 == 66) {
            return new C6255b(4);
        }
        if (i11 != 130) {
            return null;
        }
        return new C6255b(6);
    }

    /* JADX INFO: renamed from: K */
    public static final Boolean m14089K(int i11, C1265a c1265a, C6274u c6274u, C6519d c6519d) {
        EnumC6272s enumC6272sM14123w0 = c6274u.m14123w0();
        int[] iArr = AbstractC6254a0.f27701a;
        int i12 = iArr[enumC6272sM14123w0.ordinal()];
        if (i12 != 1) {
            if (i12 == 2 || i12 == 3) {
                return Boolean.valueOf(m14098i(c6274u, i11, c1265a));
            }
            if (i12 != 4) {
                throw new C0436e0(7);
            }
            if (c6274u.m14122v0().f27720a) {
                return (Boolean) c1265a.invoke(c6274u);
            }
            return c6519d == null ? Boolean.valueOf(m14098i(c6274u, i11, c1265a)) : Boolean.valueOf(m14085G(i11, c1265a, c6274u, c6519d));
        }
        C6274u c6274uM14103n = m14103n(c6274u);
        if (c6274uM14103n == null) {
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        int i13 = iArr[c6274uM14103n.m14123w0().ordinal()];
        if (i13 != 1) {
            if (i13 == 2 || i13 == 3) {
                if (c6519d == null) {
                    c6519d = m14099j(c6274uM14103n);
                }
                return Boolean.valueOf(m14101l(i11, c1265a, c6274u, c6519d));
            }
            if (i13 != 4) {
                throw new C0436e0(7);
            }
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        Boolean boolM14089K = m14089K(i11, c1265a, c6274uM14103n, c6519d);
        if (!AbstractC6405j.m14274b(boolM14089K, Boolean.FALSE)) {
            return boolM14089K;
        }
        if (c6519d == null) {
            if (c6274uM14103n.m14123w0() != EnumC6272s.ActiveParent) {
                throw new IllegalStateException("Searching for active node in inactive hierarchy");
            }
            C6274u c6274uM14096g = m14096g(c6274uM14103n);
            if (c6274uM14096g == null) {
                throw new IllegalStateException("ActiveParent must have a focusedChild");
            }
            c6519d = m14099j(c6274uM14096g);
        }
        return Boolean.valueOf(m14101l(i11, c1265a, c6274u, c6519d));
    }

    /* JADX WARN: Code duplicated, block: B:41:0x008f A[RETURN] */
    /* JADX INFO: renamed from: a */
    public static final boolean m14090a(C6274u c6274u, C1265a c1265a) {
        EnumC6272s enumC6272sM14123w0 = c6274u.m14123w0();
        int[] iArr = AbstractC6279z.f27747a;
        int i11 = iArr[enumC6272sM14123w0.ordinal()];
        if (i11 != 1) {
            if (i11 == 2 || i11 == 3) {
                return m14114y(c6274u, c1265a);
            }
            if (i11 != 4) {
                throw new C0436e0(7);
            }
            if (!m14114y(c6274u, c1265a)) {
                if (!(c6274u.m14122v0().f27720a ? ((Boolean) c1265a.invoke(c6274u)).booleanValue() : false)) {
                    return false;
                }
            }
            return true;
        }
        C6274u c6274uM14103n = m14103n(c6274u);
        if (c6274uM14103n == null) {
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        int i12 = iArr[c6274uM14103n.m14123w0().ordinal()];
        if (i12 != 1) {
            if (i12 == 2 || i12 == 3) {
                return m14102m(c6274u, c6274uM14103n, 2, c1265a);
            }
            if (i12 != 4) {
                throw new C0436e0(7);
            }
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        if (m14090a(c6274uM14103n, c1265a) || m14102m(c6274u, c6274uM14103n, 2, c1265a) || (c6274uM14103n.m14122v0().f27720a && ((Boolean) c1265a.invoke(c6274uM14103n)).booleanValue())) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m14091b(C6519d c6519d, C6519d c6519d2, C6519d c6519d3, int i11) {
        float f11;
        float f12;
        boolean zM14092c = m14092c(i11, c6519d3, c6519d);
        float f13 = c6519d3.f28599b;
        float f14 = c6519d3.f28601d;
        float f15 = c6519d3.f28598a;
        float f16 = c6519d3.f28600c;
        float f17 = c6519d.f28601d;
        float f18 = c6519d.f28599b;
        float f19 = c6519d.f28600c;
        float f21 = c6519d.f28598a;
        if (zM14092c || !m14092c(i11, c6519d2, c6519d)) {
            return false;
        }
        if (i11 == 3) {
            if (f21 < f16) {
                return true;
            }
        } else if (i11 == 4) {
            if (f19 > f15) {
                return true;
            }
        } else if (i11 == 5) {
            if (f18 < f14) {
                return true;
            }
        } else {
            if (i11 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            if (f17 > f13) {
                return true;
            }
        }
        if (i11 == 3 || i11 == 4) {
            return true;
        }
        if (i11 == 3) {
            f11 = f21 - c6519d2.f28600c;
        } else if (i11 == 4) {
            f11 = c6519d2.f28598a - f19;
        } else if (i11 == 5) {
            f11 = f18 - c6519d2.f28601d;
        } else {
            if (i11 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            f11 = c6519d2.f28599b - f17;
        }
        float fMax = Math.max(0.0f, f11);
        if (i11 == 3) {
            f12 = f21 - f15;
        } else if (i11 == 4) {
            f12 = f16 - f19;
        } else if (i11 == 5) {
            f12 = f18 - f13;
        } else {
            if (i11 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            f12 = f14 - f17;
        }
        return fMax < Math.max(1.0f, f12);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m14092c(int i11, C6519d c6519d, C6519d c6519d2) {
        if (i11 == 3 || i11 == 4) {
            return c6519d.f28601d > c6519d2.f28599b && c6519d.f28599b < c6519d2.f28601d;
        }
        if (i11 == 5 || i11 == 6) {
            return c6519d.f28600c > c6519d2.f28598a && c6519d.f28598a < c6519d2.f28600c;
        }
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    /* JADX INFO: renamed from: d */
    public static final C6519d m14093d(View view) {
        int[] iArr = f27704a;
        view.getLocationInWindow(iArr);
        float f11 = iArr[0];
        return new C6519d(f11, iArr[1], view.getWidth() + f11, iArr[1] + view.getHeight());
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m14094e(C6274u c6274u, boolean z9) {
        int i11 = AbstractC6275v.f27741b[c6274u.m14123w0().ordinal()];
        if (i11 == 1) {
            c6274u.m14121A0(EnumC6272s.Inactive);
            m14079A(c6274u);
            return true;
        }
        if (i11 == 2) {
            if (z9) {
                c6274u.m14121A0(EnumC6272s.Inactive);
                m14079A(c6274u);
            }
            return z9;
        }
        if (i11 != 3) {
            if (i11 == 4) {
                return true;
            }
            throw new C0436e0(7);
        }
        C6274u c6274uM14103n = m14103n(c6274u);
        if (!(c6274uM14103n != null ? m14094e(c6274uM14103n, z9) : true)) {
            return false;
        }
        c6274u.m14121A0(EnumC6272s.Inactive);
        m14079A(c6274u);
        return true;
    }

    /* JADX INFO: renamed from: f */
    public static final void m14095f(C6274u c6274u, C10629d c10629d) {
        AbstractC4518k abstractC4518k = c6274u.f22174a;
        if (!abstractC4518k.f22173Y) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        C10629d c10629d2 = new C10629d(new AbstractC4518k[16]);
        AbstractC4518k abstractC4518k2 = abstractC4518k.f22179f;
        if (abstractC4518k2 == null) {
            AbstractC1426f.m3117b(c10629d2, abstractC4518k);
        } else {
            c10629d2.m19930b(abstractC4518k2);
        }
        while (c10629d2.m19940m()) {
            AbstractC4518k abstractC4518kM3121f = (AbstractC4518k) c10629d2.m19942o(c10629d2.f42457c - 1);
            if ((abstractC4518kM3121f.f22177d & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) == 0) {
                AbstractC1426f.m3117b(c10629d2, abstractC4518kM3121f);
            } else {
                while (abstractC4518kM3121f != null) {
                    if ((abstractC4518kM3121f.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                        C10629d c10629d3 = null;
                        while (abstractC4518kM3121f != null) {
                            if (abstractC4518kM3121f instanceof C6274u) {
                                C6274u c6274u2 = (C6274u) abstractC4518kM3121f;
                                if (c6274u2.f22173Y && !AbstractC1426f.m3137v(c6274u2).f5772x2) {
                                    if (c6274u2.m14122v0().f27720a) {
                                        c10629d.m19930b(c6274u2);
                                    } else {
                                        m14095f(c6274u2, c10629d);
                                    }
                                }
                            } else if ((abstractC4518kM3121f.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 && (abstractC4518kM3121f instanceof AbstractC1450n)) {
                                int i11 = 0;
                                for (AbstractC4518k abstractC4518k3 = ((AbstractC1450n) abstractC4518kM3121f).f5839V1; abstractC4518k3 != null; abstractC4518k3 = abstractC4518k3.f22179f) {
                                    if ((abstractC4518k3.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            abstractC4518kM3121f = abstractC4518k3;
                                        } else {
                                            if (c10629d3 == null) {
                                                c10629d3 = new C10629d(new AbstractC4518k[16]);
                                            }
                                            if (abstractC4518kM3121f != null) {
                                                c10629d3.m19930b(abstractC4518kM3121f);
                                                abstractC4518kM3121f = null;
                                            }
                                            c10629d3.m19930b(abstractC4518k3);
                                        }
                                    }
                                }
                                if (i11 == 1) {
                                }
                            }
                            abstractC4518kM3121f = AbstractC1426f.m3121f(c10629d3);
                        }
                        break;
                    }
                    abstractC4518kM3121f = abstractC4518kM3121f.f22179f;
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static final C6274u m14096g(C6274u c6274u) {
        int i11 = AbstractC6277x.f27745b[c6274u.m14123w0().ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                AbstractC4518k abstractC4518k = c6274u.f22174a;
                if (!abstractC4518k.f22173Y) {
                    throw new IllegalStateException("visitChildren called on an unattached node");
                }
                C10629d c10629d = new C10629d(new AbstractC4518k[16]);
                AbstractC4518k abstractC4518k2 = abstractC4518k.f22179f;
                if (abstractC4518k2 == null) {
                    AbstractC1426f.m3117b(c10629d, abstractC4518k);
                } else {
                    c10629d.m19930b(abstractC4518k2);
                }
                while (c10629d.m19940m()) {
                    AbstractC4518k abstractC4518kM3121f = (AbstractC4518k) c10629d.m19942o(c10629d.f42457c - 1);
                    if ((abstractC4518kM3121f.f22177d & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) == 0) {
                        AbstractC1426f.m3117b(c10629d, abstractC4518kM3121f);
                    } else {
                        while (abstractC4518kM3121f != null) {
                            if ((abstractC4518kM3121f.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                                C10629d c10629d2 = null;
                                while (abstractC4518kM3121f != null) {
                                    if (abstractC4518kM3121f instanceof C6274u) {
                                        C6274u c6274uM14096g = m14096g((C6274u) abstractC4518kM3121f);
                                        if (c6274uM14096g != null) {
                                            return c6274uM14096g;
                                        }
                                    } else if ((abstractC4518kM3121f.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 && (abstractC4518kM3121f instanceof AbstractC1450n)) {
                                        int i12 = 0;
                                        for (AbstractC4518k abstractC4518k3 = ((AbstractC1450n) abstractC4518kM3121f).f5839V1; abstractC4518k3 != null; abstractC4518k3 = abstractC4518k3.f22179f) {
                                            if ((abstractC4518k3.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                                                i12++;
                                                if (i12 == 1) {
                                                    abstractC4518kM3121f = abstractC4518k3;
                                                } else {
                                                    if (c10629d2 == null) {
                                                        c10629d2 = new C10629d(new AbstractC4518k[16]);
                                                    }
                                                    if (abstractC4518kM3121f != null) {
                                                        c10629d2.m19930b(abstractC4518kM3121f);
                                                        abstractC4518kM3121f = null;
                                                    }
                                                    c10629d2.m19930b(abstractC4518k3);
                                                }
                                            }
                                        }
                                        if (i12 == 1) {
                                        }
                                    }
                                    abstractC4518kM3121f = AbstractC1426f.m3121f(c10629d2);
                                }
                                break;
                            }
                            abstractC4518kM3121f = abstractC4518kM3121f.f22179f;
                        }
                    }
                }
            } else if (i11 != 3) {
                if (i11 != 4) {
                    throw new C0436e0(7);
                }
            }
            return null;
        }
        return c6274u;
    }

    /* JADX INFO: renamed from: h */
    public static final C6274u m14097h(C10629d c10629d, C6519d c6519d, int i11) {
        C6519d c6519dM14532d;
        if (i11 == 3) {
            c6519dM14532d = c6519d.m14532d(c6519d.m14531c() + 1, 0.0f);
        } else if (i11 == 4) {
            c6519dM14532d = c6519d.m14532d(-(c6519d.m14531c() + 1), 0.0f);
        } else if (i11 == 5) {
            c6519dM14532d = c6519d.m14532d(0.0f, c6519d.m14530b() + 1);
        } else {
            if (i11 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            c6519dM14532d = c6519d.m14532d(0.0f, -(c6519d.m14530b() + 1));
        }
        int i12 = c10629d.f42457c;
        C6274u c6274u = null;
        if (i12 > 0) {
            Object[] objArr = c10629d.f42455a;
            int i13 = 0;
            do {
                C6274u c6274u2 = (C6274u) objArr[i13];
                if (m14109t(c6274u2)) {
                    C6519d c6519dM14099j = m14099j(c6274u2);
                    if (m14107r(i11, c6519dM14099j, c6519d) && (!m14107r(i11, c6519dM14532d, c6519d) || m14091b(c6519d, c6519dM14099j, c6519dM14532d, i11) || (!m14091b(c6519d, c6519dM14532d, c6519dM14099j, i11) && m14108s(i11, c6519d, c6519dM14099j) < m14108s(i11, c6519d, c6519dM14532d)))) {
                        c6274u = c6274u2;
                        c6519dM14532d = c6519dM14099j;
                    }
                }
                i13++;
            } while (i13 < i12);
        }
        return c6274u;
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m14098i(C6274u c6274u, int i11, Function1 function1) {
        C6519d c6519d;
        C10629d c10629d = new C10629d(new C6274u[16]);
        m14095f(c6274u, c10629d);
        if (c10629d.f42457c <= 1) {
            C6274u c6274u2 = (C6274u) (c10629d.m19939l() ? null : c10629d.f42455a[0]);
            if (c6274u2 != null) {
                return ((Boolean) function1.invoke(c6274u2)).booleanValue();
            }
        } else {
            if (i11 == 7) {
                i11 = 4;
            }
            if (i11 == 4 || i11 == 6) {
                C6519d c6519dM14099j = m14099j(c6274u);
                float f11 = c6519dM14099j.f28598a;
                float f12 = c6519dM14099j.f28599b;
                c6519d = new C6519d(f11, f12, f11, f12);
            } else {
                if (i11 != 3 && i11 != 5) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                C6519d c6519dM14099j2 = m14099j(c6274u);
                float f13 = c6519dM14099j2.f28600c;
                float f14 = c6519dM14099j2.f28601d;
                c6519d = new C6519d(f13, f14, f13, f14);
            }
            C6274u c6274uM14097h = m14097h(c10629d, c6519d, i11);
            if (c6274uM14097h != null) {
                return ((Boolean) function1.invoke(c6274uM14097h)).booleanValue();
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public static final C6519d m14099j(C6274u c6274u) {
        AbstractC1440j1 abstractC1440j1 = c6274u.f22168H;
        return abstractC1440j1 != null ? AbstractC0015b1.m62f(abstractC1440j1).mo86f(abstractC1440j1, false) : C6519d.f28597e;
    }

    /* JADX INFO: renamed from: k */
    public static final boolean m14100k(C6274u c6274u, C1265a c1265a) {
        int i11 = AbstractC6279z.f27747a[c6274u.m14123w0().ordinal()];
        if (i11 == 1) {
            C6274u c6274uM14103n = m14103n(c6274u);
            if (c6274uM14103n != null) {
                return m14100k(c6274uM14103n, c1265a) || m14102m(c6274u, c6274uM14103n, 1, c1265a);
            }
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        if (i11 == 2 || i11 == 3) {
            return m14115z(c6274u, c1265a);
        }
        if (i11 == 4) {
            return c6274u.m14122v0().f27720a ? ((Boolean) c1265a.invoke(c6274u)).booleanValue() : m14115z(c6274u, c1265a);
        }
        throw new C0436e0(7);
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m14101l(int i11, C1265a c1265a, C6274u c6274u, C6519d c6519d) {
        if (m14085G(i11, c1265a, c6274u, c6519d)) {
            return true;
        }
        Boolean bool = (Boolean) m14084F(c6274u, i11, new C4980r0(c6274u, c6519d, i11, c1265a, 2));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public static final boolean m14102m(C6274u c6274u, C6274u c6274u2, int i11, C1265a c1265a) {
        if (m14086H(c6274u, c6274u2, i11, c1265a)) {
            return true;
        }
        Boolean bool = (Boolean) m14084F(c6274u, i11, new C4980r0(c6274u, c6274u2, i11, c1265a, 1));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    public static final C6274u m14103n(C6274u c6274u) {
        AbstractC4518k abstractC4518k = c6274u.f22174a;
        boolean z9 = abstractC4518k.f22173Y;
        if (z9) {
            if (!z9) {
                throw new IllegalStateException("visitChildren called on an unattached node");
            }
            C10629d c10629d = new C10629d(new AbstractC4518k[16]);
            AbstractC4518k abstractC4518k2 = abstractC4518k.f22179f;
            if (abstractC4518k2 == null) {
                AbstractC1426f.m3117b(c10629d, abstractC4518k);
            } else {
                c10629d.m19930b(abstractC4518k2);
            }
            while (c10629d.m19940m()) {
                AbstractC4518k abstractC4518kM3121f = (AbstractC4518k) c10629d.m19942o(c10629d.f42457c - 1);
                if ((abstractC4518kM3121f.f22177d & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) == 0) {
                    AbstractC1426f.m3117b(c10629d, abstractC4518kM3121f);
                } else {
                    while (abstractC4518kM3121f != null) {
                        if ((abstractC4518kM3121f.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                            C10629d c10629d2 = null;
                            while (abstractC4518kM3121f != null) {
                                if (abstractC4518kM3121f instanceof C6274u) {
                                    C6274u c6274u2 = (C6274u) abstractC4518kM3121f;
                                    if (c6274u2.f22174a.f22173Y) {
                                        int i11 = AbstractC6277x.f27745b[c6274u2.m14123w0().ordinal()];
                                        if (i11 == 1 || i11 == 2 || i11 == 3) {
                                            return c6274u2;
                                        }
                                    }
                                } else if ((abstractC4518kM3121f.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 && (abstractC4518kM3121f instanceof AbstractC1450n)) {
                                    int i12 = 0;
                                    for (AbstractC4518k abstractC4518k3 = ((AbstractC1450n) abstractC4518kM3121f).f5839V1; abstractC4518k3 != null; abstractC4518k3 = abstractC4518k3.f22179f) {
                                        if ((abstractC4518k3.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                                            i12++;
                                            if (i12 == 1) {
                                                abstractC4518kM3121f = abstractC4518k3;
                                            } else {
                                                if (c10629d2 == null) {
                                                    c10629d2 = new C10629d(new AbstractC4518k[16]);
                                                }
                                                if (abstractC4518kM3121f != null) {
                                                    c10629d2.m19930b(abstractC4518kM3121f);
                                                    abstractC4518kM3121f = null;
                                                }
                                                c10629d2.m19930b(abstractC4518k3);
                                            }
                                        }
                                    }
                                    if (i12 == 1) {
                                    }
                                }
                                abstractC4518kM3121f = AbstractC1426f.m3121f(c10629d2);
                            }
                            break;
                        }
                        abstractC4518kM3121f = abstractC4518kM3121f.f22179f;
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: o */
    public static final EnumC6272s m14104o(InterfaceC6256c interfaceC6256c) {
        AbstractC4518k abstractC4518k = (AbstractC4518k) interfaceC6256c;
        AbstractC4518k abstractC4518kM3121f = abstractC4518k.f22174a;
        C10629d c10629d = null;
        while (true) {
            int i11 = 0;
            if (abstractC4518kM3121f == null) {
                AbstractC4518k abstractC4518k2 = abstractC4518k.f22174a;
                if (!abstractC4518k2.f22173Y) {
                    throw new IllegalStateException("visitChildren called on an unattached node");
                }
                C10629d c10629d2 = new C10629d(new AbstractC4518k[16]);
                AbstractC4518k abstractC4518k3 = abstractC4518k2.f22179f;
                if (abstractC4518k3 == null) {
                    AbstractC1426f.m3117b(c10629d2, abstractC4518k2);
                } else {
                    c10629d2.m19930b(abstractC4518k3);
                }
                while (c10629d2.m19940m()) {
                    AbstractC4518k abstractC4518kM3121f2 = (AbstractC4518k) c10629d2.m19942o(c10629d2.f42457c - 1);
                    if ((abstractC4518kM3121f2.f22177d & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) == 0) {
                        AbstractC1426f.m3117b(c10629d2, abstractC4518kM3121f2);
                    } else {
                        while (abstractC4518kM3121f2 != null) {
                            if ((abstractC4518kM3121f2.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                                C10629d c10629d3 = null;
                                while (abstractC4518kM3121f2 != null) {
                                    if (abstractC4518kM3121f2 instanceof C6274u) {
                                        EnumC6272s enumC6272sM14123w0 = ((C6274u) abstractC4518kM3121f2).m14123w0();
                                        int i12 = AbstractC6257d.f27703a[enumC6272sM14123w0.ordinal()];
                                        if (i12 == 1 || i12 == 2 || i12 == 3) {
                                            return enumC6272sM14123w0;
                                        }
                                    } else if ((abstractC4518kM3121f2.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 && (abstractC4518kM3121f2 instanceof AbstractC1450n)) {
                                        int i13 = 0;
                                        for (AbstractC4518k abstractC4518k4 = ((AbstractC1450n) abstractC4518kM3121f2).f5839V1; abstractC4518k4 != null; abstractC4518k4 = abstractC4518k4.f22179f) {
                                            if ((abstractC4518k4.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                                                i13++;
                                                if (i13 == 1) {
                                                    abstractC4518kM3121f2 = abstractC4518k4;
                                                } else {
                                                    if (c10629d3 == null) {
                                                        c10629d3 = new C10629d(new AbstractC4518k[16]);
                                                    }
                                                    if (abstractC4518kM3121f2 != null) {
                                                        c10629d3.m19930b(abstractC4518kM3121f2);
                                                        abstractC4518kM3121f2 = null;
                                                    }
                                                    c10629d3.m19930b(abstractC4518k4);
                                                }
                                            }
                                        }
                                        if (i13 == 1) {
                                        }
                                    }
                                    abstractC4518kM3121f2 = AbstractC1426f.m3121f(c10629d3);
                                }
                                break;
                            }
                            abstractC4518kM3121f2 = abstractC4518kM3121f2.f22179f;
                        }
                    }
                }
                return EnumC6272s.Inactive;
            }
            if (abstractC4518kM3121f instanceof C6274u) {
                EnumC6272s enumC6272sM14123w1 = ((C6274u) abstractC4518kM3121f).m14123w0();
                int i14 = AbstractC6257d.f27703a[enumC6272sM14123w1.ordinal()];
                if (i14 == 1 || i14 == 2 || i14 == 3) {
                    return enumC6272sM14123w1;
                }
            } else if ((abstractC4518kM3121f.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 && (abstractC4518kM3121f instanceof AbstractC1450n)) {
                for (AbstractC4518k abstractC4518k5 = ((AbstractC1450n) abstractC4518kM3121f).f5839V1; abstractC4518k5 != null; abstractC4518k5 = abstractC4518k5.f22179f) {
                    if ((abstractC4518k5.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                        i11++;
                        if (i11 == 1) {
                            abstractC4518kM3121f = abstractC4518k5;
                        } else {
                            if (c10629d == null) {
                                c10629d = new C10629d(new AbstractC4518k[16]);
                            }
                            if (abstractC4518kM3121f != null) {
                                c10629d.m19930b(abstractC4518kM3121f);
                                abstractC4518kM3121f = null;
                            }
                            c10629d.m19930b(abstractC4518k5);
                        }
                    }
                }
                if (i11 == 1) {
                }
            }
            abstractC4518kM3121f = AbstractC1426f.m3121f(c10629d);
        }
    }

    /* JADX INFO: renamed from: p */
    public static final void m14105p(C6274u c6274u) {
        AbstractC1426f.m3134s(c6274u, new C6276w(c6274u, 0));
        int i11 = AbstractC6275v.f27741b[c6274u.m14123w0().ordinal()];
        if (i11 == 3 || i11 == 4) {
            c6274u.m14121A0(EnumC6272s.Active);
        }
    }

    /* JADX INFO: renamed from: q */
    public static final void m14106q(C6274u c6274u) {
        C6259f c6259f = ((C0298a) ((C3790r) AbstractC1426f.m3138w(c6274u)).getFocusOwner()).f1403e;
        c6259f.m14117b(c6259f.f27707c, c6274u);
    }

    /* JADX INFO: renamed from: r */
    public static final boolean m14107r(int i11, C6519d c6519d, C6519d c6519d2) {
        float f11 = c6519d.f28599b;
        float f12 = c6519d.f28601d;
        float f13 = c6519d.f28598a;
        float f14 = c6519d.f28600c;
        if (i11 == 3) {
            float f15 = c6519d2.f28600c;
            float f16 = c6519d2.f28598a;
            return (f15 > f14 || f16 >= f14) && f16 > f13;
        }
        if (i11 == 4) {
            float f17 = c6519d2.f28598a;
            float f18 = c6519d2.f28600c;
            return (f17 < f13 || f18 <= f13) && f18 < f14;
        }
        if (i11 == 5) {
            float f19 = c6519d2.f28601d;
            float f21 = c6519d2.f28599b;
            return (f19 > f12 || f21 >= f12) && f21 > f11;
        }
        if (i11 != 6) {
            throw new IllegalStateException("This function should only be used for 2-D focus search");
        }
        float f22 = c6519d2.f28599b;
        float f23 = c6519d2.f28601d;
        return (f22 < f11 || f23 <= f11) && f23 < f12;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    /* JADX INFO: renamed from: s */
    public static final long m14108s(int i11, C6519d c6519d, C6519d c6519d2) {
        float f11;
        float f12;
        float f13;
        float fM14530b;
        float fM14530b2;
        float f14 = c6519d2.f28599b;
        float f15 = c6519d2.f28598a;
        if (i11 != 3) {
            if (i11 == 4) {
                f11 = f15 - c6519d.f28600c;
            } else if (i11 == 5) {
                f12 = c6519d.f28599b;
                f13 = c6519d2.f28601d;
            } else {
                if (i11 != 6) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                f11 = f14 - c6519d.f28601d;
            }
            long jAbs = (long) Math.abs(Math.max(0.0f, f11));
            if (i11 != 3 || i11 == 4) {
                float f16 = 2;
                fM14530b = (c6519d.m14530b() / f16) + c6519d.f28599b;
                fM14530b2 = (c6519d2.m14530b() / f16) + f14;
            } else {
                if (i11 != 5 && i11 != 6) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                float f17 = 2;
                fM14530b = (c6519d.m14531c() / f17) + c6519d.f28598a;
                fM14530b2 = (c6519d2.m14531c() / f17) + f15;
            }
            long jAbs2 = (long) Math.abs(fM14530b - fM14530b2);
            return (jAbs2 * jAbs2) + (((long) 13) * jAbs * jAbs);
        }
        f12 = c6519d.f28598a;
        f13 = c6519d2.f28600c;
        f11 = f12 - f13;
        long jAbs3 = (long) Math.abs(Math.max(0.0f, f11));
        if (i11 != 3) {
            float f18 = 2;
            fM14530b = (c6519d.m14530b() / f18) + c6519d.f28599b;
            fM14530b2 = (c6519d2.m14530b() / f18) + f14;
        } else {
            if (i11 != 5) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            float f19 = 2;
            fM14530b = (c6519d.m14531c() / f19) + c6519d.f28598a;
            fM14530b2 = (c6519d2.m14531c() / f19) + f15;
        }
        long jAbs4 = (long) Math.abs(fM14530b - fM14530b2);
        return (jAbs4 * jAbs4) + (((long) 13) * jAbs3 * jAbs3);
    }

    /* JADX INFO: renamed from: t */
    public static final boolean m14109t(C6274u c6274u) {
        C1433h0 c1433h0;
        AbstractC1440j1 abstractC1440j1;
        C1433h0 c1433h1;
        AbstractC1440j1 abstractC1440j2 = c6274u.f22168H;
        return (abstractC1440j2 == null || (c1433h0 = abstractC1440j2.f5812X) == null || !c1433h0.m3151F() || (abstractC1440j1 = c6274u.f22168H) == null || (c1433h1 = abstractC1440j1.f5812X) == null || !c1433h1.m3150E()) ? false : true;
    }

    /* JADX INFO: renamed from: u */
    public static final EnumC6253a m14110u(C6274u c6274u) {
        int i11 = AbstractC6275v.f27741b[c6274u.m14123w0().ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                return EnumC6253a.Cancelled;
            }
            if (i11 == 3) {
                C6274u c6274uM14103n = m14103n(c6274u);
                if (c6274uM14103n == null) {
                    throw new IllegalArgumentException("ActiveParent with no focused child");
                }
                EnumC6253a enumC6253aM14110u = m14110u(c6274uM14103n);
                EnumC6253a enumC6253a = EnumC6253a.None;
                if (enumC6253aM14110u == enumC6253a) {
                    enumC6253aM14110u = null;
                }
                if (enumC6253aM14110u != null) {
                    return enumC6253aM14110u;
                }
                if (c6274u.f27738Z) {
                    return enumC6253a;
                }
                c6274u.f27738Z = true;
                try {
                    c6274u.m14122v0().f27730k.getClass();
                    C6269p c6269p = C6269p.f27732b;
                    return enumC6253a;
                } finally {
                    c6274u.f27738Z = false;
                }
            }
            if (i11 != 4) {
                throw new C0436e0(7);
            }
        }
        return EnumC6253a.None;
    }

    /* JADX INFO: renamed from: v */
    public static final EnumC6253a m14111v(C6274u c6274u) {
        if (!c6274u.f27737V1) {
            c6274u.f27737V1 = true;
            try {
                c6274u.m14122v0().f27729j.getClass();
                C6269p c6269p = C6269p.f27732b;
            } finally {
                c6274u.f27737V1 = false;
            }
        }
        return EnumC6253a.None;
    }

    /* JADX INFO: renamed from: w */
    public static final EnumC6253a m14112w(C6274u c6274u) {
        AbstractC4518k abstractC4518kM3121f;
        C0138j0 c0138j0;
        int i11 = AbstractC6275v.f27741b[c6274u.m14123w0().ordinal()];
        if (i11 == 1 || i11 == 2) {
            return EnumC6253a.None;
        }
        if (i11 == 3) {
            C6274u c6274uM14103n = m14103n(c6274u);
            if (c6274uM14103n != null) {
                return m14110u(c6274uM14103n);
            }
            throw new IllegalArgumentException("ActiveParent with no focused child");
        }
        if (i11 != 4) {
            throw new C0436e0(7);
        }
        AbstractC4518k abstractC4518k = c6274u.f22174a;
        if (!abstractC4518k.f22173Y) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        AbstractC4518k abstractC4518k2 = abstractC4518k.f22178e;
        C1433h0 c1433h0M3137v = AbstractC1426f.m3137v(c6274u);
        loop0: while (true) {
            if (c1433h0M3137v == null) {
                abstractC4518kM3121f = null;
                break;
            }
            if ((((AbstractC4518k) c1433h0M3137v.f5763p2.f389f).f22177d & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                while (abstractC4518k2 != null) {
                    if ((abstractC4518k2.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                        abstractC4518kM3121f = abstractC4518k2;
                        C10629d c10629d = null;
                        while (abstractC4518kM3121f != null) {
                            if (abstractC4518kM3121f instanceof C6274u) {
                                break loop0;
                            }
                            if ((abstractC4518kM3121f.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 && (abstractC4518kM3121f instanceof AbstractC1450n)) {
                                int i12 = 0;
                                for (AbstractC4518k abstractC4518k3 = ((AbstractC1450n) abstractC4518kM3121f).f5839V1; abstractC4518k3 != null; abstractC4518k3 = abstractC4518k3.f22179f) {
                                    if ((abstractC4518k3.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                                        i12++;
                                        if (i12 == 1) {
                                            abstractC4518kM3121f = abstractC4518k3;
                                        } else {
                                            if (c10629d == null) {
                                                c10629d = new C10629d(new AbstractC4518k[16]);
                                            }
                                            if (abstractC4518kM3121f != null) {
                                                c10629d.m19930b(abstractC4518kM3121f);
                                                abstractC4518kM3121f = null;
                                            }
                                            c10629d.m19930b(abstractC4518k3);
                                        }
                                    }
                                }
                                if (i12 == 1) {
                                }
                            }
                            abstractC4518kM3121f = AbstractC1426f.m3121f(c10629d);
                        }
                    }
                    abstractC4518k2 = abstractC4518k2.f22178e;
                }
            }
            c1433h0M3137v = c1433h0M3137v.m3184t();
            abstractC4518k2 = (c1433h0M3137v == null || (c0138j0 = c1433h0M3137v.f5763p2) == null) ? null : (C1488z1) c0138j0.f388e;
        }
        C6274u c6274u2 = (C6274u) abstractC4518kM3121f;
        if (c6274u2 == null) {
            return EnumC6253a.None;
        }
        int i13 = AbstractC6275v.f27741b[c6274u2.m14123w0().ordinal()];
        if (i13 == 1) {
            return m14111v(c6274u2);
        }
        if (i13 == 2) {
            return EnumC6253a.Cancelled;
        }
        if (i13 == 3) {
            return m14112w(c6274u2);
        }
        if (i13 != 4) {
            throw new C0436e0(7);
        }
        EnumC6253a enumC6253aM14112w = m14112w(c6274u2);
        EnumC6253a enumC6253a = enumC6253aM14112w != EnumC6253a.None ? enumC6253aM14112w : null;
        return enumC6253a == null ? m14111v(c6274u2) : enumC6253a;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00cd  */
    /* JADX INFO: renamed from: x */
    public static final boolean m14113x(C6274u c6274u) {
        AbstractC4518k abstractC4518kM3121f;
        C0138j0 c0138j0;
        int i11 = AbstractC6275v.f27741b[c6274u.m14123w0().ordinal()];
        boolean zM14081C = true;
        if (i11 != 1 && i11 != 2) {
            if (i11 == 3) {
                C6274u c6274uM14103n = m14103n(c6274u);
                if (c6274uM14103n != null ? m14094e(c6274uM14103n, false) : true) {
                    m14105p(c6274u);
                } else {
                    zM14081C = false;
                }
            } else {
                if (i11 != 4) {
                    throw new C0436e0(7);
                }
                AbstractC4518k abstractC4518k = c6274u.f22174a;
                if (!abstractC4518k.f22173Y) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                AbstractC4518k abstractC4518k2 = abstractC4518k.f22178e;
                C1433h0 c1433h0M3137v = AbstractC1426f.m3137v(c6274u);
                loop0: while (true) {
                    if (c1433h0M3137v == null) {
                        abstractC4518kM3121f = null;
                        break;
                    }
                    if ((((AbstractC4518k) c1433h0M3137v.f5763p2.f389f).f22177d & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                        while (abstractC4518k2 != null) {
                            if ((abstractC4518k2.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                                abstractC4518kM3121f = abstractC4518k2;
                                C10629d c10629d = null;
                                while (abstractC4518kM3121f != null) {
                                    if (abstractC4518kM3121f instanceof C6274u) {
                                        break loop0;
                                    }
                                    if ((abstractC4518kM3121f.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 && (abstractC4518kM3121f instanceof AbstractC1450n)) {
                                        int i12 = 0;
                                        for (AbstractC4518k abstractC4518k3 = ((AbstractC1450n) abstractC4518kM3121f).f5839V1; abstractC4518k3 != null; abstractC4518k3 = abstractC4518k3.f22179f) {
                                            if ((abstractC4518k3.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                                                i12++;
                                                if (i12 == 1) {
                                                    abstractC4518kM3121f = abstractC4518k3;
                                                } else {
                                                    if (c10629d == null) {
                                                        c10629d = new C10629d(new AbstractC4518k[16]);
                                                    }
                                                    if (abstractC4518kM3121f != null) {
                                                        c10629d.m19930b(abstractC4518kM3121f);
                                                        abstractC4518kM3121f = null;
                                                    }
                                                    c10629d.m19930b(abstractC4518k3);
                                                }
                                            }
                                        }
                                        if (i12 == 1) {
                                        }
                                    }
                                    abstractC4518kM3121f = AbstractC1426f.m3121f(c10629d);
                                }
                            }
                            abstractC4518k2 = abstractC4518k2.f22178e;
                        }
                    }
                    c1433h0M3137v = c1433h0M3137v.m3184t();
                    abstractC4518k2 = (c1433h0M3137v == null || (c0138j0 = c1433h0M3137v.f5763p2) == null) ? null : (C1488z1) c0138j0.f388e;
                }
                C6274u c6274u2 = (C6274u) abstractC4518kM3121f;
                if (c6274u2 != null) {
                    EnumC6272s enumC6272sM14123w0 = c6274u2.m14123w0();
                    zM14081C = m14081C(c6274u2, c6274u);
                    if (zM14081C && enumC6272sM14123w0 != c6274u2.m14123w0()) {
                        m14079A(c6274u2);
                    }
                } else if (((Boolean) ((C0298a) ((C3790r) AbstractC1426f.m3138w(c6274u)).getFocusOwner()).f1399a.invoke(null, null)).booleanValue()) {
                    m14105p(c6274u);
                } else {
                    zM14081C = false;
                }
            }
        }
        if (zM14081C) {
            m14079A(c6274u);
        }
        return zM14081C;
    }

    /* JADX INFO: renamed from: y */
    public static final boolean m14114y(C6274u c6274u, C1265a c1265a) {
        Object[] objArrCopyOf = new C6274u[16];
        AbstractC4518k abstractC4518k = c6274u.f22174a;
        if (!abstractC4518k.f22173Y) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        C10629d c10629d = new C10629d(new AbstractC4518k[16]);
        AbstractC4518k abstractC4518k2 = abstractC4518k.f22179f;
        if (abstractC4518k2 == null) {
            AbstractC1426f.m3117b(c10629d, abstractC4518k);
        } else {
            c10629d.m19930b(abstractC4518k2);
        }
        int i11 = 0;
        while (c10629d.m19940m()) {
            AbstractC4518k abstractC4518kM3121f = (AbstractC4518k) c10629d.m19942o(c10629d.f42457c - 1);
            if ((abstractC4518kM3121f.f22177d & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) == 0) {
                AbstractC1426f.m3117b(c10629d, abstractC4518kM3121f);
            } else {
                while (abstractC4518kM3121f != null) {
                    if ((abstractC4518kM3121f.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                        C10629d c10629d2 = null;
                        while (abstractC4518kM3121f != null) {
                            if (abstractC4518kM3121f instanceof C6274u) {
                                C6274u c6274u2 = (C6274u) abstractC4518kM3121f;
                                int i12 = i11 + 1;
                                if (objArrCopyOf.length < i12) {
                                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i12, objArrCopyOf.length * 2));
                                    AbstractC6405j.m14277e(objArrCopyOf, "copyOf(this, newSize)");
                                }
                                objArrCopyOf[i11] = c6274u2;
                                i11 = i12;
                            } else if ((abstractC4518kM3121f.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 && (abstractC4518kM3121f instanceof AbstractC1450n)) {
                                int i13 = 0;
                                for (AbstractC4518k abstractC4518k3 = ((AbstractC1450n) abstractC4518kM3121f).f5839V1; abstractC4518k3 != null; abstractC4518k3 = abstractC4518k3.f22179f) {
                                    if ((abstractC4518k3.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                                        i13++;
                                        if (i13 == 1) {
                                            abstractC4518kM3121f = abstractC4518k3;
                                        } else {
                                            if (c10629d2 == null) {
                                                c10629d2 = new C10629d(new AbstractC4518k[16]);
                                            }
                                            if (abstractC4518kM3121f != null) {
                                                c10629d2.m19930b(abstractC4518kM3121f);
                                                abstractC4518kM3121f = null;
                                            }
                                            c10629d2.m19930b(abstractC4518k3);
                                        }
                                    }
                                }
                                if (i13 == 1) {
                                }
                            }
                            abstractC4518kM3121f = AbstractC1426f.m3121f(c10629d2);
                        }
                        break;
                    }
                    abstractC4518kM3121f = abstractC4518kM3121f.f22179f;
                }
            }
        }
        AbstractC6405j.m14278f(objArrCopyOf, "<this>");
        Arrays.sort(objArrCopyOf, 0, i11, C6278y.f27746a);
        if (i11 > 0) {
            int i14 = i11 - 1;
            do {
                C6274u c6274u3 = (C6274u) objArrCopyOf[i14];
                if (m14109t(c6274u3) && m14090a(c6274u3, c1265a)) {
                    return true;
                }
                i14--;
            } while (i14 >= 0);
        }
        return false;
    }

    /* JADX INFO: renamed from: z */
    public static final boolean m14115z(C6274u c6274u, C1265a c1265a) {
        Object[] objArrCopyOf = new C6274u[16];
        AbstractC4518k abstractC4518k = c6274u.f22174a;
        if (!abstractC4518k.f22173Y) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        C10629d c10629d = new C10629d(new AbstractC4518k[16]);
        AbstractC4518k abstractC4518k2 = abstractC4518k.f22179f;
        if (abstractC4518k2 == null) {
            AbstractC1426f.m3117b(c10629d, abstractC4518k);
        } else {
            c10629d.m19930b(abstractC4518k2);
        }
        int i11 = 0;
        while (c10629d.m19940m()) {
            AbstractC4518k abstractC4518kM3121f = (AbstractC4518k) c10629d.m19942o(c10629d.f42457c - 1);
            if ((abstractC4518kM3121f.f22177d & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) == 0) {
                AbstractC1426f.m3117b(c10629d, abstractC4518kM3121f);
            } else {
                while (abstractC4518kM3121f != null) {
                    if ((abstractC4518kM3121f.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                        C10629d c10629d2 = null;
                        while (abstractC4518kM3121f != null) {
                            if (abstractC4518kM3121f instanceof C6274u) {
                                C6274u c6274u2 = (C6274u) abstractC4518kM3121f;
                                int i12 = i11 + 1;
                                if (objArrCopyOf.length < i12) {
                                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i12, objArrCopyOf.length * 2));
                                    AbstractC6405j.m14277e(objArrCopyOf, "copyOf(this, newSize)");
                                }
                                objArrCopyOf[i11] = c6274u2;
                                i11 = i12;
                            } else if ((abstractC4518kM3121f.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 && (abstractC4518kM3121f instanceof AbstractC1450n)) {
                                int i13 = 0;
                                for (AbstractC4518k abstractC4518k3 = ((AbstractC1450n) abstractC4518kM3121f).f5839V1; abstractC4518k3 != null; abstractC4518k3 = abstractC4518k3.f22179f) {
                                    if ((abstractC4518k3.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                                        i13++;
                                        if (i13 == 1) {
                                            abstractC4518kM3121f = abstractC4518k3;
                                        } else {
                                            if (c10629d2 == null) {
                                                c10629d2 = new C10629d(new AbstractC4518k[16]);
                                            }
                                            if (abstractC4518kM3121f != null) {
                                                c10629d2.m19930b(abstractC4518kM3121f);
                                                abstractC4518kM3121f = null;
                                            }
                                            c10629d2.m19930b(abstractC4518k3);
                                        }
                                    }
                                }
                                if (i13 == 1) {
                                }
                            }
                            abstractC4518kM3121f = AbstractC1426f.m3121f(c10629d2);
                        }
                        break;
                    }
                    abstractC4518kM3121f = abstractC4518kM3121f.f22179f;
                }
            }
        }
        AbstractC6405j.m14278f(objArrCopyOf, "<this>");
        Arrays.sort(objArrCopyOf, 0, i11, C6278y.f27746a);
        if (i11 > 0) {
            int i14 = 0;
            do {
                C6274u c6274u3 = (C6274u) objArrCopyOf[i14];
                if (m14109t(c6274u3) && m14100k(c6274u3, c1265a)) {
                    return true;
                }
                i14++;
            } while (i14 < i11);
        }
        return false;
    }
}
