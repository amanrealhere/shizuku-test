package p513vy;

import java.util.ArrayList;
import java.util.Set;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p522w9.AbstractC10952a2;

/* JADX INFO: renamed from: vy.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C10863g {

    /* JADX INFO: renamed from: c */
    public static final C10863g f43253c = new C10863g(AbstractC7332o.m15711A0(new ArrayList()), null);

    /* JADX INFO: renamed from: a */
    public final Set f43254a;

    /* JADX INFO: renamed from: b */
    public final AbstractC10952a2 f43255b;

    public C10863g(Set set, AbstractC10952a2 abstractC10952a2) {
        this.f43254a = set;
        this.f43255b = abstractC10952a2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C10863g)) {
            return false;
        }
        C10863g c10863g = (C10863g) obj;
        return AbstractC6405j.m14274b(c10863g.f43254a, this.f43254a) && AbstractC6405j.m14274b(c10863g.f43255b, this.f43255b);
    }

    public final int hashCode() {
        int iHashCode = (this.f43254a.hashCode() + 1517) * 41;
        AbstractC10952a2 abstractC10952a2 = this.f43255b;
        return iHashCode + (abstractC10952a2 != null ? abstractC10952a2.hashCode() : 0);
    }
}
