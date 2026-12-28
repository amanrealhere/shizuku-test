package p432rv;

import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p271kx.InterfaceC6456p;
import p295lx.AbstractC6977b0;
import p295lx.EnumC6981c1;
import p295lx.InterfaceC7001m0;
import p489uw.C10473f;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: rv.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C9193e implements InterfaceC9224s0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9224s0 f38063a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC9205j f38064b;

    /* JADX INFO: renamed from: c */
    public final int f38065c;

    public C9193e(InterfaceC9224s0 interfaceC9224s0, InterfaceC9205j interfaceC9205j, int i11) {
        this.f38063a = interfaceC9224s0;
        this.f38064b = interfaceC9205j;
        this.f38065c = i11;
    }

    @Override // p432rv.InterfaceC9224s0
    /* JADX INFO: renamed from: B */
    public final boolean mo18456B() {
        return this.f38063a.mo18456B();
    }

    @Override // p432rv.InterfaceC9224s0
    /* JADX INFO: renamed from: G */
    public final EnumC6981c1 mo18457G() {
        EnumC6981c1 enumC6981c1Mo18457G = this.f38063a.mo18457G();
        AbstractC6405j.m14277e(enumC6981c1Mo18457G, "getVariance(...)");
        return enumC6981c1Mo18457G;
    }

    @Override // p432rv.InterfaceC9224s0
    /* JADX INFO: renamed from: Y */
    public final InterfaceC6456p mo18458Y() {
        InterfaceC6456p interfaceC6456pMo18458Y = this.f38063a.mo18458Y();
        AbstractC6405j.m14277e(interfaceC6456pMo18458Y, "getStorageManager(...)");
        return interfaceC6456pMo18458Y;
    }

    @Override // p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: Z */
    public final Object mo16223Z(InterfaceC9213n interfaceC9213n, Object obj) {
        return this.f38063a.mo16223Z(interfaceC9213n, obj);
    }

    @Override // p432rv.InterfaceC9203i, p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: a */
    public final InterfaceC9203i mo16224a() {
        return this.f38063a.mo16224a();
    }

    @Override // p432rv.InterfaceC9224s0
    /* JADX INFO: renamed from: e0 */
    public final boolean mo18459e0() {
        return true;
    }

    @Override // sv.InterfaceC9535a
    public final InterfaceC9542h getAnnotations() {
        return this.f38063a.getAnnotations();
    }

    @Override // p432rv.InterfaceC9224s0
    public final int getIndex() {
        return this.f38063a.getIndex() + this.f38065c;
    }

    @Override // p432rv.InterfaceC9209l
    public final C10473f getName() {
        C10473f name = this.f38063a.getName();
        AbstractC6405j.m14277e(name, "getName(...)");
        return name;
    }

    @Override // p432rv.InterfaceC9224s0
    public final List getUpperBounds() {
        List upperBounds = this.f38063a.getUpperBounds();
        AbstractC6405j.m14277e(upperBounds, "getUpperBounds(...)");
        return upperBounds;
    }

    @Override // p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: j */
    public final InterfaceC9209l mo14041j() {
        return this.f38064b;
    }

    @Override // p432rv.InterfaceC9203i
    /* JADX INFO: renamed from: n */
    public final AbstractC6977b0 mo14055n() {
        AbstractC6977b0 abstractC6977b0Mo14055n = this.f38063a.mo14055n();
        AbstractC6405j.m14277e(abstractC6977b0Mo14055n, "getDefaultType(...)");
        return abstractC6977b0Mo14055n;
    }

    @Override // p432rv.InterfaceC9211m
    /* JADX INFO: renamed from: o */
    public final InterfaceC9216o0 mo13478o() {
        InterfaceC9216o0 interfaceC9216o0Mo13478o = this.f38063a.mo13478o();
        AbstractC6405j.m14277e(interfaceC9216o0Mo13478o, "getSource(...)");
        return interfaceC9216o0Mo13478o;
    }

    @Override // p432rv.InterfaceC9203i
    /* JADX INFO: renamed from: s */
    public final InterfaceC7001m0 mo13451s() {
        InterfaceC7001m0 interfaceC7001m0Mo13451s = this.f38063a.mo13451s();
        AbstractC6405j.m14277e(interfaceC7001m0Mo13451s, "getTypeConstructor(...)");
        return interfaceC7001m0Mo13451s;
    }

    public final String toString() {
        return this.f38063a + "[inner-copy]";
    }

    @Override // p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: a */
    public final InterfaceC9209l mo16224a() {
        return this.f38063a.mo16224a();
    }

    @Override // p432rv.InterfaceC9224s0, p432rv.InterfaceC9203i, p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: a */
    public final InterfaceC9224s0 mo16224a() {
        return this.f38063a.mo16224a();
    }
}
