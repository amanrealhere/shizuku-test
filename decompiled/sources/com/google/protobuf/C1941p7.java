package com.google.protobuf;

import java.util.List;

/* JADX INFO: renamed from: com.google.protobuf.p7 */
/* JADX INFO: loaded from: classes.dex */
public final class C1941p7 implements InterfaceC1917n7 {
    @Override // com.google.protobuf.InterfaceC1917n7
    /* JADX INFO: renamed from: a */
    public final List mo4352a(long j11, Object obj) {
        InterfaceC2036x6 interfaceC2036x6 = (InterfaceC2036x6) AbstractC1896la.f7806c.m4235k(j11, obj);
        if (((AbstractC1825g) interfaceC2036x6).f7586a) {
            return interfaceC2036x6;
        }
        int size = interfaceC2036x6.size();
        InterfaceC2036x6 interfaceC2036x6Mo4280c = interfaceC2036x6.mo4280c(size == 0 ? 10 : size * 2);
        AbstractC1896la.m4300p(j11, obj, interfaceC2036x6Mo4280c);
        return interfaceC2036x6Mo4280c;
    }

    @Override // com.google.protobuf.InterfaceC1917n7
    /* JADX INFO: renamed from: b */
    public final void mo4353b(long j11, Object obj, Object obj2) {
        AbstractC1884ka abstractC1884ka = AbstractC1896la.f7806c;
        InterfaceC2036x6 interfaceC2036x6Mo4280c = (InterfaceC2036x6) abstractC1884ka.m4235k(j11, obj);
        InterfaceC2036x6 interfaceC2036x6 = (InterfaceC2036x6) abstractC1884ka.m4235k(j11, obj2);
        int size = interfaceC2036x6Mo4280c.size();
        int size2 = interfaceC2036x6.size();
        if (size > 0 && size2 > 0) {
            if (!((AbstractC1825g) interfaceC2036x6Mo4280c).f7586a) {
                interfaceC2036x6Mo4280c = interfaceC2036x6Mo4280c.mo4280c(size2 + size);
            }
            interfaceC2036x6Mo4280c.addAll(interfaceC2036x6);
        }
        if (size > 0) {
            interfaceC2036x6 = interfaceC2036x6Mo4280c;
        }
        AbstractC1896la.m4300p(j11, obj, interfaceC2036x6);
    }

    @Override // com.google.protobuf.InterfaceC1917n7
    /* JADX INFO: renamed from: c */
    public final void mo4354c(long j11, Object obj) {
        ((AbstractC1825g) ((InterfaceC2036x6) AbstractC1896la.f7806c.m4235k(j11, obj))).m4039f();
    }
}
