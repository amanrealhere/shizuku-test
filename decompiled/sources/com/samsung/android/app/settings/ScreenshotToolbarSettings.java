package com.samsung.android.app.settings;

import af.C0252j;
import android.app.AlertDialog;
import android.content.Context;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SeslSwitchBar;
import androidx.fragment.app.AbstractActivityC0464l0;
import com.samsung.android.app.settings.ScreenshotToolbarSettings;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DexUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.pkg.PackageUtils;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import java.util.ArrayList;
import java.util.HashMap;
import p303m5.AbstractC7191v;

/* JADX INFO: loaded from: classes.dex */
public class ScreenshotToolbarSettings extends AbstractC7191v {

    /* JADX INFO: renamed from: q2 */
    public View f9991q2 = null;

    /* JADX INFO: renamed from: r2 */
    public SeslSwitchBar f9992r2 = null;

    /* JADX INFO: renamed from: s2 */
    public AbstractActivityC0464l0 f9993s2 = null;

    /* JADX INFO: renamed from: t2 */
    public Context f9994t2 = null;

    /* JADX INFO: renamed from: u2 */
    public AlertDialog f9995u2 = null;

    /* JADX INFO: renamed from: v2 */
    public final ContentObserver f9996v2 = new ContentObserver(new Handler()) { // from class: com.samsung.android.app.settings.ScreenshotToolbarSettings.1
        @Override // android.database.ContentObserver
        public final void onChange(boolean z9) {
            ScreenshotToolbarSettings screenshotToolbarSettings = ScreenshotToolbarSettings.this;
            screenshotToolbarSettings.f9992r2.setChecked(Settings.System.getInt(screenshotToolbarSettings.f9994t2.getContentResolver(), "enable_smart_capture", 1) != 0);
        }
    };

    /* JADX INFO: renamed from: w2 */
    public final C0252j f9997w2 = new C0252j(this, 1);

    @Override // p303m5.AbstractC7191v
    /* JADX INFO: renamed from: i */
    public final void mo5030i(String str) {
    }

    /* JADX WARN: Code duplicated, block: B:43:0x019c  */
    /* JADX INFO: renamed from: l */
    public final void m5488l(View view) {
        String str;
        String str2;
        if (view == null) {
            return;
        }
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.screenshot_toolbar_layout_container);
        SepWrapper.LinearLayout.m6657b(linearLayout);
        SepWrapper.LinearLayout.m6656a(linearLayout, getResources().getColor(R.color.settings_default_bg_color, null));
        Context context = this.f9994t2;
        HashMap map = DeviceUtils.f12964a;
        if (context == null || Settings.System.getString(context.getContentResolver(), "current_sec_active_themepackage") == null) {
            linearLayout.setForeground(getResources().getDrawable(R.drawable.settings_rounded_corner_with_stroke_bg, null));
        }
        ((TextView) this.f9991q2.findViewById(R.id.description_title)).setText(getString(R.string.screenshot_toolbar_description));
        final TextView textView = (TextView) this.f9991q2.findViewById(R.id.description_summary);
        textView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: pg.b
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                int[] iArr = new int[2];
                TextView textView2 = textView;
                textView2.getLocationOnScreen(iArr);
                int height = textView2.getHeight();
                ScreenshotToolbarSettings screenshotToolbarSettings = this.f34731a;
                Point pointM6350y = DeviceUtils.m6350y(screenshotToolbarSettings.getContext());
                Rect rectM6328n = DeviceUtils.m6328n(screenshotToolbarSettings.getContext(), pointM6350y.x, pointM6350y.y, false, false);
                int i11 = iArr[1] + height;
                int i12 = rectM6328n.bottom;
                if (i12 < i11) {
                    textView2.setPadding(textView2.getPaddingLeft(), textView2.getPaddingTop(), textView2.getPaddingRight(), pointM6350y.y - i12);
                }
            }
        });
        String str3 = "• " + getString(R.string.screenshot_toolbar_description_details_1) + "\n";
        String str4 = "• " + getString(R.string.screenshot_toolbar_description_details_2) + "\n";
        if (PackageUtils.m6556b(this.f9994t2, "com.samsung.android.service.tagservice")) {
            str = "• " + getString(R.string.screenshot_toolbar_description_details_3) + "\n";
        } else {
            str = "";
        }
        String str5 = "• " + getString(R.string.screenshot_toolbar_description_details_4) + "\n";
        if (Rune.f13062g0) {
            str2 = String.format(str3 + str4 + str + str5 + ("• " + getString(R.string.perform_ai_select_guide)), new Object[0]);
        } else {
            str2 = String.format(str3 + str4 + str + str5, new Object[0]);
        }
        textView.setText(str2);
        ImageView imageView = (ImageView) this.f9991q2.findViewById(R.id.animation);
        View viewFindViewById = view.findViewById(R.id.image_pane);
        View viewFindViewById2 = view.findViewById(R.id.text_pane);
        if (viewFindViewById != null && viewFindViewById2 != null) {
            boolean z9 = DeviceUtils.m6343u0() || DexUtils.m6355d(this.f9994t2);
            ((LinearLayout.LayoutParams) viewFindViewById.getLayoutParams()).weight = z9 ? 0.44f : 0.505f;
            ((LinearLayout.LayoutParams) viewFindViewById2.getLayoutParams()).weight = z9 ? 0.56f : 0.495f;
            viewFindViewById.requestLayout();
            viewFindViewById2.requestLayout();
        }
        boolean zM6556b = PackageUtils.m6556b(this.f9994t2, "com.samsung.android.service.tagservice");
        int i11 = R.drawable.help_light_ai_select;
        if (zM6556b) {
            if (DeviceUtils.m6321j0(this.f9994t2)) {
                if (Rune.f13064h0) {
                    i11 = R.drawable.help_dark;
                } else {
                    i11 = R.drawable.help_dark_ai_select;
                }
            } else if (Rune.f13064h0) {
                i11 = R.drawable.help_light;
            }
        } else if (DeviceUtils.m6321j0(this.f9994t2)) {
            if (Rune.f13064h0) {
                i11 = R.drawable.help_dark_no_tag;
            } else {
                i11 = R.drawable.help_dark_ai_select;
            }
        } else if (Rune.f13064h0) {
            i11 = R.drawable.help_light_no_tag;
        }
        imageView.setImageResource(i11);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        PreferenceSettingsActivity preferenceSettingsActivity = (PreferenceSettingsActivity) getActivity();
        if (preferenceSettingsActivity != null) {
            SeslSwitchBar seslSwitchBar = preferenceSettingsActivity.f9970w2;
            this.f9992r2 = seslSwitchBar;
            seslSwitchBar.setSessionDescription(getString(R.string.settings_show_toolbar_after_capturing));
            this.f9992r2.m698f();
        }
    }

    @Override // p303m5.AbstractC7191v, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        LayoutInflater layoutInflater = (LayoutInflater) this.f9993s2.getSystemService("layout_inflater");
        ViewGroup viewGroup = (ViewGroup) getView();
        viewGroup.removeAllViewsInLayout();
        viewGroup.addView(layoutInflater.inflate(R.layout.settings_screenshot_toolbar_layout, viewGroup, false));
        m5488l(getView());
    }

    @Override // p303m5.AbstractC7191v, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AbstractActivityC0464l0 activity = getActivity();
        this.f9993s2 = activity;
        this.f9994t2 = activity.getApplicationContext();
    }

    @Override // p303m5.AbstractC7191v, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.settings_screenshot_toolbar_layout, viewGroup, false);
        this.f9991q2 = viewInflate;
        m5488l(viewInflate);
        this.f9991q2.setFocusable(false);
        return this.f9991q2;
    }

    @Override // p303m5.AbstractC7191v, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        SeslSwitchBar seslSwitchBar = this.f9992r2;
        if (seslSwitchBar.getVisibility() == 0) {
            seslSwitchBar.setVisibility(8);
            seslSwitchBar.f1105b.setOnCheckedChangeListener(null);
        }
        seslSwitchBar.f1113k2.f42113a = " ";
        seslSwitchBar.f1112j2 = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        ArrayList arrayList = this.f9992r2.f1104a;
        C0252j c0252j = this.f9997w2;
        if (!arrayList.contains(c0252j)) {
            throw new IllegalStateException("Cannot remove OnSwitchChangeListener");
        }
        arrayList.remove(c0252j);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        boolean z9 = Settings.System.getInt(this.f9994t2.getContentResolver(), "enable_smart_capture", 1) != 0;
        SeslSwitchBar seslSwitchBar = this.f9992r2;
        if (seslSwitchBar != null) {
            seslSwitchBar.setChecked(z9);
            this.f9992r2.m695c(this.f9997w2);
        }
        this.f9994t2.getContentResolver().registerContentObserver(Settings.System.getUriFor("enable_smart_capture"), true, this.f9996v2);
        Context context = this.f9994t2;
        HashMap map = SamsungAnalyticsUtils.f12841a;
        SmartCaptureSamsungAnalyticsUtils.m6199e(context, "4092", z9);
    }

    @Override // p303m5.AbstractC7191v, androidx.fragment.app.Fragment
    public final void onStop() {
        this.f9993s2.getContentResolver().unregisterContentObserver(this.f9996v2);
        super.onStop();
    }
}
