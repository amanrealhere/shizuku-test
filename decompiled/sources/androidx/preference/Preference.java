package androidx.preference;

import af.DialogInterfaceOnDismissListenerC0250h;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.hardware.input.InputManager;
import android.os.Bundle;
import android.os.Parcelable;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.app.settings.SettingsFragment;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.reflections.ReflectionUtils;
import com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderService;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import p083d4.AbstractC3898n0;
import p228j.ViewOnClickListenerC5926a;
import p276l3.AbstractC6550b;
import p303m5.AbstractC7171f0;
import p303m5.AbstractC7191v;
import p303m5.C7165c0;
import p303m5.C7195z;
import p303m5.InterfaceC7184o;
import p303m5.InterfaceC7186q;
import p303m5.ViewOnCreateContextMenuListenerC7185p;
import p522w9.AbstractC11227oc;

/* JADX INFO: loaded from: classes.dex */
public class Preference implements Comparable<Preference> {

    /* JADX INFO: renamed from: A2 */
    public final boolean f2541A2;

    /* JADX INFO: renamed from: B2 */
    public C7195z f2542B2;

    /* JADX INFO: renamed from: C2 */
    public ArrayList f2543C2;

    /* JADX INFO: renamed from: D2 */
    public PreferenceGroup f2544D2;

    /* JADX INFO: renamed from: E2 */
    public boolean f2545E2;

    /* JADX INFO: renamed from: F2 */
    public ViewOnCreateContextMenuListenerC7185p f2546F2;

    /* JADX INFO: renamed from: G2 */
    public InterfaceC7186q f2547G2;

    /* JADX INFO: renamed from: H */
    public CharSequence f2548H;

    /* JADX INFO: renamed from: H2 */
    public final ViewOnClickListenerC5926a f2549H2;

    /* JADX INFO: renamed from: I2 */
    public boolean f2550I2;

    /* JADX INFO: renamed from: J2 */
    public boolean f2551J2;

    /* JADX INFO: renamed from: K2 */
    public int f2552K2;

    /* JADX INFO: renamed from: L */
    public CharSequence f2553L;

    /* JADX INFO: renamed from: L2 */
    public boolean f2554L2;

    /* JADX INFO: renamed from: M */
    public int f2555M;

    /* JADX INFO: renamed from: M2 */
    public boolean f2556M2;

    /* JADX INFO: renamed from: N2 */
    public int f2557N2;

    /* JADX INFO: renamed from: O2 */
    public final ColorStateList f2558O2;

    /* JADX INFO: renamed from: P2 */
    public View f2559P2;

    /* JADX INFO: renamed from: Q */
    public Drawable f2560Q;

    /* JADX INFO: renamed from: V1 */
    public final String f2561V1;

    /* JADX INFO: renamed from: X */
    public int f2562X;

    /* JADX INFO: renamed from: Y */
    public String f2563Y;

    /* JADX INFO: renamed from: Z */
    public Intent f2564Z;

    /* JADX INFO: renamed from: a */
    public final Context f2565a;

    /* JADX INFO: renamed from: b */
    public C7165c0 f2566b;

    /* JADX INFO: renamed from: c */
    public long f2567c;

    /* JADX INFO: renamed from: d */
    public boolean f2568d;

    /* JADX INFO: renamed from: e */
    public SettingsFragment f2569e;

    /* JADX INFO: renamed from: f */
    public InterfaceC7184o f2570f;

    /* JADX INFO: renamed from: h2 */
    public Bundle f2571h2;

    /* JADX INFO: renamed from: i2 */
    public boolean f2572i2;

    /* JADX INFO: renamed from: j2 */
    public boolean f2573j2;

    /* JADX INFO: renamed from: k2 */
    public boolean f2574k2;

    /* JADX INFO: renamed from: l2 */
    public final boolean f2575l2;

    /* JADX INFO: renamed from: m2 */
    public final String f2576m2;

    /* JADX INFO: renamed from: n2 */
    public final Object f2577n2;

    /* JADX INFO: renamed from: o2 */
    public boolean f2578o2;

    /* JADX INFO: renamed from: p2 */
    public boolean f2579p2;

    /* JADX INFO: renamed from: q2 */
    public boolean f2580q2;

    /* JADX INFO: renamed from: r2 */
    public final boolean f2581r2;

    /* JADX INFO: renamed from: s */
    public int f2582s;

    /* JADX INFO: renamed from: s2 */
    public final boolean f2583s2;

    /* JADX INFO: renamed from: t2 */
    public final boolean f2584t2;

    /* JADX INFO: renamed from: u2 */
    public final boolean f2585u2;

    /* JADX INFO: renamed from: v2 */
    public final boolean f2586v2;

    /* JADX INFO: renamed from: w2 */
    public final boolean f2587w2;

    /* JADX INFO: renamed from: x2 */
    public final boolean f2588x2;

    /* JADX INFO: renamed from: y2 */
    public int f2589y2;

    /* JADX INFO: renamed from: z2 */
    public int f2590z2;

    public Preference(Context context, AttributeSet attributeSet, int i11, int i12) {
        this.f2582s = EnumC1814f0.EDITION_MAX_VALUE;
        this.f2572i2 = true;
        this.f2573j2 = true;
        this.f2575l2 = true;
        this.f2578o2 = true;
        this.f2579p2 = true;
        this.f2580q2 = true;
        this.f2581r2 = true;
        this.f2583s2 = true;
        this.f2585u2 = true;
        this.f2588x2 = true;
        this.f2589y2 = R.layout.sesl_preference;
        this.f2549H2 = new ViewOnClickListenerC5926a(2, this);
        this.f2550I2 = false;
        this.f2551J2 = false;
        this.f2552K2 = 0;
        this.f2554L2 = false;
        this.f2556M2 = false;
        this.f2565a = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC7171f0.f30479f, i11, i12);
        this.f2555M = typedArrayObtainStyledAttributes.getResourceId(23, typedArrayObtainStyledAttributes.getResourceId(0, 0));
        String string = typedArrayObtainStyledAttributes.getString(27);
        this.f2563Y = string == null ? typedArrayObtainStyledAttributes.getString(6) : string;
        CharSequence text = typedArrayObtainStyledAttributes.getText(35);
        this.f2548H = text == null ? typedArrayObtainStyledAttributes.getText(4) : text;
        CharSequence text2 = typedArrayObtainStyledAttributes.getText(34);
        this.f2553L = text2 == null ? typedArrayObtainStyledAttributes.getText(7) : text2;
        this.f2582s = typedArrayObtainStyledAttributes.getInt(29, typedArrayObtainStyledAttributes.getInt(8, EnumC1814f0.EDITION_MAX_VALUE));
        String string2 = typedArrayObtainStyledAttributes.getString(22);
        this.f2561V1 = string2 == null ? typedArrayObtainStyledAttributes.getString(13) : string2;
        this.f2589y2 = typedArrayObtainStyledAttributes.getResourceId(28, typedArrayObtainStyledAttributes.getResourceId(3, R.layout.preference));
        this.f2590z2 = typedArrayObtainStyledAttributes.getResourceId(36, typedArrayObtainStyledAttributes.getResourceId(9, 0));
        this.f2541A2 = typedArrayObtainStyledAttributes.getBoolean(25, typedArrayObtainStyledAttributes.getBoolean(25, false));
        this.f2572i2 = typedArrayObtainStyledAttributes.getBoolean(21, typedArrayObtainStyledAttributes.getBoolean(2, true));
        this.f2573j2 = typedArrayObtainStyledAttributes.getBoolean(31, typedArrayObtainStyledAttributes.getBoolean(5, true));
        this.f2575l2 = typedArrayObtainStyledAttributes.getBoolean(30, typedArrayObtainStyledAttributes.getBoolean(1, true));
        String string3 = typedArrayObtainStyledAttributes.getString(19);
        this.f2576m2 = string3 == null ? typedArrayObtainStyledAttributes.getString(10) : string3;
        this.f2581r2 = typedArrayObtainStyledAttributes.getBoolean(16, typedArrayObtainStyledAttributes.getBoolean(16, this.f2573j2));
        this.f2583s2 = typedArrayObtainStyledAttributes.getBoolean(17, typedArrayObtainStyledAttributes.getBoolean(17, this.f2573j2));
        if (typedArrayObtainStyledAttributes.hasValue(18)) {
            this.f2577n2 = mo1627r(typedArrayObtainStyledAttributes, 18);
        } else if (typedArrayObtainStyledAttributes.hasValue(11)) {
            this.f2577n2 = mo1627r(typedArrayObtainStyledAttributes, 11);
        }
        this.f2588x2 = typedArrayObtainStyledAttributes.getBoolean(32, typedArrayObtainStyledAttributes.getBoolean(12, true));
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(33);
        this.f2584t2 = zHasValue;
        if (zHasValue) {
            this.f2585u2 = typedArrayObtainStyledAttributes.getBoolean(33, typedArrayObtainStyledAttributes.getBoolean(14, true));
        }
        this.f2586v2 = typedArrayObtainStyledAttributes.getBoolean(24, typedArrayObtainStyledAttributes.getBoolean(15, false));
        this.f2580q2 = typedArrayObtainStyledAttributes.getBoolean(26, typedArrayObtainStyledAttributes.getBoolean(26, true));
        this.f2587w2 = typedArrayObtainStyledAttributes.getBoolean(20, typedArrayObtainStyledAttributes.getBoolean(20, false));
        typedArrayObtainStyledAttributes.recycle();
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(android.R.attr.textColorSecondary, typedValue, true);
        if (typedValue.resourceId > 0) {
            this.f2558O2 = context.getResources().getColorStateList(typedValue.resourceId);
        }
    }

    /* JADX INFO: renamed from: A */
    private void m1636A(TextView textView) {
        textView.setLineBreakWordStyle(1);
    }

    /* JADX INFO: renamed from: z */
    public static void m1637z(View view, boolean z9) {
        view.setEnabled(z9);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                m1637z(viewGroup.getChildAt(childCount), z9);
            }
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m1638B(boolean z9) {
        if (this.f2573j2 != z9) {
            this.f2573j2 = z9;
            mo1624k();
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m1639C(String str) {
        if (TextUtils.equals(str, this.f2548H)) {
            return;
        }
        this.f2548H = str;
        mo1624k();
    }

    /* JADX INFO: renamed from: D */
    public boolean mo1625D() {
        return !mo1649i();
    }

    /* JADX INFO: renamed from: E */
    public final boolean m1640E() {
        return (this.f2566b == null || !this.f2575l2 || TextUtils.isEmpty(this.f2563Y)) ? false : true;
    }

    /* JADX INFO: renamed from: F */
    public final void m1641F() {
        ArrayList arrayList;
        PreferenceScreen preferenceScreen;
        String str = this.f2576m2;
        if (str != null) {
            C7165c0 c7165c0 = this.f2566b;
            Preference preferenceM1659H = null;
            if (c7165c0 != null && (preferenceScreen = c7165c0.f30460g) != null) {
                preferenceM1659H = preferenceScreen.m1659H(str);
            }
            if (preferenceM1659H == null || (arrayList = preferenceM1659H.f2543C2) == null) {
                return;
            }
            arrayList.remove(this);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: a */
    public final void m1642a(Serializable serializable) {
        final SettingsFragment settingsFragment = this.f2569e;
        if (settingsFragment != null) {
            ArrayList arrayList = settingsFragment.f10017J2;
            ArrayList arrayList2 = settingsFragment.f10018K2;
            ArrayList arrayList3 = settingsFragment.f10016I2;
            String str = this.f2563Y;
            boolean z9 = false;
            final int i11 = 1;
            String str2 = null;
            if ("key_screenshot_toolbar".equals(str)) {
                boolean zBooleanValue = ((Boolean) serializable).booleanValue();
                if (Settings.System.getInt(settingsFragment.f10030q2.getContentResolver(), "finger_magnifier", 0) == 0 || !zBooleanValue) {
                    Settings.System.putInt(settingsFragment.f10030q2.getContentResolver(), "enable_smart_capture", zBooleanValue ? 1 : 0);
                    settingsFragment.f10033t2.m1666G(zBooleanValue);
                    settingsFragment.f10033t2.f10000c3 = zBooleanValue;
                    if (!zBooleanValue) {
                        settingsFragment.f10035v2.m1666G(false);
                        Settings.System.putInt(settingsFragment.f10030q2.getContentResolver(), "delete_shared_screenshots", 0);
                    }
                    settingsFragment.f10035v2.mo1657y(zBooleanValue);
                } else {
                    AlertDialog alertDialog = settingsFragment.f10012E2;
                    if (alertDialog != null) {
                        alertDialog.dismiss();
                        settingsFragment.f10012E2 = null;
                    }
                    String str3 = String.format(settingsFragment.getString(R.string.turn_off_ps), settingsFragment.getString(R.string.magnifier_window));
                    String str4 = String.format(settingsFragment.getString(R.string.to_use_ps_needs_to_be_turned_off), settingsFragment.getString(R.string.settings_show_toolbar_after_capturing), settingsFragment.getString(R.string.magnifier_window));
                    if (settingsFragment.getActivity() != null) {
                        AlertDialog.Builder positiveButton = new AlertDialog.Builder(settingsFragment.getActivity()).setTitle(str3).setMessage(str4).setPositiveButton(settingsFragment.getActivity().getString(R.string.turn_off), new DialogInterface.OnClickListener() { // from class: pg.e
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i12) {
                                switch (i11) {
                                    case 0:
                                        SettingsFragment settingsFragment2 = settingsFragment;
                                        Settings.System.putInt(settingsFragment2.f10030q2.getContentResolver(), "enable_smart_capture", 0);
                                        settingsFragment2.f10033t2.m1666G(false);
                                        break;
                                    default:
                                        SettingsFragment settingsFragment3 = settingsFragment;
                                        settingsFragment3.getClass();
                                        if (!Rune.f12995C) {
                                            Settings.System.putInt(settingsFragment3.f10030q2.getContentResolver(), "finger_magnifier", 0);
                                        }
                                        Settings.System.putInt(settingsFragment3.f10030q2.getContentResolver(), "enable_smart_capture", 1);
                                        settingsFragment3.f10033t2.m1666G(true);
                                        break;
                                }
                            }
                        });
                        final int i12 = z9 ? 1 : 0;
                        settingsFragment.f10012E2 = positiveButton.setNegativeButton(android.R.string.cancel, new DialogInterface.OnClickListener() { // from class: pg.e
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i13) {
                                switch (i12) {
                                    case 0:
                                        SettingsFragment settingsFragment2 = settingsFragment;
                                        Settings.System.putInt(settingsFragment2.f10030q2.getContentResolver(), "enable_smart_capture", 0);
                                        settingsFragment2.f10033t2.m1666G(false);
                                        break;
                                    default:
                                        SettingsFragment settingsFragment3 = settingsFragment;
                                        settingsFragment3.getClass();
                                        if (!Rune.f12995C) {
                                            Settings.System.putInt(settingsFragment3.f10030q2.getContentResolver(), "finger_magnifier", 0);
                                        }
                                        Settings.System.putInt(settingsFragment3.f10030q2.getContentResolver(), "enable_smart_capture", 1);
                                        settingsFragment3.f10033t2.m1666G(true);
                                        break;
                                }
                            }
                        }).setOnDismissListener(new DialogInterfaceOnDismissListenerC0250h(6, settingsFragment)).show();
                    }
                }
                HashMap map = SamsungAnalyticsUtils.f12841a;
                SmartCaptureSamsungAnalyticsUtils.m6196b("400", "4002", zBooleanValue ? "1" : "0");
                Context context = settingsFragment.f10030q2;
                SmartCaptureSamsungAnalyticsUtils.m6199e(context, "4092", Settings.System.getInt(context.getContentResolver(), "enable_smart_capture", 1) != 0);
                return;
            }
            if ("key_hide_status_and_navigation_bars".equals(str)) {
                boolean zBooleanValue2 = ((Boolean) serializable).booleanValue();
                Settings.System.putInt(settingsFragment.f10030q2.getContentResolver(), "exclude_systemui_screenshots", zBooleanValue2 ? 1 : 0);
                settingsFragment.f10034u2.m1666G(zBooleanValue2);
                HashMap map2 = SamsungAnalyticsUtils.f12841a;
                SmartCaptureSamsungAnalyticsUtils.m6196b("400", "4003", zBooleanValue2 ? "1" : "0");
                Context context2 = settingsFragment.f10030q2;
                SmartCaptureSamsungAnalyticsUtils.m6199e(context2, "4093", Settings.System.getInt(context2.getContentResolver(), "exclude_systemui_screenshots", 0) != 0);
                return;
            }
            if ("key_delete_shared_screenshots".equals(str)) {
                boolean zBooleanValue3 = ((Boolean) serializable).booleanValue();
                Settings.System.putInt(settingsFragment.f10030q2.getContentResolver(), "delete_shared_screenshots", zBooleanValue3 ? 1 : 0);
                settingsFragment.f10035v2.m1666G(zBooleanValue3);
                HashMap map3 = SamsungAnalyticsUtils.f12841a;
                SmartCaptureSamsungAnalyticsUtils.m6196b("400", "4004", zBooleanValue3 ? "1" : "0");
                Context context3 = settingsFragment.f10030q2;
                SmartCaptureSamsungAnalyticsUtils.m6199e(context3, "4094", Settings.System.getInt(context3.getContentResolver(), "delete_shared_screenshots", 0) != 0);
                return;
            }
            if ("key_save_original_screenshots".equals(str)) {
                boolean zBooleanValue4 = ((Boolean) serializable).booleanValue();
                Settings.System.putInt(settingsFragment.f10030q2.getContentResolver(), "save_original_screenshots", zBooleanValue4 ? 1 : 0);
                settingsFragment.f10036w2.m1666G(zBooleanValue4);
                HashMap map4 = SamsungAnalyticsUtils.f12841a;
                SmartCaptureSamsungAnalyticsUtils.m6196b("400", "4019", zBooleanValue4 ? "1" : "0");
                Context context4 = settingsFragment.f10030q2;
                SmartCaptureSamsungAnalyticsUtils.m6199e(context4, "4199", Settings.System.getInt(context4.getContentResolver(), "save_original_screenshots", 0) != 0);
                return;
            }
            if ("key_screenshot_format".equals(str)) {
                int iIndexOf = arrayList3.indexOf(serializable.toString());
                String str5 = iIndexOf == 0 ? "JPG" : "PNG";
                Settings.System.putString(settingsFragment.f10030q2.getContentResolver(), "smart_capture_screenshot_format", str5);
                settingsFragment.f10037x2.m1632H((CharSequence) arrayList3.get(iIndexOf));
                settingsFragment.f10037x2.m1623J(iIndexOf);
                HashMap map5 = SamsungAnalyticsUtils.f12841a;
                SmartCaptureSamsungAnalyticsUtils.m6196b("400", "4005", str5);
                SmartCaptureSamsungAnalyticsUtils.m6198d(settingsFragment.f10030q2, "4095", str5);
                return;
            }
            if ("key_screen_recorder_sound_settings".equals(str)) {
                int iIndexOf2 = arrayList2.indexOf(serializable.toString());
                if (iIndexOf2 == 0) {
                    HashMap map6 = SamsungAnalyticsUtils.f12841a;
                    SmartCaptureSamsungAnalyticsUtils.m6196b("400", "4011", "No sound");
                    SmartCaptureSamsungAnalyticsUtils.m6198d(settingsFragment.f10030q2, "4191", "No sound");
                    str2 = "mute";
                } else if (iIndexOf2 == 1) {
                    HashMap map7 = SamsungAnalyticsUtils.f12841a;
                    SmartCaptureSamsungAnalyticsUtils.m6196b("400", "4011", "Media sounds");
                    SmartCaptureSamsungAnalyticsUtils.m6198d(settingsFragment.f10030q2, "4191", "Media sounds");
                    str2 = "media_sound";
                } else if (iIndexOf2 == 2) {
                    HashMap map8 = SamsungAnalyticsUtils.f12841a;
                    SmartCaptureSamsungAnalyticsUtils.m6196b("400", "4011", "Media sounds and mic");
                    SmartCaptureSamsungAnalyticsUtils.m6198d(settingsFragment.f10030q2, "4191", "Media sounds and mic");
                    str2 = "all_sounds_with_mic";
                }
                settingsFragment.f10014G2.m7194g(settingsFragment.f10030q2, "record_sound", str2);
                settingsFragment.f10008A2.m1632H((CharSequence) arrayList2.get(iIndexOf2));
                settingsFragment.f10008A2.m1623J(iIndexOf2);
                return;
            }
            if ("key_screen_recorder_video_settings".equals(str)) {
                int iIndexOf3 = arrayList.indexOf(serializable.toString());
                if (iIndexOf3 == 0) {
                    HashMap map9 = SamsungAnalyticsUtils.f12841a;
                    SmartCaptureSamsungAnalyticsUtils.m6196b("400", "4012", "1080p");
                    SmartCaptureSamsungAnalyticsUtils.m6198d(settingsFragment.f10030q2, "4194", "1080p");
                    str2 = "1080";
                } else if (iIndexOf3 == 1) {
                    HashMap map10 = SamsungAnalyticsUtils.f12841a;
                    SmartCaptureSamsungAnalyticsUtils.m6196b("400", "4012", "720p");
                    SmartCaptureSamsungAnalyticsUtils.m6198d(settingsFragment.f10030q2, "4194", "720p");
                    str2 = "720";
                } else if (iIndexOf3 == 2) {
                    HashMap map11 = SamsungAnalyticsUtils.f12841a;
                    SmartCaptureSamsungAnalyticsUtils.m6196b("400", "4012", "480p");
                    SmartCaptureSamsungAnalyticsUtils.m6198d(settingsFragment.f10030q2, "4194", "480p");
                    str2 = "480";
                }
                settingsFragment.f10014G2.m7194g(settingsFragment.f10030q2, "video_quality", str2);
                settingsFragment.f10039z2.m1632H((CharSequence) arrayList.get(iIndexOf3));
                settingsFragment.f10039z2.m1623J(iIndexOf3);
                return;
            }
            if (!"key_show_taps_and_touches".equals(str)) {
                if ("key_record_top_flex_mode".equals(str)) {
                    boolean zBooleanValue5 = ((Boolean) serializable).booleanValue();
                    settingsFragment.f10014G2.m7192e(settingsFragment.f10030q2, "record_top_flex_mode", zBooleanValue5);
                    settingsFragment.f10011D2.m1666G(zBooleanValue5);
                    HashMap map12 = SamsungAnalyticsUtils.f12841a;
                    SmartCaptureSamsungAnalyticsUtils.m6196b("400", "4022", zBooleanValue5 ? "1" : "0");
                    SmartCaptureSamsungAnalyticsUtils.m6198d(settingsFragment.f10030q2, "4202", String.valueOf(zBooleanValue5 ? 1 : 0));
                    return;
                }
                return;
            }
            Boolean bool = (Boolean) serializable;
            boolean zBooleanValue6 = bool.booleanValue();
            settingsFragment.f10014G2.m7192e(settingsFragment.f10030q2, "show_taps_and_touches", zBooleanValue6);
            settingsFragment.f10010C2.m1666G(zBooleanValue6);
            HashMap map13 = SamsungAnalyticsUtils.f12841a;
            SmartCaptureSamsungAnalyticsUtils.m6196b("400", "4018", zBooleanValue6 ? "1" : "0");
            SmartCaptureSamsungAnalyticsUtils.m6198d(settingsFragment.f10030q2, "4198", String.valueOf(zBooleanValue6 ? 1 : 0));
            if (DeviceUtils.m6333p0(settingsFragment.f10030q2, ScreenRecorderService.class.getName())) {
                Log.m6504d("SettingsFragment", "show taps and touches enabled : " + zBooleanValue6);
                try {
                    ReflectionUtils.m6593b((InputManager) settingsFragment.f10030q2.getSystemService("input"), null, "setShowAllTouches", bool);
                } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e2) {
                    Log.m6501a("SettingsFragment", e2.getMessage());
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo1643b() {
        InterfaceC7184o interfaceC7184o = this.f2570f;
        if (interfaceC7184o != null) {
            interfaceC7184o.mo568b(this);
        }
    }

    /* JADX INFO: renamed from: c */
    public void mo1644c(Bundle bundle) {
        Parcelable parcelable;
        if (TextUtils.isEmpty(this.f2563Y) || (parcelable = bundle.getParcelable(this.f2563Y)) == null) {
            return;
        }
        this.f2545E2 = false;
        mo1628s(parcelable);
        if (!this.f2545E2) {
            throw new IllegalStateException("Derived class did not call super.onRestoreInstanceState()");
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Preference preference) {
        Preference preference2 = preference;
        int i11 = this.f2582s;
        int i12 = preference2.f2582s;
        if (i11 != i12) {
            return i11 - i12;
        }
        CharSequence charSequence = this.f2548H;
        CharSequence charSequence2 = preference2.f2548H;
        if (charSequence == charSequence2) {
            return 0;
        }
        if (charSequence == null) {
            return 1;
        }
        if (charSequence2 == null) {
            return -1;
        }
        return charSequence.toString().compareToIgnoreCase(preference2.f2548H.toString());
    }

    /* JADX INFO: renamed from: d */
    public void mo1645d(Bundle bundle) {
        if (TextUtils.isEmpty(this.f2563Y)) {
            return;
        }
        this.f2545E2 = false;
        Parcelable parcelableMo1629t = mo1629t();
        if (!this.f2545E2) {
            throw new IllegalStateException("Derived class did not call super.onSaveInstanceState()");
        }
        if (parcelableMo1629t != null) {
            bundle.putParcelable(this.f2563Y, parcelableMo1629t);
        }
    }

    /* JADX INFO: renamed from: e */
    public Context mo1646e() {
        return this.f2565a;
    }

    /* JADX INFO: renamed from: f */
    public long mo1647f() {
        return this.f2567c;
    }

    /* JADX INFO: renamed from: g */
    public final String m1648g(String str) {
        return !m1640E() ? str : this.f2566b.m15504b().getString(this.f2563Y, str);
    }

    /* JADX INFO: renamed from: h */
    public CharSequence mo1634h() {
        InterfaceC7186q interfaceC7186q = this.f2547G2;
        return interfaceC7186q != null ? interfaceC7186q.mo11422c(this) : this.f2553L;
    }

    /* JADX INFO: renamed from: i */
    public boolean mo1649i() {
        return this.f2572i2 && this.f2578o2 && this.f2579p2;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m1650j() {
        String string;
        Context context = this.f2565a;
        AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
        if (accessibilityManager == null || !accessibilityManager.isEnabled() || (string = Settings.Secure.getString(context.getContentResolver(), "enabled_accessibility_services")) == null) {
            return false;
        }
        return string.matches("(?i).*com.samsung.accessibility/com.samsung.android.app.talkback.TalkBackService.*") || string.matches("(?i).*com.samsung.android.accessibility.talkback/com.samsung.android.marvin.talkback.TalkBackService.*") || string.matches("(?i).*com.google.android.marvin.talkback.TalkBackService.*") || string.matches("(?i).*com.samsung.accessibility/com.samsung.accessibility.universalswitch.UniversalSwitchService.*");
    }

    /* JADX INFO: renamed from: k */
    public void mo1624k() {
        C7195z c7195z = this.f2542B2;
        if (c7195z != null) {
            c7195z.onPreferenceChange(this);
        }
    }

    /* JADX INFO: renamed from: l */
    public void mo1651l(boolean z9) {
        ArrayList arrayList = this.f2543C2;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            Preference preference = (Preference) arrayList.get(i11);
            if (preference.f2578o2 == z9) {
                preference.f2578o2 = !z9;
                preference.mo1651l(preference.mo1625D());
                preference.mo1624k();
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public void mo1652m() {
        PreferenceScreen preferenceScreen;
        String str = this.f2576m2;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C7165c0 c7165c0 = this.f2566b;
        Preference preferenceM1659H = null;
        if (c7165c0 != null && (preferenceScreen = c7165c0.f30460g) != null) {
            preferenceM1659H = preferenceScreen.m1659H(str);
        }
        if (preferenceM1659H == null) {
            StringBuilder sbM8501r = AbstractC2834b.m8501r("Dependency \"", str, "\" not found for preference \"");
            sbM8501r.append(this.f2563Y);
            sbM8501r.append("\" (title: \"");
            sbM8501r.append((Object) this.f2548H);
            sbM8501r.append("\"");
            throw new IllegalStateException(sbM8501r.toString());
        }
        if (preferenceM1659H.f2543C2 == null) {
            preferenceM1659H.f2543C2 = new ArrayList();
        }
        preferenceM1659H.f2543C2.add(this);
        boolean zMo1625D = preferenceM1659H.mo1625D();
        if (this.f2578o2 == zMo1625D) {
            this.f2578o2 = !zMo1625D;
            mo1651l(mo1625D());
            mo1624k();
        }
    }

    /* JADX INFO: renamed from: n */
    public void m1653n(C7165c0 c7165c0) {
        long j11;
        this.f2566b = c7165c0;
        if (!this.f2568d) {
            synchronized (c7165c0) {
                j11 = c7165c0.f30455b;
                c7165c0.f30455b = 1 + j11;
            }
            this.f2567c = j11;
        }
        if (m1640E()) {
            C7165c0 c7165c1 = this.f2566b;
            if ((c7165c1 != null ? c7165c1.m15504b() : null).contains(this.f2563Y)) {
                mo1655v(null, true);
                return;
            }
        }
        Object obj = this.f2577n2;
        if (obj != null) {
            mo1655v(obj, false);
        }
    }

    /* JADX INFO: renamed from: o */
    public void mo1620o(PreferenceViewHolder preferenceViewHolder) {
        Integer numValueOf;
        View view = preferenceViewHolder.f2861a;
        view.setOnClickListener(this.f2549H2);
        view.setId(0);
        TextView textView = (TextView) preferenceViewHolder.m1662q(android.R.id.summary);
        if (textView != null) {
            CharSequence charSequenceMo1634h = mo1634h();
            if (TextUtils.isEmpty(charSequenceMo1634h)) {
                textView.setVisibility(8);
                numValueOf = null;
            } else {
                textView.setText(charSequenceMo1634h);
                m1636A(textView);
                if (this.f2556M2) {
                    textView.setTextColor(this.f2557N2);
                    android.util.Log.d("SeslPreference", "set Summary Color : " + this.f2557N2);
                } else {
                    ColorStateList colorStateList = this.f2558O2;
                    if (colorStateList != null) {
                        textView.setTextColor(colorStateList);
                    }
                }
                textView.setVisibility(0);
                numValueOf = Integer.valueOf(textView.getCurrentTextColor());
            }
        } else {
            numValueOf = null;
        }
        boolean z9 = this.f2550I2;
        int i11 = this.f2552K2;
        boolean z11 = this.f2551J2;
        preferenceViewHolder.f2602C = z9;
        preferenceViewHolder.f2601B = i11;
        preferenceViewHolder.f2603D = z11;
        TextView textView2 = (TextView) preferenceViewHolder.m1662q(android.R.id.title);
        if (textView2 != null) {
            CharSequence charSequence = this.f2548H;
            boolean zIsEmpty = TextUtils.isEmpty(charSequence);
            boolean z12 = this.f2585u2;
            boolean z13 = this.f2584t2;
            if (!zIsEmpty) {
                textView2.setText(charSequence);
                textView2.setVisibility(0);
                if (z13) {
                    textView2.setSingleLine(z12);
                }
                if (!this.f2573j2 && mo1649i() && numValueOf != null) {
                    textView2.setTextColor(numValueOf.intValue());
                }
            } else if (TextUtils.isEmpty(charSequence) && (this instanceof PreferenceCategory)) {
                textView2.setVisibility(0);
                if (z13) {
                    textView2.setSingleLine(z12);
                }
            } else {
                textView2.setVisibility(8);
            }
        }
        ImageView imageView = (ImageView) preferenceViewHolder.m1662q(android.R.id.icon);
        boolean z14 = this.f2586v2;
        if (imageView != null) {
            int i12 = this.f2555M;
            if (i12 != 0 || this.f2560Q != null) {
                Context context = this.f2565a;
                if (i12 != 0 && this.f2560Q != null && this.f2562X != context.getResources().getConfiguration().densityDpi) {
                    this.f2560Q = null;
                }
                if (this.f2560Q == null) {
                    this.f2562X = context.getResources().getConfiguration().densityDpi;
                    this.f2560Q = AbstractC11227oc.m20516a(context, this.f2555M);
                }
                Drawable drawable = this.f2560Q;
                if (drawable != null) {
                    imageView.setImageDrawable(drawable);
                }
            }
            if (this.f2560Q != null) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(z14 ? 4 : 8);
            }
        }
        View viewM1662q = preferenceViewHolder.m1662q(R.id.icon_frame);
        if (viewM1662q == null) {
            viewM1662q = preferenceViewHolder.m1662q(android.R.id.icon_frame);
        }
        if (viewM1662q != null) {
            if (this.f2560Q != null) {
                viewM1662q.setVisibility(0);
            } else {
                viewM1662q.setVisibility(z14 ? 4 : 8);
            }
        }
        if (this.f2588x2) {
            m1637z(view, mo1649i());
        } else {
            m1637z(view, true);
        }
        boolean z15 = this.f2573j2;
        view.setFocusable(z15);
        view.setClickable(z15);
        preferenceViewHolder.f2607y = this.f2581r2;
        preferenceViewHolder.f2608z = this.f2583s2;
        boolean z16 = this.f2587w2;
        if (z16 && this.f2546F2 == null) {
            this.f2546F2 = new ViewOnCreateContextMenuListenerC7185p(this);
        }
        view.setOnCreateContextMenuListener(z16 ? this.f2546F2 : null);
        view.setLongClickable(z16);
        if (z16 && !z15) {
            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
            view.setBackground(null);
        }
        this.f2559P2 = view;
    }

    /* JADX INFO: renamed from: p */
    public void mo1622p() {
    }

    /* JADX INFO: renamed from: q */
    public void mo1654q() {
        m1641F();
    }

    /* JADX INFO: renamed from: r */
    public Object mo1627r(TypedArray typedArray, int i11) {
        return null;
    }

    /* JADX INFO: renamed from: s */
    public void mo1628s(Parcelable parcelable) {
        this.f2545E2 = true;
        if (parcelable != AbsSavedState.EMPTY_STATE && parcelable != null) {
            throw new IllegalArgumentException("Wrong state class -- expecting Preference State");
        }
    }

    /* JADX INFO: renamed from: t */
    public Parcelable mo1629t() {
        this.f2545E2 = true;
        return AbsSavedState.EMPTY_STATE;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        CharSequence charSequence = this.f2548H;
        if (!TextUtils.isEmpty(charSequence)) {
            sb2.append(charSequence);
            sb2.append(' ');
        }
        CharSequence charSequenceMo1634h = mo1634h();
        if (!TextUtils.isEmpty(charSequenceMo1634h)) {
            sb2.append(charSequenceMo1634h);
            sb2.append(' ');
        }
        if (sb2.length() > 0) {
            sb2.setLength(sb2.length() - 1);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: u */
    public void mo1630u(Object obj) {
    }

    /* JADX INFO: renamed from: v */
    public void mo1655v(Object obj, boolean z9) {
        mo1630u(obj);
    }

    /* JADX INFO: renamed from: w */
    public void mo1621w(View view) {
        AbstractC7191v abstractC7191v;
        if (mo1649i() && this.f2573j2) {
            mo1622p();
            InterfaceC7184o interfaceC7184o = this.f2570f;
            if (interfaceC7184o != null) {
                interfaceC7184o.mo568b(this);
                return;
            }
            C7165c0 c7165c0 = this.f2566b;
            if ((c7165c0 == null || (abstractC7191v = c7165c0.f30461h) == null || !abstractC7191v.mo5492a(this)) && this.f2564Z != null) {
                mo1646e().startActivity(this.f2564Z);
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m1656x(String str) {
        if (m1640E() && !TextUtils.equals(str, m1648g(null))) {
            SharedPreferences.Editor editorM15503a = this.f2566b.m15503a();
            editorM15503a.putString(this.f2563Y, str);
            if (this.f2566b.f30458e) {
                return;
            }
            editorM15503a.apply();
        }
    }

    /* JADX INFO: renamed from: y */
    public void mo1657y(boolean z9) {
        if (this.f2572i2 != z9) {
            this.f2572i2 = z9;
            mo1651l(mo1625D());
            mo1624k();
        }
    }

    public Preference(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    public Preference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC6550b.m14599b(context, R.attr.preferenceStyle, android.R.attr.preferenceStyle));
    }

    public Preference(Context context) {
        this(context, null);
    }
}
