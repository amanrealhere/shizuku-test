package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal;

import android.content.Context;
import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.Classifier;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.OpenGraphClassifierFactory;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.OpenGraphCommunicationClassifier;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.OpenGraphSocialMediaClassifier;
import com.samsung.android.ocr.MOCRLang;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p086d7.C3952j;
import p131ey.AbstractC4374e1;
import p131ey.InterfaceC4387j;
import p131ey.InterfaceC4390k;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.OpenGraphSolutionAdapter$getOpenGraphResults$1", m18691f = "OpenGraphSolutionAdapter.kt", m18692l = {75}, m18693m = "invokeSuspend", m18694v = 1)
final class OpenGraphSolutionAdapter$getOpenGraphResults$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ Context f17135H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ Bitmap f17136L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ List f17137M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ ScreenAiOption f17138Q;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ ArrayList f17139X;

    /* JADX INFO: renamed from: e */
    public int f17140e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ScreenAiContext f17141f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ OpenGraphSolutionAdapter f17142s;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.OpenGraphSolutionAdapter$getOpenGraphResults$1$1 */
    @Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/Classification;", "classification", "Ley/j;", "", "Lcom/samsung/android/app/smartcapture/solution/model/MultimodalEntity;", "<anonymous>", "(Lcom/samsung/android/app/smartcapture/solution/model/Classification;)Ley/j;"}, m14257k = 3, m14258mv = {2, 2, 0})
    @InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.OpenGraphSolutionAdapter$getOpenGraphResults$1$1", m18691f = "OpenGraphSolutionAdapter.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
    final class C26411 extends AbstractC9534h implements Function2 {

        /* JADX INFO: renamed from: H */
        public final /* synthetic */ Bitmap f17143H;

        /* JADX INFO: renamed from: L */
        public final /* synthetic */ List f17144L;

        /* JADX INFO: renamed from: M */
        public final /* synthetic */ ScreenAiOption f17145M;

        /* JADX INFO: renamed from: Q */
        public final /* synthetic */ ScreenAiContext f17146Q;

        /* JADX INFO: renamed from: e */
        public /* synthetic */ Object f17147e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ OpenGraphSolutionAdapter f17148f;

        /* JADX INFO: renamed from: s */
        public final /* synthetic */ Context f17149s;

        /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.OpenGraphSolutionAdapter$getOpenGraphResults$1$1$1, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m14256d2 = {"Ley/k;", "", "Lcom/samsung/android/app/smartcapture/solution/model/MultimodalEntity;", "", "<anonymous>", "(Ley/k;)V"}, m14257k = 3, m14258mv = {2, 2, 0})
        @InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.OpenGraphSolutionAdapter$getOpenGraphResults$1$1$1", m18691f = "OpenGraphSolutionAdapter.kt", m18692l = {MOCRLang.JAPANESE}, m18693m = "invokeSuspend", m18694v = 1)
        final class AnonymousClass1 extends AbstractC9534h implements Function2 {

            /* JADX INFO: renamed from: H */
            public final /* synthetic */ Classification f17150H;

            /* JADX INFO: renamed from: L */
            public final /* synthetic */ Context f17151L;

            /* JADX INFO: renamed from: M */
            public final /* synthetic */ Bitmap f17152M;

            /* JADX INFO: renamed from: Q */
            public final /* synthetic */ List f17153Q;

            /* JADX INFO: renamed from: X */
            public final /* synthetic */ ScreenAiOption f17154X;

            /* JADX INFO: renamed from: Y */
            public final /* synthetic */ ScreenAiContext f17155Y;

            /* JADX INFO: renamed from: e */
            public int f17156e;

            /* JADX INFO: renamed from: f */
            public /* synthetic */ Object f17157f;

            /* JADX INFO: renamed from: s */
            public final /* synthetic */ OpenGraphSolutionAdapter f17158s;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(OpenGraphSolutionAdapter openGraphSolutionAdapter, Classification classification, Context context, Bitmap bitmap, List list, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext, Continuation continuation) {
                super(2, continuation);
                this.f17158s = openGraphSolutionAdapter;
                this.f17150H = classification;
                this.f17151L = context;
                this.f17152M = bitmap;
                this.f17153Q = list;
                this.f17154X = screenAiOption;
                this.f17155Y = screenAiContext;
            }

            @Override // su.AbstractC9527a
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f17158s, this.f17150H, this.f17151L, this.f17152M, this.f17153Q, this.f17154X, this.f17155Y, continuation);
                anonymousClass1.f17157f = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((InterfaceC4390k) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            }

            /* JADX WARN: Code duplicated, block: B:17:0x0048  */
            /* JADX WARN: Code duplicated, block: B:19:0x0058  */
            /* JADX WARN: Code duplicated, block: B:21:0x007f A[RETURN] */
            /* JADX WARN: Instruction removed from duplicated block: B:19:0x0058, please report this as an issue */
            @Override // su.AbstractC9527a
            public final Object invokeSuspend(Object obj) {
                Classifier openGraphSocialMediaClassifier;
                Classifier classifier;
                List listMo8109a;
                InterfaceC4390k interfaceC4390k = (InterfaceC4390k) this.f17157f;
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i11 = this.f17156e;
                if (i11 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    OpenGraphClassifierFactory.f17220a.getClass();
                    Classification classification = this.f17150H;
                    AbstractC6405j.m14278f(classification, "classification");
                    int i12 = OpenGraphClassifierFactory.WhenMappings.f17221a[classification.ordinal()];
                    if (i12 != 1) {
                        if (i12 != 2) {
                            classifier = null;
                        } else {
                            openGraphSocialMediaClassifier = new OpenGraphCommunicationClassifier();
                        }
                        if (classifier != null) {
                            listMo8109a = classifier.mo8109a(this.f17151L, this.f17152M, this.f17153Q, this.f17154X, this.f17155Y);
                            if (listMo8109a != null) {
                                this.f17158s.f17134a.m6514d("getOpenGraphResults " + classification + " done", new Object[0]);
                                this.f17157f = null;
                                this.f17156e = 1;
                                if (interfaceC4390k.mo2071h(listMo8109a, this) == enumC9174a) {
                                    return enumC9174a;
                                }
                            }
                        }
                    } else {
                        openGraphSocialMediaClassifier = new OpenGraphSocialMediaClassifier();
                    }
                    classifier = openGraphSocialMediaClassifier;
                    if (classifier != null) {
                        listMo8109a = classifier.mo8109a(this.f17151L, this.f17152M, this.f17153Q, this.f17154X, this.f17155Y);
                        if (listMo8109a != null) {
                            this.f17158s.f17134a.m6514d("getOpenGraphResults " + classification + " done", new Object[0]);
                            this.f17157f = null;
                            this.f17156e = 1;
                            if (interfaceC4390k.mo2071h(listMo8109a, this) == enumC9174a) {
                                return enumC9174a;
                            }
                        }
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return Unit.f28134a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26411(OpenGraphSolutionAdapter openGraphSolutionAdapter, Context context, Bitmap bitmap, List list, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext, Continuation continuation) {
            super(2, continuation);
            this.f17148f = openGraphSolutionAdapter;
            this.f17149s = context;
            this.f17143H = bitmap;
            this.f17144L = list;
            this.f17145M = screenAiOption;
            this.f17146Q = screenAiContext;
        }

        @Override // su.AbstractC9527a
        public final Continuation create(Object obj, Continuation continuation) {
            C26411 c26411 = new C26411(this.f17148f, this.f17149s, this.f17143H, this.f17144L, this.f17145M, this.f17146Q, continuation);
            c26411.f17147e = obj;
            return c26411;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C26411) create((Classification) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            Classification classification = (Classification) this.f17147e;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            AbstractC11267qe.m20542b(obj);
            return new C3952j(new AnonymousClass1(this.f17148f, classification, this.f17149s, this.f17143H, this.f17144L, this.f17145M, this.f17146Q, null));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenGraphSolutionAdapter$getOpenGraphResults$1(ScreenAiContext screenAiContext, OpenGraphSolutionAdapter openGraphSolutionAdapter, Context context, Bitmap bitmap, List list, ScreenAiOption screenAiOption, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.f17141f = screenAiContext;
        this.f17142s = openGraphSolutionAdapter;
        this.f17135H = context;
        this.f17136L = bitmap;
        this.f17137M = list;
        this.f17138Q = screenAiOption;
        this.f17139X = arrayList;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new OpenGraphSolutionAdapter$getOpenGraphResults$1(this.f17141f, this.f17142s, this.f17135H, this.f17136L, this.f17137M, this.f17138Q, this.f17139X, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OpenGraphSolutionAdapter$getOpenGraphResults$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        ScreenAiContext screenAiContext = this.f17141f;
        Map map = screenAiContext.f16483f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f17140e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            C3952j c3952j = new C3952j(1, map.keySet());
            int size = map.size();
            if (size < 1) {
                size = 1;
            }
            final InterfaceC4387j interfaceC4387jM11850q = AbstractC4374e1.m11850q(c3952j, size, new C26411(this.f17142s, this.f17135H, this.f17136L, this.f17137M, this.f17138Q, screenAiContext, null));
            InterfaceC4387j interfaceC4387j = new InterfaceC4387j() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.OpenGraphSolutionAdapter$getOpenGraphResults$1$invokeSuspend$$inlined$filter$1

                /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.OpenGraphSolutionAdapter$getOpenGraphResults$1$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
                public final class AnonymousClass2<T> implements InterfaceC4390k {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ InterfaceC4390k f17161a;

                    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.OpenGraphSolutionAdapter$getOpenGraphResults$1$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
                    @InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.OpenGraphSolutionAdapter$getOpenGraphResults$1$invokeSuspend$$inlined$filter$1$2", m18691f = "OpenGraphSolutionAdapter.kt", m18692l = {MOCRLang.CYRILLIC}, m18693m = "emit", m18694v = 1)
                    public final class AnonymousClass1 extends AbstractC9529c {

                        /* JADX INFO: renamed from: e */
                        public /* synthetic */ Object f17162e;

                        /* JADX INFO: renamed from: f */
                        public int f17163f;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // su.AbstractC9527a
                        public final Object invokeSuspend(Object obj) {
                            this.f17162e = obj;
                            this.f17163f |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.mo2071h(null, this);
                        }
                    }

                    public AnonymousClass2(InterfaceC4390k interfaceC4390k) {
                        this.f17161a = interfaceC4390k;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    @Override // p131ey.InterfaceC4390k
                    /* JADX INFO: renamed from: h */
                    public final Object mo2071h(Object obj, Continuation continuation) {
                        AnonymousClass1 anonymousClass1;
                        if (continuation instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) continuation;
                            int i11 = anonymousClass1.f17163f;
                            if ((i11 & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.f17163f = i11 - Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                        Object obj2 = anonymousClass1.f17162e;
                        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                        int i12 = anonymousClass1.f17163f;
                        if (i12 == 0) {
                            AbstractC11267qe.m20542b(obj2);
                            if (!((List) obj).isEmpty()) {
                                anonymousClass1.f17163f = 1;
                                if (this.f17161a.mo2071h(obj, anonymousClass1) == enumC9174a) {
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
                    Object objMo2086c = interfaceC4387jM11850q.mo2086c(new AnonymousClass2(interfaceC4390k), continuation);
                    return objMo2086c == EnumC9174a.COROUTINE_SUSPENDED ? objMo2086c : Unit.f28134a;
                }
            };
            final ArrayList arrayList = this.f17139X;
            InterfaceC4390k interfaceC4390k = new InterfaceC4390k() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.OpenGraphSolutionAdapter$getOpenGraphResults$1.3
                @Override // p131ey.InterfaceC4390k
                /* JADX INFO: renamed from: h */
                public final Object mo2071h(Object obj2, Continuation continuation) {
                    arrayList.addAll((List) obj2);
                    return Unit.f28134a;
                }
            };
            this.f17140e = 1;
            if (interfaceC4387j.mo2086c(interfaceC4390k, this) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        return Unit.f28134a;
    }
}
