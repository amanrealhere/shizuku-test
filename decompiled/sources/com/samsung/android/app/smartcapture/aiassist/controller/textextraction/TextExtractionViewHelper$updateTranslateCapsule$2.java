package com.samsung.android.app.smartcapture.aiassist.controller.textextraction;

import android.widget.LinearLayout;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.ActionLayoutManager;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleController;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.BasicCapsuleView;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.layout.CapsuleLayoutManager;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.TranslateCapsule;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, m14256d2 = {"<anonymous>", "", "translateCapsule", "Lcom/samsung/android/app/smartcapture/aiassist/model/capsule/TranslateCapsule;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewHelper$updateTranslateCapsule$2", m18691f = "TextExtractionViewHelper.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class TextExtractionViewHelper$updateTranslateCapsule$2 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f11873e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ TextExtractionViewHelper f11874f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextExtractionViewHelper$updateTranslateCapsule$2(TextExtractionViewHelper textExtractionViewHelper, Continuation continuation) {
        super(2, continuation);
        this.f11874f = textExtractionViewHelper;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        TextExtractionViewHelper$updateTranslateCapsule$2 textExtractionViewHelper$updateTranslateCapsule$2 = new TextExtractionViewHelper$updateTranslateCapsule$2(this.f11874f, continuation);
        textExtractionViewHelper$updateTranslateCapsule$2.f11873e = obj;
        return textExtractionViewHelper$updateTranslateCapsule$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TextExtractionViewHelper$updateTranslateCapsule$2) create((TranslateCapsule) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        BasicCapsuleView basicCapsuleView;
        LinearLayout linearLayout;
        TranslateCapsule translateCapsule = (TranslateCapsule) this.f11873e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        if (translateCapsule != null) {
            TextExtractionViewHelper textExtractionViewHelper = this.f11874f;
            translateCapsule.f12027d = textExtractionViewHelper.f11846h;
            CapsuleController capsuleController = textExtractionViewHelper.f11856r;
            if (capsuleController != null) {
                capsuleController.m5672a(translateCapsule);
            }
            CapsuleController capsuleController2 = textExtractionViewHelper.f11856r;
            if (capsuleController2 != null) {
                ActionLayoutManager actionLayoutManager = capsuleController2.f10780k;
                ArrayList capsuleAdaptorList = capsuleController2.f10790u;
                actionLayoutManager.getClass();
                AbstractC6405j.m14278f(capsuleAdaptorList, "capsuleAdaptorList");
                CapsuleLayoutManager capsuleLayoutManager = actionLayoutManager.f10727m;
                capsuleLayoutManager.getClass();
                int i11 = 0;
                for (Object obj2 : capsuleAdaptorList) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        AbstractC7333p.m15785o();
                        throw null;
                    }
                    AbstractCapsuleAdaptor abstractCapsuleAdaptor = (AbstractCapsuleAdaptor) obj2;
                    if (AbstractC6405j.m14274b(abstractCapsuleAdaptor.mo5551s(), translateCapsule.f12019e) && (basicCapsuleView = abstractCapsuleAdaptor.f10868i) != null && (linearLayout = (LinearLayout) basicCapsuleView.findViewById(R.id.capture_ai_bottom_action)) != null && !Rune.f13068j0) {
                        linearLayout.setElevation(capsuleLayoutManager.f11067c.getResources().getDimension(R.dimen.ai_select_capsule_elevation));
                    }
                    i11 = i12;
                }
                return Unit.f28134a;
            }
        }
        return null;
    }
}
