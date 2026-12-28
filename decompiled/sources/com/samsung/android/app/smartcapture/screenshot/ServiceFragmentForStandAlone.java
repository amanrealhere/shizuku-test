package com.samsung.android.app.smartcapture.screenshot;

import android.app.KeyguardManager;
import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DexUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Assert;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.scrollcapture.util.GlobalScreenshotFileManager;
import com.samsung.android.app.smartcapture.baseutil.scrollcapture.util.UsabilityLogging;
import com.samsung.android.app.smartcapture.baseutil.sep.SemSystemPropertiesWrapper;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import com.samsung.android.app.smartcapture.baseutil.setting.GlobalScreenshotParams;
import com.samsung.android.app.smartcapture.baseutil.setting.SmartCaptureSettingsUtils;
import com.samsung.android.app.smartcapture.screenshot.fragment.ServiceFragment;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.sdk.cover.ScoverManager;
import com.samsung.android.sdk.cover.ScoverState;
import java.util.HashMap;
import java.util.List;
import mh.RunnableC7272e;

/* JADX INFO: loaded from: classes.dex */
public class ServiceFragmentForStandAlone extends ScrollCaptureBaseServiceFragment {

    /* JADX INFO: renamed from: j */
    public MainUiViewForStandAlone f14830j;

    /* JADX INFO: renamed from: k */
    public GlobalScreenshotParams f14831k;

    @Override // com.samsung.android.app.smartcapture.screenshot.ScrollCaptureBaseServiceFragment, com.samsung.android.app.smartcapture.screenshot.fragment.ServiceFragment
    /* JADX INFO: renamed from: d */
    public final void mo7344d() {
        Log.m6504d("ServiceFragmentForStandAlone", "onDestroy : id=" + this.f14896d);
        m7370h();
        super.mo7344d();
    }

    @Override // com.samsung.android.app.smartcapture.screenshot.ScrollCaptureBaseServiceFragment
    /* JADX INFO: renamed from: i */
    public final ScrollCaptureAbstractMainUiView mo7345i() {
        return this.f14830j;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0174  */
    /* JADX WARN: Code duplicated, block: B:44:0x017f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0185  */
    /* JADX WARN: Code duplicated, block: B:50:0x0194 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0196  */
    /* JADX WARN: Code duplicated, block: B:52:0x019c  */
    /* JADX WARN: Code duplicated, block: B:54:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:57:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:59:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:60:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:64:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:66:0x01df  */
    /* JADX WARN: Code duplicated, block: B:69:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:71:0x0209  */
    /* JADX WARN: Code duplicated, block: B:73:? A[RETURN, SYNTHETIC] */
    @Override // com.samsung.android.app.smartcapture.screenshot.ScrollCaptureBaseServiceFragment
    /* JADX INFO: renamed from: j */
    public final void mo7346j() {
        boolean z9;
        boolean zM6685f;
        GlobalScreenshotFileManager.ScreenshotFileState screenshotFileStateM6608b;
        boolean z11;
        ScoverState coverState;
        boolean z12;
        GlobalScreenshotParams globalScreenshotParams;
        Log.m6504d("ServiceFragmentForStandAlone", "onCreate : id=" + this.f14896d);
        this.f14897e = ServiceFragment.State.ACTIVE;
        boolean z13 = UsabilityLogging.f13384a;
        HashMap map = DeviceUtils.f12964a;
        Context context = this.f14893a;
        long j11 = SmartCaptureSettingsUtils.m6695a(context, 1, "enable_smart_capture") == 1 ? 1L : 0L;
        Long lValueOf = Long.valueOf(j11);
        if (UsabilityLogging.f13384a) {
            Log.m6501a("UsabilityLogging", "sendLog : " + ("SCST / " + lValueOf));
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", "com.samsung.android.app.scrollcapture");
            contentValues.put(ExtensionConst.KEY_PARAM_FEATURE, "SCST");
            contentValues.put("value", Long.valueOf(j11 * 1000));
            Intent intent = new Intent();
            intent.setAction("com.samsung.android.providers.context.log.action.USE_APP_FEATURE_SURVEY");
            intent.putExtra("data", contentValues);
            intent.setPackage("com.samsung.android.providers.context");
            context.sendBroadcast(intent);
        } else {
            Log.m6502b("UsabilityLogging", "sendLog : Feature not enabled");
        }
        Intent intent2 = this.f14899g;
        String stringExtra = intent2.getStringExtra("origin");
        long longExtra = intent2.getLongExtra("transactionId", -1L);
        GlobalScreenshotParams globalScreenshotParamsM6680a = GlobalScreenshotParams.m6680a(intent2.getBundleExtra("globalScreenshotParams"));
        this.f14831k = globalScreenshotParamsM6680a;
        if (globalScreenshotParamsM6680a != null) {
            z9 = globalScreenshotParamsM6680a.f13391e;
            zM6685f = globalScreenshotParamsM6680a.m6685f();
        } else {
            z9 = true;
            zM6685f = false;
        }
        GlobalScreenshotFileManager globalScreenshotFileManagerM6606d = GlobalScreenshotFileManager.m6606d(context);
        Assert.m6495c(globalScreenshotFileManagerM6606d);
        Log.m6504d("ServiceFragmentForStandAlone", "onCreate : Origin=" + stringExtra + ", TrId=" + longExtra);
        if (longExtra != -1) {
            screenshotFileStateM6608b = globalScreenshotFileManagerM6606d.m6608b(longExtra);
            if (screenshotFileStateM6608b == null) {
                Log.m6501a("ServiceFragmentForStandAlone", "onCreate() state is null, so destroy service");
                m7368f();
                return;
            }
        } else {
            screenshotFileStateM6608b = null;
        }
        if (SemSystemPropertiesWrapper.m6634c() == 1) {
            ComponentName componentNameM6277B = DeviceUtils.m6277B(context);
            if (List.of("com.samsung.android.biometrics.app.setting.fingerprint.enroll.FingerprintEnrollActivity").contains(componentNameM6277B.getClassName())) {
                Log.m6502b("ServiceFragmentForStandAlone", "canShowUi : Launching recent app is not allowed at this activity - " + componentNameM6277B);
            } else if (SmartCaptureSettingsUtils.m6695a(context, 1, "enable_smart_capture") != 1) {
                Log.m6502b("ServiceFragmentForStandAlone", "canShowUi : Smart capture setting is disabled");
            } else {
                if (!DeviceUtils.m6301Z(context)) {
                    boolean zEquals = "com.samsung.android.app.dressroom.presentation.preview.activity.EditMainActivity".equals(DeviceUtils.m6277B(context).getClassName());
                    Log.m6504d("DeviceUtils", "isKeyguardEditActivityTop : " + zEquals);
                    if (zEquals) {
                        KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
                        if (!keyguardManager.isKeyguardLocked() || keyguardManager.isKeyguardSecure()) {
                            coverState = new ScoverManager(context).getCoverState();
                            if (coverState != null) {
                                z12 = !coverState.getSwitchState();
                            } else {
                                z12 = false;
                            }
                            if (!z12 && !DexUtils.m6362k(context, zM6685f)) {
                                Log.m6502b("ServiceFragmentForStandAlone", "canShowUi : Cover is closed");
                            } else if (z9) {
                                globalScreenshotParams = this.f14831k;
                                if (globalScreenshotParams == null && globalScreenshotParams.f13392f) {
                                    Log.m6502b("ServiceFragmentForStandAlone", "canShowUi : Folded flip screen");
                                } else if (DeviceUtils.m6335q0(context, SepWrapper.UserHandle.m6672a())) {
                                    z11 = true;
                                } else {
                                    Log.m6502b("ServiceFragmentForStandAlone", "canShowUi : Setup wizard is not finished yet");
                                }
                            } else {
                                Log.m6502b("ServiceFragmentForStandAlone", "canShowUi : isSmartCaptureVisible is false");
                            }
                        } else {
                            Log.m6502b("ServiceFragmentForStandAlone", "canShowUi : Keyguard edit activity is top");
                        }
                    } else {
                        coverState = new ScoverManager(context).getCoverState();
                        if (coverState != null) {
                            z12 = !coverState.getSwitchState();
                        } else {
                            z12 = false;
                        }
                        if (!z12) {
                            if (z9) {
                                Log.m6502b("ServiceFragmentForStandAlone", "canShowUi : isSmartCaptureVisible is false");
                            } else {
                                globalScreenshotParams = this.f14831k;
                                if (globalScreenshotParams == null) {
                                    if (DeviceUtils.m6335q0(context, SepWrapper.UserHandle.m6672a())) {
                                        Log.m6502b("ServiceFragmentForStandAlone", "canShowUi : Setup wizard is not finished yet");
                                    } else {
                                        z11 = true;
                                    }
                                } else if (DeviceUtils.m6335q0(context, SepWrapper.UserHandle.m6672a())) {
                                    Log.m6502b("ServiceFragmentForStandAlone", "canShowUi : Setup wizard is not finished yet");
                                } else {
                                    z11 = true;
                                }
                            }
                        } else if (z9) {
                            Log.m6502b("ServiceFragmentForStandAlone", "canShowUi : isSmartCaptureVisible is false");
                        } else {
                            globalScreenshotParams = this.f14831k;
                            if (globalScreenshotParams == null) {
                                if (DeviceUtils.m6335q0(context, SepWrapper.UserHandle.m6672a())) {
                                    Log.m6502b("ServiceFragmentForStandAlone", "canShowUi : Setup wizard is not finished yet");
                                } else {
                                    z11 = true;
                                }
                            } else if (DeviceUtils.m6335q0(context, SepWrapper.UserHandle.m6672a())) {
                                Log.m6502b("ServiceFragmentForStandAlone", "canShowUi : Setup wizard is not finished yet");
                            } else {
                                z11 = true;
                            }
                        }
                    }
                    if (z11) {
                        MainUiViewForStandAlone mainUiViewForStandAlone = new MainUiViewForStandAlone(context, this, intent2);
                        this.f14830j = mainUiViewForStandAlone;
                        m7367e(mainUiViewForStandAlone, "SmartCapture");
                        if (screenshotFileStateM6608b != null) {
                            screenshotFileStateM6608b.f13368d = false;
                            globalScreenshotFileManagerM6606d.m6613h(screenshotFileStateM6608b);
                        }
                    }
                    Log.m6502b("ServiceFragmentForStandAlone", "onCreate : The UI will not show");
                    DeviceUtils.m6349x0(context, context.getString(R.string.screenshot_saved_announcement));
                    if (screenshotFileStateM6608b != null) {
                        screenshotFileStateM6608b.f13368d = true;
                        globalScreenshotFileManagerM6606d.m6613h(screenshotFileStateM6608b);
                    }
                    m7368f();
                    new Handler(Looper.getMainLooper()).post(new RunnableC7272e(25, this));
                    return;
                }
                Log.m6502b("ServiceFragmentForStandAlone", "canShowUi : Keyguard is enabled");
            }
        } else {
            Log.m6502b("ServiceFragmentForStandAlone", "canShowUi : Booting not completed yet.");
        }
        z11 = false;
        if (z11) {
            Log.m6502b("ServiceFragmentForStandAlone", "onCreate : The UI will not show");
            DeviceUtils.m6349x0(context, context.getString(R.string.screenshot_saved_announcement));
            if (screenshotFileStateM6608b != null) {
                screenshotFileStateM6608b.f13368d = true;
                globalScreenshotFileManagerM6606d.m6613h(screenshotFileStateM6608b);
            }
            m7368f();
            new Handler(Looper.getMainLooper()).post(new RunnableC7272e(25, this));
            return;
        }
        MainUiViewForStandAlone mainUiViewForStandAlone2 = new MainUiViewForStandAlone(context, this, intent2);
        this.f14830j = mainUiViewForStandAlone2;
        m7367e(mainUiViewForStandAlone2, "SmartCapture");
        if (screenshotFileStateM6608b != null) {
            screenshotFileStateM6608b.f13368d = false;
            globalScreenshotFileManagerM6606d.m6613h(screenshotFileStateM6608b);
        }
    }
}
