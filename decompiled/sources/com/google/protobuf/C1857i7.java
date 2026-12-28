package com.google.protobuf;

import java.util.Map;

/* JADX INFO: renamed from: com.google.protobuf.i7 */
/* JADX INFO: loaded from: classes.dex */
public final class C1857i7 implements Map.Entry {

    /* JADX INFO: renamed from: a */
    public Map.Entry f7659a;

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f7659a.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        C1881k7 c1881k7 = (C1881k7) this.f7659a.getValue();
        if (c1881k7 == null) {
            return null;
        }
        return c1881k7.m4228a();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (!(obj instanceof InterfaceC1870j8)) {
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }
        C1881k7 c1881k7 = (C1881k7) this.f7659a.getValue();
        InterfaceC1870j8 interfaceC1870j8 = c1881k7.f7743c;
        c1881k7.f7741a = null;
        c1881k7.f7744d = null;
        c1881k7.f7743c = (InterfaceC1870j8) obj;
        return interfaceC1870j8;
    }
}
