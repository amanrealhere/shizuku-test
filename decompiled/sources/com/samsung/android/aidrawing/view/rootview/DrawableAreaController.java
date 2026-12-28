package com.samsung.android.aidrawing.view.rootview;

import android.content.Context;
import android.widget.FrameLayout;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.common.utils.BarHeightFactory;
import com.samsung.android.aidrawing.common.utils.DisplayUtils;
import com.samsung.android.aidrawing.databinding.AiDrawingBodyLayoutBinding;
import com.samsung.android.aidrawing.view.ImageLocationInfo;
import com.samsung.android.aidrawing.view.SpenNoteDocSizeInfo;
import com.samsung.android.aidrawing.view.size.AreaSizeProvider;
import com.samsung.android.aidrawing.view.size.PageImageParams;
import com.samsung.android.aidrawing.view.spen.SpenDrawingView;
import com.samsung.android.app.smartcapture.R;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/rootview/DrawableAreaController;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class DrawableAreaController {

    /* JADX INFO: renamed from: a */
    public final Context f9748a;

    /* JADX INFO: renamed from: b */
    public final AiDrawingBodyLayoutBinding f9749b;

    /* JADX INFO: renamed from: c */
    public final PageImageParams f9750c;

    /* JADX INFO: renamed from: d */
    public final LoggerBase f9751d;

    /* JADX INFO: renamed from: e */
    public final AreaSizeProvider f9752e;

    public DrawableAreaController(Context context, AiDrawingBodyLayoutBinding binding, PageImageParams pageImageParams) {
        AbstractC6405j.m14278f(binding, "binding");
        AbstractC6405j.m14278f(pageImageParams, "pageImageParams");
        this.f9748a = context;
        this.f9749b = binding;
        this.f9750c = pageImageParams;
        Logger.f8663a.getClass();
        this.f9751d = Logger.Companion.m4849a("DrawableAreaController");
        this.f9752e = new AreaSizeProvider(context);
    }

    /* JADX INFO: renamed from: a */
    public final void m5095a(SpenNoteDocSizeInfo docSize) {
        AbstractC6405j.m14278f(docSize, "docSize");
        AiDrawingBodyLayoutBinding aiDrawingBodyLayoutBinding = this.f9749b;
        SpenDrawingView spenDrawingView = aiDrawingBodyLayoutBinding.f8783x2;
        FrameLayout frameLayout = aiDrawingBodyLayoutBinding.f8785z2;
        spenDrawingView.setBackground(null);
        if (aiDrawingBodyLayoutBinding.f8783x2.m5142l()) {
            this.f9751d.m4853d("updateSgeDrawableAreaSize invalid view", new Object[0]);
            return;
        }
        DisplayUtils.f8715a.getClass();
        if (!DisplayUtils.m4895g()) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.setMargins(0, this.f9750c.mo5119h(), 0, 0);
            frameLayout.setLayoutParams(layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        AreaSizeProvider areaSizeProvider = this.f9752e;
        areaSizeProvider.getClass();
        Context context = areaSizeProvider.f9785a;
        int iM4890b = ((DisplayUtils.m4890b(context) - ((context.getResources().getDimensionPixelSize(R.dimen.ai_drawing_indicator_bottom_margin) + context.getResources().getDimensionPixelSize(R.dimen.ai_drawing_indicator_height)) + AbstractC6317a.m14160d(context, R.dimen.ai_drawing_button_layout_size, BarHeightFactory.m4868a(BarHeightFactory.f8695a, context, false, false, null, 30).mo4876h()))) - docSize.f9531b) / 2;
        FlowFactory.f8474a.getClass();
        layoutParams2.setMargins(0, iM4890b - ((int) ((ImageLocationInfo) FlowFactory.f8475b.f8632Q.f8605p.f21943a.getValue()).f9523d), 0, 0);
        frameLayout.setLayoutParams(layoutParams2);
    }
}
