package com.samsung.android.app.smartcapture.aiassist.controller.screenentity;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import aq.C0731e;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelper;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleController;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleUiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.TranslateCapsuleCreator;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryHolder;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewController;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel;
import com.samsung.android.app.smartcapture.aiassist.model.RectOffset;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.TranslateCapsule;
import com.samsung.android.app.smartcapture.aiassist.translate.TranslateCapsuleListenerImpl;
import com.samsung.android.app.smartcapture.aiassist.translate.contextual.ContextualTranslateListenerImpl;
import com.samsung.android.app.smartcapture.aiassist.util.CommonUtil;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.textextraction.ImageOverlayHelperWrapper;
import com.samsung.android.sdk.scs.p071ai.asr.tasks.C2962a;
import com.sec.spac.core.data.local.p075db.dao.C3341b0;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import p474u9.AbstractC10315y5;
import p522w9.AbstractC11267qe;
import p613zg.C13139g;
import p613zg.C13140h;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m14256d2 = {"<anonymous>", "Lcom/samsung/android/app/smartcapture/aiassist/model/capsule/TranslateCapsule;", "it", ""}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.screenentity.TextEntityHandler$process$1", m18691f = "TextEntityHandler.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class TextEntityHandler$process$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ TextEntityHandler f11587e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ TextData f11588f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Rect f11589s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextEntityHandler$process$1(TextEntityHandler textEntityHandler, TextData textData, Rect rect, Continuation continuation) {
        super(2, continuation);
        this.f11587e = textEntityHandler;
        this.f11588f = textData;
        this.f11589s = rect;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new TextEntityHandler$process$1(this.f11587e, this.f11588f, this.f11589s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TextEntityHandler$process$1) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        TextEntityHandler textEntityHandler = this.f11587e;
        CapsuleUiViewModel capsuleUiViewModel = textEntityHandler.f11584i;
        if (capsuleUiViewModel == null) {
            AbstractC6405j.m14283k("capsuleUiViewModel");
            throw null;
        }
        Context context = textEntityHandler.f11576a;
        TextExtractionViewModel textExtractionViewModel = textEntityHandler.f11582g;
        if (textExtractionViewModel == null) {
            AbstractC6405j.m14283k("textExtractionViewModel");
            throw null;
        }
        ImageOverlayHelperWrapper imageOverlayHelperWrapper = textExtractionViewModel.f11882Z;
        if (imageOverlayHelperWrapper == null) {
            AbstractC6405j.m14283k("imageOverlayHelper");
            throw null;
        }
        if (textExtractionViewModel == null) {
            AbstractC6405j.m14283k("textExtractionViewModel");
            throw null;
        }
        Bitmap bitmap = textExtractionViewModel.f11879V1;
        AbstractC6405j.m14275c(bitmap);
        TextExtractionViewModel textExtractionViewModel2 = textEntityHandler.f11582g;
        if (textExtractionViewModel2 == null) {
            AbstractC6405j.m14283k("textExtractionViewModel");
            throw null;
        }
        TextExtractionViewController textExtractionViewController = textExtractionViewModel2.f11877M;
        if (textExtractionViewController == null) {
            AbstractC6405j.m14283k("textExtractionViewController");
            throw null;
        }
        RectF rectF = new RectF(this.f11589s);
        CropBoundaryHolder cropBoundaryHolder = textEntityHandler.f11580e;
        C0731e c0731e = new C0731e(6, textEntityHandler);
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(cropBoundaryHolder, "cropBoundaryHolder");
        TranslateCapsuleCreator translateCapsuleCreator = TranslateCapsuleCreator.f10973a;
        CapsuleController capsuleController = capsuleUiViewModel.f10823d;
        if (capsuleController == null) {
            AbstractC6405j.m14283k("capsuleController");
            throw null;
        }
        RectOffset rectOffset = new RectOffset();
        translateCapsuleCreator.getClass();
        LoggerBase loggerBase = TranslateCapsuleCreator.f10974b;
        loggerBase.mo6511c("translation Capsule created", new Object[0]);
        imageOverlayHelperWrapper.f13436a.ifPresent(new C2962a(8, new C3341b0(3)));
        imageOverlayHelperWrapper.f13436a.ifPresent(new C2962a(9, new C3341b0(4)));
        int iM6798c0 = TranslateCapsuleCreator.m5747a().m6798c0();
        float fM6799d0 = TranslateCapsuleCreator.m5747a().m6799d0() / 100;
        ImageOverlayHelper imageOverlayHelper = (ImageOverlayHelper) AbstractC10315y5.m19571a(imageOverlayHelperWrapper.f13436a);
        if (imageOverlayHelper != null) {
            ImageOverlayHelper.setTranslationThreshold$default(imageOverlayHelper, iM6798c0, fM6799d0, false, 4, null);
        }
        Rune.f13043a.getClass();
        Bitmap bitmapCreateBitmap = Rune.f12998D0 ? Bitmap.createBitmap(bitmap, (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) rectF.height()) : bitmap;
        AbstractC6405j.m14275c(bitmapCreateBitmap);
        ImageOverlayHelper imageOverlayHelper2 = (ImageOverlayHelper) AbstractC10315y5.m19571a(imageOverlayHelperWrapper.f13436a);
        TextData textData = this.f11588f;
        if (!(imageOverlayHelper2 != null ? imageOverlayHelper2.isAvailable(textData, bitmapCreateBitmap) : false)) {
            loggerBase.m6514d("Translate isn't available", new Object[0]);
            return null;
        }
        ContextualTranslateListenerImpl contextualTranslateListenerImpl = new ContextualTranslateListenerImpl(context, imageOverlayHelperWrapper, textData, bitmap, rectF, textExtractionViewController, capsuleController, rectOffset, cropBoundaryHolder, c0731e);
        TranslateCapsuleCreator.f10976d = contextualTranslateListenerImpl;
        TranslateCapsuleListenerImpl translateCapsuleListenerImpl = new TranslateCapsuleListenerImpl(contextualTranslateListenerImpl);
        C13139g c13139g = new C13139g(translateCapsuleListenerImpl, 2);
        C13139g c13139g2 = new C13139g(translateCapsuleListenerImpl, 3);
        CommonUtil.f12429a.getClass();
        Uri uriM6081b = CommonUtil.m6081b(R.drawable.ai_select_capsule_translate);
        String string = context.getString(R.string.live_translate_capsule);
        AbstractC6405j.m14277e(string, "getString(...)");
        TranslateCapsule translateCapsule = new TranslateCapsule(context, uriM6081b, c13139g, c13139g2, string);
        contextualTranslateListenerImpl.f12349j = new C13140h(translateCapsule, 1);
        TranslateCapsuleCreator.f10975c = new WeakReference(translateCapsule);
        return translateCapsule;
    }
}
