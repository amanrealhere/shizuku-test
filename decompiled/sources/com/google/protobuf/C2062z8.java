package com.google.protobuf;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.google.protobuf.z8 */
/* JADX INFO: loaded from: classes.dex */
public final class C2062z8 {

    /* JADX INFO: renamed from: c */
    public static final C2062z8 f8351c = new C2062z8();

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f8353b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final C2001u7 f8352a = new C2001u7(0);

    /* JADX INFO: renamed from: a */
    public final InterfaceC1835g9 m4781a(Class cls) {
        InterfaceC1835g9 interfaceC1835g9M4506A;
        Class cls2;
        AbstractC2048y6.m4760a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.f8353b;
        InterfaceC1835g9 interfaceC1835g9 = (InterfaceC1835g9) concurrentHashMap.get(cls);
        if (interfaceC1835g9 != null) {
            return interfaceC1835g9;
        }
        C2001u7 c2001u7 = this.f8352a;
        c2001u7.getClass();
        Class cls3 = AbstractC1847h9.f7619a;
        if (!AbstractC1940p6.class.isAssignableFrom(cls) && (cls2 = AbstractC1847h9.f7619a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
        InterfaceC1834g8 interfaceC1834g8Mo4076a = ((C1989t7) c2001u7.f8139b).mo4076a(cls);
        if (interfaceC1834g8Mo4076a.mo3943a()) {
            if (AbstractC1940p6.class.isAssignableFrom(cls)) {
                interfaceC1835g9M4506A = new C1966r8(AbstractC1847h9.f7621c, AbstractC1855i5.f7652a, interfaceC1834g8Mo4076a.mo3944b());
            } else {
                AbstractC2027w9 abstractC2027w9 = AbstractC1847h9.f7620b;
                AbstractC1807e5 abstractC1807e5 = AbstractC1855i5.f7653b;
                if (abstractC1807e5 == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                interfaceC1835g9M4506A = new C1966r8(abstractC2027w9, abstractC1807e5, interfaceC1834g8Mo4076a.mo3944b());
            }
        } else if (AbstractC1940p6.class.isAssignableFrom(cls)) {
            C2002u8 c2002u8 = AbstractC2014v8.f8178b;
            C1843h5 c1843h5 = null;
            C1941p7 c1941p7 = AbstractC1953q7.f8001b;
            C1800da c1800da = AbstractC1847h9.f7621c;
            if (AbstractC1977s7.f8083a[interfaceC1834g8Mo4076a.mo3945c().ordinal()] != 1) {
                c1843h5 = AbstractC1855i5.f7652a;
            }
            interfaceC1835g9M4506A = C1954q8.m4506A(interfaceC1834g8Mo4076a, c2002u8, c1941p7, c1800da, c1843h5, AbstractC1822f8.f7583b);
        } else {
            AbstractC1807e5 abstractC1807e6 = null;
            InterfaceC1978s8 interfaceC1978s8 = AbstractC2014v8.f8177a;
            InterfaceC1917n7 interfaceC1917n7 = AbstractC1953q7.f8000a;
            AbstractC2027w9 abstractC2027w10 = AbstractC1847h9.f7620b;
            if (AbstractC1977s7.f8083a[interfaceC1834g8Mo4076a.mo3945c().ordinal()] != 1 && (abstractC1807e6 = AbstractC1855i5.f7653b) == null) {
                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
            }
            interfaceC1835g9M4506A = C1954q8.m4506A(interfaceC1834g8Mo4076a, interfaceC1978s8, interfaceC1917n7, abstractC2027w10, abstractC1807e6, AbstractC1822f8.f7582a);
        }
        InterfaceC1835g9 interfaceC1835g10 = (InterfaceC1835g9) concurrentHashMap.putIfAbsent(cls, interfaceC1835g9M4506A);
        return interfaceC1835g10 != null ? interfaceC1835g10 : interfaceC1835g9M4506A;
    }
}
