package p187h7;

import com.samsung.android.ocr.AbstractC2834b;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p606z6.C13032e;
import p606z6.C13038h;
import p606z6.EnumC13024a;
import p606z6.EnumC13047l0;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: h7.q */
/* JADX INFO: loaded from: classes.dex */
public final class C5348q {

    /* JADX INFO: renamed from: a */
    public final String f24751a;

    /* JADX INFO: renamed from: b */
    public final EnumC13047l0 f24752b;

    /* JADX INFO: renamed from: c */
    public final C13038h f24753c;

    /* JADX INFO: renamed from: d */
    public final long f24754d;

    /* JADX INFO: renamed from: e */
    public final long f24755e;

    /* JADX INFO: renamed from: f */
    public final long f24756f;

    /* JADX INFO: renamed from: g */
    public final C13032e f24757g;

    /* JADX INFO: renamed from: h */
    public final int f24758h;

    /* JADX INFO: renamed from: i */
    public final EnumC13024a f24759i;

    /* JADX INFO: renamed from: j */
    public final long f24760j;

    /* JADX INFO: renamed from: k */
    public final long f24761k;

    /* JADX INFO: renamed from: l */
    public final int f24762l;

    /* JADX INFO: renamed from: m */
    public final int f24763m;

    /* JADX INFO: renamed from: n */
    public final long f24764n;

    /* JADX INFO: renamed from: o */
    public final int f24765o;

    /* JADX INFO: renamed from: p */
    public final List f24766p;

    /* JADX INFO: renamed from: q */
    public final List f24767q;

    public C5348q(String id2, EnumC13047l0 state, C13038h output, long j11, long j12, long j13, C13032e c13032e, int i11, EnumC13024a backoffPolicy, long j14, long j15, int i12, int i13, long j16, int i14, List list, List list2) {
        AbstractC6405j.m14278f(id2, "id");
        AbstractC6405j.m14278f(state, "state");
        AbstractC6405j.m14278f(output, "output");
        AbstractC6405j.m14278f(backoffPolicy, "backoffPolicy");
        this.f24751a = id2;
        this.f24752b = state;
        this.f24753c = output;
        this.f24754d = j11;
        this.f24755e = j12;
        this.f24756f = j13;
        this.f24757g = c13032e;
        this.f24758h = i11;
        this.f24759i = backoffPolicy;
        this.f24760j = j14;
        this.f24761k = j15;
        this.f24762l = i12;
        this.f24763m = i13;
        this.f24764n = j16;
        this.f24765o = i14;
        this.f24766p = list;
        this.f24767q = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5348q)) {
            return false;
        }
        C5348q c5348q = (C5348q) obj;
        return AbstractC6405j.m14274b(this.f24751a, c5348q.f24751a) && this.f24752b == c5348q.f24752b && AbstractC6405j.m14274b(this.f24753c, c5348q.f24753c) && this.f24754d == c5348q.f24754d && this.f24755e == c5348q.f24755e && this.f24756f == c5348q.f24756f && AbstractC6405j.m14274b(this.f24757g, c5348q.f24757g) && this.f24758h == c5348q.f24758h && this.f24759i == c5348q.f24759i && this.f24760j == c5348q.f24760j && this.f24761k == c5348q.f24761k && this.f24762l == c5348q.f24762l && this.f24763m == c5348q.f24763m && this.f24764n == c5348q.f24764n && this.f24765o == c5348q.f24765o && AbstractC6405j.m14274b(this.f24766p, c5348q.f24766p) && AbstractC6405j.m14274b(this.f24767q, c5348q.f24767q);
    }

    public final int hashCode() {
        return this.f24767q.hashCode() + AbstractC8471a.m17541b(AbstractC2834b.m8485b(this.f24765o, AbstractC0073a.m153e(AbstractC2834b.m8485b(this.f24763m, AbstractC2834b.m8485b(this.f24762l, AbstractC0073a.m153e(AbstractC0073a.m153e((this.f24759i.hashCode() + AbstractC2834b.m8485b(this.f24758h, (this.f24757g.hashCode() + AbstractC0073a.m153e(AbstractC0073a.m153e(AbstractC0073a.m153e((this.f24753c.hashCode() + ((this.f24752b.hashCode() + (this.f24751a.hashCode() * 31)) * 31)) * 31, this.f24754d, 31), this.f24755e, 31), this.f24756f, 31)) * 31, 31)) * 31, this.f24760j, 31), this.f24761k, 31), 31), 31), this.f24764n, 31), 31), 31, this.f24766p);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("WorkInfoPojo(id=");
        sb2.append(this.f24751a);
        sb2.append(", state=");
        sb2.append(this.f24752b);
        sb2.append(", output=");
        sb2.append(this.f24753c);
        sb2.append(", initialDelay=");
        sb2.append(this.f24754d);
        sb2.append(", intervalDuration=");
        sb2.append(this.f24755e);
        sb2.append(", flexDuration=");
        sb2.append(this.f24756f);
        sb2.append(", constraints=");
        sb2.append(this.f24757g);
        sb2.append(", runAttemptCount=");
        sb2.append(this.f24758h);
        sb2.append(", backoffPolicy=");
        sb2.append(this.f24759i);
        sb2.append(", backoffDelayDuration=");
        sb2.append(this.f24760j);
        sb2.append(", lastEnqueueTime=");
        sb2.append(this.f24761k);
        sb2.append(", periodCount=");
        sb2.append(this.f24762l);
        sb2.append(", generation=");
        sb2.append(this.f24763m);
        sb2.append(", nextScheduleTimeOverride=");
        sb2.append(this.f24764n);
        sb2.append(", stopReason=");
        sb2.append(this.f24765o);
        sb2.append(", tags=");
        sb2.append(this.f24766p);
        sb2.append(", progress=");
        return AbstractC8471a.m17551l(sb2, this.f24767q, ')');
    }
}
