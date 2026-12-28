package p552xg;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.LanguageItemView;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.LanguageSelectDialogManager;
import com.samsung.android.vexfwk.imagetranslation.LanguagePackInstaller;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: xg.g */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC12030g implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45827a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ LanguageSelectDialogManager f45828b;

    public /* synthetic */ ViewOnClickListenerC12030g(LanguageSelectDialogManager languageSelectDialogManager, int i11) {
        this.f45827a = i11;
        this.f45828b = languageSelectDialogManager;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i11 = this.f45827a;
        LanguageSelectDialogManager languageSelectDialogManager = this.f45828b;
        switch (i11) {
            case 0:
                int i12 = LanguageSelectDialogManager.f10831n;
                AbstractC6405j.m14276d(view, "null cannot be cast to non-null type com.samsung.android.app.smartcapture.aiassist.controller.capsule.LanguageItemView");
                languageSelectDialogManager.m5701b((LanguageItemView) view);
                break;
            case 1:
                int i13 = LanguageSelectDialogManager.f10831n;
                AbstractC6405j.m14276d(view, "null cannot be cast to non-null type com.samsung.android.app.smartcapture.aiassist.controller.capsule.LanguageItemView");
                languageSelectDialogManager.m5701b((LanguageItemView) view);
                break;
            default:
                int i14 = LanguageSelectDialogManager.f10831n;
                languageSelectDialogManager.getClass();
                Intent intentAddFlags = new Intent(LanguagePackInstaller.LANGUAGE_PACK_SETTINGS_ACTION).addFlags(268435456).addFlags(134217728);
                Context context = languageSelectDialogManager.f10832a;
                Intent intentPutExtra = intentAddFlags.putExtra("package", context.getPackageName());
                AbstractC6405j.m14277e(intentPutExtra, "putExtra(...)");
                context.startActivity(intentPutExtra);
                break;
        }
    }
}
