package com.samsung.android.app.smartcapture.aiassist.translate.contextual;

import ai.C0261d;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import androidx.room.C0624a0;
import aq.C0731e;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelper;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleController;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.TranslateListener;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryHolder;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewController;
import com.samsung.android.app.smartcapture.aiassist.model.RectOffset;
import com.samsung.android.app.smartcapture.aiassist.translate.TranslateErrorToast;
import com.samsung.android.app.smartcapture.aiassist.translate.TranslationOnboardingHelper;
import com.samsung.android.app.smartcapture.aiassist.translate.TranslationOnboardingHost;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.textextraction.ImageOverlayHelperWrapper;
import com.samsung.android.sdk.scs.p071ai.asr.tasks.C2962a;
import com.samsung.android.sdk.scs.p071ai.language.spac.image.model.C3029a;
import com.sec.spac.core.data.local.p075db.dao.C3341b0;
import java.lang.ref.WeakReference;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/translate/contextual/ContextualTranslateListenerImpl;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/TranslateListener;", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ContextualTranslateListenerImpl implements TranslateListener {

    /* JADX INFO: renamed from: k */
    public static final LoggerBase f12339k;

    /* JADX INFO: renamed from: a */
    public final ImageOverlayHelperWrapper f12340a;

    /* JADX INFO: renamed from: b */
    public final TextData f12341b;

    /* JADX INFO: renamed from: c */
    public final Bitmap f12342c;

    /* JADX INFO: renamed from: d */
    public final RectF f12343d;

    /* JADX INFO: renamed from: e */
    public final TextExtractionViewController f12344e;

    /* JADX INFO: renamed from: f */
    public final CapsuleController f12345f;

    /* JADX INFO: renamed from: g */
    public final C0731e f12346g;

    /* JADX INFO: renamed from: h */
    public final Context f12347h;

    /* JADX INFO: renamed from: i */
    public final WeakReference f12348i;

    /* JADX INFO: renamed from: j */
    public Consumer f12349j;

    @Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/translate/contextual/ContextualTranslateListenerImpl$Companion;", "", "<init>", "()V", "TAG", "", "log", "Lcom/samsung/android/app/smartcapture/baseutil/log/Logger;", "RESULT_CODE_LANGUAGE_PACK_NOT_AVAILABLE", "", "RESULT_CODE_ERROR_EMPTY_BLOCK_LIST", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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
        f12339k = Logger.Companion.m6513b("TranslateListenerImpl");
    }

    public ContextualTranslateListenerImpl(Context activityContext, ImageOverlayHelperWrapper imageOverlayHelperWrapper, TextData textData, Bitmap screenshot, RectF rectF, TextExtractionViewController textExtractionViewController, CapsuleController capsuleController, RectOffset rectOffset, CropBoundaryHolder cropBoundaryHolder, C0731e c0731e) {
        AbstractC6405j.m14278f(activityContext, "activityContext");
        AbstractC6405j.m14278f(screenshot, "screenshot");
        AbstractC6405j.m14278f(textExtractionViewController, "textExtractionViewController");
        AbstractC6405j.m14278f(cropBoundaryHolder, "cropBoundaryHolder");
        this.f12340a = imageOverlayHelperWrapper;
        this.f12341b = textData;
        this.f12342c = screenshot;
        this.f12343d = rectF;
        this.f12344e = textExtractionViewController;
        this.f12345f = capsuleController;
        this.f12346g = c0731e;
        Context applicationContext = activityContext.getApplicationContext();
        AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
        this.f12347h = applicationContext;
        this.f12348i = new WeakReference(activityContext);
        this.f12349j = new C3029a(4);
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.TranslateListener
    /* JADX INFO: renamed from: a */
    public final void mo5706a() {
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.TranslateListener
    /* JADX INFO: renamed from: b */
    public final void mo5707b(long j11) {
        f12339k.m6514d("onPerformTranslate", new Object[0]);
        ImageOverlayHelperWrapper imageOverlayHelperWrapper = this.f12340a;
        imageOverlayHelperWrapper.f13436a.ifPresent(new C2962a(11, new C3341b0(5)));
        imageOverlayHelperWrapper.f13436a.ifPresent(new C2962a(12, new C0624a0(20, new ImageOverlayHelper.ImageOverlayResultCallback() { // from class: com.samsung.android.app.smartcapture.aiassist.translate.contextual.ContextualTranslateListenerImpl$onPerformTranslate$1
            @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelper.ImageOverlayResultCallback
            public final void onFail(int i11) {
                String str;
                if (i11 != -200) {
                    str = i11 != -100 ? "Unexpected error from Translation module" : "Needs to download Language Pack";
                } else {
                    str = "Block is empty";
                }
                ContextualTranslateListenerImpl.f12339k.mo6510b("onFail: " + i11 + ", reason : " + str, new Object[0]);
                TranslateErrorToast translateErrorToast = TranslateErrorToast.f12258a;
                ContextualTranslateListenerImpl contextualTranslateListenerImpl = this.f12350a;
                Context context = contextualTranslateListenerImpl.f12347h;
                translateErrorToast.getClass();
                TranslateErrorToast.m6049a(context, i11);
                contextualTranslateListenerImpl.f12349j.accept(Boolean.FALSE);
            }

            @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelper.ImageOverlayResultCallback
            public final void onSuccess(Bitmap overlaidBitmap) {
                AbstractC6405j.m14278f(overlaidBitmap, "overlaidBitmap");
                ContextualTranslateListenerImpl contextualTranslateListenerImpl = this.f12350a;
                CapsuleController capsuleController = contextualTranslateListenerImpl.f12345f;
                contextualTranslateListenerImpl.f12349j.accept(Boolean.TRUE);
                if (overlaidBitmap.isRecycled()) {
                    ContextualTranslateListenerImpl.f12339k.mo6509a("translated bitmap is recycling! ignore operation", new Object[0]);
                    return;
                }
                TextExtractionViewController textExtractionViewController = contextualTranslateListenerImpl.f12344e;
                Resources resources = contextualTranslateListenerImpl.f12347h.getResources();
                AbstractC6405j.m14277e(resources, "getResources(...)");
                textExtractionViewController.f11837a.setBackground(new BitmapDrawable(resources, overlaidBitmap));
                if (capsuleController != null) {
                    CapsuleController.m5671d(capsuleController);
                }
                if (capsuleController != null) {
                    capsuleController.f10775f.m5657c();
                }
            }
        })));
    }

    /* JADX INFO: renamed from: c */
    public final void m6060c() {
        Rune.f13043a.getClass();
        boolean z9 = Rune.f12998D0;
        Bitmap bitmapCreateBitmap = this.f12342c;
        if (z9) {
            RectF rectF = this.f12343d;
            bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) rectF.height());
        }
        AbstractC6405j.m14275c(bitmapCreateBitmap);
        this.f12340a.f13436a.ifPresent(new C2962a(10, new C0261d(12, bitmapCreateBitmap, this.f12341b)));
        mo5707b(System.currentTimeMillis());
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.capsule.TranslateCapsuleListener
    public final void onTranslateOff() {
        TranslationOnboardingHelper f10408v2;
        f12339k.m6514d("onTranslateOff", new Object[0]);
        Object obj = this.f12348i.get();
        TranslationOnboardingHost translationOnboardingHost = obj instanceof TranslationOnboardingHost ? (TranslationOnboardingHost) obj : null;
        if (translationOnboardingHost != null && (f10408v2 = translationOnboardingHost.getF10408v2()) != null) {
            f10408v2.m6058a();
        }
        this.f12344e.f11837a.setBackgroundColor(0);
        this.f12346g.invoke(Boolean.FALSE, null);
        CapsuleController capsuleController = this.f12345f;
        if (capsuleController != null) {
            CapsuleController.m5671d(capsuleController);
        }
        if (capsuleController != null) {
            capsuleController.f10775f.m5655a();
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.capsule.TranslateCapsuleListener
    public final void onTranslateOn() {
        LoggerBase loggerBase = f12339k;
        loggerBase.m6514d("onTranslateOn", new Object[0]);
        Object obj = (Context) this.f12348i.get();
        if (obj == null) {
            loggerBase.mo6509a("the activity is gone, ignore the translate", new Object[0]);
            return;
        }
        TranslationOnboardingHost translationOnboardingHost = obj instanceof TranslationOnboardingHost ? (TranslationOnboardingHost) obj : null;
        TranslationOnboardingHelper f10408v2 = translationOnboardingHost != null ? translationOnboardingHost.getF10408v2() : null;
        if (f10408v2 == null) {
            m6060c();
        } else {
            f10408v2.m6059b(new C0624a0(26, this));
        }
    }
}
