package ar;

import android.content.Context;
import com.sec.spac.core.infra.storage.AbstractC3407d;
import com.sec.spac.core.infra.storage.C3409f;
import com.sec.spac.core.infra.storage.C3413j;
import com.sec.spac.core.infra.storage.C3417n;
import java.io.File;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.sync.Mutex;
import mu.AbstractC7333p;
import my.C7414b;
import p004a3.AbstractC0073a;
import p021ay.AbstractC0878d0;
import p035bp.C1189f;
import p099dq.AbstractC4012c;
import p131ey.AbstractC4374e1;
import p131ey.InterfaceC4387j;
import p257k3.AbstractC6317a;
import p263kd.C6359a;
import p302m4.C7149a;
import p302m4.C7153e;
import p302m4.C7154f;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11079gf;
import p522w9.AbstractC11267qe;
import q00.AbstractC8471a;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ar.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C0768l {

    /* JADX INFO: renamed from: e */
    public static final C7154f f3723e = AbstractC11079gf.m20393b("spac_transparency_report_retention_limit");

    /* JADX INFO: renamed from: f */
    public static final C7154f f3724f = new C7154f("spac_transparency_report_enabled");

    /* JADX INFO: renamed from: g */
    public static final long f3725g = TimeUnit.MINUTES.toMinutes(15);

    /* JADX INFO: renamed from: h */
    public static final long f3726h = TimeUnit.DAYS.toMinutes(7);

    /* JADX INFO: renamed from: a */
    public final Context f3727a;

    /* JADX INFO: renamed from: b */
    public final C3417n f3728b;

    /* JADX INFO: renamed from: c */
    public final C7414b f3729c;

    /* JADX INFO: renamed from: d */
    public volatile boolean f3730d;

    public C0768l(Context context) {
        C3417n c3417nM10387e = AbstractC3407d.m10387e(context, C3417n.f19119m);
        AbstractC6405j.m14278f(context, "context");
        this.f3727a = context;
        this.f3728b = c3417nM10387e;
        this.f3729c = new C7414b();
        AbstractC0878d0.m2345C(c3417nM10387e.f19132i, null, null, new C3413j(c3417nM10387e, null, 1), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: a */
    public final Object m2288a(C1189f c1189f, AbstractC9529c abstractC9529c) throws Exception {
        C0767k c0767k;
        final boolean z9;
        final int i11;
        final long j11;
        int i12;
        boolean z11;
        long j12;
        if (abstractC9529c instanceof C0767k) {
            c0767k = (C0767k) abstractC9529c;
            int i13 = c0767k.f3719Q;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                c0767k.f3719Q = i13 - Integer.MIN_VALUE;
            } else {
                c0767k = new C0767k(this, abstractC9529c);
            }
        } else {
            c0767k = new C0767k(this, abstractC9529c);
        }
        Object obj = c0767k.f3717L;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i14 = c0767k.f3719Q;
        try {
            if (i14 == 0) {
                AbstractC11267qe.m20542b(obj);
                z9 = c1189f.f5063a;
                long j13 = c1189f.f5064b;
                i11 = c1189f.f5065c;
                c0767k.f3720e = this;
                c0767k.f3721f = z9;
                c0767k.f3722s = j13;
                c0767k.f3716H = i11;
                c0767k.f3719Q = 1;
                if (m2289b(c0767k) != enumC9174a) {
                    j11 = j13;
                }
                return enumC9174a;
            }
            if (i14 == 1) {
                int i15 = c0767k.f3716H;
                j11 = c0767k.f3722s;
                boolean z12 = c0767k.f3721f;
                C0768l c0768l = c0767k.f3720e;
                AbstractC11267qe.m20542b(obj);
                z9 = z12;
                i11 = i15;
                this = c0768l;
            } else {
                if (i14 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i12 = c0767k.f3716H;
                j12 = c0767k.f3722s;
                z11 = c0767k.f3721f;
                AbstractC11267qe.m20542b(obj);
            }
            AbstractC4012c.m11453e("TransparencyReportPrefs", "Saved atomic transparency report config: enabled=" + z11 + ", retention=" + j12 + ", maxCount=" + i12);
            return Unit.f28134a;
            C3417n c3417n = this.f3728b;
            Function1 function1 = new Function1() { // from class: ar.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    C3409f editSuspend = (C3409f) obj2;
                    AbstractC6405j.m14278f(editSuspend, "$this$editSuspend");
                    editSuspend.m10391d("spac_transparency_report_enabled", z9);
                    editSuspend.m10389b("spac_transparency_report_retention_seconds", j11);
                    editSuspend.m10389b("spac_transparency_report_max_count", i11);
                    editSuspend.m10388a("spac_transparency_report_retention_limit");
                    return Unit.f28134a;
                }
            };
            c0767k.f3720e = null;
            c0767k.f3721f = z9;
            c0767k.f3722s = j11;
            c0767k.f3716H = i11;
            c0767k.f3719Q = 2;
            if (c3417n.m10394c(function1, c0767k) != enumC9174a) {
                i12 = i11;
                z11 = z9;
                j12 = j11;
                AbstractC4012c.m11453e("TransparencyReportPrefs", "Saved atomic transparency report config: enabled=" + z11 + ", retention=" + j12 + ", maxCount=" + i12);
                return Unit.f28134a;
            }
            return enumC9174a;
        } catch (Exception e2) {
            AbstractC6317a.m14176t("Failed to update transparency report config: ", e2.getMessage(), "TransparencyReportPrefs", e2);
            throw e2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: b */
    public final Object m2289b(AbstractC9529c abstractC9529c) throws Throwable {
        C0761e c0761e;
        Mutex mutex;
        Throwable th2;
        Mutex mutex2;
        C0768l c0768l;
        Unit unit = Unit.f28134a;
        if (abstractC9529c instanceof C0761e) {
            c0761e = (C0761e) abstractC9529c;
            int i11 = c0761e.f3687L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c0761e.f3687L = i11 - Integer.MIN_VALUE;
            } else {
                c0761e = new C0761e(this, abstractC9529c);
            }
        } else {
            c0761e = new C0761e(this, abstractC9529c);
        }
        Object obj = c0761e.f3690s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c0761e.f3687L;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(obj);
                if (this.f3730d) {
                    return unit;
                }
                mutex = this.f3729c;
                c0761e.f3688e = this;
                c0761e.f3689f = mutex;
                c0761e.f3687L = 1;
                if (mutex.mo14314a(c0761e) != enumC9174a) {
                }
                return enumC9174a;
            }
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex2 = c0761e.f3689f;
                c0768l = c0761e.f3688e;
                try {
                    AbstractC11267qe.m20542b(obj);
                    c0768l.f3730d = true;
                    mutex2.mo14315d(null);
                    return unit;
                } catch (Throwable th3) {
                    th2 = th3;
                    mutex2.mo14315d(null);
                    throw th2;
                }
            }
            Mutex mutex3 = c0761e.f3689f;
            C0768l c0768l2 = c0761e.f3688e;
            AbstractC11267qe.m20542b(obj);
            mutex = mutex3;
            this = c0768l2;
            if (this.f3730d) {
                mutex.mo14315d(null);
                return unit;
            }
            c0761e.f3688e = this;
            c0761e.f3689f = mutex;
            c0761e.f3687L = 2;
            if (this.m2294g(c0761e) != enumC9174a) {
                c0768l = this;
                mutex2 = mutex;
                c0768l.f3730d = true;
                mutex2.mo14315d(null);
                return unit;
            }
            return enumC9174a;
        } catch (Throwable th4) {
            Mutex mutex4 = mutex;
            th2 = th4;
            mutex2 = mutex4;
            mutex2.mo14315d(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0052, code lost:
    
        if (r6.m10395d(r0) == r1) goto L21;
     */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m2290c(AbstractC9529c abstractC9529c) {
        C0762f c0762f;
        if (abstractC9529c instanceof C0762f) {
            c0762f = (C0762f) abstractC9529c;
            int i11 = c0762f.f3691H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c0762f.f3691H = i11 - Integer.MIN_VALUE;
            } else {
                c0762f = new C0762f(this, abstractC9529c);
            }
        } else {
            c0762f = new C0762f(this, abstractC9529c);
        }
        Object obj = c0762f.f3693f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c0762f.f3691H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            c0762f.f3692e = this;
            c0762f.f3691H = 1;
            if (m2289b(c0762f) != enumC9174a) {
            }
            return enumC9174a;
        }
        if (i12 == 1) {
            this = c0762f.f3692e;
            AbstractC11267qe.m20542b(obj);
        } else {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c0762f.f3692e;
            AbstractC11267qe.m20542b(obj);
        }
        C3417n c3417n = this.f3728b;
        c3417n.m10403l();
        int i13 = 100;
        if (c3417n.f19131h.containsKey("spac_transparency_report_max_count")) {
            int iM10392a = (int) this.f3728b.m10392a(100L, "spac_transparency_report_max_count");
            if (iM10392a <= 0 || iM10392a > 500) {
                AbstractC4012c.m11454f("TransparencyReportPrefs", "Invalid maxCount stored: " + iM10392a + ", using default", null);
            } else {
                i13 = iM10392a;
            }
        }
        return new Integer(i13);
        C3417n c3417n2 = this.f3728b;
        c0762f.f3692e = this;
        c0762f.f3691H = 2;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0082  */
    /* JADX WARN: Code duplicated, block: B:31:0x0091  */
    /* JADX WARN: Code duplicated, block: B:33:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0099  */
    /* JADX WARN: Code duplicated, block: B:36:0x009d  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m2291d(AbstractC9529c abstractC9529c) {
        C0763g c0763g;
        C0768l c0768l;
        boolean z9;
        long jLongValue;
        long j11;
        int iIntValue;
        long j12;
        if (abstractC9529c instanceof C0763g) {
            c0763g = (C0763g) abstractC9529c;
            int i11 = c0763g.f3697M;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c0763g.f3697M = i11 - Integer.MIN_VALUE;
            } else {
                c0763g = new C0763g(this, abstractC9529c);
            }
        } else {
            c0763g = new C0763g(this, abstractC9529c);
        }
        Object objM2292e = c0763g.f3695H;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c0763g.f3697M;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM2292e);
            c0763g.f3698e = this;
            c0763g.f3697M = 1;
            objM2292e = m2292e(c0763g);
            if (objM2292e != enumC9174a) {
            }
            return enumC9174a;
        }
        if (i12 == 1) {
            this = c0763g.f3698e;
            AbstractC11267qe.m20542b(objM2292e);
        } else {
            if (i12 == 2) {
                z9 = c0763g.f3699f;
                c0768l = c0763g.f3698e;
                AbstractC11267qe.m20542b(objM2292e);
                jLongValue = ((Number) objM2292e).longValue();
                c0763g.f3698e = null;
                c0763g.f3699f = z9;
                c0763g.f3700s = jLongValue;
                c0763g.f3697M = 3;
                objM2292e = c0768l.m2290c(c0763g);
                if (objM2292e != enumC9174a) {
                    j11 = jLongValue;
                }
                return enumC9174a;
            }
            if (i12 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j11 = c0763g.f3700s;
            z9 = c0763g.f3699f;
            AbstractC11267qe.m20542b(objM2292e);
        }
        iIntValue = ((Number) objM2292e).intValue();
        int i13 = C1189f.f5062e;
        if (j11 >= 0) {
            throw new IllegalStateException(AbstractC8471a.m17547h(j11, "`retentionSeconds` must not be negative, but was ").toString());
        }
        j12 = C1189f.f5061d;
        if (j11 <= j12) {
            StringBuilder sbM169u = AbstractC0073a.m169u(j12, "`retentionSeconds` must not exceed ", ", but was ");
            sbM169u.append(j11);
            throw new IllegalStateException(sbM169u.toString().toString());
        }
        if (iIntValue > 0) {
            throw new IllegalStateException(AbstractC8471a.m17545f(iIntValue, "`maxCount` must be greater than 0, but was ").toString());
        }
        if (iIntValue <= 500) {
            return new C1189f(iIntValue, j11, z9);
        }
        throw new IllegalStateException(AbstractC8471a.m17545f(iIntValue, "`maxCount` must not exceed 500, but was ").toString());
        boolean zBooleanValue = ((Boolean) objM2292e).booleanValue();
        c0763g.f3698e = this;
        c0763g.f3699f = zBooleanValue;
        c0763g.f3697M = 2;
        Object objM2293f = this.m2293f(c0763g);
        if (objM2293f != enumC9174a) {
            c0768l = this;
            z9 = zBooleanValue;
            objM2292e = objM2293f;
            jLongValue = ((Number) objM2292e).longValue();
            c0763g.f3698e = null;
            c0763g.f3699f = z9;
            c0763g.f3700s = jLongValue;
            c0763g.f3697M = 3;
            objM2292e = c0768l.m2290c(c0763g);
            if (objM2292e != enumC9174a) {
                j11 = jLongValue;
                iIntValue = ((Number) objM2292e).intValue();
                int i14 = C1189f.f5062e;
                if (j11 >= 0) {
                    throw new IllegalStateException(AbstractC8471a.m17547h(j11, "`retentionSeconds` must not be negative, but was ").toString());
                }
                j12 = C1189f.f5061d;
                if (j11 <= j12) {
                    StringBuilder sbM169u2 = AbstractC0073a.m169u(j12, "`retentionSeconds` must not exceed ", ", but was ");
                    sbM169u2.append(j11);
                    throw new IllegalStateException(sbM169u2.toString().toString());
                }
                if (iIntValue > 0) {
                    throw new IllegalStateException(AbstractC8471a.m17545f(iIntValue, "`maxCount` must be greater than 0, but was ").toString());
                }
                if (iIntValue <= 500) {
                    return new C1189f(iIntValue, j11, z9);
                }
                throw new IllegalStateException(AbstractC8471a.m17545f(iIntValue, "`maxCount` must not exceed 500, but was ").toString());
            }
        }
        return enumC9174a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0052, code lost:
    
        if (r6.m10395d(r0) == r1) goto L21;
     */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m2292e(AbstractC9529c abstractC9529c) {
        C0764h c0764h;
        if (abstractC9529c instanceof C0764h) {
            c0764h = (C0764h) abstractC9529c;
            int i11 = c0764h.f3701H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c0764h.f3701H = i11 - Integer.MIN_VALUE;
            } else {
                c0764h = new C0764h(this, abstractC9529c);
            }
        } else {
            c0764h = new C0764h(this, abstractC9529c);
        }
        Object obj = c0764h.f3703f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c0764h.f3701H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            c0764h.f3702e = this;
            c0764h.f3701H = 1;
            if (m2289b(c0764h) != enumC9174a) {
            }
            return enumC9174a;
        }
        if (i12 == 1) {
            this = c0764h.f3702e;
            AbstractC11267qe.m20542b(obj);
        } else {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c0764h.f3702e;
            AbstractC11267qe.m20542b(obj);
        }
        return Boolean.valueOf(this.f3728b.m10398g("spac_transparency_report_enabled"));
        C3417n c3417n = this.f3728b;
        c0764h.f3702e = this;
        c0764h.f3701H = 2;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0075  */
    /* JADX WARN: Code duplicated, block: B:28:0x007d  */
    /* JADX WARN: Code duplicated, block: B:30:0x008e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0094  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public final Object m2293f(AbstractC9529c abstractC9529c) {
        C0765i c0765i;
        C3417n c3417n;
        String strM10396e;
        long seconds;
        C0759c c0759c;
        long j11;
        long jM10392a;
        long j12;
        if (abstractC9529c instanceof C0765i) {
            c0765i = (C0765i) abstractC9529c;
            int i11 = c0765i.f3706L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c0765i.f3706L = i11 - Integer.MIN_VALUE;
            } else {
                c0765i = new C0765i(this, abstractC9529c);
            }
        } else {
            c0765i = new C0765i(this, abstractC9529c);
        }
        Object obj = c0765i.f3709s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c0765i.f3706L;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            c0765i.f3707e = this;
            c0765i.f3706L = 1;
            if (m2289b(c0765i) != enumC9174a) {
            }
            return enumC9174a;
        }
        if (i12 == 1) {
            this = c0765i.f3707e;
            AbstractC11267qe.m20542b(obj);
        } else {
            if (i12 == 2) {
                this = c0765i.f3707e;
                AbstractC11267qe.m20542b(obj);
                c3417n = this.f3728b;
                c3417n.m10403l();
                if (c3417n.f19131h.containsKey("spac_transparency_report_retention_seconds")) {
                    jM10392a = c3417n.m10392a(0L, "spac_transparency_report_retention_seconds");
                    if (jM10392a < 0) {
                        AbstractC4012c.m11454f("TransparencyReportPrefs", AbstractC10177l0.m19438d(jM10392a, "Invalid retention seconds stored: ", ", treating as disabled"), null);
                        return new Long(0L);
                    }
                    j12 = C1189f.f5061d;
                    if (jM10392a > j12) {
                        return new Long(jM10392a);
                    }
                    AbstractC4012c.m11454f("TransparencyReportPrefs", AbstractC0073a.m157i(j12, ", capping", AbstractC0073a.m169u(jM10392a, "Stored retention seconds ", " exceeds ")), null);
                    return new Long(j12);
                }
                strM10396e = c3417n.m10396e("spac_transparency_report_retention_limit", null);
                if (strM10396e != null) {
                    return new Long(0L);
                }
                seconds = TimeUnit.MINUTES.toSeconds(C6359a.m14221b(strM10396e));
                StringBuilder sbM19445k = AbstractC10177l0.m19445k("Migrating legacy retention period '", strM10396e, "' to ", seconds);
                sbM19445k.append(" seconds");
                AbstractC4012c.m11453e("TransparencyReportPrefs", sbM19445k.toString());
                c0759c = new C0759c(0, seconds);
                c0765i.f3707e = null;
                c0765i.f3708f = seconds;
                c0765i.f3706L = 3;
                if (c3417n.m10394c(c0759c, c0765i) != enumC9174a) {
                    j11 = seconds;
                }
                return enumC9174a;
            }
            if (i12 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j11 = c0765i.f3708f;
            AbstractC11267qe.m20542b(obj);
        }
        return new Long(j11);
        C3417n c3417n2 = this.f3728b;
        c0765i.f3707e = this;
        c0765i.f3706L = 2;
        if (c3417n2.m10395d(c0765i) != enumC9174a) {
            c3417n = this.f3728b;
            c3417n.m10403l();
            if (c3417n.f19131h.containsKey("spac_transparency_report_retention_seconds")) {
                jM10392a = c3417n.m10392a(0L, "spac_transparency_report_retention_seconds");
                if (jM10392a < 0) {
                    AbstractC4012c.m11454f("TransparencyReportPrefs", AbstractC10177l0.m19438d(jM10392a, "Invalid retention seconds stored: ", ", treating as disabled"), null);
                    return new Long(0L);
                }
                j12 = C1189f.f5061d;
                if (jM10392a > j12) {
                    return new Long(jM10392a);
                }
                AbstractC4012c.m11454f("TransparencyReportPrefs", AbstractC0073a.m157i(j12, ", capping", AbstractC0073a.m169u(jM10392a, "Stored retention seconds ", " exceeds ")), null);
                return new Long(j12);
            }
            strM10396e = c3417n.m10396e("spac_transparency_report_retention_limit", null);
            if (strM10396e != null) {
                return new Long(0L);
            }
            seconds = TimeUnit.MINUTES.toSeconds(C6359a.m14221b(strM10396e));
            StringBuilder sbM19445k2 = AbstractC10177l0.m19445k("Migrating legacy retention period '", strM10396e, "' to ", seconds);
            sbM19445k2.append(" seconds");
            AbstractC4012c.m11453e("TransparencyReportPrefs", sbM19445k2.toString());
            c0759c = new C0759c(0, seconds);
            c0765i.f3707e = null;
            c0765i.f3708f = seconds;
            c0765i.f3706L = 3;
            if (c3417n.m10394c(c0759c, c0765i) != enumC9174a) {
                j11 = seconds;
                return new Long(j11);
            }
        }
        return enumC9174a;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:48:0x0113 A[Catch: Exception -> 0x0037, TryCatch #0 {Exception -> 0x0037, blocks: (B:14:0x0032, B:45:0x00de, B:46:0x010d, B:48:0x0113, B:50:0x011f, B:52:0x0125, B:21:0x004a, B:36:0x00ac, B:39:0x00c0, B:41:0x00c6, B:24:0x0055, B:32:0x0097, B:29:0x0079), top: B:57:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public final Object m2294g(AbstractC9529c abstractC9529c) {
        C0766j c0766j;
        File file;
        Object objM11846m;
        C0768l c0768l;
        C7149a c7149a;
        String str;
        Boolean bool;
        C3417n c3417n;
        C0758b c0758b;
        File file2;
        if (abstractC9529c instanceof C0766j) {
            c0766j = (C0766j) abstractC9529c;
            int i11 = c0766j.f3712M;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c0766j.f3712M = i11 - Integer.MIN_VALUE;
            } else {
                c0766j = new C0766j(this, abstractC9529c);
            }
        } else {
            c0766j = new C0766j(this, abstractC9529c);
        }
        Object obj = c0766j.f3710H;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c0766j.f3712M;
        Unit unit = Unit.f28134a;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(obj);
                file = new File(this.f3727a.getApplicationContext().getFilesDir(), "datastore/spac_transparency_report_preferences.preferences_pb");
                if (file.exists()) {
                    InterfaceC4387j data = C7153e.m15498d(null, new C0757a(file, 0), 7).f30435a.getData();
                    c0766j.f3713e = this;
                    c0766j.f3714f = file;
                    c0766j.f3712M = 1;
                    objM11846m = AbstractC4374e1.m11846m(data, c0766j);
                    if (objM11846m == enumC9174a) {
                    }
                    return enumC9174a;
                }
                return unit;
            }
            if (i12 == 1) {
                File file3 = c0766j.f3714f;
                C0768l c0768l2 = (C0768l) c0766j.f3713e;
                AbstractC11267qe.m20542b(obj);
                file = file3;
                this = c0768l2;
                objM11846m = obj;
            } else {
                if (i12 == 2) {
                    c7149a = c0766j.f3715s;
                    File file4 = c0766j.f3714f;
                    c0768l = (C0768l) c0766j.f3713e;
                    AbstractC11267qe.m20542b(obj);
                    file = file4;
                    str = (String) c7149a.m15494c(f3723e);
                    bool = (Boolean) c7149a.m15494c(f3724f);
                    if (str != null && bool == null) {
                        AbstractC4012c.m11451c("TransparencyReportPrefs", "No legacy transparency report data to migrate");
                        return unit;
                    }
                    c3417n = c0768l.f3728b;
                    c0758b = new C0758b(str, c0768l, bool, 0);
                    c0766j.f3713e = file;
                    c0766j.f3714f = null;
                    c0766j.f3715s = null;
                    c0766j.f3712M = 3;
                    if (c3417n.m10394c(c0758b, c0766j) != enumC9174a) {
                        file2 = file;
                    }
                    return enumC9174a;
                }
                if (i12 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                file2 = (File) c0766j.f3713e;
                AbstractC11267qe.m20542b(obj);
            }
            AbstractC4012c.m11453e("TransparencyReportPrefs", "Migrated legacy transparency report preferences");
            for (File file5 : AbstractC7333p.m15780j(file2, new File(file2.getParentFile(), file2.getName() + ".tmp"))) {
                if (!file5.exists() && !file5.delete()) {
                    AbstractC4012c.m11454f("TransparencyReportPrefs", "Failed to delete legacy transparency report file: " + file5.getAbsolutePath(), null);
                }
            }
            return unit;
            C7149a c7149a2 = (C7149a) objM11846m;
            C3417n c3417n2 = this.f3728b;
            c0766j.f3713e = this;
            c0766j.f3714f = file;
            c0766j.f3715s = c7149a2;
            c0766j.f3712M = 2;
            if (c3417n2.m10395d(c0766j) != enumC9174a) {
                c0768l = this;
                c7149a = c7149a2;
                str = (String) c7149a.m15494c(f3723e);
                bool = (Boolean) c7149a.m15494c(f3724f);
                if (str != null) {
                }
                c3417n = c0768l.f3728b;
                c0758b = new C0758b(str, c0768l, bool, 0);
                c0766j.f3713e = file;
                c0766j.f3714f = null;
                c0766j.f3715s = null;
                c0766j.f3712M = 3;
                if (c3417n.m10394c(c0758b, c0766j) != enumC9174a) {
                    file2 = file;
                    AbstractC4012c.m11453e("TransparencyReportPrefs", "Migrated legacy transparency report preferences");
                    while (r12.hasNext()) {
                        if (!file5.exists()) {
                        }
                    }
                    return unit;
                }
            }
            return enumC9174a;
        } catch (Exception e2) {
            AbstractC4012c.m11454f("TransparencyReportPrefs", "Failed to migrate legacy transparency report preferences", e2);
            return unit;
        }
    }
}
