package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.google.protobuf.a8 */
/* JADX INFO: loaded from: classes.dex */
public final class C1761a8 {

    /* JADX INFO: renamed from: b */
    public volatile EnumC2061z7 f7422b;

    /* JADX INFO: renamed from: c */
    public C2049y7 f7423c;

    /* JADX INFO: renamed from: e */
    public final C2035x5 f7425e;

    /* JADX INFO: renamed from: a */
    public volatile boolean f7421a = true;

    /* JADX INFO: renamed from: d */
    public ArrayList f7424d = null;

    public C1761a8(C2035x5 c2035x5, EnumC2061z7 enumC2061z7, LinkedHashMap linkedHashMap) {
        this.f7425e = c2035x5;
        this.f7422b = enumC2061z7;
        this.f7423c = new C2049y7(this, linkedHashMap);
    }

    /* JADX INFO: renamed from: a */
    public final C2049y7 m3920a(ArrayList arrayList) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            return new C2049y7(this, linkedHashMap);
        }
        ((AbstractC1777c) it.next()).getClass();
        throw new ClassCastException();
    }

    /* JADX INFO: renamed from: b */
    public final void m3921b() {
        if (!this.f7421a) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: c */
    public final Map m3922c() {
        EnumC2061z7 enumC2061z7 = this.f7422b;
        EnumC2061z7 enumC2061z8 = EnumC2061z7.LIST;
        if (enumC2061z7 == enumC2061z8) {
            synchronized (this) {
                try {
                    if (this.f7422b == enumC2061z8) {
                        this.f7423c = m3920a(this.f7424d);
                        this.f7422b = EnumC2061z7.BOTH;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return Collections.unmodifiableMap(this.f7423c);
    }

    /* JADX INFO: renamed from: d */
    public final C2049y7 m3923d() {
        EnumC2061z7 enumC2061z7 = this.f7422b;
        EnumC2061z7 enumC2061z8 = EnumC2061z7.MAP;
        if (enumC2061z7 != enumC2061z8) {
            if (this.f7422b == EnumC2061z7.LIST) {
                this.f7423c = m3920a(this.f7424d);
            }
            this.f7424d = null;
            this.f7422b = enumC2061z8;
        }
        return this.f7423c;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1761a8) {
            return C1774b8.m3941e(m3922c(), ((C1761a8) obj).m3922c());
        }
        return false;
    }

    public final int hashCode() {
        return C1774b8.m3938a(m3922c());
    }
}
