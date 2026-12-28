package com.samsung.android.vexfwk.imagetranslation;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.AlarmParameter;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tJ#\u0010\u000b\u001a\u00020\u00072\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\t0\rj\b\u0012\u0004\u0012\u00020\t`\f¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m14256d2 = {"Lcom/samsung/android/vexfwk/imagetranslation/LanguagePackInstaller;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "requestLangPackDownload", "", "locales", "", AlarmParameter.FIELD_LABEL, "goToLangPackDownload", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "(Ljava/util/ArrayList;)V", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class LanguagePackInstaller {
    private static final String LANGUAGE_PACK_DOWNLOAD_ACTION = "com.samsung.android.settings.action.REQUEST_LANGUAGE_PACK_DOWNLOAD";
    public static final String LANGUAGE_PACK_SETTINGS_ACTION = "com.samsung.android.settings.action.LANGUAGE_PACK_SETTINGS";
    private final Context context;
    private static final String TAG = "LanguagePackInstaller";

    public LanguagePackInstaller(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.context = context;
    }

    public final void goToLangPackDownload(ArrayList<String> locales) {
        AbstractC6405j.m14278f(locales, "locales");
        Context context = this.context;
        Intent intent = new Intent(LANGUAGE_PACK_SETTINGS_ACTION);
        intent.putExtra("package", this.context.getPackageName());
        intent.putStringArrayListExtra("locales", locales);
        context.startActivity(intent);
        Log.i(TAG, "requested goToLangPackDownload " + locales);
    }

    public final void requestLangPackDownload(String locales, String label) {
        AbstractC6405j.m14278f(locales, "locales");
        AbstractC6405j.m14278f(label, "label");
        Context context = this.context;
        Intent intent = new Intent(LANGUAGE_PACK_DOWNLOAD_ACTION);
        intent.putExtra("package", this.context.getPackageName());
        intent.putExtra("function", label);
        intent.putExtra("locale", locales);
        context.startActivity(intent);
        Log.i(TAG, "requested LanguagePackDownload ".concat(locales));
    }
}
