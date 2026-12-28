package com.samsung.android.app.smartcapture.screenrecorder.recorder.core;

import android.media.AudioFormat;
import android.media.AudioRecord;
import android.media.MediaFormat;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;

/* JADX INFO: loaded from: classes.dex */
public class MicAudioRecorder extends BaseAudioRecorder {
    @Override // com.samsung.android.app.smartcapture.screenrecorder.recorder.core.BaseAudioRecorder
    /* JADX INFO: renamed from: b */
    public final void mo7126b() {
        AudioRecord.Builder builder = new AudioRecord.Builder();
        builder.setAudioSource(1).setAudioFormat(new AudioFormat.Builder().setSampleRate(44100).setEncoding(2).setChannelMask(16).build()).setBufferSizeInBytes(this.f14288e);
        this.f14287d[0] = builder.build();
    }

    @Override // com.samsung.android.app.smartcapture.screenrecorder.recorder.core.BaseAudioRecorder
    /* JADX INFO: renamed from: c */
    public final void mo7127c() {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", "audio/mp4a-latm");
        mediaFormat.setInteger("aac-profile", 2);
        mediaFormat.setInteger("sample-rate", 44100);
        mediaFormat.setInteger("channel-count", 1);
        mediaFormat.setInteger("bitrate", 96000);
        mediaFormat.setInteger("max-input-size", 16384);
        m7128d(mediaFormat);
    }

    @Override // com.samsung.android.app.smartcapture.screenrecorder.recorder.core.BaseAudioRecorder
    /* JADX INFO: renamed from: e */
    public final void mo7129e() {
        m7130f(SpenSettingSelectionInfo.FIND_TYPE_TABLE, AudioRecord.getMinBufferSize(44100, 16, 2), false);
    }

    @Override // com.samsung.android.app.smartcapture.screenrecorder.recorder.core.BaseAudioRecorder
    /* JADX INFO: renamed from: i */
    public final void mo7133i() {
        m7134j();
    }
}
