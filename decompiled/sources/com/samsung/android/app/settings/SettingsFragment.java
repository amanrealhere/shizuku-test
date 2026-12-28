package com.samsung.android.app.settings;

import android.app.AlertDialog;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.fragment.app.C0421a1;
import androidx.preference.DropDownPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import androidx.preference.PreferenceScreen;
import androidx.preference.SwitchPreferenceCompat;
import androidx.recyclerview.widget.C0610o;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.samsung.android.app.settings.developermenu.DeveloperMenuActivity;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DexUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.file.MediaSaveUtil;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper$Build$VERSION;
import com.samsung.android.app.smartcapture.baseutil.setting.SettingsLargeScreenModeHelper;
import com.samsung.android.app.smartcapture.baseutil.setting.SmartCaptureSettingsUtils;
import com.samsung.android.app.smartcapture.baseutil.view.NavigationBarUtils;
import com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderService;
import com.samsung.android.app.smartcapture.screenrecorder.provider.ScreenRecorderProvider;
import com.samsung.android.app.smartcapture.screenrecorder.util.MediaUtil;
import com.samsung.android.app.smartcapture.screenrecorder.util.ScreenRecorderSharePreference;
import com.samsung.android.app.smartcapture.screenrecorder.util.ScreenRecorderUtils;
import com.samsung.android.imagetranslation.common.Config;
import com.samsung.android.sivs.p073ai.sdkcommon.language.LlmServiceConst;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import mh.RunnableC7272e;
import p039c.RunnableC1247i;
import p044c4.C1543n;
import p133f.AbstractC4446c;
import p139f5.RunnableC4570b0;
import p303m5.AbstractC7191v;
import p303m5.C7165c0;
import p303m5.C7195z;
import p303m5.InterfaceC7192w;
import p491v.C10569o2;
import p491v.InterfaceC10557m0;
import pg.C8229f;

/* JADX INFO: loaded from: classes.dex */
public class SettingsFragment extends AbstractC7191v {

    /* JADX INFO: renamed from: A2 */
    public DropDownPreference f10008A2;

    /* JADX INFO: renamed from: B2 */
    public ProfileSizePreference f10009B2;

    /* JADX INFO: renamed from: C2 */
    public SwitchPreferenceCompat f10010C2;

    /* JADX INFO: renamed from: D2 */
    public SwitchPreferenceCompat f10011D2;

    /* JADX INFO: renamed from: E2 */
    public AlertDialog f10012E2 = null;

    /* JADX INFO: renamed from: F2 */
    public FolderPickerPreference f10013F2;

    /* JADX INFO: renamed from: G2 */
    public ScreenRecorderSharePreference f10014G2;

    /* JADX INFO: renamed from: H2 */
    public NavigationBarHeightPreference f10015H2;

    /* JADX INFO: renamed from: I2 */
    public final ArrayList f10016I2;

    /* JADX INFO: renamed from: J2 */
    public final ArrayList f10017J2;

    /* JADX INFO: renamed from: K2 */
    public final ArrayList f10018K2;

    /* JADX INFO: renamed from: L2 */
    public final Handler f10019L2;

    /* JADX INFO: renamed from: M2 */
    public String f10020M2;

    /* JADX INFO: renamed from: N2 */
    public int f10021N2;

    /* JADX INFO: renamed from: O2 */
    public boolean f10022O2;

    /* JADX INFO: renamed from: P2 */
    public final RunnableC7272e f10023P2;

    /* JADX INFO: renamed from: Q2 */
    public RunnableC4570b0 f10024Q2;

    /* JADX INFO: renamed from: R2 */
    public RunnableC1247i f10025R2;

    /* JADX INFO: renamed from: S2 */
    public final ContentObserver f10026S2;

    /* JADX INFO: renamed from: T2 */
    public final AbstractC4446c f10027T2;

    /* JADX INFO: renamed from: U2 */
    public final AbstractC4446c f10028U2;

    /* JADX INFO: renamed from: V2 */
    public final ContentObserver f10029V2;

    /* JADX INFO: renamed from: q2 */
    public Context f10030q2;

    /* JADX INFO: renamed from: r2 */
    public PreferenceCategory f10031r2;

    /* JADX INFO: renamed from: s2 */
    public PreferenceCategory f10032s2;

    /* JADX INFO: renamed from: t2 */
    public SecSwitchPreferenceScreen f10033t2;

    /* JADX INFO: renamed from: u2 */
    public SwitchPreferenceCompat f10034u2;

    /* JADX INFO: renamed from: v2 */
    public SwitchPreferenceCompat f10035v2;

    /* JADX INFO: renamed from: w2 */
    public SwitchPreferenceCompat f10036w2;

    /* JADX INFO: renamed from: x2 */
    public DropDownPreference f10037x2;

    /* JADX INFO: renamed from: y2 */
    public FolderPickerPreference f10038y2;

    /* JADX INFO: renamed from: z2 */
    public DropDownPreference f10039z2;

    public SettingsFragment() {
        new ArrayList();
        this.f10016I2 = new ArrayList();
        this.f10017J2 = new ArrayList();
        this.f10018K2 = new ArrayList();
        this.f10019L2 = new Handler(Looper.getMainLooper());
        this.f10020M2 = null;
        this.f10021N2 = 0;
        this.f10022O2 = false;
        this.f10023P2 = new RunnableC7272e(11, this);
        this.f10026S2 = new ContentObserver(new Handler()) { // from class: com.samsung.android.app.settings.SettingsFragment.1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z9, Uri uri) {
                boolean zEquals = uri.equals(Settings.System.getUriFor("enable_smart_capture"));
                SettingsFragment settingsFragment = SettingsFragment.this;
                if (zEquals) {
                    if (settingsFragment.f10033t2 != null) {
                        settingsFragment.f10033t2.m1666G(Settings.System.getInt(settingsFragment.f10030q2.getContentResolver(), "enable_smart_capture", 1) != 0);
                        SwitchPreferenceCompat switchPreferenceCompat = settingsFragment.f10035v2;
                        if (switchPreferenceCompat != null) {
                            switchPreferenceCompat.mo1657y(settingsFragment.f10033t2.f2632Q2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (uri.equals(Settings.System.getUriFor("exclude_systemui_screenshots"))) {
                    if (settingsFragment.f10034u2 != null) {
                        settingsFragment.f10034u2.m1666G(Settings.System.getInt(settingsFragment.f10030q2.getContentResolver(), "exclude_systemui_screenshots", 0) != 0);
                        return;
                    }
                    return;
                }
                if (uri.equals(Settings.System.getUriFor("delete_shared_screenshots"))) {
                    if (settingsFragment.f10035v2 != null) {
                        settingsFragment.f10035v2.m1666G(Settings.System.getInt(settingsFragment.f10030q2.getContentResolver(), "delete_shared_screenshots", 0) != 0);
                    }
                } else if (uri.equals(Settings.System.getUriFor("save_original_screenshots"))) {
                    if (settingsFragment.f10036w2 != null) {
                        settingsFragment.f10036w2.m1666G(Settings.System.getInt(settingsFragment.f10030q2.getContentResolver(), "save_original_screenshots", 0) != 0);
                    }
                } else {
                    if (!uri.equals(Settings.System.getUriFor("smart_capture_screenshot_format")) || settingsFragment.f10037x2 == null) {
                        return;
                    }
                    int i11 = !Settings.System.getString(settingsFragment.f10030q2.getContentResolver(), "smart_capture_screenshot_format").equals("JPG") ? 1 : 0;
                    settingsFragment.f10037x2.m1632H((CharSequence) settingsFragment.f10016I2.get(i11));
                    settingsFragment.f10037x2.m1623J(i11);
                }
            }
        };
        this.f10027T2 = registerForActivityResult(new C0421a1(2), new C8229f(this, 0));
        this.f10028U2 = registerForActivityResult(new C0421a1(2), new C8229f(this, 1));
        this.f10029V2 = new ContentObserver(new Handler()) { // from class: com.samsung.android.app.settings.SettingsFragment.2
            @Override // android.database.ContentObserver
            public final void onChange(boolean z9) {
                SettingsFragment settingsFragment = SettingsFragment.this;
                Bundle bundleCall = settingsFragment.f10030q2.getContentResolver().call(ScreenRecorderProvider.f14202s, "getScreenRecorderStatus()", (String) null, (Bundle) null);
                if (bundleCall != null) {
                    int i11 = bundleCall.getInt("screen_recorder_status");
                    Log.m6504d("SettingsFragment", "onChangeRecordingState: " + i11);
                    if (i11 != 1) {
                        if (i11 == 0) {
                            settingsFragment.onResume();
                            return;
                        }
                        return;
                    }
                    settingsFragment.m5497o(DeviceUtils.m6333p0(settingsFragment.f10030q2, ScreenRecorderService.class.getName()));
                    ProfileSizePreference profileSizePreference = settingsFragment.f10009B2;
                    if (profileSizePreference != null) {
                        profileSizePreference.m5485H(false);
                    }
                    FolderPickerPreference folderPickerPreference = settingsFragment.f10013F2;
                    if (folderPickerPreference != null) {
                        folderPickerPreference.m5481H(false);
                    }
                }
            }
        };
    }

    @Override // p303m5.AbstractC7191v, p303m5.InterfaceC7163b0
    /* JADX INFO: renamed from: a */
    public final boolean mo5492a(Preference preference) {
        if ("key_screenshot_toolbar".equals(preference.f2563Y)) {
            HashMap map = SamsungAnalyticsUtils.f12841a;
            SmartCaptureSamsungAnalyticsUtils.m6195a("400", "4001");
            Intent intent = new Intent(getActivity(), (Class<?>) PreferenceSettingsActivity.class);
            intent.putExtra("launched_from_settings", true);
            intent.setAction("key_screenshot_toolbar");
            startActivity(intent);
        }
        if ("key_ai_select".equals(preference.f2563Y)) {
            startActivity(new Intent(getActivity(), (Class<?>) DeveloperMenuActivity.class));
        }
        if ("key_permissions".equals(preference.f2563Y)) {
            Intent intent2 = new Intent(getActivity(), (Class<?>) PreferenceSettingsActivity.class);
            intent2.putExtra("launched_from_settings", true);
            intent2.setAction("key_permissions");
            startActivity(intent2);
        }
        if ("key_about_samsung_capture".equals(preference.f2563Y)) {
            HashMap map2 = SamsungAnalyticsUtils.f12841a;
            SmartCaptureSamsungAnalyticsUtils.m6196b("400", "4024", "About Samsung Capture");
            Intent intent3 = new Intent(this.f10030q2, (Class<?>) AboutSamsungCaptureActivity.class);
            intent3.addFlags(603979776);
            intent3.putExtra("launched_from_settings", true);
            intent3.setAction("key_about_samsung_capture");
            startActivity(intent3);
        }
        return super.mo5492a(preference);
    }

    @Override // p303m5.AbstractC7191v
    /* JADX INFO: renamed from: h */
    public final LinearLayoutManager mo5493h() {
        return new LinearLayoutManager(1);
    }

    @Override // p303m5.AbstractC7191v
    /* JADX INFO: renamed from: i */
    public final void mo5030i(String str) {
    }

    /* JADX INFO: renamed from: l */
    public final int m5494l(boolean z9) {
        int color = getResources().getColor(R.color.colorPrimaryDark);
        return z9 ? color : Color.argb(LlmServiceConst.Error.Code.DEVICE_INIT_ERROR, Color.red(color), Color.green(color), Color.blue(color));
    }

    /* JADX INFO: renamed from: m */
    public final void m5495m(Bundle bundle, String str, Preference preference) {
        if (bundle == null || !bundle.containsKey(str) || bundle.getBundle(str) == null) {
            return;
        }
        if (bundle.getBundle(str).getBoolean("hide")) {
            this.f30530b.f30460g.m1661J(preference);
        } else if (bundle.getBundle(str).getBoolean("grayout")) {
            preference.mo1657y(false);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m5496n() {
        if (NavigationBarUtils.m6736b(this.f10030q2) == 0) {
            this.f30530b.f30460g.m1658G(this.f10015H2);
            this.f10022O2 = true;
        } else {
            this.f30530b.f30460g.m1661J(this.f10015H2);
            this.f10022O2 = false;
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m5497o(boolean z9) {
        String string;
        InterfaceC10557m0 interfaceC10557m0;
        int i11;
        String string2;
        int i12;
        InterfaceC10557m0 interfaceC10557m1;
        boolean z11 = !z9 && (!DexUtils.m6361j(this.f10030q2) || DexUtils.m6356e(this.f10030q2));
        DropDownPreference dropDownPreference = this.f10039z2;
        if (dropDownPreference != null) {
            dropDownPreference.mo1657y(z11);
            this.f10039z2.m1638B(z11);
            AppCompatSpinner appCompatSpinner = this.f10039z2.f2530c3;
            if (appCompatSpinner != null && (interfaceC10557m1 = appCompatSpinner.f1011f) != null && interfaceC10557m1.isShowing()) {
                interfaceC10557m1.dismiss();
            }
            String strM7191d = this.f10014G2.m7191d(this.f10030q2, "video_quality", "1080");
            strM7191d.getClass();
            if (strM7191d.equals("480")) {
                Locale locale = Locale.getDefault();
                try {
                    i11 = Integer.parseInt(strM7191d);
                } catch (NumberFormatException unused) {
                    Log.m6502b("SettingsFragment", "getVideoSettingValue : Invalid number format.");
                    i11 = MediaUtil.m7183c(null, Config.MAX_UPSCALE_LENGTH, ScreenRecorderUtils.m7199e(null, Config.MAX_UPSCALE_LENGTH)).x;
                }
                string2 = getString(R.string.video_quality_low, String.format(locale, "%d", Integer.valueOf(i11)));
            } else if (strM7191d.equals("720")) {
                Locale locale2 = Locale.getDefault();
                try {
                    i12 = Integer.parseInt(strM7191d);
                } catch (NumberFormatException unused2) {
                    Log.m6502b("SettingsFragment", "getVideoSettingValue : Invalid number format.");
                    i12 = MediaUtil.m7183c(null, Config.MAX_UPSCALE_LENGTH, ScreenRecorderUtils.m7199e(null, Config.MAX_UPSCALE_LENGTH)).x;
                }
                string2 = getString(R.string.video_quality_medium, String.format(locale2, "%d", Integer.valueOf(i12)));
            } else {
                string2 = getString(R.string.video_quality_high, String.format(Locale.getDefault(), "%d", Integer.valueOf(MediaUtil.m7183c(null, Config.MAX_UPSCALE_LENGTH, ScreenRecorderUtils.m7199e(null, Config.MAX_UPSCALE_LENGTH)).x)));
            }
            ArrayList arrayList = this.f10017J2;
            int iIndexOf = arrayList.indexOf(string2);
            this.f10039z2.m1632H((CharSequence) arrayList.get(iIndexOf));
            this.f10039z2.m1623J(iIndexOf);
            DropDownPreference dropDownPreference2 = this.f10039z2;
            dropDownPreference2.f2557N2 = m5494l(dropDownPreference2.mo1649i());
            dropDownPreference2.f2556M2 = true;
        }
        DropDownPreference dropDownPreference3 = this.f10008A2;
        if (dropDownPreference3 != null) {
            dropDownPreference3.mo1657y(z11);
            this.f10008A2.m1638B(z11);
            AppCompatSpinner appCompatSpinner2 = this.f10008A2.f2530c3;
            if (appCompatSpinner2 != null && (interfaceC10557m0 = appCompatSpinner2.f1011f) != null && interfaceC10557m0.isShowing()) {
                interfaceC10557m0.dismiss();
            }
            String strM7191d2 = this.f10014G2.m7191d(this.f10030q2, "record_sound", "media_sound");
            strM7191d2.getClass();
            if (strM7191d2.equals("all_sounds_with_mic")) {
                string = getString(R.string.sound_all);
            } else {
                string = !strM7191d2.equals("mute") ? getString(R.string.sound_media) : getString(R.string.no_sound);
            }
            ArrayList arrayList2 = this.f10018K2;
            int iIndexOf2 = arrayList2.indexOf(string);
            this.f10008A2.m1632H((CharSequence) arrayList2.get(iIndexOf2));
            this.f10008A2.m1623J(iIndexOf2);
            DropDownPreference dropDownPreference4 = this.f10008A2;
            dropDownPreference4.f2557N2 = m5494l(dropDownPreference4.mo1649i());
            dropDownPreference4.f2556M2 = true;
        }
        SwitchPreferenceCompat switchPreferenceCompat = this.f10010C2;
        if (switchPreferenceCompat != null) {
            switchPreferenceCompat.mo1657y(z11);
            this.f10010C2.m1638B(z11);
            this.f10010C2.m1666G(this.f10014G2.m7189b(this.f10030q2, "show_taps_and_touches", false));
        }
        SwitchPreferenceCompat switchPreferenceCompat2 = this.f10011D2;
        if (switchPreferenceCompat2 != null) {
            switchPreferenceCompat2.mo1657y(z11);
            this.f10011D2.m1638B(z11);
            this.f10011D2.m1666G(this.f10014G2.m7189b(this.f10030q2, "record_top_flex_mode", true));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        RecyclerView recyclerView = this.f30531c;
        if (recyclerView != null) {
            C1543n c1543n = recyclerView.f2853x4;
            Context context = this.f10030q2;
            HashMap map = DeviceUtils.f12964a;
            if (Settings.System.getInt(context.getContentResolver(), "easy_mode_switch", 1) != 0) {
                recyclerView.setItemAnimator(new C0610o());
                c1543n.f6281m = recyclerView;
                c1543n.m3429m(true, false, true);
                recyclerView.invalidate();
                c1543n.m3428l(getResources().getColor(R.color.settings_list_faded_edge_color, null), new RunnableC7272e(10, recyclerView));
                recyclerView.invalidate();
            }
            int iM6694a = SettingsLargeScreenModeHelper.m6694a(this.f10030q2);
            recyclerView.setPadding(iM6694a, recyclerView.getPaddingTop(), iM6694a, recyclerView.getPaddingBottom());
            recyclerView.setClipToPadding(false);
            recyclerView.setScrollBarStyle(33554432);
        }
    }

    @Override // p303m5.AbstractC7191v, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m5496n();
    }

    @Override // p303m5.AbstractC7191v, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        FolderPickerPreference folderPickerPreference;
        ProfileSizePreference profileSizePreference;
        FolderPickerPreference folderPickerPreference2;
        SwitchPreferenceCompat switchPreferenceCompat;
        Preference preferenceM15513f;
        super.onCreate(bundle);
        this.f10030q2 = getActivity().getApplicationContext();
        C7165c0 c7165c0 = this.f30530b;
        if (c7165c0 == null) {
            throw new RuntimeException("This should be called after super.onCreate.");
        }
        m15515k(c7165c0.m15505c(requireContext(), R.xml.settings_menu, this.f30530b.f30460g));
        Context context = getContext();
        if (!context.getSharedPreferences(context.getPackageName() + "_preferences", 0).getBoolean("key_ai_select", false) && (preferenceM15513f = m15513f("key_ai_select")) != null && preferenceM15513f.f2580q2) {
            preferenceM15513f.f2580q2 = false;
            C7195z c7195z = preferenceM15513f.f2542B2;
            if (c7195z != null) {
                c7195z.onPreferenceVisibilityChange(preferenceM15513f);
            }
        }
        this.f10031r2 = (PreferenceCategory) m15513f("key_category_screenshots");
        this.f10032s2 = (PreferenceCategory) m15513f("key_category_screen_recorder");
        SecSwitchPreferenceScreen secSwitchPreferenceScreen = (SecSwitchPreferenceScreen) m15513f("key_screenshot_toolbar");
        this.f10033t2 = secSwitchPreferenceScreen;
        if (secSwitchPreferenceScreen != null) {
            secSwitchPreferenceScreen.f10000c3 = true;
            secSwitchPreferenceScreen.f2569e = this;
        }
        this.f10034u2 = (SwitchPreferenceCompat) m15513f("key_hide_status_and_navigation_bars");
        if (!NavigationBarUtils.m6737c(this.f10030q2) && (switchPreferenceCompat = this.f10034u2) != null) {
            switchPreferenceCompat.m1639C(getString(R.string.hide_status_bar));
        }
        SwitchPreferenceCompat switchPreferenceCompat2 = this.f10034u2;
        if (switchPreferenceCompat2 != null) {
            switchPreferenceCompat2.f2569e = this;
        }
        SwitchPreferenceCompat switchPreferenceCompat3 = (SwitchPreferenceCompat) m15513f("key_delete_shared_screenshots");
        this.f10035v2 = switchPreferenceCompat3;
        if (switchPreferenceCompat3 != null) {
            switchPreferenceCompat3.f2569e = this;
        }
        SwitchPreferenceCompat switchPreferenceCompat4 = (SwitchPreferenceCompat) m15513f("key_save_original_screenshots");
        this.f10036w2 = switchPreferenceCompat4;
        if (switchPreferenceCompat4 != null) {
            switchPreferenceCompat4.f2569e = this;
        }
        if (SepWrapper$Build$VERSION.m6645a() <= 140000) {
            this.f30530b.f30460g.m1661J(this.f10036w2);
        }
        DropDownPreference dropDownPreference = (DropDownPreference) m15513f("key_screenshot_format");
        this.f10037x2 = dropDownPreference;
        if (dropDownPreference != null) {
            String string = getString(R.string.screenshot_format_jpg);
            ArrayList arrayList = this.f10016I2;
            arrayList.add(string);
            arrayList.add(getString(R.string.screenshot_format_png));
            DropDownPreference dropDownPreference2 = this.f10037x2;
            dropDownPreference2.f2533W2 = (CharSequence[]) arrayList.toArray(new CharSequence[arrayList.size()]);
            C10569o2 c10569o2 = dropDownPreference2.f2529b3;
            c10569o2.clear();
            CharSequence[] charSequenceArr = dropDownPreference2.f2533W2;
            if (charSequenceArr != null) {
                for (CharSequence charSequence : charSequenceArr) {
                    c10569o2.add(charSequence.toString());
                }
            }
            this.f10037x2.f2534X2 = (CharSequence[]) arrayList.toArray(new CharSequence[arrayList.size()]);
            this.f10037x2.f2569e = this;
        }
        this.f10038y2 = (FolderPickerPreference) m15513f("key_screenshot_folder_picker");
        if (SmartCaptureSettingsUtils.m6696b() && (folderPickerPreference2 = this.f10038y2) != null) {
            folderPickerPreference2.f2570f = new C8229f(this, 2);
        }
        this.f10014G2 = ScreenRecorderSharePreference.f14444c;
        DropDownPreference dropDownPreference3 = (DropDownPreference) m15513f("key_screen_recorder_video_settings");
        this.f10039z2 = dropDownPreference3;
        if (dropDownPreference3 != null) {
            String string2 = getString(R.string.video_quality_high, String.format(Locale.getDefault(), "%d", Integer.valueOf(MediaUtil.m7183c(null, Config.MAX_UPSCALE_LENGTH, ScreenRecorderUtils.m7199e(null, Config.MAX_UPSCALE_LENGTH)).x)));
            ArrayList arrayList2 = this.f10017J2;
            arrayList2.add(string2);
            arrayList2.add(getString(R.string.video_quality_medium, String.format(Locale.getDefault(), "%d", Integer.valueOf("720"))));
            arrayList2.add(getString(R.string.video_quality_low, String.format(Locale.getDefault(), "%d", Integer.valueOf("480"))));
            DropDownPreference dropDownPreference4 = this.f10039z2;
            dropDownPreference4.f2533W2 = (CharSequence[]) arrayList2.toArray(new CharSequence[arrayList2.size()]);
            C10569o2 c10569o3 = dropDownPreference4.f2529b3;
            c10569o3.clear();
            CharSequence[] charSequenceArr2 = dropDownPreference4.f2533W2;
            if (charSequenceArr2 != null) {
                for (CharSequence charSequence2 : charSequenceArr2) {
                    c10569o3.add(charSequence2.toString());
                }
            }
            this.f10039z2.f2534X2 = (CharSequence[]) arrayList2.toArray(new CharSequence[arrayList2.size()]);
            this.f10039z2.f2569e = this;
        }
        DropDownPreference dropDownPreference5 = (DropDownPreference) m15513f("key_screen_recorder_sound_settings");
        this.f10008A2 = dropDownPreference5;
        if (dropDownPreference5 != null) {
            String string3 = getString(R.string.no_sound);
            ArrayList arrayList3 = this.f10018K2;
            arrayList3.add(string3);
            arrayList3.add(getString(R.string.sound_media));
            arrayList3.add(getString(R.string.sound_all));
            DropDownPreference dropDownPreference6 = this.f10008A2;
            dropDownPreference6.f2533W2 = (CharSequence[]) arrayList3.toArray(new CharSequence[arrayList3.size()]);
            C10569o2 c10569o4 = dropDownPreference6.f2529b3;
            c10569o4.clear();
            CharSequence[] charSequenceArr3 = dropDownPreference6.f2533W2;
            if (charSequenceArr3 != null) {
                for (CharSequence charSequence3 : charSequenceArr3) {
                    c10569o4.add(charSequence3.toString());
                }
            }
            this.f10008A2.f2534X2 = (CharSequence[]) arrayList3.toArray(new CharSequence[arrayList3.size()]);
            this.f10008A2.f2569e = this;
        }
        this.f10009B2 = (ProfileSizePreference) m15513f("key_screen_recorder_profile_size_settings");
        if (DeviceUtils.m6290O() && (profileSizePreference = this.f10009B2) != null) {
            profileSizePreference.f2570f = new C8229f(this, 3);
        }
        SwitchPreferenceCompat switchPreferenceCompat5 = (SwitchPreferenceCompat) m15513f("key_show_taps_and_touches");
        this.f10010C2 = switchPreferenceCompat5;
        if (switchPreferenceCompat5 != null) {
            switchPreferenceCompat5.f2569e = this;
        }
        SwitchPreferenceCompat switchPreferenceCompat6 = (SwitchPreferenceCompat) m15513f("key_record_top_flex_mode");
        this.f10011D2 = switchPreferenceCompat6;
        if (switchPreferenceCompat6 != null) {
            switchPreferenceCompat6.f2569e = this;
        }
        this.f10013F2 = (FolderPickerPreference) m15513f("key_screen_recorder_folder_picker");
        if (SmartCaptureSettingsUtils.m6696b() && (folderPickerPreference = this.f10013F2) != null) {
            folderPickerPreference.f2570f = new C8229f(this, 4);
            if (DeviceUtils.m6333p0(this.f10030q2, ScreenRecorderService.class.getName()) || (DexUtils.m6361j(this.f10030q2) && !DexUtils.m6356e(this.f10030q2))) {
                this.f10013F2.m5481H(false);
            }
        }
        if (Rune.f13079p) {
            if (!ScreenRecorderUtils.m7204j()) {
                this.f30530b.f30460g.m1661J(this.f10009B2);
            }
            if (!Rune.f13069k) {
                this.f30530b.f30460g.m1661J(this.f10011D2);
            }
        } else {
            this.f30530b.f30460g.m1661J(this.f10031r2);
            this.f30530b.f30460g.m1661J(this.f10032s2);
            this.f30530b.f30460g.m1661J(this.f10008A2);
            this.f30530b.f30460g.m1661J(this.f10039z2);
            this.f30530b.f30460g.m1661J(this.f10009B2);
            this.f30530b.f30460g.m1661J(this.f10010C2);
            this.f30530b.f30460g.m1661J(this.f10011D2);
            this.f30530b.f30460g.m1661J(this.f10013F2);
        }
        if (!SmartCaptureSettingsUtils.m6696b()) {
            FolderPickerPreference folderPickerPreference3 = this.f10038y2;
            if (folderPickerPreference3 != null) {
                this.f30530b.f30460g.m1661J(folderPickerPreference3);
            }
            FolderPickerPreference folderPickerPreference4 = this.f10013F2;
            if (folderPickerPreference4 != null) {
                this.f30530b.f30460g.m1661J(folderPickerPreference4);
            }
        }
        this.f10015H2 = (NavigationBarHeightPreference) m15513f("key_category_bottom_height");
        m5496n();
        SettingsUtils.m5503f(this.f10030q2);
        Intent intent = getActivity().getIntent();
        if (intent == null || TextUtils.isEmpty(intent.getStringExtra(":settings:fragment_args_key"))) {
            return;
        }
        this.f10020M2 = intent.getStringExtra(":settings:fragment_args_key");
    }

    @Override // p303m5.AbstractC7191v, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        RunnableC4570b0 runnableC4570b0 = this.f10024Q2;
        Handler handler = this.f10019L2;
        if (runnableC4570b0 != null) {
            handler.removeCallbacks(runnableC4570b0);
            this.f10024Q2 = null;
        }
        RunnableC1247i runnableC1247i = this.f10025R2;
        if (runnableC1247i != null) {
            handler.removeCallbacks(runnableC1247i);
            this.f10025R2 = null;
        }
        handler.removeCallbacksAndMessages(null);
        super.onDestroyView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        boolean z9 = this.f10030q2.getContentResolver().call(ScreenRecorderProvider.f14202s, "getScreenRecorderStatus()", (String) null, (Bundle) null).getInt("screen_recorder_status") != 0;
        boolean z11 = !z9 && (!DexUtils.m6361j(this.f10030q2) || DexUtils.m6356e(this.f10030q2));
        Bundle bundleM5498a = SettingsUtils.m5498a(this.f10030q2);
        if (this.f10033t2 != null) {
            boolean z12 = Settings.System.getInt(this.f10030q2.getContentResolver(), "enable_smart_capture", 1) != 0;
            this.f10033t2.m1666G(z12);
            SecSwitchPreferenceScreen secSwitchPreferenceScreen = this.f10033t2;
            secSwitchPreferenceScreen.f10000c3 = z12;
            m5495m(bundleM5498a, "smartcapture_screenshot_toolbar", secSwitchPreferenceScreen);
        }
        if (this.f10034u2 != null) {
            this.f10034u2.m1666G(Settings.System.getInt(this.f10030q2.getContentResolver(), "exclude_systemui_screenshots", 0) != 0);
        }
        if (this.f10035v2 != null) {
            boolean z13 = Settings.System.getInt(this.f10030q2.getContentResolver(), "delete_shared_screenshots", 0) != 0;
            SwitchPreferenceCompat switchPreferenceCompat = this.f10035v2;
            SecSwitchPreferenceScreen secSwitchPreferenceScreen2 = this.f10033t2;
            switchPreferenceCompat.mo1657y(secSwitchPreferenceScreen2 != null && secSwitchPreferenceScreen2.f2632Q2);
            this.f10035v2.m1666G(z13);
            m5495m(bundleM5498a, "smartcapture_delete_shared_screenshots", this.f10035v2);
        }
        if (this.f10036w2 != null) {
            this.f10036w2.m1666G(Settings.System.getInt(this.f10030q2.getContentResolver(), "save_original_screenshots", 0) != 0);
        }
        if (this.f10037x2 != null) {
            String string = Settings.System.getString(this.f10030q2.getContentResolver(), "smart_capture_screenshot_format");
            if (string == null) {
                Settings.System.putString(this.f10030q2.getContentResolver(), "smart_capture_screenshot_format", "JPG");
                string = "JPG";
            }
            int i11 = !string.equals("JPG") ? 1 : 0;
            this.f10037x2.m1632H((CharSequence) this.f10016I2.get(i11));
            this.f10037x2.m1623J(i11);
            m5495m(bundleM5498a, "smartcapture_screenshot_format", this.f10037x2);
            DropDownPreference dropDownPreference = this.f10037x2;
            dropDownPreference.f2557N2 = m5494l(dropDownPreference.mo1649i());
            dropDownPreference.f2556M2 = true;
        }
        FolderPickerPreference folderPickerPreference = this.f10038y2;
        if (folderPickerPreference != null) {
            folderPickerPreference.f9965T2 = MediaSaveUtil.m6423f(this.f10030q2);
            folderPickerPreference.m5482I();
        }
        m5497o(z9);
        ProfileSizePreference profileSizePreference = this.f10009B2;
        if (profileSizePreference != null) {
            profileSizePreference.m5485H(z11);
            this.f10009B2.m1638B(z11);
        }
        FolderPickerPreference folderPickerPreference2 = this.f10013F2;
        if (folderPickerPreference2 != null) {
            folderPickerPreference2.f9965T2 = new MediaSaveUtil.MediaSaveInfo(MediaSaveUtil.m6419b(this.f10030q2));
            folderPickerPreference2.m5482I();
            this.f10013F2.m5481H(z11);
            this.f10013F2.m1638B(z11);
        }
        if (this.f10031r2 != null) {
            ArrayList<String> arrayList = new ArrayList();
            arrayList.add("smartcapture_screenshot_toolbar");
            arrayList.add("smartcapture_delete_shared_screenshots");
            arrayList.add("smartcapture_screenshot_format");
            Bundle bundleM5498a2 = SettingsUtils.m5498a(this.f10030q2);
            if (bundleM5498a2 != null && bundleM5498a2.size() >= arrayList.size()) {
                int i12 = 0;
                for (String str : arrayList) {
                    if (bundleM5498a2.getBundle(str) != null && bundleM5498a2.getBundle(str).getBoolean("hide")) {
                        i12++;
                    }
                }
                if (i12 == arrayList.size()) {
                    this.f30530b.f30460g.m1661J(this.f10031r2);
                }
            }
        }
        if (!Rune.f13079p && DeviceUtils.m6307c0(this.f10030q2)) {
            PreferenceScreen preferenceScreen = this.f30530b.f30460g;
            for (int i13 = 0; i13 < preferenceScreen.f2593S2.size(); i13++) {
                Preference preferenceM1660I = preferenceScreen.m1660I(i13);
                if (preferenceM1660I.f2580q2) {
                    if (!(preferenceM1660I instanceof PreferenceCategory)) {
                        preferenceM1660I.f2550I2 = true;
                        preferenceM1660I.f2552K2 = 3;
                        preferenceM1660I.f2551J2 = false;
                        preferenceM1660I.f2554L2 = true;
                        break;
                    }
                    break;
                }
            }
        }
        if (z9) {
            Toast.makeText(new ContextThemeWrapper(this.f10030q2, android.R.style.Theme.DeviceDefault.Light), getResources().getString(R.string.stop_recording_to_change_settings), 0).show();
        }
        String str2 = this.f10020M2;
        RecyclerView recyclerView = this.f30531c;
        if (recyclerView != null && recyclerView.getAdapter() != null && !TextUtils.isEmpty(str2)) {
            Runnable runnable = this.f10024Q2;
            Handler handler = this.f10019L2;
            if (runnable != null) {
                handler.removeCallbacks(runnable);
            }
            Runnable runnable2 = this.f10025R2;
            if (runnable2 != null) {
                handler.removeCallbacks(runnable2);
            }
            int preferenceAdapterPosition = ((InterfaceC7192w) this.f30531c.getAdapter()).getPreferenceAdapterPosition(str2);
            RunnableC4570b0 runnableC4570b0 = new RunnableC4570b0(preferenceAdapterPosition, 6, this);
            this.f10024Q2 = runnableC4570b0;
            handler.postDelayed(runnableC4570b0, 200L);
            RunnableC1247i runnableC1247i = new RunnableC1247i(this, str2, preferenceAdapterPosition, 7);
            this.f10025R2 = runnableC1247i;
            handler.postDelayed(runnableC1247i, 600L);
        }
        this.f10020M2 = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.content.SharedPreferences$OnSharedPreferenceChangeListener, pg.d] */
    @Override // p303m5.AbstractC7191v, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        ContentResolver contentResolver = this.f10030q2.getContentResolver();
        Uri uriFor = Settings.System.getUriFor("enable_smart_capture");
        ContentObserver contentObserver = this.f10026S2;
        contentResolver.registerContentObserver(uriFor, true, contentObserver);
        contentResolver.registerContentObserver(Settings.System.getUriFor("exclude_systemui_screenshots"), true, contentObserver);
        contentResolver.registerContentObserver(Settings.System.getUriFor("delete_shared_screenshots"), true, contentObserver);
        contentResolver.registerContentObserver(Settings.System.getUriFor("smart_capture_screenshot_format"), true, contentObserver);
        contentResolver.registerContentObserver(ScreenRecorderProvider.f14202s, false, this.f10029V2);
        ScreenRecorderSharePreference screenRecorderSharePreference = this.f10014G2;
        Context context = this.f10030q2;
        ?? r5 = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: pg.d
            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                this.f34735a.m5497o(false);
            }
        };
        synchronized (screenRecorderSharePreference.f14447b) {
            try {
                context.getSharedPreferences(ScreenRecorderSharePreference.f14445d, 0).registerOnSharedPreferenceChangeListener(r5);
                screenRecorderSharePreference.f14446a = r5;
            } catch (Exception e2) {
                com.samsung.android.app.smartcapture.screenrecorder.util.Log.m7176b("ScreenRecorderSharePreference", "setOnScreenRecorderPreferenceChangeListener, Exception occurred : " + e2);
            }
        }
    }

    @Override // p303m5.AbstractC7191v, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        Log.m6504d("SettingsFragment", "onStop");
        this.f10030q2.getContentResolver().unregisterContentObserver(this.f10026S2);
        this.f10030q2.getContentResolver().unregisterContentObserver(this.f10029V2);
        ScreenRecorderSharePreference screenRecorderSharePreference = this.f10014G2;
        Context context = this.f10030q2;
        synchronized (screenRecorderSharePreference.f14447b) {
            try {
                context.getSharedPreferences(ScreenRecorderSharePreference.f14445d, 0).unregisterOnSharedPreferenceChangeListener(screenRecorderSharePreference.f14446a);
            } catch (Exception e2) {
                com.samsung.android.app.smartcapture.screenrecorder.util.Log.m7176b("ScreenRecorderSharePreference", "unregisterRecorderPreferenceChangeListener, Exception occurred : " + e2);
            }
        }
    }
}
