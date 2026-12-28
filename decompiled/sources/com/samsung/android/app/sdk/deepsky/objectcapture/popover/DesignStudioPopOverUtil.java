package com.samsung.android.app.sdk.deepsky.objectcapture.popover;

import android.app.Activity;
import android.app.ActivityOptions;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.SemSystemProperties;
import android.view.Display;
import android.view.View;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.sdk.deepsky.objectcapture.logger.LibLogger;
import com.samsung.android.feature.SemFloatingFeature;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p257k3.AbstractC6317a;
import p522w9.AbstractC11248pe;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import si.C9453a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010 \u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\"J\u001a\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010!\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010&J\u0018\u0010'\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010(2\u0006\u0010!\u001a\u00020\"H\u0002J\u001a\u0010)\u001a\u00020\t2\u0006\u0010!\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010&H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0019\u0010\u001bR\u001b\u0010\u001e\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001b¨\u0006*"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/popover/DesignStudioPopOverUtil;", "", "<init>", "()V", "TAG", "", "SKETCHBOOK_PACKAGE_NAME", "META_POPOVER_TOOLKIT_SIZE", "WIDTH_FOLD", "", "HEIGHT_FOLD", "END_MARGIN_FOLD", "TOP_MARGIN_FOLD", "WIDTH_TABLET", "HEIGHT_TABLET", "END_MARGIN_TABLET", "TOP_MARGIN_TABLET", "SIZE_COUNT", "POSITION_LANDSCAPE", "POSITION_PORTRAIT", "THRESHOLD_FOR_LARGE_SCREEN_DP", "FLAG_EXTERNAL_DESKTOP_WINDOWING", "PROPERTY_BUILD_CHARACTERISTICS", "CHARACTERISTICS_DESKTOP", DesignStudioPopOverUtil.SEC_FLOATING_FEATURE_FRAMEWORK_SUPPORT_FOLDABLE_TYPE_FOLD, "isDesktopDevice", "", "()Z", "isDesktopDevice$delegate", "Lkotlin/Lazy;", "isFoldDevice", "isFoldDevice$delegate", "canSupportPopOver", "activity", "Landroid/app/Activity;", "getPopOverOptions", "Landroid/os/Bundle;", "anchorRectOnWindow", "Landroid/graphics/Rect;", "getToolkitSize", "", "getAnchorPosition", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class DesignStudioPopOverUtil {
    private static final String CHARACTERISTICS_DESKTOP = "desktop";
    private static final int END_MARGIN_FOLD = 2;
    private static final int END_MARGIN_TABLET = 6;
    private static final int FLAG_EXTERNAL_DESKTOP_WINDOWING = 131072;
    private static final int HEIGHT_FOLD = 1;
    private static final int HEIGHT_TABLET = 5;
    private static final String META_POPOVER_TOOLKIT_SIZE = "popoverToolkitSize";
    private static final int POSITION_LANDSCAPE = 0;
    private static final int POSITION_PORTRAIT = 1;
    private static final String PROPERTY_BUILD_CHARACTERISTICS = "ro.build.characteristics";
    private static final String SEC_FLOATING_FEATURE_FRAMEWORK_SUPPORT_FOLDABLE_TYPE_FOLD = "SEC_FLOATING_FEATURE_FRAMEWORK_SUPPORT_FOLDABLE_TYPE_FOLD";
    private static final int SIZE_COUNT = 8;
    private static final String SKETCHBOOK_PACKAGE_NAME = "com.samsung.android.app.sketchbook";
    private static final String TAG = "DesignStudioPopOverUtil";
    private static final int THRESHOLD_FOR_LARGE_SCREEN_DP = 600;
    private static final int TOP_MARGIN_FOLD = 3;
    private static final int TOP_MARGIN_TABLET = 7;
    private static final int WIDTH_FOLD = 0;
    private static final int WIDTH_TABLET = 4;
    public static final DesignStudioPopOverUtil INSTANCE = new DesignStudioPopOverUtil();

    /* JADX INFO: renamed from: isDesktopDevice$delegate, reason: from kotlin metadata */
    private static final Lazy isDesktopDevice = AbstractC11248pe.m20529b(new C9453a(28));

    /* JADX INFO: renamed from: isFoldDevice$delegate, reason: from kotlin metadata */
    private static final Lazy isFoldDevice = AbstractC11248pe.m20529b(new C9453a(29));

    private DesignStudioPopOverUtil() {
    }

    private final int getAnchorPosition(Activity activity, Rect anchorRectOnWindow) {
        int i11;
        int i12;
        View decorView = activity.getWindow().getDecorView();
        AbstractC6405j.m14277e(decorView, "getDecorView(...)");
        int width = decorView.getWidth();
        int height = decorView.getHeight();
        int iCenterX = anchorRectOnWindow != null ? anchorRectOnWindow.centerX() : width / 2;
        int iCenterY = anchorRectOnWindow != null ? anchorRectOnWindow.centerY() : height / 2;
        if (iCenterY < height / 3) {
            i11 = 1;
        } else {
            i11 = iCenterY < (height * 2) / 3 ? 4 : 2;
        }
        if (iCenterX < width / 3) {
            i12 = 16;
        } else {
            i12 = iCenterX < (width * 2) / 3 ? 64 : 32;
        }
        return i11 | i12;
    }

    private final List<Integer> getToolkitSize(Activity activity) {
        String string;
        ArrayList arrayList;
        try {
            Bundle bundle = activity.getPackageManager().getApplicationInfo("com.samsung.android.app.sketchbook", 128).metaData;
            string = bundle != null ? bundle.getString(META_POPOVER_TOOLKIT_SIZE) : null;
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (string != null) {
            List listM21661P = AbstractC12165o.m21661P(string, new String[]{","}, 6);
            arrayList = new ArrayList(AbstractC7333p.m15774d(listM21661P, 10));
            Iterator it = listM21661P.iterator();
            while (it.hasNext()) {
                Integer numM21695p = AbstractC12172v.m21695p(AbstractC12165o.m21669X((String) it.next()).toString());
                if (numM21695p == null) {
                    return null;
                }
                arrayList.add(numM21695p);
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null && arrayList.size() >= 8) {
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (((Number) it2.next()).intValue() < 0) {
                    }
                }
                if (((Number) arrayList.get(0)).intValue() != 0) {
                    return arrayList;
                }
            } else if (((Number) arrayList.get(0)).intValue() != 0 && ((Number) arrayList.get(1)).intValue() != 0 && ((Number) arrayList.get(4)).intValue() != 0 && ((Number) arrayList.get(5)).intValue() != 0) {
                return arrayList;
            }
        }
        LibLogger.m5253w(TAG, "getToolkitSize: invalid popoverToolkitSize = " + string);
        return null;
    }

    private final boolean isDesktopDevice() {
        return ((Boolean) isDesktopDevice.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isDesktopDevice_delegate$lambda$0() {
        try {
            String str = SemSystemProperties.get(PROPERTY_BUILD_CHARACTERISTICS);
            AbstractC6405j.m14277e(str, "get(...)");
            return AbstractC12165o.m21672s(str, CHARACTERISTICS_DESKTOP, false);
        } catch (Throwable th2) {
            LibLogger.m5250e(TAG, "isDesktopDevice error : " + th2.getMessage());
            return false;
        }
    }

    private final boolean isFoldDevice() {
        return ((Boolean) isFoldDevice.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isFoldDevice_delegate$lambda$1() {
        try {
            return SemFloatingFeature.getInstance().getBoolean(SEC_FLOATING_FEATURE_FRAMEWORK_SUPPORT_FOLDABLE_TYPE_FOLD);
        } catch (Throwable th2) {
            LibLogger.m5250e(TAG, "isFoldDevice error : " + th2.getMessage());
            return false;
        }
    }

    public final boolean canSupportPopOver(Activity activity) {
        Display display;
        AbstractC6405j.m14278f(activity, "activity");
        if (isDesktopDevice()) {
            return true;
        }
        try {
            display = activity.getDisplay();
        } catch (UnsupportedOperationException unused) {
            display = null;
        }
        if (display == null || (display.getFlags() & 131072) == 0) {
            return activity.getResources().getConfiguration().smallestScreenWidthDp >= 600 && !activity.isInMultiWindowMode();
        }
        return true;
    }

    public final Bundle getPopOverOptions(Activity activity, Rect anchorRectOnWindow) {
        AbstractC6405j.m14278f(activity, "activity");
        List<Integer> toolkitSize = getToolkitSize(activity);
        if (toolkitSize == null) {
            return null;
        }
        boolean zIsFoldDevice = isFoldDevice();
        int iIntValue = (zIsFoldDevice ? toolkitSize.get(0) : toolkitSize.get(4)).intValue();
        int iIntValue2 = toolkitSize.get(zIsFoldDevice ? 1 : 5).intValue();
        int iIntValue3 = (zIsFoldDevice ? toolkitSize.get(2) : toolkitSize.get(6)).intValue();
        int iIntValue4 = toolkitSize.get(zIsFoldDevice ? 3 : 7).intValue();
        int[] iArr = new int[2];
        for (int i11 = 0; i11 < 2; i11++) {
            iArr[i11] = iIntValue;
        }
        int[] iArr2 = new int[2];
        for (int i12 = 0; i12 < 2; i12++) {
            iArr2[i12] = iIntValue2;
        }
        Point[] pointArr = {new Point(iIntValue3, iIntValue4), new Point(iIntValue3, iIntValue4)};
        int anchorPosition = getAnchorPosition(activity, anchorRectOnWindow);
        int[] iArr3 = new int[2];
        for (int i13 = 0; i13 < 2; i13++) {
            iArr3[i13] = anchorPosition;
        }
        StringBuilder sbM8502s = AbstractC2834b.m8502s("getPopOverOptions: ", "x", ", margin = (", iIntValue, iIntValue2);
        AbstractC6317a.m14178v(sbM8502s, iIntValue3, ArcCommonLog.TAG_COMMA, iIntValue4, "), fold = ");
        sbM8502s.append(zIsFoldDevice);
        sbM8502s.append(", position = ");
        sbM8502s.append(anchorPosition);
        LibLogger.m5252i(TAG, sbM8502s.toString());
        try {
            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
            activityOptionsMakeBasic.semSetPopOverOptions(iArr, iArr2, pointArr, iArr3);
            return activityOptionsMakeBasic.toBundle();
        } catch (Throwable th2) {
            LibLogger.m5250e(TAG, "getPopOverOptions error : " + th2.getMessage());
            return null;
        }
    }
}
