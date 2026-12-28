package p557xo;

import com.sec.spac.shaded.google.protobuf.InterfaceC3471l0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: xo.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C12044h {

    /* JADX INFO: renamed from: a */
    public final String f45868a;

    /* JADX INFO: renamed from: b */
    public final double f45869b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC3471l0 f45870c;

    /* JADX INFO: renamed from: d */
    public final Map f45871d;

    public C12044h(String str, double d11, InterfaceC3471l0 interfaceC3471l0, LinkedHashMap linkedHashMap) {
        this.f45868a = str;
        this.f45869b = d11;
        this.f45870c = interfaceC3471l0;
        this.f45871d = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12044h)) {
            return false;
        }
        C12044h c12044h = (C12044h) obj;
        return this.f45868a.equals(c12044h.f45868a) && Double.compare(this.f45869b, c12044h.f45869b) == 0 && this.f45870c.equals(c12044h.f45870c) && AbstractC6405j.m14274b(this.f45871d, c12044h.f45871d);
    }

    public final int hashCode() {
        int iHashCode = (this.f45870c.hashCode() + ((Double.hashCode(this.f45869b) + (this.f45868a.hashCode() * 31)) * 31)) * 31;
        Map map = this.f45871d;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        return "TopLogprob(token=" + this.f45868a + ", logprob=" + this.f45869b + ", bytes=" + this.f45870c + ", extraFields=" + this.f45871d + ")";
    }
}
