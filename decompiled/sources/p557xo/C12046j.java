package p557xo;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: xo.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C12046j {

    /* JADX INFO: renamed from: a */
    public final String f45878a;

    /* JADX INFO: renamed from: b */
    public final String f45879b;

    /* JADX INFO: renamed from: c */
    public final Long f45880c;

    /* JADX INFO: renamed from: d */
    public final String f45881d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f45882e;

    /* JADX INFO: renamed from: f */
    public final C12045i f45883f;

    /* JADX INFO: renamed from: g */
    public final String f45884g;

    /* JADX INFO: renamed from: h */
    public final C12042f f45885h;

    /* JADX INFO: renamed from: i */
    public final Map f45886i;

    public C12046j(String str, String str2, Long l11, String str3, ArrayList arrayList, C12045i c12045i, String str4, C12042f c12042f, LinkedHashMap linkedHashMap) {
        this.f45878a = str;
        this.f45879b = str2;
        this.f45880c = l11;
        this.f45881d = str3;
        this.f45882e = arrayList;
        this.f45883f = c12045i;
        this.f45884g = str4;
        this.f45885h = c12042f;
        this.f45886i = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12046j)) {
            return false;
        }
        C12046j c12046j = (C12046j) obj;
        return this.f45878a.equals(c12046j.f45878a) && this.f45879b.equals(c12046j.f45879b) && AbstractC6405j.m14274b(this.f45880c, c12046j.f45880c) && this.f45881d.equals(c12046j.f45881d) && this.f45882e.equals(c12046j.f45882e) && AbstractC6405j.m14274b(this.f45883f, c12046j.f45883f) && AbstractC6405j.m14274b(this.f45884g, c12046j.f45884g) && AbstractC6405j.m14274b(this.f45885h, c12046j.f45885h) && AbstractC6405j.m14274b(this.f45886i, c12046j.f45886i);
    }

    public final int hashCode() {
        int iM14159c = AbstractC6317a.m14159c(this.f45878a.hashCode() * 31, 31, this.f45879b);
        Long l11 = this.f45880c;
        int iHashCode = (this.f45882e.hashCode() + AbstractC6317a.m14159c((iM14159c + (l11 == null ? 0 : l11.hashCode())) * 31, 31, this.f45881d)) * 31;
        C12045i c12045i = this.f45883f;
        int iHashCode2 = (iHashCode + (c12045i == null ? 0 : c12045i.hashCode())) * 31;
        String str = this.f45884g;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        C12042f c12042f = this.f45885h;
        int iHashCode4 = (iHashCode3 + (c12042f == null ? 0 : c12042f.hashCode())) * 31;
        Map map = this.f45886i;
        return iHashCode4 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM17555p = AbstractC8471a.m17555p("ChatCompletionChunk(id=", this.f45878a, ", object=", this.f45879b, ", created=");
        sbM17555p.append(this.f45880c);
        sbM17555p.append(", model=");
        sbM17555p.append(this.f45881d);
        sbM17555p.append(", choices=");
        sbM17555p.append(this.f45882e);
        sbM17555p.append(", usage=");
        sbM17555p.append(this.f45883f);
        sbM17555p.append(", systemFingerprint=");
        sbM17555p.append(this.f45884g);
        sbM17555p.append(", metadata=");
        sbM17555p.append(this.f45885h);
        sbM17555p.append(", extraFields=");
        sbM17555p.append(this.f45886i);
        sbM17555p.append(")");
        return sbM17555p.toString();
    }
}
