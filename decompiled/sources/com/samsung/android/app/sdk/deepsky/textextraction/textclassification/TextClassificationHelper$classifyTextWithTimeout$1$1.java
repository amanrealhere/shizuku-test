package com.samsung.android.app.sdk.deepsky.textextraction.textclassification;

import android.view.textclassifier.TextClassification;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C6415t;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;
import p021ay.C0930u1;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "Landroid/view/textclassifier/TextClassification;", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.textextraction.textclassification.TextClassificationHelper$classifyTextWithTimeout$1$1", m18691f = "TextClassificationHelper.kt", m18692l = {Configuration.ScreenAiEngineConfiguration.FORCEAFTERONEUI95_FIELD_NUMBER}, m18693m = "invokeSuspend")
public final class TextClassificationHelper$classifyTextWithTimeout$1$1 extends AbstractC9534h implements Function2 {
    final /* synthetic */ boolean $isDuplicatedEntityEnabled;
    final /* synthetic */ String $leftText;
    final /* synthetic */ String $rightText;
    final /* synthetic */ String $targetText;
    Object L$0;
    int label;
    final /* synthetic */ TextClassificationHelper this$0;

    /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.textextraction.textclassification.TextClassificationHelper$classifyTextWithTimeout$1$1$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.textextraction.textclassification.TextClassificationHelper$classifyTextWithTimeout$1$1$1", m18691f = "TextClassificationHelper.kt", m18692l = {}, m18693m = "invokeSuspend")
    public static final class C22021 extends AbstractC9534h implements Function2 {
        final /* synthetic */ boolean $isDuplicatedEntityEnabled;
        final /* synthetic */ String $leftText;
        final /* synthetic */ C6415t $result;
        final /* synthetic */ String $rightText;
        final /* synthetic */ String $targetText;
        int label;
        final /* synthetic */ TextClassificationHelper this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22021(C6415t c6415t, TextClassificationHelper textClassificationHelper, String str, String str2, String str3, boolean z9, Continuation<? super C22021> continuation) {
            super(2, continuation);
            this.$result = c6415t;
            this.this$0 = textClassificationHelper;
            this.$targetText = str;
            this.$leftText = str2;
            this.$rightText = str3;
            this.$isDuplicatedEntityEnabled = z9;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C22021(this.$result, this.this$0, this.$targetText, this.$leftText, this.$rightText, this.$isDuplicatedEntityEnabled, continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            try {
                this.$result.f28155a = this.this$0.classifyTextInternal(this.$targetText, this.$leftText, this.$rightText, this.$isDuplicatedEntityEnabled);
                return Unit.f28134a;
            } catch (IllegalStateException e2) {
                return new Integer(LibLogger.m5343e("TextClassificationHelper", "classifyText failed,", e2));
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<Object> continuation) {
            return ((C22021) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextClassificationHelper$classifyTextWithTimeout$1$1(TextClassificationHelper textClassificationHelper, String str, String str2, String str3, boolean z9, Continuation<? super TextClassificationHelper$classifyTextWithTimeout$1$1> continuation) {
        super(2, continuation);
        this.this$0 = textClassificationHelper;
        this.$targetText = str;
        this.$leftText = str2;
        this.$rightText = str3;
        this.$isDuplicatedEntityEnabled = z9;
    }

    @Override // su.AbstractC9527a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TextClassificationHelper$classifyTextWithTimeout$1$1(this.this$0, this.$targetText, this.$leftText, this.$rightText, this.$isDuplicatedEntityEnabled, continuation);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        C0930u1 c0930u1;
        C6415t c6415t;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.label;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            C6415t c6415t2 = new C6415t();
            try {
                C22021 c22021 = new C22021(c6415t2, this.this$0, this.$targetText, this.$leftText, this.$rightText, this.$isDuplicatedEntityEnabled, null);
                this.L$0 = c6415t2;
                this.label = 1;
                if (AbstractC0878d0.m2356N(1200L, c22021, this) == enumC9174a) {
                    return enumC9174a;
                }
                c6415t = c6415t2;
            } catch (C0930u1 e2) {
                c0930u1 = e2;
                c6415t = c6415t2;
                LibLogger.m5343e("TextClassificationHelper", "classifyText timeout", c0930u1);
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6415t = (C6415t) this.L$0;
            try {
                AbstractC11267qe.m20542b(obj);
            } catch (C0930u1 e11) {
                c0930u1 = e11;
                LibLogger.m5343e("TextClassificationHelper", "classifyText timeout", c0930u1);
            }
        }
        return c6415t.f28155a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TextClassification> continuation) {
        return ((TextClassificationHelper$classifyTextWithTimeout$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
    }
}
