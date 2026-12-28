package com.samsung.android.app.smartcapture.aiassist.translate;

import ai.C0261d;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import androidx.room.C0624a0;
import aq.C0731e;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelper;
import com.samsung.android.app.smartcapture.aiassist.controller.TextButtonToggleController;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleController;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.TextButtonManager;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.TranslateListener;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.TranslateBitmapProcessor;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryHolder;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewController;
import com.samsung.android.app.smartcapture.aiassist.model.RectOffset;
import com.samsung.android.app.smartcapture.aiassist.model.ScreenBoundaryInfo;
import com.samsung.android.app.smartcapture.aiassist.p061vi.OverlayConfigs;
import com.samsung.android.app.smartcapture.aiassist.util.CommonUtil;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.kotlin.CoroutineSwitcher;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.textextraction.ImageOverlayHelperWrapper;
import com.samsung.android.sdk.scs.p071ai.asr.tasks.C2962a;
import com.samsung.android.sdk.scs.p071ai.language.spac.image.model.C3029a;
import com.sec.spac.core.data.local.p075db.dao.C3341b0;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/translate/TranslateListenerImpl;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/TranslateListener;", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TranslateListenerImpl implements TranslateListener {

    /* JADX INFO: renamed from: o */
    public static final LoggerBase f12294o;

    /* JADX INFO: renamed from: a */
    public final Context f12295a;

    /* JADX INFO: renamed from: b */
    public final ImageOverlayHelperWrapper f12296b;

    /* JADX INFO: renamed from: c */
    public final TextData f12297c;

    /* JADX INFO: renamed from: d */
    public final Bitmap f12298d;

    /* JADX INFO: renamed from: e */
    public final RectF f12299e;

    /* JADX INFO: renamed from: f */
    public final TextExtractionViewController f12300f;

    /* JADX INFO: renamed from: g */
    public final CapsuleController f12301g;

    /* JADX INFO: renamed from: h */
    public final RectOffset f12302h;

    /* JADX INFO: renamed from: i */
    public final float f12303i;

    /* JADX INFO: renamed from: j */
    public final CropBoundaryHolder f12304j;

    /* JADX INFO: renamed from: k */
    public final C0731e f12305k;

    /* JADX INFO: renamed from: l */
    public Consumer f12306l;

    /* JADX INFO: renamed from: m */
    public final AtomicLong f12307m;

    /* JADX INFO: renamed from: n */
    public final AtomicBoolean f12308n;

    @Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/translate/TranslateListenerImpl$Companion;", "", "<init>", "()V", "TAG", "", "log", "Lcom/samsung/android/app/smartcapture/baseutil/log/Logger;", "RESULT_CODE_LANGUAGE_PACK_NOT_AVAILABLE", "", "RESULT_CODE_ERROR_EMPTY_BLOCK_LIST", "TIMESTAMP_IGNORE_PREVIOUS_TRANSLATE_OPERATION", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
        Logger.f13199a.getClass();
        f12294o = Logger.Companion.m6513b("TranslateListenerImpl");
    }

    public TranslateListenerImpl(Context context, ImageOverlayHelperWrapper translator, TextData textData, Bitmap bitmap, RectF boundaryRect, TextExtractionViewController textExtractionViewController, CapsuleController capsuleController, RectOffset rectOffset, float f11, CropBoundaryHolder cropBoundaryHolder, C0731e c0731e) {
        AbstractC6405j.m14278f(translator, "translator");
        AbstractC6405j.m14278f(boundaryRect, "boundaryRect");
        AbstractC6405j.m14278f(textExtractionViewController, "textExtractionViewController");
        AbstractC6405j.m14278f(cropBoundaryHolder, "cropBoundaryHolder");
        this.f12295a = context;
        this.f12296b = translator;
        this.f12297c = textData;
        this.f12298d = bitmap;
        this.f12299e = boundaryRect;
        this.f12300f = textExtractionViewController;
        this.f12301g = capsuleController;
        this.f12302h = rectOffset;
        this.f12303i = f11;
        this.f12304j = cropBoundaryHolder;
        this.f12305k = c0731e;
        this.f12306l = new C3029a(3);
        this.f12307m = new AtomicLong(0L);
        this.f12308n = new AtomicBoolean(false);
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.TranslateListener
    /* JADX INFO: renamed from: a */
    public final void mo5706a() {
        this.f12307m.set(-1L);
        this.f12308n.set(false);
        CapsuleController capsuleController = this.f12301g;
        if (capsuleController != null) {
            capsuleController.m5680j(false);
        }
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.TranslateListener
    /* JADX INFO: renamed from: b */
    public final void mo5707b(final long j11) {
        f12294o.m6514d("onPerformTranslate", new Object[0]);
        CapsuleController capsuleController = this.f12301g;
        if (capsuleController != null) {
            capsuleController.m5680j(true);
        }
        this.f12307m.set(j11);
        ImageOverlayHelperWrapper imageOverlayHelperWrapper = this.f12296b;
        imageOverlayHelperWrapper.f13436a.ifPresent(new C2962a(11, new C3341b0(5)));
        ImageOverlayHelper.ImageOverlayResultCallback imageOverlayResultCallback = new ImageOverlayHelper.ImageOverlayResultCallback() { // from class: com.samsung.android.app.smartcapture.aiassist.translate.TranslateListenerImpl$onPerformTranslate$1
            @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelper.ImageOverlayResultCallback
            public final void onFail(int i11) {
                String str;
                TranslateListenerImpl translateListenerImpl = this.f12309a;
                translateListenerImpl.f12308n.set(false);
                CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6492d(new TranslateListenerImpl$onPerformTranslate$1$onFail$1(translateListenerImpl, j11, i11, null)), null, null, 15);
                if (i11 != -200) {
                    str = i11 != -100 ? "Unexpected error from Translation module" : "Needs to download Language Pack";
                } else {
                    str = "Block is empty";
                }
                TranslateListenerImpl.f12294o.mo6510b("onFail: " + i11 + ", reason : " + str, new Object[0]);
                translateListenerImpl.onTranslateOff();
            }

            @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelper.ImageOverlayResultCallback
            public final void onSuccess(Bitmap overlaidBitmap) throws Throwable {
                TranslateListenerImpl translateListenerImpl;
                TranslateListenerImpl translateListenerImpl2 = this.f12309a;
                Context context = translateListenerImpl2.f12295a;
                CapsuleController capsuleController2 = translateListenerImpl2.f12301g;
                AtomicLong atomicLong = translateListenerImpl2.f12307m;
                CropBoundaryHolder cropBoundaryHolder = translateListenerImpl2.f12304j;
                RectF rectF = translateListenerImpl2.f12299e;
                AtomicBoolean atomicBoolean = translateListenerImpl2.f12308n;
                AbstractC6405j.m14278f(overlaidBitmap, "overlaidBitmap");
                try {
                    translateListenerImpl2.f12306l.accept(Boolean.TRUE);
                    if (overlaidBitmap.isRecycled()) {
                        TranslateListenerImpl.f12294o.mo6509a("translated bitmap is recycling! ignore operation", new Object[0]);
                        atomicBoolean.set(false);
                        CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6492d(new TranslateListenerImpl$onPerformTranslate$1$onSuccess$3(translateListenerImpl2, null)), null, null, 15);
                        return;
                    }
                    if (!AbstractC6405j.m14274b(rectF, cropBoundaryHolder.f11653b)) {
                        TranslateListenerImpl.f12294o.mo6509a("boundary rect is changed during translate. ignore operation", new Object[0]);
                        atomicBoolean.set(false);
                        CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6492d(new TranslateListenerImpl$onPerformTranslate$1$onSuccess$3(translateListenerImpl2, null)), null, null, 15);
                        return;
                    }
                    long j12 = atomicLong.get();
                    long j13 = j11;
                    if (j13 != j12) {
                        TranslateListenerImpl.f12294o.mo6509a("called timeStamp = " + j13 + " but latest timeStamp = " + atomicLong.get(), new Object[0]);
                        atomicBoolean.set(false);
                        CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6492d(new TranslateListenerImpl$onPerformTranslate$1$onSuccess$3(translateListenerImpl2, null)), null, null, 15);
                        return;
                    }
                    if (capsuleController2 != null) {
                        capsuleController2.f10780k.f10724j.m5658a(1);
                    }
                    if (capsuleController2 != null) {
                        TextButtonToggleController textButtonToggleController = capsuleController2.f10774e;
                        TextButtonManager textButtonManager = capsuleController2.f10776g;
                        CapsuleController.m5671d(capsuleController2);
                        if (textButtonManager.m5705a()) {
                            textButtonManager.f10854a = 2;
                            Rune.f13043a.getClass();
                            if (Rune.f13008I0) {
                                textButtonToggleController.m5650b(false);
                            } else {
                                textButtonToggleController.m5650b(true);
                            }
                        }
                        capsuleController2.f10775f.m5656b();
                    }
                    Bitmap bitmapCopy = overlaidBitmap.copy(Bitmap.Config.ARGB_8888, true);
                    Rune.f13043a.getClass();
                    if (Rune.f12998D0) {
                        TranslateBitmapProcessor translateBitmapProcessor = TranslateBitmapProcessor.f10971a;
                        Bitmap bitmap = translateListenerImpl2.f12298d;
                        AbstractC6405j.m14275c(bitmapCopy);
                        translateBitmapProcessor.getClass();
                        bitmapCopy = TranslateBitmapProcessor.m5746b(bitmap, bitmapCopy, rectF, context);
                    }
                    ScreenBoundaryInfo screenBoundaryInfoM5981a = ScreenBoundaryInfo.Companion.m5981a(ScreenBoundaryInfo.f11993o, context);
                    RectF rectF2 = new RectF(cropBoundaryHolder.f11652a);
                    CommonUtil commonUtil = CommonUtil.f12429a;
                    float f11 = rectF2.left;
                    float fM5975e = screenBoundaryInfoM5981a.m5975e();
                    OverlayConfigs.f12500a.getClass();
                    float f12 = fM5975e + OverlayConfigs.f12508i;
                    commonUtil.getClass();
                    if (f11 < f12) {
                        f11 = f12;
                    }
                    rectF2.left = f11;
                    float f13 = rectF2.top;
                    float fM5979i = screenBoundaryInfoM5981a.m5979i() + OverlayConfigs.f12508i;
                    if (f13 < fM5979i) {
                        f13 = fM5979i;
                    }
                    rectF2.top = f13;
                    float f14 = rectF2.right;
                    float fM5976f = screenBoundaryInfoM5981a.m5976f() - OverlayConfigs.f12508i;
                    if (f14 > fM5976f) {
                        f14 = fM5976f;
                    }
                    rectF2.right = f14;
                    float f15 = rectF2.bottom;
                    float fM5971a = screenBoundaryInfoM5981a.m5971a() - OverlayConfigs.f12508i;
                    if (f15 > fM5971a) {
                        f15 = fM5971a;
                    }
                    rectF2.bottom = f15;
                    TranslateBitmapProcessor translateBitmapProcessor2 = TranslateBitmapProcessor.f10971a;
                    AbstractC6405j.m14275c(bitmapCopy);
                    RectOffset rectOffset = translateListenerImpl2.f12302h;
                    float f16 = translateListenerImpl2.f12303i;
                    translateBitmapProcessor2.getClass();
                    Bitmap bitmapM5745a = TranslateBitmapProcessor.m5745a(bitmapCopy, rectOffset, f16, rectF2);
                    CoroutineSwitcher coroutineSwitcher = CoroutineSwitcher.f13150a;
                    translateListenerImpl = translateListenerImpl2;
                    try {
                        CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(coroutineSwitcher).m6492d(new TranslateListenerImpl$onPerformTranslate$1$onSuccess$2(translateListenerImpl, bitmapM5745a, bitmapCopy, rectF2, null)), null, null, 15);
                        atomicBoolean.set(false);
                        CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(coroutineSwitcher).m6492d(new TranslateListenerImpl$onPerformTranslate$1$onSuccess$3(translateListenerImpl, null)), null, null, 15);
                    } catch (Throwable th2) {
                        th = th2;
                        atomicBoolean.set(false);
                        CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6492d(new TranslateListenerImpl$onPerformTranslate$1$onSuccess$3(translateListenerImpl, null)), null, null, 15);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    translateListenerImpl = translateListenerImpl2;
                }
            }
        };
        imageOverlayHelperWrapper.f13436a.ifPresent(new C2962a(12, new C0624a0(20, imageOverlayResultCallback)));
    }

    /* JADX INFO: renamed from: c */
    public final void m6057c() {
        Rune.f13043a.getClass();
        boolean z9 = Rune.f12998D0;
        Bitmap bitmapCreateBitmap = this.f12298d;
        if (z9) {
            RectF rectF = this.f12299e;
            bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) rectF.height());
        }
        AbstractC6405j.m14275c(bitmapCreateBitmap);
        f12294o.mo6511c("ImageOverlayHelper init(ocrResult)", new Object[0]);
        this.f12296b.f13436a.ifPresent(new C2962a(10, new C0261d(12, bitmapCreateBitmap, this.f12297c)));
        mo5707b(System.currentTimeMillis());
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.capsule.TranslateCapsuleListener
    public final void onTranslateOff() {
        TranslationOnboardingHelper f12375s2;
        f12294o.m6514d("onTranslateOff", new Object[0]);
        Object obj = this.f12295a;
        TranslationOnboardingHost translationOnboardingHost = obj instanceof TranslationOnboardingHost ? (TranslationOnboardingHost) obj : null;
        if (translationOnboardingHost != null && (f12375s2 = translationOnboardingHost.getF12375s2()) != null) {
            f12375s2.m6058a();
        }
        this.f12308n.set(false);
        CapsuleController capsuleController = this.f12301g;
        if (capsuleController != null) {
            capsuleController.m5680j(false);
        }
        this.f12300f.f11837a.setBackgroundColor(0);
        this.f12305k.invoke(Boolean.FALSE, null);
        if (capsuleController != null) {
            CapsuleController.m5671d(capsuleController);
        }
        if (capsuleController != null) {
            capsuleController.f10775f.m5655a();
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.capsule.TranslateCapsuleListener
    public final void onTranslateOn() {
        LoggerBase loggerBase = f12294o;
        loggerBase.m6514d("onTranslateOn", new Object[0]);
        AtomicBoolean atomicBoolean = this.f12308n;
        if (!atomicBoolean.compareAndSet(false, true)) {
            loggerBase.m6514d("translate request ignored: translation already in progress", new Object[0]);
            return;
        }
        atomicBoolean.set(true);
        CapsuleController capsuleController = this.f12301g;
        if (capsuleController != null) {
            capsuleController.m5680j(true);
        }
        Object obj = this.f12295a;
        TranslationOnboardingHost translationOnboardingHost = obj instanceof TranslationOnboardingHost ? (TranslationOnboardingHost) obj : null;
        TranslationOnboardingHelper f12375s2 = translationOnboardingHost != null ? translationOnboardingHost.getF12375s2() : null;
        if (f12375s2 == null) {
            m6057c();
        } else {
            f12375s2.m6059b(new C0624a0(19, this));
        }
    }
}
