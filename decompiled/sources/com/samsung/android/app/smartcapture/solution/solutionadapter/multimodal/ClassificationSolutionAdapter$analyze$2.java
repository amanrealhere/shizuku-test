package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal;

import android.content.Context;
import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;
import p021ay.C0884f0;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0004H\n"}, m14256d2 = {"<anonymous>", "Lkotlin/Pair;", "", "Lcom/samsung/android/app/smartcapture/solution/model/MultimodalEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.ClassificationSolutionAdapter$analyze$2", m18691f = "ClassificationSolutionAdapter.kt", m18692l = {82}, m18693m = "invokeSuspend", m18694v = 1)
final class ClassificationSolutionAdapter$analyze$2 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ Bitmap f17072H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ List f17073L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ ScreenAiOption f17074M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ ScreenAiContext f17075Q;

    /* JADX INFO: renamed from: e */
    public int f17076e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ClassificationSolutionAdapter f17077f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Context f17078s;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.ClassificationSolutionAdapter$analyze$2$1 */
    @Metadata(m14255d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0004H\n"}, m14256d2 = {"<anonymous>", "Lkotlin/Pair;", "", "Lcom/samsung/android/app/smartcapture/solution/model/MultimodalEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.ClassificationSolutionAdapter$analyze$2$1", m18691f = "ClassificationSolutionAdapter.kt", m18692l = {115, 116}, m18693m = "invokeSuspend", m18694v = 1)
    final class C26371 extends AbstractC9534h implements Function2 {

        /* JADX INFO: renamed from: H */
        public /* synthetic */ Object f17079H;

        /* JADX INFO: renamed from: L */
        public final /* synthetic */ ClassificationSolutionAdapter f17080L;

        /* JADX INFO: renamed from: M */
        public final /* synthetic */ Context f17081M;

        /* JADX INFO: renamed from: Q */
        public final /* synthetic */ Bitmap f17082Q;

        /* JADX INFO: renamed from: X */
        public final /* synthetic */ List f17083X;

        /* JADX INFO: renamed from: Y */
        public final /* synthetic */ ScreenAiOption f17084Y;

        /* JADX INFO: renamed from: Z */
        public final /* synthetic */ ScreenAiContext f17085Z;

        /* JADX INFO: renamed from: e */
        public C0884f0 f17086e;

        /* JADX INFO: renamed from: f */
        public Object f17087f;

        /* JADX INFO: renamed from: s */
        public int f17088s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26371(Context context, Bitmap bitmap, ScreenAiContext screenAiContext, ScreenAiOption screenAiOption, ClassificationSolutionAdapter classificationSolutionAdapter, List list, Continuation continuation) {
            super(2, continuation);
            this.f17080L = classificationSolutionAdapter;
            this.f17081M = context;
            this.f17082Q = bitmap;
            this.f17083X = list;
            this.f17084Y = screenAiOption;
            this.f17085Z = screenAiContext;
        }

        @Override // su.AbstractC9527a
        public final Continuation create(Object obj, Continuation continuation) {
            ScreenAiOption screenAiOption = this.f17084Y;
            C26371 c26371 = new C26371(this.f17081M, this.f17082Q, this.f17085Z, screenAiOption, this.f17080L, this.f17083X, continuation);
            c26371.f17079H = obj;
            return c26371;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C26371) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x007c, code lost:
        
            if (r0 == r2) goto L15;
         */
        @Override // su.AbstractC9527a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            C0884f0 c0884f0M2365g;
            Object objM2433u;
            Object objMo2387x;
            CoroutineScope coroutineScope = (CoroutineScope) this.f17079H;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i11 = this.f17088s;
            if (i11 != 0) {
                if (i11 == 1) {
                    c0884f0M2365g = this.f17086e;
                    AbstractC11267qe.m20542b(obj);
                    objM2433u = obj;
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Object obj2 = this.f17087f;
                    AbstractC11267qe.m20542b(obj);
                    objM2433u = obj2;
                    objMo2387x = obj;
                }
                return new Pair(objM2433u, objMo2387x);
            }
            AbstractC11267qe.m20542b(obj);
            List list = this.f17083X;
            Context context = this.f17081M;
            Bitmap bitmap = this.f17082Q;
            ScreenAiContext screenAiContext = this.f17085Z;
            ScreenAiOption screenAiOption = this.f17084Y;
            ClassificationSolutionAdapter classificationSolutionAdapter = this.f17080L;
            C0884f0 c0884f0M2365g2 = AbstractC0878d0.m2365g(coroutineScope, null, null, new ClassificationSolutionAdapter$analyze$2$1$ruleBasedDeferred$1(context, bitmap, screenAiContext, screenAiOption, classificationSolutionAdapter, list, null), 3);
            c0884f0M2365g = AbstractC0878d0.m2365g(coroutineScope, null, null, new ClassificationSolutionAdapter$analyze$2$1$smallModelDeferred$1(this.f17081M, this.f17082Q, screenAiContext, screenAiOption, classificationSolutionAdapter, this.f17083X, null), 3);
            this.f17079H = null;
            this.f17086e = c0884f0M2365g;
            this.f17088s = 1;
            objM2433u = c0884f0M2365g2.m2433u(this);
            if (objM2433u != enumC9174a) {
            }
            return enumC9174a;
            this.f17079H = null;
            this.f17086e = null;
            this.f17087f = objM2433u;
            this.f17088s = 2;
            objMo2387x = c0884f0M2365g.mo2387x(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassificationSolutionAdapter$analyze$2(Context context, Bitmap bitmap, ScreenAiContext screenAiContext, ScreenAiOption screenAiOption, ClassificationSolutionAdapter classificationSolutionAdapter, List list, Continuation continuation) {
        super(2, continuation);
        this.f17077f = classificationSolutionAdapter;
        this.f17078s = context;
        this.f17072H = bitmap;
        this.f17073L = list;
        this.f17074M = screenAiOption;
        this.f17075Q = screenAiContext;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        ScreenAiOption screenAiOption = this.f17074M;
        return new ClassificationSolutionAdapter$analyze$2(this.f17078s, this.f17072H, this.f17075Q, screenAiOption, this.f17077f, this.f17073L, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ClassificationSolutionAdapter$analyze$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f17076e;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            return obj;
        }
        AbstractC11267qe.m20542b(obj);
        C26371 c26371 = new C26371(this.f17078s, this.f17072H, this.f17075Q, this.f17074M, this.f17077f, this.f17073L, null);
        this.f17076e = 1;
        Object objM2372n = AbstractC0878d0.m2372n(c26371, this);
        return objM2372n == enumC9174a ? enumC9174a : objM2372n;
    }
}
