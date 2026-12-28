package com.samsung.android.app.smartcapture.aiassist.controller.capsule;

import com.samsung.android.app.smartcapture.aiassist.controller.capsule.layout.CapsuleLayoutManager;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectedDataType;
import com.samsung.android.app.smartcapture.aiassist.view.capsule.TextButtonLayout;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/app/smartcapture/aiassist/model/capsule/Capsule;", "it", ""}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleController$displayCapsules$1", m18691f = "CapsuleController.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class CapsuleController$displayCapsules$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ CapsuleController f10796e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ArrayList f10797f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CapsuleController$displayCapsules$1(CapsuleController capsuleController, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.f10796e = capsuleController;
        this.f10797f = arrayList;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new CapsuleController$displayCapsules$1(this.f10796e, this.f10797f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CapsuleController$displayCapsules$1) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        Rune.f13043a.getClass();
        CapsuleController capsuleController = this.f10796e;
        ActionLayoutManager actionLayoutManager = capsuleController.f10780k;
        SelectedDataType currentSelectedDataType = capsuleController.f10787r;
        actionLayoutManager.getClass();
        AbstractC6405j.m14278f(currentSelectedDataType, "currentSelectedDataType");
        CapsuleLayoutManager capsuleLayoutManager = actionLayoutManager.f10727m;
        boolean z9 = currentSelectedDataType == SelectedDataType.TEXT_ONLY || currentSelectedDataType == SelectedDataType.TEXT_IMAGE || currentSelectedDataType == SelectedDataType.LAZY_TEXT_ONLY || currentSelectedDataType == SelectedDataType.LAZY_TEXT_WITH_IMAGE || currentSelectedDataType == SelectedDataType.SEGMENTATION_TEXT || currentSelectedDataType == SelectedDataType.OBJECT_ENTITY_TEXT || currentSelectedDataType == SelectedDataType.MULTIMODAL_TEXT;
        TextButtonLayout textButtonLayout = capsuleLayoutManager.f11074j;
        if (z9) {
            TextButtonManager textButtonManager = capsuleLayoutManager.f11069e;
            if (textButtonManager == null) {
                AbstractC6405j.m14283k("textButtonManager");
                throw null;
            }
            boolean zM5705a = textButtonManager.m5705a();
            textButtonLayout.isDisplayed = true;
            textButtonLayout.isChecked = zM5705a;
        } else {
            textButtonLayout.isDisplayed = false;
            textButtonLayout.isChecked = false;
        }
        return this.f10797f;
    }
}
