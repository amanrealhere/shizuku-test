package com.samsung.android.app.smartcapture.aiassist.util;

import android.app.Activity;
import android.app.ActivityOptions;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.os.Bundle;
import com.samsung.android.app.sdk.deepsky.objectcapture.controller.DesignStudioLauncher;
import com.samsung.android.feature.SemFloatingFeature;
import java.util.List;
import kotlin.Metadata;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/util/PopOverUtils;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PopOverUtils {

    /* JADX INFO: renamed from: a */
    public static final PopOverUtils f12447a = new PopOverUtils();

    private PopOverUtils() {
    }

    /* JADX INFO: renamed from: a */
    public static Bundle m6099a(PopOverUtils popOverUtils, Activity activity, int i11, int i12) {
        List listM21661P;
        int i13;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        String string;
        popOverUtils.getClass();
        try {
            PackageInfo packageInfo = activity.getPackageManager().getPackageInfo(DesignStudioLauncher.SKETCHBOOK_PACKAGE_NAME, 128);
            listM21661P = (packageInfo == null || (applicationInfo = packageInfo.applicationInfo) == null || (bundle = applicationInfo.metaData) == null || (string = bundle.getString("popoverToolkitSize")) == null) ? null : AbstractC12165o.m21661P(string, new String[]{","}, 6);
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (listM21661P == null || listM21661P.isEmpty()) {
            return null;
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        Point[] pointArr = new Point[2];
        boolean z9 = SemFloatingFeature.getInstance().getBoolean("SEC_FLOATING_FEATURE_FRAMEWORK_SUPPORT_FOLDABLE_TYPE_FOLD");
        int i14 = 4;
        int i15 = Integer.parseInt((String) (z9 ? listM21661P.get(0) : listM21661P.get(4)));
        int i16 = Integer.parseInt((String) (z9 ? listM21661P.get(1) : listM21661P.get(5)));
        int i17 = Integer.parseInt((String) (z9 ? listM21661P.get(2) : listM21661P.get(6)));
        int i18 = Integer.parseInt((String) (z9 ? listM21661P.get(3) : listM21661P.get(7)));
        iArr[1] = i15;
        iArr[0] = i15;
        iArr2[1] = i16;
        iArr2[0] = i16;
        Point point = new Point(i17, i18);
        pointArr[1] = point;
        pointArr[0] = point;
        int[] iArr3 = new int[2];
        int i19 = activity.getResources().getDisplayMetrics().widthPixels;
        int i21 = activity.getResources().getDisplayMetrics().heightPixels;
        if (i12 > 0 && i12 < i21 / 3) {
            i14 = 1;
        } else if (i12 <= 0 || i12 >= (i21 * 2) / 3) {
            i14 = 2;
        }
        if (i11 <= 0 || i11 >= i19 / 3) {
            i13 = (i11 <= 0 || i11 >= (i19 * 2) / 3) ? 32 : 64;
        } else {
            i13 = 16;
        }
        int i22 = i13 | i14;
        iArr3[1] = i22;
        iArr3[0] = i22;
        ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
        activityOptionsMakeBasic.semSetPopOverOptions(iArr, iArr2, pointArr, iArr3);
        return activityOptionsMakeBasic.toBundle();
    }
}
