package p557xo;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: xo.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C12037a {

    /* JADX INFO: renamed from: a */
    public final int f45840a;

    /* JADX INFO: renamed from: b */
    public final C12041e f45841b;

    /* JADX INFO: renamed from: c */
    public final String f45842c;

    /* JADX INFO: renamed from: d */
    public final C12038b f45843d;

    /* JADX INFO: renamed from: e */
    public final Map f45844e;

    public C12037a(int i11, C12041e c12041e, String str, C12038b c12038b, LinkedHashMap linkedHashMap) {
        this.f45840a = i11;
        this.f45841b = c12041e;
        this.f45842c = str;
        this.f45843d = c12038b;
        this.f45844e = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12037a)) {
            return false;
        }
        C12037a c12037a = (C12037a) obj;
        return this.f45840a == c12037a.f45840a && AbstractC6405j.m14274b(this.f45841b, c12037a.f45841b) && AbstractC6405j.m14274b(this.f45842c, c12037a.f45842c) && AbstractC6405j.m14274b(this.f45843d, c12037a.f45843d) && AbstractC6405j.m14274b(this.f45844e, c12037a.f45844e);
    }

    public final int hashCode() {
        int iHashCode = (this.f45841b.hashCode() + (Integer.hashCode(this.f45840a) * 31)) * 31;
        String str = this.f45842c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        C12038b c12038b = this.f45843d;
        int iHashCode3 = (iHashCode2 + (c12038b == null ? 0 : c12038b.hashCode())) * 31;
        Map map = this.f45844e;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "Choice(index=" + this.f45840a + ", delta=" + this.f45841b + ", finishReason=" + this.f45842c + ", logprobs=" + this.f45843d + ", extraFields=" + this.f45844e + ")";
    }
}
