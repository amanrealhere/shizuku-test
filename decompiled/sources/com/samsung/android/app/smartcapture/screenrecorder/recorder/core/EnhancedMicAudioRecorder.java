package com.samsung.android.app.smartcapture.screenrecorder.recorder.core;

import android.media.AudioFormat;
import android.media.AudioRecord;
import android.media.MediaFormat;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper$AudioRecord$Builder;
import com.samsung.android.app.smartcapture.screenrecorder.recorder.common.ScreenRecorderDefine;
import com.samsung.android.app.smartcapture.screenrecorder.util.AudioUtil;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class EnhancedMicAudioRecorder extends BaseAudioRecorder {
    @Override // com.samsung.android.app.smartcapture.screenrecorder.recorder.core.BaseAudioRecorder
    /* JADX INFO: renamed from: b */
    public final void mo7126b() {
        AudioRecord.Builder builder = new AudioRecord.Builder();
        builder.setAudioSource(1).setAudioFormat(new AudioFormat.Builder().setSampleRate(48000).setEncoding(2).setChannelMask(12).build()).setBufferSizeInBytes(this.f14288e);
        SepWrapper$AudioRecord$Builder.m6644a(builder);
        this.f14287d[0] = builder.build();
        AudioRecord.Builder builder2 = new AudioRecord.Builder();
        builder2.setAudioSource(ScreenRecorderDefine.AudioSource.f14270a).setAudioFormat(new AudioFormat.Builder().setSampleRate(48000).setEncoding(2).setChannelMask(12).build()).setBufferSizeInBytes(this.f14288e);
        this.f14287d[1] = builder2.build();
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
        m7130f(1920, AudioRecord.getMinBufferSize(48000, 12, 2), true);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x008f A[PHI: r8
      0x008f: PHI (r8v3 int) = (r8v1 int), (r8v2 int) binds: [B:38:0x008d, B:41:0x0093] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.samsung.android.app.smartcapture.screenrecorder.recorder.core.BaseAudioRecorder
    /* JADX INFO: renamed from: g */
    public final void mo7131g(AudioBuffer audioBuffer, ByteBuffer byteBuffer) {
        boolean z9 = this.f14285b.f14361k;
        MP4Recorder mP4Recorder = this.f14285b;
        boolean z11 = mP4Recorder.f14329M;
        boolean z12 = mP4Recorder.f14330N;
        int[] iArr = audioBuffer.f14273c;
        int i11 = iArr[0];
        int i12 = iArr[1];
        boolean z13 = i11 <= 0 || (z11 && !z12);
        boolean z14 = i12 <= 0;
        if (i11 < 0) {
            Log.m7176b("EnhancedMicAudioRecorder", "error occurred at CHANNEL_MIC during audio recording but muted automatically. " + i11);
        }
        if (i12 < 0) {
            Log.m7176b("EnhancedMicAudioRecorder", "error occurred at CHANNEL_PLAYBACK during audio recording but muted automatically. " + i12);
        }
        for (int i13 = 0; i13 < this.f14289f; i13++) {
            int iRound = (z14 || !(z9 || z12 || this.f14294k)) ? 0 : (short) (audioBuffer.f14271a[1][i13] * this.f14285b.f14319C);
            if (!z13 && !this.f14294k) {
                iRound = (z9 || z12) ? iRound + audioBuffer.f14271a[0][i13] : Math.round(audioBuffer.f14271a[0][i13] * 1.0f);
            }
            int i14 = 32767;
            if (iRound >= 32767) {
                iRound = i14;
            } else {
                i14 = -32768;
                if (iRound <= -32768) {
                    iRound = i14;
                }
            }
            byteBuffer.putShort((short) iRound);
        }
    }

    @Override // com.samsung.android.app.smartcapture.screenrecorder.recorder.core.BaseAudioRecorder
    /* JADX INFO: renamed from: i */
    public final void mo7133i() {
        m7134j();
    }
}
