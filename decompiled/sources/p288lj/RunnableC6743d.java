package p288lj;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.media.AudioManager;
import android.media.MediaMetadataRetriever;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.provider.MediaStore;
import android.provider.Settings;
import android.service.quicksettings.TileService;
import android.view.ContextThemeWrapper;
import android.widget.Toast;
import androidx.core.graphics.drawable.IconCompat;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.captureplugin.CapturePluginManager;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.file.MediaSaveUtil;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.app.smartcapture.baseutil.notification.NotificationUtils;
import com.samsung.android.app.smartcapture.baseutil.notification.ScreenRecorderNotification;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderController;
import com.samsung.android.app.smartcapture.screenrecorder.profile.CameraAvailabilityMonitor;
import com.samsung.android.app.smartcapture.screenrecorder.profile.view.camera.FloatingCameraView;
import com.samsung.android.app.smartcapture.screenrecorder.recorder.RecordingAudioManager;
import com.samsung.android.app.smartcapture.screenrecorder.recorder.ScreenRecorder;
import com.samsung.android.app.smartcapture.screenrecorder.recorder.ScreenRecorderContext;
import com.samsung.android.app.smartcapture.screenrecorder.recorder.ScreenRecorderListener;
import com.samsung.android.app.smartcapture.screenrecorder.recorder.core.MP4Recorder;
import com.samsung.android.app.smartcapture.screenrecorder.util.AudioUtil;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;
import com.samsung.android.app.smartcapture.screenrecorder.util.ScreenRecorderSharePreference;
import com.samsung.android.app.smartcapture.screenrecorder.util.ScreenRecorderUtils;
import com.samsung.android.app.smartcapture.screenrecorder.view.FloatingButtonView;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import p004a3.AbstractC0073a;
import p232j3.C6027d;
import p232j3.C6029f;
import p232j3.C6030g;
import p257k3.AbstractC6317a;
import p347oj.RunnableC7882a;

/* JADX INFO: renamed from: lj.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC6743d implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f29350a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ScreenRecorderController f29351b;

    public /* synthetic */ RunnableC6743d(ScreenRecorderController screenRecorderController, int i11) {
        this.f29350a = i11;
        this.f29351b = screenRecorderController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap frameAtTime;
        switch (this.f29350a) {
            case 0:
                ScreenRecorderController screenRecorderController = this.f29351b;
                Log.m7178d("ScreenRecorderController", "startRecording run");
                screenRecorderController.f13914Y = true;
                screenRecorderController.m7037z();
                ScreenRecorder screenRecorder = screenRecorderController.f13941m2;
                int i11 = screenRecorderController.f13896L;
                boolean z9 = screenRecorderController.f13939l2.m7109a() != 1;
                ScreenRecorderListener screenRecorderListener = screenRecorderController.f13957t3;
                synchronized (screenRecorder) {
                    Log.m7178d("ScreenRecorder", "start audioSource is " + i11 + ", isPlugged is " + z9);
                    if (!screenRecorder.m7113d()) {
                        screenRecorder.f14237l = true;
                        screenRecorder.f14235j = false;
                        screenRecorder.f14227b = screenRecorderListener;
                        Context context = screenRecorder.f14226a;
                        synchronized (screenRecorder) {
                            screenRecorder.f14229d = new MP4Recorder(context);
                            ScreenRecorderContext.Builder builder = new ScreenRecorderContext.Builder(screenRecorder.f14226a);
                            builder.f14263d = i11;
                            builder.f14261b = z9;
                            builder.f14262c = screenRecorder.f14242q;
                            ScreenRecorderContext screenRecorderContextM7124a = builder.m7124a();
                            screenRecorder.f14228c = screenRecorderContextM7124a;
                            screenRecorderContextM7124a.f14259n.set(screenRecorder.f14243r);
                            MP4Recorder mP4Recorder = screenRecorder.f14229d;
                            if (mP4Recorder == null || screenRecorder.f14228c == null) {
                                if (mP4Recorder == null) {
                                    Log.m7176b("ScreenRecorder", "recorder not initialized.");
                                }
                                screenRecorder.m7115f();
                                screenRecorder.m7114e();
                            } else {
                                try {
                                    screenRecorder.m7110a();
                                } catch (Exception e2) {
                                    Log.m7176b("ScreenRecorder", e2.getMessage());
                                    screenRecorder.m7115f();
                                    screenRecorder.m7114e();
                                }
                            }
                        }
                    }
                    break;
                }
                if (screenRecorderController.f13914Y) {
                    CapturePluginManager capturePluginManager = CapturePluginManager.f12885a;
                    ContextThemeWrapper contextThemeWrapper = screenRecorderController.f13918a;
                    capturePluginManager.getClass();
                    if (CapturePluginManager.m6222b(contextThemeWrapper, "screenRecorderDoNotDisturb") && ((NotificationManager) screenRecorderController.f13918a.getSystemService("notification")).isNotificationPolicyAccessGranted()) {
                        int currentInterruptionFilter = ((NotificationManager) screenRecorderController.f13918a.getSystemService("notification")).getCurrentInterruptionFilter();
                        Log.m7178d("ScreenRecorderController", "currentInterruptionFilter=" + currentInterruptionFilter);
                        if (currentInterruptionFilter != 3 && currentInterruptionFilter != 2 && currentInterruptionFilter != 4) {
                            screenRecorderController.f13901O2.postDelayed(new RunnableC6743d(screenRecorderController, 1), 1000L);
                        }
                    }
                    screenRecorderController.m7034w(ScreenRecorderSharePreference.f14444c.m7189b(screenRecorderController.f13918a, "show_taps_and_touches", false));
                    TileService.requestListeningState(screenRecorderController.f13918a, new ComponentName(screenRecorderController.f13918a.getApplicationContext(), "com.samsung.android.app.screenrecorder.view.RecordScreenTile"));
                    screenRecorderController.f13918a.sendBroadcast(new Intent("com.samsung.android.app.screenrecorder.on"));
                    if (!screenRecorderController.f13897L2) {
                        if (ScreenRecorderUtils.m7203i()) {
                            SmartCaptureSamsungAnalyticsUtils.m6200f("372");
                        } else {
                            SmartCaptureSamsungAnalyticsUtils.m6200f("370");
                        }
                    }
                    screenRecorderController.m7029r(2);
                    return;
                }
                return;
            case 1:
                ScreenRecorderController screenRecorderController2 = this.f29351b;
                if (screenRecorderController2.f13914Y) {
                    screenRecorderController2.f13905R2 = true;
                    screenRecorderController2.m7026o(true);
                    return;
                }
                return;
            case 2:
                this.f29351b.f13903Q = true;
                return;
            case 3:
                ScreenRecorderController screenRecorderController3 = this.f29351b;
                screenRecorderController3.m7017f();
                screenRecorderController3.f13928f.m7260x(false);
                ContextThemeWrapper contextThemeWrapper2 = screenRecorderController3.f13918a;
                Toast.makeText(contextThemeWrapper2, contextThemeWrapper2.getText(R.string.unable_to_open_camera), 1).show();
                return;
            case 4:
                ScreenRecorderController screenRecorderController4 = this.f29351b;
                screenRecorderController4.getClass();
                if (ScreenRecorderUtils.m7202h()) {
                    screenRecorderController4.f13928f.m7238N(0);
                    return;
                } else {
                    if (ScreenRecorderUtils.m7203i()) {
                        screenRecorderController4.f13891H.m7062k(0);
                        return;
                    }
                    return;
                }
            case 5:
                ScreenRecorderController screenRecorderController5 = this.f29351b;
                ScreenRecorderContext screenRecorderContext = screenRecorderController5.f13941m2.f14228c;
                Uri uri = screenRecorderContext != null ? screenRecorderContext.f14250e : null;
                if (uri == null) {
                    Log.m7178d("ScreenRecorderController", "Uri is null");
                    return;
                }
                ContextThemeWrapper contextThemeWrapper3 = screenRecorderController5.f13918a;
                String str = screenRecorderController5.f13922c;
                int i12 = screenRecorderController5.f13896L;
                long j11 = ((long) ScreenRecorderController.f13883u3) * 1000;
                StringBuilder sbM171w = AbstractC0073a.m171w("going to update to DB: [", i12, str, ", audio ", ArcCommonLog.TAG_COMMA);
                sbM171w.append(j11);
                sbM171w.append("ms]");
                Log.m7178d("MediaUtil", sbM171w.toString());
                ContentValues contentValues = new ContentValues();
                contentValues.put("_display_name", str);
                contentValues.put("duration", Long.valueOf(j11));
                contentValues.put("is_pending", (Integer) 0);
                contentValues.put(IParameterKey.MIME_TYPE, "video/mp4");
                try {
                    contextThemeWrapper3.getContentResolver().update(uri, contentValues, null, null);
                    break;
                } catch (Exception e11) {
                    Log.m7177c("MediaUtil", "failed to update DB", e11);
                }
                String str2 = MediaSaveUtil.f13104a;
                Uri uriWithAppendedId = ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, ContentUris.parseId(uri));
                String str3 = MediaSaveUtil.m6418a(new MediaSaveUtil.MediaSaveInfo(MediaSaveUtil.m6419b(screenRecorderController5.f13918a))) + File.separator + screenRecorderController5.f13922c;
                ImageUtils.m6465b(3153, str3, "Samsung_Capture_Info", "Screen recording");
                MediaScannerConnection.scanFile(screenRecorderController5.f13918a, new String[]{str3}, null, new C6742c(0));
                ContextThemeWrapper contextThemeWrapper4 = screenRecorderController5.f13918a;
                ScreenRecorderNotification screenRecorderNotification = new ScreenRecorderNotification(contextThemeWrapper4);
                Context context2 = screenRecorderNotification.f13294a;
                if (screenRecorderNotification.f13295b == null) {
                    screenRecorderNotification.f13295b = (NotificationManager) context2.getSystemService("notification");
                }
                screenRecorderNotification.f13295b.cancel(1334);
                Intent intentPutExtra = new Intent().setClassName(context2, "com.samsung.android.app.smartcapture.screenrecorder.notification.NotificationActivity").setAction("view").putExtra("uri", uriWithAppendedId).putExtra("absoluteFilePath", str3);
                Resources resources = context2.getResources();
                ScreenRecorderNotification.m6551a(context2);
                C6030g c6030g = new C6030g(context2, "CHANNEL_ID_RECORDING_SCREEN");
                c6030g.f26956e = C6030g.m13846b(resources.getString(R.string.notification_recording_done_title));
                c6030g.f26969r.icon = R.drawable.notify_recording_screen;
                c6030g.m13848c(16);
                c6030g.f26962k = "screen_recorder_group_key";
                c6030g.f26958g = PendingIntent.getActivity(context2, 0, intentPutExtra, 201326592);
                HashMap map = DeviceUtils.f12964a;
                if (!Rune.f13071l && !DeviceUtils.m6289N(contextThemeWrapper4)) {
                    c6030g.f26957f = C6030g.m13846b(resources.getString(R.string.notification_recording_done_content));
                }
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    try {
                        mediaMetadataRetriever.setDataSource(contextThemeWrapper4, uriWithAppendedId);
                        frameAtTime = mediaMetadataRetriever.getFrameAtTime();
                        if (frameAtTime != null) {
                            try {
                                frameAtTime = NotificationUtils.m6550a(contextThemeWrapper4, frameAtTime);
                            } catch (Exception e12) {
                                e = e12;
                                com.samsung.android.app.smartcapture.baseutil.log.Log.m6503c("ScreenRecorderNotification", "createBitmap", e);
                            }
                        }
                        break;
                    } catch (Throwable th2) {
                        try {
                            mediaMetadataRetriever.release();
                            throw th2;
                        } catch (IOException e13) {
                            com.samsung.android.app.smartcapture.baseutil.log.Log.m6503c("ScreenRecorderNotification", "createBitmap() IOException occurred: ", e13);
                            throw th2;
                        }
                    }
                } catch (Exception e14) {
                    e = e14;
                    frameAtTime = null;
                }
                try {
                    mediaMetadataRetriever.release();
                    break;
                } catch (IOException e15) {
                    com.samsung.android.app.smartcapture.baseutil.log.Log.m6503c("ScreenRecorderNotification", "createBitmap() IOException occurred: ", e15);
                }
                if (frameAtTime == null) {
                    com.samsung.android.app.smartcapture.baseutil.log.Log.m6502b("ScreenRecorderNotification", "notification preview bitmap is null!!");
                } else {
                    C6029f c6029f = new C6029f(0);
                    IconCompat iconCompat = new IconCompat(1);
                    iconCompat.f1479b = frameAtTime;
                    c6029f.f26951d = iconCompat;
                    c6030g.m13849d(c6029f);
                    c6030g.f26953b.add(new C6027d(0, context2.getString(R.string.share), PendingIntent.getActivity(context2, 0, new Intent().setClassName(context2, "com.samsung.android.app.smartcapture.screenrecorder.notification.NotificationActivity").addFlags(268730368).setAction("share").putExtra("uri", uriWithAppendedId).putExtra("absoluteFilePath", str3), 201326592)));
                    c6030g.f26953b.add(new C6027d(0, context2.getString(R.string.notification_delete), PendingIntent.getActivity(context2, 0, new Intent().setClassName(context2, "com.samsung.android.app.smartcapture.screenrecorder.notification.NotificationActivity").addFlags(268730368).setAction("delete").putExtra("uri", uriWithAppendedId).putExtra("absoluteFilePath", str3), 201326592)));
                    Notification notificationM13847a = c6030g.m13847a();
                    notificationM13847a.extras.putCharSequence("android.substName", context2.getResources().getString(R.string.screen_recorder));
                    screenRecorderNotification.f13295b.notify(1334, notificationM13847a);
                }
                screenRecorderController5.f13920b.stopSelf();
                return;
            default:
                ScreenRecorderController screenRecorderController6 = this.f29351b;
                Log.m7175a("ScreenRecorderController", "initRecording");
                screenRecorderController6.m7029r(1);
                String strM7191d = screenRecorderController6.f13937k2.m7191d(screenRecorderController6.f13918a, "record_sound", "media_sound");
                String strM7191d2 = screenRecorderController6.f13937k2.m7191d(screenRecorderController6.f13918a, "video_quality", "1080");
                Log.m7178d("ScreenRecorderController", AbstractC2834b.m8494k("loadSettings : SOUND_MODE = [", strM7191d, "], VIDEO_QUALITY = [", strM7191d2, "]"));
                strM7191d.getClass();
                switch (strM7191d) {
                    case "all_sounds_with_mic":
                        screenRecorderController6.f13896L = 4;
                        break;
                    case "mute":
                        screenRecorderController6.f13896L = 0;
                        break;
                    case "media_sound":
                        screenRecorderController6.f13896L = 2;
                        break;
                }
                strM7191d2.getClass();
                RecordingAudioManager recordingAudioManager = new RecordingAudioManager(screenRecorderController6.f13918a);
                screenRecorderController6.f13939l2 = recordingAudioManager;
                int iM6640a = SepWrapper.AudioManager.m6640a((AudioManager) recordingAudioManager.f14225c.getSystemService("audio"));
                int iM6641b = SepWrapper.AudioManager.m6641b(iM6640a);
                recordingAudioManager.f14224b = iM6641b;
                recordingAudioManager.f14223a = AudioUtil.m7166a(iM6640a, iM6641b);
                StringBuilder sb2 = new StringBuilder("init: audioOutputType is ");
                AbstractC6317a.m14178v(sb2, recordingAudioManager.f14223a, ", audioDeviceInfoType is ", iM6640a, ", internalType = ");
                sb2.append(recordingAudioManager.f14224b);
                Log.m7178d("RecordingAudioManager", sb2.toString());
                if (ScreenRecorderUtils.m7204j()) {
                    FloatingCameraView floatingCameraView = new FloatingCameraView(screenRecorderController6.f13918a);
                    screenRecorderController6.f13898M = floatingCameraView;
                    floatingCameraView.f14107Q = screenRecorderController6;
                    floatingCameraView.f14115d = screenRecorderController6.m7019h();
                }
                ContextThemeWrapper contextThemeWrapper5 = screenRecorderController6.f13918a;
                if (CameraAvailabilityMonitor.f14087i == null) {
                    synchronized (CameraAvailabilityMonitor.class) {
                        try {
                            if (CameraAvailabilityMonitor.f14087i == null) {
                                CameraAvailabilityMonitor.f14087i = new CameraAvailabilityMonitor(contextThemeWrapper5);
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                        break;
                    }
                }
                CameraAvailabilityMonitor cameraAvailabilityMonitor = CameraAvailabilityMonitor.f14087i;
                screenRecorderController6.f13935j2 = cameraAvailabilityMonitor;
                if (cameraAvailabilityMonitor != null) {
                    cameraAvailabilityMonitor.f14092e.post(new RunnableC7882a(cameraAvailabilityMonitor, 0));
                    screenRecorderController6.f13935j2.f14093f.add(screenRecorderController6.f13955s3);
                }
                Log.m7178d("ScreenRecorderController", "addRecordingUI()");
                if (ScreenRecorderUtils.m7203i()) {
                    screenRecorderController6.f13891H.m7055d();
                }
                FloatingButtonView floatingButtonView = screenRecorderController6.f13928f;
                floatingButtonView.f14549f3 = screenRecorderController6.f13897L2;
                floatingButtonView.f14550g3 = screenRecorderController6.m7019h();
                screenRecorderController6.f13926e.f14481o = screenRecorderController6.m7019h();
                if (!ScreenRecorderUtils.m7203i()) {
                    screenRecorderController6.f13926e.m7219c();
                }
                if (screenRecorderController6.m7019h()) {
                    screenRecorderController6.f13953s.m7265a();
                }
                ScreenRecorder screenRecorder2 = screenRecorderController6.f13941m2;
                boolean zM7019h = screenRecorderController6.m7019h();
                screenRecorder2.getClass();
                Log.m7178d("ScreenRecorder", "set record top only: " + zM7019h);
                screenRecorder2.f14242q = zM7019h;
                screenRecorderController6.f13924d.f14461m = screenRecorderController6.m7019h();
                screenRecorderController6.f13941m2.f14241p = screenRecorderController6.f13897L2;
                boolean z11 = Settings.Global.getInt(screenRecorderController6.f13918a.getContentResolver(), "should_hide_recording_toolbar", 0) != 0;
                Log.m7178d("ScreenRecorderUtils", "should hide recording toolbar : " + Boolean.valueOf(z11));
                if (z11 && !screenRecorderController6.f13897L2) {
                    screenRecorderController6.m7036y();
                    return;
                }
                if (!screenRecorderController6.f13897L2) {
                    if (ScreenRecorderUtils.m7203i()) {
                        screenRecorderController6.f13891H.m7060i();
                        return;
                    } else {
                        screenRecorderController6.m7035x();
                        return;
                    }
                }
                FloatingButtonView floatingButtonView2 = screenRecorderController6.f13928f;
                if (!floatingButtonView2.f14515K2) {
                    floatingButtonView2.m7247k(false);
                }
                screenRecorderController6.f13928f.m7229D(false);
                screenRecorderController6.f13916Z = true;
                screenRecorderController6.m7036y();
                screenRecorderController6.m7022k(screenRecorderController6.f13916Z);
                return;
        }
    }
}
