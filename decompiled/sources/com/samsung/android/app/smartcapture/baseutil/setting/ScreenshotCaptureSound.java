package com.samsung.android.app.smartcapture.baseutil.setting;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.SoundPool;
import android.os.VibrationAttributes;
import android.os.VibrationEffect;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.device.HapticFeedbackUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.FeatureUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.sep.SemSystemPropertiesWrapper;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import com.samsung.android.lib.episode.EternalContract;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class ScreenshotCaptureSound {

    /* JADX INFO: renamed from: d */
    public static final String[] f13405d = {"/system/media/audio/ui/Screen_Capture.ogg", "/system/media/audio/ui/Cam_Start.ogg", "/system/media/audio/ui/Cam_Stop.ogg"};

    /* JADX INFO: renamed from: a */
    public SoundPool f13406a;

    /* JADX INFO: renamed from: b */
    public final int[] f13407b;

    /* JADX INFO: renamed from: c */
    public final WeakReference f13408c;

    public ScreenshotCaptureSound(Context context) {
        int[] iArr = new int[3];
        this.f13407b = iArr;
        this.f13408c = new WeakReference(context);
        SoundPool soundPoolBuild = new SoundPool.Builder().setMaxStreams(1).setAudioAttributes(new AudioAttributes.Builder().setUsage(5).build()).build();
        this.f13406a = soundPoolBuild;
        soundPoolBuild.setOnLoadCompleteListener(null);
        Arrays.fill(iArr, -1);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m6689a(int i11) {
        if (i11 >= 0) {
            String[] strArr = f13405d;
            if (i11 < 3) {
                int[] iArr = this.f13407b;
                if (iArr[i11] == -1) {
                    iArr[i11] = this.f13406a.load(strArr[i11], 1);
                }
            }
        }
        throw new RuntimeException("Unknown sound requested: " + i11);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m6690b(int i11, boolean z9) {
        float f11;
        try {
            SoundPool soundPool = this.f13406a;
            if (soundPool == null) {
                return;
            }
            int i12 = 5;
            if (z9) {
                SepWrapper.SoundPool.m6667b(soundPool, AudioManager.semGetStreamType(5));
            } else {
                SepWrapper.SoundPool.m6667b(soundPool, 1);
            }
            if (i11 >= 0) {
                String[] strArr = f13405d;
                if (i11 < 3) {
                    if (this.f13407b[i11] == -1) {
                        this.f13407b[i11] = this.f13406a.load(strArr[i11], 1);
                    } else {
                        String str = "stv_shutter";
                        if (i11 == 1 || i11 == 2) {
                            str = "stv_camcording_start";
                        } else {
                            i12 = 3;
                        }
                        try {
                            f11 = Float.parseFloat(((AudioManager) ((Context) this.f13408c.get()).getSystemService("audio")).getParameters("g_volume_situation_key;type=" + i12 + ";device=0"));
                        } catch (NumberFormatException e2) {
                            Log.m6502b("ScreenshotCaptureSound", e2.toString());
                            f11 = 1.0f;
                        }
                        float f12 = f11;
                        SepWrapper.SoundPool.m6666a(this.f13406a, this.f13407b[i11], str);
                        this.f13406a.play(this.f13407b[i11], f12, f12, 0, 0, 1.0f);
                        Log.m6501a("ScreenshotCaptureSound", "play success");
                    }
                    return;
                }
            }
            throw new RuntimeException("Unknown sound requested: " + i11);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m6691c() {
        boolean zEquals = SemSystemPropertiesWrapper.m6633b("service.camera.running", "0").equals("1");
        boolean zEquals2 = SemSystemPropertiesWrapper.m6633b("service.camera.rec.running", "0").equals("1");
        boolean zEquals3 = SemSystemPropertiesWrapper.m6633b("service.camera.sfs.running", "0").equals("1");
        WeakReference weakReference = this.f13408c;
        boolean zM6668a = SepWrapper.TelephonyManager.m6668a((TelephonyManager) ((Context) weakReference.get()).getSystemService(EternalContract.DEVICE_TYPE_PHONE));
        Log.m6501a("ScreenshotCaptureSound", "isCameraRunning = " + zEquals + ", isRecordRunning = " + zEquals2 + ", isSmartStayRunning = " + zEquals3 + ", isVtCallRunning = " + zM6668a);
        if (Rune.f13077o) {
            if ((!zEquals || zEquals2 || zEquals3) && !zM6668a) {
                return;
            }
            Log.m6501a("ScreenshotCaptureSound", "[CSCFEATURE_FRAMEWORK_ENABLESCRCAPTURESOUNDONLYINCAMERA] Camera is running!!!!");
            m6690b(0, true);
            return;
        }
        int ringerMode = ((AudioManager) ((Context) weakReference.get()).getSystemService("audio")).getRingerMode();
        if (Settings.System.getInt(((Context) weakReference.get()).getContentResolver(), "csc_pref_camera_forced_shuttersound_key", 0) == 1 && ((zEquals && !zEquals3) || zM6668a)) {
            Log.m6501a("ScreenshotCaptureSound", "[forcedShutterSound] Camera is running!!!!");
            m6690b(0, true);
        } else if (ringerMode == 2) {
            m6690b(0, false);
        } else if (ringerMode == 1) {
            HapticFeedbackUtils.m6372c((Context) weakReference.get(), VibrationEffect.SemMagnitudeType.TYPE_MAX, 4, new VibrationAttributes.Builder().setUsage(49).semAddTag("ALLOWED_IN_BACKGROUND_PROCESS").build());
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m6692d(int i11, boolean z9) {
        boolean zM6380d = FeatureUtils.m6380d((Context) this.f13408c.get());
        Log.m6501a("ScreenshotCaptureSound", "playCaptureSound : Playing capture sound num : " + i11);
        Log.m6501a("ScreenshotCaptureSound", "cameraPreviewMode :" + z9 + " alwaysPlayCaptureSoundOnCameraMode " + zM6380d);
        if (z9 && zM6380d) {
            m6690b(i11, true);
        } else if (z9) {
            m6690b(i11, false);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m6693e() {
        boolean zM6288M = DeviceUtils.m6288M();
        m6692d(0, zM6288M);
        if (zM6288M) {
            return;
        }
        try {
            ((AudioManager) ((Context) this.f13408c.get()).getSystemService("audio")).playSoundEffect(((Integer) AudioManager.class.getField("SEM_SOUND_DRAG_AND_DROP").get(null)).intValue());
        } catch (IllegalAccessException | NoSuchFieldException e2) {
            Log.m6502b("ScreenshotCaptureSound", e2.toString());
        }
    }
}
