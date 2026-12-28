package p286lg;

import android.view.View;
import android.widget.LinearLayout;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.TranslateLanguageHelperImpl;

/* JADX INFO: renamed from: lg.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC6736c implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f29335a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ TranslateLanguageHelperImpl f29336b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ LinearLayout f29337c;

    public /* synthetic */ ViewOnClickListenerC6736c(TranslateLanguageHelperImpl translateLanguageHelperImpl, LinearLayout linearLayout, int i11) {
        this.f29335a = i11;
        this.f29336b = translateLanguageHelperImpl;
        this.f29337c = linearLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f29335a) {
            case 0:
                TranslateLanguageHelperImpl.initTargetLangChangeLayout$lambda$24$lambda$23(this.f29336b, this.f29337c, view);
                break;
            default:
                TranslateLanguageHelperImpl.initSourceLangChangeLayout$lambda$17$lambda$16(this.f29336b, this.f29337c, view);
                break;
        }
    }
}
