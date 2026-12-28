package aw;

import kotlin.jvm.internal.AbstractC6405j;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: aw.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0803a0 extends AbstractC0837m0 {

    /* JADX INFO: renamed from: a */
    public final String f3779a;

    /* JADX INFO: renamed from: b */
    public final String f3780b;

    public C0803a0(String enumClassName, String enumEntryName) {
        AbstractC6405j.m14278f(enumClassName, "enumClassName");
        AbstractC6405j.m14278f(enumEntryName, "enumEntryName");
        this.f3779a = enumClassName;
        this.f3780b = enumEntryName;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0803a0)) {
            return false;
        }
        C0803a0 c0803a0 = (C0803a0) obj;
        return AbstractC6405j.m14274b(this.f3779a, c0803a0.f3779a) && AbstractC6405j.m14274b(this.f3780b, c0803a0.f3780b);
    }

    public final int hashCode() {
        return this.f3780b.hashCode() + (this.f3779a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EnumValue(");
        sb2.append(this.f3779a);
        sb2.append('.');
        return AbstractC8471a.m17550k(sb2, this.f3780b, ')');
    }
}
