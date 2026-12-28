package com.samsung.android.app.smartcapture.screenshot.textextraction;

import android.graphics.Bitmap;
import android.net.Uri;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.C2157e;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.solution.ScreenAiEngine;
import com.samsung.android.app.smartcapture.solution.feature.ScreenAnalysisImpl;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContextKt;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiFeature;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiSubFeature;
import cy.C3583d;
import il.C5684a;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import mu.AbstractC7329l;
import mu.C7339v;
import p004a3.AbstractC0073a;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0915p1;
import p203hy.AbstractC5528m;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9531e;
import su.AbstractC9534h;
import su.InterfaceC9530d;
import tj.RunnableC9803h;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m14256d2 = {"<anonymous>", ""}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.screenshot.textextraction.ScreenAiDelegate$analyze$ocrExtraction$1", m18691f = "ScreenAiDelegate.kt", m18692l = {79, 132, 133, 137, 150}, m18693m = "invokeSuspend", m18694v = 1)
final class ScreenAiDelegate$analyze$ocrExtraction$1 extends AbstractC9534h implements Function1 {

    /* JADX INFO: renamed from: H */
    public C2157e f15115H;

    /* JADX INFO: renamed from: L */
    public Bitmap f15116L;

    /* JADX INFO: renamed from: M */
    public ScreenAiContext f15117M;

    /* JADX INFO: renamed from: Q */
    public ScreenAiOption f15118Q;

    /* JADX INFO: renamed from: V1 */
    public int f15119V1;

    /* JADX INFO: renamed from: X */
    public ScreenAiOption f15120X;

    /* JADX INFO: renamed from: Y */
    public Object f15121Y;

    /* JADX INFO: renamed from: Z */
    public int f15122Z;

    /* JADX INFO: renamed from: e */
    public long f15123e;

    /* JADX INFO: renamed from: f */
    public ScreenAiDelegate f15124f;

    /* JADX INFO: renamed from: h2 */
    public final /* synthetic */ ScreenAiDelegate f15125h2;

    /* JADX INFO: renamed from: i2 */
    public final /* synthetic */ Uri f15126i2;

    /* JADX INFO: renamed from: j2 */
    public final /* synthetic */ RunnableC9803h f15127j2;

    /* JADX INFO: renamed from: k2 */
    public final /* synthetic */ C2157e f15128k2;

    /* JADX INFO: renamed from: l2 */
    public final /* synthetic */ C2157e f15129l2;

    /* JADX INFO: renamed from: s */
    public C2157e f15130s;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.screenshot.textextraction.ScreenAiDelegate$analyze$ocrExtraction$1$3 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.screenshot.textextraction.ScreenAiDelegate$analyze$ocrExtraction$1$3", m18691f = "ScreenAiDelegate.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
    final class C25093 extends AbstractC9534h implements Function2 {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C2157e f15163e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25093(C2157e c2157e, Continuation continuation) {
            super(2, continuation);
            this.f15163e = c2157e;
        }

        @Override // su.AbstractC9527a
        public final Continuation create(Object obj, Continuation continuation) {
            return new C25093(this.f15163e, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C25093 c25093 = (C25093) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.f28134a;
            c25093.invokeSuspend(unit);
            return unit;
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            AbstractC11267qe.m20542b(obj);
            this.f15163e.accept(C7339v.f30921a);
            return Unit.f28134a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenAiDelegate$analyze$ocrExtraction$1(ScreenAiDelegate screenAiDelegate, Uri uri, RunnableC9803h runnableC9803h, C2157e c2157e, C2157e c2157e2, Continuation continuation) {
        super(1, continuation);
        this.f15125h2 = screenAiDelegate;
        this.f15126i2 = uri;
        this.f15127j2 = runnableC9803h;
        this.f15128k2 = c2157e;
        this.f15129l2 = c2157e2;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Continuation continuation) {
        return new ScreenAiDelegate$analyze$ocrExtraction$1(this.f15125h2, this.f15126i2, this.f15127j2, this.f15128k2, this.f15129l2, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((ScreenAiDelegate$analyze$ocrExtraction$1) create((Continuation) obj)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x020f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0211  */
    /* JADX WARN: Code duplicated, block: B:54:0x0231  */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0290, code lost:
    
        if (p021ay.AbstractC0878d0.m2355M(r0, r2, r25) == r8) goto L62;
     */
    @Override // su.AbstractC9527a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        long j11;
        long j12;
        ScreenAiOption screenAiOption;
        Set setM15683Q;
        C2157e c2157e;
        ScreenAiContext screenAiContext;
        ScreenAiOption screenAiOption2;
        Bitmap bitmap;
        C2157e c2157e2;
        long j13;
        int i11;
        C0915p1 c0915p1M2345C;
        long j14;
        Job jobM2345C;
        ScreenAiDelegate screenAiDelegate = this.f15125h2;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = this.f15119V1;
        C2157e c2157e3 = this.f15129l2;
        try {
            if (i12 != 0) {
                if (i12 == 1) {
                    i11 = this.f15122Z;
                    long j15 = this.f15123e;
                    setM15683Q = (Set) this.f15121Y;
                    ScreenAiOption screenAiOption3 = this.f15120X;
                    screenAiOption = this.f15118Q;
                    screenAiContext = this.f15117M;
                    bitmap = this.f15116L;
                    c2157e2 = this.f15115H;
                    c2157e = this.f15130s;
                    ScreenAiDelegate screenAiDelegate2 = this.f15124f;
                    AbstractC11267qe.m20542b(obj);
                    j13 = j15;
                    screenAiOption2 = screenAiOption3;
                    screenAiDelegate = screenAiDelegate2;
                    C2157e c2157e4 = c2157e;
                    Log.m6501a("ScreenAiDelegate", "Start analyze()");
                    int i13 = ScreenAiDelegate.f15107h;
                    LinkedHashMap linkedHashMapM7827d = ((ScreenAnalysisImpl) screenAiDelegate.m7440c()).m7827d(bitmap, setM15683Q, screenAiContext);
                    ExecutorC6236e executorC6236e = ExecutorC6236e.f27668c;
                    c0915p1M2345C = AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(executorC6236e), null, null, new C2503xeb11860d(linkedHashMapM7827d, screenAiOption2, j13, c2157e4, null), 3);
                    j14 = j13;
                    jobM2345C = AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(executorC6236e), null, null, new ScreenAiDelegate$analyze$ocrExtraction$1$1$textExtractionJob$1(linkedHashMapM7827d, screenAiOption, j13, c2157e2, null), 3);
                    this.f15124f = null;
                    this.f15130s = null;
                    this.f15115H = null;
                    this.f15116L = null;
                    this.f15117M = null;
                    this.f15118Q = null;
                    this.f15120X = null;
                    this.f15121Y = jobM2345C;
                    this.f15123e = j14;
                    this.f15122Z = i11;
                    this.f15119V1 = 2;
                    if (c0915p1M2345C.mo2426l(this) == enumC9174a) {
                        j12 = j14;
                        this.f15124f = null;
                        this.f15130s = null;
                        this.f15115H = null;
                        this.f15116L = null;
                        this.f15117M = null;
                        this.f15118Q = null;
                        this.f15120X = null;
                        this.f15121Y = null;
                        this.f15123e = j12;
                        this.f15122Z = i11;
                        this.f15119V1 = 3;
                        if (jobM2345C.mo2426l(this) == enumC9174a) {
                        }
                        AbstractC9531e.m18695a(Log.m6504d("ScreenAiDelegate", "jobs done"));
                    }
                    return enumC9174a;
                }
                if (i12 == 2) {
                    i11 = this.f15122Z;
                    j12 = this.f15123e;
                    jobM2345C = (Job) this.f15121Y;
                    AbstractC11267qe.m20542b(obj);
                    this.f15124f = null;
                    this.f15130s = null;
                    this.f15115H = null;
                    this.f15116L = null;
                    this.f15117M = null;
                    this.f15118Q = null;
                    this.f15120X = null;
                    this.f15121Y = null;
                    this.f15123e = j12;
                    this.f15122Z = i11;
                    this.f15119V1 = 3;
                    if (jobM2345C.mo2426l(this) == enumC9174a) {
                        return enumC9174a;
                    }
                    AbstractC9531e.m18695a(Log.m6504d("ScreenAiDelegate", "jobs done"));
                } else if (i12 == 3) {
                    j12 = this.f15123e;
                    AbstractC11267qe.m20542b(obj);
                    AbstractC9531e.m18695a(Log.m6504d("ScreenAiDelegate", "jobs done"));
                } else if (i12 == 4) {
                    j12 = this.f15123e;
                    AbstractC11267qe.m20542b(obj);
                } else {
                    if (i12 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return Unit.f28134a;
            }
            AbstractC11267qe.m20542b(obj);
            long jCurrentTimeMillis = System.currentTimeMillis();
            Bitmap bitmapM6472i = ImageUtils.m6472i(screenAiDelegate.f15109b);
            if (bitmapM6472i != null) {
                Uri uri = this.f15126i2;
                RunnableC9803h runnableC9803h = this.f15127j2;
                C2157e c2157e5 = this.f15128k2;
                j11 = jCurrentTimeMillis;
                ScreenAiContext screenAiContextM7841a = ScreenAiContextKt.m7841a(new C5684a(bitmapM6472i, uri, null, screenAiDelegate, 2));
                screenAiOption = new ScreenAiOption(ScreenAiFeature.TEXT_EXTRACTION, ScreenAiSubFeature.MULTILINGUAL, true);
                ScreenAiOption screenAiOption4 = new ScreenAiOption(ScreenAiFeature.MULTIMODAL_INFERENCE, ScreenAiSubFeature.MULTIMODAL_CLASSIFICATION_RULE_CAPTURE, true);
                setM15683Q = AbstractC7329l.m15683Q(new ScreenAiOption[]{screenAiOption, screenAiOption4});
                Log.m6501a("ScreenAiDelegate", "Start isAnalyzable()");
                ScreenAiEngine.f16395a.getClass();
                ScreenAiEngine.m7816a();
                Set set = setM15683Q;
                if (!(set instanceof Collection) || !set.isEmpty()) {
                    Iterator it = set.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            ScreenAiOption screenAiOption5 = (ScreenAiOption) it.next();
                            ScreenAnalysisImpl screenAnalysisImpl = (ScreenAnalysisImpl) screenAiDelegate.m7440c();
                            screenAnalysisImpl.getClass();
                            Iterator it2 = it;
                            AbstractC6405j.m14278f(screenAiOption5, "screenAiOption");
                            if (screenAnalysisImpl.f16398a.m7815a(screenAiOption5.f16502a).mo7834e(bitmapM6472i, screenAiOption5, screenAiContextM7841a)) {
                                it = it2;
                            } else {
                                Log.m6504d("ScreenAiDelegate", "Texts were not detected on the image");
                                C6237f c6237f = AbstractC0899k0.f3948a;
                                C3583d c3583d = AbstractC5528m.f25392a;
                                ScreenAiDelegate$analyze$ocrExtraction$1$1$3 screenAiDelegate$analyze$ocrExtraction$1$1$3 = new ScreenAiDelegate$analyze$ocrExtraction$1$1$3(c2157e3, null);
                                this.f15124f = null;
                                this.f15130s = null;
                                this.f15115H = null;
                                this.f15116L = null;
                                this.f15117M = null;
                                this.f15123e = j11;
                                this.f15122Z = 0;
                                this.f15119V1 = 4;
                                if (AbstractC0878d0.m2355M(c3583d, screenAiDelegate$analyze$ocrExtraction$1$1$3, this) == enumC9174a) {
                                }
                            }
                        }
                        return enumC9174a;
                    }
                }
                Log.m6504d("ScreenAiDelegate", "Texts were detected on the image");
                C6237f c6237f2 = AbstractC0899k0.f3948a;
                C3583d c3583d2 = AbstractC5528m.f25392a;
                ScreenAiDelegate$analyze$ocrExtraction$1$1$2 screenAiDelegate$analyze$ocrExtraction$1$1$2 = new ScreenAiDelegate$analyze$ocrExtraction$1$1$2(runnableC9803h, null);
                this.f15124f = screenAiDelegate;
                c2157e = c2157e5;
                this.f15130s = c2157e;
                this.f15115H = c2157e3;
                this.f15116L = bitmapM6472i;
                this.f15117M = screenAiContextM7841a;
                this.f15118Q = screenAiOption;
                this.f15120X = screenAiOption4;
                this.f15121Y = setM15683Q;
                this.f15123e = j11;
                this.f15122Z = 0;
                this.f15119V1 = 1;
                if (AbstractC0878d0.m2355M(c3583d2, screenAiDelegate$analyze$ocrExtraction$1$1$2, this) != enumC9174a) {
                    screenAiContext = screenAiContextM7841a;
                    screenAiOption2 = screenAiOption4;
                    bitmap = bitmapM6472i;
                    c2157e2 = c2157e3;
                    j13 = j11;
                    i11 = 0;
                    C2157e c2157e6 = c2157e;
                    Log.m6501a("ScreenAiDelegate", "Start analyze()");
                    int i14 = ScreenAiDelegate.f15107h;
                    LinkedHashMap linkedHashMapM7827d2 = ((ScreenAnalysisImpl) screenAiDelegate.m7440c()).m7827d(bitmap, setM15683Q, screenAiContext);
                    ExecutorC6236e executorC6236e2 = ExecutorC6236e.f27668c;
                    c0915p1M2345C = AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(executorC6236e2), null, null, new C2503xeb11860d(linkedHashMapM7827d2, screenAiOption2, j13, c2157e6, null), 3);
                    j14 = j13;
                    jobM2345C = AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(executorC6236e2), null, null, new ScreenAiDelegate$analyze$ocrExtraction$1$1$textExtractionJob$1(linkedHashMapM7827d2, screenAiOption, j13, c2157e2, null), 3);
                    this.f15124f = null;
                    this.f15130s = null;
                    this.f15115H = null;
                    this.f15116L = null;
                    this.f15117M = null;
                    this.f15118Q = null;
                    this.f15120X = null;
                    this.f15121Y = jobM2345C;
                    this.f15123e = j14;
                    this.f15122Z = i11;
                    this.f15119V1 = 2;
                    if (c0915p1M2345C.mo2426l(this) == enumC9174a) {
                        j12 = j14;
                        this.f15124f = null;
                        this.f15130s = null;
                        this.f15115H = null;
                        this.f15116L = null;
                        this.f15117M = null;
                        this.f15118Q = null;
                        this.f15120X = null;
                        this.f15121Y = null;
                        this.f15123e = j12;
                        this.f15122Z = i11;
                        this.f15119V1 = 3;
                        if (jobM2345C.mo2426l(this) == enumC9174a) {
                        }
                        AbstractC9531e.m18695a(Log.m6504d("ScreenAiDelegate", "jobs done"));
                    }
                }
                return enumC9174a;
            }
            j11 = jCurrentTimeMillis;
            AbstractC9531e.m18695a(Log.m6504d("ScreenAiDelegate", "bitmap is null"));
            j12 = j11;
            Log.m6504d("ScreenAiDelegate", "[ScreenShot][Latency] AllExtraction: " + (System.currentTimeMillis() - j12) + " ms");
        } catch (Exception e2) {
            AbstractC0073a.m148D("ScreenAnalysis failed: ", e2.getMessage(), "ScreenAiDelegate");
            C6237f c6237f3 = AbstractC0899k0.f3948a;
            C3583d c3583d3 = AbstractC5528m.f25392a;
            C25093 c25093 = new C25093(c2157e3, null);
            this.f15124f = null;
            this.f15130s = null;
            this.f15115H = null;
            this.f15116L = null;
            this.f15117M = null;
            this.f15118Q = null;
            this.f15120X = null;
            this.f15121Y = null;
            this.f15119V1 = 5;
        }
        return Unit.f28134a;
    }
}
