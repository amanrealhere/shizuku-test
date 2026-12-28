package p286lg;

import com.samsung.android.app.sdk.deepsky.textextraction.translate.TranslateLanguageHelperImpl;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: lg.e */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6738e implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f29340a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ TranslateLanguageHelperImpl f29341b;

    public /* synthetic */ C6738e(TranslateLanguageHelperImpl translateLanguageHelperImpl, int i11) {
        this.f29340a = i11;
        this.f29341b = translateLanguageHelperImpl;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i11 = this.f29340a;
        TranslateLanguageHelperImpl translateLanguageHelperImpl = this.f29341b;
        switch (i11) {
            case 0:
                return TranslateLanguageHelperImpl.initSourceLangChangeLayout$lambda$17$lambda$16$lambda$12(translateLanguageHelperImpl);
            default:
                return TranslateLanguageHelperImpl.initTargetLangChangeLayout$lambda$24$lambda$23$lambda$19(translateLanguageHelperImpl);
        }
    }
}
