package com.samsung.android.app.smartcapture.aiassist.translate.contextual;

import android.widget.Toast;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.LayoutState;
import com.samsung.android.app.smartcapture.aiassist.databinding.ActivityContextualTranslationBinding;
import com.samsung.android.app.smartcapture.aiassist.translate.TranslateErrorToast;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: renamed from: com.samsung.android.app.smartcapture.aiassist.translate.contextual.ContextualTranslationActivity$prepareOverlay$1$imageOverlayCallback$1$onFail$1 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.translate.contextual.ContextualTranslationActivity$prepareOverlay$1$imageOverlayCallback$1$onFail$1", m18691f = "ContextualTranslationActivity.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class C2312xd94b84e extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ ImageOverlayHelper f12388H;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ContextualTranslationActivity f12389e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f12390f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ int f12391s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2312xd94b84e(ContextualTranslationActivity contextualTranslationActivity, int i11, int i12, ImageOverlayHelper imageOverlayHelper, Continuation continuation) {
        super(2, continuation);
        this.f12389e = contextualTranslationActivity;
        this.f12390f = i11;
        this.f12391s = i12;
        this.f12388H = imageOverlayHelper;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new C2312xd94b84e(this.f12389e, this.f12390f, this.f12391s, this.f12388H, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C2312xd94b84e c2312xd94b84e = (C2312xd94b84e) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        c2312xd94b84e.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        Unit unit = Unit.f28134a;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        if (this.f12389e.isFinishing() || this.f12389e.isDestroyed() || this.f12390f != this.f12389e.f12363K2) {
            return unit;
        }
        this.f12389e.m6061D();
        TranslateErrorToast translateErrorToast = TranslateErrorToast.f12258a;
        ContextualTranslationActivity contextualTranslationActivity = this.f12389e;
        int i11 = this.f12391s;
        translateErrorToast.getClass();
        Toast toastM6049a = TranslateErrorToast.m6049a(contextualTranslationActivity, i11);
        if (toastM6049a == null) {
            this.f12389e.finish();
            return unit;
        }
        Toast toast = this.f12389e.f12365M2;
        if (toast != null) {
            toast.cancel();
        }
        ContextualTranslationActivity contextualTranslationActivity2 = this.f12389e;
        contextualTranslationActivity2.f12365M2 = toastM6049a;
        contextualTranslationActivity2.f12356D2.m6065a();
        ActivityContextualTranslationBinding activityContextualTranslationBinding = this.f12389e.f12377u2;
        if (activityContextualTranslationBinding == null) {
            AbstractC6405j.m14283k("binding");
            throw null;
        }
        activityContextualTranslationBinding.f11939c.setImageDrawable(null);
        ActivityContextualTranslationBinding activityContextualTranslationBinding2 = this.f12389e.f12377u2;
        if (activityContextualTranslationBinding2 == null) {
            AbstractC6405j.m14283k("binding");
            throw null;
        }
        activityContextualTranslationBinding2.f11939c.setVisibility(4);
        ActivityContextualTranslationBinding activityContextualTranslationBinding3 = this.f12389e.f12377u2;
        if (activityContextualTranslationBinding3 == null) {
            AbstractC6405j.m14283k("binding");
            throw null;
        }
        activityContextualTranslationBinding3.f11940d.setVisibility(0);
        ImageOverlayHelper imageOverlayHelper = this.f12388H;
        LayoutState layoutState = this.f12389e.f12366N2;
        if (layoutState == null) {
            layoutState = LayoutState.LANGUAGE_CHANGE_LAYOUT;
        }
        imageOverlayHelper.invalidateLangManageLayout(layoutState);
        this.f12389e.f12366N2 = null;
        return unit;
    }
}
