package p100dr;

import a10.C0009b;
import android.content.Context;
import com.sec.spac.core.infra.storage.C3409f;
import com.sec.spac.core.infra.storage.C3417n;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import p008a7.C0154r0;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p099dq.AbstractC4012c;
import p099dq.C4010a;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p257k3.AbstractC6317a;
import p522w9.AbstractC11267qe;
import p559xq.AbstractC12074n;
import p559xq.C12073m;
import p559xq.C12077q;
import p593yq.C12832l;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: dr.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C4016d {
    /* JADX INFO: renamed from: c */
    public static long m11456c(long j11) {
        C12832l c12832l = C12832l.f47463a;
        Long lM21513e = C12832l.m22330z().m21513e();
        if (lM21513e == null || lM21513e.longValue() <= 0) {
            AbstractC4012c.m11453e("FetchPolicyWorker", "No lastPolicyFetchedAt found, using full interval delay: " + j11 + "ms");
            return j11;
        }
        long jLongValue = lM21513e.longValue() + j11;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j12 = jLongValue - jCurrentTimeMillis;
        AbstractC4012c.m11453e("FetchPolicyWorker", "Last policy fetched at: " + lM21513e + ", next fetch at: " + jLongValue + ", now: " + jCurrentTimeMillis + ", remaining delay: " + j12 + "ms");
        if (j12 < 0) {
            return 0L;
        }
        return j12;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x012c A[Catch: Exception -> 0x0154, TRY_LEAVE, TryCatch #1 {Exception -> 0x0154, blocks: (B:50:0x012c, B:42:0x0112), top: B:58:0x0112 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0156 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX INFO: renamed from: a */
    public final Object m11457a(Context context, boolean z9, AbstractC9529c abstractC9529c) throws Throwable {
        C4015c c4015c;
        String str;
        int i11;
        Object objM11458b;
        C12077q c12077q;
        int i12;
        Context context2;
        boolean z11;
        Context context3;
        long seconds;
        boolean z12;
        boolean z13;
        C12077q c12077q2;
        int i13;
        C4016d c4016d = this;
        if (abstractC9529c instanceof C4015c) {
            c4015c = (C4015c) abstractC9529c;
            int i14 = c4015c.f20808Y;
            if ((i14 & Integer.MIN_VALUE) != 0) {
                c4015c.f20808Y = i14 - Integer.MIN_VALUE;
            } else {
                c4015c = new C4015c(c4016d, abstractC9529c);
            }
        } else {
            c4015c = new C4015c(c4016d, abstractC9529c);
        }
        C4015c c4015c2 = c4015c;
        Object obj = c4015c2.f20806Q;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i15 = c4015c2.f20808Y;
        Unit unit = Unit.f28134a;
        Continuation continuation = null;
        try {
            try {
                if (i15 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C12832l c12832l = C12832l.f47463a;
                    C12832l.m22322o(context);
                    C12077q c12077qM22330z = C12832l.m22330z();
                    boolean zM10398g = c12077qM22330z.f45976b.m10398g("fetch_policy_one_time_migration_applied");
                    int i16 = !zM10398g ? 1 : 0;
                    i11 = !zM10398g ? 1 : 0;
                    c4015c2.f20809e = c4016d;
                    c4015c2.f20810f = context;
                    c4015c2.f20811s = c12077qM22330z;
                    c4015c2.f20803H = z9;
                    c4015c2.f20804L = i16;
                    c4015c2.f20805M = i11;
                    c4015c2.f20808Y = 1;
                    objM11458b = c4016d.m11458b(c4015c2);
                    if (objM11458b != enumC9174a) {
                        c12077q = c12077qM22330z;
                        i12 = i16;
                        context2 = context;
                        z11 = z9;
                    }
                    return enumC9174a;
                }
                if (i15 == 1) {
                    int i17 = c4015c2.f20805M;
                    int i18 = c4015c2.f20804L;
                    z11 = c4015c2.f20803H;
                    c12077q = c4015c2.f20811s;
                    Context context4 = c4015c2.f20810f;
                    C4016d c4016d2 = (C4016d) c4015c2.f20809e;
                    AbstractC11267qe.m20542b(obj);
                    i11 = i17;
                    c4016d = c4016d2;
                    context2 = context4;
                    objM11458b = obj;
                    i12 = i18;
                } else {
                    if (i15 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i13 = c4015c2.f20804L;
                    C12077q c12077q3 = (C12077q) c4015c2.f20809e;
                    AbstractC11267qe.m20542b(obj);
                    c12077q2 = c12077q3;
                    str = "FetchPolicyWorker";
                    z13 = true;
                }
                if (i13 != 0) {
                    return unit;
                }
                C3417n c3417n = c12077q2.f45976b;
                c3417n.m10403l();
                C3409f c3409f = new C3409f();
                c3409f.m10391d("fetch_policy_one_time_migration_applied", z13);
                c3417n.m10397f(c3409f);
                c3417n.m10400i("edit(commit=true)");
                C6237f c6237f = AbstractC0899k0.f3948a;
                AbstractC0878d0.m2349G(ExecutorC6236e.f27668c, new C0154r0(c3417n, continuation, 5));
                AbstractC4012c.m11453e(str, "Applied one-time migration for FetchPolicyWorker from legacy periodic to one-time work.");
                return unit;
                boolean z14 = z12;
                z13 = true;
                C12077q c12077q4 = c12077q;
                Object objM11462a = C4035w.f20891b.m11462a(context3, "FetchPolicy", seconds, z14, new C4010a(1), c4015c2);
                if (objM11462a != enumC9174a) {
                    objM11462a = unit;
                }
                if (objM11462a != enumC9174a) {
                    int i19 = i12;
                    c12077q2 = c12077q4;
                    i13 = i19;
                    if (i13 != 0) {
                        return unit;
                    }
                    C3417n c3417n2 = c12077q2.f45976b;
                    c3417n2.m10403l();
                    C3409f c3409f2 = new C3409f();
                    c3409f2.m10391d("fetch_policy_one_time_migration_applied", z13);
                    c3417n2.m10397f(c3409f2);
                    c3417n2.m10400i("edit(commit=true)");
                    C6237f c6237f2 = AbstractC0899k0.f3948a;
                    AbstractC0878d0.m2349G(ExecutorC6236e.f27668c, new C0154r0(c3417n2, continuation, 5));
                    AbstractC4012c.m11453e(str, "Applied one-time migration for FetchPolicyWorker from legacy periodic to one-time work.");
                    return unit;
                }
                return enumC9174a;
            } catch (Exception e2) {
                e = e2;
                AbstractC6317a.m14177u("Failed to schedule FetchPolicyWorker: ", e.getMessage(), str, null);
                return unit;
            }
            boolean z15 = z11;
            long jLongValue = ((Number) objM11458b).longValue();
            if (z15) {
                c4016d.getClass();
                jLongValue = m11456c(jLongValue);
            } else {
                AbstractC4012c.m11453e("FetchPolicyWorker", "Local fallback; scheduling next attempt with full interval: " + jLongValue + "ms");
            }
            int i21 = i11;
            context3 = context2;
            seconds = TimeUnit.MILLISECONDS.toSeconds(jLongValue);
            AbstractC4012c.m11453e("FetchPolicyWorker", "Scheduling FetchPolicyWorker with delay: " + jLongValue + "ms (" + seconds + "s), forceReplace=" + (i21 != 0));
            z12 = i21 != 0;
            c4015c2.f20809e = c12077q;
            c4015c2.f20810f = null;
            c4015c2.f20811s = null;
            c4015c2.f20804L = i12;
            c4015c2.f20808Y = 2;
            c4016d.getClass();
            str = "FetchPolicyWorker";
        } catch (Exception e11) {
            e = e11;
            str = "FetchPolicyWorker";
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m11458b(AbstractC9529c abstractC9529c) {
        C4014b c4014b;
        long millis;
        if (abstractC9529c instanceof C4014b) {
            c4014b = (C4014b) abstractC9529c;
            int i11 = c4014b.f20802s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c4014b.f20802s = i11 - Integer.MIN_VALUE;
            } else {
                c4014b = new C4014b(this, abstractC9529c);
            }
        } else {
            c4014b = new C4014b(this, abstractC9529c);
        }
        Object objM41k = c4014b.f20800e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c4014b.f20802s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM41k);
            C0009b c0009b = C12832l.f47488z;
            if (c0009b == null) {
                AbstractC6405j.m14283k("policyLocalDataSource");
                throw null;
            }
            c4014b.f20802s = 1;
            objM41k = c0009b.m41k(c4014b);
            if (objM41k == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objM41k);
        }
        Long l11 = (Long) objM41k;
        if (l11 == null || l11.longValue() <= 0) {
            C12073m c12073m = AbstractC12074n.f45961c;
            AbstractC4012c.m11453e("FetchPolicyWorker", "No polling interval in policy DB, using config default: " + c12073m.f45952a + "h");
            millis = TimeUnit.HOURS.toMillis(c12073m.f45952a);
        } else {
            AbstractC4012c.m11453e("FetchPolicyWorker", "Fetched polling interval from policy DB: " + l11 + "s");
            millis = TimeUnit.SECONDS.toMillis(l11.longValue());
        }
        return new Long(millis);
    }
}
