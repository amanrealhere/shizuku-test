package com.samsung.android.app.smartcapture.smartselect.preview;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Point;
import android.provider.Settings;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import com.samsung.android.app.smartcapture.baseutil.view.StatusBarUtils;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import com.samsung.android.app.smartcapture.smartselect.util.SmartSelectAnimator;
import com.samsung.android.view.animation.SineInOut33;
import fj.RunnableC4750h;
import p265kk.ViewOnLongClickListenerC6367c;

/* JADX INFO: loaded from: classes.dex */
public class PreviewToolbarController implements View.OnClickListener {

    /* JADX INFO: renamed from: H */
    public final TextView f15974H;

    /* JADX INFO: renamed from: L */
    public final TextView f15975L;

    /* JADX INFO: renamed from: M */
    public final TextView f15976M;

    /* JADX INFO: renamed from: Q */
    public String f15977Q;

    /* JADX INFO: renamed from: V1 */
    public final float f15978V1;

    /* JADX INFO: renamed from: X */
    public final float f15979X;

    /* JADX INFO: renamed from: Y */
    public OnPreviewToolbarButtonClickListener f15980Y;

    /* JADX INFO: renamed from: Z */
    public final float f15981Z;

    /* JADX INFO: renamed from: a */
    public final Context f15982a;

    /* JADX INFO: renamed from: b */
    public final View f15983b;

    /* JADX INFO: renamed from: c */
    public final TextView f15984c;

    /* JADX INFO: renamed from: d */
    public final ImageView f15985d;

    /* JADX INFO: renamed from: e */
    public View f15986e;

    /* JADX INFO: renamed from: f */
    public LinearLayout f15987f;

    /* JADX INFO: renamed from: s */
    public final LinearLayout f15988s;

    public interface OnPreviewToolbarButtonClickListener {
        /* JADX INFO: renamed from: a */
        boolean mo7706a(int i11);
    }

    public PreviewToolbarController(View view, View view2, boolean z9) {
        this.f15981Z = 0.0f;
        Context context = view.getContext();
        this.f15982a = context;
        this.f15979X = Settings.System.getFloat(context.getContentResolver(), "font_scale", 1.0f);
        this.f15983b = view;
        Resources resources = context.getResources();
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.smart_select_preview_pin_confirm_button);
        ViewHelper.m6761h(linearLayout, resources.getDimensionPixelSize(R.dimen.smart_preview_extract_text_pin_background), resources.getColor(R.color.capture_standalone_background, null), z9);
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(R.id.copy_screen_container);
        ViewHelper.m6761h(linearLayout2, resources.getDimensionPixelSize(R.dimen.smart_preview_extract_text_pin_background), resources.getColor(R.color.capture_standalone_background, null), z9);
        this.f15984c = (TextView) view.findViewById(R.id.smart_select_preview_pin_insert_text);
        this.f15985d = (ImageView) view.findViewById(R.id.smart_select_preview_pin_insert_icon);
        this.f15981Z = context.getResources().getDimension(R.dimen.smart_select_toolbar_top_margin);
        this.f15978V1 = context.getResources().getDimension(R.dimen.smart_select_preview_toolbar_height);
        linearLayout2.setOnClickListener(this);
        linearLayout.setOnClickListener(this);
        this.f15988s = (LinearLayout) view2.findViewById(R.id.smart_select_meta_text_card_view);
        m7704e();
        TextView textView = (TextView) view2.findViewById(R.id.smart_select_meta_text);
        this.f15974H = textView;
        textView.setOnLongClickListener(new ViewOnLongClickListenerC6367c(0));
        TextView textView2 = (TextView) view2.findViewById(R.id.smart_select_meta_text_card_copy_button);
        this.f15975L = textView2;
        textView2.setOnClickListener(this);
        SepWrapper.TextView.m6669a(this.f15975L, context.getColor(R.color.highlight_button_text_color));
        if (Settings.System.getInt(context.getContentResolver(), "show_button_background", 0) != 0) {
            this.f15975L.setTextColor(context.getColor(R.color.smart_select_meta_text_card_view_title_color));
        }
        TextView textView3 = (TextView) view2.findViewById(R.id.smart_select_meta_text_card_share_button);
        this.f15976M = textView3;
        textView3.setOnClickListener(this);
        SepWrapper.TextView.m6669a(this.f15976M, context.getColor(R.color.highlight_button_text_color));
        if (Settings.System.getInt(context.getContentResolver(), "show_button_background", 0) != 0) {
            this.f15976M.setTextColor(context.getColor(R.color.smart_select_meta_text_card_view_title_color));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m7700a() {
        Log.m6504d("ShapePreviewToolbarController", "enablePinToTopBtn()");
        this.f15984c.setEnabled(true);
        this.f15985d.setEnabled(true);
    }

    /* JADX INFO: renamed from: b */
    public final void m7701b() {
        Log.m6504d("ShapePreviewToolbarController", "showPreviewToolbar()");
        View view = this.f15983b;
        view.setAlpha(0.0f);
        view.setVisibility(0);
        view.animate().setInterpolator(new SineInOut33()).alpha(1.0f).setDuration(150L).start();
    }

    /* JADX INFO: renamed from: c */
    public final void m7702c() {
        LinearLayout linearLayout = this.f15987f;
        if (linearLayout != null) {
            SmartSelectAnimator.m7750c(linearLayout, 150L, 1.0f, 0.0f);
        }
        this.f15983b.animate().setInterpolator(new SineInOut33()).alpha(0.0f).setDuration(150L).withEndAction(new RunnableC4750h(16, this)).start();
    }

    /* JADX INFO: renamed from: d */
    public final boolean m7703d() {
        LinearLayout linearLayout = this.f15988s;
        return linearLayout != null && linearLayout.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: e */
    public final void m7704e() {
        int iRound;
        boolean zM6343u0 = DeviceUtils.m6343u0();
        LinearLayout linearLayout = this.f15988s;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        Context context = this.f15982a;
        if (((Activity) context).isInMultiWindowMode()) {
            iRound = DeviceUtils.m6285J(context, false).width() - (context.getResources().getDimensionPixelSize(R.dimen.smart_select_extract_text_dialog_bottom_margin) * 2);
        } else if (context.getResources().getConfiguration().orientation == 2) {
            Point pointM6342u = DeviceUtils.m6342u(context);
            iRound = Math.round((zM6343u0 ? 0.35f : 0.6f) * pointM6342u.x);
            pointM6342u.x = iRound;
        } else if (zM6343u0) {
            Point pointM6342u2 = DeviceUtils.m6342u(context);
            iRound = Math.round(pointM6342u2.x * 0.55f);
            pointM6342u2.x = iRound;
        } else {
            iRound = DeviceUtils.m6342u(context).x;
        }
        if (layoutParams.width != iRound) {
            layoutParams.width = iRound;
            linearLayout.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m7705f(float f11) {
        Context context = this.f15982a;
        float dimension = context.getResources().getDimension(R.dimen.smart_select_toolbar_top_margin);
        float dimension2 = context.getResources().getDimension(R.dimen.smart_select_preview_toolbar_height);
        float f12 = this.f15979X;
        if (f12 <= 1.1f) {
            f12 = 1.0f;
        }
        float f13 = (f11 - dimension) - (dimension2 * f12);
        float fM6748a = StatusBarUtils.m6748a(context) + ((int) dimension);
        if (f13 < fM6748a) {
            f13 = fM6748a;
        }
        View view = this.f15983b;
        float y6 = view.getY();
        LinearLayout linearLayout = this.f15988s;
        if (y6 != f13) {
            view.setVisibility(8);
            view.setY(f13);
            if (linearLayout.getVisibility() != 0) {
                m7701b();
                return;
            }
            return;
        }
        if (view.getVisibility() == 8) {
            view.setY(f13);
            if (linearLayout.getVisibility() != 0) {
                m7701b();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.f15980Y.mo7706a(view.getId())) {
            int id2 = view.getId();
            Context context = this.f15982a;
            if (id2 == R.id.smart_select_meta_text_card_copy_button) {
                Log.m6504d("ShapePreviewToolbarController", "onClick : smart_select_meta_text_card_copy_button");
                SmartCaptureSamsungAnalyticsUtils.m6195a("331", "3311");
                ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(null, this.f15977Q));
                return;
            }
            if (id2 == R.id.smart_select_meta_text_card_share_button) {
                Log.m6504d("ShapePreviewToolbarController", "onClick : smart_select_meta_text_card_share_button");
                SmartCaptureSamsungAnalyticsUtils.m6195a("331", "3312");
                String str = this.f15977Q;
                if (str == null || str.isEmpty()) {
                    return;
                }
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setFlags(268435456);
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.TEXT", str);
                Intent intent2 = new Intent("com.android.intentresolver.action.DELETE_AFTER_SHARING");
                intent2.setClass(context, DeleteAfterSharingCheckboxReceiver.class);
                intent2.putExtra("share_text_only", true);
                context.startActivity(Intent.createChooser(intent, null, PendingIntent.getBroadcast(context, 0, intent2, 167772160).getIntentSender()));
            }
        }
    }
}
