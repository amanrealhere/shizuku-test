package p311n0;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: n0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C7433e {

    /* JADX INFO: renamed from: a */
    public final String f31099a;

    /* JADX INFO: renamed from: b */
    public String f31100b;

    /* JADX INFO: renamed from: c */
    public boolean f31101c = false;

    /* JADX INFO: renamed from: d */
    public C7432d f31102d = null;

    public C7433e(String str, String str2) {
        this.f31099a = str;
        this.f31100b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7433e)) {
            return false;
        }
        C7433e c7433e = (C7433e) obj;
        return AbstractC6405j.m14274b(this.f31099a, c7433e.f31099a) && AbstractC6405j.m14274b(this.f31100b, c7433e.f31100b) && this.f31101c == c7433e.f31101c && AbstractC6405j.m14274b(this.f31102d, c7433e.f31102d);
    }

    public final int hashCode() {
        int iM151c = AbstractC0073a.m151c(AbstractC6317a.m14159c(this.f31099a.hashCode() * 31, 31, this.f31100b), 31, this.f31101c);
        C7432d c7432d = this.f31102d;
        return iM151c + (c7432d == null ? 0 : c7432d.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TextSubstitution(layoutCache=");
        sb2.append(this.f31102d);
        sb2.append(", isShowingSubstitution=");
        return AbstractC2834b.m8497n(sb2, this.f31101c, ')');
    }
}
