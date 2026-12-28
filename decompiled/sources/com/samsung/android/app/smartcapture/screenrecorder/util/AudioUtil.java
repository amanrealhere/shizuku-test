package com.samsung.android.app.smartcapture.screenrecorder.util;

import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.media.SemHiddenSoundManager;

/* JADX INFO: loaded from: classes.dex */
public abstract class AudioUtil {
    /* JADX INFO: renamed from: a */
    public static int m7166a(int i11, int i12) {
        if (i11 == 2) {
            return 1;
        }
        if (i11 == 3 || i11 == 4 || i11 == 7 || i11 == 8 || i11 == 22) {
            return 0;
        }
        if (i11 == 25) {
            return 1;
        }
        if (i11 == 26) {
            return 0;
        }
        Log.m7176b("AudioUtil", "NOT preset type audioDeviceInfoType:" + i11 + " , internalAudioDevice:" + i12);
        return m7167b(i12);
    }

    /* JADX INFO: renamed from: b */
    public static int m7167b(int i11) {
        Log.m7176b("AudioUtil", "check again getAudioDeviceFromDefinedInternalType :" + Integer.valueOf(i11));
        return (i11 == 4 || i11 == 8 || i11 == 128 || i11 == 256 || i11 == 67108864 || i11 == 536870914) ? 0 : 1;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m7168c() {
        String str = Rune.f13097y;
        boolean zContains = str != null ? str.contains("screen_rec_1_mic") : false;
        Log.m7178d("AudioUtil", "isScreenRec1MicEnabled : " + zContains);
        return zContains;
    }

    /* JADX INFO: renamed from: d */
    public static void m7169d() {
        try {
            int playbackRecorderVersion = SemHiddenSoundManager.getPlaybackRecorderVersion();
            if (playbackRecorderVersion > 0) {
                SemHiddenSoundManager.setPlaybackRecorderVolume(-2);
                SemHiddenSoundManager.setPlaybackRecorderPackage(0);
            }
            Log.m7175a("AudioUtil", "isPlugged SemHiddenSoundManager.getPlaybackRecorderVersion() :" + playbackRecorderVersion);
        } catch (Exception e2) {
            Log.m7176b("AudioUtil", e2.getMessage());
        }
    }
}
