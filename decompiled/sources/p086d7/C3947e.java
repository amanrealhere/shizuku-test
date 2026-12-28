package p086d7;

import com.samsung.android.ocr.AbstractC2834b;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: d7.e */
/* JADX INFO: loaded from: classes.dex */
public final class C3947e {

    /* JADX INFO: renamed from: a */
    public final boolean f20556a;

    /* JADX INFO: renamed from: b */
    public final boolean f20557b;

    /* JADX INFO: renamed from: c */
    public final boolean f20558c;

    /* JADX INFO: renamed from: d */
    public final boolean f20559d;

    public C3947e(boolean z9, boolean z11, boolean z12, boolean z13) {
        this.f20556a = z9;
        this.f20557b = z11;
        this.f20558c = z12;
        this.f20559d = z13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3947e)) {
            return false;
        }
        C3947e c3947e = (C3947e) obj;
        return this.f20556a == c3947e.f20556a && this.f20557b == c3947e.f20557b && this.f20558c == c3947e.f20558c && this.f20559d == c3947e.f20559d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f20559d) + AbstractC0073a.m151c(AbstractC0073a.m151c(Boolean.hashCode(this.f20556a) * 31, 31, this.f20557b), 31, this.f20558c);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("NetworkState(isConnected=");
        sb2.append(this.f20556a);
        sb2.append(", isValidated=");
        sb2.append(this.f20557b);
        sb2.append(", isMetered=");
        sb2.append(this.f20558c);
        sb2.append(", isNotRoaming=");
        return AbstractC2834b.m8497n(sb2, this.f20559d, ')');
    }
}
