package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal;

import android.content.Context;
import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.SolutionConfig;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.BoardingpassClassifier;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.Classifier;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.ClassifierFactory;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.CouponClassifier;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.EventClassifier;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.MediaClassifier;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.MembershipClassifier;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.PlaceClassifier;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.ReservationClassifier;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.ShoppingClassifier;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.TransportClassifier;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.sivs.p073ai.sdkcommon.language.LlmServiceConst;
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
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.ClassificationSolutionAdapter$getRuleBasedResults$1", m18691f = "ClassificationSolutionAdapter.kt", m18692l = {LlmServiceConst.Error.Code.DEVICE_WATCH_NOT_SUPPORT_TASK_ERROR}, m18693m = "invokeSuspend", m18694v = 1)
final class ClassificationSolutionAdapter$getRuleBasedResults$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ Context f17101H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ Bitmap f17102L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ List f17103M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ ScreenAiOption f17104Q;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ ArrayList f17105X;

    /* JADX INFO: renamed from: e */
    public int f17106e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ScreenAiContext f17107f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ ClassificationSolutionAdapter f17108s;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.ClassificationSolutionAdapter$getRuleBasedResults$1$1 */
    @Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/Classification;", "classification", "Ley/j;", "", "Lcom/samsung/android/app/smartcapture/solution/model/MultimodalEntity;", "<anonymous>", "(Lcom/samsung/android/app/smartcapture/solution/model/Classification;)Ley/j;"}, m14257k = 3, m14258mv = {2, 2, 0})
    @InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.ClassificationSolutionAdapter$getRuleBasedResults$1$1", m18691f = "ClassificationSolutionAdapter.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
    final class C26381 extends AbstractC9534h implements Function2 {

        /* JADX INFO: renamed from: H */
        public final /* synthetic */ Bitmap f17109H;

        /* JADX INFO: renamed from: L */
        public final /* synthetic */ List f17110L;

        /* JADX INFO: renamed from: M */
        public final /* synthetic */ ScreenAiOption f17111M;

        /* JADX INFO: renamed from: Q */
        public final /* synthetic */ ScreenAiContext f17112Q;

        /* JADX INFO: renamed from: e */
        public /* synthetic */ Object f17113e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ClassificationSolutionAdapter f17114f;

        /* JADX INFO: renamed from: s */
        public final /* synthetic */ Context f17115s;

        /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.ClassificationSolutionAdapter$getRuleBasedResults$1$1$1, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m14256d2 = {"Ley/k;", "", "Lcom/samsung/android/app/smartcapture/solution/model/MultimodalEntity;", "", "<anonymous>", "(Ley/k;)V"}, m14257k = 3, m14258mv = {2, 2, 0})
        @InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.ClassificationSolutionAdapter$getRuleBasedResults$1$1$1", m18691f = "ClassificationSolutionAdapter.kt", m18692l = {179}, m18693m = "invokeSuspend", m18694v = 1)
        final class AnonymousClass1 extends AbstractC9534h implements Function2 {

            /* JADX INFO: renamed from: H */
            public final /* synthetic */ Classification f17116H;

            /* JADX INFO: renamed from: L */
            public final /* synthetic */ Context f17117L;

            /* JADX INFO: renamed from: M */
            public final /* synthetic */ Bitmap f17118M;

            /* JADX INFO: renamed from: Q */
            public final /* synthetic */ List f17119Q;

            /* JADX INFO: renamed from: X */
            public final /* synthetic */ ScreenAiOption f17120X;

            /* JADX INFO: renamed from: Y */
            public final /* synthetic */ ScreenAiContext f17121Y;

            /* JADX INFO: renamed from: e */
            public int f17122e;

            /* JADX INFO: renamed from: f */
            public /* synthetic */ Object f17123f;

            /* JADX INFO: renamed from: s */
            public final /* synthetic */ ClassificationSolutionAdapter f17124s;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ClassificationSolutionAdapter classificationSolutionAdapter, Classification classification, Context context, Bitmap bitmap, List list, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext, Continuation continuation) {
                super(2, continuation);
                this.f17124s = classificationSolutionAdapter;
                this.f17116H = classification;
                this.f17117L = context;
                this.f17118M = bitmap;
                this.f17119Q = list;
                this.f17120X = screenAiOption;
                this.f17121Y = screenAiContext;
            }

            @Override // su.AbstractC9527a
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f17124s, this.f17116H, this.f17117L, this.f17118M, this.f17119Q, this.f17120X, this.f17121Y, continuation);
                anonymousClass1.f17123f = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((InterfaceC4390k) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            }

            @Override // su.AbstractC9527a
            public final Object invokeSuspend(Object obj) {
                Classifier classifier;
                Classifier couponClassifier;
                InterfaceC4390k interfaceC4390k = (InterfaceC4390k) this.f17123f;
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i11 = this.f17122e;
                if (i11 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    ClassifierFactory classifierFactory = ClassifierFactory.f17170a;
                    ClassificationSolutionAdapter classificationSolutionAdapter = this.f17124s;
                    SolutionConfig solutionConfig = classificationSolutionAdapter.f17068a;
                    classifierFactory.getClass();
                    Classification classification = this.f17116H;
                    AbstractC6405j.m14278f(classification, "classification");
                    switch (ClassifierFactory.WhenMappings.f17171a[classification.ordinal()]) {
                        case 1:
                            if (solutionConfig == null) {
                                classifier = null;
                            } else {
                                couponClassifier = new CouponClassifier(solutionConfig);
                                classifier = couponClassifier;
                            }
                            break;
                        case 2:
                            if (solutionConfig == null) {
                                classifier = null;
                            } else {
                                couponClassifier = new BoardingpassClassifier(solutionConfig);
                                classifier = couponClassifier;
                            }
                            break;
                        case 3:
                            if (solutionConfig == null) {
                                classifier = null;
                            } else {
                                couponClassifier = new PlaceClassifier(solutionConfig);
                                classifier = couponClassifier;
                            }
                            break;
                        case 4:
                            couponClassifier = new MediaClassifier();
                            classifier = couponClassifier;
                            break;
                        case 5:
                            if (solutionConfig == null) {
                                classifier = null;
                            } else {
                                couponClassifier = new EventClassifier(solutionConfig);
                                classifier = couponClassifier;
                            }
                            break;
                        case 6:
                            if (solutionConfig == null) {
                                classifier = null;
                            } else {
                                couponClassifier = new ShoppingClassifier(solutionConfig);
                                classifier = couponClassifier;
                            }
                            break;
                        case 7:
                            if (solutionConfig == null) {
                                classifier = null;
                            } else {
                                couponClassifier = new TransportClassifier(solutionConfig);
                                classifier = couponClassifier;
                            }
                            break;
                        case 8:
                            if (solutionConfig == null) {
                                classifier = null;
                            } else {
                                couponClassifier = new MembershipClassifier(solutionConfig);
                                classifier = couponClassifier;
                            }
                            break;
                        case 9:
                            if (solutionConfig == null) {
                                classifier = null;
                            } else {
                                couponClassifier = new ReservationClassifier(solutionConfig);
                                classifier = couponClassifier;
                            }
                            break;
                        default:
                            classifier = null;
                            break;
                    }
                    if (classifier != null) {
                        List listMo8109a = classifier.mo8109a(this.f17117L, this.f17118M, this.f17119Q, this.f17120X, this.f17121Y);
                        if (listMo8109a != null) {
                            classificationSolutionAdapter.f17070c.m6514d("getRuleBasedResults " + classification + " done", new Object[0]);
                            this.f17123f = null;
                            this.f17122e = 1;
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
        public C26381(Context context, Bitmap bitmap, ScreenAiContext screenAiContext, ScreenAiOption screenAiOption, ClassificationSolutionAdapter classificationSolutionAdapter, List list, Continuation continuation) {
            super(2, continuation);
            this.f17114f = classificationSolutionAdapter;
            this.f17115s = context;
            this.f17109H = bitmap;
            this.f17110L = list;
            this.f17111M = screenAiOption;
            this.f17112Q = screenAiContext;
        }

        @Override // su.AbstractC9527a
        public final Continuation create(Object obj, Continuation continuation) {
            ScreenAiOption screenAiOption = this.f17111M;
            C26381 c26381 = new C26381(this.f17115s, this.f17109H, this.f17112Q, screenAiOption, this.f17114f, this.f17110L, continuation);
            c26381.f17113e = obj;
            return c26381;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C26381) create((Classification) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            Classification classification = (Classification) this.f17113e;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            AbstractC11267qe.m20542b(obj);
            return new C3952j(new AnonymousClass1(this.f17114f, classification, this.f17115s, this.f17109H, this.f17110L, this.f17111M, this.f17112Q, null));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassificationSolutionAdapter$getRuleBasedResults$1(ScreenAiContext screenAiContext, ClassificationSolutionAdapter classificationSolutionAdapter, Context context, Bitmap bitmap, List list, ScreenAiOption screenAiOption, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.f17107f = screenAiContext;
        this.f17108s = classificationSolutionAdapter;
        this.f17101H = context;
        this.f17102L = bitmap;
        this.f17103M = list;
        this.f17104Q = screenAiOption;
        this.f17105X = arrayList;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ClassificationSolutionAdapter$getRuleBasedResults$1(this.f17107f, this.f17108s, this.f17101H, this.f17102L, this.f17103M, this.f17104Q, this.f17105X, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ClassificationSolutionAdapter$getRuleBasedResults$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        ScreenAiContext screenAiContext = this.f17107f;
        Map map = screenAiContext.f16483f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f17106e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            final InterfaceC4387j interfaceC4387jM11850q = AbstractC4374e1.m11850q(new C3952j(1, map.keySet()), map.size(), new C26381(this.f17101H, this.f17102L, screenAiContext, this.f17104Q, this.f17108s, this.f17103M, null));
            InterfaceC4387j interfaceC4387j = new InterfaceC4387j() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.ClassificationSolutionAdapter$getRuleBasedResults$1$invokeSuspend$$inlined$filter$1

                /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.ClassificationSolutionAdapter$getRuleBasedResults$1$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
                public final class AnonymousClass2<T> implements InterfaceC4390k {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ InterfaceC4390k f17127a;

                    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.ClassificationSolutionAdapter$getRuleBasedResults$1$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
                    @InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.ClassificationSolutionAdapter$getRuleBasedResults$1$invokeSuspend$$inlined$filter$1$2", m18691f = "ClassificationSolutionAdapter.kt", m18692l = {MOCRLang.CYRILLIC}, m18693m = "emit", m18694v = 1)
                    public final class AnonymousClass1 extends AbstractC9529c {

                        /* JADX INFO: renamed from: e */
                        public /* synthetic */ Object f17128e;

                        /* JADX INFO: renamed from: f */
                        public int f17129f;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // su.AbstractC9527a
                        public final Object invokeSuspend(Object obj) {
                            this.f17128e = obj;
                            this.f17129f |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.mo2071h(null, this);
                        }
                    }

                    public AnonymousClass2(InterfaceC4390k interfaceC4390k) {
                        this.f17127a = interfaceC4390k;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    @Override // p131ey.InterfaceC4390k
                    /* JADX INFO: renamed from: h */
                    public final Object mo2071h(Object obj, Continuation continuation) {
                        AnonymousClass1 anonymousClass1;
                        if (continuation instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) continuation;
                            int i11 = anonymousClass1.f17129f;
                            if ((i11 & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.f17129f = i11 - Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                        Object obj2 = anonymousClass1.f17128e;
                        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                        int i12 = anonymousClass1.f17129f;
                        if (i12 == 0) {
                            AbstractC11267qe.m20542b(obj2);
                            if (!((List) obj).isEmpty()) {
                                anonymousClass1.f17129f = 1;
                                if (this.f17127a.mo2071h(obj, anonymousClass1) == enumC9174a) {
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
            final ArrayList arrayList = this.f17105X;
            InterfaceC4390k interfaceC4390k = new InterfaceC4390k() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.ClassificationSolutionAdapter$getRuleBasedResults$1.3
                @Override // p131ey.InterfaceC4390k
                /* JADX INFO: renamed from: h */
                public final Object mo2071h(Object obj2, Continuation continuation) {
                    arrayList.addAll((List) obj2);
                    return Unit.f28134a;
                }
            };
            this.f17106e = 1;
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
