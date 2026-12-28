package aq;

import androidx.room.C0624a0;
import bo.AbstractC1160i;
import bo.C1151d0;
import bo.C1154f;
import bo.C1158h;
import bo.C1164k;
import bo.C1166l;
import com.sec.spac.shaded.google.protobuf.AbstractC3458i;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.sync.Mutex;
import mp.C7291b;
import my.C7414b;
import p008a7.C0130f0;
import p008a7.C0154r0;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0903l1;
import p021ay.C0919r;
import p021ay.C0921r1;
import p036bq.C1194e;
import p036bq.EnumC1190a;
import p099dq.AbstractC4012c;
import p106dy.C4061j;
import p143f9.C4679l;
import p153fq.AbstractC4837f;
import p20.C8114d;
import p203hy.C5518c;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p257k3.AbstractC6317a;
import p376pp.C8243b;
import p376pp.C8245d;
import p376pp.C8246e;
import p403qr.AbstractC8618d;
import p403qr.C8610b;
import p403qr.C8642l;
import p403qr.C8660r;
import p474u9.AbstractC10326z6;
import p504vm.C10762a;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11960z6;
import p559xq.C12067g;
import p560xr.AbstractC12084g;
import p560xr.C12079b;
import p578y9.AbstractC12580pf;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: aq.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C0745o {

    /* JADX INFO: renamed from: A */
    public volatile C12079b f3585A;

    /* JADX INFO: renamed from: B */
    public final Object f3586B;

    /* JADX INFO: renamed from: C */
    public final AtomicBoolean f3587C;

    /* JADX INFO: renamed from: D */
    public final AtomicBoolean f3588D;

    /* JADX INFO: renamed from: E */
    public final AtomicBoolean f3589E;

    /* JADX INFO: renamed from: F */
    public final AtomicBoolean f3590F;

    /* JADX INFO: renamed from: G */
    public final AtomicBoolean f3591G;

    /* JADX INFO: renamed from: H */
    public final AtomicBoolean f3592H;

    /* JADX INFO: renamed from: I */
    public final AtomicBoolean f3593I;

    /* JADX INFO: renamed from: J */
    public final C1194e f3594J;

    /* JADX INFO: renamed from: a */
    public final C10762a f3595a;

    /* JADX INFO: renamed from: b */
    public final C8114d f3596b;

    /* JADX INFO: renamed from: c */
    public final String f3597c;

    /* JADX INFO: renamed from: d */
    public final C8642l f3598d;

    /* JADX INFO: renamed from: e */
    public final C4679l f3599e;

    /* JADX INFO: renamed from: f */
    public final C0724a0 f3600f;

    /* JADX INFO: renamed from: g */
    public final Duration f3601g;

    /* JADX INFO: renamed from: h */
    public final C0725b f3602h;

    /* JADX INFO: renamed from: i */
    public final C0919r f3603i;

    /* JADX INFO: renamed from: j */
    public final C0919r f3604j;

    /* JADX INFO: renamed from: k */
    public final C0919r f3605k;

    /* JADX INFO: renamed from: l */
    public final C0919r f3606l;

    /* JADX INFO: renamed from: m */
    public final C4061j f3607m;

    /* JADX INFO: renamed from: n */
    public final C4061j f3608n;

    /* JADX INFO: renamed from: o */
    public final ConcurrentLinkedDeque f3609o;

    /* JADX INFO: renamed from: p */
    public final ConcurrentHashMap f3610p;

    /* JADX INFO: renamed from: q */
    public final ConcurrentHashMap f3611q;

    /* JADX INFO: renamed from: r */
    public final ConcurrentHashMap f3612r;

    /* JADX INFO: renamed from: s */
    public final AtomicReference f3613s;

    /* JADX INFO: renamed from: t */
    public final ConcurrentLinkedDeque f3614t;

    /* JADX INFO: renamed from: u */
    public final ConcurrentHashMap.KeySetView f3615u;

    /* JADX INFO: renamed from: v */
    public final ConcurrentLinkedDeque f3616v;

    /* JADX INFO: renamed from: w */
    public final AtomicBoolean f3617w;

    /* JADX INFO: renamed from: x */
    public final AtomicBoolean f3618x;

    /* JADX INFO: renamed from: y */
    public final C7414b f3619y;

    /* JADX INFO: renamed from: z */
    public final C5518c f3620z;

    public C0745o(C10762a c10762a, C8114d c8114d, String model, C8642l attestationLocalDataSource, C4679l attestationKeyPolicyHandler, AbstractC3458i abstractC3458i, C0724a0 c0724a0, Duration requestTimeout, C0725b c0725b) {
        AbstractC6405j.m14278f(model, "model");
        AbstractC6405j.m14278f(attestationLocalDataSource, "attestationLocalDataSource");
        AbstractC6405j.m14278f(attestationKeyPolicyHandler, "attestationKeyPolicyHandler");
        AbstractC6405j.m14278f(requestTimeout, "requestTimeout");
        this.f3595a = c10762a;
        this.f3596b = c8114d;
        this.f3597c = model;
        this.f3598d = attestationLocalDataSource;
        this.f3599e = attestationKeyPolicyHandler;
        this.f3600f = c0724a0;
        this.f3601g = requestTimeout;
        this.f3602h = c0725b;
        this.f3603i = AbstractC0878d0.m2360b();
        this.f3604j = AbstractC0878d0.m2360b();
        this.f3605k = AbstractC0878d0.m2360b();
        this.f3606l = AbstractC0878d0.m2360b();
        this.f3607m = AbstractC10326z6.m19579a(-1, 6, null);
        this.f3608n = AbstractC10326z6.m19579a(-1, 6, null);
        this.f3610p = new ConcurrentHashMap();
        this.f3611q = new ConcurrentHashMap();
        this.f3612r = new ConcurrentHashMap();
        this.f3613s = new AtomicReference(null);
        this.f3614t = new ConcurrentLinkedDeque();
        this.f3615u = ConcurrentHashMap.newKeySet();
        this.f3616v = new ConcurrentLinkedDeque();
        this.f3617w = new AtomicBoolean(false);
        this.f3618x = new AtomicBoolean(false);
        this.f3619y = new C7414b();
        C0921r1 c0921r1M2363e = AbstractC0878d0.m2363e();
        C6237f c6237f = AbstractC0899k0.f3948a;
        this.f3620z = AbstractC0878d0.m2361c(AbstractC11960z6.m21366c(ExecutorC6236e.f27668c, c0921r1M2363e));
        this.f3586B = new Object();
        this.f3587C = new AtomicBoolean(false);
        this.f3588D = new AtomicBoolean(false);
        new AtomicLong(0L);
        new AtomicBoolean(false);
        new AtomicBoolean(false);
        new AtomicBoolean(false);
        this.f3589E = new AtomicBoolean(false);
        new AtomicBoolean(false);
        new AtomicBoolean(false);
        this.f3590F = new AtomicBoolean(false);
        this.f3591G = new AtomicBoolean(false);
        this.f3592H = new AtomicBoolean(false);
        this.f3593I = new AtomicBoolean(false);
        this.f3594J = new C1194e(0);
        EnumC1190a enumC1190a = EnumC1190a.f5066a;
        ArrayList<C1154f> arrayList = new ArrayList();
        Iterator it = ((HashMap) c10762a.f42939s).entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(C10762a.m20087u((Map.Entry) it.next()));
        }
        this.f3609o = new ConcurrentLinkedDeque(arrayList);
        for (C1154f c1154f : arrayList) {
            this.f3611q.put(c1154f.m2819w(), c1154f.m2818v());
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0060 A[Catch: Exception -> 0x003e, CancellationException -> 0x0162, TryCatch #2 {CancellationException -> 0x0162, Exception -> 0x003e, blocks: (B:13:0x0037, B:24:0x0058, B:26:0x0060, B:29:0x006e, B:31:0x0078, B:33:0x0092, B:34:0x0099, B:36:0x0100, B:38:0x0111, B:40:0x0124, B:20:0x004d), top: B:49:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:28:0x006c  */
    /* JADX WARN: Code duplicated, block: B:29:0x006e A[Catch: Exception -> 0x003e, CancellationException -> 0x0162, PHI: r3 r5
      0x006e: PHI (r3v3 ??) = (r3v18 ??), (r3v19 ??) binds: [B:27:0x006a, B:20:0x004d] A[DONT_GENERATE, DONT_INLINE]
      0x006e: PHI (r5v2 ??) = (r5v11 ??), (r5v12 ??) binds: [B:27:0x006a, B:20:0x004d] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {CancellationException -> 0x0162, Exception -> 0x003e, blocks: (B:13:0x0037, B:24:0x0058, B:26:0x0060, B:29:0x006e, B:31:0x0078, B:33:0x0092, B:34:0x0099, B:36:0x0100, B:38:0x0111, B:40:0x0124, B:20:0x004d), top: B:49:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0078 A[Catch: Exception -> 0x003e, CancellationException -> 0x0162, TryCatch #2 {CancellationException -> 0x0162, Exception -> 0x003e, blocks: (B:13:0x0037, B:24:0x0058, B:26:0x0060, B:29:0x006e, B:31:0x0078, B:33:0x0092, B:34:0x0099, B:36:0x0100, B:38:0x0111, B:40:0x0124, B:20:0x004d), top: B:49:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0092 A[Catch: Exception -> 0x003e, CancellationException -> 0x0162, TryCatch #2 {CancellationException -> 0x0162, Exception -> 0x003e, blocks: (B:13:0x0037, B:24:0x0058, B:26:0x0060, B:29:0x006e, B:31:0x0078, B:33:0x0092, B:34:0x0099, B:36:0x0100, B:38:0x0111, B:40:0x0124, B:20:0x004d), top: B:49:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0099 A[Catch: Exception -> 0x003e, CancellationException -> 0x0162, TryCatch #2 {CancellationException -> 0x0162, Exception -> 0x003e, blocks: (B:13:0x0037, B:24:0x0058, B:26:0x0060, B:29:0x006e, B:31:0x0078, B:33:0x0092, B:34:0x0099, B:36:0x0100, B:38:0x0111, B:40:0x0124, B:20:0x004d), top: B:49:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0100 A[Catch: Exception -> 0x003e, CancellationException -> 0x0162, TryCatch #2 {CancellationException -> 0x0162, Exception -> 0x003e, blocks: (B:13:0x0037, B:24:0x0058, B:26:0x0060, B:29:0x006e, B:31:0x0078, B:33:0x0092, B:34:0x0099, B:36:0x0100, B:38:0x0111, B:40:0x0124, B:20:0x004d), top: B:49:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0111 A[Catch: Exception -> 0x003e, CancellationException -> 0x0162, TryCatch #2 {CancellationException -> 0x0162, Exception -> 0x003e, blocks: (B:13:0x0037, B:24:0x0058, B:26:0x0060, B:29:0x006e, B:31:0x0078, B:33:0x0092, B:34:0x0099, B:36:0x0100, B:38:0x0111, B:40:0x0124, B:20:0x004d), top: B:49:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2, types: [kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r3v3, types: [kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r3v4, types: [kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1, types: [aq.o] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2, types: [aq.o] */
    /* JADX WARN: Type inference failed for: r5v3, types: [aq.o] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0130 -> B:14:0x003a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: a */
    public static final java.lang.Object m2267a(aq.C0745o r16, kotlin.jvm.functions.Function2 r17, su.AbstractC9529c r18) {
        /*
            Method dump skipped, instruction units count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: aq.C0745o.m2267a(aq.o, kotlin.jvm.functions.Function2, su.c):java.lang.Object");
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m2268f(C0745o c0745o, String str, int i11, int i12) {
        boolean z9 = (i12 & 2) == 0;
        if ((i12 & 4) != 0) {
            i11 = 800000;
        }
        c0745o.m2273e(i11, str, z9);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: n */
    public static final Object m2269n(C0745o c0745o, AbstractC9529c abstractC9529c) throws Throwable {
        C0735g c0735g;
        Mutex mutex;
        Mutex mutex2;
        if (abstractC9529c instanceof C0735g) {
            c0735g = (C0735g) abstractC9529c;
            int i11 = c0735g.f3543L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c0735g.f3543L = i11 - Integer.MIN_VALUE;
            } else {
                c0735g = new C0735g(c0745o, abstractC9529c);
            }
        } else {
            c0735g = new C0735g(c0745o, abstractC9529c);
        }
        Object obj = c0735g.f3546s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c0735g.f3543L;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(obj);
                C7414b c7414b = c0745o.f3619y;
                c0735g.f3544e = c0745o;
                c0735g.f3545f = c7414b;
                c0735g.f3543L = 1;
                Object objMo14314a = c7414b.mo14314a(c0735g);
                mutex = c7414b;
                if (objMo14314a != enumC9174a) {
                }
                return enumC9174a;
            }
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex2 = (Mutex) c0735g.f3544e;
                try {
                    AbstractC11267qe.m20542b(obj);
                    mutex2 = mutex2;
                    Unit unit = Unit.f28134a;
                    mutex2.mo14315d(null);
                    return unit;
                } catch (Throwable th2) {
                    mutex = mutex2;
                    th = th2;
                    mutex.mo14315d(null);
                    throw th;
                }
            }
            C7414b c7414b2 = c0735g.f3545f;
            C0745o c0745o2 = (C0745o) c0735g.f3544e;
            AbstractC11267qe.m20542b(obj);
            mutex = c7414b2;
            c0745o = c0745o2;
            c0735g.f3544e = mutex;
            c0735g.f3545f = null;
            c0735g.f3543L = 2;
            if (c0745o.m2284r(c0735g) != enumC9174a) {
                mutex2 = mutex;
                Unit unit2 = Unit.f28134a;
                mutex2.mo14315d(null);
                return unit2;
            }
            return enumC9174a;
        } catch (Throwable th3) {
            th = th3;
            mutex.mo14315d(null);
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final Object m2270b(C1151d0 c1151d0, ArrayList arrayList, C0750t c0750t, C0751u c0751u, C0755y c0755y) throws Throwable {
        long millis;
        Duration duration = AbstractC0747q.f3622a;
        Duration duration2 = this.f3601g;
        AbstractC6405j.m14278f(duration2, "<this>");
        if (duration2.isZero() || duration2.isNegative()) {
            throw new IllegalArgumentException("timeout must be positive");
        }
        if (duration2.compareTo(AbstractC0747q.f3622a) >= 0) {
            millis = Long.MAX_VALUE;
        } else {
            millis = duration2.toMillis();
            if (millis < 1) {
                millis = 1;
            }
        }
        Object objM2271c = m2271c(c1151d0, arrayList, C8660r.m17824a(millis, TimeUnit.MILLISECONDS), c0750t, c0751u, c0755y);
        return objM2271c == EnumC9174a.COROUTINE_SUSPENDED ? objM2271c : Unit.f28134a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x011b, code lost:
    
        if (r0 == r7) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0137, code lost:
    
        if (r0 == r7) goto L94;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.concurrent.atomic.AtomicBoolean] */
    /* JADX WARN: Type inference failed for: r1v15, types: [aq.o] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m2271c(C1151d0 c1151d0, ArrayList arrayList, C8660r c8660r, C0750t c0750t, C0751u c0751u, AbstractC9529c abstractC9529c) throws Throwable {
        C0739i c0739i;
        C0745o c0745o;
        C0745o c0745o2;
        C0745o c0745o3;
        C0745o c0745o4;
        C0745o c0745o5;
        C0745o c0745o6;
        Throwable th2;
        CancellationException e2;
        C0745o c0745o7;
        C0745o c0745o8 = this.f3587C;
        if (abstractC9529c instanceof C0739i) {
            c0739i = (C0739i) abstractC9529c;
            int i11 = c0739i.f3555L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c0739i.f3555L = i11 - Integer.MIN_VALUE;
            } else {
                c0739i = new C0739i(this, abstractC9529c);
            }
        } else {
            c0739i = new C0739i(this, abstractC9529c);
        }
        C0739i c0739i2 = c0739i;
        Object obj = c0739i2.f3558s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c0739i2.f3555L;
        Unit unit = Unit.f28134a;
        try {
            try {
                if (i12 != 0) {
                    if (i12 == 1) {
                        unit = (Unit) c0739i2.f3557f;
                        c0745o2 = c0739i2.f3556e;
                        try {
                            AbstractC11267qe.m20542b(obj);
                            c0745o2.m2272d();
                            return unit;
                        } catch (Throwable th3) {
                            th = th3;
                            c0745o = c0745o2;
                            c0745o.m2272d();
                            throw th;
                        }
                    }
                    if (i12 == 2) {
                        unit = (Unit) c0739i2.f3557f;
                        c0745o5 = c0739i2.f3556e;
                        try {
                            AbstractC11267qe.m20542b(obj);
                            c0745o5.m2272d();
                            return unit;
                        } catch (Throwable th4) {
                            th = th4;
                            c0745o4 = c0745o5;
                            c0745o4.m2272d();
                            throw th;
                        }
                    }
                    if (i12 == 3) {
                        C0745o c0745o9 = c0739i2.f3556e;
                        try {
                            AbstractC11267qe.m20542b(obj);
                            c0745o3 = c0745o9;
                            c0739i2.f3556e = c0745o3;
                            c0739i2.f3555L = 4;
                            Object objM2285s = c0745o3.m2285s(c0739i2);
                            c0745o8 = c0745o3;
                        } catch (CancellationException e11) {
                            e2 = e11;
                            c0745o6 = c0745o9;
                            try {
                                c0745o6.m2276i("Request cancelled");
                                throw e2;
                            } catch (Throwable th5) {
                                th = th5;
                                th2 = th;
                                c0739i2.f3556e = c0745o6;
                                c0739i2.f3557f = th2;
                                c0739i2.f3555L = 5;
                                Object objM2285s2 = c0745o6.m2285s(c0739i2);
                                c0745o7 = c0745o6;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            c0745o6 = c0745o9;
                            th2 = th;
                            c0739i2.f3556e = c0745o6;
                            c0739i2.f3557f = th2;
                            c0739i2.f3555L = 5;
                            Object objM2285s3 = c0745o6.m2285s(c0739i2);
                            c0745o7 = c0745o6;
                        }
                    } else {
                        if (i12 != 4) {
                            if (i12 != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            th2 = (Throwable) c0739i2.f3557f;
                            C0745o c0745o10 = c0739i2.f3556e;
                            AbstractC11267qe.m20542b(obj);
                            c0745o7 = c0745o10;
                            c0745o7.m2272d();
                            throw th2;
                        }
                        C0745o c0745o11 = c0739i2.f3556e;
                        AbstractC11267qe.m20542b(obj);
                        c0745o8 = c0745o11;
                    }
                    c0745o8.m2272d();
                    return unit;
                }
                AbstractC11267qe.m20542b(obj);
                String str = (String) AbstractC4837f.f23190a.get();
                try {
                    if (c0745o8.get()) {
                        try {
                            c0739i2.f3556e = this;
                            c0739i2.f3557f = unit;
                            c0739i2.f3555L = 1;
                            if (m2285s(c0739i2) != enumC9174a) {
                                c0745o2 = this;
                                c0745o2.m2272d();
                                return unit;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            c0745o = this;
                            c0745o.m2272d();
                            throw th;
                        }
                    } else {
                        m2279l(c0750t, c0751u, c8660r);
                        if (c0745o8.get()) {
                            m2282p("Request cancelled");
                            try {
                                c0739i2.f3556e = this;
                                c0739i2.f3557f = unit;
                                c0739i2.f3555L = 2;
                                if (m2285s(c0739i2) != enumC9174a) {
                                    c0745o5 = this;
                                    c0745o5.m2272d();
                                    return unit;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                c0745o4 = this;
                                c0745o4.m2272d();
                                throw th;
                            }
                        } else {
                            C1164k c1164kM2834w = C1166l.m2834w();
                            c1164kM2834w.m10468c();
                            C1166l.m2831t((C1166l) c1164kM2834w.f19181b, c1151d0);
                            m2280m((C1166l) c1164kM2834w.m10466a());
                            C6237f c6237f = AbstractC0899k0.f3948a;
                            ExecutorC6236e executorC6236e = ExecutorC6236e.f27668c;
                            C0740j c0740j = new C0740j(str, this, c0750t, arrayList, (Continuation) null);
                            c0739i2.f3556e = this;
                            c0739i2.f3555L = 3;
                            if (AbstractC0878d0.m2355M(executorC6236e, c0740j, c0739i2) != enumC9174a) {
                                c0745o3 = this;
                                c0739i2.f3556e = c0745o3;
                                c0739i2.f3555L = 4;
                                Object objM2285s4 = c0745o3.m2285s(c0739i2);
                                c0745o8 = c0745o3;
                            }
                        }
                    }
                } catch (CancellationException e12) {
                    e2 = e12;
                    c0745o6 = this;
                    c0745o6.m2276i("Request cancelled");
                    throw e2;
                } catch (Throwable th9) {
                    th = th9;
                    c0745o6 = this;
                    th2 = th;
                    c0739i2.f3556e = c0745o6;
                    c0739i2.f3557f = th2;
                    c0739i2.f3555L = 5;
                    Object objM2285s5 = c0745o6.m2285s(c0739i2);
                    c0745o7 = c0745o6;
                }
                return enumC9174a;
            } catch (Throwable th10) {
                c0745o8.m2272d();
                throw th10;
            }
        } catch (Throwable th11) {
            c0745o7.m2272d();
            throw th11;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m2272d() {
        try {
            this.f3607m.mo11472b(null);
            this.f3608n.mo11472b(null);
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e11) {
            AbstractC6317a.m14177u("Error closing queueNotifier: ", e11.getMessage(), "GrpcStreamOrchestrator", null);
        }
        if (!this.f3587C.get()) {
            try {
                C12079b c12079b = this.f3585A;
                if (c12079b != null) {
                    c12079b.onCompleted();
                }
            } catch (CancellationException e12) {
                throw e12;
            } catch (Exception unused) {
                AbstractC4012c.m11452d("GrpcStreamOrchestrator", "error in closing stream", null);
            }
        }
        try {
            if (!this.f3603i.mo2411T()) {
                this.f3603i.mo2419e(null);
            }
            if (this.f3604j.mo2411T()) {
                return;
            }
            this.f3604j.mo2419e(null);
        } catch (CancellationException e13) {
            throw e13;
        } catch (Exception e14) {
            AbstractC6317a.m14177u("Error cancelling deferred: ", e14.getMessage(), "GrpcStreamOrchestrator", null);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m2273e(int i11, String str, boolean z9) {
        C0919r c0919r = this.f3603i;
        boolean zMo2411T = c0919r.mo2411T();
        Unit unit = Unit.f28134a;
        if (!zMo2411T) {
            if (z9) {
                c0919r.m2418d0(unit);
            } else {
                c0919r.mo2465L(new C8246e(i11, null, str));
            }
        }
        C0919r c0919r2 = this.f3604j;
        if (!c0919r2.mo2411T()) {
            if (z9 || c0919r.mo2411T()) {
                c0919r2.m2418d0(unit);
            } else {
                c0919r2.mo2465L(new C8245d(str, i11, 0));
            }
        }
        this.f3607m.mo11473c(unit);
    }

    /* JADX INFO: renamed from: g */
    public final void m2274g(AbstractC3458i abstractC3458i, AbstractC3458i abstractC3458i2) {
        Pair pair = (Pair) this.f3613s.get();
        if (pair != null && AbstractC6405j.m14274b(abstractC3458i, pair.f28131a) && AbstractC6405j.m14274b(abstractC3458i2, pair.f28132b)) {
            AbstractC4012c.m11453e("GrpcStreamOrchestrator", "Decryption key matches pending setup ack");
            this.f3590F.set(true);
            C0919r c0919r = this.f3603i;
            if (c0919r.mo2411T()) {
                return;
            }
            c0919r.m2418d0(Unit.f28134a);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m2275h(AbstractC3458i abstractC3458i, Function2 function2) {
        Pair pair;
        if (this.f3590F.get() || this.f3589E.get() || (pair = (Pair) this.f3613s.get()) == null || !AbstractC6405j.m14274b(pair.f28131a, abstractC3458i)) {
            return;
        }
        AbstractC4012c.m11452d("GrpcStreamOrchestrator", "Attestation recovery stalled for pending setup ack node; failing fast", null);
        m2277j(function2);
    }

    /* JADX INFO: renamed from: i */
    public final void m2276i(String reason) {
        AbstractC6405j.m14278f(reason, "reason");
        if (this.f3587C.compareAndSet(false, true)) {
            AbstractC4012c.m11453e("GrpcStreamOrchestrator", "Cancelling Invoke call: ".concat(reason));
            C0919r c0919r = this.f3606l;
            Unit unit = Unit.f28134a;
            c0919r.m2418d0(unit);
            m2268f(this, reason, 0, 4);
            this.f3607m.mo11473c(unit);
        }
        m2282p(reason);
    }

    /* JADX INFO: renamed from: j */
    public final void m2277j(Function2 function2) {
        AbstractC4012c.m11452d("GrpcStreamOrchestrator", "No valid attestation bundle or key was accepted before stream completion", null);
        if (!this.f3593I.get()) {
            m2278k(function2, "E2EE Bundle verification failed", 800008);
        }
        this.f3589E.set(true);
        m2286t();
        m2268f(this, "E2EE Bundle verification failed", 0, 4);
    }

    /* JADX INFO: renamed from: k */
    public final void m2278k(Function2 function2, String str, int i11) {
        this.f3593I.set(true);
        if (function2 != null) {
            function2.invoke(str, Integer.valueOf(i11));
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m2279l(Function2 function2, Function0 function0, C8660r c8660r) {
        C1158h c1158hM21495v;
        Unit unit;
        C7291b c7291b = new C7291b();
        c7291b.f30832f = new C0624a0(4, this);
        C0729d c0729d = new C0729d(this, function2, 0);
        C0729d c0729d2 = new C0729d(this, function2, 1);
        C0729d c0729d3 = new C0729d(this, function2, 2);
        C0130f0 c0130f0 = new C0130f0(this, function2, function0, 1);
        C0729d c0729d4 = new C0729d(this, function2, 3);
        c7291b.f30827a = c0729d;
        c7291b.f30828b = c0729d2;
        c7291b.f30829c = c0729d3;
        c7291b.f30830d = c0130f0;
        c7291b.f30831e = c0729d4;
        synchronized (C12067g.f45921a) {
            c1158hM21495v = C12067g.m21495v();
        }
        if (c8660r == null) {
            throw new IllegalStateException("Required value was null.");
        }
        AbstractC8618d abstractC8618d = (AbstractC8618d) c1158hM21495v.f19914b;
        C8610b c8610bM17686d = ((C8610b) c1158hM21495v.f19915c).m17686d(c8660r);
        AbstractC12580pf.m22112i(abstractC8618d, "channel");
        C12079b c12079bM21519a = AbstractC12084g.m21519a(abstractC8618d.mo15618w(AbstractC1160i.m2829b(), c8610bM17686d), c7291b);
        if (this.f3585A == null) {
            try {
                synchronized (this.f3586B) {
                    this.f3585A = c12079bM21519a;
                    unit = Unit.f28134a;
                }
                this.f3608n.mo11473c(unit);
            } catch (Throwable th2) {
                AbstractC11267qe.m20541a(th2);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final boolean m2280m(C1166l c1166l) {
        C12079b c12079b = this.f3585A;
        boolean z9 = false;
        if (c12079b == null) {
            AbstractC4012c.m11453e("GrpcStreamOrchestrator", "Stream observer is null");
            return false;
        }
        synchronized (this.f3586B) {
            try {
                c12079b.onNext(c1166l);
                z9 = true;
            } catch (IllegalStateException e2) {
                AbstractC4012c.m11452d("GrpcStreamOrchestrator", "Stream closed: " + e2.getMessage(), null);
            }
        }
        return z9;
    }

    /* JADX INFO: renamed from: o */
    public final void m2281o(AbstractC3458i abstractC3458i, AbstractC3458i abstractC3458i2) {
        Pair pair = new Pair(abstractC3458i, abstractC3458i2);
        Continuation continuation = null;
        if (!AbstractC6405j.m14274b(this.f3611q.get(abstractC3458i), abstractC3458i2)) {
            AbstractC4012c.m11454f("GrpcStreamOrchestrator", "Ignoring unrecognized SetupAck for policy accounting", null);
            return;
        }
        if (!this.f3615u.add(pair)) {
            AbstractC4012c.m11454f("GrpcStreamOrchestrator", "Ignoring duplicate SetupAck for policy accounting", null);
            return;
        }
        this.f3616v.addLast(new Pair(abstractC3458i, abstractC3458i2));
        if (this.f3617w.get()) {
            AbstractC0878d0.m2345C(this.f3620z, null, null, new C0742l(this, continuation, 2), 3);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m2282p(String str) {
        synchronized (this.f3586B) {
            try {
                C12079b c12079b = this.f3585A;
                if (c12079b == null) {
                    return;
                }
                if (this.f3588D.compareAndSet(false, true)) {
                    try {
                        c12079b.f45980b.mo12614h(str, new C8243b(str, 0, (byte) 0));
                    } catch (Exception e2) {
                        AbstractC4012c.m11452d("GrpcStreamOrchestrator", "Error cancelling gRPC call: " + e2.getMessage(), e2);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m2283q(String str, Function2 function2) {
        if (this.f3589E.compareAndSet(false, true)) {
            AbstractC4012c.m11452d("GrpcStreamOrchestrator", str, null);
            if (!this.f3593I.get()) {
                m2278k(function2, str, 800100);
            }
            m2273e(800100, str, true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0054 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x0080  */
    /* JADX WARN: Code duplicated, block: B:39:0x00af  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00af -> B:25:0x0048). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: r */
    public final java.lang.Object m2284r(su.AbstractC9529c r14) {
        /*
            r13 = this;
            boolean r0 = r14 instanceof aq.C0737h
            if (r0 == 0) goto L13
            r0 = r14
            aq.h r0 = (aq.C0737h) r0
            int r1 = r0.f3550M
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f3550M = r1
            goto L18
        L13:
            aq.h r0 = new aq.h
            r0.<init>(r13, r14)
        L18:
            java.lang.Object r14 = r0.f3548H
            ru.a r1 = ru.EnumC9174a.COROUTINE_SUSPENDED
            int r2 = r0.f3550M
            r3 = 2
            java.lang.String r4 = "GrpcStreamOrchestrator"
            r5 = 1
            if (r2 == 0) goto L45
            if (r2 == r5) goto L39
            if (r2 != r3) goto L31
            aq.o r13 = r0.f3551e
            p522w9.AbstractC11267qe.m20542b(r14)     // Catch: java.lang.Exception -> L2e java.util.concurrent.CancellationException -> Lbe
            goto L48
        L2e:
            r14 = move-exception
            goto Lb4
        L31:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L39:
            com.sec.spac.shaded.google.protobuf.i r13 = r0.f3553s
            com.sec.spac.shaded.google.protobuf.i r2 = r0.f3552f
            aq.o r6 = r0.f3551e
            p522w9.AbstractC11267qe.m20542b(r14)     // Catch: java.lang.Exception -> L43 java.util.concurrent.CancellationException -> Lc0
            goto L93
        L43:
            r14 = move-exception
            goto L8a
        L45:
            p522w9.AbstractC11267qe.m20542b(r14)
        L48:
            java.util.concurrent.ConcurrentLinkedDeque r14 = r13.f3616v
            java.lang.Object r14 = r14.pollFirst()
            kotlin.Pair r14 = (kotlin.Pair) r14
            kotlin.Unit r2 = kotlin.Unit.f28134a
            if (r14 != 0) goto L55
            return r2
        L55:
            java.lang.Object r6 = r14.f28131a
            com.sec.spac.shaded.google.protobuf.i r6 = (com.sec.spac.shaded.google.protobuf.AbstractC3458i) r6
            java.lang.Object r14 = r14.f28132b
            com.sec.spac.shaded.google.protobuf.i r14 = (com.sec.spac.shaded.google.protobuf.AbstractC3458i) r14
            aq.a0 r7 = r13.f3600f     // Catch: java.lang.Exception -> L84 java.util.concurrent.CancellationException -> Lc0
            byte[] r8 = r6.m10584v()     // Catch: java.lang.Exception -> L84 java.util.concurrent.CancellationException -> Lc0
            byte[] r9 = r14.m10584v()     // Catch: java.lang.Exception -> L84 java.util.concurrent.CancellationException -> Lc0
            java.util.concurrent.ConcurrentHashMap r10 = r13.f3612r     // Catch: java.lang.Exception -> L84 java.util.concurrent.CancellationException -> Lc0
            kotlin.Pair r11 = new kotlin.Pair     // Catch: java.lang.Exception -> L84 java.util.concurrent.CancellationException -> Lc0
            r11.<init>(r6, r14)     // Catch: java.lang.Exception -> L84 java.util.concurrent.CancellationException -> Lc0
            java.lang.Object r10 = r10.get(r11)     // Catch: java.lang.Exception -> L84 java.util.concurrent.CancellationException -> Lc0
            r0.f3551e = r13     // Catch: java.lang.Exception -> L84 java.util.concurrent.CancellationException -> Lc0
            r0.f3552f = r6     // Catch: java.lang.Exception -> L84 java.util.concurrent.CancellationException -> Lc0
            r0.f3553s = r14     // Catch: java.lang.Exception -> L84 java.util.concurrent.CancellationException -> Lc0
            r0.f3550M = r5     // Catch: java.lang.Exception -> L84 java.util.concurrent.CancellationException -> Lc0
            r7.mo373f(r8, r9, r10, r0)     // Catch: java.lang.Exception -> L84 java.util.concurrent.CancellationException -> Lc0
            if (r2 != r1) goto L80
            goto Lae
        L80:
            r2 = r6
            r6 = r13
            r13 = r14
            goto L93
        L84:
            r2 = move-exception
            r12 = r6
            r6 = r13
            r13 = r14
            r14 = r2
            r2 = r12
        L8a:
            java.lang.String r7 = r14.getMessage()
            java.lang.String r8 = "Failed to record served node: "
            p257k3.AbstractC6317a.m14176t(r8, r7, r4, r14)
        L93:
            f9.l r14 = r6.f3599e     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Lbe
            java.lang.String r7 = r6.f3597c     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Lbe
            r2.m10584v()     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Lbe
            byte[] r13 = r13.m10584v()     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Lbe
            r0.f3551e = r6     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Lbe
            r2 = 0
            r0.f3552f = r2     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Lbe
            r0.f3553s = r2     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Lbe
            r0.f3550M = r3     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Lbe
            r2 = 0
            java.lang.Object r13 = r14.m12158w(r7, r13, r2, r0)     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Lbe
            if (r13 != r1) goto Laf
        Lae:
            return r1
        Laf:
            r13 = r6
            goto L48
        Lb1:
            r13 = move-exception
            r14 = r13
            r13 = r6
        Lb4:
            java.lang.String r2 = r14.getMessage()
            java.lang.String r6 = "Failed to apply attestation key policy: "
            p257k3.AbstractC6317a.m14176t(r6, r2, r4, r14)
            goto L48
        Lbe:
            r13 = move-exception
            throw r13
        Lc0:
            r13 = move-exception
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: aq.C0745o.m2284r(su.c):java.lang.Object");
    }

    /* JADX INFO: renamed from: s */
    public final Object m2285s(C0739i c0739i) throws Throwable {
        Object objM2355M = AbstractC0878d0.m2355M(C0903l1.f3953b, new C0154r0(this, (Continuation) null, 3), c0739i);
        return objM2355M == EnumC9174a.COROUTINE_SUSPENDED ? objM2355M : Unit.f28134a;
    }

    /* JADX INFO: renamed from: t */
    public final void m2286t() {
        C0919r c0919r = this.f3605k;
        boolean zMo2411T = c0919r.mo2411T();
        Unit unit = Unit.f28134a;
        if (!zMo2411T) {
            c0919r.m2418d0(unit);
        }
        this.f3608n.mo11473c(unit);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006b A[Catch: Exception -> 0x00a5, CancellationException -> 0x00e5, TRY_LEAVE, TryCatch #0 {Exception -> 0x00a5, blocks: (B:25:0x0055, B:27:0x006b, B:35:0x00a7), top: B:48:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0078  */
    /* JADX WARN: Code duplicated, block: B:48:0x0055 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v3, types: [aq.o] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [aq.o] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [aq.o] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00b4 -> B:39:0x00b6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: u */
    public final java.lang.Object m2287u(su.AbstractC9529c r11) {
        /*
            Method dump skipped, instruction units count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: aq.C0745o.m2287u(su.c):java.lang.Object");
    }
}
