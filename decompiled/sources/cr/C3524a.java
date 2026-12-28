package cr;

import kotlin.jvm.internal.AbstractC6405j;
import p557xo.C12046j;

/* JADX INFO: renamed from: cr.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C3524a {

    /* JADX INFO: renamed from: a */
    public final Object f19291a;

    /* JADX INFO: renamed from: b */
    public final Throwable f19292b;

    /* JADX INFO: renamed from: c */
    public final boolean f19293c;

    public C3524a(C12046j c12046j, Exception exc, int i11) {
        c12046j = (i11 & 1) != 0 ? null : c12046j;
        exc = (i11 & 2) != 0 ? null : exc;
        boolean z9 = (i11 & 4) == 0;
        this.f19291a = c12046j;
        this.f19292b = exc;
        this.f19293c = z9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3524a)) {
            return false;
        }
        C3524a c3524a = (C3524a) obj;
        return AbstractC6405j.m14274b(this.f19291a, c3524a.f19291a) && AbstractC6405j.m14274b(this.f19292b, c3524a.f19292b) && this.f19293c == c3524a.f19293c;
    }

    public final int hashCode() {
        Object obj = this.f19291a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Throwable th2 = this.f19292b;
        return Boolean.hashCode(this.f19293c) + ((iHashCode + (th2 != null ? th2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "Item(value=" + this.f19291a + ", error=" + this.f19292b + ", isEnd=" + this.f19293c + ")";
    }
}
