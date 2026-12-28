package com.samsung.android.app.smartcapture.screenrecorder;

import android.view.ContextThemeWrapper;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class RecorderStatusManager {

    /* JADX INFO: renamed from: f */
    public static final RecorderStatusManager f13877f = new RecorderStatusManager();

    /* JADX INFO: renamed from: a */
    public int f13878a = 0;

    /* JADX INFO: renamed from: b */
    public int f13879b = -1;

    /* JADX INFO: renamed from: c */
    public RecordingType f13880c = RecordingType.TYPE_FULLSCREEN;

    /* JADX INFO: renamed from: d */
    public int f13881d = 0;

    /* JADX INFO: renamed from: e */
    public RecorderStatusManagerListener f13882e;

    public interface RecorderStatusManagerListener {
        /* JADX INFO: renamed from: a */
        void mo7009a(ContextThemeWrapper contextThemeWrapper);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class RecordingType {
        private static final /* synthetic */ RecordingType[] $VALUES;
        public static final RecordingType TYPE_FULLSCREEN;
        public static final RecordingType TYPE_PARTIAL;

        static {
            RecordingType recordingType = new RecordingType("TYPE_FULLSCREEN", 0);
            TYPE_FULLSCREEN = recordingType;
            RecordingType recordingType2 = new RecordingType("TYPE_PARTIAL", 1);
            TYPE_PARTIAL = recordingType2;
            $VALUES = new RecordingType[]{recordingType, recordingType2};
        }

        public static RecordingType valueOf(String str) {
            return (RecordingType) Enum.valueOf(RecordingType.class, str);
        }

        public static RecordingType[] values() {
            return (RecordingType[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m7006a() {
        Log.m7178d("RecorderStatusManager", "getRecorderStatus() : " + this.f13881d);
        return this.f13881d;
    }

    /* JADX INFO: renamed from: b */
    public final void m7007b(int i11) {
        Log.m7178d("RecorderStatusManager", "setRecordingMode: " + i11);
        this.f13878a = i11;
    }

    /* JADX INFO: renamed from: c */
    public final void m7008c(RecordingType recordingType) {
        Log.m7178d("RecorderStatusManager", "setRecordingType: " + recordingType);
        this.f13880c = recordingType;
    }
}
