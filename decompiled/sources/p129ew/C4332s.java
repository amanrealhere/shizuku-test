package p129ew;

import kotlin.jvm.internal.AbstractC6405j;
import lu.C6859h;

/* JADX INFO: renamed from: ew.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C4332s {

    /* JADX INFO: renamed from: d */
    public static final C4332s f21631d = new C4332s(EnumC4310b0.STRICT, 6);

    /* JADX INFO: renamed from: a */
    public final EnumC4310b0 f21632a;

    /* JADX INFO: renamed from: b */
    public final C6859h f21633b;

    /* JADX INFO: renamed from: c */
    public final EnumC4310b0 f21634c;

    public C4332s(EnumC4310b0 reportLevelBefore, C6859h c6859h, EnumC4310b0 reportLevelAfter) {
        AbstractC6405j.m14278f(reportLevelBefore, "reportLevelBefore");
        AbstractC6405j.m14278f(reportLevelAfter, "reportLevelAfter");
        this.f21632a = reportLevelBefore;
        this.f21633b = c6859h;
        this.f21634c = reportLevelAfter;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4332s)) {
            return false;
        }
        C4332s c4332s = (C4332s) obj;
        return this.f21632a == c4332s.f21632a && AbstractC6405j.m14274b(this.f21633b, c4332s.f21633b) && this.f21634c == c4332s.f21634c;
    }

    public final int hashCode() {
        int iHashCode = this.f21632a.hashCode() * 31;
        C6859h c6859h = this.f21633b;
        return this.f21634c.hashCode() + ((iHashCode + (c6859h == null ? 0 : c6859h.f29829d)) * 31);
    }

    public final String toString() {
        return "JavaNullabilityAnnotationsStatus(reportLevelBefore=" + this.f21632a + ", sinceVersion=" + this.f21633b + ", reportLevelAfter=" + this.f21634c + ')';
    }

    public C4332s(EnumC4310b0 enumC4310b0, int i11) {
        this(enumC4310b0, (i11 & 2) != 0 ? new C6859h(1, 0, 0) : null, enumC4310b0);
    }
}
