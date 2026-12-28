package p286lg;

import com.samsung.android.app.sdk.deepsky.textextraction.languagepack.OnDeviceLanguage;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.TranslateLanguageHelperImpl;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: lg.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6737d implements Function2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f29338a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ TranslateLanguageHelperImpl f29339b;

    public /* synthetic */ C6737d(TranslateLanguageHelperImpl translateLanguageHelperImpl, int i11) {
        this.f29338a = i11;
        this.f29339b = translateLanguageHelperImpl;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i11 = this.f29338a;
        OnDeviceLanguage onDeviceLanguage = (OnDeviceLanguage) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        TranslateLanguageHelperImpl translateLanguageHelperImpl = this.f29339b;
        switch (i11) {
            case 0:
                return TranslateLanguageHelperImpl.initSourceLangChangeLayout$lambda$17$lambda$16$lambda$11(translateLanguageHelperImpl, onDeviceLanguage, zBooleanValue);
            default:
                return TranslateLanguageHelperImpl.initTargetLangChangeLayout$lambda$24$lambda$23$lambda$18(translateLanguageHelperImpl, onDeviceLanguage, zBooleanValue);
        }
    }
}
