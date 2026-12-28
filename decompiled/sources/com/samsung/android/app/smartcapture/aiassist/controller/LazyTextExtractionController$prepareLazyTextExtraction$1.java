package com.samsung.android.app.smartcapture.aiassist.controller;

import ch.RunnableC1702a;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleController;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleUiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.layout.CapsuleLayoutManager;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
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

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.LazyTextExtractionController$prepareLazyTextExtraction$1", m18691f = "LazyTextExtractionController.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class LazyTextExtractionController$prepareLazyTextExtraction$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ LazyTextExtractionController f10506e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyTextExtractionController$prepareLazyTextExtraction$1(LazyTextExtractionController lazyTextExtractionController, Continuation continuation) {
        super(2, continuation);
        this.f10506e = lazyTextExtractionController;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new LazyTextExtractionController$prepareLazyTextExtraction$1(this.f10506e, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LazyTextExtractionController$prepareLazyTextExtraction$1 lazyTextExtractionController$prepareLazyTextExtraction$1 = (LazyTextExtractionController$prepareLazyTextExtraction$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        lazyTextExtractionController$prepareLazyTextExtraction$1.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        LazyTextExtractionController lazyTextExtractionController = this.f10506e;
        CapsuleUiViewModel capsuleUiViewModel = lazyTextExtractionController.f10496i;
        if (capsuleUiViewModel == null) {
            AbstractC6405j.m14283k("capsuleUiViewModel");
            throw null;
        }
        Rune.f13043a.getClass();
        CapsuleController capsuleController = capsuleUiViewModel.f10823d;
        if (capsuleController == null) {
            AbstractC6405j.m14283k("capsuleController");
            throw null;
        }
        CapsuleLayoutManager capsuleLayoutManager = capsuleController.f10780k.f10727m;
        capsuleLayoutManager.f11074j.post(new RunnableC1702a(capsuleLayoutManager, 1));
        TextExtractionViewModel textExtractionViewModel = lazyTextExtractionController.f10495h;
        if (textExtractionViewModel != null) {
            textExtractionViewModel.m5947r();
            return Unit.f28134a;
        }
        AbstractC6405j.m14283k("textExtractionViewModel");
        throw null;
    }
}
