package p434ry;

import kotlin.jvm.internal.AbstractC6405j;
import lu.C6867p;
import p330ny.C7703h;
import p330ny.InterfaceC7696a;
import p409qy.InterfaceC8731a;
import p409qy.InterfaceC8732b;
import p409qy.InterfaceC8733c;
import p409qy.InterfaceC8734d;
import p545x9.AbstractC11756i6;
import py.C8355h;
import py.InterfaceC8354g;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: ry.q1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9328q1 implements InterfaceC7696a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC7696a f38328a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC7696a f38329b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC7696a f38330c;

    /* JADX INFO: renamed from: d */
    public final C8355h f38331d = AbstractC11756i6.m21067a("kotlin.Triple", new InterfaceC8354g[0], new C9275a1(1, this));

    public C9328q1(InterfaceC7696a interfaceC7696a, InterfaceC7696a interfaceC7696a2, InterfaceC7696a interfaceC7696a3) {
        this.f38328a = interfaceC7696a;
        this.f38329b = interfaceC7696a2;
        this.f38330c = interfaceC7696a3;
    }

    @Override // p330ny.InterfaceC7696a
    public final Object deserialize(InterfaceC8733c interfaceC8733c) {
        C8355h c8355h = this.f38331d;
        InterfaceC8731a interfaceC8731aMo17909b = interfaceC8733c.mo17909b(c8355h);
        Object obj = AbstractC9354z0.f38378c;
        Object objMo17887l = obj;
        Object objMo17887l2 = objMo17887l;
        Object objMo17887l3 = objMo17887l2;
        while (true) {
            int iMo17878B = interfaceC8731aMo17909b.mo17878B(c8355h);
            if (iMo17878B == -1) {
                interfaceC8731aMo17909b.mo17881c(c8355h);
                if (objMo17887l == obj) {
                    throw new C7703h("Element 'first' is missing");
                }
                if (objMo17887l2 == obj) {
                    throw new C7703h("Element 'second' is missing");
                }
                if (objMo17887l3 != obj) {
                    return new C6867p(objMo17887l, objMo17887l2, objMo17887l3);
                }
                throw new C7703h("Element 'third' is missing");
            }
            if (iMo17878B == 0) {
                objMo17887l = interfaceC8731aMo17909b.mo17887l(c8355h, 0, this.f38328a, null);
            } else if (iMo17878B == 1) {
                objMo17887l2 = interfaceC8731aMo17909b.mo17887l(c8355h, 1, this.f38329b, null);
            } else {
                if (iMo17878B != 2) {
                    throw new C7703h(AbstractC8471a.m17545f(iMo17878B, "Unexpected index "));
                }
                objMo17887l3 = interfaceC8731aMo17909b.mo17887l(c8355h, 2, this.f38330c, null);
            }
        }
    }

    @Override // p330ny.InterfaceC7696a
    public final InterfaceC8354g getDescriptor() {
        return this.f38331d;
    }

    @Override // p330ny.InterfaceC7696a
    public final void serialize(InterfaceC8734d interfaceC8734d, Object obj) {
        C6867p value = (C6867p) obj;
        AbstractC6405j.m14278f(value, "value");
        C8355h c8355h = this.f38331d;
        InterfaceC8732b interfaceC8732bMo17924b = interfaceC8734d.mo17924b(c8355h);
        interfaceC8732bMo17924b.mo17899r(c8355h, 0, this.f38328a, value.f29838a);
        interfaceC8732bMo17924b.mo17899r(c8355h, 1, this.f38329b, value.f29839b);
        interfaceC8732bMo17924b.mo17899r(c8355h, 2, this.f38330c, value.f29840c);
        interfaceC8732bMo17924b.mo17895c(c8355h);
    }
}
