package p572y2;

import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: y2.k */
/* JADX INFO: loaded from: classes.dex */
public final class C12254k {

    /* JADX INFO: renamed from: a */
    public final EnumC12257n f46465a = EnumC12257n.Inherit;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C12254k) && this.f46465a == ((C12254k) obj).f46465a;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + AbstractC0073a.m151c((this.f46465a.hashCode() + AbstractC0073a.m151c(Boolean.hashCode(true) * 31, 31, true)) * 31, 31, true);
    }
}
