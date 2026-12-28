package com.samsung.android.app.smartcapture.baseutil.view;

import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.provider.Settings;
import android.view.SemBlurInfo;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.PathInterpolator;
import android.view.animation.ScaleAnimation;
import android.widget.Button;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.reflections.ReflectionUtils;
import com.samsung.android.sdk.routines.p070v3.data.result.CustomCodeBase;
import java.util.ArrayList;
import java.util.HashMap;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
public abstract class ViewHelper {
    /* JADX INFO: renamed from: a */
    public static void m6754a(View view) {
        view.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.samsung.android.app.smartcapture.baseutil.view.ViewHelper.1
            @Override // android.view.View.AccessibilityDelegate
            public final void onInitializeAccessibilityNodeInfo(View view2, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view2, accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName(Button.class.getName());
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public static void m6755b(View view, final boolean z9) {
        view.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.samsung.android.app.smartcapture.baseutil.view.ViewHelper.2
            @Override // android.view.View.AccessibilityDelegate
            public final void onInitializeAccessibilityNodeInfo(View view2, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view2, accessibilityNodeInfo);
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, view2.getResources().getText(z9 ? R.string.unselect : R.string.select)));
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public static GradientDrawable m6756c(float f11, int i11) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(i11);
        gradientDrawable.setCornerRadius(f11);
        return gradientDrawable;
    }

    /* JADX INFO: renamed from: d */
    public static void m6757d(View view) {
        view.semSetBlurInfo(null);
    }

    /* JADX INFO: renamed from: e */
    public static ScaleAnimation m6758e(long j11) {
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setInterpolator(new PathInterpolator(0.17f, 0.89f, 0.32f, 1.1f));
        scaleAnimation.setStartOffset(j11);
        scaleAnimation.setDuration(350L);
        return scaleAnimation;
    }

    /* JADX INFO: renamed from: f */
    public static void m6759f(View view, float f11, int i11, boolean z9) {
        if (Rune.f13095x && z9) {
            m6760g(view, f11, i11);
        } else {
            m6760g(view, 0.0f, i11);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m6760g(View view, float f11, int i11) {
        m6762i(view, 128, f11, i11);
    }

    /* JADX INFO: renamed from: h */
    public static void m6761h(View view, float f11, int i11, boolean z9) {
        if (z9) {
            i11 = (i11 & CustomCodeBase.CUSTOM_CODE_VALUE_MASK) | (-452984832);
        }
        m6760g(view, f11, i11);
    }

    /* JADX INFO: renamed from: i */
    public static void m6762i(View view, int i11, float f11, int i12) {
        SemBlurInfo.Builder builder = new SemBlurInfo.Builder(0);
        if (Settings.System.getInt(view.getContext().getContentResolver(), "accessibility_reduce_transparency", 0) == 1) {
            Log.m6504d("ViewHelper", "setPartialBlurForWindow: reduce transparency and blur");
            i12 |= -16777216;
        } else if (!Rune.f13085s) {
            view.setBackground(m6756c(f11, (16777215 & i12) | (-452984832)));
            return;
        }
        HashMap map = DeviceUtils.f12964a;
        view.semSetBlurInfo(builder.setRadius(i11).setBackgroundCornerRadius(f11).setBackgroundColor(i12).build());
    }

    /* JADX INFO: renamed from: j */
    public static void m6763j(Rect rect, View view) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(rect);
        m6764k(view, arrayList);
    }

    /* JADX INFO: renamed from: k */
    public static void m6764k(View view, ArrayList arrayList) {
        HashMap map = DeviceUtils.f12964a;
        Log.m6504d("ViewHelper", "setSystemGestureExclusionRects: " + arrayList);
        try {
            ReflectionUtils.m6593b(view, null, "setSystemGestureExclusionRects", arrayList);
        } catch (Exception e2) {
            AbstractC6317a.m14175s(e2, "setSystemGestureExclusionRects : e=", "ViewHelper");
        }
    }
}
