package com.samsung.android.app.sdk.deepsky.textextraction;

import android.content.Context;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.onboarding.TranslationOnboarding;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.SamsungAccountLauncher;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.textextraction.TextExtractionImpl$requestTranslationOnboardingWithoutDefaultCapsule$job$1 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.textextraction.TextExtractionImpl$requestTranslationOnboardingWithoutDefaultCapsule$job$1", m18691f = "TextExtractionImpl.kt", m18692l = {52}, m18693m = "invokeSuspend")
public final class C2163x49ef020d extends AbstractC9534h implements Function2 {
    final /* synthetic */ String $appName;
    final /* synthetic */ Context $context;
    final /* synthetic */ boolean $isRequired;
    final /* synthetic */ SamsungAccountLauncher $launcher;
    final /* synthetic */ Function1 $onResult;
    final /* synthetic */ Function1 $onWaiting;
    final /* synthetic */ String $samsungAccountClientId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2163x49ef020d(boolean z9, Context context, String str, String str2, SamsungAccountLauncher samsungAccountLauncher, Function1 function1, Function1 function2, Continuation<? super C2163x49ef020d> continuation) {
        super(2, continuation);
        this.$isRequired = z9;
        this.$context = context;
        this.$samsungAccountClientId = str;
        this.$appName = str2;
        this.$launcher = samsungAccountLauncher;
        this.$onWaiting = function1;
        this.$onResult = function2;
    }

    @Override // su.AbstractC9527a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2163x49ef020d(this.$isRequired, this.$context, this.$samsungAccountClientId, this.$appName, this.$launcher, this.$onWaiting, this.$onResult, continuation);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws Throwable {
        C2163x49ef020d c2163x49ef020d;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.label;
        boolean z9 = true;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            if (this.$isRequired) {
                TranslationOnboarding translationOnboarding = TranslationOnboarding.INSTANCE;
                Context context = this.$context;
                String str = this.$samsungAccountClientId;
                String str2 = this.$appName;
                SamsungAccountLauncher samsungAccountLauncher = this.$launcher;
                Function1 function1 = this.$onWaiting;
                this.label = 1;
                c2163x49ef020d = this;
                obj = translationOnboarding.run(context, str, str2, samsungAccountLauncher, function1, c2163x49ef020d);
                if (obj == enumC9174a) {
                    return enumC9174a;
                }
            } else {
                c2163x49ef020d = this;
            }
            LibLogger.m5344i("TextExtractionImpl", "translation onboarding requested by the application is completed: " + z9);
            c2163x49ef020d.$onResult.invoke(Boolean.valueOf(z9));
            return Unit.f28134a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC11267qe.m20542b(obj);
        c2163x49ef020d = this;
        if (!((Boolean) obj).booleanValue()) {
            z9 = false;
        }
        LibLogger.m5344i("TextExtractionImpl", "translation onboarding requested by the application is completed: " + z9);
        c2163x49ef020d.$onResult.invoke(Boolean.valueOf(z9));
        return Unit.f28134a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((C2163x49ef020d) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
    }
}
