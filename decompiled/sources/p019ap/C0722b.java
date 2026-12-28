package p019ap;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: ap.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C0722b {

    /* JADX INFO: renamed from: a */
    public final Integer f3506a;

    /* JADX INFO: renamed from: b */
    public final Integer f3507b;

    /* JADX INFO: renamed from: c */
    public final Map f3508c;

    public C0722b(Integer num, Integer num2, LinkedHashMap linkedHashMap) {
        this.f3506a = num;
        this.f3507b = num2;
        this.f3508c = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0722b)) {
            return false;
        }
        C0722b c0722b = (C0722b) obj;
        return AbstractC6405j.m14274b(this.f3506a, c0722b.f3506a) && AbstractC6405j.m14274b(this.f3507b, c0722b.f3507b) && AbstractC6405j.m14274b(this.f3508c, c0722b.f3508c);
    }

    public final int hashCode() {
        Integer num = this.f3506a;
        int iIntValue = (num != null ? num.intValue() : 0) * 31;
        Integer num2 = this.f3507b;
        int iIntValue2 = (iIntValue + (num2 != null ? num2.intValue() : 0)) * 31;
        Map map = this.f3508c;
        return iIntValue2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "PromptTokensDetails(cachedTokens=" + this.f3506a + ", audioTokens=" + this.f3507b + ", extraFields=" + this.f3508c + ")";
    }
}
