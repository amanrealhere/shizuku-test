package p484uq;

import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: uq.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C10396b {

    /* JADX INFO: renamed from: a */
    public final String f41627a;

    /* JADX INFO: renamed from: b */
    public final String f41628b;

    /* JADX INFO: renamed from: c */
    public final String f41629c;

    /* JADX INFO: renamed from: d */
    public final String f41630d;

    public C10396b(String str, String str2, String str3, String str4) {
        this.f41627a = str;
        this.f41628b = str2;
        this.f41629c = str3;
        this.f41630d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10396b)) {
            return false;
        }
        C10396b c10396b = (C10396b) obj;
        return AbstractC6405j.m14274b(this.f41627a, c10396b.f41627a) && AbstractC6405j.m14274b(this.f41628b, c10396b.f41628b) && AbstractC6405j.m14274b(this.f41629c, c10396b.f41629c) && AbstractC6405j.m14274b(this.f41630d, c10396b.f41630d);
    }

    public final int hashCode() {
        return this.f41630d.hashCode() + AbstractC6317a.m14159c(AbstractC6317a.m14159c(this.f41627a.hashCode() * 31, 31, this.f41628b), 31, this.f41629c);
    }

    public final String toString() {
        return AbstractC0073a.m168t(AbstractC8471a.m17555p("LogPayloadDetails(payloadHash=", this.f41627a, ", publicKeyRawBytes=", this.f41628b, ", signatureContent="), this.f41629c, ", payloadType=", this.f41630d, ")");
    }
}
