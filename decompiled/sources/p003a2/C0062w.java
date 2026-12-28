package p003a2;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import mu.C7339v;
import p042c2.C1433h0;
import p042c2.C1460q0;
import p042c2.EnumC1421d0;
import p492v0.C10626a;
import p492v0.C10629d;
import p494v2.EnumC10649j;

/* JADX INFO: renamed from: a2.w */
/* JADX INFO: loaded from: classes.dex */
public final class C0062w implements InterfaceC0027f1, InterfaceC0039k0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0066y f125a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0023e0 f126b;

    public C0062w(C0023e0 c0023e0) {
        this.f126b = c0023e0;
        this.f125a = c0023e0.f56H;
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: D */
    public final float mo115D(int i11) {
        return this.f125a.mo115D(i11);
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: E */
    public final float mo116E(float f11) {
        return f11 / this.f125a.mo122b();
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: J */
    public final float mo117J() {
        return this.f125a.f138c;
    }

    @Override // p003a2.InterfaceC0042m
    /* JADX INFO: renamed from: M */
    public final boolean mo111M() {
        return this.f125a.mo111M();
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: N */
    public final float mo118N(float f11) {
        return this.f125a.mo122b() * f11;
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: T */
    public final int mo119T(float f11) {
        return this.f125a.mo119T(f11);
    }

    @Override // p003a2.InterfaceC0039k0
    /* JADX INFO: renamed from: U */
    public final InterfaceC0037j0 mo109U(int i11, int i12, Map map, Function1 function1) {
        return this.f125a.mo110n(i11, i12, map, function1);
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: X */
    public final long mo120X(long j11) {
        return this.f125a.mo120X(j11);
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: Z */
    public final float mo121Z(long j11) {
        return this.f125a.mo121Z(j11);
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: b */
    public final float mo122b() {
        return this.f125a.f137b;
    }

    @Override // p003a2.InterfaceC0042m
    public final EnumC10649j getLayoutDirection() {
        return this.f125a.f136a;
    }

    @Override // p003a2.InterfaceC0027f1
    /* JADX INFO: renamed from: h */
    public final List mo82h(Object obj, Function2 function2) {
        C0023e0 c0023e0 = this.f126b;
        C1433h0 c1433h0 = (C1433h0) c0023e0.f71s.get(obj);
        List listM3178n = c1433h0 != null ? c1433h0.m3178n() : null;
        if (listM3178n != null) {
            return listM3178n;
        }
        HashMap map = c0023e0.f58M;
        C10629d c10629d = c0023e0.f62Y;
        int i11 = c10629d.f42457c;
        int i12 = c0023e0.f68e;
        if (i11 < i12) {
            throw new IllegalArgumentException("Error: currentPostLookaheadIndex cannot be greater than the size of thepostLookaheadComposedSlotIds list.");
        }
        if (i11 == i12) {
            c10629d.m19930b(obj);
        } else {
            Object[] objArr = c10629d.f42455a;
            Object obj2 = objArr[i12];
            objArr[i12] = obj;
        }
        c0023e0.f68e++;
        if (!map.containsKey(obj)) {
            c0023e0.f61X.put(obj, c0023e0.m76g(obj, function2));
            C1433h0 c1433h1 = c0023e0.f64a;
            if (c1433h1.f5764q2.f5911c == EnumC1421d0.LayingOut) {
                c1433h1.m3161Q(true);
            } else {
                C1433h0.m3143R(c1433h1, true, 6);
            }
        }
        C1433h0 c1433h2 = (C1433h0) map.get(obj);
        if (c1433h2 == null) {
            return C7339v.f30921a;
        }
        List listM3275d0 = c1433h2.f5764q2.f5926r.m3275d0();
        C10626a c10626a = (C10626a) listM3275d0;
        int i13 = c10626a.f42449a.f42457c;
        for (int i14 = 0; i14 < i13; i14++) {
            ((C1460q0) c10626a.get(i14)).f5898x2.f5910b = true;
        }
        return listM3275d0;
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: j */
    public final long mo123j(float f11) {
        return this.f125a.mo123j(f11);
    }

    @Override // p003a2.InterfaceC0039k0
    /* JADX INFO: renamed from: n */
    public final InterfaceC0037j0 mo110n(int i11, int i12, Map map, Function1 function1) {
        return this.f125a.mo110n(i11, i12, map, function1);
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: o */
    public final float mo124o(long j11) {
        return this.f125a.mo124o(j11);
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: y */
    public final long mo125y(float f11) {
        return this.f125a.mo125y(f11);
    }
}
