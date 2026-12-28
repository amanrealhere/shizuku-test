package com.google.protobuf;

import java.util.Iterator;
import java.util.Map;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: com.google.protobuf.e8 */
/* JADX INFO: loaded from: classes.dex */
public final class C1810e8 implements InterfaceC1786c8 {
    @Override // com.google.protobuf.InterfaceC1786c8
    /* JADX INFO: renamed from: a */
    public final Object mo3964a(Object obj, Object obj2) {
        C1774b8 c1774b8;
        C1774b8 c1774b9 = (C1774b8) obj;
        C1774b8 c1774b10 = (C1774b8) obj2;
        if (!c1774b10.isEmpty()) {
            if (!c1774b9.f7460a) {
                if (c1774b9.isEmpty()) {
                    c1774b8 = new C1774b8();
                } else {
                    c1774b8 = new C1774b8(c1774b9);
                    c1774b8.f7460a = true;
                }
                c1774b9 = c1774b8;
            }
            c1774b9.m3942d();
            if (!c1774b10.isEmpty()) {
                c1774b9.putAll(c1774b10);
            }
        }
        return c1774b9;
    }

    @Override // com.google.protobuf.InterfaceC1786c8
    /* JADX INFO: renamed from: b */
    public final Object mo3965b(Object obj) {
        ((C1774b8) obj).f7460a = false;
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
        return (C1774b8) obj;
    }

    @Override // com.google.protobuf.InterfaceC1786c8
    /* JADX INFO: renamed from: e */
    public final Object mo3968e(Object obj) {
        C1774b8 c1774b8 = C1774b8.f7459b;
        if (c1774b8.isEmpty()) {
            return new C1774b8();
        }
        C1774b8 c1774b9 = new C1774b8(c1774b8);
        c1774b9.f7460a = true;
        return c1774b9;
    }

    @Override // com.google.protobuf.InterfaceC1786c8
    /* JADX INFO: renamed from: f */
    public final void mo3969f(int i11, Object obj, Object obj2) {
        C1774b8 c1774b8 = (C1774b8) obj;
        if (obj2 != null) {
            throw new ClassCastException();
        }
        if (c1774b8.isEmpty()) {
            return;
        }
        Iterator it = c1774b8.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw null;
        }
    }

    @Override // com.google.protobuf.InterfaceC1786c8
    /* JADX INFO: renamed from: g */
    public final boolean mo3970g(Object obj) {
        return !((C1774b8) obj).f7460a;
    }

    @Override // com.google.protobuf.InterfaceC1786c8
    /* JADX INFO: renamed from: h */
    public final Map mo3971h(Object obj) {
        return (C1774b8) obj;
    }
}
