package p286lg;

import android.view.View;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.TranslateLanguageHelperImpl;

/* JADX INFO: renamed from: lg.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC6735b implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f29333a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ TranslateLanguageHelperImpl f29334b;

    public /* synthetic */ ViewOnClickListenerC6735b(TranslateLanguageHelperImpl translateLanguageHelperImpl, int i11) {
        this.f29333a = i11;
        this.f29334b = translateLanguageHelperImpl;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i11 = this.f29333a;
        TranslateLanguageHelperImpl translateLanguageHelperImpl = this.f29334b;
        switch (i11) {
            case 0:
                TranslateLanguageHelperImpl.initLangChangeLayout$lambda$7$lambda$6(translateLanguageHelperImpl, view);
                break;
            case 1:
                TranslateLanguageHelperImpl.initLangChangeLayout$lambda$9$lambda$8(translateLanguageHelperImpl, view);
                break;
            default:
                TranslateLanguageHelperImpl.initLangCodeButton$lambda$2$lambda$0(translateLanguageHelperImpl, view);
                break;
        }
    }
}
