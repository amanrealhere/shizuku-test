package com.samsung.android.app.smartcapture.aiassist.translate;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleController;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.TranslateBitmapProcessor;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewController;
import com.samsung.android.app.smartcapture.aiassist.model.RectOffset;
import com.samsung.android.app.smartcapture.aiassist.view.capsule.TextButtonLayout;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m14256d2 = {"<anonymous>", "", "it"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.translate.TranslateListenerImpl$onPerformTranslate$1$onSuccess$2", m18691f = "TranslateListenerImpl.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class TranslateListenerImpl$onPerformTranslate$1$onSuccess$2 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ RectF f12314H;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ TranslateListenerImpl f12315e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Bitmap f12316f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Bitmap f12317s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranslateListenerImpl$onPerformTranslate$1$onSuccess$2(TranslateListenerImpl translateListenerImpl, Bitmap bitmap, Bitmap bitmap2, RectF rectF, Continuation continuation) {
        super(2, continuation);
        this.f12315e = translateListenerImpl;
        this.f12316f = bitmap;
        this.f12317s = bitmap2;
        this.f12314H = rectF;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new TranslateListenerImpl$onPerformTranslate$1$onSuccess$2(this.f12315e, this.f12316f, this.f12317s, this.f12314H, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TranslateListenerImpl$onPerformTranslate$1$onSuccess$2) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        Bitmap bitmapCreateBitmap;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        TranslateListenerImpl translateListenerImpl = this.f12315e;
        CapsuleController capsuleController = translateListenerImpl.f12301g;
        TextExtractionViewController textExtractionViewController = translateListenerImpl.f12300f;
        Resources resources = translateListenerImpl.f12295a.getResources();
        AbstractC6405j.m14277e(resources, "getResources(...)");
        Bitmap bitmap = this.f12316f;
        textExtractionViewController.f11837a.setBackground(new BitmapDrawable(resources, bitmap));
        TranslateBitmapProcessor translateBitmapProcessor = TranslateBitmapProcessor.f10971a;
        RectOffset rectOffset = translateListenerImpl.f12302h;
        translateBitmapProcessor.getClass();
        LoggerBase loggerBase = TranslateBitmapProcessor.f10972b;
        Rune.f13043a.getClass();
        boolean z9 = Rune.f12998D0;
        Bitmap bitmap2 = this.f12317s;
        if (z9) {
            RectF rectF = this.f12314H;
            if (rectF.left < 0.0f || rectF.top < 0.0f || rectF.width() > bitmap2.getWidth() || rectF.height() > bitmap2.getHeight()) {
                float f11 = rectF.left;
                float f12 = rectF.top;
                float fWidth = rectF.width();
                float fHeight = rectF.height();
                int width = bitmap2.getWidth();
                int height = bitmap2.getHeight();
                StringBuilder sbM172x = AbstractC0073a.m172x("Wrong bitmap size during cropWithBoundaryRect. ", ArcCommonLog.TAG_COMMA, ArcCommonLog.TAG_COMMA, f11, f12);
                AbstractC2834b.m8481B(sbM172x, fWidth, ArcCommonLog.TAG_COMMA, fHeight, ArcCommonLog.TAG_COMMA);
                loggerBase.m6514d(AbstractC0073a.m156h(width, height, ArcCommonLog.TAG_COMMA, sbM172x), new Object[0]);
                bitmapCreateBitmap = null;
            } else {
                bitmapCreateBitmap = Bitmap.createBitmap(bitmap2, (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) rectF.height());
            }
        } else {
            int i11 = -rectOffset.f11989a;
            int i12 = -rectOffset.f11990b;
            int width2 = (bitmap2.getWidth() + rectOffset.f11989a) - rectOffset.f11991c;
            int height2 = (bitmap2.getHeight() + rectOffset.f11990b) - rectOffset.f11992d;
            if (i11 < 0 || i12 < 0 || width2 > bitmap2.getWidth() || height2 > bitmap2.getHeight()) {
                int width3 = bitmap2.getWidth();
                int height3 = bitmap2.getHeight();
                StringBuilder sbM8502s = AbstractC2834b.m8502s("Wrong bitmap size during cropWithOffset. ", ArcCommonLog.TAG_COMMA, ArcCommonLog.TAG_COMMA, i11, i12);
                AbstractC6317a.m14178v(sbM8502s, width2, ArcCommonLog.TAG_COMMA, height2, ArcCommonLog.TAG_COMMA);
                loggerBase.m6514d(AbstractC0073a.m156h(width3, height3, ArcCommonLog.TAG_COMMA, sbM8502s), new Object[0]);
                bitmapCreateBitmap = null;
            } else {
                bitmapCreateBitmap = Bitmap.createBitmap(bitmap2, i11, i12, width2, height2);
            }
        }
        if (bitmapCreateBitmap != null) {
            bitmap = bitmapCreateBitmap;
        }
        translateListenerImpl.f12305k.invoke(Boolean.TRUE, bitmap);
        if (capsuleController != null) {
            TextButtonLayout textButtonLayout = capsuleController.f10780k.f10727m.f11074j;
            textButtonLayout.setChecked(false);
            textButtonLayout.m6182b();
        }
        if (capsuleController != null) {
            CapsuleController.m5671d(capsuleController);
        }
        if (capsuleController == null) {
            return null;
        }
        capsuleController.f10775f.m5657c();
        return Unit.f28134a;
    }
}
