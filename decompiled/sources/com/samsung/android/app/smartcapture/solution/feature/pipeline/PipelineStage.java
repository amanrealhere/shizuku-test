package com.samsung.android.app.smartcapture.solution.feature.pipeline;

import android.graphics.Bitmap;
import androidx.fragment.app.C0436e0;
import com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.ScreenAiEngineIAManager;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.TraceUtils;
import com.samsung.android.app.smartcapture.baseutil.telemetry.TelemetryRepository;
import com.samsung.android.app.smartcapture.baseutil.telemetry.TimeTelemetryData;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.app.smartcapture.solution.AnalyzerFactoryImpl;
import com.samsung.android.app.smartcapture.solution.feature.analyzer.Analyzer;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiFeature;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiSubFeature;
import com.samsung.android.app.smartcapture.solution.model.OnScreenEntity;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import mu.AbstractC7332o;
import mu.C7339v;
import my.C7420h;
import p021ay.AbstractC0878d0;
import p131ey.AbstractC4374e1;
import p131ey.C4371d1;
import p131ey.InterfaceC4422v0;
import p425rk.C8952a;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/feature/pipeline/PipelineStage;", "", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PipelineStage {

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ int f16575k = 0;

    /* JADX INFO: renamed from: a */
    public final Logger f16576a;

    /* JADX INFO: renamed from: b */
    public final ScreenAiOption f16577b;

    /* JADX INFO: renamed from: c */
    public final ScreenAiContext f16578c;

    /* JADX INFO: renamed from: d */
    public final AnalyzerFactoryImpl f16579d;

    /* JADX INFO: renamed from: e */
    public final HashMap f16580e;

    /* JADX INFO: renamed from: f */
    public final ConcurrentHashMap f16581f;

    /* JADX INFO: renamed from: g */
    public final Configuration.ScreenAiEngineConfiguration f16582g;

    /* JADX INFO: renamed from: h */
    public final CoroutineScope f16583h;

    /* JADX INFO: renamed from: i */
    public final ScreenAiEngineIAManager f16584i;

    /* JADX INFO: renamed from: j */
    public final String f16585j;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/feature/pipeline/PipelineStage$Companion;", "", "<init>", "()V", "TAG", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public PipelineStage(Logger logger, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext, AnalyzerFactoryImpl analyzerFactoryImpl, HashMap featureDependencyMap, ConcurrentHashMap concurrentHashMap, Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration, CoroutineScope scope, ScreenAiEngineIAManager screenAiEngineIAManager) {
        AbstractC6405j.m14278f(logger, "logger");
        AbstractC6405j.m14278f(screenAiOption, "screenAiOption");
        AbstractC6405j.m14278f(screenAiContext, "screenAiContext");
        AbstractC6405j.m14278f(featureDependencyMap, "featureDependencyMap");
        AbstractC6405j.m14278f(screenAiEngineConfiguration, "screenAiEngineConfiguration");
        AbstractC6405j.m14278f(scope, "scope");
        this.f16576a = logger;
        this.f16577b = screenAiOption;
        this.f16578c = screenAiContext;
        this.f16579d = analyzerFactoryImpl;
        this.f16580e = featureDependencyMap;
        this.f16581f = concurrentHashMap;
        this.f16582g = screenAiEngineConfiguration;
        this.f16583h = scope;
        this.f16584i = screenAiEngineIAManager;
        this.f16585j = AbstractC2834b.m8493j("[Stage][", screenAiOption.m7845a(), "]");
    }

    /* JADX WARN: Code duplicated, block: B:109:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:124:0x0348  */
    /* JADX WARN: Code duplicated, block: B:134:0x038e  */
    /* JADX WARN: Code duplicated, block: B:137:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:140:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:142:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:143:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:145:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:146:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:149:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:152:0x03ec A[Catch: all -> 0x03ef, TryCatch #11 {all -> 0x03ef, blocks: (B:150:0x03e4, B:152:0x03ec, B:156:0x03f2, B:158:0x0414), top: B:190:0x03e4 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:158:0x0414 A[Catch: all -> 0x03ef, TRY_LEAVE, TryCatch #11 {all -> 0x03ef, blocks: (B:150:0x03e4, B:152:0x03ec, B:156:0x03f2, B:158:0x0414), top: B:190:0x03e4 }] */
    /* JADX WARN: Code duplicated, block: B:163:0x0426  */
    /* JADX WARN: Code duplicated, block: B:178:0x023d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x01f0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x016c  */
    /* JADX WARN: Code duplicated, block: B:57:0x016f  */
    /* JADX WARN: Code duplicated, block: B:60:0x0190  */
    /* JADX WARN: Code duplicated, block: B:61:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:64:0x01e6 A[Catch: all -> 0x037e, TRY_LEAVE, TryCatch #9 {all -> 0x037e, blocks: (B:62:0x01d9, B:64:0x01e6), top: B:186:0x01d9 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:71:0x020e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0245 A[Catch: all -> 0x0277, TRY_LEAVE, TryCatch #5 {all -> 0x0277, blocks: (B:83:0x023d, B:85:0x0245), top: B:178:0x023d }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:95:0x027a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0285  */
    /* JADX WARN: Instruction removed from duplicated block: B:60:0x0190, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final Object m7860a(ScreenAiOption screenAiOption, ScreenAiContext screenAiContext, List list, Bitmap bitmap, AbstractC9529c abstractC9529c) {
        PipelineStage$analyze$1 pipelineStage$analyze$1;
        Analyzer analyzerM7815a;
        String str;
        ScreenAiContext screenAiContext2;
        long j11;
        ScreenAiOption screenAiOption2;
        List list2;
        InterfaceC4422v0 interfaceC4422v0;
        Analyzer analyzer;
        Bitmap bitmap2;
        ScreenAiOption screenAiOption3;
        Bitmap bitmap3;
        ScreenAiContext screenAiContext3;
        Pipeline pipeline;
        C7420h c7420h;
        String str2;
        ScreenAiEngineIAManager screenAiEngineIAManager;
        String str3;
        String str4;
        Logger logger;
        long j12;
        ScreenAiOption screenAiOption4;
        long j13;
        Snapshot snapshot;
        boolean zM7864a;
        long jCurrentTimeMillis;
        Class clsM7844c;
        ArrayList arrayList;
        long j14;
        String str5;
        C8952a c8952a;
        Bitmap bitmap4;
        PipelineStage pipelineStage;
        OnScreenEntity onScreenEntity;
        Object objM20541a;
        long j15;
        InterfaceC4422v0 interfaceC4422v1;
        Throwable thM14262a;
        Object objM20541a2;
        Object objM7861b;
        Throwable th2;
        InterfaceC4422v0 interfaceC4422v2;
        Object obj;
        Throwable thM14262a2;
        Pipeline pipeline2;
        Object obj2;
        Pipeline pipeline3;
        Snapshot snapshot2;
        PipelineException pipelineException;
        PipelineErrorCode pipelineErrorCode;
        if (abstractC9529c instanceof PipelineStage$analyze$1) {
            pipelineStage$analyze$1 = (PipelineStage$analyze$1) abstractC9529c;
            int i11 = pipelineStage$analyze$1.f16597i2;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                pipelineStage$analyze$1.f16597i2 = i11 - Integer.MIN_VALUE;
            } else {
                pipelineStage$analyze$1 = new PipelineStage$analyze$1(this, abstractC9529c);
            }
        } else {
            pipelineStage$analyze$1 = new PipelineStage$analyze$1(this, abstractC9529c);
        }
        PipelineStage$analyze$1 pipelineStage$analyze$2 = pipelineStage$analyze$1;
        Object obj3 = pipelineStage$analyze$2.f16590V1;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = pipelineStage$analyze$2.f16597i2;
        Unit unit = Unit.f28134a;
        ConcurrentHashMap concurrentHashMap = this.f16581f;
        String str6 = this.f16585j;
        Logger logger2 = this.f16576a;
        try {
            if (i12 != 0) {
                try {
                    if (i12 == 1) {
                        long j16 = pipelineStage$analyze$2.f16593Z;
                        InterfaceC4422v0 interfaceC4422v3 = pipelineStage$analyze$2.f16589Q;
                        str = pipelineStage$analyze$2.f16588M;
                        analyzerM7815a = pipelineStage$analyze$2.f16587L;
                        bitmap3 = pipelineStage$analyze$2.f16586H;
                        list2 = pipelineStage$analyze$2.f16598s;
                        ScreenAiContext screenAiContext4 = pipelineStage$analyze$2.f16595f;
                        screenAiOption3 = pipelineStage$analyze$2.f16594e;
                        AbstractC11267qe.m20542b(obj3);
                        interfaceC4422v0 = interfaceC4422v3;
                        j11 = j16;
                        screenAiContext2 = screenAiContext4;
                    } else {
                        if (i12 == 2) {
                            long j17 = pipelineStage$analyze$2.f16593Z;
                            pipelineStage = (PipelineStage) pipelineStage$analyze$2.f16591X;
                            InterfaceC4422v0 interfaceC4422v4 = pipelineStage$analyze$2.f16589Q;
                            String str7 = pipelineStage$analyze$2.f16588M;
                            ScreenAiOption screenAiOption5 = pipelineStage$analyze$2.f16594e;
                            try {
                                AbstractC11267qe.m20542b(obj3);
                                interfaceC4422v0 = interfaceC4422v4;
                                logger = logger2;
                                unit = unit;
                                str4 = str7;
                                screenAiOption4 = screenAiOption5;
                                j13 = j17;
                                str3 = str6;
                                try {
                                    TelemetryRepository telemetryRepository = TelemetryRepository.f13428a;
                                    TimeTelemetryData timeTelemetryData = new TimeTelemetryData(j13, System.currentTimeMillis(), screenAiOption4.m7845a());
                                    telemetryRepository.getClass();
                                    TelemetryRepository.m6702a(timeTelemetryData);
                                    TraceUtils.m6517b(str4);
                                    pipelineStage.f16576a.mo6511c(pipelineStage.f16585j + " take " + (System.currentTimeMillis() - j13) + " ms", new Object[0]);
                                    pipelineStage.f16576a.mo6511c(pipelineStage.f16585j + " return - entities", new Object[0]);
                                    j11 = j13;
                                    str5 = str4;
                                    j15 = j11;
                                    objM20541a = unit;
                                } catch (Throwable th3) {
                                    th = th3;
                                    objM20541a = AbstractC11267qe.m20541a(th);
                                    j15 = j13;
                                    str5 = str4;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                interfaceC4422v0 = interfaceC4422v4;
                                logger = logger2;
                                unit = unit;
                                str4 = str7;
                                screenAiOption4 = screenAiOption5;
                                j13 = j17;
                                str3 = str6;
                                objM20541a = AbstractC11267qe.m20541a(th);
                                j15 = j13;
                                str5 = str4;
                            }
                            interfaceC4422v1 = interfaceC4422v0;
                            thM14262a = Result.m14262a(objM20541a);
                            if (thM14262a != null) {
                                logger.mo6510b(AbstractC10177l0.m19442h(str3, " ", thM14262a.getMessage()), new Object[0]);
                                pipelineStage$analyze$2.f16594e = screenAiOption4;
                                objM20541a2 = null;
                                pipelineStage$analyze$2.f16595f = null;
                                pipelineStage$analyze$2.f16598s = null;
                                pipelineStage$analyze$2.f16586H = null;
                                pipelineStage$analyze$2.f16587L = null;
                                pipelineStage$analyze$2.f16588M = str5;
                                pipelineStage$analyze$2.f16589Q = null;
                                pipelineStage$analyze$2.f16591X = thM14262a;
                                pipelineStage$analyze$2.f16592Y = interfaceC4422v1;
                                pipelineStage$analyze$2.f16593Z = j15;
                                pipelineStage$analyze$2.f16597i2 = 3;
                                objM7861b = m7861b(screenAiOption4, pipelineStage$analyze$2);
                                if (objM7861b != enumC9174a) {
                                    th2 = thM14262a;
                                    interfaceC4422v2 = interfaceC4422v1;
                                    obj = objM7861b;
                                }
                                return enumC9174a;
                            }
                            objM20541a2 = null;
                            pipeline2 = (Pipeline) concurrentHashMap.get(screenAiOption4);
                            if (pipeline2 != null) {
                                obj2 = pipeline2.f16511b;
                            } else {
                                obj2 = objM20541a2;
                            }
                            logger.mo6511c(str3 + " release semaphore " + obj2, new Object[0]);
                            pipeline3 = (Pipeline) concurrentHashMap.get(screenAiOption4);
                            if (pipeline3 != null) {
                                pipeline3.f16511b.m15948e();
                                objM20541a2 = unit;
                            }
                            thM14262a2 = Result.m14262a(objM20541a2);
                            if (thM14262a2 != null) {
                                logger.mo6510b(AbstractC10177l0.m19442h(str3, " ", thM14262a2.getMessage()), new Object[0]);
                            }
                            return Boolean.TRUE;
                        }
                        if (i12 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        interfaceC4422v2 = pipelineStage$analyze$2.f16592Y;
                        th2 = (Throwable) pipelineStage$analyze$2.f16591X;
                        String str8 = pipelineStage$analyze$2.f16588M;
                        ScreenAiOption screenAiOption6 = pipelineStage$analyze$2.f16594e;
                        AbstractC11267qe.m20542b(obj3);
                        str5 = str8;
                        screenAiOption4 = screenAiOption6;
                        str3 = str6;
                        unit = unit;
                        objM20541a2 = null;
                        obj = obj3;
                        logger = logger2;
                    }
                    pipeline2 = (Pipeline) concurrentHashMap.get(screenAiOption4);
                    if (pipeline2 != null) {
                        obj2 = pipeline2.f16511b;
                    } else {
                        obj2 = objM20541a2;
                    }
                    logger.mo6511c(str3 + " release semaphore " + obj2, new Object[0]);
                    pipeline3 = (Pipeline) concurrentHashMap.get(screenAiOption4);
                    if (pipeline3 != null) {
                        pipeline3.f16511b.m15948e();
                        objM20541a2 = unit;
                    }
                } catch (Throwable th5) {
                    objM20541a2 = AbstractC11267qe.m20541a(th5);
                }
                snapshot2 = (Snapshot) obj;
                if (snapshot2 == null) {
                    PipelineState pipelineState = PipelineState.ERROR;
                    if (th2 instanceof PipelineException) {
                        pipelineException = (PipelineException) th2;
                    } else {
                        pipelineException = objM20541a2;
                    }
                    if (pipelineException != 0) {
                        pipelineErrorCode = pipelineException.f16574a;
                    } else {
                        pipelineErrorCode = objM20541a2;
                    }
                    snapshot2 = new Snapshot(screenAiOption4, pipelineState, C7339v.f30921a, pipelineErrorCode);
                }
                interfaceC4422v2.mo4803e(snapshot2);
                TraceUtils.m6517b(str5);
                thM14262a2 = Result.m14262a(objM20541a2);
                if (thM14262a2 != null) {
                    logger.mo6510b(AbstractC10177l0.m19442h(str3, " ", thM14262a2.getMessage()), new Object[0]);
                }
                return Boolean.TRUE;
            }
            AbstractC11267qe.m20542b(obj3);
            Pipeline pipeline4 = (Pipeline) concurrentHashMap.get(screenAiOption);
            long j18 = pipeline4 != null ? pipeline4.f16512c : 0L;
            logger2.mo6511c(AbstractC10177l0.m19441g(str6, " analyze"), new Object[0]);
            analyzerM7815a = this.f16579d.m7815a(screenAiOption.f16502a);
            ScreenAiFeature screenAiFeature = screenAiOption.f16502a;
            AbstractC6405j.m14278f(screenAiFeature, "screenAiFeature");
            switch (AnalyzerFactoryImpl.WhenMappings.f16394a[screenAiFeature.ordinal()]) {
                case 1:
                    str = "ScreenAiBarcodeDetection";
                    break;
                case 2:
                    str = "ScreenAiBoundaryDetection";
                    break;
                case 3:
                    str = "ScreenAiImageClipping";
                    break;
                case 4:
                    str = "ScreenAiTextExtraction";
                    break;
                case 5:
                    str = "ScreenAiNamedTextExtraction";
                    break;
                case 6:
                    str = "ScreenAiObjectDetection";
                    break;
                case 7:
                    str = "ScreenAiMultimodalInference";
                    break;
                case 8:
                    str = "ScreenAiAutoHighlight";
                    break;
                case 9:
                    str = "ScreenAiTextTranslatable";
                    break;
                case 10:
                    str = "ScreenAiIconClassification";
                    break;
                case 11:
                    str = "ScreenAiTableDetection";
                    break;
                case 12:
                    str = "ScreenAiDocumentDetection";
                    break;
                default:
                    throw new C0436e0(7);
            }
            Pipeline pipeline5 = (Pipeline) concurrentHashMap.get(screenAiOption);
            if (pipeline5 == null) {
                logger2.mo6510b(AbstractC10177l0.m19441g(str6, " output pipeline is null"), new Object[0]);
                return Boolean.FALSE;
            }
            C4371d1 c4371d1 = pipeline5.f16510a;
            Pipeline pipeline6 = (Pipeline) concurrentHashMap.get(screenAiOption);
            if (pipeline6 != null) {
                C7420h c7420h2 = pipeline6.f16511b;
                pipelineStage$analyze$2.f16594e = screenAiOption;
                screenAiContext2 = screenAiContext;
                pipelineStage$analyze$2.f16595f = screenAiContext2;
                pipelineStage$analyze$2.f16598s = list;
                pipelineStage$analyze$2.f16586H = bitmap;
                pipelineStage$analyze$2.f16587L = analyzerM7815a;
                pipelineStage$analyze$2.f16588M = str;
                pipelineStage$analyze$2.f16589Q = c4371d1;
                pipelineStage$analyze$2.f16593Z = j18;
                pipelineStage$analyze$2.f16597i2 = 1;
                if (c7420h2.m15946b(pipelineStage$analyze$2) != enumC9174a) {
                    screenAiOption3 = screenAiOption;
                    list2 = list;
                    j11 = j18;
                    interfaceC4422v0 = c4371d1;
                    bitmap3 = bitmap;
                }
            } else {
                screenAiContext2 = screenAiContext;
                j11 = j18;
                logger2.mo6509a(AbstractC10177l0.m19441g(str6, " semaphore is null"), new Object[0]);
                screenAiOption2 = screenAiOption;
                list2 = list;
                interfaceC4422v0 = c4371d1;
                analyzer = analyzerM7815a;
                bitmap2 = bitmap;
                screenAiContext3 = screenAiContext2;
                pipeline = (Pipeline) concurrentHashMap.get(screenAiOption2);
                if (pipeline != null) {
                    c7420h = pipeline.f16511b;
                } else {
                    c7420h = null;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str6);
                str2 = str;
                sb2.append(" acquired semaphore ");
                sb2.append(c7420h);
                logger2.mo6511c(sb2.toString(), new Object[0]);
                screenAiEngineIAManager = this.f16584i;
                if (screenAiEngineIAManager != null) {
                    String strName = screenAiOption2.f16502a.name();
                    Locale locale = Locale.ROOT;
                    String lowerCase = strName.toLowerCase(locale);
                    AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
                    String lowerCase2 = screenAiOption2.f16503b.name().toLowerCase(locale);
                    AbstractC6405j.m14277e(lowerCase2, "toLowerCase(...)");
                    ConcurrentHashMap concurrentHashMap2 = screenAiEngineIAManager.f12861g;
                    concurrentHashMap2.put(lowerCase + "-" + lowerCase2, "999999");
                    concurrentHashMap2.put("all_duration", "-1");
                }
                snapshot = (Snapshot) AbstractC7332o.m15723K(0, interfaceC4422v0.mo4801a());
                if (snapshot != null) {
                    zM7864a = snapshot.f16639b.m7864a();
                } else {
                    zM7864a = false;
                }
                if (!zM7864a) {
                    ScreenAiOption screenAiOption7 = screenAiOption2;
                    str3 = str6;
                    str4 = str2;
                    interfaceC4422v0 = interfaceC4422v0;
                    logger = logger2;
                    pipelineStage = this;
                    screenAiOption4 = screenAiOption7;
                    j13 = j11;
                    pipelineStage.f16576a.mo6511c(pipelineStage.f16585j + " return - entities", new Object[0]);
                    j11 = j13;
                    str5 = str4;
                    j15 = j11;
                    objM20541a = unit;
                    interfaceC4422v1 = interfaceC4422v0;
                    thM14262a = Result.m14262a(objM20541a);
                    if (thM14262a != null) {
                        logger.mo6510b(AbstractC10177l0.m19442h(str3, " ", thM14262a.getMessage()), new Object[0]);
                        pipelineStage$analyze$2.f16594e = screenAiOption4;
                        objM20541a2 = null;
                        pipelineStage$analyze$2.f16595f = null;
                        pipelineStage$analyze$2.f16598s = null;
                        pipelineStage$analyze$2.f16586H = null;
                        pipelineStage$analyze$2.f16587L = null;
                        pipelineStage$analyze$2.f16588M = str5;
                        pipelineStage$analyze$2.f16589Q = null;
                        pipelineStage$analyze$2.f16591X = thM14262a;
                        pipelineStage$analyze$2.f16592Y = interfaceC4422v1;
                        pipelineStage$analyze$2.f16593Z = j15;
                        pipelineStage$analyze$2.f16597i2 = 3;
                        objM7861b = m7861b(screenAiOption4, pipelineStage$analyze$2);
                        if (objM7861b != enumC9174a) {
                            th2 = thM14262a;
                            interfaceC4422v2 = interfaceC4422v1;
                            obj = objM7861b;
                            snapshot2 = (Snapshot) obj;
                            if (snapshot2 == null) {
                                PipelineState pipelineState2 = PipelineState.ERROR;
                                if (th2 instanceof PipelineException) {
                                    pipelineException = (PipelineException) th2;
                                } else {
                                    pipelineException = objM20541a2;
                                }
                                if (pipelineException != 0) {
                                    pipelineErrorCode = pipelineException.f16574a;
                                } else {
                                    pipelineErrorCode = objM20541a2;
                                }
                                snapshot2 = new Snapshot(screenAiOption4, pipelineState2, C7339v.f30921a, pipelineErrorCode);
                            }
                            interfaceC4422v2.mo4803e(snapshot2);
                            TraceUtils.m6517b(str5);
                        }
                    } else {
                        objM20541a2 = null;
                    }
                    pipeline2 = (Pipeline) concurrentHashMap.get(screenAiOption4);
                    if (pipeline2 != null) {
                        obj2 = pipeline2.f16511b;
                    } else {
                        obj2 = objM20541a2;
                    }
                    logger.mo6511c(str3 + " release semaphore " + obj2, new Object[0]);
                    pipeline3 = (Pipeline) concurrentHashMap.get(screenAiOption4);
                    if (pipeline3 != null) {
                        pipeline3.f16511b.m15948e();
                        objM20541a2 = unit;
                    }
                    thM14262a2 = Result.m14262a(objM20541a2);
                    if (thM14262a2 != null) {
                        logger.mo6510b(AbstractC10177l0.m19442h(str3, " ", thM14262a2.getMessage()), new Object[0]);
                    }
                    return Boolean.TRUE;
                }
                try {
                    TraceUtils.m6516a(str2);
                    jCurrentTimeMillis = System.currentTimeMillis();
                    clsM7844c = screenAiOption2.f16502a.m7844c();
                    List list3 = screenAiContext3.f16480c;
                    arrayList = new ArrayList();
                    for (Object obj4 : list3) {
                        long j19 = jCurrentTimeMillis;
                        try {
                            onScreenEntity = (OnScreenEntity) obj4;
                            if (!clsM7844c.isInstance(onScreenEntity) && onScreenEntity.mo7877c()) {
                                arrayList.add(obj4);
                            }
                            jCurrentTimeMillis = j19;
                        } catch (Throwable th6) {
                            th = th6;
                            str4 = str2;
                            interfaceC4422v0 = interfaceC4422v0;
                            screenAiOption4 = screenAiOption2;
                            str3 = str6;
                            logger = logger2;
                            j13 = j11;
                            objM20541a = AbstractC11267qe.m20541a(th);
                            j15 = j13;
                            str5 = str4;
                            interfaceC4422v1 = interfaceC4422v0;
                            thM14262a = Result.m14262a(objM20541a);
                            if (thM14262a != null) {
                                logger.mo6510b(AbstractC10177l0.m19442h(str3, " ", thM14262a.getMessage()), new Object[0]);
                                pipelineStage$analyze$2.f16594e = screenAiOption4;
                                objM20541a2 = null;
                                pipelineStage$analyze$2.f16595f = null;
                                pipelineStage$analyze$2.f16598s = null;
                                pipelineStage$analyze$2.f16586H = null;
                                pipelineStage$analyze$2.f16587L = null;
                                pipelineStage$analyze$2.f16588M = str5;
                                pipelineStage$analyze$2.f16589Q = null;
                                pipelineStage$analyze$2.f16591X = thM14262a;
                                pipelineStage$analyze$2.f16592Y = interfaceC4422v1;
                                pipelineStage$analyze$2.f16593Z = j15;
                                pipelineStage$analyze$2.f16597i2 = 3;
                                objM7861b = m7861b(screenAiOption4, pipelineStage$analyze$2);
                                if (objM7861b != enumC9174a) {
                                    th2 = thM14262a;
                                    interfaceC4422v2 = interfaceC4422v1;
                                    obj = objM7861b;
                                    snapshot2 = (Snapshot) obj;
                                    if (snapshot2 == null) {
                                        PipelineState pipelineState3 = PipelineState.ERROR;
                                        if (th2 instanceof PipelineException) {
                                            pipelineException = (PipelineException) th2;
                                        } else {
                                            pipelineException = objM20541a2;
                                        }
                                        if (pipelineException != 0) {
                                            pipelineErrorCode = pipelineException.f16574a;
                                        } else {
                                            pipelineErrorCode = objM20541a2;
                                        }
                                        snapshot2 = new Snapshot(screenAiOption4, pipelineState3, C7339v.f30921a, pipelineErrorCode);
                                    }
                                    interfaceC4422v2.mo4803e(snapshot2);
                                    TraceUtils.m6517b(str5);
                                }
                                return enumC9174a;
                            }
                            objM20541a2 = null;
                            pipeline2 = (Pipeline) concurrentHashMap.get(screenAiOption4);
                            if (pipeline2 != null) {
                                obj2 = pipeline2.f16511b;
                            } else {
                                obj2 = objM20541a2;
                            }
                            logger.mo6511c(str3 + " release semaphore " + obj2, new Object[0]);
                            pipeline3 = (Pipeline) concurrentHashMap.get(screenAiOption4);
                            if (pipeline3 != null) {
                                pipeline3.f16511b.m15948e();
                                objM20541a2 = unit;
                            }
                            thM14262a2 = Result.m14262a(objM20541a2);
                            if (thM14262a2 != null) {
                                logger.mo6510b(AbstractC10177l0.m19442h(str3, " ", thM14262a2.getMessage()), new Object[0]);
                            }
                            return Boolean.TRUE;
                        }
                    }
                    j14 = jCurrentTimeMillis;
                    if (!arrayList.isEmpty()) {
                        try {
                            if (AbstractC0878d0.m2384z(this.f16583h)) {
                                try {
                                    Snapshot snapshot3 = new Snapshot(screenAiOption2, PipelineState.END, arrayList, null);
                                    logger2.mo6511c(str6 + " try emit(with injected) - " + snapshot3 + " : " + interfaceC4422v0.mo4803e(snapshot3), new Object[0]);
                                } catch (Throwable th7) {
                                    th = th7;
                                    str4 = str2;
                                    interfaceC4422v0 = interfaceC4422v0;
                                    screenAiOption4 = screenAiOption2;
                                    str3 = str6;
                                    logger = logger2;
                                    j13 = j11;
                                    objM20541a = AbstractC11267qe.m20541a(th);
                                    j15 = j13;
                                    str5 = str4;
                                }
                            }
                            str5 = str2;
                            interfaceC4422v0 = interfaceC4422v0;
                            screenAiOption4 = screenAiOption2;
                            str3 = str6;
                            logger = logger2;
                            j15 = j11;
                            objM20541a = unit;
                        } catch (Throwable th8) {
                            th = th8;
                        }
                        interfaceC4422v1 = interfaceC4422v0;
                        thM14262a = Result.m14262a(objM20541a);
                        if (thM14262a != null) {
                            logger.mo6510b(AbstractC10177l0.m19442h(str3, " ", thM14262a.getMessage()), new Object[0]);
                            pipelineStage$analyze$2.f16594e = screenAiOption4;
                            objM20541a2 = null;
                            pipelineStage$analyze$2.f16595f = null;
                            pipelineStage$analyze$2.f16598s = null;
                            pipelineStage$analyze$2.f16586H = null;
                            pipelineStage$analyze$2.f16587L = null;
                            pipelineStage$analyze$2.f16588M = str5;
                            pipelineStage$analyze$2.f16589Q = null;
                            pipelineStage$analyze$2.f16591X = thM14262a;
                            pipelineStage$analyze$2.f16592Y = interfaceC4422v1;
                            pipelineStage$analyze$2.f16593Z = j15;
                            pipelineStage$analyze$2.f16597i2 = 3;
                            objM7861b = m7861b(screenAiOption4, pipelineStage$analyze$2);
                            if (objM7861b != enumC9174a) {
                                th2 = thM14262a;
                                interfaceC4422v2 = interfaceC4422v1;
                                obj = objM7861b;
                                snapshot2 = (Snapshot) obj;
                                if (snapshot2 == null) {
                                    PipelineState pipelineState4 = PipelineState.ERROR;
                                    if (th2 instanceof PipelineException) {
                                        pipelineException = (PipelineException) th2;
                                    } else {
                                        pipelineException = objM20541a2;
                                    }
                                    if (pipelineException != 0) {
                                        pipelineErrorCode = pipelineException.f16574a;
                                    } else {
                                        pipelineErrorCode = objM20541a2;
                                    }
                                    snapshot2 = new Snapshot(screenAiOption4, pipelineState4, C7339v.f30921a, pipelineErrorCode);
                                }
                                interfaceC4422v2.mo4803e(snapshot2);
                                TraceUtils.m6517b(str5);
                            }
                        } else {
                            objM20541a2 = null;
                        }
                        pipeline2 = (Pipeline) concurrentHashMap.get(screenAiOption4);
                        if (pipeline2 != null) {
                            obj2 = pipeline2.f16511b;
                        } else {
                            obj2 = objM20541a2;
                        }
                        logger.mo6511c(str3 + " release semaphore " + obj2, new Object[0]);
                        pipeline3 = (Pipeline) concurrentHashMap.get(screenAiOption4);
                        if (pipeline3 != null) {
                            pipeline3.f16511b.m15948e();
                            objM20541a2 = unit;
                        }
                        thM14262a2 = Result.m14262a(objM20541a2);
                        if (thM14262a2 != null) {
                            logger.mo6510b(AbstractC10177l0.m19442h(str3, " ", thM14262a2.getMessage()), new Object[0]);
                        }
                        return Boolean.TRUE;
                    }
                    str4 = str2;
                    j12 = j11;
                    try {
                        c8952a = new C8952a(this, interfaceC4422v0, screenAiOption2, j14);
                        pipelineStage$analyze$2.f16594e = screenAiOption2;
                        pipelineStage$analyze$2.f16595f = null;
                        pipelineStage$analyze$2.f16598s = null;
                        pipelineStage$analyze$2.f16586H = null;
                        pipelineStage$analyze$2.f16587L = null;
                        try {
                            pipelineStage$analyze$2.f16588M = str4;
                            pipelineStage$analyze$2.f16589Q = interfaceC4422v0;
                            pipelineStage$analyze$2.f16591X = this;
                            pipelineStage$analyze$2.f16592Y = null;
                            bitmap4 = bitmap2;
                            try {
                                pipelineStage$analyze$2.f16593Z = j12;
                                pipelineStage$analyze$2.f16597i2 = 2;
                                screenAiOption2 = screenAiOption2;
                                str3 = str6;
                                interfaceC4422v0 = interfaceC4422v0;
                                str4 = str4;
                                logger = logger2;
                                j12 = j12;
                                try {
                                    if (analyzer.mo7831b(bitmap4, list2, screenAiOption2, screenAiContext3, c8952a, pipelineStage$analyze$2) != enumC9174a) {
                                        pipelineStage = this;
                                        screenAiOption4 = screenAiOption2;
                                        j13 = j12;
                                        TelemetryRepository telemetryRepository2 = TelemetryRepository.f13428a;
                                        TimeTelemetryData timeTelemetryData2 = new TimeTelemetryData(j13, System.currentTimeMillis(), screenAiOption4.m7845a());
                                        telemetryRepository2.getClass();
                                        TelemetryRepository.m6702a(timeTelemetryData2);
                                        TraceUtils.m6517b(str4);
                                        pipelineStage.f16576a.mo6511c(pipelineStage.f16585j + " take " + (System.currentTimeMillis() - j13) + " ms", new Object[0]);
                                        pipelineStage.f16576a.mo6511c(pipelineStage.f16585j + " return - entities", new Object[0]);
                                        j11 = j13;
                                        str5 = str4;
                                        j15 = j11;
                                        objM20541a = unit;
                                        interfaceC4422v1 = interfaceC4422v0;
                                        thM14262a = Result.m14262a(objM20541a);
                                        if (thM14262a != null) {
                                            logger.mo6510b(AbstractC10177l0.m19442h(str3, " ", thM14262a.getMessage()), new Object[0]);
                                            pipelineStage$analyze$2.f16594e = screenAiOption4;
                                            objM20541a2 = null;
                                            pipelineStage$analyze$2.f16595f = null;
                                            pipelineStage$analyze$2.f16598s = null;
                                            pipelineStage$analyze$2.f16586H = null;
                                            pipelineStage$analyze$2.f16587L = null;
                                            pipelineStage$analyze$2.f16588M = str5;
                                            pipelineStage$analyze$2.f16589Q = null;
                                            pipelineStage$analyze$2.f16591X = thM14262a;
                                            pipelineStage$analyze$2.f16592Y = interfaceC4422v1;
                                            pipelineStage$analyze$2.f16593Z = j15;
                                            pipelineStage$analyze$2.f16597i2 = 3;
                                            objM7861b = m7861b(screenAiOption4, pipelineStage$analyze$2);
                                            if (objM7861b != enumC9174a) {
                                                th2 = thM14262a;
                                                interfaceC4422v2 = interfaceC4422v1;
                                                obj = objM7861b;
                                                snapshot2 = (Snapshot) obj;
                                                if (snapshot2 == null) {
                                                    PipelineState pipelineState5 = PipelineState.ERROR;
                                                    if (th2 instanceof PipelineException) {
                                                        pipelineException = (PipelineException) th2;
                                                    } else {
                                                        pipelineException = objM20541a2;
                                                    }
                                                    if (pipelineException != 0) {
                                                        pipelineErrorCode = pipelineException.f16574a;
                                                    } else {
                                                        pipelineErrorCode = objM20541a2;
                                                    }
                                                    snapshot2 = new Snapshot(screenAiOption4, pipelineState5, C7339v.f30921a, pipelineErrorCode);
                                                }
                                                interfaceC4422v2.mo4803e(snapshot2);
                                                TraceUtils.m6517b(str5);
                                            }
                                        } else {
                                            objM20541a2 = null;
                                        }
                                        pipeline2 = (Pipeline) concurrentHashMap.get(screenAiOption4);
                                        if (pipeline2 != null) {
                                            obj2 = pipeline2.f16511b;
                                        } else {
                                            obj2 = objM20541a2;
                                        }
                                        logger.mo6511c(str3 + " release semaphore " + obj2, new Object[0]);
                                        pipeline3 = (Pipeline) concurrentHashMap.get(screenAiOption4);
                                        if (pipeline3 != null) {
                                            pipeline3.f16511b.m15948e();
                                            objM20541a2 = unit;
                                        }
                                        thM14262a2 = Result.m14262a(objM20541a2);
                                        if (thM14262a2 != null) {
                                            logger.mo6510b(AbstractC10177l0.m19442h(str3, " ", thM14262a2.getMessage()), new Object[0]);
                                        }
                                        return Boolean.TRUE;
                                    }
                                } catch (Throwable th9) {
                                    th = th9;
                                    screenAiOption4 = screenAiOption2;
                                    j13 = j12;
                                    objM20541a = AbstractC11267qe.m20541a(th);
                                    j15 = j13;
                                    str5 = str4;
                                }
                            } catch (Throwable th10) {
                                th = th10;
                                screenAiOption2 = screenAiOption2;
                                str3 = str6;
                                interfaceC4422v0 = interfaceC4422v0;
                                str4 = str4;
                                logger = logger2;
                                j12 = j12;
                            }
                        } catch (Throwable th11) {
                            th = th11;
                            str3 = str6;
                            str4 = str4;
                            logger = logger2;
                            screenAiOption4 = screenAiOption2;
                            j13 = j12;
                            objM20541a = AbstractC11267qe.m20541a(th);
                            j15 = j13;
                            str5 = str4;
                            interfaceC4422v1 = interfaceC4422v0;
                            thM14262a = Result.m14262a(objM20541a);
                            if (thM14262a != null) {
                                logger.mo6510b(AbstractC10177l0.m19442h(str3, " ", thM14262a.getMessage()), new Object[0]);
                                pipelineStage$analyze$2.f16594e = screenAiOption4;
                                objM20541a2 = null;
                                pipelineStage$analyze$2.f16595f = null;
                                pipelineStage$analyze$2.f16598s = null;
                                pipelineStage$analyze$2.f16586H = null;
                                pipelineStage$analyze$2.f16587L = null;
                                pipelineStage$analyze$2.f16588M = str5;
                                pipelineStage$analyze$2.f16589Q = null;
                                pipelineStage$analyze$2.f16591X = thM14262a;
                                pipelineStage$analyze$2.f16592Y = interfaceC4422v1;
                                pipelineStage$analyze$2.f16593Z = j15;
                                pipelineStage$analyze$2.f16597i2 = 3;
                                objM7861b = m7861b(screenAiOption4, pipelineStage$analyze$2);
                                if (objM7861b != enumC9174a) {
                                    th2 = thM14262a;
                                    interfaceC4422v2 = interfaceC4422v1;
                                    obj = objM7861b;
                                    snapshot2 = (Snapshot) obj;
                                    if (snapshot2 == null) {
                                        PipelineState pipelineState6 = PipelineState.ERROR;
                                        if (th2 instanceof PipelineException) {
                                            pipelineException = (PipelineException) th2;
                                        } else {
                                            pipelineException = objM20541a2;
                                        }
                                        if (pipelineException != 0) {
                                            pipelineErrorCode = pipelineException.f16574a;
                                        } else {
                                            pipelineErrorCode = objM20541a2;
                                        }
                                        snapshot2 = new Snapshot(screenAiOption4, pipelineState6, C7339v.f30921a, pipelineErrorCode);
                                    }
                                    interfaceC4422v2.mo4803e(snapshot2);
                                    TraceUtils.m6517b(str5);
                                }
                                return enumC9174a;
                            }
                            objM20541a2 = null;
                            pipeline2 = (Pipeline) concurrentHashMap.get(screenAiOption4);
                            if (pipeline2 != null) {
                                obj2 = pipeline2.f16511b;
                            } else {
                                obj2 = objM20541a2;
                            }
                            logger.mo6511c(str3 + " release semaphore " + obj2, new Object[0]);
                            pipeline3 = (Pipeline) concurrentHashMap.get(screenAiOption4);
                            if (pipeline3 != null) {
                                pipeline3.f16511b.m15948e();
                                objM20541a2 = unit;
                            }
                            thM14262a2 = Result.m14262a(objM20541a2);
                            if (thM14262a2 != null) {
                                logger.mo6510b(AbstractC10177l0.m19442h(str3, " ", thM14262a2.getMessage()), new Object[0]);
                            }
                            return Boolean.TRUE;
                        }
                    } catch (Throwable th12) {
                        th = th12;
                        str3 = str6;
                    }
                } catch (Throwable th13) {
                    th = th13;
                    screenAiOption2 = screenAiOption2;
                    str3 = str6;
                    str4 = str2;
                    interfaceC4422v0 = interfaceC4422v0;
                    logger = logger2;
                    j12 = j11;
                    screenAiOption4 = screenAiOption2;
                    j13 = j12;
                    objM20541a = AbstractC11267qe.m20541a(th);
                    j15 = j13;
                    str5 = str4;
                    interfaceC4422v1 = interfaceC4422v0;
                    thM14262a = Result.m14262a(objM20541a);
                    if (thM14262a != null) {
                        logger.mo6510b(AbstractC10177l0.m19442h(str3, " ", thM14262a.getMessage()), new Object[0]);
                        pipelineStage$analyze$2.f16594e = screenAiOption4;
                        objM20541a2 = null;
                        pipelineStage$analyze$2.f16595f = null;
                        pipelineStage$analyze$2.f16598s = null;
                        pipelineStage$analyze$2.f16586H = null;
                        pipelineStage$analyze$2.f16587L = null;
                        pipelineStage$analyze$2.f16588M = str5;
                        pipelineStage$analyze$2.f16589Q = null;
                        pipelineStage$analyze$2.f16591X = thM14262a;
                        pipelineStage$analyze$2.f16592Y = interfaceC4422v1;
                        pipelineStage$analyze$2.f16593Z = j15;
                        pipelineStage$analyze$2.f16597i2 = 3;
                        objM7861b = m7861b(screenAiOption4, pipelineStage$analyze$2);
                        if (objM7861b != enumC9174a) {
                            th2 = thM14262a;
                            interfaceC4422v2 = interfaceC4422v1;
                            obj = objM7861b;
                            snapshot2 = (Snapshot) obj;
                            if (snapshot2 == null) {
                                PipelineState pipelineState7 = PipelineState.ERROR;
                                if (th2 instanceof PipelineException) {
                                    pipelineException = (PipelineException) th2;
                                } else {
                                    pipelineException = objM20541a2;
                                }
                                if (pipelineException != 0) {
                                    pipelineErrorCode = pipelineException.f16574a;
                                } else {
                                    pipelineErrorCode = objM20541a2;
                                }
                                snapshot2 = new Snapshot(screenAiOption4, pipelineState7, C7339v.f30921a, pipelineErrorCode);
                            }
                            interfaceC4422v2.mo4803e(snapshot2);
                            TraceUtils.m6517b(str5);
                        }
                        return enumC9174a;
                    }
                    objM20541a2 = null;
                    pipeline2 = (Pipeline) concurrentHashMap.get(screenAiOption4);
                    if (pipeline2 != null) {
                        obj2 = pipeline2.f16511b;
                    } else {
                        obj2 = objM20541a2;
                    }
                    logger.mo6511c(str3 + " release semaphore " + obj2, new Object[0]);
                    pipeline3 = (Pipeline) concurrentHashMap.get(screenAiOption4);
                    if (pipeline3 != null) {
                        pipeline3.f16511b.m15948e();
                        objM20541a2 = unit;
                    }
                    thM14262a2 = Result.m14262a(objM20541a2);
                    if (thM14262a2 != null) {
                        logger.mo6510b(AbstractC10177l0.m19442h(str3, " ", thM14262a2.getMessage()), new Object[0]);
                    }
                    return Boolean.TRUE;
                }
            }
            return enumC9174a;
            snapshot = (Snapshot) AbstractC7332o.m15723K(0, interfaceC4422v0.mo4801a());
            if (snapshot != null) {
                zM7864a = snapshot.f16639b.m7864a();
            } else {
                zM7864a = false;
            }
            if (!zM7864a) {
                ScreenAiOption screenAiOption8 = screenAiOption2;
                str3 = str6;
                str4 = str2;
                interfaceC4422v0 = interfaceC4422v0;
                logger = logger2;
                pipelineStage = this;
                screenAiOption4 = screenAiOption8;
                j13 = j11;
                pipelineStage.f16576a.mo6511c(pipelineStage.f16585j + " return - entities", new Object[0]);
                j11 = j13;
                str5 = str4;
                j15 = j11;
                objM20541a = unit;
                interfaceC4422v1 = interfaceC4422v0;
                thM14262a = Result.m14262a(objM20541a);
                if (thM14262a != null) {
                    logger.mo6510b(AbstractC10177l0.m19442h(str3, " ", thM14262a.getMessage()), new Object[0]);
                    pipelineStage$analyze$2.f16594e = screenAiOption4;
                    objM20541a2 = null;
                    pipelineStage$analyze$2.f16595f = null;
                    pipelineStage$analyze$2.f16598s = null;
                    pipelineStage$analyze$2.f16586H = null;
                    pipelineStage$analyze$2.f16587L = null;
                    pipelineStage$analyze$2.f16588M = str5;
                    pipelineStage$analyze$2.f16589Q = null;
                    pipelineStage$analyze$2.f16591X = thM14262a;
                    pipelineStage$analyze$2.f16592Y = interfaceC4422v1;
                    pipelineStage$analyze$2.f16593Z = j15;
                    pipelineStage$analyze$2.f16597i2 = 3;
                    objM7861b = m7861b(screenAiOption4, pipelineStage$analyze$2);
                    if (objM7861b != enumC9174a) {
                        th2 = thM14262a;
                        interfaceC4422v2 = interfaceC4422v1;
                        obj = objM7861b;
                        snapshot2 = (Snapshot) obj;
                        if (snapshot2 == null) {
                            PipelineState pipelineState8 = PipelineState.ERROR;
                            if (th2 instanceof PipelineException) {
                                pipelineException = (PipelineException) th2;
                            } else {
                                pipelineException = objM20541a2;
                            }
                            if (pipelineException != 0) {
                                pipelineErrorCode = pipelineException.f16574a;
                            } else {
                                pipelineErrorCode = objM20541a2;
                            }
                            snapshot2 = new Snapshot(screenAiOption4, pipelineState8, C7339v.f30921a, pipelineErrorCode);
                        }
                        interfaceC4422v2.mo4803e(snapshot2);
                        TraceUtils.m6517b(str5);
                    }
                } else {
                    objM20541a2 = null;
                }
                pipeline2 = (Pipeline) concurrentHashMap.get(screenAiOption4);
                if (pipeline2 != null) {
                    obj2 = pipeline2.f16511b;
                } else {
                    obj2 = objM20541a2;
                }
                logger.mo6511c(str3 + " release semaphore " + obj2, new Object[0]);
                pipeline3 = (Pipeline) concurrentHashMap.get(screenAiOption4);
                if (pipeline3 != null) {
                    pipeline3.f16511b.m15948e();
                    objM20541a2 = unit;
                }
                thM14262a2 = Result.m14262a(objM20541a2);
                if (thM14262a2 != null) {
                    logger.mo6510b(AbstractC10177l0.m19442h(str3, " ", thM14262a2.getMessage()), new Object[0]);
                }
                return Boolean.TRUE;
            }
            TraceUtils.m6516a(str2);
            jCurrentTimeMillis = System.currentTimeMillis();
            clsM7844c = screenAiOption2.f16502a.m7844c();
            List list4 = screenAiContext3.f16480c;
            arrayList = new ArrayList();
            while (r9.hasNext()) {
                long j110 = jCurrentTimeMillis;
                onScreenEntity = (OnScreenEntity) obj4;
                if (!clsM7844c.isInstance(onScreenEntity)) {
                }
                jCurrentTimeMillis = j110;
            }
            j14 = jCurrentTimeMillis;
            if (!arrayList.isEmpty()) {
                if (AbstractC0878d0.m2384z(this.f16583h)) {
                    Snapshot snapshot4 = new Snapshot(screenAiOption2, PipelineState.END, arrayList, null);
                    logger2.mo6511c(str6 + " try emit(with injected) - " + snapshot4 + " : " + interfaceC4422v0.mo4803e(snapshot4), new Object[0]);
                }
                str5 = str2;
                interfaceC4422v0 = interfaceC4422v0;
                screenAiOption4 = screenAiOption2;
                str3 = str6;
                logger = logger2;
                j15 = j11;
                objM20541a = unit;
                interfaceC4422v1 = interfaceC4422v0;
                thM14262a = Result.m14262a(objM20541a);
                if (thM14262a != null) {
                    logger.mo6510b(AbstractC10177l0.m19442h(str3, " ", thM14262a.getMessage()), new Object[0]);
                    pipelineStage$analyze$2.f16594e = screenAiOption4;
                    objM20541a2 = null;
                    pipelineStage$analyze$2.f16595f = null;
                    pipelineStage$analyze$2.f16598s = null;
                    pipelineStage$analyze$2.f16586H = null;
                    pipelineStage$analyze$2.f16587L = null;
                    pipelineStage$analyze$2.f16588M = str5;
                    pipelineStage$analyze$2.f16589Q = null;
                    pipelineStage$analyze$2.f16591X = thM14262a;
                    pipelineStage$analyze$2.f16592Y = interfaceC4422v1;
                    pipelineStage$analyze$2.f16593Z = j15;
                    pipelineStage$analyze$2.f16597i2 = 3;
                    objM7861b = m7861b(screenAiOption4, pipelineStage$analyze$2);
                    if (objM7861b != enumC9174a) {
                        th2 = thM14262a;
                        interfaceC4422v2 = interfaceC4422v1;
                        obj = objM7861b;
                        snapshot2 = (Snapshot) obj;
                        if (snapshot2 == null) {
                            PipelineState pipelineState9 = PipelineState.ERROR;
                            if (th2 instanceof PipelineException) {
                                pipelineException = (PipelineException) th2;
                            } else {
                                pipelineException = objM20541a2;
                            }
                            if (pipelineException != 0) {
                                pipelineErrorCode = pipelineException.f16574a;
                            } else {
                                pipelineErrorCode = objM20541a2;
                            }
                            snapshot2 = new Snapshot(screenAiOption4, pipelineState9, C7339v.f30921a, pipelineErrorCode);
                        }
                        interfaceC4422v2.mo4803e(snapshot2);
                        TraceUtils.m6517b(str5);
                    }
                } else {
                    objM20541a2 = null;
                }
                pipeline2 = (Pipeline) concurrentHashMap.get(screenAiOption4);
                if (pipeline2 != null) {
                    obj2 = pipeline2.f16511b;
                } else {
                    obj2 = objM20541a2;
                }
                logger.mo6511c(str3 + " release semaphore " + obj2, new Object[0]);
                pipeline3 = (Pipeline) concurrentHashMap.get(screenAiOption4);
                if (pipeline3 != null) {
                    pipeline3.f16511b.m15948e();
                    objM20541a2 = unit;
                }
                thM14262a2 = Result.m14262a(objM20541a2);
                if (thM14262a2 != null) {
                    logger.mo6510b(AbstractC10177l0.m19442h(str3, " ", thM14262a2.getMessage()), new Object[0]);
                }
                return Boolean.TRUE;
            }
            str4 = str2;
            j12 = j11;
            c8952a = new C8952a(this, interfaceC4422v0, screenAiOption2, j14);
            pipelineStage$analyze$2.f16594e = screenAiOption2;
            pipelineStage$analyze$2.f16595f = null;
            pipelineStage$analyze$2.f16598s = null;
            pipelineStage$analyze$2.f16586H = null;
            pipelineStage$analyze$2.f16587L = null;
            pipelineStage$analyze$2.f16588M = str4;
            pipelineStage$analyze$2.f16589Q = interfaceC4422v0;
            pipelineStage$analyze$2.f16591X = this;
            pipelineStage$analyze$2.f16592Y = null;
            bitmap4 = bitmap2;
            pipelineStage$analyze$2.f16593Z = j12;
            pipelineStage$analyze$2.f16597i2 = 2;
            screenAiOption2 = screenAiOption2;
            str3 = str6;
            interfaceC4422v0 = interfaceC4422v0;
            str4 = str4;
            logger = logger2;
            j12 = j12;
            if (analyzer.mo7831b(bitmap4, list2, screenAiOption2, screenAiContext3, c8952a, pipelineStage$analyze$2) != enumC9174a) {
                pipelineStage = this;
                screenAiOption4 = screenAiOption2;
                j13 = j12;
                TelemetryRepository telemetryRepository3 = TelemetryRepository.f13428a;
                TimeTelemetryData timeTelemetryData3 = new TimeTelemetryData(j13, System.currentTimeMillis(), screenAiOption4.m7845a());
                telemetryRepository3.getClass();
                TelemetryRepository.m6702a(timeTelemetryData3);
                TraceUtils.m6517b(str4);
                pipelineStage.f16576a.mo6511c(pipelineStage.f16585j + " take " + (System.currentTimeMillis() - j13) + " ms", new Object[0]);
                pipelineStage.f16576a.mo6511c(pipelineStage.f16585j + " return - entities", new Object[0]);
                j11 = j13;
                str5 = str4;
                j15 = j11;
                objM20541a = unit;
                interfaceC4422v1 = interfaceC4422v0;
                thM14262a = Result.m14262a(objM20541a);
                if (thM14262a != null) {
                    logger.mo6510b(AbstractC10177l0.m19442h(str3, " ", thM14262a.getMessage()), new Object[0]);
                    pipelineStage$analyze$2.f16594e = screenAiOption4;
                    objM20541a2 = null;
                    pipelineStage$analyze$2.f16595f = null;
                    pipelineStage$analyze$2.f16598s = null;
                    pipelineStage$analyze$2.f16586H = null;
                    pipelineStage$analyze$2.f16587L = null;
                    pipelineStage$analyze$2.f16588M = str5;
                    pipelineStage$analyze$2.f16589Q = null;
                    pipelineStage$analyze$2.f16591X = thM14262a;
                    pipelineStage$analyze$2.f16592Y = interfaceC4422v1;
                    pipelineStage$analyze$2.f16593Z = j15;
                    pipelineStage$analyze$2.f16597i2 = 3;
                    objM7861b = m7861b(screenAiOption4, pipelineStage$analyze$2);
                    if (objM7861b != enumC9174a) {
                        th2 = thM14262a;
                        interfaceC4422v2 = interfaceC4422v1;
                        obj = objM7861b;
                        snapshot2 = (Snapshot) obj;
                        if (snapshot2 == null) {
                            PipelineState pipelineState10 = PipelineState.ERROR;
                            if (th2 instanceof PipelineException) {
                                pipelineException = (PipelineException) th2;
                            } else {
                                pipelineException = objM20541a2;
                            }
                            if (pipelineException != 0) {
                                pipelineErrorCode = pipelineException.f16574a;
                            } else {
                                pipelineErrorCode = objM20541a2;
                            }
                            snapshot2 = new Snapshot(screenAiOption4, pipelineState10, C7339v.f30921a, pipelineErrorCode);
                        }
                        interfaceC4422v2.mo4803e(snapshot2);
                        TraceUtils.m6517b(str5);
                    }
                } else {
                    objM20541a2 = null;
                }
                pipeline2 = (Pipeline) concurrentHashMap.get(screenAiOption4);
                if (pipeline2 != null) {
                    obj2 = pipeline2.f16511b;
                } else {
                    obj2 = objM20541a2;
                }
                logger.mo6511c(str3 + " release semaphore " + obj2, new Object[0]);
                pipeline3 = (Pipeline) concurrentHashMap.get(screenAiOption4);
                if (pipeline3 != null) {
                    pipeline3.f16511b.m15948e();
                    objM20541a2 = unit;
                }
                thM14262a2 = Result.m14262a(objM20541a2);
                if (thM14262a2 != null) {
                    logger.mo6510b(AbstractC10177l0.m19442h(str3, " ", thM14262a2.getMessage()), new Object[0]);
                }
                return Boolean.TRUE;
            }
        } catch (Throwable th14) {
            th = th14;
        }
        screenAiOption2 = screenAiOption3;
        analyzer = analyzerM7815a;
        bitmap2 = bitmap3;
        screenAiContext3 = screenAiContext2;
        pipeline = (Pipeline) concurrentHashMap.get(screenAiOption2);
        if (pipeline != null) {
            c7420h = pipeline.f16511b;
        } else {
            c7420h = null;
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(str6);
        str2 = str;
        sb3.append(" acquired semaphore ");
        sb3.append(c7420h);
        logger2.mo6511c(sb3.toString(), new Object[0]);
        screenAiEngineIAManager = this.f16584i;
        if (screenAiEngineIAManager != null) {
            String strName2 = screenAiOption2.f16502a.name();
            Locale locale2 = Locale.ROOT;
            String lowerCase3 = strName2.toLowerCase(locale2);
            AbstractC6405j.m14277e(lowerCase3, "toLowerCase(...)");
            String lowerCase4 = screenAiOption2.f16503b.name().toLowerCase(locale2);
            AbstractC6405j.m14277e(lowerCase4, "toLowerCase(...)");
            ConcurrentHashMap concurrentHashMap3 = screenAiEngineIAManager.f12861g;
            concurrentHashMap3.put(lowerCase3 + "-" + lowerCase4, "999999");
            concurrentHashMap3.put("all_duration", "-1");
        }
        return enumC9174a;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0050  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m7861b(ScreenAiOption screenAiOption, AbstractC9529c abstractC9529c) {
        PipelineStage$getFallbackPipelineSnapshot$1 pipelineStage$getFallbackPipelineSnapshot$1;
        ScreenAiOption screenAiOption2;
        Pipeline pipeline;
        if (abstractC9529c instanceof PipelineStage$getFallbackPipelineSnapshot$1) {
            pipelineStage$getFallbackPipelineSnapshot$1 = (PipelineStage$getFallbackPipelineSnapshot$1) abstractC9529c;
            int i11 = pipelineStage$getFallbackPipelineSnapshot$1.f16599H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                pipelineStage$getFallbackPipelineSnapshot$1.f16599H = i11 - Integer.MIN_VALUE;
            } else {
                pipelineStage$getFallbackPipelineSnapshot$1 = new PipelineStage$getFallbackPipelineSnapshot$1(this, abstractC9529c);
            }
        } else {
            pipelineStage$getFallbackPipelineSnapshot$1 = new PipelineStage$getFallbackPipelineSnapshot$1(this, abstractC9529c);
        }
        Object objM11846m = pipelineStage$getFallbackPipelineSnapshot$1.f16601f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = pipelineStage$getFallbackPipelineSnapshot$1.f16599H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM11846m);
            if (ScreenAiOption.WhenMappings.f16508b[screenAiOption.f16502a.ordinal()] == 1) {
                int i13 = ScreenAiOption.WhenMappings.f16507a[screenAiOption.f16503b.ordinal()];
                if (i13 == 1 || i13 == 2) {
                    screenAiOption2 = new ScreenAiOption(screenAiOption.f16502a, ScreenAiSubFeature.MULTILINGUAL, true);
                } else {
                    screenAiOption2 = null;
                }
            } else {
                screenAiOption2 = null;
            }
            if (screenAiOption2 == null || (pipeline = (Pipeline) this.f16581f.get(screenAiOption2)) == null) {
                return null;
            }
            this.f16576a.mo6509a(this.f16585j + " fallbackPipeline " + pipeline, new Object[0]);
            C4371d1 c4371d1 = pipeline.f16510a;
            pipelineStage$getFallbackPipelineSnapshot$1.f16600e = screenAiOption;
            pipelineStage$getFallbackPipelineSnapshot$1.f16599H = 1;
            objM11846m = AbstractC4374e1.m11846m(c4371d1, pipelineStage$getFallbackPipelineSnapshot$1);
            if (objM11846m == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            screenAiOption = pipelineStage$getFallbackPipelineSnapshot$1.f16600e;
            AbstractC11267qe.m20542b(objM11846m);
        }
        return Snapshot.m7865a((Snapshot) objM11846m, screenAiOption, null, 14);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0149  */
    /* JADX WARN: Code duplicated, block: B:51:0x016c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0178  */
    /* JADX WARN: Code duplicated, block: B:56:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:58:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:81:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x01f3 -> B:57:0x01fd). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: c */
    public final java.lang.Object m7862c(android.graphics.Bitmap r28, su.AbstractC9529c r29) {
        /*
            Method dump skipped, instruction units count: 657
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineStage.m7862c(android.graphics.Bitmap, su.c):java.lang.Object");
    }
}
