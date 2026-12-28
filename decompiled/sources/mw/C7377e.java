package mw;

import com.samsung.android.ocr.AbstractC2834b;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: mw.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C7377e {

    /* JADX INFO: renamed from: e */
    public static final C7377e f30979e = new C7377e(null, false);

    /* JADX INFO: renamed from: a */
    public final EnumC7380h f30980a;

    /* JADX INFO: renamed from: b */
    public final EnumC7378f f30981b;

    /* JADX INFO: renamed from: c */
    public final boolean f30982c;

    /* JADX INFO: renamed from: d */
    public final boolean f30983d;

    public C7377e(EnumC7380h enumC7380h, EnumC7378f enumC7378f, boolean z9, boolean z11) {
        this.f30980a = enumC7380h;
        this.f30981b = enumC7378f;
        this.f30982c = z9;
        this.f30983d = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7377e)) {
            return false;
        }
        C7377e c7377e = (C7377e) obj;
        return this.f30980a == c7377e.f30980a && this.f30981b == c7377e.f30981b && this.f30982c == c7377e.f30982c && this.f30983d == c7377e.f30983d;
    }

    public final int hashCode() {
        EnumC7380h enumC7380h = this.f30980a;
        int iHashCode = (enumC7380h == null ? 0 : enumC7380h.hashCode()) * 31;
        EnumC7378f enumC7378f = this.f30981b;
        return Boolean.hashCode(this.f30983d) + AbstractC0073a.m151c((iHashCode + (enumC7378f != null ? enumC7378f.hashCode() : 0)) * 31, 31, this.f30982c);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("JavaTypeQualifiers(nullability=");
        sb2.append(this.f30980a);
        sb2.append(", mutability=");
        sb2.append(this.f30981b);
        sb2.append(", definitelyNotNull=");
        sb2.append(this.f30982c);
        sb2.append(", isNullabilityQualifierForWarning=");
        return AbstractC2834b.m8497n(sb2, this.f30983d, ')');
    }

    public /* synthetic */ C7377e(EnumC7380h enumC7380h, boolean z9) {
        this(enumC7380h, null, z9, false);
    }
}
