package com.samsung.android.app.smartcapture.solution.feature.pipeline;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.lifecycle.C0550m0;
import com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.ScreenAiEngineIAManager;
import com.samsung.android.app.smartcapture.baseutil.developermenu.ConfigurationRepository;
import com.samsung.android.app.smartcapture.baseutil.log.FileLogger;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.monitor.HardwareMonitor;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.app.smartcapture.solution.AnalyzerFactoryImpl;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiFeature;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.sdk.pen.ocr.C2885a;
import com.sec.spac.core.data.local.p075db.dao.C3361v;
import ec.C4223b;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import lu.C6864m;
import mu.AbstractC7325h0;
import mu.C7339v;
import p004a3.AbstractC0073a;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0884f0;
import p021ay.C0921r1;
import p106dy.EnumC4052c;
import p131ey.AbstractC4374e1;
import p131ey.C4371d1;
import p131ey.C4372e;
import p131ey.C4383h1;
import p131ey.C4389j1;
import p131ey.C4426x0;
import p131ey.InterfaceC4387j;
import p131ey.InterfaceC4390k;
import p131ey.InterfaceC4422v0;
import p203hy.C5518c;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p403qr.C8626f1;
import p405qu.C8703g;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11960z6;
import ru.EnumC9174a;
import su.AbstractC9529c;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/feature/pipeline/PipelineDelegate;", "", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PipelineDelegate {

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ int f16513j = 0;

    /* JADX INFO: renamed from: a */
    public final AnalyzerFactoryImpl f16514a;

    /* JADX INFO: renamed from: b */
    public final HashMap f16515b;

    /* JADX INFO: renamed from: c */
    public final FileLogger f16516c;

    /* JADX INFO: renamed from: d */
    public final C0921r1 f16517d;

    /* JADX INFO: renamed from: e */
    public final C5518c f16518e;

    /* JADX INFO: renamed from: f */
    public final Configuration.ScreenAiEngineConfiguration f16519f;

    /* JADX INFO: renamed from: g */
    public final ScreenAiEngineIAManager f16520g;

    /* JADX INFO: renamed from: h */
    public final ConcurrentHashMap f16521h;

    /* JADX INFO: renamed from: i */
    public final ConcurrentHashMap f16522i;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/feature/pipeline/PipelineDelegate$Companion;", "", "<init>", "()V", "TAG", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public PipelineDelegate(Context context, AnalyzerFactoryImpl analyzerFactoryImpl, HashMap featureDependencyMap) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(featureDependencyMap, "featureDependencyMap");
        this.f16514a = analyzerFactoryImpl;
        this.f16515b = featureDependencyMap;
        Context context2 = context.getApplicationContext();
        Logger.Companion companion = Logger.f13199a;
        AbstractC6405j.m14277e(context2, "context");
        this.f16516c = Logger.Companion.m6512a(companion, context2, "PipelineDelegate");
        C0921r1 c0921r1M2363e = AbstractC0878d0.m2363e();
        this.f16517d = c0921r1M2363e;
        C6237f c6237f = AbstractC0899k0.f3948a;
        ExecutorC6236e executorC6236e = ExecutorC6236e.f27668c;
        executorC6236e.getClass();
        this.f16518e = AbstractC0878d0.m2361c(AbstractC11960z6.m21366c(c0921r1M2363e, executorC6236e));
        ConfigurationRepository.f12930a.getClass();
        this.f16519f = ConfigurationRepository.m6266d().m6776Q();
        this.f16520g = ScreenAiEngineIAManager.f12857k.m6207a(context2);
        this.f16521h = new ConcurrentHashMap();
        this.f16522i = new ConcurrentHashMap();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m7850a(PipelineDelegate pipelineDelegate, final InterfaceC4422v0 interfaceC4422v0, ScreenAiOption screenAiOption, AbstractC9529c abstractC9529c) {
        PipelineDelegate$awaitFinalSnapshot$1 pipelineDelegate$awaitFinalSnapshot$1;
        Object objM20541a;
        if (abstractC9529c instanceof PipelineDelegate$awaitFinalSnapshot$1) {
            pipelineDelegate$awaitFinalSnapshot$1 = (PipelineDelegate$awaitFinalSnapshot$1) abstractC9529c;
            int i11 = pipelineDelegate$awaitFinalSnapshot$1.f16523H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                pipelineDelegate$awaitFinalSnapshot$1.f16523H = i11 - Integer.MIN_VALUE;
            } else {
                pipelineDelegate$awaitFinalSnapshot$1 = new PipelineDelegate$awaitFinalSnapshot$1(pipelineDelegate, abstractC9529c);
            }
        } else {
            pipelineDelegate$awaitFinalSnapshot$1 = new PipelineDelegate$awaitFinalSnapshot$1(pipelineDelegate, abstractC9529c);
        }
        Object objM11846m = pipelineDelegate$awaitFinalSnapshot$1.f16525f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = pipelineDelegate$awaitFinalSnapshot$1.f16523H;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(objM11846m);
                InterfaceC4387j interfaceC4387j = new InterfaceC4387j() { // from class: com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineDelegate$awaitFinalSnapshot$lambda$0$$inlined$filter$1

                    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineDelegate$awaitFinalSnapshot$lambda$0$$inlined$filter$1$2 */
                    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
                    public final class C26172<T> implements InterfaceC4390k {

                        /* JADX INFO: renamed from: a */
                        public final /* synthetic */ InterfaceC4390k f16528a;

                        /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineDelegate$awaitFinalSnapshot$lambda$0$$inlined$filter$1$2$1, reason: invalid class name */
                        @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
                        @InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineDelegate$awaitFinalSnapshot$lambda$0$$inlined$filter$1$2", m18691f = "PipelineDelegate.kt", m18692l = {MOCRLang.CYRILLIC}, m18693m = "emit", m18694v = 1)
                        public final class AnonymousClass1 extends AbstractC9529c {

                            /* JADX INFO: renamed from: e */
                            public /* synthetic */ Object f16529e;

                            /* JADX INFO: renamed from: f */
                            public int f16530f;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // su.AbstractC9527a
                            public final Object invokeSuspend(Object obj) {
                                this.f16529e = obj;
                                this.f16530f |= Integer.MIN_VALUE;
                                return C26172.this.mo2071h(null, this);
                            }
                        }

                        public C26172(InterfaceC4390k interfaceC4390k) {
                            this.f16528a = interfaceC4390k;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                        @Override // p131ey.InterfaceC4390k
                        /* JADX INFO: renamed from: h */
                        public final Object mo2071h(Object obj, Continuation continuation) {
                            AnonymousClass1 anonymousClass1;
                            if (continuation instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) continuation;
                                int i11 = anonymousClass1.f16530f;
                                if ((i11 & Integer.MIN_VALUE) != 0) {
                                    anonymousClass1.f16530f = i11 - Integer.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                            Object obj2 = anonymousClass1.f16529e;
                            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                            int i12 = anonymousClass1.f16530f;
                            if (i12 == 0) {
                                AbstractC11267qe.m20542b(obj2);
                                if (((Snapshot) obj).f16639b.m7864a()) {
                                    anonymousClass1.f16530f = 1;
                                    if (this.f16528a.mo2071h(obj, anonymousClass1) == enumC9174a) {
                                        return enumC9174a;
                                    }
                                }
                            } else {
                                if (i12 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                AbstractC11267qe.m20542b(obj2);
                            }
                            return Unit.f28134a;
                        }
                    }

                    @Override // p131ey.InterfaceC4387j
                    /* JADX INFO: renamed from: c */
                    public final Object mo2086c(InterfaceC4390k interfaceC4390k, Continuation continuation) {
                        Object objMo2086c = interfaceC4422v0.mo2086c(new C26172(interfaceC4390k), continuation);
                        return objMo2086c == EnumC9174a.COROUTINE_SUSPENDED ? objMo2086c : Unit.f28134a;
                    }
                };
                pipelineDelegate$awaitFinalSnapshot$1.f16524e = screenAiOption;
                pipelineDelegate$awaitFinalSnapshot$1.f16523H = 1;
                objM11846m = AbstractC4374e1.m11846m(interfaceC4387j, pipelineDelegate$awaitFinalSnapshot$1);
                if (objM11846m == enumC9174a) {
                    return enumC9174a;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                screenAiOption = pipelineDelegate$awaitFinalSnapshot$1.f16524e;
                AbstractC11267qe.m20542b(objM11846m);
            }
            objM20541a = (Snapshot) objM11846m;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            pipelineDelegate.f16516c.mo6510b(String.valueOf(thM14262a.getMessage()), new Object[0]);
        }
        return objM20541a instanceof C6864m ? new Snapshot(screenAiOption, PipelineState.END, C7339v.f30921a, null) : objM20541a;
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC4422v0 m7851b(PipelineDelegate pipelineDelegate, int i11, ScreenAiOption screenAiOption) {
        Pipeline pipeline;
        ConcurrentHashMap concurrentHashMap = pipelineDelegate.f16522i;
        ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) concurrentHashMap.get(Integer.valueOf(i11));
        if (concurrentHashMap2 != null && (pipeline = (Pipeline) concurrentHashMap2.get(screenAiOption)) != null) {
            return pipeline.f16510a;
        }
        Pipeline.f16509d.getClass();
        Pipeline pipelineM7849a = Pipeline.Companion.m7849a();
        pipelineDelegate.f16516c.mo6510b("[" + screenAiOption + "] make new pipeline " + screenAiOption.hashCode() + "/" + System.identityHashCode(concurrentHashMap), new Object[0]);
        ConcurrentHashMap concurrentHashMap3 = (ConcurrentHashMap) concurrentHashMap.get(Integer.valueOf(i11));
        if (concurrentHashMap3 != null) {
        }
        return pipelineM7849a.f16510a;
    }

    /* JADX INFO: renamed from: c */
    public static final Object m7852c(PipelineDelegate pipelineDelegate, Bitmap bitmap, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext, AbstractC9534h abstractC9534h) {
        pipelineDelegate.f16516c.mo6511c("[" + screenAiOption + "] start flow", new Object[0]);
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) pipelineDelegate.f16522i.get(new Integer(bitmap.hashCode()));
        if (concurrentHashMap != null) {
            FileLogger fileLogger = pipelineDelegate.f16516c;
            AnalyzerFactoryImpl analyzerFactoryImpl = pipelineDelegate.f16514a;
            HashMap map = pipelineDelegate.f16515b;
            Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration = pipelineDelegate.f16519f;
            AbstractC6405j.m14277e(screenAiEngineConfiguration, "screenAiEngineConfiguration");
            Object objM7862c = new PipelineStage(fileLogger, screenAiOption, screenAiContext, analyzerFactoryImpl, map, concurrentHashMap, screenAiEngineConfiguration, pipelineDelegate.f16518e, pipelineDelegate.f16520g).m7862c(bitmap, abstractC9534h);
            if (objM7862c == EnumC9174a.COROUTINE_SUSPENDED) {
                return objM7862c;
            }
        }
        return Unit.f28134a;
    }

    /* JADX INFO: renamed from: d */
    public final C0884f0 m7853d(Bitmap bitmap, ScreenAiOption option, ScreenAiContext screenAiContext) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(option, "option");
        C0884f0 c0884f0M2365g = AbstractC0878d0.m2365g(this.f16518e, null, null, new PipelineDelegate$getAnalysisAsyncJob$1(bitmap, this, option, screenAiContext, null), 3);
        this.f16521h.put(option, c0884f0M2365g);
        return c0884f0M2365g;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: e */
    public final C4426x0 m7854e(Bitmap bitmap, ScreenAiOption option, ScreenAiContext screenAiContext) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(option, "option");
        AbstractC6405j.m14278f(screenAiContext, "screenAiContext");
        C8626f1 c8626f1M11843j = AbstractC4374e1.m11843j(new C4372e(new PipelineDelegate$getPipelinesAsStream$1(this, bitmap.hashCode(), option, bitmap, screenAiContext, null), C8703g.f36530a, -2, EnumC4052c.SUSPEND));
        C4371d1 c4371d1M11834a = AbstractC4374e1.m11834a(1, c8626f1M11843j.f36353a, (EnumC4052c) c8626f1M11843j.f36355c);
        CoroutineContext coroutineContext = (CoroutineContext) c8626f1M11843j.f36356d;
        InterfaceC4387j interfaceC4387j = (InterfaceC4387j) c8626f1M11843j.f36354b;
        C4223b c4223b = AbstractC4374e1.f21785a;
        C4389j1 c4389j1 = C4383h1.f21807a;
        return new C4426x0(c4371d1M11834a, AbstractC0878d0.m2344B(this.f16518e, coroutineContext, c4389j1.equals(c4389j1) ? CoroutineStart.DEFAULT : CoroutineStart.UNDISPATCHED, new C0550m0(c4389j1, interfaceC4387j, c4371d1M11834a, c4223b, (Continuation) null)));
    }

    /* JADX INFO: renamed from: f */
    public final void m7855f(Bitmap bitmap, Set options) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(options, "options");
        AbstractC0878d0.m2345C(this.f16518e, null, null, new PipelineDelegate$initPipelines$1(this, null), 3);
        int iHashCode = bitmap.hashCode();
        Integer numValueOf = Integer.valueOf(iHashCode);
        C2885a c2885a = new C2885a(5, new C3361v(iHashCode, 1, this));
        ConcurrentHashMap concurrentHashMap = this.f16522i;
        concurrentHashMap.computeIfAbsent(numValueOf, c2885a);
        Iterator it = options.iterator();
        while (it.hasNext()) {
            ScreenAiOption screenAiOption = (ScreenAiOption) it.next();
            String strM7845a = screenAiOption.m7845a();
            int iHashCode2 = screenAiOption.hashCode();
            this.f16516c.mo6511c(AbstractC0073a.m156h(System.identityHashCode(concurrentHashMap), iHashCode, ", bitmap:", AbstractC0073a.m171w("init pipeline for (", iHashCode2, strM7845a, ") - ", "/")), new Object[0]);
            ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) concurrentHashMap.get(Integer.valueOf(iHashCode));
            if (concurrentHashMap2 != null) {
            }
            m7856g(iHashCode, screenAiOption, AbstractC7325h0.m15654b(options, screenAiOption));
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m7856g(int i11, ScreenAiOption screenAiOption, LinkedHashSet linkedHashSet) {
        List<ScreenAiFeature> listM7859a = PipelineKt.m7859a(this.f16515b, screenAiOption);
        if (listM7859a != null) {
            for (ScreenAiFeature screenAiFeature : listM7859a) {
                this.f16516c.mo6511c("try make dependency pipelines " + i11 + " - [" + screenAiOption.m7845a() + "]", new Object[0]);
                ScreenAiOption.f16501d.getClass();
                ScreenAiOption screenAiOptionM7846a = ScreenAiOption.Companion.m7846a(screenAiOption, screenAiFeature, this.f16519f, linkedHashSet);
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f16522i.get(Integer.valueOf(i11));
                if (concurrentHashMap != null) {
                }
                m7856g(i11, screenAiOptionM7846a, AbstractC7325h0.m15654b(linkedHashSet, screenAiOption));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: h */
    public final Object m7857h(AbstractC9529c abstractC9529c) {
        PipelineDelegate$release$1 pipelineDelegate$release$1;
        FileLogger fileLogger;
        if (abstractC9529c instanceof PipelineDelegate$release$1) {
            pipelineDelegate$release$1 = (PipelineDelegate$release$1) abstractC9529c;
            int i11 = pipelineDelegate$release$1.f16573s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                pipelineDelegate$release$1.f16573s = i11 - Integer.MIN_VALUE;
            } else {
                pipelineDelegate$release$1 = new PipelineDelegate$release$1(this, abstractC9529c);
            }
        } else {
            pipelineDelegate$release$1 = new PipelineDelegate$release$1(this, abstractC9529c);
        }
        Object obj = pipelineDelegate$release$1.f16571e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = pipelineDelegate$release$1.f16573s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            HardwareMonitor hardwareMonitor = HardwareMonitor.f13242a;
            int iHashCode = hashCode();
            pipelineDelegate$release$1.f16573s = 1;
            if (hardwareMonitor.m6540d(iHashCode, pipelineDelegate$release$1) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        ConcurrentHashMap concurrentHashMap = this.f16521h;
        Iterator it = concurrentHashMap.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            fileLogger = this.f16516c;
            if (!zHasNext) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            ScreenAiOption screenAiOption = (ScreenAiOption) entry.getKey();
            Job job = (Job) entry.getValue();
            fileLogger.mo6511c(AbstractC2834b.m8493j("cancel job for (", screenAiOption.m7845a(), ")"), new Object[0]);
            job.mo2419e(null);
        }
        concurrentHashMap.clear();
        ConcurrentHashMap concurrentHashMap2 = this.f16522i;
        for (Map.Entry entry2 : concurrentHashMap2.entrySet()) {
            int iIntValue = ((Number) entry2.getKey()).intValue();
            Iterator it2 = ((ConcurrentHashMap) entry2.getValue()).entrySet().iterator();
            while (it2.hasNext()) {
                fileLogger.mo6511c("remove cached pipelines for " + iIntValue + " - (" + ((ScreenAiOption) ((Map.Entry) it2.next()).getKey()).m7845a() + ")", new Object[0]);
            }
        }
        concurrentHashMap2.clear();
        this.f16517d.mo2419e(null);
        fileLogger.m6498h();
        return Unit.f28134a;
    }
}
