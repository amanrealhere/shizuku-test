package com.samsung.android.aidrawing.view.indicator;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.google.android.material.tabs.TabLayout;
import com.samsung.android.aidrawing.common.utils.DisplayUtils;
import com.samsung.android.aidrawing.view.util.BlurViewUtil;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.sivs.p073ai.sdkcommon.language.LlmServiceConst;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p261kb.C6349i;
import p261kb.C6352l;
import p261kb.InterfaceC6346f;
import p276l3.AbstractC6559k;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/indicator/IndicatorDelegate;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class IndicatorDelegate {

    /* JADX INFO: renamed from: a */
    public final Context f9742a;

    /* JADX INFO: renamed from: b */
    public final TabLayout f9743b;

    /* JADX INFO: renamed from: c */
    public Drawable f9744c;

    /* JADX INFO: renamed from: d */
    public Drawable f9745d;

    /* JADX INFO: renamed from: e */
    public final IndicatorDelegate$onTabSelectedListener$1 f9746e;

    /* JADX WARN: Type inference failed for: r3v3, types: [com.samsung.android.aidrawing.view.indicator.IndicatorDelegate$onTabSelectedListener$1] */
    public IndicatorDelegate(Context context, TabLayout indicator) {
        AbstractC6405j.m14278f(indicator, "indicator");
        this.f9742a = context;
        this.f9743b = indicator;
        Resources resources = context.getResources();
        ThreadLocal threadLocal = AbstractC6559k.f28705a;
        this.f9744c = resources.getDrawable(R.drawable.ai_drawing_indicator_dot_default_dark, null);
        this.f9745d = context.getResources().getDrawable(R.drawable.ai_drawing_indicator_dot_selected_dark, null);
        this.f9746e = new InterfaceC6346f() { // from class: com.samsung.android.aidrawing.view.indicator.IndicatorDelegate$onTabSelectedListener$1
            @Override // p261kb.InterfaceC6345e
            /* JADX INFO: renamed from: a */
            public final void mo5093a(C6349i c6349i) {
                C6352l c6352l;
                if (c6349i == null || (c6352l = c6349i.f27989f) == null) {
                    return;
                }
                c6352l.setBackground(this.f9747a.f9744c);
            }

            @Override // p261kb.InterfaceC6345e
            /* JADX INFO: renamed from: b */
            public final void mo5094b(C6349i c6349i) {
                C6352l c6352l;
                if (c6349i == null || (c6352l = c6349i.f27989f) == null) {
                    return;
                }
                c6352l.setBackground(this.f9747a.f9745d);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public final void m5092a() {
        DisplayUtils.f8715a.getClass();
        if (DisplayUtils.m4896h()) {
            new BlurViewUtil();
            BlurViewUtil.m5166a(this.f9743b);
            return;
        }
        BlurViewUtil blurViewUtil = new BlurViewUtil();
        Context context = this.f9742a;
        BlurViewUtil.m5167b(blurViewUtil, context, this.f9743b, LlmServiceConst.Error.Code.DEVICE_EXCEED_RATE_LIMIT, context.getResources().getDimensionPixelSize(R.dimen.ai_drawing_default_corner_radius), context.getResources().getColor(R.color.ai_drawing_indicator_background_color, null), 32);
    }
}
