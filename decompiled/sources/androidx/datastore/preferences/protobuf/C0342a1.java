package androidx.datastore.preferences.protobuf;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.a1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0342a1 {

    /* JADX INFO: renamed from: c */
    public static final C0342a1 f1611c = new C0342a1();

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f1613b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final C0375l0 f1612a = new C0375l0();

    /* JADX INFO: renamed from: a */
    public final InterfaceC0352d1 m897a(Class cls) {
        InterfaceC0352d1 interfaceC0352d1M1198w;
        Class cls2;
        AbstractC0348c0.m902a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.f1613b;
        InterfaceC0352d1 interfaceC0352d1 = (InterfaceC0352d1) concurrentHashMap.get(cls);
        if (interfaceC0352d1 != null) {
            return interfaceC0352d1;
        }
        C0375l0 c0375l0 = this.f1612a;
        c0375l0.getClass();
        Class cls3 = AbstractC0355e1.f1630a;
        if (!AbstractC0341a0.class.isAssignableFrom(cls) && (cls2 = AbstractC0355e1.f1630a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
        C0349c1 c0349c1Mo1106a = ((C0372k0) c0375l0.f1688a).mo1106a(cls);
        int i11 = c0349c1Mo1106a.f1625d;
        AbstractC0340a abstractC0340a = c0349c1Mo1106a.f1622a;
        if ((i11 & 2) == 2) {
            if (AbstractC0341a0.class.isAssignableFrom(cls)) {
                interfaceC0352d1M1198w = new C0402u0(AbstractC0355e1.f1632c, AbstractC0389q.f1707a, abstractC0340a);
            } else {
                C0376l1 c0376l1 = AbstractC0355e1.f1631b;
                C0386p c0386p = AbstractC0389q.f1708b;
                if (c0386p == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                interfaceC0352d1M1198w = new C0402u0(c0376l1, c0386p, abstractC0340a);
            }
        } else if (AbstractC0341a0.class.isAssignableFrom(cls)) {
            C0386p c0386p2 = null;
            C0405v0 c0405v0 = AbstractC0408w0.f1751b;
            C0363h0 c0363h0 = AbstractC0366i0.f1669b;
            C0376l1 c0376l2 = AbstractC0355e1.f1632c;
            if (AbstractC0369j0.f1673a[c0349c1Mo1106a.m904a().ordinal()] != 1) {
                c0386p2 = AbstractC0389q.f1707a;
            }
            C0386p c0386p3 = c0386p2;
            C0387p0 c0387p0 = AbstractC0390q0.f1710b;
            if (!(c0349c1Mo1106a instanceof C0349c1)) {
                int[] iArr = C0399t0.f1728n;
                c0349c1Mo1106a.getClass();
                throw new ClassCastException();
            }
            interfaceC0352d1M1198w = C0399t0.m1198w(c0349c1Mo1106a, c0405v0, c0363h0, c0376l2, c0386p3, c0387p0);
        } else {
            C0386p c0386p4 = null;
            C0405v0 c0405v1 = AbstractC0408w0.f1750a;
            C0363h0 c0363h1 = AbstractC0366i0.f1668a;
            C0376l1 c0376l3 = AbstractC0355e1.f1631b;
            if (AbstractC0369j0.f1673a[c0349c1Mo1106a.m904a().ordinal()] != 1 && (c0386p4 = AbstractC0389q.f1708b) == null) {
                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
            }
            C0386p c0386p5 = c0386p4;
            C0387p0 c0387p1 = AbstractC0390q0.f1709a;
            if (!(c0349c1Mo1106a instanceof C0349c1)) {
                int[] iArr2 = C0399t0.f1728n;
                c0349c1Mo1106a.getClass();
                throw new ClassCastException();
            }
            interfaceC0352d1M1198w = C0399t0.m1198w(c0349c1Mo1106a, c0405v1, c0363h1, c0376l3, c0386p5, c0387p1);
        }
        InterfaceC0352d1 interfaceC0352d2 = (InterfaceC0352d1) concurrentHashMap.putIfAbsent(cls, interfaceC0352d1M1198w);
        return interfaceC0352d2 != null ? interfaceC0352d2 : interfaceC0352d1M1198w;
    }
}
