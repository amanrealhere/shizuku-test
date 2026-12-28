package p557xo;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: xo.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C12038b {

    /* JADX INFO: renamed from: a */
    public final ArrayList f45845a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f45846b;

    /* JADX INFO: renamed from: c */
    public final Map f45847c;

    public C12038b(ArrayList arrayList, ArrayList arrayList2, LinkedHashMap linkedHashMap) {
        this.f45845a = arrayList;
        this.f45846b = arrayList2;
        this.f45847c = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12038b)) {
            return false;
        }
        C12038b c12038b = (C12038b) obj;
        return this.f45845a.equals(c12038b.f45845a) && this.f45846b.equals(c12038b.f45846b) && AbstractC6405j.m14274b(this.f45847c, c12038b.f45847c);
    }

    public final int hashCode() {
        int iHashCode = (this.f45846b.hashCode() + (this.f45845a.hashCode() * 31)) * 31;
        Map map = this.f45847c;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        return "ChoiceLogprobs(content=" + this.f45845a + ", refusal=" + this.f45846b + ", extraFields=" + this.f45847c + ")";
    }
}
