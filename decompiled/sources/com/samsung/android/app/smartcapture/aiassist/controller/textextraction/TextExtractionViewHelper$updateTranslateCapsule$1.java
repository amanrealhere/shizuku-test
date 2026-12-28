package com.samsung.android.app.smartcapture.aiassist.controller.textextraction;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import aq.C0731e;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelper;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleController;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.TranslateCapsuleCreator;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryHolder;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryRectController;
import com.samsung.android.app.smartcapture.aiassist.model.RectOffset;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.TranslateCapsule;
import com.samsung.android.app.smartcapture.aiassist.translate.TranslateCapsuleListenerImpl;
import com.samsung.android.app.smartcapture.aiassist.translate.TranslateListenerImpl;
import com.samsung.android.app.smartcapture.aiassist.util.CommonUtil;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.textextraction.ImageOverlayHelperWrapper;
import com.samsung.android.sdk.scs.p071ai.asr.tasks.C2962a;
import com.samsung.android.sdk.scs.p071ai.language.spac.image.model.C3029a;
import com.sec.spac.core.data.local.p075db.dao.C3341b0;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6412q;
import p474u9.AbstractC10177l0;
import p474u9.AbstractC10315y5;
import p522w9.AbstractC11267qe;
import p613zg.C13139g;
import p613zg.C13140h;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m14256d2 = {"<anonymous>", "Lcom/samsung/android/app/smartcapture/aiassist/model/capsule/TranslateCapsule;", "it", ""}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewHelper$updateTranslateCapsule$1", m18691f = "TextExtractionViewHelper.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class TextExtractionViewHelper$updateTranslateCapsule$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ RectOffset f11864H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ boolean f11865L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C6412q f11866M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ RectF f11867Q;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ CropBoundaryRectController f11868X;

    /* JADX INFO: renamed from: Y */
    public final /* synthetic */ CropBoundaryHolder f11869Y;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ TextExtractionViewHelper f11870e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ TextData f11871f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Bitmap f11872s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextExtractionViewHelper$updateTranslateCapsule$1(TextExtractionViewHelper textExtractionViewHelper, TextData textData, Bitmap bitmap, RectOffset rectOffset, boolean z9, C6412q c6412q, RectF rectF, CropBoundaryRectController cropBoundaryRectController, CropBoundaryHolder cropBoundaryHolder, Continuation continuation) {
        super(2, continuation);
        this.f11870e = textExtractionViewHelper;
        this.f11871f = textData;
        this.f11872s = bitmap;
        this.f11864H = rectOffset;
        this.f11865L = z9;
        this.f11866M = c6412q;
        this.f11867Q = rectF;
        this.f11868X = cropBoundaryRectController;
        this.f11869Y = cropBoundaryHolder;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new TextExtractionViewHelper$updateTranslateCapsule$1(this.f11870e, this.f11871f, this.f11872s, this.f11864H, this.f11865L, this.f11866M, this.f11867Q, this.f11868X, this.f11869Y, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TextExtractionViewHelper$updateTranslateCapsule$1) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Bitmap bitmapCreateBitmap;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        TextExtractionViewHelper textExtractionViewHelper = this.f11870e;
        Context context = (Context) textExtractionViewHelper.f11849k.get();
        if (context == null) {
            return null;
        }
        TranslateCapsuleCreator translateCapsuleCreator = TranslateCapsuleCreator.f10973a;
        ImageOverlayHelperWrapper translator = textExtractionViewHelper.f11840b;
        TextExtractionViewController textExtractionViewController = textExtractionViewHelper.f11839a;
        CapsuleController capsuleController = textExtractionViewHelper.f11856r;
        float f11 = this.f11866M.f28152a;
        C0731e c0731e = new C0731e(13, textExtractionViewHelper);
        translateCapsuleCreator.getClass();
        AbstractC6405j.m14278f(translator, "translator");
        AbstractC6405j.m14278f(textExtractionViewController, "textExtractionViewController");
        RectF boundaryRect = this.f11867Q;
        AbstractC6405j.m14278f(boundaryRect, "boundaryRect");
        CropBoundaryRectController cropBoundaryRectController = this.f11868X;
        AbstractC6405j.m14278f(cropBoundaryRectController, "cropBoundaryRectController");
        CropBoundaryHolder cropBoundaryHolder = this.f11869Y;
        AbstractC6405j.m14278f(cropBoundaryHolder, "cropBoundaryHolder");
        LoggerBase loggerBase = TranslateCapsuleCreator.f10974b;
        loggerBase.mo6511c("translation Capsule created", new Object[0]);
        translator.f13436a.ifPresent(new C2962a(8, new C3341b0(3)));
        translator.f13436a.ifPresent(new C2962a(9, new C3341b0(4)));
        int iM6806l0 = TranslateCapsuleCreator.m5747a().m6806l0();
        float fM6807m0 = TranslateCapsuleCreator.m5747a().m6807m0() / 100;
        ImageOverlayHelper imageOverlayHelper = (ImageOverlayHelper) AbstractC10315y5.m19571a(translator.f13436a);
        if (imageOverlayHelper != null) {
            ImageOverlayHelper.setTranslationThreshold$default(imageOverlayHelper, iM6806l0, fM6807m0, false, 4, null);
        }
        Rune.f13043a.getClass();
        boolean z9 = Rune.f12998D0;
        Bitmap bitmap = this.f11872s;
        if (z9) {
            obj2 = null;
            bitmapCreateBitmap = Bitmap.createBitmap(bitmap, (int) boundaryRect.left, (int) boundaryRect.top, (int) boundaryRect.width(), (int) boundaryRect.height());
        } else {
            obj2 = null;
            bitmapCreateBitmap = bitmap;
        }
        AbstractC6405j.m14275c(bitmapCreateBitmap);
        ImageOverlayHelper imageOverlayHelper2 = (ImageOverlayHelper) AbstractC10315y5.m19571a(translator.f13436a);
        TextData textData = this.f11871f;
        if (!(imageOverlayHelper2 != null ? imageOverlayHelper2.isAvailable(textData, bitmapCreateBitmap) : false)) {
            loggerBase.m6514d("Translate isn't available", new Object[0]);
            return obj2;
        }
        C3029a c3029a = new C3029a(7);
        TranslateListenerImpl translateListenerImpl = new TranslateListenerImpl(context, translator, textData, bitmap, boundaryRect, textExtractionViewController, capsuleController, this.f11864H, f11, cropBoundaryHolder, c0731e);
        translateListenerImpl.f12306l = c3029a;
        TranslateCapsuleCreator.f10976d = translateListenerImpl;
        TranslateCapsuleListenerImpl translateCapsuleListenerImpl = new TranslateCapsuleListenerImpl(translateListenerImpl);
        C13139g c13139g = new C13139g(translateCapsuleListenerImpl, 0);
        C13139g c13139g2 = new C13139g(translateCapsuleListenerImpl, 1);
        CommonUtil.f12429a.getClass();
        TranslateCapsule translateCapsule = new TranslateCapsule(context, CommonUtil.m6081b(R.drawable.ai_select_capsule_translate), c13139g, c13139g2, AbstractC10177l0.m19439e(context, R.string.translate, "getString(...)"));
        translateListenerImpl.f12306l = new C13140h(translateCapsule, 0);
        TranslateCapsuleCreator.f10975c = new WeakReference(translateCapsule);
        return translateCapsule;
    }
}
