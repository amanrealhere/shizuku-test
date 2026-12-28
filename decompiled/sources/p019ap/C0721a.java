package p019ap;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: ap.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C0721a {

    /* JADX INFO: renamed from: a */
    public final Integer f3501a;

    /* JADX INFO: renamed from: b */
    public final Integer f3502b;

    /* JADX INFO: renamed from: c */
    public final Integer f3503c;

    /* JADX INFO: renamed from: d */
    public final Integer f3504d;

    /* JADX INFO: renamed from: e */
    public final Map f3505e;

    public C0721a(Integer num, Integer num2, Integer num3, Integer num4, LinkedHashMap linkedHashMap) {
        this.f3501a = num;
        this.f3502b = num2;
        this.f3503c = num3;
        this.f3504d = num4;
        this.f3505e = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0721a)) {
            return false;
        }
        C0721a c0721a = (C0721a) obj;
        return AbstractC6405j.m14274b(this.f3501a, c0721a.f3501a) && AbstractC6405j.m14274b(this.f3502b, c0721a.f3502b) && AbstractC6405j.m14274b(this.f3503c, c0721a.f3503c) && AbstractC6405j.m14274b(this.f3504d, c0721a.f3504d) && AbstractC6405j.m14274b(this.f3505e, c0721a.f3505e);
    }

    public final int hashCode() {
        Integer num = this.f3501a;
        int iIntValue = (num != null ? num.intValue() : 0) * 31;
        Integer num2 = this.f3502b;
        int iIntValue2 = (iIntValue + (num2 != null ? num2.intValue() : 0)) * 31;
        Integer num3 = this.f3503c;
        int iIntValue3 = (iIntValue2 + (num3 != null ? num3.intValue() : 0)) * 31;
        Integer num4 = this.f3504d;
        int iIntValue4 = (iIntValue3 + (num4 != null ? num4.intValue() : 0)) * 31;
        Map map = this.f3505e;
        return iIntValue4 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "CompletionTokensDetails(reasoningTokens=" + this.f3501a + ", audioTokens=" + this.f3502b + ", acceptedPredictionTokens=" + this.f3503c + ", rejectedPredictionTokens=" + this.f3504d + ", extraFields=" + this.f3505e + ")";
    }
}
