package com.samsung.android.app.smartcapture.smartselect.preview.textextraction;

import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.OCDHelperConstant;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p021ay.C0915p1;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.smartselect.preview.textextraction.ShapePreviewTextExtractionDelegate$cancel$1", m18691f = "ShapePreviewTextExtractionDelegate.kt", m18692l = {OCDHelperConstant.EFFECT_HEAVY_CLICK_TIC}, m18693m = "invokeSuspend", m18694v = 1)
final class ShapePreviewTextExtractionDelegate$cancel$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f16122e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ShapePreviewTextExtractionDelegate f16123f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShapePreviewTextExtractionDelegate$cancel$1(ShapePreviewTextExtractionDelegate shapePreviewTextExtractionDelegate, Continuation continuation) {
        super(2, continuation);
        this.f16123f = shapePreviewTextExtractionDelegate;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ShapePreviewTextExtractionDelegate$cancel$1(this.f16123f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShapePreviewTextExtractionDelegate$cancel$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f16122e;
        ShapePreviewTextExtractionDelegate shapePreviewTextExtractionDelegate = this.f16123f;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            C0915p1 c0915p1 = shapePreviewTextExtractionDelegate.f16119c;
            if (c0915p1 == null) {
                AbstractC6405j.m14283k("job");
                throw null;
            }
            this.f16122e = 1;
            if (c0915p1.mo2426l(this) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        int i12 = ShapePreviewTextExtractionDelegate.f16116f;
        shapePreviewTextExtractionDelegate.m7744c();
        return Unit.f28134a;
    }
}
