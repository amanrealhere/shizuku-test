package com.samsung.android.app.smartcapture.screenrecorder.view;

import android.content.Context;
import android.graphics.Rect;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper$WindowManager$LayoutParams;

/* JADX INFO: loaded from: classes.dex */
public class RecordedAreaBoundary {

    /* JADX INFO: renamed from: a */
    public final Context f14646a;

    /* JADX INFO: renamed from: b */
    public View f14647b;

    /* JADX INFO: renamed from: c */
    public WindowManager f14648c;

    public RecordedAreaBoundary(ContextThemeWrapper contextThemeWrapper) {
        this.f14646a = contextThemeWrapper;
    }

    /* JADX INFO: renamed from: a */
    public final void m7265a() {
        Context context = this.f14646a;
        this.f14647b = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.screen_recorder_flex_boundary, (ViewGroup) null);
        Rect rectM6336r = DeviceUtils.m6336r(context);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(rectM6336r.width(), rectM6336r.height() / 2, DeviceUtils.m6286K("TYPE_SCREENSHOT"), 536, -3);
        SepWrapper$WindowManager$LayoutParams.m6677a(layoutParams, -2147352576);
        layoutParams.layoutInDisplayCutoutMode = 1;
        layoutParams.gravity = 8388659;
        layoutParams.x = 0;
        layoutParams.y = 0;
        WindowManager windowManager = (WindowManager) context.getApplicationContext().getSystemService("window");
        this.f14648c = windowManager;
        windowManager.addView(this.f14647b, layoutParams);
    }
}
