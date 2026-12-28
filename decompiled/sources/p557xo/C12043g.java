package p557xo;

import com.sec.spac.shaded.google.protobuf.InterfaceC3471l0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: xo.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C12043g {

    /* JADX INFO: renamed from: a */
    public final String f45863a;

    /* JADX INFO: renamed from: b */
    public final double f45864b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC3471l0 f45865c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f45866d;

    /* JADX INFO: renamed from: e */
    public final Map f45867e;

    public C12043g(String str, double d11, InterfaceC3471l0 interfaceC3471l0, ArrayList arrayList, LinkedHashMap linkedHashMap) {
        this.f45863a = str;
        this.f45864b = d11;
        this.f45865c = interfaceC3471l0;
        this.f45866d = arrayList;
        this.f45867e = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12043g)) {
            return false;
        }
        C12043g c12043g = (C12043g) obj;
        return this.f45863a.equals(c12043g.f45863a) && Double.compare(this.f45864b, c12043g.f45864b) == 0 && this.f45865c.equals(c12043g.f45865c) && this.f45866d.equals(c12043g.f45866d) && AbstractC6405j.m14274b(this.f45867e, c12043g.f45867e);
    }

    public final int hashCode() {
        int iHashCode = (this.f45866d.hashCode() + ((this.f45865c.hashCode() + ((Double.hashCode(this.f45864b) + (this.f45863a.hashCode() * 31)) * 31)) * 31)) * 31;
        Map map = this.f45867e;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        return "TokenLogprob(token=" + this.f45863a + ", logprob=" + this.f45864b + ", bytes=" + this.f45865c + ", topLogprobs=" + this.f45866d + ", extraFields=" + this.f45867e + ")";
    }
}
