package p557xo;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import p019ap.C0721a;
import p019ap.C0722b;

/* JADX INFO: renamed from: xo.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C12045i {

    /* JADX INFO: renamed from: a */
    public final Integer f45872a;

    /* JADX INFO: renamed from: b */
    public final Integer f45873b;

    /* JADX INFO: renamed from: c */
    public final Integer f45874c;

    /* JADX INFO: renamed from: d */
    public final C0722b f45875d;

    /* JADX INFO: renamed from: e */
    public final C0721a f45876e;

    /* JADX INFO: renamed from: f */
    public final Map f45877f;

    public C12045i(Integer num, Integer num2, Integer num3, C0722b c0722b, C0721a c0721a, LinkedHashMap linkedHashMap) {
        this.f45872a = num;
        this.f45873b = num2;
        this.f45874c = num3;
        this.f45875d = c0722b;
        this.f45876e = c0721a;
        this.f45877f = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12045i)) {
            return false;
        }
        C12045i c12045i = (C12045i) obj;
        return AbstractC6405j.m14274b(this.f45872a, c12045i.f45872a) && AbstractC6405j.m14274b(this.f45873b, c12045i.f45873b) && AbstractC6405j.m14274b(this.f45874c, c12045i.f45874c) && AbstractC6405j.m14274b(this.f45875d, c12045i.f45875d) && AbstractC6405j.m14274b(this.f45876e, c12045i.f45876e) && AbstractC6405j.m14274b(this.f45877f, c12045i.f45877f);
    }

    public final int hashCode() {
        Integer num = this.f45872a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.f45873b;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f45874c;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        C0722b c0722b = this.f45875d;
        int iHashCode4 = (iHashCode3 + (c0722b == null ? 0 : c0722b.hashCode())) * 31;
        C0721a c0721a = this.f45876e;
        int iHashCode5 = (iHashCode4 + (c0721a == null ? 0 : c0721a.hashCode())) * 31;
        Map map = this.f45877f;
        return iHashCode5 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "Usage(promptTokens=" + this.f45872a + ", completionTokens=" + this.f45873b + ", totalTokens=" + this.f45874c + ", promptTokensDetails=" + this.f45875d + ", completionTokensDetails=" + this.f45876e + ", extraFields=" + this.f45877f + ")";
    }
}
