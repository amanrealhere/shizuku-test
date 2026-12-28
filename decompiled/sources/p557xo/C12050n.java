package p557xo;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p257k3.AbstractC6317a;
import p591yo.C12819c;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: xo.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C12050n {

    /* JADX INFO: renamed from: a */
    public final String f45889a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f45890b;

    /* JADX INFO: renamed from: c */
    public final C12819c f45891c;

    /* JADX INFO: renamed from: d */
    public final Integer f45892d;

    /* JADX INFO: renamed from: e */
    public final Double f45893e;

    /* JADX INFO: renamed from: f */
    public final Map f45894f;

    /* JADX INFO: renamed from: g */
    public final List f45895g;

    public C12050n(String str, ArrayList arrayList, C12819c c12819c, Integer num, Double d11, Map map, List list) {
        this.f45889a = str;
        this.f45890b = arrayList;
        this.f45891c = c12819c;
        this.f45892d = num;
        this.f45893e = d11;
        this.f45894f = map;
        this.f45895g = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12050n)) {
            return false;
        }
        C12050n c12050n = (C12050n) obj;
        return this.f45889a.equals(c12050n.f45889a) && this.f45890b.equals(c12050n.f45890b) && this.f45891c.equals(c12050n.f45891c) && this.f45892d.equals(c12050n.f45892d) && this.f45893e.equals(c12050n.f45893e) && this.f45894f.equals(c12050n.f45894f) && this.f45895g.equals(c12050n.f45895g);
    }

    public final int hashCode() {
        return AbstractC8471a.m17541b((this.f45894f.hashCode() + ((this.f45893e.hashCode() + ((this.f45892d.hashCode() + AbstractC6317a.m14159c((this.f45890b.hashCode() + (this.f45889a.hashCode() * 961)) * 31, 31, this.f45891c.f47406a)) * 31)) * 1742810335)) * 31, 923521, this.f45895g);
    }

    public final String toString() {
        return "ChatCompletionCreateParams(model=" + this.f45889a + ", pipeline=null, messages=" + this.f45890b + ", spacRequestMetadata=" + this.f45891c + ", maxTokens=" + this.f45892d + ", temperature=" + this.f45893e + ", topP=null, n=null, stop=null, presencePenalty=null, frequencyPenalty=null, user=null, additionalParameters=" + this.f45894f + ", tools=" + this.f45895g + ", toolChoice=null, parallelToolCalls=null, streamOptions=null, spacComputeOptions=null)";
    }
}
