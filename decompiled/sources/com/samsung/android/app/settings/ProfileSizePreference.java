package com.samsung.android.app.settings;

import android.content.Context;
import android.graphics.Point;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SeslSeekBar;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DexUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderService;
import com.samsung.android.app.smartcapture.screenrecorder.util.ScreenRecorderUtils;
import java.util.HashMap;
import p491v.InterfaceC10520e3;

/* JADX INFO: loaded from: classes.dex */
public class ProfileSizePreference extends Preference {

    /* JADX INFO: renamed from: X2 */
    public static final float[] f9974X2 = {0.1f, 0.14f, 0.18f, 0.22f, 0.25f};

    /* JADX INFO: renamed from: Y2 */
    public static final float[] f9975Y2 = {0.16f, 0.19f, 0.22f, 0.25f, 0.28f};

    /* JADX INFO: renamed from: Q2 */
    public View f9976Q2;

    /* JADX INFO: renamed from: R2 */
    public ImageView f9977R2;

    /* JADX INFO: renamed from: S2 */
    public SeslSeekBar f9978S2;

    /* JADX INFO: renamed from: T2 */
    public int f9979T2;

    /* JADX INFO: renamed from: U2 */
    public final Context f9980U2;

    /* JADX INFO: renamed from: V2 */
    public TextView f9981V2;

    /* JADX INFO: renamed from: W2 */
    public TextView f9982W2;

    public ProfileSizePreference(Context context) {
        super(context);
        this.f2589y2 = R.layout.screen_recorder_pip_size_settings;
        this.f9980U2 = context;
    }

    /* JADX INFO: renamed from: G */
    public final void m5484G(int i11) {
        int i12;
        Log.m6504d("ProfileSizePreference", "resizeProfileImage, progress = " + i11);
        if (i11 == 0) {
            i12 = R.drawable.pip_size_1;
        } else if (i11 == 1) {
            i12 = R.drawable.pip_size_2;
        } else if (i11 != 2) {
            i12 = i11 != 3 ? R.drawable.pip_size_5 : R.drawable.pip_size_4;
        } else {
            i12 = R.drawable.pip_size_3;
        }
        ImageView imageView = this.f9977R2;
        Context context = this.f9980U2;
        imageView.setBackground(context.getDrawable(i12));
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f9976Q2.getLayoutParams();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRealMetrics(displayMetrics);
        Point point = new Point(displayMetrics.widthPixels, displayMetrics.heightPixels);
        int iMin = (int) (Math.min(point.x, point.y) * (DeviceUtils.m6309d0(context) ? f9974X2[i11] : f9975Y2[i11]));
        layoutParams.width = iMin;
        layoutParams.height = iMin;
        this.f9976Q2.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: H */
    public final void m5485H(boolean z9) {
        try {
            mo1657y(z9);
        } catch (IllegalStateException e2) {
            Log.m6503c("ProfileSizePreference", "setEnable()", e2);
        }
        if (this.f9981V2 != null) {
            Context context = this.f9980U2;
            int color = z9 ? context.getColor(R.color.settings_seek_bar_text_color) : context.getColor(R.color.screen_recorder_quick_tile_main_text_dim_color);
            this.f9981V2.setTextColor(color);
            this.f9982W2.setTextColor(color);
        }
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: o */
    public final void mo1620o(PreferenceViewHolder preferenceViewHolder) {
        super.mo1620o(preferenceViewHolder);
        View view = preferenceViewHolder.f2861a;
        this.f9976Q2 = view.findViewById(R.id.setting_profile_container);
        this.f9977R2 = (ImageView) view.findViewById(R.id.setting_profile_center_pip);
        this.f9978S2 = (SeslSeekBar) view.findViewById(R.id.settings_profile_seek_bar);
        this.f9981V2 = (TextView) view.findViewById(R.id.settings_profile_small_text);
        this.f9982W2 = (TextView) view.findViewById(R.id.settings_profile_large_text);
        Log.m6504d("ProfileSizePreference", "setProfileSeekBar");
        SeslSeekBar seslSeekBar = this.f9978S2;
        Context context = this.f9980U2;
        if (seslSeekBar != null) {
            seslSeekBar.setMode(8);
            int iM7198d = ScreenRecorderUtils.m7198d(context);
            this.f9979T2 = iM7198d;
            this.f9978S2.setProgress(iM7198d);
            m5484G(this.f9979T2);
            this.f9978S2.setOnSeekBarChangeListener(new InterfaceC10520e3() { // from class: com.samsung.android.app.settings.ProfileSizePreference.1
                @Override // p491v.InterfaceC10520e3
                /* JADX INFO: renamed from: c */
                public final void mo5107c() {
                }

                @Override // p491v.InterfaceC10520e3
                /* JADX INFO: renamed from: e */
                public final void mo5108e(SeslSeekBar seslSeekBar2) {
                }

                @Override // p491v.InterfaceC10520e3
                /* JADX INFO: renamed from: h */
                public final void mo5109h(SeslSeekBar seslSeekBar2, int i11, boolean z9) {
                    Log.m6501a("ProfileSizePreference", "onProgressChanged: " + i11 + ArcCommonLog.TAG_COMMA + z9);
                    ProfileSizePreference profileSizePreference = ProfileSizePreference.this;
                    profileSizePreference.m5484G(i11);
                    Context context2 = profileSizePreference.f9980U2;
                    ScreenRecorderUtils.m7209o(context2, seslSeekBar2.getProgress());
                    int progress = seslSeekBar2.getProgress() + 1;
                    HashMap map = SamsungAnalyticsUtils.f12841a;
                    SmartCaptureSamsungAnalyticsUtils.m6198d(context2, "4197", String.valueOf(progress));
                    SmartCaptureSamsungAnalyticsUtils.m6196b("400", "4013", String.valueOf(seslSeekBar2.getProgress() + 1));
                }
            });
            int i11 = this.f9979T2 + 1;
            HashMap map = SamsungAnalyticsUtils.f12841a;
            SmartCaptureSamsungAnalyticsUtils.m6198d(context, "4197", String.valueOf(i11));
        }
        if (DeviceUtils.m6333p0(context, ScreenRecorderService.class.getName()) || (DexUtils.m6361j(context) && !DexUtils.m6356e(context))) {
            m5485H(false);
        }
        view.setFocusable(false);
    }

    public ProfileSizePreference(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f2589y2 = R.layout.screen_recorder_pip_size_settings;
        this.f9980U2 = context;
    }

    public ProfileSizePreference(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f2589y2 = R.layout.screen_recorder_pip_size_settings;
        this.f9980U2 = context;
    }

    public ProfileSizePreference(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f2589y2 = R.layout.screen_recorder_pip_size_settings;
        this.f9980U2 = context;
    }
}
