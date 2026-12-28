package com.samsung.android.app.settings;

import android.net.Uri;
import android.provider.Settings;
import com.samsung.android.app.SmartCaptureApplication;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.setting.SmartCaptureSettingsUtils;
import com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderService;
import com.samsung.android.app.smartcapture.screenrecorder.util.ScreenRecorderSharePreference;
import com.samsung.android.sdk.command.Command;
import com.samsung.android.sdk.command.action.BooleanAction;
import com.samsung.android.sdk.command.action.CommandAction;
import com.samsung.android.sdk.command.provider.ICommandActionCallback;
import com.samsung.android.sdk.command.provider.ICommandActionHandler;
import com.samsung.android.sdk.command.template.CommandTemplate;
import com.samsung.android.sdk.command.template.ToggleTemplate;
import com.samsung.android.sdk.scs.p071ai.downloader.ModelDownloader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class SamsungCaptureCommandActionHandler implements ICommandActionHandler {

    /* JADX INFO: renamed from: b */
    public static final String f9984b = m5486b("key_screenshot_toolbar");

    /* JADX INFO: renamed from: c */
    public static final String f9985c = m5486b("key_hide_status_and_navigation_bars");

    /* JADX INFO: renamed from: d */
    public static final String f9986d = m5486b("key_delete_shared_screenshots");

    /* JADX INFO: renamed from: e */
    public static final String f9987e = m5486b("key_save_original_screenshots");

    /* JADX INFO: renamed from: f */
    public static final String f9988f = m5486b("key_show_taps_and_touches");

    /* JADX INFO: renamed from: g */
    public static final String f9989g = m5486b("key_record_top_flex_mode");

    /* JADX INFO: renamed from: a */
    public final SmartCaptureApplication f9990a;

    public SamsungCaptureCommandActionHandler(SmartCaptureApplication smartCaptureApplication) {
        this.f9990a = smartCaptureApplication;
    }

    /* JADX INFO: renamed from: b */
    public static String m5486b(String str) {
        return new Uri.Builder().scheme("command").authority("com.samsung.android.app.smartcapture.command").appendPath(str).build().toString();
    }

    /* JADX INFO: renamed from: a */
    public final Command m5487a(int i11, String str) {
        return new Command.StatelessBuilder(str).setTitle(this.f9990a.getString(i11)).setStatus(0).build();
    }

    @Override // com.samsung.android.sdk.command.provider.ICommandActionHandler
    public final List createStatelessCommands() {
        ArrayList arrayList = new ArrayList();
        Command commandM5487a = m5487a(R.string.settings_show_toolbar_after_capturing, f9984b);
        Command commandM5487a2 = m5487a(R.string.hide_status_and_navigation_bars, f9985c);
        Command commandM5487a3 = m5487a(R.string.delete_shared_screenshots, f9986d);
        Command commandM5487a4 = m5487a(R.string.save_original_screenshots, f9987e);
        Command commandM5487a5 = m5487a(R.string.show_taps_and_touches, f9988f);
        Command commandM5487a6 = m5487a(R.string.record_top_flex_mode, f9989g);
        arrayList.add(commandM5487a);
        arrayList.add(commandM5487a2);
        arrayList.add(commandM5487a3);
        arrayList.add(commandM5487a4);
        arrayList.add(commandM5487a5);
        arrayList.add(commandM5487a6);
        return arrayList;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.samsung.android.sdk.command.provider.ICommandActionHandler
    public final Command loadStatefulCommand(String str) {
        String string;
        ToggleTemplate toggleTemplate;
        boolean z9;
        String string2;
        ToggleTemplate toggleTemplate2;
        String str2;
        CommandTemplate commandTemplate = CommandTemplate.ERROR_TEMPLATE;
        String lastPathSegment = Uri.parse(str).getLastPathSegment();
        lastPathSegment.getClass();
        int i11 = 3;
        boolean z11 = false;
        byte b9 = -1;
        switch (lastPathSegment.hashCode()) {
            case -1862779816:
                if (lastPathSegment.equals("key_show_taps_and_touches")) {
                    b9 = 0;
                }
                break;
            case -1761295321:
                if (lastPathSegment.equals("key_delete_shared_screenshots")) {
                    b9 = 1;
                }
                break;
            case 370232083:
                if (lastPathSegment.equals("key_hide_status_and_navigation_bars")) {
                    b9 = 2;
                }
                break;
            case 647243265:
                if (lastPathSegment.equals("key_save_original_screenshots")) {
                    b9 = 3;
                }
                break;
            case 1317353009:
                if (lastPathSegment.equals("key_record_top_flex_mode")) {
                    b9 = 4;
                }
                break;
            case 1403938690:
                if (lastPathSegment.equals("key_screenshot_toolbar")) {
                    b9 = 5;
                }
                break;
        }
        SmartCaptureApplication smartCaptureApplication = this.f9990a;
        switch (b9) {
            case 0:
                string = smartCaptureApplication.getString(R.string.show_taps_and_touches);
                boolean zM7189b = ScreenRecorderSharePreference.f14444c.m7189b(smartCaptureApplication, "show_taps_and_touches", false);
                i11 = DeviceUtils.m6333p0(smartCaptureApplication, ScreenRecorderService.class.getName()) ? 4 : 1;
                toggleTemplate = new ToggleTemplate(zM7189b);
                String str3 = string;
                commandTemplate = toggleTemplate;
                str2 = str3;
                break;
            case 1:
                string = smartCaptureApplication.getString(R.string.delete_shared_screenshots);
                try {
                    z9 = Settings.System.getInt(smartCaptureApplication.getContentResolver(), "enable_smart_capture") == 1;
                    try {
                        if (Settings.System.getInt(smartCaptureApplication.getContentResolver(), "delete_shared_screenshots") == 1) {
                            z11 = true;
                        }
                    } catch (Settings.SettingNotFoundException e2) {
                        e = e2;
                        Log.m6502b("SamsungCaptureCommandActionHandler", "shared = " + e);
                    }
                } catch (Settings.SettingNotFoundException e11) {
                    e = e11;
                    z9 = false;
                }
                i11 = !z9 ? 4 : 1;
                toggleTemplate = new ToggleTemplate(z11);
                String str4 = string;
                commandTemplate = toggleTemplate;
                str2 = str4;
                break;
            case 2:
                string2 = smartCaptureApplication.getString(R.string.hide_status_and_navigation_bars);
                try {
                    if (Settings.System.getInt(smartCaptureApplication.getContentResolver(), "exclude_systemui_screenshots") == 1) {
                        z11 = true;
                    }
                } catch (Settings.SettingNotFoundException e12) {
                    Log.m6502b("SamsungCaptureCommandActionHandler", "navigation = " + e12);
                }
                toggleTemplate2 = new ToggleTemplate(z11);
                String str5 = string2;
                commandTemplate = toggleTemplate2;
                str2 = str5;
                i11 = 1;
                break;
            case 3:
                string2 = smartCaptureApplication.getString(R.string.save_original_screenshots);
                toggleTemplate2 = new ToggleTemplate(SmartCaptureSettingsUtils.m6695a(smartCaptureApplication, 0, "save_original_screenshots") == 1);
                String str6 = string2;
                commandTemplate = toggleTemplate2;
                str2 = str6;
                i11 = 1;
                break;
            case 4:
                string = smartCaptureApplication.getString(R.string.record_top_flex_mode);
                boolean zM7189b2 = ScreenRecorderSharePreference.f14444c.m7189b(smartCaptureApplication, "record_top_flex_mode", true);
                i11 = DeviceUtils.m6333p0(smartCaptureApplication, ScreenRecorderService.class.getName()) ? 4 : 1;
                toggleTemplate = new ToggleTemplate(zM7189b2);
                String str7 = string;
                commandTemplate = toggleTemplate;
                str2 = str7;
                break;
            case 5:
                string2 = smartCaptureApplication.getString(R.string.settings_show_toolbar_after_capturing);
                try {
                    if (Settings.System.getInt(smartCaptureApplication.getContentResolver(), "enable_smart_capture") == 1) {
                        z11 = true;
                    }
                } catch (Settings.SettingNotFoundException e13) {
                    Log.m6502b("SamsungCaptureCommandActionHandler", "toolbar = " + e13);
                }
                toggleTemplate2 = new ToggleTemplate(z11);
                String str8 = string2;
                commandTemplate = toggleTemplate2;
                str2 = str8;
                i11 = 1;
                break;
            default:
                Log.m6502b("SamsungCaptureCommandActionHandler", "Unexpected value: " + str);
                str2 = ModelDownloader.MODEL_FEATURE_UNKNOWN;
                break;
        }
        return new Command.StatefulBuilder(str).setTitle(str2).setStatus(i11).setCommandTemplate(commandTemplate).build();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.samsung.android.sdk.command.provider.ICommandActionHandler
    public final void performCommandAction(String str, CommandAction commandAction, ICommandActionCallback iCommandActionCallback) {
        Command commandLoadStatefulCommand;
        Command commandLoadStatefulCommand2;
        String lastPathSegment = Uri.parse(str).getLastPathSegment();
        lastPathSegment.getClass();
        int i11 = 2;
        byte b9 = -1;
        switch (lastPathSegment.hashCode()) {
            case -1862779816:
                if (lastPathSegment.equals("key_show_taps_and_touches")) {
                    b9 = 0;
                }
                break;
            case -1761295321:
                if (lastPathSegment.equals("key_delete_shared_screenshots")) {
                    b9 = 1;
                }
                break;
            case 370232083:
                if (lastPathSegment.equals("key_hide_status_and_navigation_bars")) {
                    b9 = 2;
                }
                break;
            case 647243265:
                if (lastPathSegment.equals("key_save_original_screenshots")) {
                    b9 = 3;
                }
                break;
            case 1317353009:
                if (lastPathSegment.equals("key_record_top_flex_mode")) {
                    b9 = 4;
                }
                break;
            case 1403938690:
                if (lastPathSegment.equals("key_screenshot_toolbar")) {
                    b9 = 5;
                }
                break;
        }
        String str2 = "database_error";
        String str3 = "invalid_type";
        SmartCaptureApplication smartCaptureApplication = this.f9990a;
        Command command = null;
        switch (b9) {
            case 0:
                if (1 == commandAction.getActionType()) {
                    ScreenRecorderSharePreference.f14444c.m7192e(smartCaptureApplication, "show_taps_and_touches", ((BooleanAction) commandAction).getNewState());
                    commandLoadStatefulCommand = loadStatefulCommand(str);
                    i11 = 1;
                    str3 = null;
                    command = commandLoadStatefulCommand;
                }
                break;
            case 1:
                if (1 == commandAction.getActionType()) {
                    boolean newState = ((BooleanAction) commandAction).getNewState();
                    if (Settings.System.putInt(smartCaptureApplication.getContentResolver(), "delete_shared_screenshots", newState ? 1 : 0)) {
                        commandLoadStatefulCommand2 = loadStatefulCommand(str);
                        HashMap map = SamsungAnalyticsUtils.f12841a;
                        SmartCaptureSamsungAnalyticsUtils.m6196b("400", "4004", newState ? "1" : "0");
                        SmartCaptureSamsungAnalyticsUtils.m6199e(smartCaptureApplication, "4094", Settings.System.getInt(smartCaptureApplication.getContentResolver(), "delete_shared_screenshots", 0) != 0);
                        i11 = 1;
                        str2 = null;
                        command = commandLoadStatefulCommand2;
                    }
                    str3 = str2;
                }
                break;
            case 2:
                if (1 == commandAction.getActionType()) {
                    boolean newState2 = ((BooleanAction) commandAction).getNewState();
                    if (Settings.System.putInt(smartCaptureApplication.getContentResolver(), "exclude_systemui_screenshots", newState2 ? 1 : 0)) {
                        commandLoadStatefulCommand2 = loadStatefulCommand(str);
                        HashMap map2 = SamsungAnalyticsUtils.f12841a;
                        SmartCaptureSamsungAnalyticsUtils.m6196b("400", "4003", newState2 ? "1" : "0");
                        SmartCaptureSamsungAnalyticsUtils.m6199e(smartCaptureApplication, "4093", Settings.System.getInt(smartCaptureApplication.getContentResolver(), "exclude_systemui_screenshots", 0) != 0);
                        i11 = 1;
                        str2 = null;
                        command = commandLoadStatefulCommand2;
                    }
                    str3 = str2;
                }
                break;
            case 3:
                if (1 == commandAction.getActionType()) {
                    boolean newState3 = ((BooleanAction) commandAction).getNewState();
                    if (Settings.System.putInt(smartCaptureApplication.getContentResolver(), "save_original_screenshots", newState3 ? 1 : 0)) {
                        commandLoadStatefulCommand2 = loadStatefulCommand(str);
                        HashMap map3 = SamsungAnalyticsUtils.f12841a;
                        SmartCaptureSamsungAnalyticsUtils.m6196b("400", "4019", newState3 ? "1" : "0");
                        SmartCaptureSamsungAnalyticsUtils.m6199e(smartCaptureApplication, "4199", Settings.System.getInt(smartCaptureApplication.getContentResolver(), "save_original_screenshots", 0) != 0);
                        i11 = 1;
                        str2 = null;
                        command = commandLoadStatefulCommand2;
                    }
                    str3 = str2;
                }
                break;
            case 4:
                if (1 == commandAction.getActionType()) {
                    ScreenRecorderSharePreference.f14444c.m7192e(smartCaptureApplication, "record_top_flex_mode", ((BooleanAction) commandAction).getNewState());
                    commandLoadStatefulCommand = loadStatefulCommand(str);
                    i11 = 1;
                    str3 = null;
                    command = commandLoadStatefulCommand;
                }
                break;
            case 5:
                if (1 == commandAction.getActionType()) {
                    boolean newState4 = ((BooleanAction) commandAction).getNewState();
                    if (Settings.System.putInt(smartCaptureApplication.getContentResolver(), "enable_smart_capture", newState4 ? 1 : 0)) {
                        commandLoadStatefulCommand2 = loadStatefulCommand(str);
                        HashMap map4 = SamsungAnalyticsUtils.f12841a;
                        SmartCaptureSamsungAnalyticsUtils.m6196b("400", "4002", newState4 ? "1" : "0");
                        SmartCaptureSamsungAnalyticsUtils.m6199e(smartCaptureApplication, "4092", Settings.System.getInt(smartCaptureApplication.getContentResolver(), "enable_smart_capture", 1) != 0);
                        i11 = 1;
                        str2 = null;
                        command = commandLoadStatefulCommand2;
                    }
                    str3 = str2;
                }
                break;
            default:
                Log.m6502b("SamsungCaptureCommandActionHandler", "Unexpected value: " + str);
                str3 = "wrong_command_id";
                i11 = 0;
                break;
        }
        if (iCommandActionCallback != null) {
            if (str3 != null) {
                Log.m6502b("SamsungCaptureCommandActionHandler", "responseMessage: ".concat(str3));
            }
            iCommandActionCallback.onActionFinished(i11, str3, command);
        }
    }
}
