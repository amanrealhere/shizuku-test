package p095di;

import android.content.Intent;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.SamsungAccountLauncher;
import com.samsung.android.app.smartcapture.aiassist.translate.TranslationOnboardingHelper;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import p133f.C4444a;
import p133f.InterfaceC4445b;

/* JADX INFO: renamed from: di.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3996b implements InterfaceC4445b, SamsungAccountLauncher {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ TranslationOnboardingHelper f20762a;

    public /* synthetic */ C3996b(TranslationOnboardingHelper translationOnboardingHelper) {
        this.f20762a = translationOnboardingHelper;
    }

    @Override // p133f.InterfaceC4445b
    /* JADX INFO: renamed from: c */
    public void mo572c(Object obj) {
        C4444a c4444a = (C4444a) obj;
        TranslationOnboardingHelper translationOnboardingHelper = this.f20762a;
        Function2 function2 = translationOnboardingHelper.f12321b;
        translationOnboardingHelper.f12321b = null;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(c4444a.f21964a), c4444a.f21965b);
        } else {
            TranslationOnboardingHelper.f12319f.mo6509a("account result arrived after recreation, finish", new Object[0]);
            translationOnboardingHelper.f12320a.finish();
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.SamsungAccountLauncher
    public void launch(Intent accountIntent, Function2 callback) throws Exception {
        LoggerBase loggerBase = TranslationOnboardingHelper.f12319f;
        AbstractC6405j.m14278f(accountIntent, "accountIntent");
        AbstractC6405j.m14278f(callback, "callback");
        TranslationOnboardingHelper translationOnboardingHelper = this.f20762a;
        translationOnboardingHelper.f12321b = callback;
        translationOnboardingHelper.f12324e.mo1469a(accountIntent);
    }
}
