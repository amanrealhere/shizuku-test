package p388q7;

import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: q7.p */
/* JADX INFO: loaded from: classes.dex */
public final class C8538p extends AbstractC8527e {

    /* JADX INFO: renamed from: c */
    public final long f36120c;

    public C8538p(long j11) {
        super(EnumC8531i.TAG);
        this.f36120c = j11;
    }

    @Override // p388q7.AbstractC8527e
    public final boolean equals(Object obj) {
        if (obj instanceof C8538p) {
            C8538p c8538p = (C8538p) obj;
            if (super.equals(obj) && this.f36120c == c8538p.f36120c) {
                return true;
            }
        }
        return false;
    }

    @Override // p388q7.AbstractC8527e
    public final int hashCode() {
        return Long.valueOf(this.f36120c).hashCode() ^ super.hashCode();
    }

    public final String toString() {
        return AbstractC0073a.m157i(this.f36120c, ")", new StringBuilder("Tag("));
    }
}
