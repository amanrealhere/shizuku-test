package sy;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import lu.C6872u;
import nu.C7655e;
import nu.C7659i;
import p083d4.AbstractC3871e0;
import p330ny.InterfaceC7696a;
import p409qy.InterfaceC8733c;
import p409qy.InterfaceC8734d;
import p434ry.AbstractC9301h1;
import p434ry.C9298g1;
import p434ry.C9355z1;
import p463ty.AbstractC9913l;
import p545x9.AbstractC11747h9;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12166p;
import p566xx.AbstractC12171u;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12560od;
import py.C8352e;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: sy.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C9581s implements InterfaceC7696a {

    /* JADX INFO: renamed from: a */
    public static final C9581s f39305a = new C9581s();

    /* JADX INFO: renamed from: b */
    public static final C9298g1 f39306b;

    static {
        C8352e c8352e = C8352e.f35392j;
        if (AbstractC12165o.m21648C("kotlinx.serialization.json.JsonLiteral")) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        Object it = ((C7659i) AbstractC9301h1.f38290a.values()).iterator();
        while (((AbstractC3871e0) it).hasNext()) {
            InterfaceC7696a interfaceC7696a = (InterfaceC7696a) ((C7655e) it).next();
            if ("kotlinx.serialization.json.JsonLiteral".equals(interfaceC7696a.getDescriptor().mo17473g())) {
                throw new IllegalArgumentException(AbstractC12166p.m21682c("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name kotlinx.serialization.json.JsonLiteral there already exists " + AbstractC6416u.f28156a.mo14287b(interfaceC7696a.getClass()).mo14268k() + ".\n                Please refer to SerialDescriptor documentation for additional information.\n            "));
            }
        }
        f39306b = new C9298g1("kotlinx.serialization.json.JsonLiteral", c8352e);
    }

    @Override // p330ny.InterfaceC7696a
    public final Object deserialize(InterfaceC8733c interfaceC8733c) {
        AbstractC9575m abstractC9575mMo18714m = AbstractC11747h9.m21056b(interfaceC8733c).mo18714m();
        if (abstractC9575mMo18714m instanceof C9580r) {
            return (C9580r) abstractC9575mMo18714m;
        }
        StringBuilder sb2 = new StringBuilder("Unexpected JSON element, expected JsonLiteral, had ");
        throw AbstractC9913l.m19161c(-1, abstractC9575mMo18714m.toString(), AbstractC2834b.m8498o(AbstractC6416u.f28156a, abstractC9575mMo18714m.getClass(), sb2));
    }

    @Override // p330ny.InterfaceC7696a
    public final InterfaceC8354g getDescriptor() {
        return f39306b;
    }

    @Override // p330ny.InterfaceC7696a
    public final void serialize(InterfaceC8734d interfaceC8734d, Object obj) {
        Boolean bool;
        C9580r value = (C9580r) obj;
        AbstractC6405j.m14278f(value, "value");
        String str = value.f39304c;
        AbstractC11747h9.m21055a(interfaceC8734d);
        if (value.f39302a) {
            interfaceC8734d.mo17922C(str);
            return;
        }
        InterfaceC8354g interfaceC8354g = value.f39303b;
        if (interfaceC8354g != null) {
            interfaceC8734d.mo17933n(interfaceC8354g).mo17922C(str);
            return;
        }
        Long lM21696q = AbstractC12172v.m21696q(str);
        if (lM21696q != null) {
            interfaceC8734d.mo17921A(lM21696q.longValue());
            return;
        }
        C6872u c6872uM22083b = AbstractC12560od.m22083b(str);
        if (c6872uM22083b != null) {
            interfaceC8734d.mo17933n(C9355z1.f38380b).mo17921A(c6872uM22083b.f29845a);
            return;
        }
        Double dM21685f = AbstractC12171u.m21685f(str);
        if (dM21685f != null) {
            interfaceC8734d.mo17927g(dM21685f.doubleValue());
            return;
        }
        if (str.equals("true")) {
            bool = Boolean.TRUE;
        } else {
            bool = str.equals("false") ? Boolean.FALSE : null;
        }
        if (bool != null) {
            interfaceC8734d.mo17932l(bool.booleanValue());
        } else {
            interfaceC8734d.mo17922C(str);
        }
    }
}
