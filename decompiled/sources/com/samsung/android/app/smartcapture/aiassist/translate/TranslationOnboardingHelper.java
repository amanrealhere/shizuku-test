package com.samsung.android.app.smartcapture.aiassist.translate;

import ai.C0261d;
import androidx.fragment.app.AbstractActivityC0464l0;
import androidx.fragment.app.C0421a1;
import com.samsung.android.app.sdk.deepsky.textextraction.TextExtraction;
import com.samsung.android.app.sdk.deepsky.textextraction.TextExtractionImpl;
import com.samsung.android.app.sdk.deepsky.textextraction.TextExtractionProvider;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.TranslationOnboardingRequest;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.sec.spac.core.data.local.p075db.dao.C3341b0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.C0915p1;
import p095di.C3996b;
import p133f.C4451h;
import p234j5.C6099a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/translate/TranslationOnboardingHelper;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TranslationOnboardingHelper {

    /* JADX INFO: renamed from: f */
    public static final LoggerBase f12319f;

    /* JADX INFO: renamed from: a */
    public final AbstractActivityC0464l0 f12320a;

    /* JADX INFO: renamed from: b */
    public Function2 f12321b;

    /* JADX INFO: renamed from: c */
    public TranslationOnboardingRequest f12322c;

    /* JADX INFO: renamed from: d */
    public boolean f12323d;

    /* JADX INFO: renamed from: e */
    public final C4451h f12324e;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/translate/TranslationOnboardingHelper$Companion;", "", "<init>", "()V", "log", "Lcom/samsung/android/app/smartcapture/baseutil/log/Logger;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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
        f12319f = Logger.Companion.m6513b("TranslationOnboardingHelper");
    }

    public TranslationOnboardingHelper(AbstractActivityC0464l0 abstractActivityC0464l0) {
        this.f12320a = abstractActivityC0464l0;
        this.f12324e = (C4451h) abstractActivityC0464l0.m2984v(new C0421a1(2), new C3996b(this));
    }

    /* JADX INFO: renamed from: a */
    public final void m6058a() {
        TranslationOnboardingRequest translationOnboardingRequest = this.f12322c;
        if (translationOnboardingRequest != null) {
            TextExtractionImpl.requestTranslationOnboardingWithoutDefaultCapsule$lambda$0((C0915p1) ((C6099a) translationOnboardingRequest).f27184b);
        }
        this.f12322c = null;
        this.f12321b = null;
        this.f12323d = false;
    }

    /* JADX INFO: renamed from: b */
    public final void m6059b(Function1 function1) {
        boolean z9 = this.f12323d;
        LoggerBase loggerBase = f12319f;
        if (z9) {
            loggerBase.mo6509a("translation onboarding is already running, ignore", new Object[0]);
            return;
        }
        TextExtractionProvider.Companion companion = TextExtractionProvider.INSTANCE;
        AbstractActivityC0464l0 abstractActivityC0464l0 = this.f12320a;
        TextExtraction textExtraction = companion.with(abstractActivityC0464l0).getTextExtraction();
        if (textExtraction == null) {
            loggerBase.mo6510b("text extraction is not available, translation is not allowed", new Object[0]);
            function1.invoke(Boolean.FALSE);
            return;
        }
        this.f12323d = true;
        String string = abstractActivityC0464l0.getString(R.string.ai_select);
        AbstractC6405j.m14277e(string, "getString(...)");
        TranslationOnboardingRequest translationOnboardingRequestRequestTranslationOnboardingWithoutDefaultCapsule = textExtraction.requestTranslationOnboardingWithoutDefaultCapsule(abstractActivityC0464l0, "voeocpsgfr", string, new C3996b(this), new C3341b0(2), new C0261d(11, this, function1));
        if (this.f12323d) {
            this.f12322c = translationOnboardingRequestRequestTranslationOnboardingWithoutDefaultCapsule;
        }
    }
}
