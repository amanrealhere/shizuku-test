package com.samsung.android.app.smartcapture.screenshot.toolbar.controller;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.provider.Settings;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.PathInterpolator;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.log.PerfettoTraceLogger;
import com.samsung.android.app.smartcapture.baseutil.scrollcapture.util.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import com.samsung.android.app.smartcapture.baseutil.setting.GlobalScreenshotParams;
import com.samsung.android.app.smartcapture.baseutil.view.DragDropControlUtils;
import com.samsung.android.app.smartcapture.baseutil.view.NavigationBarUtils;
import com.samsung.android.app.smartcapture.baseutil.view.RevealImageView;
import com.samsung.android.app.smartcapture.screenshot.CueAnimationLayout;
import com.samsung.android.app.smartcapture.screenshot.MainUiViewForStandAlone;
import com.samsung.android.app.smartcapture.screenshot.MultiWindowAnimationLayout;
import com.samsung.android.app.smartcapture.screenshot.ScrollCaptureUiAnimation;
import com.samsung.android.app.smartcapture.screenshot.SplitAnimationLayout;
import com.samsung.android.app.smartcapture.screenshot.toolbar.OnToolbarButtonClickListener;
import com.samsung.android.app.smartcapture.screenshot.toolbar.OnToolbarOperateListener;
import com.samsung.android.sesl.token.SeslTokenTypography;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import mh.RunnableC7272e;
import p004a3.AbstractC0073a;
import p039c.RunnableC1247i;
import p474u9.AbstractC10177l0;
import p491v.RunnableC10523f1;
import p615zj.ViewOnClickListenerC13142a;
import p615zj.ViewOnLongClickListenerC13143b;

/* JADX INFO: loaded from: classes.dex */
public class ScreenshotToolbarContainerController {

    /* JADX INFO: renamed from: A */
    public Boolean f15230A;

    /* JADX INFO: renamed from: B */
    public int f15231B;

    /* JADX INFO: renamed from: C */
    public OnToolbarButtonClickListener f15232C;

    /* JADX INFO: renamed from: a */
    public final Context f15237a;

    /* JADX INFO: renamed from: b */
    public String f15238b;

    /* JADX INFO: renamed from: c */
    public boolean f15239c;

    /* JADX INFO: renamed from: e */
    public final boolean f15241e;

    /* JADX INFO: renamed from: f */
    public boolean f15242f;

    /* JADX INFO: renamed from: g */
    public int f15243g;

    /* JADX INFO: renamed from: h */
    public int f15244h;

    /* JADX INFO: renamed from: i */
    public int f15245i;

    /* JADX INFO: renamed from: j */
    public int f15246j;

    /* JADX INFO: renamed from: m */
    public ArrayList f15249m;

    /* JADX INFO: renamed from: o */
    public final OnToolbarOperateListener f15251o;

    /* JADX INFO: renamed from: p */
    public final MainUiViewForStandAlone f15252p;

    /* JADX INFO: renamed from: q */
    public View f15253q;

    /* JADX INFO: renamed from: r */
    public View f15254r;

    /* JADX INFO: renamed from: s */
    public ImageView f15255s;

    /* JADX INFO: renamed from: t */
    public ImageView f15256t;

    /* JADX INFO: renamed from: u */
    public MultiWindowAnimationLayout f15257u;

    /* JADX INFO: renamed from: v */
    public ViewGroup f15258v;

    /* JADX INFO: renamed from: w */
    public RevealImageView f15259w;

    /* JADX INFO: renamed from: x */
    public View f15260x;

    /* JADX INFO: renamed from: y */
    public View f15261y;

    /* JADX INFO: renamed from: z */
    public ScrollCaptureUiAnimation f15262z;

    /* JADX INFO: renamed from: d */
    public boolean f15240d = true;

    /* JADX INFO: renamed from: k */
    public final Point f15247k = new Point();

    /* JADX INFO: renamed from: l */
    public GlobalScreenshotParams f15248l = null;

    /* JADX INFO: renamed from: n */
    public Boolean f15250n = Boolean.FALSE;

    /* JADX INFO: renamed from: D */
    public final ViewOnClickListenerC13142a f15233D = new ViewOnClickListenerC13142a(this, 1 == true ? 1 : 0);

    /* JADX INFO: renamed from: E */
    public final ViewOnLongClickListenerC13143b f15234E = new ViewOnLongClickListenerC13143b(0, this);

    /* JADX INFO: renamed from: F */
    public final ViewOnClickListenerC13142a f15235F = new ViewOnClickListenerC13142a(this, 2);

    /* JADX INFO: renamed from: G */
    public final ViewOnLongClickListenerC13143b f15236G = new ViewOnLongClickListenerC13143b(1 == true ? 1 : 0, this);

    public ScreenshotToolbarContainerController(Context context, MainUiViewForStandAlone mainUiViewForStandAlone, OnToolbarOperateListener onToolbarOperateListener) {
        this.f15237a = context;
        this.f15252p = mainUiViewForStandAlone;
        this.f15251o = onToolbarOperateListener;
        HashMap map = DeviceUtils.f12964a;
        this.f15241e = Settings.System.getInt(context.getContentResolver(), "pen_hovering", 0) == 1;
    }

    /* JADX INFO: renamed from: a */
    public final void m7451a() {
        if (this.f15260x != null) {
            SharedPreferences.Editor editorEdit = this.f15237a.getSharedPreferences("smart_capture_guided_tour_popup", 0).edit();
            editorEdit.putBoolean("doNotShowAgainPopup", true);
            editorEdit.apply();
            ScrollCaptureUiAnimation scrollCaptureUiAnimation = this.f15262z;
            View view = this.f15260x;
            scrollCaptureUiAnimation.getClass();
            AnimationSet animationSet = new AnimationSet(false);
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation.setInterpolator(new PathInterpolator(0.0f, 0.0f, 1.0f, 1.0f));
            alphaAnimation.setDuration(150L);
            animationSet.addAnimation(alphaAnimation);
            ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.4f, 1.0f, 0.4f, 1, 1.0f, 1, 1.0f);
            scaleAnimation.setInterpolator(new PathInterpolator(0.22f, 0.25f, 0.0f, 1.0f));
            scaleAnimation.setDuration(350L);
            animationSet.addAnimation(scaleAnimation);
            view.startAnimation(animationSet);
            view.setVisibility(4);
            this.f15260x = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final Context m7452b() {
        Context context = this.f15237a;
        return DeviceUtils.m6322k(context, context.getDisplay().getDisplayId()).createWindowContext(2038, null);
    }

    /* JADX INFO: renamed from: c */
    public final void m7453c(int i11) {
        OnToolbarOperateListener onToolbarOperateListener = this.f15251o;
        Bitmap bitmapMo7313c = onToolbarOperateListener.mo7314d() ? onToolbarOperateListener.mo7313c() : null;
        if (i11 == R.id.thumb_animation_view) {
            this.f15232C.mo7323e(bitmapMo7313c);
            return;
        }
        if (i11 == R.id.tool_button_drawing) {
            this.f15232C.mo7320b(bitmapMo7313c, null);
            return;
        }
        if (i11 == R.id.tool_button_tag) {
            this.f15232C.mo7319a(bitmapMo7313c);
            return;
        }
        if (i11 == R.id.tool_button_share) {
            this.f15232C.mo7321c(bitmapMo7313c);
        } else if (i11 == R.id.tool_button_smart_select) {
            this.f15232C.mo7324f(bitmapMo7313c);
        } else if (i11 == R.id.tool_button_delete) {
            this.f15232C.mo7322d();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m7454d(boolean z9) {
        this.f15254r.setEnabled(z9);
        this.f15255s.setEnabled(z9);
        this.f15256t.setEnabled(z9);
        Context context = this.f15237a;
        int color = z9 ? context.getColor(R.color.screenshot_toolbar_button_tint_color) : context.getColor(R.color.screenshot_toolbar_button_disabled_tint_color);
        ImageView imageView = this.f15255s;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(color, mode);
        this.f15256t.setColorFilter(color, mode);
    }

    /* JADX INFO: renamed from: e */
    public final void m7455e() {
        if (this.f15240d) {
            View view = this.f15254r;
            if (view != null) {
                view.animate().alpha(0.2f).setDuration(150L).withEndAction(new RunnableC10523f1(17, this)).start();
            }
            this.f15240d = false;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m7456f(View view) {
        String string;
        Object tag = view.getTag();
        Context context = this.f15237a;
        if (tag == null) {
            string = this.f15238b;
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(context.getFilesDir().getAbsolutePath());
            String strM19441g = AbstractC10177l0.m19441g(AbstractC0073a.m167s(sb2, File.separator, "MultiWindowCue"), "/");
            File file = new File(strM19441g);
            FileUtils.m6406h(file);
            if (!file.exists() && !file.mkdirs()) {
                Log.m6502b("FileUtils", "Failed to create multi window cue folder");
            }
            StringBuilder sbM170v = AbstractC0073a.m170v(strM19441g);
            sbM170v.append(FileUtils.m6413o(System.currentTimeMillis(), "", "jpg"));
            string = sbM170v.toString();
            if (!ImageUtils.m6479p(this.f15257u.mo7271b(view), string)) {
                return;
            }
        }
        if (new DragDropControlUtils(context, view, string).m6729a("mainUiDragUri", "image/jpeg")) {
            Intent intent = new Intent();
            intent.setClassName(context.getPackageName(), "com.samsung.android.app.smartcapture.screenshot.DragCancelForMainUiService");
            intent.putExtra("isUiDisplayedInDex", this.f15239c);
            int iM6330o = DeviceUtils.m6330o(context);
            Log.m6504d("ScreenshotToolbarContainerController", "focusedUserId : " + iM6330o);
            SepWrapper.Context.m6648b(context, intent, SepWrapper.UserHandle.m6673b(iM6330o));
            HashMap map = SamsungAnalyticsUtils.f13370a;
            SmartCaptureSamsungAnalyticsUtils.m6196b("340", "3406", "Tap&Hold");
        } else {
            Log.m6502b("ScreenshotToolbarContainerController", "DragAndDrop failed by some reasons");
        }
        this.f15251o.mo7311a(false);
    }

    /* JADX INFO: renamed from: g */
    public final void m7457g(boolean z9, MainUiViewForStandAlone mainUiViewForStandAlone) {
        Log.m6504d("ScreenshotToolbarContainerController", "startScroll :: longClick : " + z9);
        View viewFindViewById = mainUiViewForStandAlone.findViewById(R.id.scroll_capture_guided_tour_popup);
        boolean z11 = viewFindViewById != null && viewFindViewById.getVisibility() == 0;
        OnToolbarOperateListener onToolbarOperateListener = this.f15251o;
        onToolbarOperateListener.mo7318h();
        if (z11) {
            if (!z9) {
                HashMap map = SamsungAnalyticsUtils.f13370a;
                SmartCaptureSamsungAnalyticsUtils.m6200f("340");
            }
            m7451a();
        }
        if (this.f15261y.isEnabled()) {
            this.f15261y.setEnabled(false);
            ((ImageView) this.f15261y.findViewById(R.id.tool_button_smart_select_icon)).setImageAlpha(51);
        }
        this.f15258v.setVisibility(8);
        onToolbarOperateListener.mo7317g(z9);
    }

    /* JADX INFO: renamed from: h */
    public final void m7458h(Bitmap bitmap, boolean z9, long j11, boolean z11) {
        View view;
        int i11 = PerfettoTraceLogger.f13207a;
        if (DeviceUtils.m6290O()) {
            android.util.Log.d("PerfettoTraceLogger", "screenshotToolbar".concat(" end"));
        }
        Point point = this.f15247k;
        int i12 = 0;
        if (!z9 || this.f15249m.size() <= 1) {
            ScrollCaptureUiAnimation scrollCaptureUiAnimation = this.f15262z;
            RevealImageView revealImageView = this.f15259w;
            boolean z12 = this.f15242f;
            int i13 = point.y;
            scrollCaptureUiAnimation.getClass();
            ScrollCaptureUiAnimation.m7350e(revealImageView, bitmap, z12, i13, true, j11, z11);
            this.f15262z.m7351d(this.f15253q, this.f15243g, this.f15258v, j11);
            long j12 = j11 + 400;
            if (!this.f15250n.booleanValue() && (view = this.f15260x) != null) {
                this.f15262z.getClass();
                AnimationSet animationSet = new AnimationSet(false);
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation.setStartOffset(j12);
                alphaAnimation.setInterpolator(new PathInterpolator(0.0f, 0.0f, 1.0f, 1.0f));
                alphaAnimation.setDuration(150L);
                animationSet.addAnimation(alphaAnimation);
                ScaleAnimation scaleAnimation = new ScaleAnimation(0.4f, 1.0f, 0.4f, 1.0f, 1, 1.0f, 1, 1.0f);
                scaleAnimation.setInterpolator(new PathInterpolator(0.22f, 0.25f, 0.0f, 1.0f));
                scaleAnimation.setDuration(350L);
                scaleAnimation.setStartOffset(j12);
                animationSet.addAnimation(scaleAnimation);
                TranslateAnimation translateAnimation = new TranslateAnimation(view.getX(), view.getX(), view.getY() + TypedValue.applyDimension(1, 11.0f, view.getContext().getResources().getDisplayMetrics()), view.getY());
                translateAnimation.setInterpolator(new PathInterpolator(0.22f, 0.25f, 0.0f, 1.0f));
                translateAnimation.setDuration(350L);
                translateAnimation.setStartOffset(j12);
                animationSet.addAnimation(translateAnimation);
                View viewFindViewById = view.findViewById(R.id.smart_capture_guided_tour_popup_content_text);
                AlphaAnimation alphaAnimation2 = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation2.setInterpolator(new PathInterpolator(0.0f, 0.0f, 1.0f, 1.0f));
                alphaAnimation2.setStartOffset(j11 + 550);
                alphaAnimation2.setDuration(150L);
                view.startAnimation(animationSet);
                viewFindViewById.startAnimation(alphaAnimation2);
                view.setVisibility(0);
                viewFindViewById.setVisibility(0);
            }
        } else {
            boolean z13 = Rune.f13053d0;
            Context context = this.f15237a;
            if (z13) {
                ArrayList<Rect> arrayList = this.f15249m;
                if (DeviceUtils.m6299X(context)) {
                    Point pointM6332p = DeviceUtils.m6332p(context, null);
                    Insets insetsM6284I = DeviceUtils.m6284I(context, WindowInsets.Type.navigationBars() | WindowInsets.Type.systemBars(), false);
                    Rect rect = new Rect(insetsM6284I.left, insetsM6284I.top, pointM6332p.x - insetsM6284I.right, pointM6332p.y - insetsM6284I.bottom);
                    Log.m6504d("ScreenshotToolbarContainerController", "inset = " + insetsM6284I + ", suggested rect size = " + rect);
                    for (Rect rect2 : arrayList) {
                        rect2.intersect(rect);
                        rect2.offset(-insetsM6284I.left, -insetsM6284I.top);
                    }
                }
            } else {
                ArrayList<Rect> arrayList2 = this.f15249m;
                Rect rect3 = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
                if (DeviceUtils.m6299X(context)) {
                    int i14 = this.f15248l.m6683d() == 3 ? -NavigationBarUtils.m6735a(context) : 0;
                    int i15 = -((Rect) arrayList2.get(0)).top;
                    for (Rect rect4 : arrayList2) {
                        rect4.offset(i14, i15);
                        rect4.intersect(rect3);
                    }
                }
            }
            this.f15257u.setThumbnailLocationLeft(this.f15242f);
            this.f15257u.setOriginalScreenshotFilePath(this.f15238b);
            this.f15257u.mo7273d(bitmap, this.f15249m);
            this.f15257u.setVisibility(0);
            this.f15257u.setOnCueClickListener(new ViewOnClickListenerC13142a(this, i12));
            this.f15257u.setOnCueLongClickListener(this.f15234E);
            if (Rune.f13053d0) {
                ScrollCaptureUiAnimation scrollCaptureUiAnimation2 = this.f15262z;
                RevealImageView revealImageView2 = this.f15259w;
                boolean z14 = this.f15242f;
                int i16 = point.y;
                scrollCaptureUiAnimation2.getClass();
                ScrollCaptureUiAnimation.m7350e(revealImageView2, bitmap, z14, i16, true, j11, false);
                ScrollCaptureUiAnimation scrollCaptureUiAnimation3 = this.f15262z;
                SplitAnimationLayout splitAnimationLayout = (SplitAnimationLayout) this.f15257u;
                scrollCaptureUiAnimation3.getClass();
                splitAnimationLayout.post(new RunnableC7272e(23, splitAnimationLayout));
                this.f15262z.m7351d(this.f15253q, this.f15243g, this.f15258v, j11);
            } else {
                ScrollCaptureUiAnimation scrollCaptureUiAnimation4 = this.f15262z;
                CueAnimationLayout cueAnimationLayout = (CueAnimationLayout) this.f15257u;
                View view2 = this.f15253q;
                scrollCaptureUiAnimation4.getClass();
                View view3 = (View) cueAnimationLayout.getParent();
                int dimensionPixelSize = cueAnimationLayout.getResources().getDimensionPixelSize(R.dimen.thumbnail_animation_image_spacing) / 2;
                View viewFindViewById2 = view2.findViewById(R.id.background_anim_view);
                View viewFindViewById3 = view2.findViewById(R.id.toolbar_container);
                viewFindViewById2.setAlpha(0.0f);
                viewFindViewById2.setVisibility(0);
                viewFindViewById2.animate().alpha(1.0f).setDuration(200L).start();
                viewFindViewById3.setAlpha(0.0f);
                viewFindViewById3.animate().alpha(1.0f).setDuration(200L).start();
                view3.setScaleX(0.0f);
                view3.setScaleY(0.0f);
                view3.animate().setInterpolator(ScrollCaptureUiAnimation.f14824b).scaleX(1.0f).scaleY(1.0f).setDuration(283L).withEndAction(new RunnableC1247i(cueAnimationLayout, dimensionPixelSize, view2, 8)).start();
            }
            m7455e();
        }
        if (this.f15260x == null) {
            this.f15251o.mo7315e(SeslTokenTypography.FontWeight.basic_token_sys_font_weight_400_regular);
        }
    }
}
