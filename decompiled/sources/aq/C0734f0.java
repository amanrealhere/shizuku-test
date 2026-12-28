package aq;

import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: aq.f0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0734f0 extends AbstractC0738h0 {

    /* JADX INFO: renamed from: a */
    public final String f3536a;

    /* JADX INFO: renamed from: b */
    public final String f3537b;

    /* JADX INFO: renamed from: c */
    public final String f3538c;

    /* JADX INFO: renamed from: d */
    public final boolean f3539d;

    /* JADX INFO: renamed from: e */
    public final Map f3540e;

    /* JADX INFO: renamed from: f */
    public final Map f3541f;

    public C0734f0(String str, String workloadType, String str2, boolean z9, Map input, Map inferenceParameters) {
        AbstractC6405j.m14278f(workloadType, "workloadType");
        AbstractC6405j.m14278f(input, "input");
        AbstractC6405j.m14278f(inferenceParameters, "inferenceParameters");
        this.f3536a = str;
        this.f3537b = workloadType;
        this.f3538c = str2;
        this.f3539d = z9;
        this.f3540e = input;
        this.f3541f = inferenceParameters;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0734f0)) {
            return false;
        }
        C0734f0 c0734f0 = (C0734f0) obj;
        return this.f3536a.equals(c0734f0.f3536a) && AbstractC6405j.m14274b(this.f3537b, c0734f0.f3537b) && AbstractC6405j.m14274b(this.f3538c, c0734f0.f3538c) && this.f3539d == c0734f0.f3539d && AbstractC6405j.m14274b(this.f3540e, c0734f0.f3540e) && AbstractC6405j.m14274b(this.f3541f, c0734f0.f3541f);
    }

    public final int hashCode() {
        int iM14159c = AbstractC6317a.m14159c(((this.f3536a.hashCode() * 31) - 555835775) * 31, 31, this.f3537b);
        String str = this.f3538c;
        return this.f3541f.hashCode() + ((this.f3540e.hashCode() + AbstractC0073a.m151c((iM14159c + (str == null ? 0 : str.hashCode())) * 31, 31, this.f3539d)) * 31);
    }

    public final String toString() {
        StringBuilder sbM17555p = AbstractC8471a.m17555p("RecordStarted(requestId=", this.f3536a, ", operation=chat.completions, workloadType=", this.f3537b, ", model=");
        sbM17555p.append(this.f3538c);
        sbM17555p.append(", stream=");
        sbM17555p.append(this.f3539d);
        sbM17555p.append(", input=");
        sbM17555p.append(this.f3540e);
        sbM17555p.append(", inferenceParameters=");
        sbM17555p.append(this.f3541f);
        sbM17555p.append(")");
        return sbM17555p.toString();
    }
}
