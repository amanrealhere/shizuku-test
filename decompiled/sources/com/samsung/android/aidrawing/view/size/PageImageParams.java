package com.samsung.android.aidrawing.view.size;

import android.content.Context;
import com.samsung.android.aidrawing.common.utils.DisplayUtils;
import com.samsung.android.app.smartcapture.R;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/size/PageImageParams;", "", "FoldPageImageParams", "ClamShellPageImageParams", "FoldCoverPageImageParams", "TabletPageImageParams", "Lcom/samsung/android/aidrawing/view/size/PageImageParams$ClamShellPageImageParams;", "Lcom/samsung/android/aidrawing/view/size/PageImageParams$FoldCoverPageImageParams;", "Lcom/samsung/android/aidrawing/view/size/PageImageParams$FoldPageImageParams;", "Lcom/samsung/android/aidrawing/view/size/PageImageParams$TabletPageImageParams;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class PageImageParams {

    /* JADX INFO: renamed from: a */
    public final AreaSizeProvider f9786a;

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/size/PageImageParams$ClamShellPageImageParams;", "Lcom/samsung/android/aidrawing/view/size/PageImageParams;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class ClamShellPageImageParams extends PageImageParams {

        /* JADX INFO: renamed from: b */
        public final Context f9787b;

        public ClamShellPageImageParams(Context context) {
            super(context);
            this.f9787b = context;
        }

        @Override // com.samsung.android.aidrawing.view.size.PageImageParams
        /* JADX INFO: renamed from: a */
        public final int mo5112a() {
            DisplayUtils.f8715a.getClass();
            Context context = this.f9787b;
            int iM4892d = DisplayUtils.m4892d(context);
            return (int) context.getResources().getFraction(R.fraction.ai_drawing_small_result_image_margin_horizontal, iM4892d, iM4892d);
        }

        @Override // com.samsung.android.aidrawing.view.size.PageImageParams
        /* JADX INFO: renamed from: b */
        public final int mo5113b() {
            return this.f9786a.m5111b();
        }

        @Override // com.samsung.android.aidrawing.view.size.PageImageParams
        /* JADX INFO: renamed from: c */
        public final int mo5114c() {
            DisplayUtils.f8715a.getClass();
            return DisplayUtils.m4893e(this.f9787b);
        }

        @Override // com.samsung.android.aidrawing.view.size.PageImageParams
        /* JADX INFO: renamed from: d */
        public final int mo5115d() {
            DisplayUtils.f8715a.getClass();
            Context context = this.f9787b;
            int iM4892d = DisplayUtils.m4892d(context);
            return Math.min((int) context.getResources().getFraction(DisplayUtils.m4895g() ? R.fraction.ai_drawing_small_result_image_max_width_multi_window : R.fraction.ai_drawing_small_result_image_max_width, iM4892d, iM4892d), this.f9786a.m5110a());
        }

        @Override // com.samsung.android.aidrawing.view.size.PageImageParams
        /* JADX INFO: renamed from: e */
        public final int mo5116e() {
            DisplayUtils.f8715a.getClass();
            Context context = this.f9787b;
            int iM4893e = DisplayUtils.m4893e(context);
            return Math.min((int) context.getResources().getFraction(DisplayUtils.m4894f(context) ? R.fraction.ai_drawing_small_result_image_max_width_sge_portrait : R.fraction.ai_drawing_small_result_image_max_width_sge_landscape, iM4893e, iM4893e), this.f9786a.m5111b());
        }

        @Override // com.samsung.android.aidrawing.view.size.PageImageParams
        /* JADX INFO: renamed from: f */
        public final int mo5117f() {
            DisplayUtils.f8715a.getClass();
            Context context = this.f9787b;
            int iM4892d = DisplayUtils.m4892d(context);
            return (int) context.getResources().getFraction(R.fraction.ai_drawing_small_result_image_min_width, iM4892d, iM4892d);
        }

        @Override // com.samsung.android.aidrawing.view.size.PageImageParams
        /* JADX INFO: renamed from: g */
        public final int mo5118g() {
            DisplayUtils.f8715a.getClass();
            Context context = this.f9787b;
            int iM4893e = DisplayUtils.m4893e(context);
            return (int) context.getResources().getFraction(DisplayUtils.m4894f(context) ? R.fraction.ai_drawing_small_result_image_min_width_sge_portrait : R.fraction.ai_drawing_small_result_image_min_width_sge_landscape, iM4893e, iM4893e);
        }

        @Override // com.samsung.android.aidrawing.view.size.PageImageParams
        /* JADX INFO: renamed from: h */
        public final int mo5119h() {
            DisplayUtils.f8715a.getClass();
            if (DisplayUtils.m4895g()) {
                return 0;
            }
            Context context = this.f9787b;
            int iM4890b = DisplayUtils.m4890b(context);
            return (int) context.getResources().getFraction(R.fraction.ai_drawing_viewpager_top_margin_clam_shell, iM4890b, iM4890b);
        }

        @Override // com.samsung.android.aidrawing.view.size.PageImageParams
        /* JADX INFO: renamed from: i */
        public final int mo5120i() {
            DisplayUtils.f8715a.getClass();
            if (DisplayUtils.m4895g()) {
                return 0;
            }
            return this.f9787b.getResources().getDimensionPixelSize(R.dimen.ai_drawing_viewpager_top_margin);
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/size/PageImageParams$FoldCoverPageImageParams;", "Lcom/samsung/android/aidrawing/view/size/PageImageParams;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class FoldCoverPageImageParams extends PageImageParams {

        /* JADX INFO: renamed from: b */
        public final Context f9788b;

        public FoldCoverPageImageParams(Context context) {
            super(context);
            this.f9788b = context;
        }

        @Override // com.samsung.android.aidrawing.view.size.PageImageParams
        /* JADX INFO: renamed from: a */
        public final int mo5112a() {
            DisplayUtils.f8715a.getClass();
            Context context = this.f9788b;
            int iM4892d = DisplayUtils.m4892d(context);
            return (int) context.getResources().getFraction(R.fraction.ai_drawing_small_result_image_margin_horizontal, iM4892d, iM4892d);
        }

        @Override // com.samsung.android.aidrawing.view.size.PageImageParams
        /* JADX INFO: renamed from: b */
        public final int mo5113b() {
            return this.f9786a.m5111b();
        }

        @Override // com.samsung.android.aidrawing.view.size.PageImageParams
        /* JADX INFO: renamed from: c */
        public final int mo5114c() {
            DisplayUtils.f8715a.getClass();
            return DisplayUtils.m4893e(this.f9788b);
        }

        @Override // com.samsung.android.aidrawing.view.size.PageImageParams
        /* JADX INFO: renamed from: d */
        public final int mo5115d() {
            DisplayUtils.f8715a.getClass();
            Context context = this.f9788b;
            int iM4892d = DisplayUtils.m4892d(context);
            return Math.min((int) context.getResources().getFraction(DisplayUtils.m4895g() ? R.fraction.ai_drawing_small_result_image_max_width_multi_window : R.fraction.ai_drawing_small_result_image_max_width, iM4892d, iM4892d), this.f9786a.m5110a());
        }

        @Override // com.samsung.android.aidrawing.view.size.PageImageParams
        /* JADX INFO: renamed from: e */
        public final int mo5116e() {
            DisplayUtils.f8715a.getClass();
            Context context = this.f9788b;
            int iM4893e = DisplayUtils.m4893e(context);
            return Math.min((int) context.getResources().getFraction(DisplayUtils.m4894f(context) ? R.fraction.ai_drawing_small_result_image_max_width_sge_portrait : R.fraction.ai_drawing_small_result_image_max_width_sge_landscape, iM4893e, iM4893e), this.f9786a.m5111b());
        }

        @Override // com.samsung.android.aidrawing.view.size.PageImageParams
        /* JADX INFO: renamed from: f */
        public final int mo5117f() {
            DisplayUtils.f8715a.getClass();
            Context context = this.f9788b;
            int iM4892d = DisplayUtils.m4892d(context);
            return (int) context.getResources().getFraction(R.fraction.ai_drawing_small_result_image_min_width, iM4892d, iM4892d);
        }

        @Override // com.samsung.android.aidrawing.view.size.PageImageParams
        /* JADX INFO: renamed from: g */
        public final int mo5118g() {
            DisplayUtils.f8715a.getClass();
            Context context = this.f9788b;
            int iM4893e = DisplayUtils.m4893e(context);
            return (int) context.getResources().getFraction(DisplayUtils.m4894f(context) ? R.fraction.ai_drawing_small_result_image_min_width_sge_portrait : R.fraction.ai_drawing_small_result_image_min_width_sge_landscape, iM4893e, iM4893e);
        }

        @Override // com.samsung.android.aidrawing.view.size.PageImageParams
        /* JADX INFO: renamed from: h */
        public final int mo5119h() {
            DisplayUtils.f8715a.getClass();
            if (DisplayUtils.m4895g()) {
                return 0;
            }
            Context context = this.f9788b;
            int iM4890b = DisplayUtils.m4890b(context);
            return (int) context.getResources().getFraction(R.fraction.ai_drawing_viewpager_top_margin_clam_shell, iM4890b, iM4890b);
        }

        @Override // com.samsung.android.aidrawing.view.size.PageImageParams
        /* JADX INFO: renamed from: i */
        public final int mo5120i() {
            DisplayUtils.f8715a.getClass();
            if (DisplayUtils.m4895g()) {
                return 0;
            }
            return this.f9788b.getResources().getDimensionPixelSize(R.dimen.ai_drawing_viewpager_top_margin);
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/size/PageImageParams$FoldPageImageParams;", "Lcom/samsung/android/aidrawing/view/size/PageImageParams;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class FoldPageImageParams extends PageImageParams {

        /* JADX INFO: renamed from: b */
        public final Context f9789b;

        public FoldPageImageParams(Context context) {
            super(context);
            this.f9789b = context;
        }

        @Override // com.samsung.android.aidrawing.view.size.PageImageParams
        /* JADX INFO: renamed from: a */
        public final int mo5112a() {
            DisplayUtils.f8715a.getClass();
            Context context = this.f9789b;
            int iM4892d = DisplayUtils.m4892d(context);
            return (int) context.getResources().getFraction(R.fraction.ai_drawing_result_image_margin_horizontal, iM4892d, iM4892d);
        }

        @Override // com.samsung.android.aidrawing.view.size.PageImageParams
        /* JADX INFO: renamed from: b */
        public final int mo5113b() {
            return this.f9786a.m5111b();
        }

        @Override // com.samsung.android.aidrawing.view.size.PageImageParams
        /* JADX INFO: renamed from: c */
        public final int mo5114c() {
            DisplayUtils.f8715a.getClass();
            return DisplayUtils.m4893e(this.f9789b);
        }

        @Override // com.samsung.android.aidrawing.view.size.PageImageParams
        /* JADX INFO: renamed from: d */
        public final int mo5115d() {
            DisplayUtils.f8715a.getClass();
            Context context = this.f9789b;
            int iM4892d = DisplayUtils.m4892d(context);
            return Math.min((int) context.getResources().getFraction(DisplayUtils.m4895g() ? R.fraction.ai_drawing_result_image_max_width_multi_window : R.fraction.ai_drawing_result_image_max_width, iM4892d, iM4892d), this.f9786a.m5110a());
        }

        @Override // com.samsung.android.aidrawing.view.size.PageImageParams
        /* JADX INFO: renamed from: e */
        public final int mo5116e() {
            DisplayUtils.f8715a.getClass();
            Context context = this.f9789b;
            int iM4893e = DisplayUtils.m4893e(context);
            return Math.min((int) context.getResources().getFraction(DisplayUtils.m4894f(context) ? R.fraction.ai_drawing_result_image_max_width_sge_portrait : R.fraction.ai_drawing_result_image_max_width_sge_landscape, iM4893e, iM4893e), this.f9786a.m5111b());
        }

        @Override // com.samsung.android.aidrawing.view.size.PageImageParams
        /* JADX INFO: renamed from: f */
        public final int mo5117f() {
            DisplayUtils.f8715a.getClass();
            Context context = this.f9789b;
            int iM4892d = DisplayUtils.m4892d(context);
            return (int) context.getResources().getFraction(R.fraction.ai_drawing_result_image_min_width, iM4892d, iM4892d);
        }

        @Override // com.samsung.android.aidrawing.view.size.PageImageParams
        /* JADX INFO: renamed from: g */
        public final int mo5118g() {
            DisplayUtils.f8715a.getClass();
            Context context = this.f9789b;
            int iM4893e = DisplayUtils.m4893e(context);
            return (int) context.getResources().getFraction(DisplayUtils.m4894f(context) ? R.fraction.ai_drawing_result_image_min_width_sge_portrait : R.fraction.ai_drawing_result_image_min_width_sge_landscape, iM4893e, iM4893e);
        }

        @Override // com.samsung.android.aidrawing.view.size.PageImageParams
        /* JADX INFO: renamed from: h */
        public final int mo5119h() {
            DisplayUtils.f8715a.getClass();
            if (DisplayUtils.m4895g()) {
                return 0;
            }
            return this.f9789b.getResources().getDimensionPixelSize(R.dimen.ai_drawing_viewpager_top_margin);
        }

        @Override // com.samsung.android.aidrawing.view.size.PageImageParams
        /* JADX INFO: renamed from: i */
        public final int mo5120i() {
            DisplayUtils.f8715a.getClass();
            if (DisplayUtils.m4895g()) {
                return 0;
            }
            return this.f9789b.getResources().getDimensionPixelSize(R.dimen.ai_drawing_viewpager_top_margin);
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/size/PageImageParams$TabletPageImageParams;", "Lcom/samsung/android/aidrawing/view/size/PageImageParams;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class TabletPageImageParams extends PageImageParams {

        /* JADX INFO: renamed from: b */
        public final Context f9790b;

        public TabletPageImageParams(Context context) {
            super(context);
            this.f9790b = context;
        }

        @Override // com.samsung.android.aidrawing.view.size.PageImageParams
        /* JADX INFO: renamed from: a */
        public final int mo5112a() {
            DisplayUtils.f8715a.getClass();
            Context context = this.f9790b;
            int iM4892d = DisplayUtils.m4892d(context);
            return (int) context.getResources().getFraction(R.fraction.ai_drawing_result_image_margin_horizontal, iM4892d, iM4892d);
        }

        @Override // com.samsung.android.aidrawing.view.size.PageImageParams
        /* JADX INFO: renamed from: b */
        public final int mo5113b() {
            return this.f9786a.m5111b();
        }

        @Override // com.samsung.android.aidrawing.view.size.PageImageParams
        /* JADX INFO: renamed from: c */
        public final int mo5114c() {
            DisplayUtils.f8715a.getClass();
            return DisplayUtils.m4893e(this.f9790b);
        }

        @Override // com.samsung.android.aidrawing.view.size.PageImageParams
        /* JADX INFO: renamed from: d */
        public final int mo5115d() {
            DisplayUtils.f8715a.getClass();
            Context context = this.f9790b;
            int iM4892d = DisplayUtils.m4892d(context);
            return Math.min((int) context.getResources().getFraction(DisplayUtils.m4895g() ? R.fraction.ai_drawing_result_image_max_width_multi_window : R.fraction.ai_drawing_result_image_max_width, iM4892d, iM4892d), this.f9786a.m5110a());
        }

        @Override // com.samsung.android.aidrawing.view.size.PageImageParams
        /* JADX INFO: renamed from: e */
        public final int mo5116e() {
            DisplayUtils.f8715a.getClass();
            Context context = this.f9790b;
            int iM4893e = DisplayUtils.m4893e(context);
            return Math.min((int) context.getResources().getFraction(DisplayUtils.m4894f(context) ? R.fraction.ai_drawing_result_image_max_width_sge_portrait : R.fraction.ai_drawing_result_image_max_width_sge_landscape, iM4893e, iM4893e), this.f9786a.m5111b());
        }

        @Override // com.samsung.android.aidrawing.view.size.PageImageParams
        /* JADX INFO: renamed from: f */
        public final int mo5117f() {
            DisplayUtils.f8715a.getClass();
            Context context = this.f9790b;
            int iM4892d = DisplayUtils.m4892d(context);
            return (int) context.getResources().getFraction(R.fraction.ai_drawing_result_image_min_width, iM4892d, iM4892d);
        }

        @Override // com.samsung.android.aidrawing.view.size.PageImageParams
        /* JADX INFO: renamed from: g */
        public final int mo5118g() {
            DisplayUtils.f8715a.getClass();
            Context context = this.f9790b;
            int iM4893e = DisplayUtils.m4893e(context);
            return (int) context.getResources().getFraction(DisplayUtils.m4894f(context) ? R.fraction.ai_drawing_result_image_min_width_sge_portrait : R.fraction.ai_drawing_result_image_min_width_sge_landscape, iM4893e, iM4893e);
        }

        @Override // com.samsung.android.aidrawing.view.size.PageImageParams
        /* JADX INFO: renamed from: h */
        public final int mo5119h() {
            DisplayUtils.f8715a.getClass();
            if (DisplayUtils.m4895g()) {
                return 0;
            }
            Context context = this.f9790b;
            int iM4890b = DisplayUtils.m4890b(context);
            return (int) context.getResources().getFraction(R.fraction.ai_drawing_viewpager_top_margin_clam_shell, iM4890b, iM4890b);
        }

        @Override // com.samsung.android.aidrawing.view.size.PageImageParams
        /* JADX INFO: renamed from: i */
        public final int mo5120i() {
            DisplayUtils.f8715a.getClass();
            if (DisplayUtils.m4895g()) {
                return 0;
            }
            return this.f9790b.getResources().getDimensionPixelSize(R.dimen.ai_drawing_viewpager_top_margin);
        }
    }

    public PageImageParams(Context context) {
        this.f9786a = new AreaSizeProvider(context);
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo5112a();

    /* JADX INFO: renamed from: b */
    public abstract int mo5113b();

    /* JADX INFO: renamed from: c */
    public abstract int mo5114c();

    /* JADX INFO: renamed from: d */
    public abstract int mo5115d();

    /* JADX INFO: renamed from: e */
    public abstract int mo5116e();

    /* JADX INFO: renamed from: f */
    public abstract int mo5117f();

    /* JADX INFO: renamed from: g */
    public abstract int mo5118g();

    /* JADX INFO: renamed from: h */
    public abstract int mo5119h();

    /* JADX INFO: renamed from: i */
    public abstract int mo5120i();
}
