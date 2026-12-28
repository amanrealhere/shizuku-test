package com.samsung.android.app.smartcapture.screenrecorder.view;

import af.ViewOnClickListenerC0248f;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Region;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.reflections.ReflectionContainer;
import com.samsung.android.app.smartcapture.baseutil.reflections.ReflectionViewContainer;
import com.samsung.android.app.smartcapture.baseutil.reflections.ViewTreeObserverOnComputeInternalInsetsListenerReflection;
import com.samsung.android.app.smartcapture.baseutil.reflections.ViewTreeObserverReflection;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper$WindowManager$LayoutParams;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import com.samsung.android.app.smartcapture.screenrecorder.util.ContextUtil;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;
import com.samsung.android.app.smartcapture.screenrecorder.util.ScreenRecorderUtils;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p449t.C9606d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenrecorder/view/CountdownView;", "", "Companion", "screenrecorder_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CountdownView {

    /* JADX INFO: renamed from: q */
    public static final /* synthetic */ int f14466q = 0;

    /* JADX INFO: renamed from: a */
    public final Context f14467a;

    /* JADX INFO: renamed from: b */
    public WindowManager f14468b;

    /* JADX INFO: renamed from: c */
    public View f14469c;

    /* JADX INFO: renamed from: d */
    public View f14470d;

    /* JADX INFO: renamed from: e */
    public TextView f14471e;

    /* JADX INFO: renamed from: f */
    public ProgressBar f14472f;

    /* JADX INFO: renamed from: g */
    public View f14473g;

    /* JADX INFO: renamed from: h */
    public Button f14474h;

    /* JADX INFO: renamed from: i */
    public View f14475i;

    /* JADX INFO: renamed from: j */
    public View f14476j;

    /* JADX INFO: renamed from: k */
    public FloatingButtonViewListener f14477k;

    /* JADX INFO: renamed from: l */
    public int f14478l;

    /* JADX INFO: renamed from: m */
    public int f14479m;

    /* JADX INFO: renamed from: n */
    public boolean f14480n;

    /* JADX INFO: renamed from: o */
    public boolean f14481o;

    /* JADX INFO: renamed from: p */
    public final CountdownView$mComputeListenerReflection$1 f14482p;

    @Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenrecorder/view/CountdownView$Companion;", "", "<init>", "()V", "TAG", "", "INIT_COUNT_DOWN_LAYOUT_ANIMATION_DURATION", "", "HIDE_COUNT_DOWN_LAYOUT_ANIMATION_DURATION", "HIDE_COUNT_DOWN_LAYOUT_ANIMATION_OFFSET", "SHOW_COUNT_ANIMATION_DURATION", "HIDE_COUNT_ANIMATION_DURATION", "COUNTDOWN_TOP_MARGIN_RATIO_FULL_SCREEN", "", "COUNTDOWN_TOP_MARGIN_RATIO_COVER_SCREEN", "screenrecorder_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.samsung.android.app.smartcapture.screenrecorder.view.CountdownView$mComputeListenerReflection$1] */
    public CountdownView(ContextThemeWrapper context) {
        AbstractC6405j.m14278f(context, "context");
        this.f14467a = context;
        this.f14482p = new ViewTreeObserverOnComputeInternalInsetsListenerReflection() { // from class: com.samsung.android.app.smartcapture.screenrecorder.view.CountdownView$mComputeListenerReflection$1
            @Override // com.samsung.android.app.smartcapture.baseutil.reflections.ViewTreeObserverOnComputeInternalInsetsListenerReflection
            /* JADX INFO: renamed from: a */
            public final void mo6601a(Object info) {
                AbstractC6405j.m14278f(info, "info");
                ReflectionContainer.m6591a().m6597h(info);
                ReflectionContainer.m6591a().m6600k(info);
                Region regionM6598i = ReflectionContainer.m6591a().m6598i(info);
                if (regionM6598i != null) {
                    Rect rect = new Rect();
                    CountdownView countdownView = this.f14483d;
                    View view = countdownView.f14470d;
                    if (view == null) {
                        AbstractC6405j.m14283k("countdownLayout");
                        throw null;
                    }
                    if (view.getVisibility() == 0) {
                        View view2 = countdownView.f14470d;
                        if (view2 == null) {
                            AbstractC6405j.m14283k("countdownLayout");
                            throw null;
                        }
                        int x2 = (int) view2.getX();
                        View view3 = countdownView.f14470d;
                        if (view3 == null) {
                            AbstractC6405j.m14283k("countdownLayout");
                            throw null;
                        }
                        int y6 = (int) view3.getY();
                        View view4 = countdownView.f14470d;
                        if (view4 == null) {
                            AbstractC6405j.m14283k("countdownLayout");
                            throw null;
                        }
                        float x5 = view4.getX();
                        View view5 = countdownView.f14470d;
                        if (view5 == null) {
                            AbstractC6405j.m14283k("countdownLayout");
                            throw null;
                        }
                        int width = (int) (x5 + view5.getWidth());
                        View view6 = countdownView.f14470d;
                        if (view6 == null) {
                            AbstractC6405j.m14283k("countdownLayout");
                            throw null;
                        }
                        float y11 = view6.getY();
                        View view7 = countdownView.f14470d;
                        if (view7 == null) {
                            AbstractC6405j.m14283k("countdownLayout");
                            throw null;
                        }
                        rect.set(x2, y6, width, (int) (y11 + view7.getHeight()));
                    }
                    regionM6598i.union(rect);
                }
                ReflectionContainer.m6591a().m6599j(info, ReflectionContainer.m6591a().f13344e);
            }
        };
        if (ScreenRecorderUtils.m7200f()) {
            this.f14467a = new C9606d(ContextUtil.m7172a(context, DeviceUtils.m6286K("TYPE_SCREENSHOT")), R.style.AppTheme);
        }
        Rect rectM6336r = DeviceUtils.m6336r(this.f14467a);
        this.f14478l = rectM6336r != null ? rectM6336r.height() : 0;
        this.f14479m = rectM6336r != null ? rectM6336r.width() : 0;
    }

    /* JADX INFO: renamed from: a */
    public final void m7217a() {
        int i11;
        int i12;
        int i13;
        int i14 = this.f14481o ? this.f14478l / 2 : this.f14478l;
        int i15 = this.f14479m / 2;
        if (!ScreenRecorderUtils.m7206l()) {
            if (this.f14481o || DeviceUtils.m6307c0(this.f14467a)) {
                i11 = i14 / 2;
            } else {
                i12 = (int) (i14 * 0.3f);
                i13 = m7218b().y / 2;
            }
            m7221e(i15, i11);
        }
        i12 = (int) (i14 * 0.22f);
        i13 = m7218b().y / 2;
        i11 = i13 + i12;
        m7221e(i15, i11);
    }

    /* JADX INFO: renamed from: b */
    public final Point m7218b() {
        Point point = new Point(0, 0);
        View view = this.f14470d;
        if (view == null) {
            AbstractC6405j.m14283k("countdownLayout");
            throw null;
        }
        view.measure(0, 0);
        View view2 = this.f14470d;
        if (view2 == null) {
            AbstractC6405j.m14283k("countdownLayout");
            throw null;
        }
        point.x = view2.getMeasuredWidth();
        View view3 = this.f14470d;
        if (view3 != null) {
            point.y = view3.getMeasuredHeight();
            return point;
        }
        AbstractC6405j.m14283k("countdownLayout");
        throw null;
    }

    /* JADX INFO: renamed from: c */
    public final void m7219c() {
        Context context = this.f14467a;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.screen_recorder_countdown_view, (ViewGroup) null);
        AbstractC6405j.m14277e(viewInflate, "inflate(...)");
        this.f14469c = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.countdown_layout);
        AbstractC6405j.m14277e(viewFindViewById, "findViewById(...)");
        this.f14470d = viewFindViewById;
        View view = this.f14469c;
        if (view == null) {
            AbstractC6405j.m14283k("countdownRoot");
            throw null;
        }
        View viewFindViewById2 = view.findViewById(R.id.countdown_text);
        AbstractC6405j.m14277e(viewFindViewById2, "findViewById(...)");
        this.f14471e = (TextView) viewFindViewById2;
        View view2 = this.f14469c;
        if (view2 == null) {
            AbstractC6405j.m14283k("countdownRoot");
            throw null;
        }
        View viewFindViewById3 = view2.findViewById(R.id.countdown_progress);
        AbstractC6405j.m14277e(viewFindViewById3, "findViewById(...)");
        this.f14472f = (ProgressBar) viewFindViewById3;
        View view3 = this.f14469c;
        if (view3 == null) {
            AbstractC6405j.m14283k("countdownRoot");
            throw null;
        }
        View viewFindViewById4 = view3.findViewById(R.id.countdown_background_blur);
        AbstractC6405j.m14277e(viewFindViewById4, "findViewById(...)");
        this.f14473g = viewFindViewById4;
        View view4 = this.f14469c;
        if (view4 == null) {
            AbstractC6405j.m14283k("countdownRoot");
            throw null;
        }
        View viewFindViewById5 = view4.findViewById(R.id.skip_countdown_button_background_blur);
        AbstractC6405j.m14277e(viewFindViewById5, "findViewById(...)");
        this.f14475i = viewFindViewById5;
        View view5 = this.f14469c;
        if (view5 == null) {
            AbstractC6405j.m14283k("countdownRoot");
            throw null;
        }
        View viewFindViewById6 = view5.findViewById(R.id.skip_countdown_button);
        AbstractC6405j.m14277e(viewFindViewById6, "findViewById(...)");
        this.f14474h = (Button) viewFindViewById6;
        View view6 = this.f14469c;
        if (view6 == null) {
            AbstractC6405j.m14283k("countdownRoot");
            throw null;
        }
        View viewFindViewById7 = view6.findViewById(R.id.recorder_countdown_dim);
        AbstractC6405j.m14277e(viewFindViewById7, "findViewById(...)");
        this.f14476j = viewFindViewById7;
        ProgressBar progressBar = this.f14472f;
        if (progressBar == null) {
            AbstractC6405j.m14283k("countdownProgressBar");
            throw null;
        }
        progressBar.setLayoutDirection(1);
        View view7 = this.f14469c;
        if (view7 == null) {
            AbstractC6405j.m14283k("countdownRoot");
            throw null;
        }
        view7.setLayoutDirection(0);
        View view8 = this.f14473g;
        if (view8 == null) {
            AbstractC6405j.m14283k("countdownBackgroundBlur");
            throw null;
        }
        float dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.screen_recorder_countdown_background_blur_radius);
        int color = context.getColor(R.color.screen_recorder_countdown_background_blur_color);
        int color2 = context.getColor(R.color.screen_recorder_countdown_background_blur_not_supported_color);
        boolean z9 = Rune.f13085s;
        if (z9) {
            ViewHelper.m6760g(view8, dimensionPixelSize, color);
        } else {
            view8.setBackground(ViewHelper.m6756c(dimensionPixelSize, color2));
        }
        View view9 = this.f14475i;
        if (view9 == null) {
            AbstractC6405j.m14283k("scdButtonBackgroundBlur");
            throw null;
        }
        float dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.screen_recorder_skip_countdown_button_background_radius);
        int color3 = context.getColor(R.color.screen_recorder_skip_countdown_background_color);
        int color4 = context.getColor(R.color.screen_recorder_countdown_background_blur_not_supported_color);
        if (z9) {
            ViewHelper.m6760g(view9, dimensionPixelSize2, color3);
        } else {
            view9.setBackground(ViewHelper.m6756c(dimensionPixelSize2, color4));
        }
        if (ScreenRecorderUtils.m7206l()) {
            float f11 = context.getResources().getConfiguration().fontScale;
            int dimensionPixelSize3 = context.getResources().getDimensionPixelSize(R.dimen.screen_recorder_skip_countdown_button_text_size);
            if (f11 > 1.3f) {
                Button button = this.f14474h;
                if (button == null) {
                    AbstractC6405j.m14283k("skipCountdownButton");
                    throw null;
                }
                button.setTextSize(0, (float) Math.floor(Math.ceil(dimensionPixelSize3 / f11) * ((double) 1.3f)));
            }
        }
        Button button2 = this.f14474h;
        if (button2 == null) {
            AbstractC6405j.m14283k("skipCountdownButton");
            throw null;
        }
        button2.setOnClickListener(new ViewOnClickListenerC0248f(21, this));
        Object systemService = context.getSystemService("window");
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        WindowManager windowManager = (WindowManager) systemService;
        this.f14468b = windowManager;
        View view10 = this.f14469c;
        if (view10 == null) {
            AbstractC6405j.m14283k("countdownRoot");
            throw null;
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, DeviceUtils.m6286K("TYPE_SCREENSHOT"), 136, -3);
        layoutParams.layoutInDisplayCutoutMode = 3;
        layoutParams.gravity = 8388659;
        layoutParams.x = 0;
        layoutParams.y = 0;
        SepWrapper$WindowManager$LayoutParams.m6677a(layoutParams, SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH);
        windowManager.addView(view10, layoutParams);
        Log.m7178d("CountdownView", "added countdown view");
        this.f14480n = true;
        Object obj = this.f14482p.f13334c;
        ViewTreeObserverReflection viewTreeObserverReflectionM6594a = ReflectionViewContainer.m6594a();
        View view11 = this.f14469c;
        if (view11 != null) {
            viewTreeObserverReflectionM6594a.m6602h(view11.getViewTreeObserver(), obj);
        } else {
            AbstractC6405j.m14283k("countdownRoot");
            throw null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m7220d() {
        if (this.f14480n) {
            WindowManager windowManager = this.f14468b;
            if (windowManager == null) {
                AbstractC6405j.m14283k("windowManager");
                throw null;
            }
            View view = this.f14469c;
            if (view == null) {
                AbstractC6405j.m14283k("countdownRoot");
                throw null;
            }
            windowManager.removeView(view);
            this.f14480n = false;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m7221e(int i11, int i12) {
        View view = this.f14470d;
        if (view == null) {
            AbstractC6405j.m14283k("countdownLayout");
            throw null;
        }
        view.measure(0, 0);
        View view2 = this.f14470d;
        if (view2 == null) {
            AbstractC6405j.m14283k("countdownLayout");
            throw null;
        }
        int measuredWidth = view2.getMeasuredWidth();
        View view3 = this.f14470d;
        if (view3 == null) {
            AbstractC6405j.m14283k("countdownLayout");
            throw null;
        }
        int i13 = i11 - (measuredWidth / 2);
        int measuredHeight = i12 - (view3.getMeasuredHeight() / 2);
        View view4 = this.f14470d;
        if (view4 == null) {
            AbstractC6405j.m14283k("countdownLayout");
            throw null;
        }
        view4.setX(i13);
        View view5 = this.f14470d;
        if (view5 != null) {
            view5.setY(measuredHeight);
        } else {
            AbstractC6405j.m14283k("countdownLayout");
            throw null;
        }
    }
}
