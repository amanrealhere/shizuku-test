package com.samsung.android.app.smartcapture.baseutil.pkg;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/pkg/ShareUtils;", "", "Companion", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class ShareUtils {

    /* JADX INFO: renamed from: a */
    public static final Companion f13322a = new Companion(0);

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/pkg/ShareUtils$Companion;", "", "<init>", "()V", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static Intent m6561a(Intent intent, String str, String str2, Bundle bundle, String str3) {
            Intent intentCreateChooser = Intent.createChooser(intent, str);
            intentCreateChooser.putExtra("sem_extra_chooser_enable_large_preview", true);
            intentCreateChooser.putExtra("sem_extra_chooser_show_delete_after_sharing", true);
            if (str3 != null) {
                intentCreateChooser.putExtra("sem_extra_chooser_content_size", str3);
            }
            intentCreateChooser.putExtra("from", str2);
            if (bundle != null) {
                intentCreateChooser.putExtras(bundle);
            }
            return intentCreateChooser;
        }

        /* JADX INFO: renamed from: b */
        public static Intent m6562b(Uri uri, String mimeType, int i11) {
            AbstractC6405j.m14278f(mimeType, "mimeType");
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setFlags(i11);
            intent.setType(mimeType);
            if (uri != null) {
                intent.putExtra("android.intent.extra.STREAM", uri);
            }
            return intent;
        }

        private Companion() {
        }
    }
}
