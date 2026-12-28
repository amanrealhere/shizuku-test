package com.samsung.android.app.smartcapture.baseutil.view;

import android.content.Context;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract class EdgePanelUtils {
    /* JADX INFO: renamed from: a */
    public static int m6730a(Context context, Float f11) {
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.edge_panel_top_bottom_margin);
        int iHeight = DeviceUtils.m6336r(context).height() - (StatusBarUtils.m6748a(context) + context.getResources().getDimensionPixelSize(R.dimen.edge_panel_activity_action_bar_height));
        int identifier = context.getResources().getIdentifier("navigation_bar_frame_height", "dimen", "android");
        return (int) (((f11.floatValue() * ((iHeight - (identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0)) - dimensionPixelSize)) / 100.0f) + 0.5f);
    }
}
