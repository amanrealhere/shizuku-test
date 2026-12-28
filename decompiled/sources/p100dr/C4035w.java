package p100dr;

import android.content.Context;
import com.sec.spac.internal.worker.FptRefreshWorker;
import com.sec.spac.internal.worker.LttRefreshWorker;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p004a3.AbstractC0073a;
import p008a7.C0120a0;
import p008a7.C0155s;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p099dq.AbstractC4012c;
import p187h7.C5349r;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11267qe;
import p559xq.C12073m;
import p578y9.AbstractC12490kf;
import p593yq.C12832l;
import p606z6.C13025a0;
import p606z6.C13027b0;
import p606z6.EnumC13024a;
import p606z6.EnumC13039h0;
import p606z6.EnumC13048m;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: dr.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C4035w {

    /* JADX INFO: renamed from: b */
    public static final C4035w f20891b = new C4035w(0);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20892a;

    public /* synthetic */ C4035w(int i11) {
        this.f20892a = i11;
    }

    /* JADX INFO: renamed from: c */
    public static String m11459c() {
        Object objM20541a;
        try {
            C12832l c12832l = C12832l.f47463a;
            objM20541a = C12832l.m22330z().m21511c();
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        if (Result.m14262a(objM20541a) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jNanoTime = System.nanoTime();
            StringBuilder sbM169u = AbstractC0073a.m169u(jCurrentTimeMillis, "fallback-", "-");
            sbM169u.append(jNanoTime);
            objM20541a = sbM169u.toString();
            AbstractC4012c.m11454f("TokenRefreshWorkScheduler", "Failed to read app instance id for renewal jitter; using fallback seed", null);
        }
        return (String) objM20541a;
    }

    /* JADX INFO: renamed from: d */
    public static final C13027b0 m11460d(long j11, C12073m c12073m, boolean z9) {
        C13025a0 c13025a0 = (C13025a0) ((C13025a0) new C13025a0(FptRefreshWorker.class).m22541e(FptRefreshWorker.f19151i)).m22542f(j11, TimeUnit.SECONDS);
        EnumC13024a enumC13024a = c12073m.f45956e;
        long j12 = c12073m.f45955d;
        TimeUnit timeUnit = TimeUnit.MINUTES;
        C13025a0 c13025a1 = (C13025a0) c13025a0.m22540d(enumC13024a, j12);
        if (z9) {
            EnumC13039h0 policy = EnumC13039h0.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
            AbstractC6405j.m14278f(policy, "policy");
            C5349r c5349r = c13025a1.f48209c;
            c5349r.f24786q = true;
            c5349r.f24787r = policy;
        }
        return (C13027b0) c13025a1.m22539a();
    }

    /* JADX INFO: renamed from: e */
    public static final C13027b0 m11461e(long j11, C12073m c12073m, boolean z9) {
        C13025a0 c13025a0 = (C13025a0) ((C13025a0) new C13025a0(LttRefreshWorker.class).m22541e(LttRefreshWorker.f19153i)).m22542f(j11, TimeUnit.SECONDS);
        EnumC13024a enumC13024a = c12073m.f45956e;
        long j12 = c12073m.f45955d;
        TimeUnit timeUnit = TimeUnit.MINUTES;
        C13025a0 c13025a1 = (C13025a0) c13025a0.m22540d(enumC13024a, j12);
        if (z9) {
            EnumC13039h0 policy = EnumC13039h0.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
            AbstractC6405j.m14278f(policy, "policy");
            C5349r c5349r = c13025a1.f48209c;
            c5349r.f24786q = true;
            c5349r.f24787r = policy;
        }
        return (C13027b0) c13025a1.m22539a();
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0088  */
    /* JADX WARN: Code duplicated, block: B:34:0x009f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: a */
    public Object m11462a(Context context, String str, long j11, boolean z9, Function1 function1, AbstractC9529c abstractC9529c) {
        C4033u c4033u;
        long j12;
        C0120a0 c0120a0M22000a;
        Function1 function2;
        String uniqueWorkName;
        Function1 function3;
        long j13;
        C0120a0 c0120a0;
        Unit unit;
        if (abstractC9529c instanceof C4033u) {
            c4033u = (C4033u) abstractC9529c;
            int i11 = c4033u.f20882Q;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c4033u.f20882Q = i11 - Integer.MIN_VALUE;
            } else {
                c4033u = new C4033u(this, abstractC9529c);
            }
        } else {
            c4033u = new C4033u(this, abstractC9529c);
        }
        Object obj = c4033u.f20880L;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c4033u.f20882Q;
        boolean z11 = true;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            j12 = j11 < 0 ? 0L : j11;
            c0120a0M22000a = AbstractC12490kf.m22000a(context);
            if (z9) {
                function2 = function1;
                uniqueWorkName = str;
            } else {
                c4033u.f20883e = str;
                c4033u.f20884f = function1;
                c4033u.f20885s = c0120a0M22000a;
                c4033u.f20879H = j12;
                c4033u.f20882Q = 1;
                C6237f c6237f = AbstractC0899k0.f3948a;
                Object objM2355M = AbstractC0878d0.m2355M(ExecutorC6236e.f27668c, new C4034v(0, j12, c0120a0M22000a, str, null), c4033u);
                if (objM2355M == enumC9174a) {
                    return enumC9174a;
                }
                function3 = function1;
                obj = objM2355M;
                uniqueWorkName = str;
                j13 = j12;
                c0120a0 = c0120a0M22000a;
            }
            z11 = false;
            function3 = function2;
            j13 = j12;
            c0120a0 = c0120a0M22000a;
            unit = Unit.f28134a;
            if (z11) {
                StringBuilder sbM19445k = AbstractC10177l0.m19445k("Keeping existing ", uniqueWorkName, " (fires sooner than ", j13);
                sbM19445k.append("s)");
                AbstractC4012c.m11453e("TokenRefreshWorkScheduler", sbM19445k.toString());
                return unit;
            }
            EnumC13048m existingWorkPolicy = EnumC13048m.REPLACE;
            C13027b0 request = (C13027b0) function3.invoke(new Long(j13));
            c0120a0.getClass();
            AbstractC6405j.m14278f(uniqueWorkName, "uniqueWorkName");
            AbstractC6405j.m14278f(existingWorkPolicy, "existingWorkPolicy");
            AbstractC6405j.m14278f(request, "request");
            new C0155s(c0120a0, uniqueWorkName, existingWorkPolicy, AbstractC7333p.m15779i(request), null).m383a();
            return unit;
        }
        if (i12 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j13 = c4033u.f20879H;
        c0120a0 = c4033u.f20885s;
        function3 = c4033u.f20884f;
        uniqueWorkName = c4033u.f20883e;
        AbstractC11267qe.m20542b(obj);
        if (!((Boolean) obj).booleanValue()) {
            c0120a0M22000a = c0120a0;
            function2 = function3;
            j12 = j13;
            z11 = false;
            function3 = function2;
            j13 = j12;
            c0120a0 = c0120a0M22000a;
        }
        unit = Unit.f28134a;
        if (z11) {
            StringBuilder sbM19445k2 = AbstractC10177l0.m19445k("Keeping existing ", uniqueWorkName, " (fires sooner than ", j13);
            sbM19445k2.append("s)");
            AbstractC4012c.m11453e("TokenRefreshWorkScheduler", sbM19445k2.toString());
            return unit;
        }
        EnumC13048m existingWorkPolicy2 = EnumC13048m.REPLACE;
        C13027b0 request2 = (C13027b0) function3.invoke(new Long(j13));
        c0120a0.getClass();
        AbstractC6405j.m14278f(uniqueWorkName, "uniqueWorkName");
        AbstractC6405j.m14278f(existingWorkPolicy2, "existingWorkPolicy");
        AbstractC6405j.m14278f(request2, "request");
        new C0155s(c0120a0, uniqueWorkName, existingWorkPolicy2, AbstractC7333p.m15779i(request2), null).m383a();
        return unit;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:165:0x037b
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:143)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:58)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: b */
    public java.lang.Object m11463b(android.content.Context r41, boolean r42, boolean r43, su.AbstractC9529c r44) {
        /*
            Method dump skipped, instruction units count: 1266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p100dr.C4035w.m11463b(android.content.Context, boolean, boolean, su.c):java.lang.Object");
    }
}
