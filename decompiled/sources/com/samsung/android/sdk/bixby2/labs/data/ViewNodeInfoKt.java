package com.samsung.android.sdk.bixby2.labs.data;

import android.graphics.Rect;
import android.view.accessibility.AccessibilityNodeInfo;
import com.samsung.android.sdk.bixby2.LogUtil;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.AbstractC6405j;
import p522w9.AbstractC11267qe;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u0016\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m14256d2 = {"TAG", "", "toViewNodeInfo", "Lcom/samsung/android/sdk/bixby2/labs/data/ViewNodeInfo;", "Landroid/view/accessibility/AccessibilityNodeInfo;", "depth", "", "bixbyappsdk_release"}, m14257k = 2, m14258mv = {1, 9, 0}, m14260xi = 48)
public final class ViewNodeInfoKt {
    private static final String TAG = "ViewNodeInfo";

    public static final ViewNodeInfo toViewNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo, int i11) {
        Object objM20541a;
        AbstractC6405j.m14278f(accessibilityNodeInfo, "<this>");
        LogUtil.m8527c(TAG, "[" + i11 + "] toViewNodeInfo");
        Rect rect = new Rect();
        accessibilityNodeInfo.getBoundsInScreen(rect);
        ArrayList arrayList = new ArrayList();
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i12);
            if (child != null) {
                try {
                    objM20541a = Boolean.valueOf(arrayList.add(toViewNodeInfo(child, i11 + 1)));
                } catch (Throwable th2) {
                    objM20541a = AbstractC11267qe.m20541a(th2);
                }
                Throwable thM14262a = Result.m14262a(objM20541a);
                if (thM14262a != null) {
                    LogUtil.m8529e(TAG, "exception : " + thM14262a);
                }
            }
        }
        boolean zIsCheckable = accessibilityNodeInfo.isCheckable();
        boolean zIsChecked = accessibilityNodeInfo.isChecked();
        CharSequence className = accessibilityNodeInfo.getClassName();
        String string = className != null ? className.toString() : null;
        boolean zIsClickable = accessibilityNodeInfo.isClickable();
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        String string2 = contentDescription != null ? contentDescription.toString() : null;
        boolean zIsEnabled = accessibilityNodeInfo.isEnabled();
        boolean zIsFocusable = accessibilityNodeInfo.isFocusable();
        boolean zIsFocused = accessibilityNodeInfo.isFocused();
        CharSequence hintText = accessibilityNodeInfo.getHintText();
        String string3 = hintText != null ? hintText.toString() : null;
        boolean zIsLongClickable = accessibilityNodeInfo.isLongClickable();
        boolean zIsSelected = accessibilityNodeInfo.isSelected();
        CharSequence text = accessibilityNodeInfo.getText();
        return new ViewNodeInfo(zIsCheckable, zIsChecked, string, zIsClickable, string2, rect, zIsEnabled, zIsFocusable, zIsFocused, string3, zIsLongClickable, zIsSelected, text != null ? text.toString() : null, !accessibilityNodeInfo.isVisibleToUser() ? 1 : 0, accessibilityNodeInfo.getChildCount(), arrayList);
    }

    public static /* synthetic */ ViewNodeInfo toViewNodeInfo$default(AccessibilityNodeInfo accessibilityNodeInfo, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 0;
        }
        return toViewNodeInfo(accessibilityNodeInfo, i11);
    }
}
