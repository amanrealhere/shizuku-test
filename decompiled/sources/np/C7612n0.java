package np;

import android.content.Context;
import ar.C0768l;
import com.samsung.android.ocr.AbstractC2834b;
import com.sec.spac.core.data.local.p075db.model.SpacTransparencyReportLogModel;
import com.sec.spac.core.domain.model.Attestation;
import gd.C5130a;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.sync.Mutex;
import mu.AbstractC7333p;
import my.C7414b;
import p004a3.AbstractC0073a;
import p035bp.C1189f;
import p098dp.C4008b;
import p099dq.AbstractC4012c;
import p233j4.C6054f;
import p403qr.C8642l;
import p522w9.AbstractC10962ac;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11869s;
import p610zc.C13107k;
import q00.AbstractC8471a;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: np.n0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7612n0 {

    /* JADX INFO: renamed from: a */
    public final C13107k f31898a;

    /* JADX INFO: renamed from: b */
    public final C8642l f31899b;

    /* JADX INFO: renamed from: c */
    public final Context f31900c;

    /* JADX INFO: renamed from: d */
    public final C6054f f31901d;

    /* JADX INFO: renamed from: e */
    public final C7414b f31902e;

    /* JADX INFO: renamed from: f */
    public volatile C1189f f31903f;

    public C7612n0(C13107k c13107k, C8642l localDataSource, C1189f config, Context context, C6054f c6054f, C6054f c6054f2, C6054f c6054f3) {
        AbstractC6405j.m14278f(localDataSource, "localDataSource");
        AbstractC6405j.m14278f(config, "config");
        AbstractC6405j.m14278f(context, "context");
        this.f31898a = c13107k;
        this.f31899b = localDataSource;
        this.f31900c = context;
        this.f31901d = c6054f;
        new C5130a<List<? extends C4008b>>() { // from class: com.sec.spac.core.data.repository.d$c
        }.getType();
        new C5130a<Map<String, ? extends Object>>() { // from class: com.sec.spac.core.data.repository.d$j
        }.getType();
        this.f31902e = new C7414b();
        this.f31903f = config;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m16136a(C1189f c1189f, AbstractC9529c abstractC9529c) throws Throwable {
        C7610m0 c7610m0;
        C7414b c7414b;
        Throwable th2;
        Mutex mutex;
        Mutex mutex2;
        if (abstractC9529c instanceof C7610m0) {
            c7610m0 = (C7610m0) abstractC9529c;
            int i11 = c7610m0.f31880M;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7610m0.f31880M = i11 - Integer.MIN_VALUE;
            } else {
                c7610m0 = new C7610m0(this, abstractC9529c);
            }
        } else {
            c7610m0 = new C7610m0(this, abstractC9529c);
        }
        Object obj = c7610m0.f31878H;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c7610m0.f31880M;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(obj);
                c7610m0.f31881e = this;
                c7610m0.f31882f = c1189f;
                C7414b c7414b2 = this.f31902e;
                c7610m0.f31883s = c7414b2;
                c7610m0.f31880M = 1;
                Object objMo14314a = c7414b2.mo14314a(c7610m0);
                c7414b = c7414b2;
                if (objMo14314a != enumC9174a) {
                }
                return enumC9174a;
            }
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex = (Mutex) c7610m0.f31881e;
                try {
                    AbstractC11267qe.m20542b(obj);
                    mutex = mutex;
                    Unit unit = Unit.f28134a;
                    mutex.mo14315d(null);
                    return unit;
                } catch (Throwable th3) {
                    th2 = th3;
                    mutex2 = mutex;
                    mutex2.mo14315d(null);
                    throw th2;
                }
            }
            C7414b c7414b3 = c7610m0.f31883s;
            c1189f = c7610m0.f31882f;
            C7612n0 c7612n0 = (C7612n0) c7610m0.f31881e;
            AbstractC11267qe.m20542b(obj);
            c7414b = c7414b3;
            this = c7612n0;
            c7610m0.f31881e = c7414b;
            c7610m0.f31882f = null;
            c7610m0.f31883s = null;
            c7610m0.f31880M = 2;
            if (this.m16143h(c1189f, c7610m0) != enumC9174a) {
                mutex = c7414b;
                Unit unit2 = Unit.f28134a;
                mutex.mo14315d(null);
                return unit2;
            }
            return enumC9174a;
        } catch (Throwable th4) {
            th2 = th4;
            mutex2 = c7414b;
            mutex2.mo14315d(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m16137b(String str, Attestation attestation, AbstractC9529c abstractC9529c) {
        C7601j0 c7601j0;
        Object objM20541a;
        if (abstractC9529c instanceof C7601j0) {
            c7601j0 = (C7601j0) abstractC9529c;
            int i11 = c7601j0.f31830s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7601j0.f31830s = i11 - Integer.MIN_VALUE;
            } else {
                c7601j0 = new C7601j0(this, abstractC9529c);
            }
        } else {
            c7601j0 = new C7601j0(this, abstractC9529c);
        }
        Object objM17785E = c7601j0.f31828e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c7601j0.f31830s;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(objM17785E);
                if (m16142g()) {
                    ArrayList arrayListM20327a = AbstractC10962ac.m20327a(AbstractC7333p.m15779i(attestation));
                    C8642l c8642l = this.f31899b;
                    String strM22577j = this.f31898a.m22577j(arrayListM20327a);
                    AbstractC6405j.m14277e(strM22577j, "toJson(...)");
                    String strM21227a = AbstractC11869s.m21227a(strM22577j);
                    c7601j0.f31830s = 1;
                    objM17785E = c8642l.m17785E(str, strM21227a, c7601j0);
                    if (objM17785E == enumC9174a) {
                        return enumC9174a;
                    }
                }
                return Unit.f28134a;
            }
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objM17785E);
            objM20541a = new Integer(((Number) objM17785E).intValue());
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            AbstractC2834b.m8480A("Failed to record served attestation: ", thM14262a.getMessage(), "SpacTransparencyReportRepository", thM14262a);
        }
        return Unit.f28134a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: c */
    public final Object m16138c(String str, String str2, Integer num, AbstractC9529c abstractC9529c) {
        C7598i0 c7598i0;
        Object objM20541a;
        if (abstractC9529c instanceof C7598i0) {
            c7598i0 = (C7598i0) abstractC9529c;
            int i11 = c7598i0.f31813s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7598i0.f31813s = i11 - Integer.MIN_VALUE;
            } else {
                c7598i0 = new C7598i0(this, abstractC9529c);
            }
        } else {
            c7598i0 = new C7598i0(this, abstractC9529c);
        }
        C7598i0 c7598i1 = c7598i0;
        Object objM17781A = c7598i1.f31811e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c7598i1.f31813s;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(objM17781A);
                if (m16142g()) {
                    C8642l c8642l = this.f31899b;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    c7598i1.f31813s = 1;
                    objM17781A = c8642l.m17781A(str, jCurrentTimeMillis, "FAILED", num, str2, c7598i1);
                    if (objM17781A == enumC9174a) {
                        return enumC9174a;
                    }
                }
                return Unit.f28134a;
            }
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objM17781A);
            objM20541a = new Integer(((Number) objM17781A).intValue());
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            AbstractC2834b.m8480A("Failed to record SPAC transparency report failure: ", thM14262a.getMessage(), "SpacTransparencyReportRepository", thM14262a);
        }
        return Unit.f28134a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00ab, code lost:
    
        if (r1 == r5) goto L29;
     */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m16139d(String str, String str2, String str3, String str4, boolean z9, Map map, Map map2, AbstractC9529c abstractC9529c) {
        C7604k0 c7604k0;
        Object objM20541a;
        C7612n0 c7612n0 = this;
        Unit unit = Unit.f28134a;
        if (abstractC9529c instanceof C7604k0) {
            c7604k0 = (C7604k0) abstractC9529c;
            int i11 = c7604k0.f31843H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7604k0.f31843H = i11 - Integer.MIN_VALUE;
            } else {
                c7604k0 = new C7604k0(c7612n0, abstractC9529c);
            }
        } else {
            c7604k0 = new C7604k0(c7612n0, abstractC9529c);
        }
        Object objM17802r = c7604k0.f31845f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c7604k0.f31843H;
        try {
            if (i12 != 0) {
                if (i12 == 1) {
                    c7612n0 = c7604k0.f31844e;
                    AbstractC11267qe.m20542b(objM17802r);
                } else {
                    if (i12 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(objM17802r);
                }
                objM20541a = new Integer(((Number) objM17802r).intValue());
                Throwable thM14262a = Result.m14262a(objM20541a);
                if (thM14262a != null) {
                    AbstractC2834b.m8480A("Failed to record SPAC transparency report start: ", thM14262a.getMessage(), "SpacTransparencyReportRepository", thM14262a);
                }
                return unit;
            }
            AbstractC11267qe.m20542b(objM17802r);
            if (c7612n0.m16142g()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                C8642l c8642l = c7612n0.f31899b;
                String strM22577j = c7612n0.f31898a.m22577j(map);
                AbstractC6405j.m14277e(strM22577j, "toJson(...)");
                String strM21227a = AbstractC11869s.m21227a(strM22577j);
                String strM22577j2 = c7612n0.f31898a.m22577j(map2);
                AbstractC6405j.m14277e(strM22577j2, "toJson(...)");
                SpacTransparencyReportLogModel spacTransparencyReportLogModel = new SpacTransparencyReportLogModel(str, jCurrentTimeMillis, null, str2, str3, str4, z9, "PRIVATE_CLOUD_COMPUTE", strM21227a, AbstractC11869s.m21227a(strM22577j2), "STARTED", null, null, AbstractC11869s.m21227a("[]"));
                c7604k0.f31844e = c7612n0;
                c7604k0.f31843H = 1;
                if (c8642l.m17805x(spacTransparencyReportLogModel, c7604k0) == enumC9174a) {
                }
                return enumC9174a;
            }
            return unit;
            C8642l c8642l2 = c7612n0.f31899b;
            int i13 = c7612n0.f31903f.f5065c;
            c7604k0.f31844e = null;
            c7604k0.f31843H = 2;
            objM17802r = c8642l2.m17802r(i13, c7604k0);
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: e */
    public final Object m16140e(String str, AbstractC9529c abstractC9529c) {
        C7607l0 c7607l0;
        Object objM20541a;
        if (abstractC9529c instanceof C7607l0) {
            c7607l0 = (C7607l0) abstractC9529c;
            int i11 = c7607l0.f31860s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7607l0.f31860s = i11 - Integer.MIN_VALUE;
            } else {
                c7607l0 = new C7607l0(this, abstractC9529c);
            }
        } else {
            c7607l0 = new C7607l0(this, abstractC9529c);
        }
        C7607l0 c7607l1 = c7607l0;
        Object objM17782B = c7607l1.f31858e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c7607l1.f31860s;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(objM17782B);
                if (m16142g()) {
                    C8642l c8642l = this.f31899b;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    c7607l1.f31860s = 1;
                    objM17782B = c8642l.m17782B(str, jCurrentTimeMillis, "SUCCEEDED", c7607l1);
                    if (objM17782B == enumC9174a) {
                        return enumC9174a;
                    }
                }
                return Unit.f28134a;
            }
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objM17782B);
            objM20541a = new Integer(((Number) objM17782B).intValue());
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            AbstractC2834b.m8480A("Failed to record SPAC transparency report success: ", thM14262a.getMessage(), "SpacTransparencyReportRepository", thM14262a);
        }
        return Unit.f28134a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public final Object m16141f(AbstractC9529c abstractC9529c) {
        C7595h0 c7595h0;
        Object objM20541a;
        if (abstractC9529c instanceof C7595h0) {
            c7595h0 = (C7595h0) abstractC9529c;
            int i11 = c7595h0.f31799s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7595h0.f31799s = i11 - Integer.MIN_VALUE;
            } else {
                c7595h0 = new C7595h0(this, abstractC9529c);
            }
        } else {
            c7595h0 = new C7595h0(this, abstractC9529c);
        }
        Object objM17788H = c7595h0.f31797e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c7595h0.f31799s;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(objM17788H);
                C8642l c8642l = this.f31899b;
                c7595h0.f31799s = 1;
                objM17788H = c8642l.m17788H(c7595h0);
                if (objM17788H == enumC9174a) {
                    return enumC9174a;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(objM17788H);
            }
            objM20541a = new Integer(((Number) objM17788H).intValue());
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            AbstractC2834b.m8480A("Failed to clear SPAC transparency report: ", thM14262a.getMessage(), "SpacTransparencyReportRepository", thM14262a);
        }
        return Unit.f28134a;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m16142g() {
        C1189f c1189f = this.f31903f;
        return c1189f.f5063a && c1189f.f5064b > 0;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0141 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0109, code lost:
    
        if (r0.m16141f(r4) == r5) goto L66;
     */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [bp.f, np.n0] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m16143h(C1189f c1189f, AbstractC9529c abstractC9529c) {
        C7589f0 c7589f0;
        long j11;
        int i11;
        int i12;
        C7612n0 c7612n0;
        int i13;
        long j12;
        long j13;
        boolean z9;
        ?? r11;
        C7612n0 c7612n1;
        C1189f c1189f2 = c1189f;
        Unit unit = Unit.f28134a;
        if (abstractC9529c instanceof C7589f0) {
            c7589f0 = (C7589f0) abstractC9529c;
            int i14 = c7589f0.f31763V1;
            if ((i14 & Integer.MIN_VALUE) != 0) {
                c7589f0.f31763V1 = i14 - Integer.MIN_VALUE;
            } else {
                c7589f0 = new C7589f0(this, abstractC9529c);
            }
        } else {
            c7589f0 = new C7589f0(this, abstractC9529c);
        }
        Object obj = c7589f0.f31765Y;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i15 = c7589f0.f31763V1;
        if (i15 != 0) {
            if (i15 == 1) {
                i13 = c7589f0.f31764X;
                int i16 = c7589f0.f31762Q;
                j11 = 0;
                long j14 = c7589f0.f31760L;
                i11 = c7589f0.f31761M;
                long j15 = c7589f0.f31759H;
                z9 = c7589f0.f31769s;
                C1189f c1189f3 = c7589f0.f31768f;
                c7612n0 = c7589f0.f31767e;
                AbstractC11267qe.m20542b(obj);
                j13 = j14;
                j12 = j15;
                i12 = i16;
                c1189f2 = c1189f3;
            } else if (i15 == 2) {
                c7612n1 = c7589f0.f31767e;
                AbstractC11267qe.m20542b(obj);
                r11 = 0;
                c7589f0.f31767e = r11;
                c7589f0.f31768f = r11;
                c7589f0.f31763V1 = 3;
            } else {
                if (i15 != 3) {
                    if (i15 == 4) {
                        AbstractC11267qe.m20542b(obj);
                        return unit;
                    }
                    if (i15 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return unit;
                }
                AbstractC11267qe.m20542b(obj);
            }
            AbstractC4012c.m11453e("SpacTransparencyReportRepository", "Cleared all transparency report data (reporting disabled)");
            return unit;
        }
        j11 = 0;
        AbstractC11267qe.m20542b(obj);
        boolean z11 = c1189f2.f5063a;
        long j16 = c1189f2.f5064b;
        i11 = c1189f2.f5065c;
        if (j16 < 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17547h(j16, "retentionSeconds must not be negative, but was ").toString());
        }
        long j17 = C1189f.f5061d;
        if (j16 > j17) {
            StringBuilder sbM169u = AbstractC0073a.m169u(j17, "retentionSeconds must not exceed ", ", but was ");
            sbM169u.append(j16);
            throw new IllegalArgumentException(sbM169u.toString().toString());
        }
        if (i11 <= 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "maxCount must be positive, but was ").toString());
        }
        if (i11 > 500) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "maxCount must not exceed 500, but was ").toString());
        }
        long j18 = this.f31903f.f5064b;
        i12 = this.f31903f.f5065c;
        int i17 = (!z11 || j16 <= 0) ? 0 : 1;
        C0768l c0768l = new C0768l(this.f31900c);
        c7589f0.f31767e = this;
        c7589f0.f31768f = c1189f2;
        c7589f0.f31769s = z11;
        c7589f0.f31759H = j16;
        c7589f0.f31761M = i11;
        c7589f0.f31760L = j18;
        c7589f0.f31762Q = i12;
        c7589f0.f31764X = i17;
        c7589f0.f31763V1 = 1;
        if (c0768l.m2288a(c1189f2, c7589f0) != enumC9174a) {
            c7612n0 = this;
            i13 = i17;
            j12 = j16;
            j13 = j18;
            z9 = z11;
        }
        return enumC9174a;
        c7612n0.f31903f = c1189f2;
        AbstractC4012c.m11453e("SpacTransparencyReportRepository", "Transparency report config changed: enabled=" + z9 + ", retention=" + j12 + " secs, maxCount=" + i11);
        if (i13 == 0) {
            C6054f c6054f = c7612n0.f31901d;
            c7589f0.f31767e = c7612n0;
            r11 = 0;
            c7589f0.f31768f = null;
            c7589f0.f31763V1 = 2;
            if (c6054f.invoke(c7589f0) != enumC9174a) {
                c7612n1 = c7612n0;
                c7589f0.f31767e = r11;
                c7589f0.f31768f = r11;
                c7589f0.f31763V1 = 3;
            }
        } else {
            long j19 = j12;
            if (i13 != 0 && (j13 <= j11 || j19 < j13)) {
                c7589f0.f31767e = null;
                c7589f0.f31768f = null;
                c7589f0.f31763V1 = 4;
                if (c7612n0.m16144i(c7589f0) != enumC9174a) {
                    return unit;
                }
            } else {
                if (i13 == 0 || i11 >= i12) {
                    StringBuilder sbM169u2 = AbstractC0073a.m169u(j13, "Retention window extended from ", " to ");
                    sbM169u2.append(j19);
                    sbM169u2.append(" seconds, keeping existing records");
                    AbstractC4012c.m11453e("SpacTransparencyReportRepository", sbM169u2.toString());
                    return unit;
                }
                c7589f0.f31767e = null;
                c7589f0.f31768f = null;
                c7589f0.f31763V1 = 5;
                if (c7612n0.m16144i(c7589f0) != enumC9174a) {
                    return unit;
                }
            }
        }
        return enumC9174a;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: i */
    public final Object m16144i(AbstractC9529c abstractC9529c) {
        C7592g0 c7592g0;
        Object objM20541a;
        Throwable thM14262a;
        C1189f c1189f;
        int i11;
        C1189f c1189f2;
        Unit unit = Unit.f28134a;
        if (abstractC9529c instanceof C7592g0) {
            c7592g0 = (C7592g0) abstractC9529c;
            int i12 = c7592g0.f31784M;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c7592g0.f31784M = i12 - Integer.MIN_VALUE;
            } else {
                c7592g0 = new C7592g0(this, abstractC9529c);
            }
        } else {
            c7592g0 = new C7592g0(this, abstractC9529c);
        }
        Object obj = c7592g0.f31782H;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i13 = c7592g0.f31784M;
        try {
            if (i13 == 0) {
                AbstractC11267qe.m20542b(obj);
                C1189f c1189f3 = this.f31903f;
                if (c1189f3.f5063a && c1189f3.f5064b > 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - TimeUnit.SECONDS.toMillis(c1189f3.f5064b);
                    C8642l c8642l = this.f31899b;
                    c7592g0.f31785e = c1189f3;
                    c7592g0.f31786f = this;
                    c7592g0.f31784M = 1;
                    Object objM17804w = c8642l.m17804w(jCurrentTimeMillis, c7592g0);
                    if (objM17804w != enumC9174a) {
                        c1189f = c1189f3;
                        obj = objM17804w;
                    }
                    return enumC9174a;
                }
                return unit;
            }
            if (i13 == 1) {
                this = c7592g0.f31786f;
                c1189f = c7592g0.f31785e;
                AbstractC11267qe.m20542b(obj);
            } else {
                if (i13 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i11 = c7592g0.f31787s;
                c1189f2 = c7592g0.f31785e;
                AbstractC11267qe.m20542b(obj);
            }
            AbstractC4012c.m11453e("SpacTransparencyReportRepository", "Cleanup: deleted_older=" + i11 + " deleted_excess=" + ((Number) obj).intValue() + " retention=" + c1189f2.f5064b + " secs max_count=" + c1189f2.f5065c);
            objM20541a = unit;
            thM14262a = Result.m14262a(objM20541a);
            if (thM14262a != null) {
                AbstractC2834b.m8480A("Failed to cleanup old transparency report records: ", thM14262a.getMessage(), "SpacTransparencyReportRepository", thM14262a);
            }
            return unit;
            int iIntValue = ((Number) obj).intValue();
            C8642l c8642l2 = this.f31899b;
            int i14 = c1189f.f5065c;
            c7592g0.f31785e = c1189f;
            c7592g0.f31786f = null;
            c7592g0.f31787s = iIntValue;
            c7592g0.f31784M = 2;
            Object objM17802r = c8642l2.m17802r(i14, c7592g0);
            if (objM17802r != enumC9174a) {
                obj = objM17802r;
                i11 = iIntValue;
                c1189f2 = c1189f;
                AbstractC4012c.m11453e("SpacTransparencyReportRepository", "Cleanup: deleted_older=" + i11 + " deleted_excess=" + ((Number) obj).intValue() + " retention=" + c1189f2.f5064b + " secs max_count=" + c1189f2.f5065c);
                objM20541a = unit;
                thM14262a = Result.m14262a(objM20541a);
                if (thM14262a != null) {
                    AbstractC2834b.m8480A("Failed to cleanup old transparency report records: ", thM14262a.getMessage(), "SpacTransparencyReportRepository", thM14262a);
                }
                return unit;
            }
            return enumC9174a;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
    }
}
