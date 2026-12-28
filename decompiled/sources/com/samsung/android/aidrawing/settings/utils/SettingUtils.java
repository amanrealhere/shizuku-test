package com.samsung.android.aidrawing.settings.utils;

import android.content.Context;
import com.samsung.android.aidrawing.common.utils.DisplayUtils;
import com.samsung.android.app.smartcapture.R;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/settings/utils/SettingUtils;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SettingUtils {

    /* JADX INFO: renamed from: a */
    public static final SettingUtils f9484a = new SettingUtils();

    private SettingUtils() {
    }

    /* JADX INFO: renamed from: a */
    public static String m5040a(Context context) {
        String string = context.getString(R.string.settings_ai_drawing_menu_about_ps);
        AbstractC6405j.m14277e(string, "getString(...)");
        return String.format(string, Arrays.copyOf(new Object[]{context.getString(R.string.ai_drawing_app_name_sketch_to_image)}, 1));
    }

    /* JADX INFO: renamed from: b */
    public static final int m5041b(Context context) {
        DisplayUtils.f8715a.getClass();
        float fM4892d = DisplayUtils.m4892d(context);
        f9484a.getClass();
        int i11 = (int) (fM4892d / context.getResources().getDisplayMetrics().density);
        int iM4890b = (int) (DisplayUtils.m4890b(context) / context.getResources().getDisplayMetrics().density);
        int iM4892d = DisplayUtils.m4892d(context);
        if (i11 >= 960) {
            return (iM4892d - ((int) (840 * context.getResources().getDisplayMetrics().density))) / 2;
        }
        if (i11 < 589 || iM4890b <= 411) {
            return 0;
        }
        return (int) (((double) iM4892d) * 0.07d);
    }
}
