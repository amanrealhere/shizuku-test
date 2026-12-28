package p255k1;

import androidx.compose.p017ui.focus.C0298a;
import androidx.fragment.app.C0436e0;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import je.C6146a;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import p008a7.C0138j0;
import p025b2.InterfaceC0985e;
import p040c0.C1275f;
import p042c2.AbstractC1426f;
import p042c2.AbstractC1440j1;
import p042c2.AbstractC1450n;
import p042c2.C1433h0;
import p042c2.C1488z1;
import p042c2.InterfaceC1444l;
import p042c2.InterfaceC1452n1;
import p042c2.InterfaceC1464r1;
import p081d2.C3790r;
import p135f1.AbstractC4518k;
import p492v0.C10629d;
import p578y9.AbstractC12687ve;
import p600z.C12957x;

/* JADX INFO: renamed from: k1.u */
/* JADX INFO: loaded from: classes.dex */
public final class C6274u extends AbstractC4518k implements InterfaceC1444l, InterfaceC1452n1, InterfaceC0985e {

    /* JADX INFO: renamed from: V1 */
    public boolean f27737V1;

    /* JADX INFO: renamed from: Z */
    public boolean f27738Z;

    /* JADX INFO: renamed from: h2 */
    public EnumC6272s f27739h2;

    /* JADX INFO: renamed from: x0 */
    public static final boolean m14119x0(C6274u c6274u) {
        AbstractC4518k abstractC4518k = c6274u.f22174a;
        if (!abstractC4518k.f22173Y) {
            AbstractC12687ve.m22203b("visitSubtreeIf called on an unattached node");
            throw null;
        }
        C10629d c10629d = new C10629d(new AbstractC4518k[16]);
        AbstractC4518k abstractC4518k2 = abstractC4518k.f22179f;
        if (abstractC4518k2 == null) {
            AbstractC1426f.m3117b(c10629d, abstractC4518k);
        } else {
            c10629d.m19930b(abstractC4518k2);
        }
        loop0: while (c10629d.m19940m()) {
            AbstractC4518k abstractC4518k3 = (AbstractC4518k) c10629d.m19942o(c10629d.f42457c - 1);
            if ((abstractC4518k3.f22177d & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                for (AbstractC4518k abstractC4518k4 = abstractC4518k3; abstractC4518k4 != null; abstractC4518k4 = abstractC4518k4.f22179f) {
                    if ((abstractC4518k4.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                        C10629d c10629d2 = null;
                        AbstractC4518k abstractC4518kM3121f = abstractC4518k4;
                        while (abstractC4518kM3121f != null) {
                            if (abstractC4518kM3121f instanceof C6274u) {
                                C6274u c6274u2 = (C6274u) abstractC4518kM3121f;
                                if (c6274u2.f27739h2 != null) {
                                    int i11 = AbstractC6273t.f27736a[c6274u2.m14123w0().ordinal()];
                                    if (i11 != 1 && i11 != 2 && i11 != 3) {
                                        if (i11 == 4) {
                                            break loop0;
                                        }
                                        throw new C0436e0(7);
                                    }
                                    return true;
                                }
                            } else if ((abstractC4518kM3121f.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 && (abstractC4518kM3121f instanceof AbstractC1450n)) {
                                int i12 = 0;
                                for (AbstractC4518k abstractC4518k5 = ((AbstractC1450n) abstractC4518kM3121f).f5839V1; abstractC4518k5 != null; abstractC4518k5 = abstractC4518k5.f22179f) {
                                    if ((abstractC4518k5.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                                        i12++;
                                        if (i12 == 1) {
                                            abstractC4518kM3121f = abstractC4518k5;
                                        } else {
                                            if (c10629d2 == null) {
                                                c10629d2 = new C10629d(new AbstractC4518k[16]);
                                            }
                                            if (abstractC4518kM3121f != null) {
                                                c10629d2.m19930b(abstractC4518kM3121f);
                                                abstractC4518kM3121f = null;
                                            }
                                            c10629d2.m19930b(abstractC4518k5);
                                        }
                                    }
                                }
                                if (i12 == 1) {
                                }
                            }
                            abstractC4518kM3121f = AbstractC1426f.m3121f(c10629d2);
                        }
                    }
                }
            }
            AbstractC1426f.m3117b(c10629d, abstractC4518k3);
        }
        return false;
    }

    /* JADX INFO: renamed from: y0 */
    public static final boolean m14120y0(C6274u c6274u) {
        C0138j0 c0138j0;
        AbstractC4518k abstractC4518k = c6274u.f22174a;
        if (!abstractC4518k.f22173Y) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        AbstractC4518k abstractC4518k2 = abstractC4518k.f22178e;
        C1433h0 c1433h0M3137v = AbstractC1426f.m3137v(c6274u);
        loop0: while (c1433h0M3137v != null) {
            if ((((AbstractC4518k) c1433h0M3137v.f5763p2.f389f).f22177d & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                while (abstractC4518k2 != null) {
                    if ((abstractC4518k2.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                        AbstractC4518k abstractC4518kM3121f = abstractC4518k2;
                        C10629d c10629d = null;
                        while (abstractC4518kM3121f != null) {
                            if (abstractC4518kM3121f instanceof C6274u) {
                                C6274u c6274u2 = (C6274u) abstractC4518kM3121f;
                                if (c6274u2.f27739h2 != null) {
                                    int i11 = AbstractC6273t.f27736a[c6274u2.m14123w0().ordinal()];
                                    if (i11 == 1 || i11 == 2) {
                                        break loop0;
                                        break loop0;
                                    }
                                    if (i11 == 3) {
                                        return true;
                                    }
                                    if (i11 == 4) {
                                        break loop0;
                                    }
                                    throw new C0436e0(7);
                                }
                            } else if ((abstractC4518kM3121f.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 && (abstractC4518kM3121f instanceof AbstractC1450n)) {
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
        return false;
    }

    /* JADX INFO: renamed from: A0 */
    public final void m14121A0(EnumC6272s enumC6272s) {
        C12957x c12957x = (C12957x) AbstractC6258e.m14083E(this).f27439b;
        if (enumC6272s != null) {
            c12957x.m22494i(this, enumC6272s);
        } else {
            AbstractC12687ve.m22204c("requires a non-null focus state");
            throw null;
        }
    }

    @Override // p042c2.InterfaceC1452n1
    /* JADX INFO: renamed from: S */
    public final void mo3267S() {
        EnumC6272s enumC6272sM14123w0 = m14123w0();
        m14124z0();
        if (enumC6272sM14123w0 != m14123w0()) {
            AbstractC6258e.m14079A(this);
        }
    }

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: k0 */
    public final boolean mo114k0() {
        return false;
    }

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: o0 */
    public final void mo3098o0() {
        int i11 = AbstractC6273t.f27736a[m14123w0().ordinal()];
        if (i11 == 1 || i11 == 2) {
            ((C0298a) ((C3790r) AbstractC1426f.m3138w(this)).getFocusOwner()).m777a(8, true, false);
            AbstractC6258e.m14106q(this);
        } else if (i11 == 3) {
            C6146a c6146aM14083E = AbstractC6258e.m14083E(this);
            try {
                if (c6146aM14083E.f27438a) {
                    C6146a.m13924b(c6146aM14083E);
                }
                c6146aM14083E.f27438a = true;
                m14121A0(EnumC6272s.Inactive);
                C6146a.m13925c(c6146aM14083E);
            } catch (Throwable th2) {
                C6146a.m13925c(c6146aM14083E);
                throw th2;
            }
        }
        this.f27739h2 = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX INFO: renamed from: v0 */
    public final C6265l m14122v0() {
        C0138j0 c0138j0;
        C6265l c6265l = new C6265l();
        c6265l.f27720a = true;
        C6269p c6269p = C6269p.f27732b;
        c6265l.f27721b = c6269p;
        c6265l.f27722c = c6269p;
        c6265l.f27723d = c6269p;
        c6265l.f27724e = c6269p;
        c6265l.f27725f = c6269p;
        c6265l.f27726g = c6269p;
        c6265l.f27727h = c6269p;
        c6265l.f27728i = c6269p;
        c6265l.f27729j = C6263j.f27716d;
        c6265l.f27730k = C6263j.f27717e;
        AbstractC4518k abstractC4518k = this.f22174a;
        if (!abstractC4518k.f22173Y) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        C1433h0 c1433h0M3137v = AbstractC1426f.m3137v(this);
        AbstractC4518k abstractC4518k2 = abstractC4518k;
        loop0: while (c1433h0M3137v != null) {
            if ((((AbstractC4518k) c1433h0M3137v.f5763p2.f389f).f22177d & 3072) != 0) {
                while (abstractC4518k2 != null) {
                    int i11 = abstractC4518k2.f22176c;
                    if ((i11 & 3072) != 0) {
                        if (abstractC4518k2 != abstractC4518k && (i11 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                            break loop0;
                        }
                        if ((i11 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0) {
                            ?? M3121f = abstractC4518k2;
                            ?? c10629d = 0;
                            while (M3121f != 0) {
                                if (M3121f instanceof InterfaceC6267n) {
                                    ((InterfaceC6267n) M3121f).mo3095i0(c6265l);
                                } else if ((M3121f.f22176c & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0 && (M3121f instanceof AbstractC1450n)) {
                                    AbstractC4518k abstractC4518k3 = ((AbstractC1450n) M3121f).f5839V1;
                                    int i12 = 0;
                                    M3121f = M3121f;
                                    c10629d = c10629d;
                                    while (abstractC4518k3 != null) {
                                        if ((abstractC4518k3.f22176c & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0) {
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
        return c6265l;
    }

    /* JADX INFO: renamed from: w0 */
    public final EnumC6272s m14123w0() {
        EnumC6272s enumC6272s;
        C1433h0 c1433h0;
        InterfaceC1464r1 interfaceC1464r1;
        InterfaceC6261h focusOwner;
        AbstractC1440j1 abstractC1440j1 = this.f22174a.f22168H;
        C6146a c6146a = (abstractC1440j1 == null || (c1433h0 = abstractC1440j1.f5812X) == null || (interfaceC1464r1 = c1433h0.f5742L) == null || (focusOwner = ((C3790r) interfaceC1464r1).getFocusOwner()) == null) ? null : ((C0298a) focusOwner).f1404f;
        if (c6146a != null && (enumC6272s = (EnumC6272s) ((C12957x) c6146a.f27439b).m22490e(this)) != null) {
            return enumC6272s;
        }
        EnumC6272s enumC6272s2 = this.f27739h2;
        return enumC6272s2 == null ? EnumC6272s.Inactive : enumC6272s2;
    }

    /* JADX INFO: renamed from: z0 */
    public final void m14124z0() {
        EnumC6272s enumC6272s = this.f27739h2;
        if (enumC6272s == null) {
            if (enumC6272s != null) {
                throw new IllegalStateException("Re-initializing focus target node.");
            }
            C6146a c6146aM14083E = AbstractC6258e.m14083E(this);
            try {
                if (c6146aM14083E.f27438a) {
                    C6146a.m13924b(c6146aM14083E);
                }
                c6146aM14083E.f27438a = true;
                m14121A0((m14120y0(this) && m14119x0(this)) ? EnumC6272s.ActiveParent : EnumC6272s.Inactive);
                C6146a.m13925c(c6146aM14083E);
            } catch (Throwable th2) {
                C6146a.m13925c(c6146aM14083E);
                throw th2;
            }
        }
        int i11 = AbstractC6273t.f27736a[m14123w0().ordinal()];
        if (i11 == 1 || i11 == 2) {
            C6415t c6415t = new C6415t();
            AbstractC1426f.m3134s(this, new C1275f(9, c6415t, this));
            Object obj = c6415t.f28155a;
            if (obj == null) {
                AbstractC6405j.m14283k("focusProperties");
                throw null;
            }
            if (((InterfaceC6264k) obj).mo3140a()) {
                return;
            }
            ((C0298a) ((C3790r) AbstractC1426f.m3138w(this)).getFocusOwner()).m777a(8, true, true);
        }
    }
}
