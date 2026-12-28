package aq;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: aq.g0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0736g0 extends AbstractC0738h0 {

    /* JADX INFO: renamed from: a */
    public final String f3547a;

    public C0736g0(String requestId) {
        AbstractC6405j.m14278f(requestId, "requestId");
        this.f3547a = requestId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0736g0) && AbstractC6405j.m14274b(this.f3547a, ((C0736g0) obj).f3547a);
    }

    public final int hashCode() {
        return this.f3547a.hashCode();
    }

    public final String toString() {
        return AbstractC2834b.m8493j("RecordSucceeded(requestId=", this.f3547a, ")");
    }
}
