package com.samsung.android.app.smartcapture.smartselect.preview.textextraction;

import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.smartcapture.smartselect.preview.C2599d;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.smartselect.preview.textextraction.ShapePreviewTextExtractionDelegate$extract$1$1$1", m18691f = "ShapePreviewTextExtractionDelegate.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class ShapePreviewTextExtractionDelegate$extract$1$1$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C2599d f16132e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ TextData f16133f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ boolean f16134s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShapePreviewTextExtractionDelegate$extract$1$1$1(C2599d c2599d, TextData textData, boolean z9, Continuation continuation) {
        super(2, continuation);
        this.f16132e = c2599d;
        this.f16133f = textData;
        this.f16134s = z9;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ShapePreviewTextExtractionDelegate$extract$1$1$1(this.f16132e, this.f16133f, this.f16134s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ShapePreviewTextExtractionDelegate$extract$1$1$1 shapePreviewTextExtractionDelegate$extract$1$1$1 = (ShapePreviewTextExtractionDelegate$extract$1$1$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        shapePreviewTextExtractionDelegate$extract$1$1$1.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        this.f16132e.accept(this.f16133f, Boolean.valueOf(this.f16134s));
        return Unit.f28134a;
    }
}
