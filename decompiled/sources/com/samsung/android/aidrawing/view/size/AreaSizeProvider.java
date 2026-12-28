package com.samsung.android.aidrawing.view.size;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.samsung.android.aidrawing.common.utils.BarHeightFactory;
import com.samsung.android.aidrawing.common.utils.DisplayUtils;
import com.samsung.android.app.smartcapture.R;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/size/AreaSizeProvider;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AreaSizeProvider {

    /* JADX INFO: renamed from: a */
    public final Context f9785a;

    public AreaSizeProvider(Context context) {
        this.f9785a = context;
    }

    /* JADX INFO: renamed from: a */
    public final int m5110a() {
        DisplayUtils.f8715a.getClass();
        Context context = this.f9785a;
        return DisplayUtils.m4890b(context) - ((context.getResources().getDimensionPixelSize(R.dimen.ai_drawing_indicator_bottom_margin) + context.getResources().getDimensionPixelSize(R.dimen.ai_drawing_indicator_height)) + AbstractC6317a.m14160d(context, R.dimen.ai_drawing_button_layout_size, BarHeightFactory.m4868a(BarHeightFactory.f8695a, context, false, false, null, 30).mo4876h()));
    }

    /* JADX INFO: renamed from: b */
    public final int m5111b() {
        DisplayUtils.f8715a.getClass();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Context context = this.f9785a;
        Object systemService = context.getSystemService("window");
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        ((WindowManager) systemService).getDefaultDisplay().getRealMetrics(displayMetrics);
        int i11 = displayMetrics.heightPixels;
        BarHeightFactory barHeightFactory = BarHeightFactory.f8695a;
        return i11 - (context.getResources().getDimensionPixelSize(R.dimen.ai_drawing_viewpager_top_margin) + AbstractC6317a.m14160d(context, R.dimen.ai_drawing_button_layout_size, BarHeightFactory.m4868a(barHeightFactory, context, false, false, null, 30).mo4874f() + BarHeightFactory.m4868a(barHeightFactory, context, false, false, null, 30).mo4878j()));
    }
}
