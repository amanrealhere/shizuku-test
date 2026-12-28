package p042c2;

import androidx.compose.p017ui.semantics.AppendedSemanticsElement;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import lu.InterfaceC6856e;
import p003a2.C0036j;
import p003a2.C0050q;
import p003a2.EnumC0041l0;
import p003a2.EnumC0043m0;
import p003a2.InterfaceC0032h0;
import p003a2.InterfaceC0037j0;
import p003a2.InterfaceC0039k0;
import p003a2.InterfaceC0052r;
import p008a7.C0138j0;
import p025b2.C0981a;
import p025b2.C0982b;
import p025b2.C0984d;
import p025b2.C0988h;
import p025b2.InterfaceC0983c;
import p025b2.InterfaceC0985e;
import p025b2.InterfaceC0986f;
import p025b2.InterfaceC0987g;
import p081d2.C3790r;
import p135f1.AbstractC4518k;
import p135f1.InterfaceC4517j;
import p163g0.C4950d0;
import p180h0.C5219s;
import p206i0.C5550d;
import p208i2.C5604a;
import p208i2.C5612i;
import p208i2.C5622s;
import p230j1.InterfaceC5977a;
import p230j1.InterfaceC5981e;
import p255k1.EnumC6272s;
import p255k1.InterfaceC6256c;
import p255k1.InterfaceC6264k;
import p255k1.InterfaceC6267n;
import p255k1.InterfaceC6270q;
import p405qu.C8704h;
import p474u9.AbstractC10198n;
import p492v0.C10629d;
import p494v2.EnumC10649j;
import p494v2.InterfaceC10641b;
import p517w1.C10902g;
import p517w1.EnumC10903h;
import p578y9.AbstractC12324ba;
import p578y9.AbstractC12396fa;
import p578y9.AbstractC12687ve;

/* JADX INFO: renamed from: c2.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1416c extends AbstractC4518k implements InterfaceC1483y, InterfaceC1453o, InterfaceC1485y1, InterfaceC1479w1, InterfaceC0985e, InterfaceC0987g, InterfaceC1473u1, InterfaceC1480x, InterfaceC1456p, InterfaceC6256c, InterfaceC6267n, InterfaceC6270q, InterfaceC1467s1, InterfaceC5977a {

    /* JADX INFO: renamed from: V1 */
    public C0981a f5697V1;

    /* JADX INFO: renamed from: Z */
    public InterfaceC4517j f5698Z;

    /* JADX INFO: renamed from: h2 */
    public HashSet f5699h2;

    @Override // p042c2.InterfaceC1479w1
    /* JADX INFO: renamed from: B */
    public final boolean mo3082B() {
        AbstractC6405j.m14276d(this.f5698Z, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        throw new ClassCastException();
    }

    @Override // p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: G */
    public final int mo3083G(AbstractC1475v0 abstractC1475v0, InterfaceC0032h0 interfaceC0032h0, int i11) {
        InterfaceC4517j interfaceC4517j = this.f5698Z;
        AbstractC6405j.m14276d(interfaceC4517j, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((C4950d0) interfaceC4517j).m12386f(new C0050q(abstractC1475v0, abstractC1475v0.getLayoutDirection()), new C0036j(interfaceC0032h0, EnumC0041l0.Min, EnumC0043m0.Width, 1), AbstractC12324ba.m21847b(0, i11, 7)).getWidth();
    }

    @Override // p025b2.InterfaceC0985e
    /* JADX INFO: renamed from: H */
    public final AbstractC10198n mo2537H() {
        C0981a c0981a = this.f5697V1;
        return c0981a != null ? c0981a : C0982b.f4116a;
    }

    @Override // p042c2.InterfaceC1485y1
    /* JADX INFO: renamed from: O */
    public final void mo3084O(C5612i c5612i) {
        InterfaceC4517j interfaceC4517j = this.f5698Z;
        AbstractC6405j.m14276d(interfaceC4517j, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsModifier");
        AppendedSemanticsElement appendedSemanticsElement = (AppendedSemanticsElement) interfaceC4517j;
        appendedSemanticsElement.getClass();
        C5612i c5612i2 = new C5612i();
        c5612i2.f25616b = appendedSemanticsElement.f1423a;
        appendedSemanticsElement.f1424b.invoke(c5612i2);
        AbstractC6405j.m14276d(c5612i, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsConfiguration");
        LinkedHashMap linkedHashMap = c5612i.f25615a;
        if (c5612i2.f25616b) {
            c5612i.f25616b = true;
        }
        if (c5612i2.f25617c) {
            c5612i.f25617c = true;
        }
        for (Map.Entry entry : c5612i2.f25615a.entrySet()) {
            C5622s c5622s = (C5622s) entry.getKey();
            Object value = entry.getValue();
            if (!linkedHashMap.containsKey(c5622s)) {
                linkedHashMap.put(c5622s, value);
            } else if (value instanceof C5604a) {
                Object obj = linkedHashMap.get(c5622s);
                AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                C5604a c5604a = (C5604a) obj;
                String str = c5604a.f25576a;
                if (str == null) {
                    str = ((C5604a) value).f25576a;
                }
                InterfaceC6856e interfaceC6856e = c5604a.f25577b;
                if (interfaceC6856e == null) {
                    interfaceC6856e = ((C5604a) value).f25577b;
                }
                linkedHashMap.put(c5622s, new C5604a(str, interfaceC6856e));
            }
        }
    }

    @Override // p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: P */
    public final int mo3085P(AbstractC1475v0 abstractC1475v0, InterfaceC0032h0 interfaceC0032h0, int i11) {
        InterfaceC4517j interfaceC4517j = this.f5698Z;
        AbstractC6405j.m14276d(interfaceC4517j, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((C4950d0) interfaceC4517j).m12386f(new C0050q(abstractC1475v0, abstractC1475v0.getLayoutDirection()), new C0036j(interfaceC0032h0, EnumC0041l0.Max, EnumC0043m0.Height, 1), AbstractC12324ba.m21847b(i11, 0, 13)).getHeight();
    }

    @Override // p042c2.InterfaceC1480x
    /* JADX INFO: renamed from: R */
    public final void mo3086R(InterfaceC0052r interfaceC0052r) {
    }

    @Override // p042c2.InterfaceC1479w1
    /* JADX INFO: renamed from: W */
    public final boolean mo3087W() {
        AbstractC6405j.m14276d(this.f5698Z, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        throw new ClassCastException();
    }

    @Override // p042c2.InterfaceC1453o
    /* JADX INFO: renamed from: a */
    public final void mo3088a(C1439j0 c1439j0) {
        InterfaceC4517j interfaceC4517j = this.f5698Z;
        AbstractC6405j.m14276d(interfaceC4517j, "null cannot be cast to non-null type androidx.compose.ui.draw.DrawModifier");
        ((InterfaceC5981e) interfaceC4517j).mo10889a(c1439j0);
    }

    @Override // p255k1.InterfaceC6256c
    /* JADX INFO: renamed from: a0 */
    public final void mo3089a0(EnumC6272s enumC6272s) {
        AbstractC12687ve.m22203b("onFocusEvent called on wrong node");
        throw null;
    }

    @Override // p230j1.InterfaceC5977a
    /* JADX INFO: renamed from: b */
    public final InterfaceC10641b mo3090b() {
        return AbstractC1426f.m3137v(this).f5756i2;
    }

    @Override // p230j1.InterfaceC5977a
    /* JADX INFO: renamed from: c */
    public final long mo3091c() {
        return AbstractC12396fa.m21910b(AbstractC1426f.m3135t(this, 128).f106c);
    }

    @Override // p042c2.InterfaceC1479w1
    /* JADX INFO: renamed from: c0 */
    public final void mo3092c0(C10902g c10902g, EnumC10903h enumC10903h, long j11) {
        AbstractC6405j.m14276d(this.f5698Z, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        throw new ClassCastException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r8v4, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.k] */
    @Override // p025b2.InterfaceC0985e, p025b2.InterfaceC0987g
    /* JADX INFO: renamed from: d */
    public final Object mo2538d(C0988h c0988h) {
        C0138j0 c0138j0;
        this.f5699h2.add(c0988h);
        AbstractC4518k abstractC4518k = this.f22174a;
        if (!abstractC4518k.f22173Y) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        AbstractC4518k abstractC4518k2 = abstractC4518k.f22178e;
        C1433h0 c1433h0M3137v = AbstractC1426f.m3137v(this);
        while (c1433h0M3137v != null) {
            if ((((AbstractC4518k) c1433h0M3137v.f5763p2.f389f).f22177d & 32) != 0) {
                while (abstractC4518k2 != null) {
                    if ((abstractC4518k2.f22176c & 32) != 0) {
                        ?? M3121f = abstractC4518k2;
                        ?? c10629d = 0;
                        while (M3121f != 0) {
                            if (M3121f instanceof InterfaceC0985e) {
                                InterfaceC0985e interfaceC0985e = (InterfaceC0985e) M3121f;
                                if (interfaceC0985e.mo2537H().mo2532a(c0988h)) {
                                    return interfaceC0985e.mo2537H().mo2533b(c0988h);
                                }
                            } else if ((M3121f.f22176c & 32) != 0 && (M3121f instanceof AbstractC1450n)) {
                                AbstractC4518k abstractC4518k3 = ((AbstractC1450n) M3121f).f5839V1;
                                int i11 = 0;
                                M3121f = M3121f;
                                c10629d = c10629d;
                                while (abstractC4518k3 != null) {
                                    if ((abstractC4518k3.f22176c & 32) != 0) {
                                        i11++;
                                        c10629d = c10629d;
                                        if (i11 == 1) {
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
                                if (i11 == 1) {
                                }
                            }
                            M3121f = AbstractC1426f.m3121f(c10629d);
                        }
                    }
                    abstractC4518k2 = abstractC4518k2.f22178e;
                }
            }
            c1433h0M3137v = c1433h0M3137v.m3184t();
            abstractC4518k2 = (c1433h0M3137v == null || (c0138j0 = c1433h0M3137v.f5763p2) == null) ? null : (C1488z1) c0138j0.f388e;
        }
        return c0988h.f4123a.invoke();
    }

    @Override // p042c2.InterfaceC1473u1
    /* JADX INFO: renamed from: d0 */
    public final Object mo131d0(Object obj) {
        AbstractC6405j.m14276d(this.f5698Z, "null cannot be cast to non-null type androidx.compose.ui.layout.ParentDataModifier");
        throw new ClassCastException();
    }

    @Override // p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: e */
    public final InterfaceC0037j0 mo136e(InterfaceC0039k0 interfaceC0039k0, InterfaceC0032h0 interfaceC0032h0, long j11) {
        InterfaceC4517j interfaceC4517j = this.f5698Z;
        AbstractC6405j.m14276d(interfaceC4517j, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((C4950d0) interfaceC4517j).m12386f(interfaceC0039k0, interfaceC0032h0, j11);
    }

    @Override // p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: f0 */
    public final int mo3093f0(AbstractC1475v0 abstractC1475v0, InterfaceC0032h0 interfaceC0032h0, int i11) {
        InterfaceC4517j interfaceC4517j = this.f5698Z;
        AbstractC6405j.m14276d(interfaceC4517j, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((C4950d0) interfaceC4517j).m12386f(new C0050q(abstractC1475v0, abstractC1475v0.getLayoutDirection()), new C0036j(interfaceC0032h0, EnumC0041l0.Min, EnumC0043m0.Height, 1), AbstractC12324ba.m21847b(i11, 0, 13)).getHeight();
    }

    @Override // p042c2.InterfaceC1456p
    /* JADX INFO: renamed from: g0 */
    public final void mo3094g0(AbstractC1440j1 abstractC1440j1) {
        InterfaceC4517j interfaceC4517j = this.f5698Z;
        AbstractC6405j.m14276d(interfaceC4517j, "null cannot be cast to non-null type androidx.compose.ui.layout.OnGloballyPositionedModifier");
        C5550d c5550d = (C5550d) interfaceC4517j;
        if (c5550d.f25440a) {
            return;
        }
        c5550d.f25440a = true;
        C8704h c8704h = c5550d.f25441b;
        if (c8704h != null) {
            c8704h.resumeWith(Unit.f28134a);
        }
        c5550d.f25441b = null;
    }

    @Override // p230j1.InterfaceC5977a
    public final EnumC10649j getLayoutDirection() {
        return AbstractC1426f.m3137v(this).f5757j2;
    }

    @Override // p042c2.InterfaceC1480x
    /* JADX INFO: renamed from: i */
    public final void mo113i(long j11) {
    }

    @Override // p255k1.InterfaceC6267n
    /* JADX INFO: renamed from: i0 */
    public final void mo3095i0(InterfaceC6264k interfaceC6264k) {
        AbstractC12687ve.m22203b("applyFocusProperties called on wrong node");
        throw null;
    }

    @Override // p042c2.InterfaceC1467s1
    /* JADX INFO: renamed from: l */
    public final boolean mo3096l() {
        return this.f22173Y;
    }

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: n0 */
    public final void mo3097n0() {
        m3101v0(true);
    }

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: o0 */
    public final void mo3098o0() {
        m3102w0();
    }

    @Override // p042c2.InterfaceC1479w1
    /* JADX INFO: renamed from: r */
    public final void mo3099r() {
        AbstractC6405j.m14276d(this.f5698Z, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        throw new ClassCastException();
    }

    public final String toString() {
        return this.f5698Z.toString();
    }

    @Override // p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: v */
    public final int mo3100v(AbstractC1475v0 abstractC1475v0, InterfaceC0032h0 interfaceC0032h0, int i11) {
        InterfaceC4517j interfaceC4517j = this.f5698Z;
        AbstractC6405j.m14276d(interfaceC4517j, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((C4950d0) interfaceC4517j).m12386f(new C0050q(abstractC1475v0, abstractC1475v0.getLayoutDirection()), new C0036j(interfaceC0032h0, EnumC0041l0.Max, EnumC0043m0.Width, 1), AbstractC12324ba.m21847b(0, i11, 7)).getWidth();
    }

    /* JADX INFO: renamed from: v0 */
    public final void m3101v0(boolean z9) {
        if (!this.f22173Y) {
            AbstractC12687ve.m22203b("initializeModifier called on unattached node");
            throw null;
        }
        InterfaceC4517j interfaceC4517j = this.f5698Z;
        if ((this.f22176c & 32) != 0) {
            if (interfaceC4517j instanceof InterfaceC0983c) {
                C1412b c1412b = new C1412b(this, 0);
                C10629d c10629d = ((C3790r) AbstractC1426f.m3138w(this)).f20206g3;
                if (!c10629d.m19936i(c1412b)) {
                    c10629d.m19930b(c1412b);
                }
            }
            if (interfaceC4517j instanceof InterfaceC0986f) {
                InterfaceC0986f interfaceC0986f = (InterfaceC0986f) interfaceC4517j;
                C0981a c0981a = this.f5697V1;
                if (c0981a == null || !c0981a.mo2532a(interfaceC0986f.getKey())) {
                    C0981a c0981a2 = new C0981a();
                    c0981a2.f4115a = interfaceC0986f;
                    this.f5697V1 = c0981a2;
                    if (AbstractC1426f.m3119d(this)) {
                        C0984d modifierLocalManager = ((C3790r) AbstractC1426f.m3138w(this)).getModifierLocalManager();
                        C0988h key = interfaceC0986f.getKey();
                        modifierLocalManager.f4118b.m19930b(this);
                        modifierLocalManager.f4119c.m19930b(key);
                        modifierLocalManager.m2536a();
                    }
                } else {
                    c0981a.f4115a = interfaceC0986f;
                    C0984d modifierLocalManager2 = ((C3790r) AbstractC1426f.m3138w(this)).getModifierLocalManager();
                    C0988h key2 = interfaceC0986f.getKey();
                    modifierLocalManager2.f4118b.m19930b(this);
                    modifierLocalManager2.f4119c.m19930b(key2);
                    modifierLocalManager2.m2536a();
                }
            }
        }
        if ((this.f22176c & 4) != 0 && !z9) {
            AbstractC1426f.m3135t(this, 2).m3216H0();
        }
        if ((this.f22176c & 2) != 0) {
            if (AbstractC1426f.m3119d(this)) {
                AbstractC1440j1 abstractC1440j1 = this.f22168H;
                AbstractC6405j.m14275c(abstractC1440j1);
                ((C1409a0) abstractC1440j1).m3075X0(this);
                InterfaceC1461q1 interfaceC1461q1 = abstractC1440j1.f5829v2;
                if (interfaceC1461q1 != null) {
                    interfaceC1461q1.invalidate();
                }
            }
            if (!z9) {
                AbstractC1426f.m3135t(this, 2).m3216H0();
                AbstractC1426f.m3137v(this).m3147B();
            }
        }
        if (interfaceC4517j instanceof C5219s) {
            ((C5219s) interfaceC4517j).f24377a.f24390M = AbstractC1426f.m3137v(this);
        }
        if ((this.f22176c & 256) != 0 && (interfaceC4517j instanceof C5550d) && AbstractC1426f.m3119d(this)) {
            AbstractC1426f.m3137v(this).m3147B();
        }
        if ((this.f22176c & 8) != 0) {
            ((C3790r) AbstractC1426f.m3138w(this)).m11144v();
        }
    }

    /* JADX INFO: renamed from: w0 */
    public final void m3102w0() {
        if (!this.f22173Y) {
            AbstractC12687ve.m22203b("unInitializeModifier called on unattached node");
            throw null;
        }
        InterfaceC4517j interfaceC4517j = this.f5698Z;
        if ((this.f22176c & 32) != 0) {
            if (interfaceC4517j instanceof InterfaceC0986f) {
                C0984d modifierLocalManager = ((C3790r) AbstractC1426f.m3138w(this)).getModifierLocalManager();
                C0988h key = ((InterfaceC0986f) interfaceC4517j).getKey();
                modifierLocalManager.f4120d.m19930b(AbstractC1426f.m3137v(this));
                modifierLocalManager.f4121e.m19930b(key);
                modifierLocalManager.m2536a();
            }
            if (interfaceC4517j instanceof InterfaceC0983c) {
                ((InterfaceC0983c) interfaceC4517j).mo2534e(AbstractC1426f.f5721a);
            }
        }
        if ((this.f22176c & 8) != 0) {
            ((C3790r) AbstractC1426f.m3138w(this)).m11144v();
        }
    }

    /* JADX INFO: renamed from: x0 */
    public final void m3103x0() {
        if (this.f22173Y) {
            this.f5699h2.clear();
            ((C3790r) AbstractC1426f.m3138w(this)).getSnapshotObserver().m3304a(this, C1423e.f5714c, new C1412b(this, 1));
        }
    }

    @Override // p042c2.InterfaceC1453o
    /* JADX INFO: renamed from: z */
    public final void mo3104z() {
        AbstractC1426f.m3129n(this);
    }
}
