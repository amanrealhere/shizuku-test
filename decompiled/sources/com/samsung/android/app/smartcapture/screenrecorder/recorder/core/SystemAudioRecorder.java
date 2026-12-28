package com.samsung.android.app.smartcapture.screenrecorder.recorder.core;

import android.media.AudioFormat;
import android.media.AudioRecord;
import android.media.MediaFormat;
import com.samsung.android.app.smartcapture.screenrecorder.recorder.common.ScreenRecorderDefine;
import com.samsung.android.app.smartcapture.screenrecorder.util.AudioUtil;

/* JADX INFO: loaded from: classes.dex */
public class SystemAudioRecorder extends BaseAudioRecorder {
    @Override // com.samsung.android.app.smartcapture.screenrecorder.recorder.core.BaseAudioRecorder
    /* JADX INFO: renamed from: b */
    public final void mo7126b() {
        AudioRecord.Builder builder = new AudioRecord.Builder();
        builder.setAudioSource(ScreenRecorderDefine.AudioSource.f14270a).setAudioFormat(new AudioFormat.Builder().setSampleRate(48000).setEncoding(2).setChannelMask(12).build()).setBufferSizeInBytes(this.f14288e);
        this.f14287d[0] = builder.build();
    }

    @Override // com.samsung.android.app.smartcapture.screenrecorder.recorder.core.BaseAudioRecorder
    /* JADX INFO: renamed from: c */
    public final void mo7127c() {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", "audio/mp4a-latm");
        mediaFormat.setInteger("aac-profile", 2);
        mediaFormat.setInteger("sample-rate", 48000);
        mediaFormat.setInteger("channel-count", 2);
        mediaFormat.setInteger("bitrate", 192000);
        mediaFormat.setInteger("max-input-size", this.f14288e);
        m7128d(mediaFormat);
    }

    @Override // com.samsung.android.app.smartcapture.screenrecorder.recorder.core.BaseAudioRecorder
    /* JADX INFO: renamed from: e */
    public final void mo7129e() {
        AudioUtil.m7169d();
        m7130f(1920, AudioRecord.getMinBufferSize(48000, 12, 2), false);
    }

    @Override // com.samsung.android.app.smartcapture.screenrecorder.recorder.core.BaseAudioRecorder
    /* JADX INFO: renamed from: i */
    public final void mo7133i() {
        m7134j();
    }
}
