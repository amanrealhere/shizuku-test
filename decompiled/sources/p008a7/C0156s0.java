package p008a7;

import ai.C0261d;
import android.content.Context;
import android.os.Trace;
import android.util.Log;
import androidx.work.Configuration;
import androidx.work.OverwritingInputMerger;
import androidx.work.WorkerExceptionInfo;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import aq.C0726b0;
import ca.ExecutorC1614l;
import cg.C1700b;
import com.samsung.android.app.C2114a;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.AbstractC6422a;
import kotlinx.coroutines.Job;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import p004a3.AbstractC0073a;
import p021ay.AbstractC0878d0;
import p021ay.C0873b1;
import p021ay.C0940y;
import p170g7.InterfaceC5089a;
import p187h7.C5334c;
import p187h7.C5349r;
import p187h7.C5351t;
import p187h7.C5354w;
import p213i7.AbstractC5653g;
import p213i7.C5660n;
import p252jy.C6237f;
import p258k6.AbstractC6327a;
import p405qu.InterfaceC8701e;
import p474u9.AbstractC10177l0;
import p474u9.AbstractC10319z;
import p499v8.C10725d;
import p522w9.AbstractC11001cd;
import p522w9.AbstractC11267qe;
import p578y9.AbstractC12365df;
import p606z6.AbstractC13054p;
import p606z6.AbstractC13064w;
import p606z6.AbstractC13065x;
import p606z6.C13035f0;
import p606z6.C13038h;
import p606z6.C13042j;
import p606z6.C13061t;
import p606z6.C13066y;
import p606z6.EnumC13047l0;
import p606z6.InterfaceC13052o;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: a7.s0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0156s0 {

    /* JADX INFO: renamed from: a */
    public final C5349r f440a;

    /* JADX INFO: renamed from: b */
    public final Context f441b;

    /* JADX INFO: renamed from: c */
    public final String f442c;

    /* JADX INFO: renamed from: d */
    public final C10725d f443d;

    /* JADX INFO: renamed from: e */
    public final C0726b0 f444e;

    /* JADX INFO: renamed from: f */
    public final Configuration f445f;

    /* JADX INFO: renamed from: g */
    public final C13042j f446g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC5089a f447h;

    /* JADX INFO: renamed from: i */
    public final WorkDatabase f448i;

    /* JADX INFO: renamed from: j */
    public final C5354w f449j;

    /* JADX INFO: renamed from: k */
    public final C5334c f450k;

    /* JADX INFO: renamed from: l */
    public final ArrayList f451l;

    /* JADX INFO: renamed from: m */
    public final String f452m;

    /* JADX INFO: renamed from: n */
    public final C0873b1 f453n;

    public C0156s0(C0138j0 c0138j0) {
        C5349r c5349r = (C5349r) c0138j0.f389f;
        this.f440a = c5349r;
        this.f441b = (Context) c0138j0.f391h;
        String str = c5349r.f24770a;
        this.f442c = str;
        this.f443d = (C10725d) c0138j0.f392i;
        this.f444e = (C0726b0) c0138j0.f386c;
        Configuration configuration = (Configuration) c0138j0.f385b;
        this.f445f = configuration;
        this.f446g = configuration.f3424d;
        this.f447h = (InterfaceC5089a) c0138j0.f387d;
        WorkDatabase workDatabase = (WorkDatabase) c0138j0.f388e;
        this.f448i = workDatabase;
        this.f449j = workDatabase.mo2143h();
        this.f450k = workDatabase.mo2137b();
        ArrayList arrayList = (ArrayList) c0138j0.f390g;
        this.f451l = arrayList;
        this.f452m = AbstractC0073a.m167s(AbstractC2834b.m8501r("Work [ id=", str, ", tags={ "), AbstractC7332o.m15727O(arrayList, ",", null, null, null, 62), " } ]");
        this.f453n = AbstractC0878d0.m2362d();
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0277  */
    /* JADX WARN: Code duplicated, block: B:7:0x0025  */
    /* JADX INFO: renamed from: a */
    public static final Object m384a(final C0156s0 c0156s0, AbstractC9529c abstractC9529c) {
        C0152q0 c0152q0;
        OverwritingInputMerger overwritingInputMerger;
        C13038h c13038h;
        String str;
        String str2;
        Configuration configuration;
        WorkerParameters workerParameters;
        String str3;
        CancellationException e2;
        String str4;
        C13066y c13066yM22547e;
        String strM19441g;
        String str5 = c0156s0.f452m;
        String id2 = c0156s0.f442c;
        C0726b0 c0726b0 = c0156s0.f444e;
        WorkDatabase workDatabase = c0156s0.f448i;
        Configuration configuration2 = c0156s0.f445f;
        C5349r c5349r = c0156s0.f440a;
        String str6 = c5349r.f24772c;
        if (abstractC9529c instanceof C0152q0) {
            c0152q0 = (C0152q0) abstractC9529c;
            int i11 = c0152q0.f419H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c0152q0.f419H = i11 - Integer.MIN_VALUE;
            } else {
                c0152q0 = new C0152q0(c0156s0, abstractC9529c);
            }
        } else {
            c0152q0 = new C0152q0(c0156s0, abstractC9529c);
        }
        Object objM2355M = c0152q0.f421f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c0152q0.f419H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM2355M);
            C13042j c13042j = configuration2.f3439s;
            C13042j c13042j2 = configuration2.f3425e;
            c13042j.getClass();
            boolean zM14184a = AbstractC6327a.m14184a();
            String str7 = c5349r.f24793x;
            if (zM14184a && str7 != null) {
                C13042j c13042j3 = configuration2.f3439s;
                int iHashCode = c5349r.hashCode();
                c13042j3.getClass();
                Trace.beginAsyncSection(AbstractC11001cd.m20352a(str7), iHashCode);
            }
            final int i13 = 0;
            if (((Boolean) workDatabase.runInTransaction(new Callable(c0156s0) { // from class: a7.h0

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C0156s0 f374b;

                {
                    this.f374b = c0156s0;
                }

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    switch (i13) {
                        case 0:
                            C0156s0 c0156s1 = this.f374b;
                            C5349r c5349r2 = c0156s1.f440a;
                            EnumC13047l0 enumC13047l0 = c5349r2.f24771b;
                            String str8 = c5349r2.f24772c;
                            EnumC13047l0 enumC13047l1 = EnumC13047l0.ENQUEUED;
                            if (enumC13047l0 != enumC13047l1) {
                                String str9 = AbstractC0160u0.f460a;
                                C13066y.m22547e().m22549a(str9, str8 + " is not in ENQUEUED state. Nothing more to do");
                                return Boolean.TRUE;
                            }
                            if (c5349r2.m12822c() || (c5349r2.f24771b == enumC13047l1 && c5349r2.f24780k > 0)) {
                                c0156s1.f446g.getClass();
                                if (System.currentTimeMillis() < c5349r2.m12821a()) {
                                    C13066y.m22547e().m22549a(AbstractC0160u0.f460a, "Delaying execution for " + str8 + " because it is being executed before schedule.");
                                    return Boolean.TRUE;
                                }
                            }
                            return Boolean.FALSE;
                        default:
                            C0156s0 c0156s2 = this.f374b;
                            C5354w c5354w = c0156s2.f449j;
                            String str10 = c0156s2.f442c;
                            boolean z9 = false;
                            if (c5354w.m12827d(str10) == EnumC13047l0.ENQUEUED) {
                                c5354w.m12833j(EnumC13047l0.RUNNING, str10);
                                ((Number) AbstractC10319z.m19575c(c5354w.f24803a, false, true, new C5351t(str10, 2))).intValue();
                                c5354w.m12834k(-256, str10);
                                z9 = true;
                            }
                            return Boolean.valueOf(z9);
                    }
                }
            })).booleanValue()) {
                return new C0144m0();
            }
            if (c5349r.m12822c()) {
                c13038h = c5349r.f24774e;
                str6 = str6;
                c0152q0 = c0152q0;
            } else {
                C13042j c13042j4 = configuration2.f3426f;
                String className = c5349r.f24773d;
                c13042j4.getClass();
                AbstractC6405j.m14278f(className, "className");
                String str8 = AbstractC13054p.f48211a;
                try {
                    Object objNewInstance = Class.forName(className).getDeclaredConstructor(null).newInstance(null);
                    AbstractC6405j.m14276d(objNewInstance, "null cannot be cast to non-null type androidx.work.InputMerger");
                    overwritingInputMerger = (OverwritingInputMerger) objNewInstance;
                } catch (Exception e11) {
                    C13066y.m22547e().m22552d(AbstractC13054p.f48211a, "Trouble instantiating ".concat(className), e11);
                    overwritingInputMerger = null;
                }
                if (overwritingInputMerger == null) {
                    String str9 = AbstractC0160u0.f460a;
                    C13066y.m22547e().m22551c(str9, "Could not create Input Merger " + c5349r.f24773d);
                    return new C0140k0();
                }
                List listM15779i = AbstractC7333p.m15779i(c5349r.f24774e);
                C5354w c5354w = c0156s0.f449j;
                c5354w.getClass();
                AbstractC6405j.m14278f(id2, "id");
                ArrayList arrayListM15744f0 = AbstractC7332o.m15744f0(listM15779i, (List) AbstractC10319z.m19575c(c5354w.f24803a, true, false, new C5351t(id2, 1)));
                C13035f0 c13035f0 = new C13035f0();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator it = arrayListM15744f0.iterator();
                while (it.hasNext()) {
                    Map mapUnmodifiableMap = Collections.unmodifiableMap(((C13038h) it.next()).f48186a);
                    AbstractC6405j.m14277e(mapUnmodifiableMap, "unmodifiableMap(...)");
                    linkedHashMap.putAll(mapUnmodifiableMap);
                }
                c13035f0.m22534a(linkedHashMap);
                c13038h = new C13038h((LinkedHashMap) c13035f0.f48176a);
                AbstractC12365df.m21892c(c13038h);
            }
            C13038h c13038h2 = c13038h;
            UUID uuidFromString = UUID.fromString(id2);
            ArrayList arrayList = c0156s0.f451l;
            Continuation continuation = null;
            C10725d c10725d = c0156s0.f443d;
            int i14 = c5349r.f24780k;
            int i15 = c5349r.f24789t;
            ExecutorService executorService = configuration2.f3421a;
            C6237f c6237f = configuration2.f3422b;
            C5660n c5660n = new C5660n(workDatabase, c0156s0.f447h, c0726b0);
            String str10 = str6;
            str = str5;
            final int i16 = 1;
            WorkerParameters workerParameters2 = new WorkerParameters(uuidFromString, c13038h2, arrayList, c10725d, i14, i15, executorService, c6237f, c0726b0, c13042j2, c5660n);
            try {
                AbstractC13065x abstractC13065xM22537a = c13042j2.m22537a(c0156s0.f441b, workerParameters2, str10);
                abstractC13065xM22537a.f48229d = true;
                InterfaceC8701e interfaceC8701eMo2090U = c0152q0.getContext().mo2090U(C0940y.f3999b);
                AbstractC6405j.m14275c(interfaceC8701eMo2090U);
                Job job = (Job) interfaceC8701eMo2090U;
                job.mo2405J(new C0136i0(abstractC13065xM22537a, zM14184a, str7, c0156s0));
                Object objRunInTransaction = workDatabase.runInTransaction((Callable<Object>) new Callable(c0156s0) { // from class: a7.h0

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ C0156s0 f374b;

                    {
                        this.f374b = c0156s0;
                    }

                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        switch (i16) {
                            case 0:
                                C0156s0 c0156s1 = this.f374b;
                                C5349r c5349r2 = c0156s1.f440a;
                                EnumC13047l0 enumC13047l0 = c5349r2.f24771b;
                                String str11 = c5349r2.f24772c;
                                EnumC13047l0 enumC13047l1 = EnumC13047l0.ENQUEUED;
                                if (enumC13047l0 != enumC13047l1) {
                                    String str12 = AbstractC0160u0.f460a;
                                    C13066y.m22547e().m22549a(str12, str11 + " is not in ENQUEUED state. Nothing more to do");
                                    return Boolean.TRUE;
                                }
                                if (c5349r2.m12822c() || (c5349r2.f24771b == enumC13047l1 && c5349r2.f24780k > 0)) {
                                    c0156s1.f446g.getClass();
                                    if (System.currentTimeMillis() < c5349r2.m12821a()) {
                                        C13066y.m22547e().m22549a(AbstractC0160u0.f460a, "Delaying execution for " + str11 + " because it is being executed before schedule.");
                                        return Boolean.TRUE;
                                    }
                                }
                                return Boolean.FALSE;
                            default:
                                C0156s0 c0156s2 = this.f374b;
                                C5354w c5354w2 = c0156s2.f449j;
                                String str13 = c0156s2.f442c;
                                boolean z9 = false;
                                if (c5354w2.m12827d(str13) == EnumC13047l0.ENQUEUED) {
                                    c5354w2.m12833j(EnumC13047l0.RUNNING, str13);
                                    ((Number) AbstractC10319z.m19575c(c5354w2.f24803a, false, true, new C5351t(str13, 2))).intValue();
                                    c5354w2.m12834k(-256, str13);
                                    z9 = true;
                                }
                                return Boolean.valueOf(z9);
                        }
                    }
                });
                AbstractC6405j.m14277e(objRunInTransaction, "runInTransaction(...)");
                if (((Boolean) objRunInTransaction).booleanValue() && !job.isCancelled()) {
                    InterfaceC13052o interfaceC13052o = workerParameters2.f3450h;
                    AbstractC6405j.m14277e(interfaceC13052o, "getForegroundUpdater(...)");
                    ExecutorC1614l executorC1614l = (ExecutorC1614l) c0726b0.f3522e;
                    AbstractC6405j.m14277e(executorC1614l, "getMainThreadExecutor(...)");
                    AbstractC6422a abstractC6422aM2376r = AbstractC0878d0.m2376r(executorC1614l);
                    try {
                        try {
                            str2 = str10;
                            configuration = configuration2;
                            try {
                                C0154r0 c0154r0 = new C0154r0(c0156s0, abstractC13065xM22537a, interfaceC13052o, continuation, 0);
                                C0152q0 c0152q1 = c0152q0;
                                c0152q1.f420e = workerParameters2;
                                c0152q1.f419H = 1;
                                objM2355M = AbstractC0878d0.m2355M(abstractC6422aM2376r, c0154r0, c0152q1);
                                if (objM2355M == enumC9174a) {
                                    return enumC9174a;
                                }
                                workerParameters = workerParameters2;
                                AbstractC13064w abstractC13064w = (AbstractC13064w) objM2355M;
                                AbstractC6405j.m14275c(abstractC13064w);
                                return new C0142l0(abstractC13064w);
                            } catch (Throwable th2) {
                                th = th2;
                                workerParameters = workerParameters2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            str2 = str10;
                            configuration = configuration2;
                        }
                    } catch (CancellationException e12) {
                        e2 = e12;
                        str3 = str;
                        str4 = AbstractC0160u0.f460a;
                        c13066yM22547e = C13066y.m22547e();
                        strM19441g = AbstractC10177l0.m19441g(str3, " was cancelled");
                        if (c13066yM22547e.f48232a <= 4) {
                            Log.i(str4, strM19441g, e2);
                        }
                        throw e2;
                    }
                }
                return new C0144m0();
            } catch (Throwable th4) {
                String str11 = AbstractC0160u0.f460a;
                C13066y.m22547e().m22551c(str11, "Could not create Worker " + str10);
                C2114a c2114a = configuration2.f3430j;
                if (c2114a != null) {
                    AbstractC5653g.m13181e(c2114a, new WorkerExceptionInfo(str10, workerParameters2, th4), str11);
                }
                return new C0140k0();
            }
        }
        if (i12 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        workerParameters = c0152q0.f420e;
        try {
            AbstractC11267qe.m20542b(objM2355M);
            configuration = configuration2;
            str = str5;
            str2 = str6;
            try {
                AbstractC13064w abstractC13064w2 = (AbstractC13064w) objM2355M;
                AbstractC6405j.m14275c(abstractC13064w2);
                return new C0142l0(abstractC13064w2);
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (CancellationException e13) {
            e2 = e13;
            str3 = str5;
            str4 = AbstractC0160u0.f460a;
            c13066yM22547e = C13066y.m22547e();
            strM19441g = AbstractC10177l0.m19441g(str3, " was cancelled");
            if (c13066yM22547e.f48232a <= 4) {
                Log.i(str4, strM19441g, e2);
            }
            throw e2;
        } catch (Throwable th6) {
            th = th6;
            configuration = configuration2;
            str = str5;
            str2 = str6;
        }
        String str12 = AbstractC0160u0.f460a;
        C13066y.m22547e().m22552d(str12, str + " failed because it threw an exception/error", th);
        C2114a c2114a2 = configuration.f3431k;
        if (c2114a2 != null) {
            AbstractC5653g.m13181e(c2114a2, new WorkerExceptionInfo(str2, workerParameters, th), str12);
        }
        return new C0140k0();
    }

    /* JADX INFO: renamed from: b */
    public final void m385b(int i11) {
        EnumC13047l0 enumC13047l0 = EnumC13047l0.ENQUEUED;
        C5354w c5354w = this.f449j;
        String str = this.f442c;
        c5354w.m12833j(enumC13047l0, str);
        this.f446g.getClass();
        c5354w.m12832i(System.currentTimeMillis(), str);
        c5354w.m12831h(this.f440a.f24791v, str);
        c5354w.m12830g(-1L, str);
        c5354w.m12834k(i11, str);
    }

    /* JADX INFO: renamed from: c */
    public final void m386c() {
        this.f446g.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        C5354w c5354w = this.f449j;
        String str = this.f442c;
        c5354w.m12832i(jCurrentTimeMillis, str);
        c5354w.m12833j(EnumC13047l0.ENQUEUED, str);
        c5354w.getClass();
        ((Number) AbstractC10319z.m19575c(c5354w.f24803a, false, true, new C1700b(str, 29))).intValue();
        c5354w.m12831h(this.f440a.f24791v, str);
        c5354w.getClass();
        AbstractC10319z.m19575c(c5354w.f24803a, false, true, new C5351t(str, 0));
        c5354w.m12830g(-1L, str);
    }

    /* JADX INFO: renamed from: d */
    public final void m387d(AbstractC13064w result) {
        AbstractC6405j.m14278f(result, "result");
        String str = this.f442c;
        ArrayList arrayListM15782l = AbstractC7333p.m15782l(str);
        while (true) {
            boolean zIsEmpty = arrayListM15782l.isEmpty();
            C5354w c5354w = this.f449j;
            if (zIsEmpty) {
                C13038h c13038h = ((C13061t) result).f48224a;
                AbstractC6405j.m14277e(c13038h, "getOutputData(...)");
                c5354w.m12831h(this.f440a.f24791v, str);
                c5354w.getClass();
                AbstractC10319z.m19575c(c5354w.f24803a, false, true, new C0261d(20, c13038h, str));
                return;
            }
            String str2 = (String) AbstractC7337t.m15790t(arrayListM15782l);
            if (c5354w.m12827d(str2) != EnumC13047l0.CANCELLED) {
                c5354w.m12833j(EnumC13047l0.FAILED, str2);
            }
            arrayListM15782l.addAll(this.f450k.m12814a(str2));
        }
    }
}
