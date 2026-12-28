package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier;

import android.content.Context;
import android.graphics.Bitmap;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.SolutionConfig;
import com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.clip.ClipImageEncoder;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.NShotTinyVit;
import com.samsung.android.app.smartcapture.solution.util.TFLiteModelLoader;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import lu.C6864m;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import my.C7414b;
import org.tensorflow.lite.Interpreter;
import p021ay.AbstractC0878d0;
import p405qu.C8703g;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/TinyVitMiniLmClassifier;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/Classifier;", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TinyVitMiniLmClassifier implements Classifier {

    /* JADX INFO: renamed from: e */
    public static final C7414b f17240e;

    /* JADX INFO: renamed from: f */
    public static Interpreter f17241f;

    /* JADX INFO: renamed from: g */
    public static ClipImageEncoder f17242g;

    /* JADX INFO: renamed from: h */
    public static NShotTinyVit f17243h;

    /* JADX INFO: renamed from: i */
    public static final List f17244i;

    /* JADX INFO: renamed from: a */
    public final SolutionConfig f17245a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f17246b;

    /* JADX INFO: renamed from: c */
    public final String f17247c;

    /* JADX INFO: renamed from: d */
    public final float f17248d;

    @Metadata(m14255d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/TinyVitMiniLmClassifier$Companion;", "", "<init>", "()V", "TAG", "", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "interpreter", "Lorg/tensorflow/lite/Interpreter;", "imgEncoder", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/embedding/clip/ClipImageEncoder;", "nShot", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/NShotTinyVit;", "targetNShotCategories", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.TinyVitMiniLmClassifier$initialize$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.TinyVitMiniLmClassifier$initialize$1", m18691f = "TinyVitMiniLmClassifier.kt", m18692l = {296}, m18693m = "invokeSuspend", m18694v = 1)
    final class C26491 extends AbstractC9534h implements Function2 {

        /* JADX INFO: renamed from: H */
        public int f17277H;

        /* JADX INFO: renamed from: M */
        public final /* synthetic */ Context f17279M;

        /* JADX INFO: renamed from: e */
        public C7414b f17280e;

        /* JADX INFO: renamed from: f */
        public TinyVitMiniLmClassifier f17281f;

        /* JADX INFO: renamed from: s */
        public Context f17282s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26491(Context context, Continuation continuation) {
            super(2, continuation);
            this.f17279M = context;
        }

        @Override // su.AbstractC9527a
        public final Continuation create(Object obj, Continuation continuation) {
            return TinyVitMiniLmClassifier.this.new C26491(this.f17279M, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C26491) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            TinyVitMiniLmClassifier tinyVitMiniLmClassifier;
            C7414b c7414b;
            Context context;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i11 = this.f17277H;
            if (i11 == 0) {
                AbstractC11267qe.m20542b(obj);
                C7414b c7414b2 = TinyVitMiniLmClassifier.f17240e;
                this.f17280e = c7414b2;
                tinyVitMiniLmClassifier = TinyVitMiniLmClassifier.this;
                this.f17281f = tinyVitMiniLmClassifier;
                Context context2 = this.f17279M;
                this.f17282s = context2;
                this.f17277H = 1;
                if (c7414b2.mo14314a(this) == enumC9174a) {
                    return enumC9174a;
                }
                c7414b = c7414b2;
                context = context2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                context = this.f17282s;
                tinyVitMiniLmClassifier = this.f17281f;
                c7414b = this.f17280e;
                AbstractC11267qe.m20542b(obj);
            }
            try {
                return Boolean.valueOf(TinyVitMiniLmClassifier.m8139c(tinyVitMiniLmClassifier, context));
            } finally {
                c7414b.mo14315d(null);
            }
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.TinyVitMiniLmClassifier$release$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.TinyVitMiniLmClassifier$release$1", m18691f = "TinyVitMiniLmClassifier.kt", m18692l = {296}, m18693m = "invokeSuspend", m18694v = 1)
    final class C26501 extends AbstractC9534h implements Function2 {

        /* JADX INFO: renamed from: e */
        public C7414b f17284e;

        /* JADX INFO: renamed from: f */
        public TinyVitMiniLmClassifier f17285f;

        /* JADX INFO: renamed from: s */
        public int f17286s;

        public C26501(Continuation continuation) {
            super(2, continuation);
        }

        @Override // su.AbstractC9527a
        public final Continuation create(Object obj, Continuation continuation) {
            return TinyVitMiniLmClassifier.this.new C26501(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C26501) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            C7414b c7414b;
            TinyVitMiniLmClassifier tinyVitMiniLmClassifier;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i11 = this.f17286s;
            if (i11 == 0) {
                AbstractC11267qe.m20542b(obj);
                C7414b c7414b2 = TinyVitMiniLmClassifier.f17240e;
                this.f17284e = c7414b2;
                TinyVitMiniLmClassifier tinyVitMiniLmClassifier2 = TinyVitMiniLmClassifier.this;
                this.f17285f = tinyVitMiniLmClassifier2;
                this.f17286s = 1;
                if (c7414b2.mo14314a(this) == enumC9174a) {
                    return enumC9174a;
                }
                c7414b = c7414b2;
                tinyVitMiniLmClassifier = tinyVitMiniLmClassifier2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                tinyVitMiniLmClassifier = this.f17285f;
                c7414b = this.f17284e;
                AbstractC11267qe.m20542b(obj);
            }
            try {
                tinyVitMiniLmClassifier.f17246b.mo6511c("release", new Object[0]);
                ClipImageEncoder clipImageEncoder = TinyVitMiniLmClassifier.f17242g;
                if (clipImageEncoder != null) {
                    clipImageEncoder.m8089c();
                }
                Interpreter interpreter = TinyVitMiniLmClassifier.f17241f;
                if (interpreter != null) {
                    interpreter.close();
                }
                TinyVitMiniLmClassifier.f17242g = null;
                TinyVitMiniLmClassifier.f17241f = null;
                TinyVitMiniLmClassifier.f17243h = null;
                return Unit.f28134a;
            } finally {
                c7414b.mo14315d(null);
            }
        }
    }

    static {
        new Companion(0);
        f17240e = new C7414b();
        f17244i = AbstractC7333p.m15780j("shopping", "place", "reservation", "event");
    }

    public TinyVitMiniLmClassifier(SolutionConfig solutionConfig) {
        this.f17245a = solutionConfig;
        Logger.f13199a.getClass();
        this.f17246b = Logger.Companion.m6513b("TinyVitMiniLmClassifier");
        this.f17247c = "expt_145_e4.tflite";
        this.f17248d = 0.5f;
    }

    /* JADX INFO: renamed from: b */
    public static final OcrData m8138b(TinyVitMiniLmClassifier tinyVitMiniLmClassifier, List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof TextEntity) {
                arrayList.add(obj);
            }
        }
        TextEntity textEntity = (TextEntity) AbstractC7332o.m15722J(arrayList);
        if (textEntity != null) {
            return textEntity.f16755b;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m8139c(TinyVitMiniLmClassifier tinyVitMiniLmClassifier, Context context) {
        Object objM20541a;
        LoggerBase loggerBase = tinyVitMiniLmClassifier.f17246b;
        try {
            boolean z9 = true;
            if (f17241f == null) {
                loggerBase.mo6511c("Load interpreter", new Object[0]);
                TFLiteModelLoader tFLiteModelLoader = TFLiteModelLoader.f17651a;
                String str = tinyVitMiniLmClassifier.f17247c;
                tFLiteModelLoader.getClass();
                f17241f = TFLiteModelLoader.m8306a(context, str, true, false);
            }
            if (f17242g == null) {
                loggerBase.mo6511c("Load imgEncoder", new Object[0]);
                f17242g = new ClipImageEncoder(context);
            }
            if (f17243h == null) {
                loggerBase.mo6511c("Load NShotTinyVit", new Object[0]);
                NShotTinyVit nShotTinyVit = new NShotTinyVit(context);
                try {
                    nShotTinyVit.m8145e();
                    nShotTinyVit.m8144d();
                } catch (Exception e2) {
                    nShotTinyVit.f17292b.mo6510b("Error loading NShotTinyVit: " + e2.getMessage(), new Object[0]);
                    z9 = false;
                }
                if (z9) {
                    f17243h = nShotTinyVit;
                    loggerBase.mo6511c("NShotTinyVit loaded successfully", new Object[0]);
                } else {
                    loggerBase.mo6510b("Failed to load NShotTinyVit", new Object[0]);
                }
            }
            objM20541a = Boolean.TRUE;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            loggerBase.mo6510b(String.valueOf(thM14262a.getMessage()), new Object[0]);
        }
        Boolean bool = Boolean.FALSE;
        if (objM20541a instanceof C6864m) {
            objM20541a = bool;
        }
        return ((Boolean) objM20541a).booleanValue();
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.Classifier
    /* JADX INFO: renamed from: a */
    public final List mo8109a(Context context, Bitmap bitmap, List collectedOnScreenEntityList, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(collectedOnScreenEntityList, "collectedOnScreenEntityList");
        return (List) AbstractC0878d0.m2349G(C8703g.f36530a, new TinyVitMiniLmClassifier$classify$1(this, context, screenAiContext, collectedOnScreenEntityList, bitmap, null));
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.Classifier
    public final void initialize(Context context) throws Throwable {
        AbstractC6405j.m14278f(context, "context");
        AbstractC0878d0.m2349G(C8703g.f36530a, new C26491(context, null));
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.Classifier
    public final void release() throws Throwable {
        AbstractC0878d0.m2349G(C8703g.f36530a, new C26501(null));
    }
}
