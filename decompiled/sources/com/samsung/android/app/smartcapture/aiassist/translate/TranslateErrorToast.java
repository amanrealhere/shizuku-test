package com.samsung.android.app.smartcapture.aiassist.translate;

import android.content.Context;
import android.widget.Toast;
import com.samsung.android.app.smartcapture.R;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/translate/TranslateErrorToast;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TranslateErrorToast {

    /* JADX INFO: renamed from: a */
    public static final TranslateErrorToast f12258a = new TranslateErrorToast();

    private TranslateErrorToast() {
    }

    /* JADX INFO: renamed from: a */
    public static Toast m6049a(Context context, int i11) {
        int i12;
        AbstractC6405j.m14278f(context, "context");
        if (i11 == -600) {
            i12 = R.string.ai_select_no_network_connection;
        } else {
            if (i11 != -500) {
                return null;
            }
            i12 = R.string.ai_select_content_cant_be_translated;
        }
        Toast toastMakeText = Toast.makeText(context, i12, 0);
        toastMakeText.show();
        return toastMakeText;
    }
}
