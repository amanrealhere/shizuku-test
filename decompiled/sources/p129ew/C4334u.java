package p129ew;

import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7340w;
import p086d7.C3950h;
import p522w9.AbstractC11248pe;

/* JADX INFO: renamed from: ew.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C4334u {

    /* JADX INFO: renamed from: a */
    public final EnumC4310b0 f21636a;

    /* JADX INFO: renamed from: b */
    public final EnumC4310b0 f21637b;

    /* JADX INFO: renamed from: c */
    public final Map f21638c = C7340w.f30922a;

    /* JADX INFO: renamed from: d */
    public final boolean f21639d;

    public C4334u(EnumC4310b0 enumC4310b0, EnumC4310b0 enumC4310b1) {
        this.f21636a = enumC4310b0;
        this.f21637b = enumC4310b1;
        AbstractC11248pe.m20529b(new C3950h(1, this));
        EnumC4310b0 enumC4310b2 = EnumC4310b0.IGNORE;
        this.f21639d = enumC4310b0 == enumC4310b2 && enumC4310b1 == enumC4310b2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4334u)) {
            return false;
        }
        C4334u c4334u = (C4334u) obj;
        return this.f21636a == c4334u.f21636a && this.f21637b == c4334u.f21637b && AbstractC6405j.m14274b(this.f21638c, c4334u.f21638c);
    }

    public final int hashCode() {
        int iHashCode = this.f21636a.hashCode() * 31;
        EnumC4310b0 enumC4310b0 = this.f21637b;
        return this.f21638c.hashCode() + ((iHashCode + (enumC4310b0 == null ? 0 : enumC4310b0.hashCode())) * 31);
    }

    public final String toString() {
        return "Jsr305Settings(globalLevel=" + this.f21636a + ", migrationLevel=" + this.f21637b + ", userDefinedLevelForSpecificAnnotation=" + this.f21638c + ')';
    }
}
