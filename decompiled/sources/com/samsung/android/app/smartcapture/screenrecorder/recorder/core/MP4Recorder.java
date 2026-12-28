package com.samsung.android.app.smartcapture.screenrecorder.recorder.core;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.hardware.display.VirtualDisplay;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.net.Uri;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.provider.Settings;
import android.view.Display;
import android.view.Surface;
import com.samsung.android.app.sdk.deepsky.objectcapture.utils.ServiceManagerUtil;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DexUtils;
import com.samsung.android.app.smartcapture.baseutil.reflections.ReflectionUtils;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import com.samsung.android.app.smartcapture.screenrecorder.RecorderStatusManager;
import com.samsung.android.app.smartcapture.screenrecorder.recorder.common.ScreenRecorderDefine;
import com.samsung.android.app.smartcapture.screenrecorder.recorder.gles.Drawable2d;
import com.samsung.android.app.smartcapture.screenrecorder.recorder.gles.EglCore;
import com.samsung.android.app.smartcapture.screenrecorder.recorder.gles.FullFrameRect;
import com.samsung.android.app.smartcapture.screenrecorder.recorder.gles.GlUtil;
import com.samsung.android.app.smartcapture.screenrecorder.recorder.gles.OnlyTopHalfDrawable2d;
import com.samsung.android.app.smartcapture.screenrecorder.recorder.gles.SelectedAreaDrawable2d;
import com.samsung.android.app.smartcapture.screenrecorder.recorder.gles.Texture2dProgram;
import com.samsung.android.app.smartcapture.screenrecorder.recorder.gles.WindowSurface;
import com.samsung.android.app.smartcapture.screenrecorder.util.AudioUtil;
import com.samsung.android.app.smartcapture.screenrecorder.util.ContextUtil;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;
import com.samsung.android.app.smartcapture.screenrecorder.util.MediaUtil;
import com.samsung.android.app.smartcapture.screenrecorder.util.ScreenRecorderUtils;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import mh.RunnableC7278k;
import p396qj.RunnableC8592a;

/* JADX INFO: loaded from: classes.dex */
public class MP4Recorder {

    /* JADX INFO: renamed from: A */
    public int f14317A;

    /* JADX INFO: renamed from: B */
    public BaseAudioRecorder f14318B;

    /* JADX INFO: renamed from: E */
    public long f14321E;

    /* JADX INFO: renamed from: F */
    public long f14322F;

    /* JADX INFO: renamed from: H */
    public ScreenRecorderCircularBuffer f14324H;

    /* JADX INFO: renamed from: K */
    public AudioManager f14327K;

    /* JADX INFO: renamed from: P */
    public FullFrameRect f14332P;

    /* JADX INFO: renamed from: Q */
    public SurfaceTexture f14333Q;

    /* JADX INFO: renamed from: R */
    public WindowSurface f14334R;

    /* JADX INFO: renamed from: S */
    public EglCore f14335S;

    /* JADX INFO: renamed from: T */
    public HandlerThread f14336T;

    /* JADX INFO: renamed from: U */
    public float[] f14337U;

    /* JADX INFO: renamed from: V */
    public Surface f14338V;

    /* JADX INFO: renamed from: W */
    public int f14339W;

    /* JADX INFO: renamed from: a */
    public final Context f14343a;

    /* JADX INFO: renamed from: a0 */
    public long f14344a0;

    /* JADX INFO: renamed from: b0 */
    public long f14346b0;

    /* JADX INFO: renamed from: c */
    public HandlerThread f14347c;

    /* JADX INFO: renamed from: d */
    public Handler f14349d;

    /* JADX INFO: renamed from: f */
    public int f14353f;

    /* JADX INFO: renamed from: g */
    public int f14355g;

    /* JADX INFO: renamed from: h */
    public Uri f14357h;

    /* JADX INFO: renamed from: i */
    public volatile boolean f14359i;

    /* JADX INFO: renamed from: j */
    public volatile boolean f14360j;

    /* JADX INFO: renamed from: k */
    public volatile boolean f14361k;

    /* JADX INFO: renamed from: l */
    public MediaProjection f14362l;

    /* JADX INFO: renamed from: m */
    public VirtualDisplay f14363m;

    /* JADX INFO: renamed from: n */
    public Surface f14364n;

    /* JADX INFO: renamed from: o */
    public int f14365o;

    /* JADX INFO: renamed from: p */
    public int f14366p;

    /* JADX INFO: renamed from: q */
    public int f14367q;

    /* JADX INFO: renamed from: r */
    public volatile boolean f14368r;

    /* JADX INFO: renamed from: s */
    public volatile boolean f14369s;

    /* JADX INFO: renamed from: t */
    public volatile boolean f14370t;

    /* JADX INFO: renamed from: u */
    public volatile boolean f14371u;

    /* JADX INFO: renamed from: w */
    public MediaMuxer f14373w;

    /* JADX INFO: renamed from: x */
    public MediaFormat f14374x;

    /* JADX INFO: renamed from: y */
    public MediaCodec f14375y;

    /* JADX INFO: renamed from: z */
    public int f14376z;

    /* JADX INFO: renamed from: b */
    public IRecorder$OnRecorderStateChangedListener f14345b = null;

    /* JADX INFO: renamed from: v */
    public final Object f14372v = new Object();

    /* JADX INFO: renamed from: C */
    public float f14319C = 1.0f;

    /* JADX INFO: renamed from: D */
    public boolean f14320D = false;

    /* JADX INFO: renamed from: G */
    public boolean f14323G = false;

    /* JADX INFO: renamed from: I */
    public final EndOfStreamData f14325I = new EndOfStreamData();

    /* JADX INFO: renamed from: J */
    public boolean f14326J = false;

    /* JADX INFO: renamed from: L */
    public int f14328L = 0;

    /* JADX INFO: renamed from: M */
    public boolean f14329M = false;

    /* JADX INFO: renamed from: N */
    public boolean f14330N = false;

    /* JADX INFO: renamed from: O */
    public boolean f14331O = false;

    /* JADX INFO: renamed from: X */
    public final Object f14340X = new Object();

    /* JADX INFO: renamed from: Y */
    public final RectF f14341Y = new RectF(0.0f, 0.0f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: Z */
    public long f14342Z = 0;

    /* JADX INFO: renamed from: c0 */
    public final AudioDeviceCallback f14348c0 = new AudioDeviceCallback() { // from class: com.samsung.android.app.smartcapture.screenrecorder.recorder.core.MP4Recorder.1
        @Override // android.media.AudioDeviceCallback
        public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
            Log.m7175a("MP4Recorder", "onAudioDevicesAdded");
            MP4Recorder mP4Recorder = MP4Recorder.this;
            if (MP4Recorder.m7137b(mP4Recorder, audioDeviceInfoArr)) {
                mP4Recorder.m7147l(true);
            }
        }

        @Override // android.media.AudioDeviceCallback
        public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
            Log.m7175a("MP4Recorder", "onAudioDevicesRemoved");
            MP4Recorder mP4Recorder = MP4Recorder.this;
            if (MP4Recorder.m7137b(mP4Recorder, audioDeviceInfoArr)) {
                mP4Recorder.m7147l(false);
            }
        }
    };

    /* JADX INFO: renamed from: d0 */
    public final MediaProjection.Callback f14350d0 = new MediaProjection.Callback() { // from class: com.samsung.android.app.smartcapture.screenrecorder.recorder.core.MP4Recorder.2
        @Override // android.media.projection.MediaProjection.Callback
        public final void onStop() {
            MP4Recorder mP4Recorder = MP4Recorder.this;
            mP4Recorder.f14351e = 1008;
            new Handler(Looper.getMainLooper()).post(new RunnableC8592a(mP4Recorder, 1));
        }
    };

    /* JADX INFO: renamed from: e0 */
    public final BroadcastReceiver f14352e0 = new BroadcastReceiver() { // from class: com.samsung.android.app.smartcapture.screenrecorder.recorder.core.MP4Recorder.3
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if ("android.media.action.MICROPHONE_MUTE_CHANGED".equals(intent.getAction())) {
                boolean zBooleanValue = false;
                try {
                    zBooleanValue = ((Boolean) ReflectionUtils.m6593b(null, "android.media.AudioSystem", "isMicrophoneMuted", new Object[0])).booleanValue();
                } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e2) {
                    Log.m7177c("MP4Recorder", "onReceive() Exception occurred: ", e2);
                }
                Log.m7178d("MP4Recorder", "ACTION_MICROPHONE_MUTE_CHANGED, mic mute : " + zBooleanValue);
                BaseAudioRecorder baseAudioRecorder = MP4Recorder.this.f14318B;
                if (baseAudioRecorder != null) {
                    baseAudioRecorder.f14294k = zBooleanValue;
                }
            }
        }
    };

    /* JADX INFO: renamed from: f0 */
    public final MediaCodec.Callback f14354f0 = new C24305();

    /* JADX INFO: renamed from: g0 */
    public final Runnable f14356g0 = new Runnable() { // from class: com.samsung.android.app.smartcapture.screenrecorder.recorder.core.MP4Recorder.6
        @Override // java.lang.Runnable
        public final void run() {
            Log.m7176b("MP4Recorder", "muxer timeout :: AUDIO:" + MP4Recorder.this.f14369s + ", VIDEO:" + MP4Recorder.this.f14368r);
            MP4Recorder.this.f14351e = 1007;
            new Handler(Looper.getMainLooper()).post(new RunnableC8592a(MP4Recorder.this, 1));
        }
    };

    /* JADX INFO: renamed from: h0 */
    public final Runnable f14358h0 = new Runnable() { // from class: com.samsung.android.app.smartcapture.screenrecorder.recorder.core.MP4Recorder.8
        @Override // java.lang.Runnable
        public final void run() {
            if (MP4Recorder.this.f14360j) {
                return;
            }
            synchronized (MP4Recorder.this.f14340X) {
                SurfaceTexture surfaceTexture = MP4Recorder.this.f14333Q;
                if (surfaceTexture != null) {
                    try {
                        surfaceTexture.updateTexImage();
                    } catch (RuntimeException e2) {
                        Log.m7180f("MP4Recorder", "Ignore updateTexImage for exception: " + e2);
                    }
                }
            }
        }
    };

    /* JADX INFO: renamed from: e */
    public int f14351e = 0;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.screenrecorder.recorder.core.MP4Recorder$5 */
    public class C24305 extends MediaCodec.Callback {
        public C24305() {
        }

        @Override // android.media.MediaCodec.Callback
        public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
            Log.m7176b("MP4Recorder", "[video] stop " + codecException);
            Log.m7176b("MP4Recorder", codecException.getMessage());
            if (codecException.getErrorCode() == 1101) {
                new Handler(Looper.getMainLooper()).post(new RunnableC2434a(this, 1));
            }
        }

        @Override // android.media.MediaCodec.Callback
        public final void onInputBufferAvailable(MediaCodec mediaCodec, int i11) {
        }

        @Override // android.media.MediaCodec.Callback
        public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i11, MediaCodec.BufferInfo bufferInfo) {
            MP4Recorder mP4Recorder = MP4Recorder.this;
            if (mP4Recorder.f14320D || mP4Recorder.f14360j) {
                try {
                    mediaCodec.releaseOutputBuffer(i11, false);
                    return;
                } catch (Exception e2) {
                    Log.m7177c("MP4Recorder", "", e2);
                    return;
                }
            }
            try {
                ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(i11);
                MP4Recorder mP4Recorder2 = MP4Recorder.this;
                if (!mP4Recorder2.f14326J) {
                    int i12 = bufferInfo.flags;
                    if ((i12 & 1) != 0) {
                        mP4Recorder2.f14326J = true;
                    } else if ((i12 & 2) != 0) {
                        bufferInfo.size = 0;
                    }
                    Log.m7178d("MP4Recorder", "info.flags = " + bufferInfo.flags);
                }
                if (bufferInfo.size == 0) {
                    try {
                        mediaCodec.releaseOutputBuffer(i11, false);
                    } catch (Exception e11) {
                        Log.m7177c("MP4Recorder", "", e11);
                        return;
                    }
                } else {
                    if (!MP4Recorder.this.f14370t) {
                        try {
                            mediaCodec.releaseOutputBuffer(i11, false);
                            return;
                        } catch (Exception e12) {
                            Log.m7177c("MP4Recorder", "", e12);
                            return;
                        }
                    }
                    MP4Recorder mP4Recorder3 = MP4Recorder.this;
                    MediaCodec mediaCodec2 = mP4Recorder3.f14375y;
                    int i13 = mP4Recorder3.f14376z;
                    EndOfStreamData endOfStreamData = mP4Recorder3.f14325I;
                    endOfStreamData.f14387c = bufferInfo.presentationTimeUs;
                    endOfStreamData.f14388d = System.nanoTime() / 1000;
                    bufferInfo.presentationTimeUs -= mP4Recorder3.f14322F / 1000;
                    try {
                        if (!mP4Recorder3.f14360j && mP4Recorder3.f14359i) {
                            mP4Recorder3.m7145j(outputBuffer, bufferInfo);
                            mP4Recorder3.f14349d.post(mP4Recorder3.new WriteSampleDataRunnable(i13, bufferInfo));
                        }
                        try {
                            mediaCodec2.releaseOutputBuffer(i11, false);
                        } catch (Exception e13) {
                            Log.m7177c("MP4Recorder", "", e13);
                        }
                    } catch (Exception e14) {
                        Log.m7177c("MP4Recorder", "", e14);
                    }
                }
                if ((bufferInfo.flags & 4) != 0) {
                    Log.m7178d("MP4Recorder", "BUFFER_FLAG_END_OF_STREAM");
                }
            } catch (Exception e15) {
                Log.m7177c("MP4Recorder", "", e15);
                try {
                    mediaCodec.releaseOutputBuffer(i11, false);
                } catch (Exception e16) {
                    Log.m7177c("MP4Recorder", "", e16);
                }
            }
        }

        @Override // android.media.MediaCodec.Callback
        public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
            Log.m7178d("MP4Recorder", "[video] onOutputFormatChanged");
            if (MP4Recorder.this.f14373w != null) {
                try {
                    mediaFormat.setInteger("param-meta-author", 3);
                    MP4Recorder mP4Recorder = MP4Recorder.this;
                    mP4Recorder.f14376z = mP4Recorder.f14373w.addTrack(mediaFormat);
                    MP4Recorder mP4Recorder2 = MP4Recorder.this;
                    mP4Recorder2.f14368r = true;
                    Log.m7178d("MP4Recorder", "video track ready to mux");
                    mP4Recorder2.m7139d();
                } catch (Exception e2) {
                    Log.m7178d("MP4Recorder", "[video] onOutputFormatChanged Exception");
                    Log.m7177c("MP4Recorder", "", e2);
                }
            }
        }
    }

    public static class EndOfStreamData {

        /* JADX INFO: renamed from: b */
        public final MediaCodec.BufferInfo f14386b;

        /* JADX INFO: renamed from: c */
        public long f14387c = 0;

        /* JADX INFO: renamed from: d */
        public long f14388d = 0;

        /* JADX INFO: renamed from: a */
        public final ByteBuffer f14385a = ByteBuffer.allocate(0);

        public EndOfStreamData() {
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            this.f14386b = bufferInfo;
            bufferInfo.flags |= 4;
            bufferInfo.size = 0;
        }
    }

    public class WriteSampleDataRunnable implements Runnable {

        /* JADX INFO: renamed from: a */
        public final int f14389a;

        /* JADX INFO: renamed from: b */
        public final MediaCodec.BufferInfo f14390b;

        public WriteSampleDataRunnable(int i11, MediaCodec.BufferInfo bufferInfo) {
            this.f14389a = i11;
            this.f14390b = bufferInfo;
        }

        @Override // java.lang.Runnable
        public final void run() {
            MP4Recorder mP4Recorder;
            MediaMuxer mediaMuxer;
            try {
                synchronized (MP4Recorder.this.f14372v) {
                    try {
                        MP4Recorder mP4Recorder2 = MP4Recorder.this;
                        if (mP4Recorder2.f14324H != null) {
                            if (mP4Recorder2.f14370t && (mediaMuxer = (mP4Recorder = MP4Recorder.this).f14373w) != null) {
                                mediaMuxer.writeSampleData(this.f14389a, mP4Recorder.f14324H.m7155b(this.f14390b), this.f14390b);
                            }
                            ScreenRecorderCircularBuffer screenRecorderCircularBuffer = MP4Recorder.this.f14324H;
                            if (screenRecorderCircularBuffer.m7156c()) {
                                throw new RuntimeException("Can't removeTail() in empty buffer");
                            }
                            screenRecorderCircularBuffer.f14402k = (screenRecorderCircularBuffer.f14402k + 1) % screenRecorderCircularBuffer.f14400i;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Exception e2) {
                Log.m7177c("MP4Recorder", "", e2);
            }
        }
    }

    public MP4Recorder(Context context) {
        this.f14343a = context;
    }

    /* JADX INFO: renamed from: a */
    public static int m7136a(MP4Recorder mP4Recorder) {
        mP4Recorder.getClass();
        Log.m7178d("MP4Recorder", "init");
        mP4Recorder.f14376z = -1;
        mP4Recorder.f14370t = false;
        mP4Recorder.f14368r = false;
        mP4Recorder.f14369s = false;
        mP4Recorder.f14371u = false;
        try {
            mP4Recorder.m7143h();
            try {
                mP4Recorder.m7141f();
                try {
                    mP4Recorder.m7142g();
                    if (mP4Recorder.f14327K != null) {
                        Log.m7175a("MP4Recorder", "registerAudioDeviceCallback");
                        mP4Recorder.f14327K.registerAudioDeviceCallback(mP4Recorder.f14348c0, null);
                    }
                    return 0;
                } catch (IOException | IllegalArgumentException e2) {
                    Log.m7177c("MP4Recorder", "uri = " + mP4Recorder.f14357h, e2);
                    return 1003;
                }
            } catch (Error | Exception e11) {
                Log.m7177c("MP4Recorder", "", e11);
                return ServiceManagerUtil.MSG_INSERT_CLIPPED_IMAGE_TO_DB;
            }
        } catch (Error | Exception e12) {
            Log.m7177c("MP4Recorder", "", e12);
            return 1001;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m7137b(MP4Recorder mP4Recorder, AudioDeviceInfo[] audioDeviceInfoArr) {
        Log.m7175a("MP4Recorder", "isExistBlueToothA2DP");
        for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
            if (audioDeviceInfo.getType() == 8) {
                Log.m7175a("MP4Recorder", "isExistBlueToothA2DP : true");
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static void m7138c(MP4Recorder mP4Recorder) {
        int i11;
        AudioRecord[] audioRecordArr;
        AudioRecord audioRecord;
        mP4Recorder.getClass();
        Log.m7178d("MP4Recorder", "startRecording");
        int i12 = 1;
        if (mP4Recorder.f14323G) {
            mP4Recorder.f14320D = true;
        }
        EGLConfig eGLConfig = null;
        try {
            MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType("video/avc");
            mP4Recorder.f14375y = mediaCodecCreateEncoderByType;
            mediaCodecCreateEncoderByType.configure(mP4Recorder.f14374x, (Surface) null, (MediaCrypto) null, 1);
        } catch (MediaCodec.CodecException e2) {
            Log.m7176b("MP4Recorder", e2.toString());
            if (e2.getErrorCode() == 1100) {
                try {
                    Log.m7178d("MP4Recorder", "Try to use software codec");
                    mP4Recorder.f14375y.release();
                    MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName("c2.android.avc.encoder");
                    mP4Recorder.f14375y = mediaCodecCreateByCodecName;
                    mediaCodecCreateByCodecName.configure(mP4Recorder.f14374x, (Surface) null, (MediaCrypto) null, 1);
                } catch (IOException e11) {
                    Log.m7176b("MP4Recorder", e11.toString());
                }
            }
        } catch (IOException e12) {
            Log.m7176b("MP4Recorder", e12.toString());
        }
        mP4Recorder.f14375y.setCallback(mP4Recorder.f14354f0);
        mP4Recorder.f14364n = mP4Recorder.f14375y.createInputSurface();
        try {
            mP4Recorder.f14375y.start();
        } catch (MediaCodec.CodecException e13) {
            int errorCode = e13.getErrorCode();
            Log.m7177c("MP4Recorder", "codec start() , error code : " + errorCode, e13);
            if (errorCode == 1100) {
                mP4Recorder.f14351e = 1100;
                new Handler(Looper.getMainLooper()).post(new RunnableC8592a(mP4Recorder, 1));
            }
        }
        BaseAudioRecorder baseAudioRecorder = mP4Recorder.f14318B;
        if (baseAudioRecorder != null && (i11 = mP4Recorder.f14317A) != 0) {
            Log.m7175a("BaseAudioRecorder", "setAudioOption:" + i11);
            baseAudioRecorder.f14303t = i11;
            if (mP4Recorder.f14317A == 4 && AudioUtil.m7168c() && !mP4Recorder.f14361k) {
                mP4Recorder.m7148m();
            }
            BaseAudioRecorder baseAudioRecorder2 = mP4Recorder.f14318B;
            baseAudioRecorder2.f14295l = 0;
            baseAudioRecorder2.f14296m = 0;
            baseAudioRecorder2.f14298o.configure(baseAudioRecorder2.f14284a, (Surface) null, (MediaCrypto) null, 1);
            if (baseAudioRecorder2.f14304u != null && baseAudioRecorder2.f14303t == 4 && AudioUtil.m7168c() && !baseAudioRecorder2.f14285b.f14361k && (audioRecordArr = baseAudioRecorder2.f14287d) != null && (audioRecord = audioRecordArr[0]) != null) {
                audioRecord.setPreferredDevice(baseAudioRecorder2.f14304u);
            }
            AudioRecord[] audioRecordArr2 = baseAudioRecorder2.f14287d;
            if (audioRecordArr2 != null) {
                for (AudioRecord audioRecord2 : audioRecordArr2) {
                    audioRecord2.startRecording();
                }
            }
            baseAudioRecorder2.mo7133i();
            baseAudioRecorder2.f14298o.start();
        }
        EGLContext eGLContextEglGetCurrentContext = EGL14.eglGetCurrentContext();
        EglCore eglCore = new EglCore();
        EGLDisplay eGLDisplay = EGL14.EGL_NO_DISPLAY;
        eglCore.f14414a = eGLDisplay;
        eglCore.f14415b = EGL14.EGL_NO_CONTEXT;
        eglCore.f14416c = null;
        if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
            throw new RuntimeException("EGL already set up");
        }
        if (eGLContextEglGetCurrentContext == null) {
            eGLContextEglGetCurrentContext = EGL14.EGL_NO_CONTEXT;
        }
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        eglCore.f14414a = eGLDisplayEglGetDisplay;
        if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            throw new RuntimeException("unable to get EGL14 display");
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
            eglCore.f14414a = null;
            throw new RuntimeException("unable to initialize EGL14");
        }
        if (eglCore.f14415b == EGL14.EGL_NO_CONTEXT) {
            int[] iArr2 = {12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12344, 0, 12344};
            iArr2[10] = 12610;
            iArr2[11] = 1;
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            if (EGL14.eglChooseConfig(eglCore.f14414a, iArr2, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
                eGLConfig = eGLConfigArr[0];
            } else {
                android.util.Log.w("FlexModeRecordingGLES", "unable to find RGB8888 / 2 EGLConfig");
            }
            if (eGLConfig == null) {
                throw new RuntimeException("Unable to find a suitable EGLConfig");
            }
            EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eglCore.f14414a, eGLConfig, eGLContextEglGetCurrentContext, new int[]{12440, 2, 12344}, 0);
            EglCore.m7159a("eglCreateContext");
            eglCore.f14416c = eGLConfig;
            eglCore.f14415b = eGLContextEglCreateContext;
        }
        int[] iArr3 = new int[1];
        EGL14.eglQueryContext(eglCore.f14414a, eglCore.f14415b, 12440, iArr3, 0);
        android.util.Log.d("FlexModeRecordingGLES", "EGLContext created, client version " + iArr3[0]);
        mP4Recorder.f14335S = eglCore;
        WindowSurface windowSurface = new WindowSurface(eglCore, mP4Recorder.f14364n);
        mP4Recorder.f14334R = windowSurface;
        EglCore eglCore2 = windowSurface.f14417a;
        EGLSurface eGLSurface = windowSurface.f14418b;
        if (eglCore2.f14414a == EGL14.EGL_NO_DISPLAY) {
            android.util.Log.d("FlexModeRecordingGLES", "NOTE: makeCurrent w/o display");
        }
        if (!EGL14.eglMakeCurrent(eglCore2.f14414a, eGLSurface, eGLSurface, eglCore2.f14415b)) {
            throw new RuntimeException("eglMakeCurrent failed");
        }
        Texture2dProgram texture2dProgram = new Texture2dProgram(Texture2dProgram.ProgramType.TEXTURE_EXT);
        FullFrameRect fullFrameRect = new FullFrameRect();
        Drawable2d.Prefab prefab = Drawable2d.Prefab.FULL_RECTANGLE;
        fullFrameRect.f14419a = new Drawable2d(prefab);
        fullFrameRect.f14420b = texture2dProgram;
        mP4Recorder.f14332P = fullFrameRect;
        if (ScreenRecorderUtils.m7203i()) {
            FullFrameRect fullFrameRect2 = mP4Recorder.f14332P;
            RectF rectF = mP4Recorder.f14341Y;
            fullFrameRect2.getClass();
            fullFrameRect2.f14419a = new SelectedAreaDrawable2d(prefab, rectF);
        } else if (mP4Recorder.f14331O) {
            FullFrameRect fullFrameRect3 = mP4Recorder.f14332P;
            fullFrameRect3.getClass();
            fullFrameRect3.f14419a = new OnlyTopHalfDrawable2d(prefab);
        }
        Texture2dProgram texture2dProgram2 = mP4Recorder.f14332P.f14420b;
        texture2dProgram2.getClass();
        int[] iArr4 = new int[1];
        GLES20.glGenTextures(1, iArr4, 0);
        GlUtil.m7162a("glGenTextures");
        int i13 = iArr4[0];
        GLES20.glBindTexture(texture2dProgram2.f14433i, i13);
        GlUtil.m7162a("glBindTexture " + i13);
        GLES20.glTexParameterf(36197, 10241, 9728.0f);
        GLES20.glTexParameterf(36197, 10240, 9729.0f);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        GlUtil.m7162a("glTexParameter");
        mP4Recorder.f14339W = i13;
        Log.m7178d("MP4Recorder", "Texture created id: " + mP4Recorder.f14339W);
        HandlerThread handlerThread = new HandlerThread("VideoFrameHandler");
        mP4Recorder.f14336T = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(mP4Recorder.f14336T.getLooper());
        synchronized (mP4Recorder.f14340X) {
            SurfaceTexture surfaceTexture = new SurfaceTexture(mP4Recorder.f14339W);
            mP4Recorder.f14333Q = surfaceTexture;
            surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: com.samsung.android.app.smartcapture.screenrecorder.recorder.core.MP4Recorder.7
                @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
                public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                    if (MP4Recorder.this.f14360j) {
                        return;
                    }
                    MP4Recorder mP4Recorder2 = MP4Recorder.this;
                    mP4Recorder2.f14349d.post(mP4Recorder2.f14358h0);
                    if (surfaceTexture2.getTimestamp() == 0) {
                        Log.m7180f("MP4Recorder", "Ignoring surface texture with zero timestamp");
                        return;
                    }
                    MP4Recorder mP4Recorder3 = MP4Recorder.this;
                    if (mP4Recorder3.f14337U == null) {
                        mP4Recorder3.f14337U = new float[16];
                    }
                    surfaceTexture2.getTransformMatrix(mP4Recorder3.f14337U);
                    MP4Recorder mP4Recorder4 = MP4Recorder.this;
                    float[] fArr = mP4Recorder4.f14337U;
                    long timestamp = surfaceTexture2.getTimestamp();
                    long j11 = mP4Recorder4.f14342Z;
                    if (j11 == 0 || timestamp - j11 >= mP4Recorder4.f14344a0 - mP4Recorder4.f14346b0) {
                        mP4Recorder4.f14342Z = timestamp;
                        mP4Recorder4.f14349d.post(new RunnableC7278k(mP4Recorder4, fArr, timestamp, 4));
                    }
                }
            }, handler);
            mP4Recorder.f14333Q.setDefaultBufferSize(mP4Recorder.f14353f, mP4Recorder.f14355g);
            mP4Recorder.f14338V = new Surface(mP4Recorder.f14333Q);
            long j11 = 1000000000 / ((long) mP4Recorder.f14366p);
            mP4Recorder.f14344a0 = j11;
            mP4Recorder.f14346b0 = j11 / 10;
        }
        Context contextM7173b = mP4Recorder.f14343a;
        Log.m7178d("MP4Recorder", "initVirtualDisplay");
        if (ScreenRecorderUtils.m7200f()) {
            Context contextM7172a = ContextUtil.m7172a(contextM7173b, DeviceUtils.m6286K("TYPE_SCREENSHOT"));
            Display displayM6353b = DexUtils.m6353b(contextM7173b, RecorderStatusManager.f13877f.f13879b);
            int displayId = displayM6353b != null ? displayM6353b.getDisplayId() : 0;
            Log.m7178d("MP4Recorder", "dex window context - display id : " + displayId);
            i12 = displayId;
            contextM7173b = contextM7172a;
        } else if (ScreenRecorderUtils.m7206l()) {
            Log.m7178d("MP4Recorder", "cover window context");
            contextM7173b = ContextUtil.m7173b(contextM7173b);
        } else {
            i12 = 0;
        }
        MediaProjectionManager mediaProjectionManager = (MediaProjectionManager) contextM7173b.getSystemService("media_projection");
        if (mediaProjectionManager == null) {
            throw new NullPointerException("mediaProjectionManager null");
        }
        try {
            mP4Recorder.m7140e(mediaProjectionManager, i12);
        } catch (Error | RuntimeException e14) {
            android.util.Log.w("[SC_ScreenRecorder]_".concat("MP4Recorder"), "initVirtualDisplay()", e14);
            mP4Recorder.f14362l.unregisterCallback(mP4Recorder.f14350d0);
            mP4Recorder.m7140e(mediaProjectionManager, i12);
        }
        IRecorder$OnRecorderStateChangedListener iRecorder$OnRecorderStateChangedListener = mP4Recorder.f14345b;
        if (iRecorder$OnRecorderStateChangedListener != null) {
            iRecorder$OnRecorderStateChangedListener.mo7123e();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m7139d() {
        Handler handler;
        Handler handler2;
        if (!this.f14371u && (handler2 = this.f14349d) != null) {
            handler2.postDelayed(this.f14356g0, 3000L);
            this.f14371u = true;
            Log.m7178d("MP4Recorder", "start muxer timeout checker");
        }
        if (this.f14369s && this.f14368r) {
            if (this.f14371u && (handler = this.f14349d) != null) {
                handler.removeCallbacks(this.f14356g0);
            }
            if (!this.f14359i || this.f14360j) {
                Log.m7176b("MP4Recorder", "abort startMuxer : already stopped");
                return;
            }
            synchronized (this) {
                try {
                    if (this.f14373w == null || this.f14370t) {
                        Log.m7176b("MP4Recorder", "startMuxer:already started");
                    } else {
                        this.f14373w.start();
                        Log.m7178d("MP4Recorder", "startMuxer");
                        this.f14370t = true;
                        IRecorder$OnRecorderStateChangedListener iRecorder$OnRecorderStateChangedListener = this.f14345b;
                        if (iRecorder$OnRecorderStateChangedListener != null) {
                            iRecorder$OnRecorderStateChangedListener.mo7121c();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m7140e(MediaProjectionManager mediaProjectionManager, int i11) {
        MediaProjection mediaProjectionM6658a = SepWrapper.MediaProjectionManager.m6658a(mediaProjectionManager, i11);
        this.f14362l = mediaProjectionM6658a;
        if (mediaProjectionM6658a != null) {
            mediaProjectionM6658a.registerCallback(this.f14350d0, null);
            Surface surface = this.f14338V;
            if (surface == null) {
                surface = this.f14364n;
            }
            VirtualDisplay virtualDisplayCreateVirtualDisplay = this.f14362l.createVirtualDisplay("ScreenRecorder", this.f14353f, this.f14355g, MOCRLang.GURMUKHI, 0, surface, null, null);
            this.f14363m = virtualDisplayCreateVirtualDisplay;
            if (virtualDisplayCreateVirtualDisplay == null) {
                throw new RuntimeException("Virtual Display Creation Failed");
            }
            Log.m7178d("MP4Recorder", "initVirtualDisplay succeed");
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m7141f() {
        float[] fArr = ScreenRecorderDefine.f14269a;
        Context context = this.f14343a;
        Log.m7178d("MP4Recorder", "initAudio : " + this.f14317A);
        int i11 = this.f14317A;
        int i12 = 2;
        if (i11 == 2) {
            SystemAudioRecorder systemAudioRecorder = new SystemAudioRecorder(this);
            Log.m7178d("SystemAudioRecorder", "instance created");
            this.f14318B = systemAudioRecorder;
        } else if (i11 == 3) {
            MicAudioRecorder micAudioRecorder = new MicAudioRecorder(this);
            Log.m7178d("MicAudioRecorder", "instance created");
            this.f14318B = micAudioRecorder;
        } else if (i11 == 4) {
            EnhancedMicAudioRecorder enhancedMicAudioRecorder = new EnhancedMicAudioRecorder(this);
            Log.m7178d("EnhancedMicAudioRecorder", "instance created");
            this.f14318B = enhancedMicAudioRecorder;
        }
        context.registerReceiver(this.f14352e0, new IntentFilter("android.media.action.MICROPHONE_MUTE_CHANGED"), 4);
        BaseAudioRecorder baseAudioRecorder = this.f14318B;
        if (baseAudioRecorder == null || this.f14317A == 0) {
            this.f14369s = true;
            Log.m7178d("MP4Recorder", "audio track ready to mux");
            m7139d();
        } else {
            baseAudioRecorder.f14293j = this.f14323G;
            baseAudioRecorder.mo7129e();
            baseAudioRecorder.f14289f = (int) (((double) baseAudioRecorder.f14288e) * 0.5d);
            int i13 = 60;
            baseAudioRecorder.f14286c = new AudioBuffer[60];
            int i14 = 0;
            while (i14 < i13) {
                AudioBuffer[] audioBufferArr = baseAudioRecorder.f14286c;
                int i15 = baseAudioRecorder.f14289f;
                int i16 = baseAudioRecorder.f14297n ? i12 : 1;
                AudioBuffer audioBuffer = new AudioBuffer();
                audioBuffer.f14271a = new short[i16][];
                for (int i17 = 0; i17 < i16; i17++) {
                    audioBuffer.f14271a[i17] = new short[i15];
                }
                audioBuffer.f14272b = 0L;
                audioBuffer.f14273c = new int[i16];
                audioBuffer.f14274d = false;
                audioBufferArr[i14] = audioBuffer;
                i14++;
                i13 = 60;
                i12 = 2;
            }
            baseAudioRecorder.mo7127c();
            if (baseAudioRecorder.f14293j) {
                baseAudioRecorder.f14291h = true;
            }
        }
        try {
            int streamVolume = ((AudioManager) context.getSystemService("audio")).getStreamVolume(3);
            this.f14319C = fArr[streamVolume];
            Log.m7175a("MP4Recorder", "mInAppVolumeScale = " + this.f14319C + " CURRENT VOLUME = " + streamVolume);
        } catch (ArrayIndexOutOfBoundsException unused) {
            Log.m7176b("MP4Recorder", "ArrayIndexOutOfBoundsException, audio volume table set 7");
            this.f14319C = fArr[7];
        }
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        this.f14327K = audioManager;
        if (audioManager == null || SepWrapper.AudioManager.m6640a(audioManager) != 8) {
            return;
        }
        m7147l(true);
    }

    /* JADX INFO: renamed from: g */
    public final void m7142g() throws IOException {
        MediaMuxer mediaMuxer;
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = this.f14343a.getContentResolver().openFileDescriptor(this.f14357h, "w");
        if (parcelFileDescriptorOpenFileDescriptor != null) {
            try {
                mediaMuxer = new MediaMuxer(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), 0);
            } catch (Throwable th2) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } else {
            mediaMuxer = null;
        }
        if (parcelFileDescriptorOpenFileDescriptor != null) {
            parcelFileDescriptorOpenFileDescriptor.close();
        }
        this.f14373w = mediaMuxer;
        BaseAudioRecorder baseAudioRecorder = this.f14318B;
        if (baseAudioRecorder != null && this.f14317A != 0) {
            baseAudioRecorder.f14299p = mediaMuxer;
        }
        Log.m7178d("MP4Recorder", "initMuxer completed");
    }

    /* JADX INFO: renamed from: h */
    public final void m7143h() {
        int i11;
        long j11;
        Log.m7178d("MP4Recorder", "initVideoCodec : video/avc");
        if (ScreenRecorderUtils.m7203i()) {
            float f11 = this.f14353f;
            RectF rectF = this.f14341Y;
            int iRound = Math.round(rectF.width() * f11);
            int iRound2 = Math.round(rectF.height() * this.f14355g);
            MediaCodecInfo.VideoCapabilities videoCapabilitiesM7184d = MediaUtil.m7184d();
            if (videoCapabilitiesM7184d != null) {
                int iIntValue = ((Integer) videoCapabilitiesM7184d.getSupportedHeights().getLower()).intValue();
                if (iRound2 < iIntValue) {
                    Log.m7178d("MediaUtil", "force set height as: " + iIntValue + "(supported minimum height)");
                    iRound = (iRound * iIntValue) / iRound2;
                    iRound2 = iIntValue;
                }
                int iIntValue2 = ((Integer) videoCapabilitiesM7184d.getSupportedWidths().getLower()).intValue();
                if (iRound < iIntValue2) {
                    Log.m7178d("MediaUtil", "force set width as: " + iIntValue2 + "(supported minimum width)");
                    iRound2 = (iRound2 * iIntValue2) / iRound;
                    iRound = iIntValue2;
                }
            }
            Point point = new Point((iRound / 2) * 2, (iRound2 / 2) * 2);
            this.f14374x = MediaFormat.createVideoFormat("video/avc", point.x, point.y);
        } else {
            int i12 = this.f14353f;
            if (this.f14331O) {
                i11 = this.f14355g / 2;
                if (i11 % 2 != 0) {
                    i11--;
                }
            } else {
                i11 = this.f14355g;
            }
            this.f14374x = MediaFormat.createVideoFormat("video/avc", i12, i11);
        }
        this.f14374x.setInteger("bitrate", this.f14365o);
        this.f14374x.setInteger("frame-rate", this.f14366p);
        this.f14374x.setInteger("color-format", 2130708361);
        this.f14374x.setInteger("i-frame-interval", this.f14367q);
        this.f14374x.setLong("repeat-previous-frame-after", 1000000L);
        MediaCodecInfo[] codecInfos = new MediaCodecList(1).getCodecInfos();
        int length = codecInfos.length;
        int i13 = 0;
        while (true) {
            if (i13 >= length) {
                Log.m7176b("AudioUtil", "isSupportedEncoder : false");
                break;
            }
            MediaCodecInfo mediaCodecInfo = codecInfos[i13];
            if (mediaCodecInfo.isEncoder()) {
                try {
                    for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : mediaCodecInfo.getCapabilitiesForType("video/avc").profileLevels) {
                        if (codecProfileLevel.profile == 2 && codecProfileLevel.level >= 2048) {
                            Log.m7178d("AudioUtil", "isSupportedEncoder : true");
                            try {
                                ActivityManager activityManager = (ActivityManager) this.f14343a.getSystemService("activity");
                                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                                activityManager.getMemoryInfo(memoryInfo);
                                Log.m7178d("MP4Recorder", "PhysicalMemorySize : " + memoryInfo.totalMem);
                                j11 = memoryInfo.totalMem / 1073741824;
                            } catch (Exception e2) {
                                Log.m7177c("MP4Recorder", "", e2);
                                j11 = 0;
                            }
                            if (j11 < 3) {
                                break;
                            }
                            Log.m7178d("MP4Recorder", "initVideoCodec : apply AVCMainProfileLevel4");
                            this.f14374x.setInteger("profile", 2);
                            this.f14374x.setInteger("level", SpenSettingSelectionInfo.FIND_TYPE_TABLE);
                            break;
                        }
                    }
                } catch (RuntimeException e11) {
                    Log.m7179e("AudioUtil", e11.toString());
                }
            }
            i13++;
        }
        HashMap map = DeviceUtils.f12964a;
        if (Build.HARDWARE.equals("qcom")) {
            this.f14374x.setInteger("vendor.qti-ext-enc-content-adaptive-mode.value", 3);
        }
        this.f14324H = new ScreenRecorderCircularBuffer(this.f14374x);
    }

    /* JADX INFO: renamed from: i */
    public final synchronized void m7144i() {
        try {
            Log.m7175a("MP4Recorder", "pause");
            this.f14321E = System.nanoTime();
            m7149n(new Bundle(), "pause");
            this.f14320D = true;
            BaseAudioRecorder baseAudioRecorder = this.f14318B;
            if (baseAudioRecorder != null && this.f14317A != 0) {
                Bundle bundle = new Bundle();
                bundle.putInt("drop-input-frames", 1);
                baseAudioRecorder.m7132h(bundle, "pause");
                baseAudioRecorder.f14291h = true;
            }
            this.f14326J = false;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m7145j(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f14372v) {
            try {
                if (this.f14351e == 0) {
                    int i11 = bufferInfo.size;
                    ScreenRecorderCircularBuffer screenRecorderCircularBuffer = this.f14324H;
                    if (i11 > screenRecorderCircularBuffer.f14394c) {
                        Log.m7176b("MP4Recorder", "Enormous packet: " + bufferInfo.size + " vs. buffer " + this.f14324H.f14394c);
                        this.f14351e = 1005;
                        new Handler(Looper.getMainLooper()).post(new RunnableC8592a(this, 1));
                        return;
                    }
                    screenRecorderCircularBuffer.m7157d(byteBuffer, bufferInfo);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final synchronized void m7146k() {
        Log.m7175a("MP4Recorder", "resume");
        this.f14322F = (System.nanoTime() - this.f14321E) + this.f14322F;
        this.f14321E = 0L;
        Bundle bundle = new Bundle();
        bundle.putInt("request-sync", 0);
        m7149n(bundle, "resume");
        this.f14320D = false;
        BaseAudioRecorder baseAudioRecorder = this.f14318B;
        if (baseAudioRecorder != null && this.f14317A != 0) {
            long j11 = this.f14322F;
            Bundle bundle2 = new Bundle();
            bundle2.putInt("drop-input-frames", 0);
            bundle2.putInt("request-sync", 0);
            baseAudioRecorder.m7132h(bundle2, "resume");
            baseAudioRecorder.f14291h = false;
            baseAudioRecorder.f14292i = j11;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m7147l(boolean z9) {
        this.f14328L = z9 ? Settings.Secure.getInt(this.f14343a.getContentResolver(), "bt_a2dp_audio_latency", 180) : 0;
        Log.m7175a("MP4Recorder", "setBtA2dpAudioLatency mBtA2dpAudioLatency is :" + this.f14328L);
        BaseAudioRecorder baseAudioRecorder = this.f14318B;
        if (baseAudioRecorder != null) {
            baseAudioRecorder.f14306w = this.f14328L;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m7148m() {
        Log.m7178d("MP4Recorder", "setTopMicAudioDeviceInfo");
        AudioDeviceInfo[] devices = ((AudioManager) this.f14343a.getSystemService("audio")).getDevices(1);
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        for (AudioDeviceInfo audioDeviceInfo : devices) {
            Log.m7178d("AudioUtil", "AudioDeviceType : " + audioDeviceInfo.getType() + " AudioDeviceAddress : " + audioDeviceInfo.getAddress());
            arrayList.add(audioDeviceInfo);
        }
        while (true) {
            if (i11 >= arrayList.size()) {
                i11 = -1;
                break;
            }
            AudioDeviceInfo audioDeviceInfo2 = (AudioDeviceInfo) arrayList.get(i11);
            if (audioDeviceInfo2.getType() == 15 && "back".equals(audioDeviceInfo2.getAddress())) {
                Log.m7178d("MP4Recorder", "setTopMicAudioDeviceInfo audioDeviceIndex is " + i11);
                break;
            }
            i11++;
        }
        BaseAudioRecorder baseAudioRecorder = this.f14318B;
        if (baseAudioRecorder == null || i11 == -1) {
            return;
        }
        baseAudioRecorder.f14304u = (AudioDeviceInfo) arrayList.get(i11);
    }

    /* JADX INFO: renamed from: n */
    public final void m7149n(Bundle bundle, String str) {
        MediaCodec mediaCodec = this.f14375y;
        if (mediaCodec != null) {
            try {
                mediaCodec.setParameters(bundle);
            } catch (MediaCodec.CodecException e2) {
                Log.m7177c("MP4Recorder", str.concat(": setParameters failed"), e2);
                if (e2.getErrorCode() == 1101) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC8592a(this, 0));
                }
            } catch (IllegalStateException e11) {
                Log.m7177c("MP4Recorder", str.concat(": setParameters failed"), e11);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final synchronized void m7150o() {
        Log.m7175a("MP4Recorder", "start");
        this.f14359i = true;
        this.f14360j = false;
        HandlerThread handlerThread = new HandlerThread("ScreenRecorder RecordingThread");
        this.f14347c = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(this.f14347c.getLooper());
        this.f14349d = handler;
        handler.post(new Runnable() { // from class: com.samsung.android.app.smartcapture.screenrecorder.recorder.core.MP4Recorder.4
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (MP4Recorder.this) {
                    if (!MP4Recorder.this.f14359i || MP4Recorder.this.f14360j) {
                        Log.m7176b("MP4Recorder", "abort recording immediately");
                    } else {
                        Log.m7175a("MP4Recorder", "post");
                        MP4Recorder mP4Recorder = MP4Recorder.this;
                        mP4Recorder.f14351e = MP4Recorder.m7136a(mP4Recorder);
                        Handler handler2 = new Handler(Looper.getMainLooper());
                        MP4Recorder mP4Recorder2 = MP4Recorder.this;
                        if (mP4Recorder2.f14351e == 0) {
                            try {
                                Process.setThreadPriority(-8);
                                MP4Recorder.m7138c(MP4Recorder.this);
                            } catch (Error | Exception e2) {
                                Log.m7177c("MP4Recorder", "start()", e2);
                                MP4Recorder mP4Recorder3 = MP4Recorder.this;
                                mP4Recorder3.f14351e = 1004;
                                handler2.post(new RunnableC8592a(mP4Recorder3, 1));
                            }
                            IRecorder$OnRecorderStateChangedListener iRecorder$OnRecorderStateChangedListener = MP4Recorder.this.f14345b;
                            if (iRecorder$OnRecorderStateChangedListener != null) {
                                iRecorder$OnRecorderStateChangedListener.mo7120b();
                            }
                        } else {
                            handler2.post(new RunnableC8592a(mP4Recorder2, 1));
                        }
                        Log.m7175a("MP4Recorder", "post end");
                    }
                }
            }
        });
        Log.m7175a("MP4Recorder", "start end");
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0042 A[Catch: all -> 0x0031, TryCatch #0 {, blocks: (B:4:0x0005, B:6:0x0009, B:9:0x000f, B:11:0x002b, B:17:0x003e, B:19:0x0042, B:20:0x0045, B:21:0x004a, B:23:0x0053, B:27:0x0060, B:29:0x0067, B:30:0x0075, B:32:0x007e, B:33:0x0083, B:35:0x0087, B:37:0x008d, B:38:0x0092, B:26:0x005b, B:16:0x0035, B:41:0x009b), top: B:46:0x0005, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0053 A[Catch: all -> 0x0031, Exception -> 0x005a, TRY_LEAVE, TryCatch #2 {Exception -> 0x005a, blocks: (B:21:0x004a, B:23:0x0053), top: B:49:0x004a, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0067 A[Catch: all -> 0x0031, TryCatch #0 {, blocks: (B:4:0x0005, B:6:0x0009, B:9:0x000f, B:11:0x002b, B:17:0x003e, B:19:0x0042, B:20:0x0045, B:21:0x004a, B:23:0x0053, B:27:0x0060, B:29:0x0067, B:30:0x0075, B:32:0x007e, B:33:0x0083, B:35:0x0087, B:37:0x008d, B:38:0x0092, B:26:0x005b, B:16:0x0035, B:41:0x009b), top: B:46:0x0005, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x007e A[Catch: all -> 0x0031, TryCatch #0 {, blocks: (B:4:0x0005, B:6:0x0009, B:9:0x000f, B:11:0x002b, B:17:0x003e, B:19:0x0042, B:20:0x0045, B:21:0x004a, B:23:0x0053, B:27:0x0060, B:29:0x0067, B:30:0x0075, B:32:0x007e, B:33:0x0083, B:35:0x0087, B:37:0x008d, B:38:0x0092, B:26:0x005b, B:16:0x0035, B:41:0x009b), top: B:46:0x0005, inners: #1, #2 }] */
    /* JADX INFO: renamed from: p */
    public final synchronized void m7151p(int i11) {
        IRecorder$OnRecorderStateChangedListener iRecorder$OnRecorderStateChangedListener;
        IRecorder$OnRecorderStateChangedListener iRecorder$OnRecorderStateChangedListener2;
        HandlerThread handlerThread;
        BaseAudioRecorder baseAudioRecorder;
        if (!this.f14360j && this.f14359i) {
            this.f14351e = i11;
            Log.m7178d("MP4Recorder", "stop:" + this.f14351e);
            this.f14360j = true;
            Context context = this.f14343a;
            if (context == null) {
                iRecorder$OnRecorderStateChangedListener = this.f14345b;
                if (iRecorder$OnRecorderStateChangedListener != null) {
                    iRecorder$OnRecorderStateChangedListener.mo7119a();
                }
                m7153r();
                Log.m7178d("MP4Recorder", "stopAudioRecording");
                baseAudioRecorder = this.f14318B;
                if (baseAudioRecorder != null) {
                    baseAudioRecorder.m7135k();
                    this.f14318B = null;
                }
                m7152q();
                if (this.f14327K != null) {
                    Log.m7175a("MP4Recorder", "unregisterAudioDeviceCallback");
                    this.f14327K.unregisterAudioDeviceCallback(this.f14348c0);
                }
                this.f14359i = false;
                this.f14360j = false;
                iRecorder$OnRecorderStateChangedListener2 = this.f14345b;
                if (iRecorder$OnRecorderStateChangedListener2 != null) {
                    iRecorder$OnRecorderStateChangedListener2.mo7122d(this.f14351e);
                }
                handlerThread = this.f14347c;
                if (handlerThread != null) {
                    this.f14347c.quitSafely();
                }
                Log.m7178d("MP4Recorder", "stop end");
                return;
            }
            try {
                context.unregisterReceiver(this.f14352e0);
            } catch (IllegalArgumentException e2) {
                Log.m7176b("MP4Recorder", e2.toString());
            }
            iRecorder$OnRecorderStateChangedListener = this.f14345b;
            if (iRecorder$OnRecorderStateChangedListener != null) {
                iRecorder$OnRecorderStateChangedListener.mo7119a();
            }
            m7153r();
            try {
                Log.m7178d("MP4Recorder", "stopAudioRecording");
                baseAudioRecorder = this.f14318B;
                if (baseAudioRecorder != null) {
                    baseAudioRecorder.m7135k();
                    this.f14318B = null;
                }
            } catch (Exception e11) {
                Log.m7177c("MP4Recorder", "", e11);
            }
            m7152q();
            if (this.f14327K != null) {
                Log.m7175a("MP4Recorder", "unregisterAudioDeviceCallback");
                this.f14327K.unregisterAudioDeviceCallback(this.f14348c0);
            }
            this.f14359i = false;
            this.f14360j = false;
            iRecorder$OnRecorderStateChangedListener2 = this.f14345b;
            if (iRecorder$OnRecorderStateChangedListener2 != null) {
                iRecorder$OnRecorderStateChangedListener2.mo7122d(this.f14351e);
            }
            handlerThread = this.f14347c;
            if (handlerThread != null && handlerThread.isAlive()) {
                this.f14347c.quitSafely();
            }
            Log.m7178d("MP4Recorder", "stop end");
            return;
            throw th;
        }
        Log.m7176b("MP4Recorder", "stop recording already running. Current error code: " + this.f14351e);
    }

    /* JADX INFO: renamed from: q */
    public final void m7152q() {
        try {
            Log.m7178d("MP4Recorder", "stopMuxing");
            if (this.f14373w != null) {
                if (this.f14321E > 0) {
                    this.f14322F = (System.nanoTime() - this.f14321E) + this.f14322F;
                }
                MediaMuxer mediaMuxer = this.f14373w;
                int i11 = this.f14376z;
                EndOfStreamData endOfStreamData = this.f14325I;
                ByteBuffer byteBuffer = endOfStreamData.f14385a;
                long j11 = this.f14322F;
                MediaCodec.BufferInfo bufferInfo = endOfStreamData.f14386b;
                bufferInfo.presentationTimeUs = (((System.nanoTime() / 1000) - endOfStreamData.f14388d) + endOfStreamData.f14387c) - (j11 / 1000);
                mediaMuxer.writeSampleData(i11, byteBuffer, bufferInfo);
                this.f14373w.release();
            }
        } catch (IllegalStateException e2) {
            Log.m7176b("MP4Recorder", e2.toString());
        } catch (Exception e11) {
            Log.m7177c("MP4Recorder", "", e11);
        }
        this.f14370t = false;
        this.f14373w = null;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0054 A[EXC_TOP_SPLITTER, PHI: r2
      0x0054: PHI (r2v5 android.view.Surface) = (r2v4 android.view.Surface), (r2v12 android.view.Surface) binds: [B:45:0x0074, B:30:0x0052] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX INFO: renamed from: r */
    public final void m7153r() {
        Surface surface;
        try {
            Log.m7178d("MP4Recorder", "stopVirtualDisplay");
            VirtualDisplay virtualDisplay = this.f14363m;
            if (virtualDisplay != null) {
                virtualDisplay.release();
                this.f14363m = null;
            }
            MediaProjection mediaProjection = this.f14362l;
            if (mediaProjection != null) {
                mediaProjection.unregisterCallback(this.f14350d0);
                this.f14362l.stop();
                this.f14362l = null;
            }
        } catch (Exception e2) {
            Log.m7177c("MP4Recorder", "", e2);
        }
        Log.m7178d("MP4Recorder", "stopVideoCodec");
        try {
            try {
                MediaCodec mediaCodec = this.f14375y;
                if (mediaCodec != null) {
                    mediaCodec.stop();
                }
                MediaCodec mediaCodec2 = this.f14375y;
                if (mediaCodec2 != null) {
                    try {
                        mediaCodec2.release();
                    } catch (Exception e11) {
                        Log.m7177c("MP4Recorder", "mVideoCodec.release() failed", e11);
                    }
                    this.f14375y = null;
                }
                surface = this.f14364n;
                if (surface != null) {
                    try {
                        surface.release();
                    } catch (Exception e12) {
                        Log.m7177c("MP4Recorder", "mVideoCodecSurface.release() failed", e12);
                    }
                    this.f14364n = null;
                }
            } catch (Exception e13) {
                Log.m7177c("MP4Recorder", "mVideoCodec.stop() failed", e13);
                MediaCodec mediaCodec3 = this.f14375y;
                if (mediaCodec3 != null) {
                    try {
                        mediaCodec3.release();
                    } catch (Exception e14) {
                        Log.m7177c("MP4Recorder", "mVideoCodec.release() failed", e14);
                    }
                    this.f14375y = null;
                }
                surface = this.f14364n;
                if (surface != null) {
                    surface.release();
                    this.f14364n = null;
                }
            }
            HandlerThread handlerThread = this.f14336T;
            if (handlerThread != null) {
                handlerThread.quitSafely();
                this.f14336T = null;
            }
            Surface surface2 = this.f14338V;
            if (surface2 != null) {
                surface2.release();
                this.f14338V = null;
            }
            synchronized (this.f14340X) {
                try {
                    SurfaceTexture surfaceTexture = this.f14333Q;
                    if (surfaceTexture != null) {
                        surfaceTexture.release();
                        this.f14333Q = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            FullFrameRect fullFrameRect = this.f14332P;
            if (fullFrameRect != null) {
                if (fullFrameRect.f14420b != null) {
                    fullFrameRect.f14420b = null;
                }
                this.f14332P = null;
            }
            WindowSurface windowSurface = this.f14334R;
            if (windowSurface != null) {
                EglCore eglCore = windowSurface.f14417a;
                EGL14.eglDestroySurface(eglCore.f14414a, windowSurface.f14418b);
                windowSurface.f14418b = EGL14.EGL_NO_SURFACE;
                Surface surface3 = windowSurface.f14437c;
                if (surface3 != null) {
                    if (windowSurface.f14438d) {
                        surface3.release();
                    }
                    windowSurface.f14437c = null;
                }
                this.f14334R = null;
            }
            EglCore eglCore2 = this.f14335S;
            if (eglCore2 != null) {
                eglCore2.m7160b();
                this.f14335S = null;
            }
            this.f14342Z = 0L;
        } catch (Throwable th3) {
            MediaCodec mediaCodec4 = this.f14375y;
            if (mediaCodec4 != null) {
                try {
                    mediaCodec4.release();
                } catch (Exception e15) {
                    Log.m7177c("MP4Recorder", "mVideoCodec.release() failed", e15);
                }
                this.f14375y = null;
            }
            Surface surface4 = this.f14364n;
            if (surface4 == null) {
                throw th3;
            }
            try {
                surface4.release();
            } catch (Exception e16) {
                Log.m7177c("MP4Recorder", "mVideoCodecSurface.release() failed", e16);
            }
            this.f14364n = null;
            throw th3;
        }
    }
}
