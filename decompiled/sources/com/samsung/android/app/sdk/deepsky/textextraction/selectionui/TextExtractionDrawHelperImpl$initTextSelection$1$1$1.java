package com.samsung.android.app.sdk.deepsky.textextraction.selectionui;

import com.samsung.android.app.sdk.deepsky.textextraction.capsule.CapsuleHelperImpl;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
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
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelperImpl$initTextSelection$1$1$1", m18691f = "TextExtractionDrawHelperImpl.kt", m18692l = {}, m18693m = "invokeSuspend")
public final class TextExtractionDrawHelperImpl$initTextSelection$1$1$1 extends AbstractC9534h implements Function2 {
    final /* synthetic */ TextData $textData;
    int label;
    final /* synthetic */ TextExtractionDrawHelperImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextExtractionDrawHelperImpl$initTextSelection$1$1$1(TextExtractionDrawHelperImpl textExtractionDrawHelperImpl, TextData textData, Continuation<? super TextExtractionDrawHelperImpl$initTextSelection$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = textExtractionDrawHelperImpl;
        this.$textData = textData;
    }

    @Override // su.AbstractC9527a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TextExtractionDrawHelperImpl$initTextSelection$1$1$1(this.this$0, this.$textData, continuation);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC11267qe.m20542b(obj);
        CapsuleHelperImpl capsuleHelperImpl = this.this$0.capsuleHelper;
        if (capsuleHelperImpl != null) {
            capsuleHelperImpl.initCapsules(this.$textData, this.this$0.imageTranslator);
        }
        CapsuleHelperImpl capsuleHelperImpl2 = this.this$0.capsuleHelper;
        if (capsuleHelperImpl2 != null) {
            capsuleHelperImpl2.invalidateCapsuleLayout();
        }
        return Unit.f28134a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TextExtractionDrawHelperImpl$initTextSelection$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
    }
}
