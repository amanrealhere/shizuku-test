package mw;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: mw.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C7381i {

    /* JADX INFO: renamed from: a */
    public final EnumC7380h f30985a;

    /* JADX INFO: renamed from: b */
    public final boolean f30986b;

    public C7381i(EnumC7380h qualifier, boolean z9) {
        AbstractC6405j.m14278f(qualifier, "qualifier");
        this.f30985a = qualifier;
        this.f30986b = z9;
    }

    /* JADX INFO: renamed from: a */
    public static C7381i m15804a(C7381i c7381i, EnumC7380h qualifier, boolean z9, int i11) {
        if ((i11 & 1) != 0) {
            qualifier = c7381i.f30985a;
        }
        if ((i11 & 2) != 0) {
            z9 = c7381i.f30986b;
        }
        c7381i.getClass();
        AbstractC6405j.m14278f(qualifier, "qualifier");
        return new C7381i(qualifier, z9);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7381i)) {
            return false;
        }
        C7381i c7381i = (C7381i) obj;
        return this.f30985a == c7381i.f30985a && this.f30986b == c7381i.f30986b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f30986b) + (this.f30985a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("NullabilityQualifierWithMigrationStatus(qualifier=");
        sb2.append(this.f30985a);
        sb2.append(", isForWarningOnly=");
        return AbstractC2834b.m8497n(sb2, this.f30986b, ')');
    }
}
