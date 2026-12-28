package com.samsung.android.app.smartcapture.screenwriter.toolbar;

import af.ViewOnClickListenerC0248f;
import android.animation.Animator;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.view.NavigationBarUtils;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity;
import com.samsung.android.app.smartcapture.screenwriter.common.view.ToolbarScrollView;
import com.samsung.android.app.smartcapture.screenwriter.spen.SPenPageDocHelper;
import com.samsung.android.app.smartcapture.screenwriter.toolbar.ToolbarController;
import com.samsung.android.app.smartcapture.screenwriter.utils.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.screenwriter.widget.DrawSettingView;
import com.samsung.android.spen.pen.engine.writingview.SpenWritingView;
import com.samsung.android.spen.pen.setting.colorpalette.SpenColorSettingPopup;
import com.samsung.android.spen.pen.setting.eyedropper.SpenEyedropperLayout;
import fk.RunnableC4755d;
import fk.ViewOnHoverListenerC4752a;
import fk.ViewOnLayoutChangeListenerC4756e;
import p015ak.RunnableC0268c;
import p139f5.RunnableC4570b0;

/* JADX INFO: loaded from: classes.dex */
public class ToolbarController implements View.OnClickListener, View.OnLongClickListener {

    /* JADX INFO: renamed from: A2 */
    public Handler f15602A2;

    /* JADX INFO: renamed from: B2 */
    public boolean f15603B2;

    /* JADX INFO: renamed from: H */
    public int f15605H;

    /* JADX INFO: renamed from: M */
    public int f15607M;

    /* JADX INFO: renamed from: Q */
    public int f15608Q;

    /* JADX INFO: renamed from: V1 */
    public boolean f15609V1;

    /* JADX INFO: renamed from: Y */
    public boolean f15611Y;

    /* JADX INFO: renamed from: a */
    public float f15613a;

    /* JADX INFO: renamed from: b */
    public float f15614b;

    /* JADX INFO: renamed from: d */
    public float f15616d;

    /* JADX INFO: renamed from: i2 */
    public final ScreenWriterActivity f15620i2;

    /* JADX INFO: renamed from: k2 */
    public final View f15622k2;

    /* JADX INFO: renamed from: l2 */
    public final View f15623l2;

    /* JADX INFO: renamed from: m2 */
    public LinearLayout f15624m2;

    /* JADX INFO: renamed from: n2 */
    public ToolbarScrollView f15625n2;

    /* JADX INFO: renamed from: o2 */
    public View f15626o2;

    /* JADX INFO: renamed from: p2 */
    public View f15627p2;

    /* JADX INFO: renamed from: q2 */
    public View f15628q2;

    /* JADX INFO: renamed from: r2 */
    public View f15629r2;

    /* JADX INFO: renamed from: s */
    public int f15630s;

    /* JADX INFO: renamed from: s2 */
    public View f15631s2;

    /* JADX INFO: renamed from: t2 */
    public View f15632t2;

    /* JADX INFO: renamed from: u2 */
    public View f15633u2;

    /* JADX INFO: renamed from: v2 */
    public ImageView f15634v2;

    /* JADX INFO: renamed from: w2 */
    public ImageView f15635w2;

    /* JADX INFO: renamed from: x2 */
    public DrawSettingView f15636x2;

    /* JADX INFO: renamed from: z2 */
    public final ScreenWriterActivity f15638z2;

    /* JADX INFO: renamed from: c */
    public final ViewOnHoverListenerC4752a f15615c = new ViewOnHoverListenerC4752a();

    /* JADX INFO: renamed from: e */
    public boolean f15617e = false;

    /* JADX INFO: renamed from: f */
    public int f15618f = 270;

    /* JADX INFO: renamed from: L */
    public int f15606L = 1;

    /* JADX INFO: renamed from: X */
    public boolean f15610X = true;

    /* JADX INFO: renamed from: Z */
    public boolean f15612Z = false;

    /* JADX INFO: renamed from: h2 */
    public boolean f15619h2 = false;

    /* JADX INFO: renamed from: j2 */
    public View f15621j2 = null;

    /* JADX INFO: renamed from: y2 */
    public PopupWindow f15637y2 = null;

    /* JADX INFO: renamed from: C2 */
    public ScreenWriterToolbar f15604C2 = m7561b(false);

    public ToolbarController(ScreenWriterActivity screenWriterActivity, View view, View view2, ScreenWriterActivity screenWriterActivity2) {
        this.f15620i2 = screenWriterActivity;
        this.f15622k2 = view;
        this.f15623l2 = view2;
        this.f15638z2 = screenWriterActivity2;
        this.f15603B2 = screenWriterActivity.getResources().getConfiguration().isNightModeActive();
    }

    /* JADX INFO: renamed from: o */
    public static void m7554o(View view, boolean z9) {
        view.setSelected(z9);
        if (z9) {
            view.setBackgroundResource(R.drawable.screenwriter_toolbar_button_bg);
        } else {
            view.setBackgroundResource(R.drawable.screenwriter_tool_button_recoil_effect);
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m7555p(ViewGroup viewGroup, ViewOnTouchListenerC2545b viewOnTouchListenerC2545b) {
        int childCount = viewGroup.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = viewGroup.getChildAt(i11);
            if (childAt instanceof ViewGroup) {
                viewGroup.getChildAt(i11).setOnTouchListener(viewOnTouchListenerC2545b);
                m7555p((ViewGroup) childAt, viewOnTouchListenerC2545b);
            }
        }
    }

    /* JADX INFO: renamed from: A */
    public final void m7556A(MotionEvent motionEvent) {
        DrawSettingView drawSettingView = this.f15636x2;
        drawSettingView.getClass();
        if (motionEvent.isButtonPressed(32)) {
            if (drawSettingView.f15682u) {
                return;
            }
            drawSettingView.f15682u = true;
            if (drawSettingView.f15670i == 1) {
                drawSettingView.m7607q(2);
                Log.m6504d("DrawSettingView", "InputMode is MODE_WRITE, updateToolTypeAction to MODE_CUTTER, action is : " + motionEvent.getAction());
                return;
            }
            return;
        }
        if (motionEvent.isButtonPressed(32) || !drawSettingView.f15682u) {
            return;
        }
        drawSettingView.f15682u = false;
        if (drawSettingView.f15670i == 1) {
            drawSettingView.m7607q(1);
            Log.m6504d("DrawSettingView", "InputMode is MODE_WRITE, updateToolTypeAction to MODE_WRITE, action is : " + motionEvent.getAction());
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m7557B(boolean z9) {
        if (!z9) {
            this.f15627p2.setTooltipText(null);
            this.f15628q2.setTooltipText(null);
            this.f15629r2.setTooltipText(null);
            this.f15631s2.setTooltipText(null);
            this.f15632t2.setTooltipText(null);
            this.f15633u2.setTooltipText(null);
            return;
        }
        View view = this.f15627p2;
        ScreenWriterActivity screenWriterActivity = this.f15620i2;
        view.setTooltipText(screenWriterActivity.getText(R.string.pen_type));
        this.f15628q2.setTooltipText(screenWriterActivity.getText(R.string.eraser));
        if (this.f15629r2.isActivated()) {
            this.f15629r2.setTooltipText(screenWriterActivity.getString(R.string.undo));
        }
        if (this.f15631s2.isActivated()) {
            this.f15631s2.setTooltipText(screenWriterActivity.getString(R.string.redo_btn));
        }
        this.f15632t2.setTooltipText(screenWriterActivity.getText(R.string.share));
        this.f15633u2.setTooltipText(screenWriterActivity.getText(R.string.save));
    }

    /* JADX WARN: Code duplicated, block: B:6:0x001c  */
    /* JADX INFO: renamed from: C */
    public final void m7558C(int i11) {
        int i12;
        ScreenWriterToolbar screenWriterToolbar = this.f15604C2;
        screenWriterToolbar.getClass();
        if (screenWriterToolbar instanceof GifScreenWriterToolbar) {
            ScreenWriterToolbar screenWriterToolbar2 = this.f15604C2;
            int iM7566g = m7566g();
            View view = this.f15622k2;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (view.getWidth() > m7566g()) {
                    i12 = marginLayoutParams.leftMargin;
                } else {
                    i12 = 0;
                }
            } else {
                i12 = 0;
            }
            screenWriterToolbar2.mo7553d(new ScreenWriterToolbarLayoutInfo(iM7566g, i12, this.f15626o2.getWidth(), this.f15625n2, this.f15630s, this.f15605H, this.f15617e), i11 == 2);
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m7559D(SpenWritingView spenWritingView) {
        if (spenWritingView != null) {
            boolean z9 = this.f15636x2.f15672k.getVisibility() == 0;
            boolean z11 = this.f15636x2.f15674m.getVisibility() == 0;
            boolean z12 = this.f15636x2.f15673l.getVisibility() == 0;
            DrawSettingView drawSettingView = this.f15636x2;
            SpenColorSettingPopup spenColorSettingPopup = drawSettingView.f15676o;
            boolean z13 = spenColorSettingPopup != null && spenColorSettingPopup.isShowing() && drawSettingView.f15679r == drawSettingView.f15672k;
            DrawSettingView drawSettingView2 = this.f15636x2;
            SpenColorSettingPopup spenColorSettingPopup2 = drawSettingView2.f15676o;
            boolean z14 = spenColorSettingPopup2 != null && spenColorSettingPopup2.isShowing() && drawSettingView2.f15679r == drawSettingView2.f15673l;
            DrawSettingView drawSettingView3 = this.f15636x2;
            SpenEyedropperLayout spenEyedropperLayout = drawSettingView3.f15675n;
            boolean z15 = spenEyedropperLayout != null && spenEyedropperLayout.getVisibility() == 0 && drawSettingView3.f15679r == drawSettingView3.f15672k;
            DrawSettingView drawSettingView4 = this.f15636x2;
            SpenEyedropperLayout spenEyedropperLayout2 = drawSettingView4.f15675n;
            boolean z16 = spenEyedropperLayout2 != null && spenEyedropperLayout2.getVisibility() == 0 && drawSettingView4.f15679r == drawSettingView4.f15673l;
            this.f15636x2.m7594d();
            DrawSettingView drawSettingView5 = new DrawSettingView(this.f15622k2.findViewById(R.id.edit_setting_layout_container), spenWritingView);
            this.f15636x2 = drawSettingView5;
            drawSettingView5.f15685x = this;
            if (z9) {
                drawSettingView5.m7604n(true);
            }
            if (z11) {
                this.f15636x2.f15674m.setVisibility(0);
            }
            if (z12) {
                this.f15636x2.f15673l.setVisibility(0);
            }
            if (z13) {
                this.f15636x2.m7599i(true, false);
            }
            if (z14) {
                this.f15636x2.m7599i(true, true);
            }
            if (z15) {
                m7576s();
                this.f15636x2.m7598h(true, false);
            }
            if (z16) {
                m7576s();
                this.f15636x2.m7598h(true, true);
            }
        }
        View view = this.f15626o2;
        ScreenWriterActivity screenWriterActivity = this.f15620i2;
        view.setBackground(screenWriterActivity.getDrawable(R.drawable.screenwriter_toolbar_bg_shape));
        int color = screenWriterActivity.getColor(R.color.screenwriter_top_toolbar_button_tint);
        Drawable drawable = screenWriterActivity.getDrawable(R.drawable.screenwriter_tool_button_recoil_effect);
        View viewFindViewById = this.f15625n2.findViewById(R.id.toolbar_divider);
        ((ImageView) this.f15627p2.findViewById(R.id.pen_icon)).setColorFilter(color);
        ((ImageView) this.f15628q2.findViewById(R.id.erase_icon)).setColorFilter(color);
        ((ImageView) this.f15633u2.findViewById(R.id.save_icon)).setColorFilter(color);
        ((ImageView) this.f15632t2.findViewById(R.id.share_icon)).setColorFilter(color);
        viewFindViewById.setBackgroundColor(color);
        this.f15627p2.setBackground(drawable);
        this.f15628q2.setBackground(drawable);
        this.f15632t2.setBackground(drawable);
        this.f15633u2.setBackground(drawable);
        if (this.f15627p2.isSelected()) {
            m7554o(this.f15627p2, true);
            m7554o(this.f15628q2, false);
        } else {
            m7554o(this.f15627p2, false);
            m7554o(this.f15628q2, true);
        }
        PopupWindow popupWindow = this.f15637y2;
        if (popupWindow != null) {
            TextView textView = (TextView) popupWindow.getContentView().findViewById(R.id.erase_all_textview);
            textView.setBackground(screenWriterActivity.getDrawable(R.drawable.erase_all_button_recoil));
            textView.setTextColor(screenWriterActivity.getColor(R.color.crop_done_text_color));
            this.f15637y2.getContentView().findViewById(R.id.erase_all).setBackground(screenWriterActivity.getDrawable(R.drawable.stroke_background_erase_all));
        }
        this.f15604C2.mo7552c();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m7560a() {
        if (this.f15636x2.f15672k.getVisibility() != 0 && this.f15636x2.f15674m.getVisibility() != 0 && this.f15636x2.f15673l.getVisibility() != 0) {
            return false;
        }
        this.f15636x2.m7594d();
        m7557B(true);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final ScreenWriterToolbar m7561b(boolean z9) {
        ScreenWriterActivity screenWriterActivity = this.f15620i2;
        String string = screenWriterActivity.getString(R.string.preview);
        View view = this.f15622k2;
        if (!z9 || view == null) {
            return new ScreenWriterToolbar(screenWriterActivity, view, this, string);
        }
        GifScreenWriterToolbar gifScreenWriterToolbar = new GifScreenWriterToolbar(screenWriterActivity, view, this, string);
        View viewFindViewById = view.findViewById(R.id.toolbar_action_preview);
        gifScreenWriterToolbar.f15591d = viewFindViewById;
        if (viewFindViewById == null) {
            return gifScreenWriterToolbar;
        }
        viewFindViewById.setTooltipText(gifScreenWriterToolbar.f15594c);
        gifScreenWriterToolbar.f15591d.setVisibility(0);
        gifScreenWriterToolbar.f15591d.setOnClickListener(this);
        return gifScreenWriterToolbar;
    }

    /* JADX INFO: renamed from: c */
    public final void m7562c() {
        PopupWindow popupWindow = this.f15637y2;
        if (popupWindow != null && this.f15619h2) {
            popupWindow.dismiss();
        }
        this.f15619h2 = false;
    }

    /* JADX INFO: renamed from: d */
    public final void m7563d(boolean z9) {
        String string;
        Drawable drawable = ((ImageView) this.f15631s2.findViewById(R.id.redo_icon)).getDrawable();
        ScreenWriterActivity screenWriterActivity = this.f15620i2;
        drawable.setTint(z9 ? screenWriterActivity.getColor(R.color.screenwriter_top_toolbar_button_tint) : screenWriterActivity.getColor(R.color.screenwriter_top_toolbar_button_disabled_tint));
        this.f15631s2.setTooltipText(z9 ? screenWriterActivity.getString(R.string.redo_btn) : null);
        View view = this.f15631s2;
        if (z9) {
            string = screenWriterActivity.getString(R.string.redo_btn);
        } else {
            string = screenWriterActivity.getString(R.string.redo_btn) + ArcCommonLog.TAG_COMMA + screenWriterActivity.getString(R.string.disabled);
        }
        view.setContentDescription(string);
    }

    /* JADX INFO: renamed from: e */
    public final void m7564e(boolean z9) {
        String string;
        Drawable drawable = ((ImageView) this.f15629r2.findViewById(R.id.undo_icon)).getDrawable();
        ScreenWriterActivity screenWriterActivity = this.f15620i2;
        drawable.setTint(z9 ? screenWriterActivity.getColor(R.color.screenwriter_top_toolbar_button_tint) : screenWriterActivity.getColor(R.color.screenwriter_top_toolbar_button_disabled_tint));
        this.f15629r2.setTooltipText(z9 ? screenWriterActivity.getString(R.string.undo) : null);
        View view = this.f15629r2;
        if (z9) {
            string = screenWriterActivity.getString(R.string.undo);
        } else {
            string = screenWriterActivity.getString(R.string.undo) + ArcCommonLog.TAG_COMMA + screenWriterActivity.getString(R.string.disabled);
        }
        view.setContentDescription(string);
    }

    /* JADX INFO: renamed from: f */
    public final void m7565f(boolean z9) {
        View view = this.f15623l2;
        if (view != null) {
            m7579v((ImageView) view.findViewById(R.id.zoom_out), z9);
        }
    }

    /* JADX INFO: renamed from: g */
    public final int m7566g() {
        int width;
        View view = this.f15622k2;
        ViewGroup viewGroup = view.getParent() instanceof ViewGroup ? (ViewGroup) view.getParent() : null;
        if (viewGroup == null || viewGroup.getWidth() <= 0) {
            int width2 = view.getWidth();
            width = width2 > 0 ? width2 : DeviceUtils.m6350y(this.f15620i2).x;
        } else {
            width = viewGroup.getWidth();
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            return Math.max((width - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin, 0);
        }
        int width3 = view.getWidth();
        return width3 > 0 ? width3 : width;
    }

    /* JADX INFO: renamed from: h */
    public final Rect m7567h() {
        int[] iArr = new int[2];
        this.f15625n2.getLocationOnScreen(iArr);
        int i11 = iArr[0];
        return new Rect(i11, iArr[1], this.f15625n2.getWidth() + i11, this.f15625n2.getHeight() + iArr[1]);
    }

    /* JADX INFO: renamed from: i */
    public final void m7568i(boolean z9) {
        if (z9 == this.f15609V1) {
            return;
        }
        this.f15624m2.setVisibility(z9 ? 4 : 0);
        this.f15604C2.mo7551b(z9);
        this.f15636x2.m7604n(false);
        this.f15609V1 = z9;
    }

    /* JADX INFO: renamed from: j */
    public final void m7569j() {
        int measuredHeight;
        int i11;
        int measuredHeight2 = this.f15625n2.getMeasuredHeight();
        ScreenWriterActivity screenWriterActivity = this.f15620i2;
        int dimensionPixelSize = screenWriterActivity.getResources().getDimensionPixelSize(R.dimen.flash_annotate_edit_settings_margin);
        boolean zM6738d = NavigationBarUtils.m6738d(screenWriterActivity);
        View view = this.f15622k2;
        int paddingBottom = zM6738d ? view.getPaddingBottom() : screenWriterActivity.getResources().getDimensionPixelSize(R.dimen.toolbar_layout_margin_bottom);
        int dimensionPixelSize2 = screenWriterActivity.getResources().getDimensionPixelSize(R.dimen.toolbar_layout_margin_top);
        this.f15630s = dimensionPixelSize2;
        int i12 = this.f15608Q;
        if (i12 >= dimensionPixelSize2 && i12 <= dimensionPixelSize2 + measuredHeight2 + dimensionPixelSize) {
            this.f15630s = i12 + dimensionPixelSize;
        }
        int i13 = this.f15607M;
        int i14 = this.f15605H;
        if (i13 <= i14 || i13 > i14 + measuredHeight2) {
            int measuredHeight3 = (view.getMeasuredHeight() - measuredHeight2) - paddingBottom;
            int i15 = this.f15607M;
            if (i15 <= measuredHeight3 || i15 > measuredHeight3 + measuredHeight2) {
                this.f15605H = measuredHeight3;
                this.f15610X = true;
            } else {
                this.f15605H = DeviceUtils.m6307c0(screenWriterActivity) ? this.f15607M - measuredHeight2 : measuredHeight3 - measuredHeight2;
                this.f15610X = false;
            }
        } else {
            if (DeviceUtils.m6307c0(screenWriterActivity)) {
                i11 = this.f15607M - measuredHeight2;
            } else {
                if (this.f15610X) {
                    measuredHeight = view.getMeasuredHeight();
                    measuredHeight2 *= 2;
                } else {
                    measuredHeight = view.getMeasuredHeight();
                }
                i11 = (measuredHeight - measuredHeight2) - paddingBottom;
            }
            this.f15605H = i11;
            this.f15610X = !this.f15610X;
        }
        this.f15618f = view.getMeasuredHeight() / 3;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m7570k() {
        if (this.f15612Z) {
            return false;
        }
        this.f15612Z = true;
        this.f15602A2.sendEmptyMessageDelayed(1, 500L);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0052 A[RETURN] */
    /* JADX INFO: renamed from: l */
    public final boolean m7571l() {
        if (this.f15636x2.f15672k.getVisibility() == 0 || this.f15636x2.f15674m.getVisibility() == 0 || this.f15636x2.f15673l.getVisibility() == 0) {
            int[] iArr = new int[2];
            this.f15636x2.f15672k.getLocationInWindow(iArr);
            int[] iArr2 = new int[2];
            this.f15625n2.getLocationInWindow(iArr2);
            if (this.f15606L == 1) {
                if (this.f15636x2.m7596f() + iArr[1] > iArr2[1]) {
                    return true;
                }
            } else if (this.f15625n2.getMeasuredHeight() + iArr2[1] > iArr[1]) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public final void m7572m() {
        this.f15636x2.m7597g();
        if (this.f15628q2.getVisibility() == 0) {
            m7562c();
        } else {
            this.f15625n2.post(new RunnableC2544a(this, 1));
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m7573n(View view) {
        view.setTooltipText(null);
        int id2 = view.getId();
        ScreenWriterActivity screenWriterActivity = this.f15620i2;
        if (id2 == R.id.eraser_btn) {
            view.setTooltipText(screenWriterActivity.getText(R.string.eraser));
            return;
        }
        if (id2 == R.id.toolbar_action_shareVia) {
            view.setTooltipText(screenWriterActivity.getText(R.string.share));
        } else if (id2 == R.id.toolbar_action_save) {
            view.setTooltipText(screenWriterActivity.getText(R.string.save));
        } else if (id2 == R.id.pen_btn) {
            view.setTooltipText(screenWriterActivity.getText(R.string.pen_type));
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SpenWritingView spenWritingView;
        SpenWritingView spenWritingView2;
        this.f15636x2.m7598h(false, false);
        ScreenWriterActivity screenWriterActivity = this.f15638z2;
        screenWriterActivity.f15346q3.m8332j(Boolean.TRUE);
        int id2 = view.getId();
        if (id2 == R.id.pen_btn) {
            if (!view.isSelected()) {
                this.f15636x2.m7601k(1);
                m7554o(this.f15627p2, true);
                m7554o(this.f15628q2, false);
                m7562c();
                return;
            }
            if (this.f15636x2.f15672k.getVisibility() == 0) {
                this.f15636x2.m7604n(false);
                m7557B(true);
                return;
            }
            this.f15636x2.m7604n(true);
            m7557B(!m7571l());
            m7576s();
            String name = this.f15636x2.f15667f.m8318a().getName();
            SamsungAnalyticsUtils samsungAnalyticsUtils = SamsungAnalyticsUtils.f15652a;
            SmartCaptureSamsungAnalyticsUtils.m6196b("365", "3651", name);
            SmartCaptureSamsungAnalyticsUtils.m6195a("360", "3601");
            return;
        }
        if (id2 == R.id.eraser_btn) {
            m7560a();
            if (view.isSelected()) {
                if (this.f15619h2) {
                    m7562c();
                    return;
                } else {
                    m7581x();
                    return;
                }
            }
            this.f15636x2.m7601k(2);
            m7554o(this.f15628q2, true);
            m7554o(this.f15627p2, false);
            SamsungAnalyticsUtils samsungAnalyticsUtils2 = SamsungAnalyticsUtils.f15652a;
            SmartCaptureSamsungAnalyticsUtils.m6195a("360", "3602");
        } else if (id2 == R.id.undoBtn) {
            m7560a();
            screenWriterActivity.m7467E();
        } else if (id2 == R.id.redoBtn) {
            m7560a();
            screenWriterActivity.m7464B();
        } else if (id2 == R.id.scroll_capture_btn) {
            if (m7570k()) {
                Log.m6504d("ScreenWriterActivity", "onScrollButtonClick");
                if (!screenWriterActivity.m7486h()) {
                    RunnableC0268c runnableC0268c = new RunnableC0268c(screenWriterActivity, 15);
                    screenWriterActivity.f15308X.remove(screenWriterActivity.f15352t2);
                    screenWriterActivity.m7491m(false, runnableC0268c);
                }
            }
        } else if (id2 == R.id.toolbar_action_shareVia) {
            m7560a();
            if (m7570k()) {
                screenWriterActivity.m7466D(null, false);
            }
        } else if (id2 == R.id.toolbar_action_save) {
            if (m7570k()) {
                screenWriterActivity.m7465C(true);
            }
        } else if (id2 == R.id.toolbar_action_preview) {
            if (m7570k() && !screenWriterActivity.m7486h()) {
                if (screenWriterActivity.f15285I2) {
                    screenWriterActivity.m7482T();
                } else {
                    screenWriterActivity.m7481S();
                }
            }
        } else if (id2 == R.id.zoom_in) {
            screenWriterActivity.f15309X2 = false;
            SPenPageDocHelper sPenPageDocHelper = screenWriterActivity.f15291L;
            if (sPenPageDocHelper != null && (spenWritingView2 = sPenPageDocHelper.f15573b) != null) {
                sPenPageDocHelper.f15573b.setZoomScale(spenWritingView2.getZoomScale() + 0.2f, sPenPageDocHelper.f15573b.getPivotX(), sPenPageDocHelper.f15573b.getPivotY());
            }
        } else if (id2 == R.id.zoom_out) {
            screenWriterActivity.f15309X2 = false;
            SPenPageDocHelper sPenPageDocHelper2 = screenWriterActivity.f15291L;
            if (sPenPageDocHelper2 != null && (spenWritingView = sPenPageDocHelper2.f15573b) != null) {
                sPenPageDocHelper2.f15573b.setZoomScale(spenWritingView.getZoomScale() - 0.2f, sPenPageDocHelper2.f15573b.getPivotX(), sPenPageDocHelper2.f15573b.getPivotY());
            }
        }
        this.f15636x2.m7604n(false);
        m7562c();
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        int id2 = view.getId();
        if (id2 != R.id.undoBtn && id2 != R.id.redoBtn) {
            return false;
        }
        this.f15622k2.post(new Runnable() { // from class: com.samsung.android.app.smartcapture.screenwriter.toolbar.ToolbarController.2
            @Override // java.lang.Runnable
            public final void run() {
                ToolbarController toolbarController = ToolbarController.this;
                if (!toolbarController.f15611Y || toolbarController.f15617e) {
                    return;
                }
                View view2 = toolbarController.f15621j2;
                if (view2 != null) {
                    view2.callOnClick();
                }
                toolbarController.f15622k2.postDelayed(this, 120L);
            }
        });
        return false;
    }

    /* JADX INFO: renamed from: q */
    public final void m7574q(boolean z9) {
        this.f15604C2.mo7550a();
        this.f15604C2 = m7561b(z9);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x006a A[PHI: r8
      0x006a: PHI (r8v6 float) = (r8v3 float), (r8v11 float) binds: [B:15:0x007a, B:12:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: r */
    public final void m7575r(int i11) {
        float dimensionPixelSize;
        ScreenWriterActivity screenWriterActivity = this.f15620i2;
        int dimensionPixelSize2 = screenWriterActivity.getResources().getDimensionPixelSize(R.dimen.flash_annotate_edit_settings_margin);
        int dimensionPixelSize3 = screenWriterActivity.getResources().getDimensionPixelSize(R.dimen.toolbar_layout_margin_bottom);
        int dimensionPixelSize4 = screenWriterActivity.getResources().getDimensionPixelSize(R.dimen.toolbar_layout_margin_top);
        int iM7596f = this.f15636x2.m7596f();
        boolean zM6738d = NavigationBarUtils.m6738d(screenWriterActivity);
        View view = this.f15622k2;
        if (zM6738d) {
            dimensionPixelSize3 = view.getPaddingBottom();
        }
        int measuredHeight = (view.getMeasuredHeight() - dimensionPixelSize4) - dimensionPixelSize3;
        float f11 = 0.0f;
        if (iM7596f > measuredHeight) {
            DrawSettingView drawSettingView = this.f15636x2;
            drawSettingView.f15672k.setY(0.0f);
            drawSettingView.f15673l.setY(0.0f);
            drawSettingView.f15674m.setY(0.0f);
            return;
        }
        if (i11 == 1) {
            dimensionPixelSize = ((this.f15605H - iM7596f) - screenWriterActivity.getResources().getDimensionPixelSize(R.dimen.toolbar_edit_layout_height)) - (dimensionPixelSize2 * 2);
            if (dimensionPixelSize > 0.0f) {
                f11 = dimensionPixelSize;
            }
        } else {
            dimensionPixelSize = screenWriterActivity.getResources().getDimensionPixelSize(R.dimen.toolbar_edit_layout_height);
            if (iM7596f + dimensionPixelSize <= measuredHeight) {
                f11 = dimensionPixelSize;
            }
        }
        DrawSettingView drawSettingView2 = this.f15636x2;
        drawSettingView2.f15672k.setY(f11);
        drawSettingView2.f15673l.setY(f11);
        drawSettingView2.f15674m.setY(f11);
    }

    /* JADX INFO: renamed from: s */
    public final void m7576s() {
        int dimensionPixelSize = this.f15620i2.getResources().getDimensionPixelSize(R.dimen.flash_annotate_edit_settings_margin);
        int i11 = this.f15606L;
        View view = this.f15622k2;
        if (i11 != 2) {
            DrawSettingView drawSettingView = this.f15636x2;
            int x2 = (int) this.f15625n2.getX();
            int y6 = (((int) this.f15625n2.getY()) - view.getPaddingTop()) - dimensionPixelSize;
            drawSettingView.f15683v = x2;
            drawSettingView.f15684w = y6 - drawSettingView.f15665d;
            return;
        }
        DrawSettingView drawSettingView2 = this.f15636x2;
        int x5 = (int) this.f15625n2.getX();
        int height = this.f15625n2.getHeight() + (((int) this.f15625n2.getY()) - view.getPaddingTop()) + dimensionPixelSize;
        drawSettingView2.f15683v = x5;
        drawSettingView2.f15684w = height;
    }

    /* JADX INFO: renamed from: t */
    public final void m7577t(boolean z9) {
        m7569j();
        m7575r(this.f15606L);
        m7583z(0.0f, this.f15606L, z9, new RunnableC4755d(this, 2));
    }

    /* JADX INFO: renamed from: u */
    public final void m7578u() {
        this.f15625n2.setVisibility(0);
    }

    /* JADX INFO: renamed from: v */
    public final void m7579v(ImageView imageView, boolean z9) {
        imageView.setEnabled(z9);
        Drawable drawable = imageView.getDrawable();
        drawable.mutate().setColorFilter(this.f15620i2.getResources().getColor(z9 ? R.color.screenwriter_zoom_in_button_enabled_tint : R.color.screenwriter_zoom_out_button_disabled_tint, null), PorterDuff.Mode.SRC_IN);
        imageView.setImageDrawable(drawable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.view.View$OnTouchListener, com.samsung.android.app.smartcapture.screenwriter.toolbar.b] */
    /* JADX INFO: renamed from: w */
    public final void m7580w(SpenWritingView spenWritingView) {
        View view = this.f15622k2;
        this.f15625n2 = (ToolbarScrollView) view.findViewById(R.id.flash_annotate_scrollable_toolbar_container);
        this.f15624m2 = (LinearLayout) view.findViewById(R.id.flash_annotate_edit_toolbar_including_action_button);
        View viewFindViewById = view.findViewById(R.id.flash_annotate_edit_toolbar);
        this.f15626o2 = viewFindViewById;
        viewFindViewById.setVisibility(0);
        this.f15625n2.setOnHoverListener(this.f15615c);
        view.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC4756e(0, this));
        GestureDetector.SimpleOnGestureListener simpleOnGestureListener = new GestureDetector.SimpleOnGestureListener() { // from class: com.samsung.android.app.smartcapture.screenwriter.toolbar.ToolbarController.3
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent motionEvent) {
                ToolbarController toolbarController = ToolbarController.this;
                if (toolbarController.f15617e) {
                    return;
                }
                toolbarController.f15611Y = true;
                View view2 = toolbarController.f15621j2;
                if (view2 != null) {
                    view2.performLongClick();
                }
            }
        };
        ScreenWriterActivity screenWriterActivity = this.f15620i2;
        final GestureDetector gestureDetector = new GestureDetector(screenWriterActivity, simpleOnGestureListener);
        ?? r5 = new View.OnTouchListener() { // from class: com.samsung.android.app.smartcapture.screenwriter.toolbar.b
            /* JADX WARN: Code duplicated, block: B:19:0x0063 A[PHI: r6
              0x0063: PHI (r6v11 float) = (r6v8 float), (r6v10 float) binds: [B:18:0x0061, B:21:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
            
                if (r0 != 3) goto L16;
             */
            @Override // android.view.View.OnTouchListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                gestureDetector.onTouchEvent(motionEvent);
                int action = motionEvent.getAction();
                ToolbarController toolbarController = this.f15647a;
                if (action == 0) {
                    view2.setPressed(true);
                    toolbarController.f15614b = toolbarController.f15625n2.getY();
                    float rawY = motionEvent.getRawY();
                    toolbarController.f15613a = rawY;
                    toolbarController.f15616d = rawY;
                    toolbarController.f15617e = false;
                    toolbarController.f15621j2 = view2;
                    return true;
                }
                if (action != 1) {
                    if (action == 2) {
                        if (toolbarController.f15617e) {
                            float rawY2 = (motionEvent.getRawY() + toolbarController.f15614b) - toolbarController.f15616d;
                            float f11 = toolbarController.f15630s;
                            if (rawY2 <= f11) {
                                rawY2 = f11;
                            } else {
                                f11 = toolbarController.f15605H;
                                if (rawY2 >= f11) {
                                    rawY2 = f11;
                                }
                            }
                            toolbarController.f15625n2.setY(rawY2);
                            return true;
                        }
                        if (Math.abs(motionEvent.getRawY() - toolbarController.f15613a) > 50.0f && toolbarController.f15636x2.f15670i != 3) {
                            toolbarController.m7562c();
                            toolbarController.m7573n(view2);
                            view2.setPressed(false);
                            toolbarController.f15617e = true;
                            toolbarController.f15625n2.setScrollable(false);
                            toolbarController.f15604C2.mo7551b(false);
                            toolbarController.f15616d = toolbarController.f15613a;
                            toolbarController.f15636x2.m7597g();
                        }
                    }
                    return true;
                }
                toolbarController.m7573n(view2);
                view2.setPressed(false);
                if (toolbarController.f15617e || toolbarController.f15625n2.f15491b) {
                    toolbarController.f15611Y = false;
                    toolbarController.f15606L = toolbarController.m7583z(Math.abs(toolbarController.f15614b - toolbarController.f15625n2.getY()), toolbarController.f15606L, true, new RunnableC2544a(toolbarController, 0));
                    return true;
                }
                if (!toolbarController.f15611Y) {
                    view2.performClick();
                }
                toolbarController.f15611Y = false;
                return true;
            }
        };
        ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.flash_annotate_edit_toolbar);
        viewGroup.setOnTouchListener(r5);
        m7555p(viewGroup, r5);
        this.f15627p2 = this.f15625n2.findViewById(R.id.pen_btn);
        this.f15628q2 = this.f15625n2.findViewById(R.id.eraser_btn);
        this.f15635w2 = (ImageView) this.f15627p2.findViewById(R.id.pen_color_view);
        this.f15634v2 = (ImageView) this.f15627p2.findViewById(R.id.pen_icon);
        this.f15627p2.setTooltipText(screenWriterActivity.getText(R.string.pen_type));
        m7554o(this.f15627p2, true);
        m7554o(this.f15628q2, false);
        ViewHelper.m6754a(this.f15627p2);
        this.f15627p2.setOnClickListener(this);
        this.f15628q2.setOnClickListener(this);
        this.f15628q2.setOnLongClickListener(this);
        ViewHelper.m6754a(this.f15628q2);
        if (spenWritingView != null) {
            DrawSettingView drawSettingView = new DrawSettingView(view.findViewById(R.id.edit_setting_layout_container), spenWritingView);
            this.f15636x2 = drawSettingView;
            drawSettingView.f15685x = this;
        }
        this.f15629r2 = this.f15625n2.findViewById(R.id.undoBtn);
        this.f15631s2 = this.f15625n2.findViewById(R.id.redoBtn);
        if (DeviceUtils.m6311e0(screenWriterActivity)) {
            this.f15629r2.setRotationY(180.0f);
            this.f15631s2.setRotationY(180.0f);
        }
        this.f15629r2.setOnClickListener(this);
        this.f15629r2.setOnLongClickListener(this);
        ViewHelper.m6754a(this.f15629r2);
        this.f15631s2.setOnClickListener(this);
        this.f15631s2.setOnLongClickListener(this);
        ViewHelper.m6754a(this.f15631s2);
        m7564e(false);
        m7563d(false);
        View viewFindViewById2 = this.f15625n2.findViewById(R.id.toolbar_action_shareVia);
        this.f15632t2 = viewFindViewById2;
        viewFindViewById2.setOnClickListener(this);
        this.f15632t2.setTooltipText(screenWriterActivity.getText(R.string.share));
        ViewHelper.m6754a(this.f15632t2);
        View viewFindViewById3 = this.f15625n2.findViewById(R.id.toolbar_action_save);
        this.f15633u2 = viewFindViewById3;
        viewFindViewById3.setOnClickListener(this);
        this.f15633u2.setTooltipText(screenWriterActivity.getText(R.string.save));
        ViewHelper.m6754a(this.f15633u2);
        if (this.f15602A2 == null) {
            this.f15602A2 = new Handler() { // from class: com.samsung.android.app.smartcapture.screenwriter.toolbar.ToolbarController.1
                @Override // android.os.Handler
                public final void handleMessage(Message message) {
                    int i11 = message.what;
                    removeMessages(i11);
                    super.handleMessage(message);
                    if (i11 != 1) {
                        return;
                    }
                    ToolbarController.this.f15612Z = false;
                }
            };
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m7581x() {
        ScreenWriterActivity screenWriterActivity = this.f15620i2;
        Resources resources = screenWriterActivity.getResources();
        final int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.smart_select_auto_shape_toolbar_start_padding) + resources.getDimensionPixelSize(R.dimen.toolbar_icon_parent_size) + resources.getDimensionPixelSize(R.dimen.toolbar_icon_margin_end);
        final int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.flash_annotate_erase_all_container_height) + resources.getDimensionPixelSize(R.dimen.smart_select_toolbar_button_ripple_size) + resources.getDimensionPixelSize(R.dimen.flash_annotate_edit_toolbar_bottom_margin_vertical) + resources.getDimensionPixelSize(R.dimen.flash_annotate_erase_all_margin_bottom);
        final int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.flash_annotate_edit_toolbar_bottom_margin_vertical) + resources.getDimensionPixelSize(R.dimen.flash_annotate_erase_all_margin_bottom);
        if (this.f15637y2 == null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(screenWriterActivity).inflate(R.layout.flashannotate_erase_all_view, (ViewGroup) null, false);
            frameLayout.setOnClickListener(new ViewOnClickListenerC0248f(9, this));
            PopupWindow popupWindow = new PopupWindow(frameLayout, -2, -2);
            this.f15637y2 = popupWindow;
            popupWindow.setOverlapAnchor(false);
        }
        this.f15625n2.post(new Runnable() { // from class: fk.c
            @Override // java.lang.Runnable
            public final void run() {
                ToolbarController toolbarController = this.f23126a;
                toolbarController.f15637y2.showAsDropDown(toolbarController.f15628q2, -dimensionPixelSize, toolbarController.f15606L == 2 ? dimensionPixelSize3 : -dimensionPixelSize2);
            }
        });
        this.f15619h2 = true;
    }

    /* JADX INFO: renamed from: y */
    public final void m7582y(boolean z9) {
        View viewFindViewById = this.f15625n2.findViewById(R.id.scroll_capture_btn);
        if (!z9) {
            viewFindViewById.setVisibility(8);
            return;
        }
        viewFindViewById.setTooltipText(this.f15620i2.getString(R.string.scroll_capture));
        viewFindViewById.setVisibility(0);
        viewFindViewById.setOnClickListener(this);
    }

    /* JADX INFO: renamed from: z */
    public final int m7583z(float f11, final int i11, boolean z9, final Runnable runnable) {
        int i12;
        int i13 = 2;
        if (!z9 || DeviceUtils.m6325l0(this.f15620i2)) {
            if (f11 > this.f15618f) {
                if (i11 == 2) {
                    SamsungAnalyticsUtils samsungAnalyticsUtils = SamsungAnalyticsUtils.f15652a;
                    SmartCaptureSamsungAnalyticsUtils.m6196b("360", "3622", "Move to bottom");
                    i11 = 1;
                } else {
                    SamsungAnalyticsUtils samsungAnalyticsUtils2 = SamsungAnalyticsUtils.f15652a;
                    SmartCaptureSamsungAnalyticsUtils.m6196b("360", "3622", "Move to top");
                    i11 = 2;
                }
            }
            this.f15625n2.post(new RunnableC4570b0(i11, i13, this));
            m7558C(i11);
            runnable.run();
            return i11;
        }
        if (i11 == 2) {
            if (f11 <= this.f15618f) {
                i12 = this.f15630s;
            } else {
                i12 = this.f15605H;
                SamsungAnalyticsUtils samsungAnalyticsUtils3 = SamsungAnalyticsUtils.f15652a;
                SmartCaptureSamsungAnalyticsUtils.m6196b("360", "3622", "Move to bottom");
                i11 = 1;
            }
        } else if (f11 <= this.f15618f) {
            i12 = this.f15605H;
        } else {
            i12 = this.f15630s;
            SamsungAnalyticsUtils samsungAnalyticsUtils4 = SamsungAnalyticsUtils.f15652a;
            SmartCaptureSamsungAnalyticsUtils.m6196b("360", "3622", "Move to top");
            i11 = 2;
        }
        ViewPropertyAnimator viewPropertyAnimatorY = this.f15625n2.animate().setDuration(160L).setStartDelay(0L).y(i12);
        viewPropertyAnimatorY.setListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.screenwriter.toolbar.ToolbarController.4
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                runnable.run();
                ToolbarController.this.m7558C(i11);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        });
        viewPropertyAnimatorY.start();
        return i11;
    }
}
