package com.google.protobuf;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: com.google.protobuf.d8 */
/* JADX INFO: loaded from: classes.dex */
public final class C1798d8 implements InterfaceC1786c8 {
    @Override // com.google.protobuf.InterfaceC1786c8
    /* JADX INFO: renamed from: a */
    public final Object mo3964a(Object obj, Object obj2) {
        C1761a8 c1761a8 = (C1761a8) obj;
        C1761a8 c1761a9 = (C1761a8) obj2;
        if (!c1761a8.f7421a) {
            new C1761a8(c1761a8.f7425e, EnumC2061z7.MAP, C1774b8.m3940c(c1761a8.m3922c()));
        }
        c1761a8.m3923d().putAll(C1774b8.m3940c(c1761a9.m3922c()));
        return c1761a8;
    }

    @Override // com.google.protobuf.InterfaceC1786c8
    /* JADX INFO: renamed from: b */
    public final Object mo3965b(Object obj) {
        ((C1761a8) obj).f7421a = false;
        return obj;
    }

    @Override // com.google.protobuf.InterfaceC1786c8
    /* JADX INFO: renamed from: c */
    public final void mo3966c(Object obj) {
        throw AbstractC0073a.m154f(obj);
    }

    @Override // com.google.protobuf.InterfaceC1786c8
    /* JADX INFO: renamed from: d */
    public final Map mo3967d(Object obj) {
        return ((C1761a8) obj).m3923d();
    }

    @Override // com.google.protobuf.InterfaceC1786c8
    /* JADX INFO: renamed from: e */
    public final Object mo3968e(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
        return new C1761a8(new C2035x5(23), EnumC2061z7.MAP, new LinkedHashMap());
    }

    @Override // com.google.protobuf.InterfaceC1786c8
    /* JADX INFO: renamed from: f */
    public final void mo3969f(int i11, Object obj, Object obj2) {
        if (obj == null) {
            return;
        }
        Map mapM3922c = ((C1761a8) obj).m3922c();
        if (obj2 != null) {
            throw new ClassCastException();
        }
        if (mapM3922c.isEmpty()) {
            return;
        }
        Iterator it = mapM3922c.entrySet().iterator();
        if (it.hasNext()) {
            AbstractC1993u.m4644l(i11);
            throw null;
        }
    }

    @Override // com.google.protobuf.InterfaceC1786c8
    /* JADX INFO: renamed from: g */
    public final boolean mo3970g(Object obj) {
        return !((C1761a8) obj).f7421a;
    }

    @Override // com.google.protobuf.InterfaceC1786c8
    /* JADX INFO: renamed from: h */
    public final Map mo3971h(Object obj) {
        return ((C1761a8) obj).m3922c();
    }
}
