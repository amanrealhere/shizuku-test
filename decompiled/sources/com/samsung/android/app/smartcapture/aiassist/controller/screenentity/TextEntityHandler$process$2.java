package com.samsung.android.app.smartcapture.aiassist.controller.screenentity;

import android.view.View;
import android.view.ViewGroup;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.contextual.ContextualActionController;
import com.samsung.android.app.smartcapture.aiassist.contextual.ContextualCapsuleAdaptor;
import com.samsung.android.app.smartcapture.aiassist.contextual.ContextualCapsuleType;
import com.samsung.android.app.smartcapture.aiassist.contextual.ContextualCapsuleView;
import com.samsung.android.app.smartcapture.aiassist.controller.AiSelectUiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel;
import com.samsung.android.app.smartcapture.aiassist.databinding.AiSelectMainLayoutBinding;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.TranslateCapsule;
import com.samsung.android.app.smartcapture.aiassist.view.PreInteractionView;
import com.samsung.android.livetranslation.text.RunnableC2794a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import p345oh.RunnableC7880a;
import p426rm.C8956d;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, m14256d2 = {"<anonymous>", "", "translateCapsule", "Lcom/samsung/android/app/smartcapture/aiassist/model/capsule/TranslateCapsule;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.screenentity.TextEntityHandler$process$2", m18691f = "TextEntityHandler.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class TextEntityHandler$process$2 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f11590e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ TextEntityHandler f11591f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextEntityHandler$process$2(TextEntityHandler textEntityHandler, Continuation continuation) {
        super(2, continuation);
        this.f11591f = textEntityHandler;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        TextEntityHandler$process$2 textEntityHandler$process$2 = new TextEntityHandler$process$2(this.f11591f, continuation);
        textEntityHandler$process$2.f11590e = obj;
        return textEntityHandler$process$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        TextEntityHandler$process$2 textEntityHandler$process$2 = (TextEntityHandler$process$2) create((TranslateCapsule) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        textEntityHandler$process$2.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        TranslateCapsule translateCapsule = (TranslateCapsule) this.f11590e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        if (translateCapsule != null) {
            TextEntityHandler textEntityHandler = this.f11591f;
            AiSelectMainLayoutBinding aiSelectMainLayoutBinding = textEntityHandler.f11581f;
            if (aiSelectMainLayoutBinding == null) {
                AbstractC6405j.m14283k("binding");
                throw null;
            }
            aiSelectMainLayoutBinding.f11951r2.setTranslationResultCallback(new RunnableC7880a(textEntityHandler, 0));
            AiSelectUiViewModel aiSelectUiViewModel = textEntityHandler.f11585j;
            if (aiSelectUiViewModel == null) {
                AbstractC6405j.m14283k("aiSelectUiViewModel");
                throw null;
            }
            aiSelectUiViewModel.m5614f(false);
            AiSelectMainLayoutBinding aiSelectMainLayoutBinding2 = textEntityHandler.f11581f;
            if (aiSelectMainLayoutBinding2 == null) {
                AbstractC6405j.m14283k("binding");
                throw null;
            }
            PreInteractionView preInteractionView = aiSelectMainLayoutBinding2.f11951r2;
            ContextualActionController contextualActionController = textEntityHandler.f11583h;
            if (contextualActionController == null) {
                AbstractC6405j.m14283k("contextualActionController");
                throw null;
            }
            AbstractC6405j.m14277e(preInteractionView, "preInteractionView");
            View viewInflate = contextualActionController.f10227e.inflate(R.layout.ai_select_capsule_contextual_capsule_view, (ViewGroup) preInteractionView, false);
            AbstractC6405j.m14276d(viewInflate, "null cannot be cast to non-null type com.samsung.android.app.smartcapture.aiassist.contextual.ContextualCapsuleView");
            ContextualCapsuleView contextualCapsuleView = (ContextualCapsuleView) viewInflate;
            contextualCapsuleView.m5558c(translateCapsule, contextualActionController.f10228f);
            preInteractionView.m6161h(new ContextualCapsuleAdaptor(contextualActionController.f10223a, new RunnableC2794a(12), new C8956d(24), contextualCapsuleView, ContextualCapsuleType.CONTEXTUAL_TRANSLATION));
            TextExtractionViewModel textExtractionViewModel = textEntityHandler.f11582g;
            if (textExtractionViewModel == null) {
                AbstractC6405j.m14283k("textExtractionViewModel");
                throw null;
            }
            textExtractionViewModel.f11894n2 = new RunnableC7880a(textEntityHandler, 1);
        }
        return Unit.f28134a;
    }
}
