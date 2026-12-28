package com.samsung.android.app.smartcapture.screenrecorder.recorder.core;

import android.media.AudioDeviceInfo;
import android.media.AudioRecord;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Process;
import com.samsung.android.app.smartcapture.baseutil.reflections.ReflectionUtils;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import mh.RunnableC7272e;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseAudioRecorder {

    /* JADX INFO: renamed from: A */
    public HandlerThread f14275A;

    /* JADX INFO: renamed from: B */
    public HandlerThread f14276B;

    /* JADX INFO: renamed from: C */
    public Handler f14277C;

    /* JADX INFO: renamed from: D */
    public Handler f14278D;

    /* JADX INFO: renamed from: a */
    public MediaFormat f14284a;

    /* JADX INFO: renamed from: b */
    public final MP4Recorder f14285b;

    /* JADX INFO: renamed from: c */
    public AudioBuffer[] f14286c;

    /* JADX INFO: renamed from: d */
    public AudioRecord[] f14287d;

    /* JADX INFO: renamed from: e */
    public int f14288e;

    /* JADX INFO: renamed from: f */
    public int f14289f;

    /* JADX INFO: renamed from: g */
    public volatile boolean f14290g;

    /* JADX INFO: renamed from: h */
    public boolean f14291h;

    /* JADX INFO: renamed from: i */
    public long f14292i;

    /* JADX INFO: renamed from: k */
    public boolean f14294k;

    /* JADX INFO: renamed from: n */
    public boolean f14297n;

    /* JADX INFO: renamed from: o */
    public MediaCodec f14298o;

    /* JADX INFO: renamed from: p */
    public MediaMuxer f14299p;

    /* JADX INFO: renamed from: r */
    public ScreenRecorderCircularBuffer f14301r;

    /* JADX INFO: renamed from: t */
    public int f14303t;

    /* JADX INFO: renamed from: u */
    public AudioDeviceInfo f14304u;

    /* JADX INFO: renamed from: j */
    public boolean f14293j = false;

    /* JADX INFO: renamed from: l */
    public volatile int f14295l = 0;

    /* JADX INFO: renamed from: m */
    public volatile int f14296m = 0;

    /* JADX INFO: renamed from: s */
    public final Object f14302s = new Object();

    /* JADX INFO: renamed from: v */
    public int f14305v = 0;

    /* JADX INFO: renamed from: w */
    public int f14306w = 0;

    /* JADX INFO: renamed from: x */
    public long f14307x = 0;

    /* JADX INFO: renamed from: y */
    public int f14308y = 0;

    /* JADX INFO: renamed from: z */
    public final ScheduledExecutorService f14309z = Executors.newSingleThreadScheduledExecutor();

    /* JADX INFO: renamed from: E */
    public long f14279E = 0;

    /* JADX INFO: renamed from: F */
    public long f14280F = 0;

    /* JADX INFO: renamed from: G */
    public final Runnable f14281G = new Runnable() { // from class: com.samsung.android.app.smartcapture.screenrecorder.recorder.core.BaseAudioRecorder.3
        @Override // java.lang.Runnable
        public final void run() {
            BaseAudioRecorder baseAudioRecorder = BaseAudioRecorder.this;
            baseAudioRecorder.f14309z.schedule(baseAudioRecorder.f14282H, 0L, TimeUnit.MILLISECONDS);
        }
    };

    /* JADX INFO: renamed from: H */
    public final Runnable f14282H = new Runnable() { // from class: com.samsung.android.app.smartcapture.screenrecorder.recorder.core.BaseAudioRecorder.4
        /* JADX WARN: Code duplicated, block: B:102:0x01c9 A[EDGE_INSN: B:102:0x01c9->B:76:0x01c9 BREAK  A[LOOP:2: B:73:0x01b4->B:75:0x01ba], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:38:0x00b6 A[Catch: all -> 0x0058, TryCatch #1 {, blocks: (B:17:0x0037, B:23:0x004c, B:32:0x0069, B:33:0x0083, B:35:0x0086, B:68:0x01a6, B:70:0x01ad, B:73:0x01b4, B:75:0x01ba, B:76:0x01c9, B:77:0x01ce, B:79:0x0203, B:80:0x0207, B:28:0x005c, B:36:0x00b2, B:38:0x00b6, B:42:0x00eb, B:45:0x011e, B:47:0x0124, B:57:0x013a, B:61:0x014f, B:62:0x0169, B:60:0x0147, B:64:0x016c, B:66:0x0198), top: B:88:0x0037, inners: #0, #2 }] */
        /* JADX WARN: Code duplicated, block: B:40:0x00e8  */
        /* JADX WARN: Code duplicated, block: B:42:0x00eb A[Catch: all -> 0x0058, TryCatch #1 {, blocks: (B:17:0x0037, B:23:0x004c, B:32:0x0069, B:33:0x0083, B:35:0x0086, B:68:0x01a6, B:70:0x01ad, B:73:0x01b4, B:75:0x01ba, B:76:0x01c9, B:77:0x01ce, B:79:0x0203, B:80:0x0207, B:28:0x005c, B:36:0x00b2, B:38:0x00b6, B:42:0x00eb, B:45:0x011e, B:47:0x0124, B:57:0x013a, B:61:0x014f, B:62:0x0169, B:60:0x0147, B:64:0x016c, B:66:0x0198), top: B:88:0x0037, inners: #0, #2 }] */
        /* JADX WARN: Code duplicated, block: B:44:0x011d  */
        /* JADX WARN: Code duplicated, block: B:75:0x01ba A[Catch: all -> 0x0058, LOOP:2: B:73:0x01b4->B:75:0x01ba, LOOP_END, TryCatch #1 {, blocks: (B:17:0x0037, B:23:0x004c, B:32:0x0069, B:33:0x0083, B:35:0x0086, B:68:0x01a6, B:70:0x01ad, B:73:0x01b4, B:75:0x01ba, B:76:0x01c9, B:77:0x01ce, B:79:0x0203, B:80:0x0207, B:28:0x005c, B:36:0x00b2, B:38:0x00b6, B:42:0x00eb, B:45:0x011e, B:47:0x0124, B:57:0x013a, B:61:0x014f, B:62:0x0169, B:60:0x0147, B:64:0x016c, B:66:0x0198), top: B:88:0x0037, inners: #0, #2 }] */
        /* JADX WARN: Code duplicated, block: B:79:0x0203 A[Catch: all -> 0x0058, TryCatch #1 {, blocks: (B:17:0x0037, B:23:0x004c, B:32:0x0069, B:33:0x0083, B:35:0x0086, B:68:0x01a6, B:70:0x01ad, B:73:0x01b4, B:75:0x01ba, B:76:0x01c9, B:77:0x01ce, B:79:0x0203, B:80:0x0207, B:28:0x005c, B:36:0x00b2, B:38:0x00b6, B:42:0x00eb, B:45:0x011e, B:47:0x0124, B:57:0x013a, B:61:0x014f, B:62:0x0169, B:60:0x0147, B:64:0x016c, B:66:0x0198), top: B:88:0x0037, inners: #0, #2 }] */
        @Override // java.lang.Runnable
        public final void run() {
            BaseAudioRecorder baseAudioRecorder;
            BaseAudioRecorder baseAudioRecorder2;
            int i11;
            BaseAudioRecorder baseAudioRecorder3;
            BaseAudioRecorder baseAudioRecorder4;
            BaseAudioRecorder baseAudioRecorder5;
            if (!BaseAudioRecorder.this.f14290g) {
                BaseAudioRecorder.this.f14309z.shutdown();
                Log.m7178d("BaseAudioRecorder", "isRunning is false");
                return;
            }
            AudioRecord[] audioRecordArr = BaseAudioRecorder.this.f14287d;
            if (audioRecordArr != null) {
                for (AudioRecord audioRecord : audioRecordArr) {
                    if (audioRecord.getState() == 1) {
                    }
                }
                BaseAudioRecorder baseAudioRecorder6 = BaseAudioRecorder.this;
                synchronized (baseAudioRecorder6.f14286c[baseAudioRecorder6.f14296m]) {
                    BaseAudioRecorder baseAudioRecorder7 = BaseAudioRecorder.this;
                    baseAudioRecorder7.f14308y++;
                    if (!baseAudioRecorder7.f14297n) {
                        int i12 = 0;
                        do {
                            if (i12 > 0) {
                                if (i12 >= 6) {
                                    Log.m7178d("BaseAudioRecorder", "skip : " + BaseAudioRecorder.this.f14308y);
                                    return;
                                }
                                try {
                                    BaseAudioRecorder baseAudioRecorder8 = BaseAudioRecorder.this;
                                    baseAudioRecorder8.f14286c[baseAudioRecorder8.f14296m].wait(1L);
                                } catch (InterruptedException e2) {
                                    Log.m7177c("BaseAudioRecorder", "", e2);
                                }
                            }
                            i12++;
                            BaseAudioRecorder baseAudioRecorder9 = BaseAudioRecorder.this;
                            int[] iArr = baseAudioRecorder9.f14286c[baseAudioRecorder9.f14296m].f14273c;
                            BaseAudioRecorder baseAudioRecorder10 = BaseAudioRecorder.this;
                            iArr[0] = baseAudioRecorder10.f14287d[0].read(baseAudioRecorder10.f14286c[baseAudioRecorder10.f14296m].f14271a[0], 0, BaseAudioRecorder.this.f14289f, 1);
                            if (!BaseAudioRecorder.this.f14290g) {
                                break;
                            } else {
                                baseAudioRecorder = BaseAudioRecorder.this;
                            }
                        } while (baseAudioRecorder.f14286c[baseAudioRecorder.f14296m].f14273c[0] == 0);
                        baseAudioRecorder2 = BaseAudioRecorder.this;
                        if (baseAudioRecorder2.f14303t == 4) {
                            i11 = 0;
                            while (true) {
                                baseAudioRecorder3 = BaseAudioRecorder.this;
                                if (i11 < baseAudioRecorder3.f14289f) {
                                    break;
                                    break;
                                } else {
                                    baseAudioRecorder3.f14286c[baseAudioRecorder3.f14296m].f14271a[0][i11] = 0;
                                    i11++;
                                }
                            }
                            baseAudioRecorder3.f14305v++;
                        }
                        BaseAudioRecorder baseAudioRecorder11 = BaseAudioRecorder.this;
                        baseAudioRecorder11.f14286c[baseAudioRecorder11.f14296m].f14272b = System.nanoTime() / 1000;
                        BaseAudioRecorder baseAudioRecorder12 = BaseAudioRecorder.this;
                        baseAudioRecorder12.f14286c[baseAudioRecorder12.f14296m].f14274d = true;
                        BaseAudioRecorder baseAudioRecorder13 = BaseAudioRecorder.this;
                        baseAudioRecorder13.f14286c[baseAudioRecorder13.f14296m].notifyAll();
                        BaseAudioRecorder.this.f14296m++;
                        if (BaseAudioRecorder.this.f14296m == 60) {
                            BaseAudioRecorder.this.f14296m = 0;
                        }
                        return;
                    }
                    int i13 = 0;
                    boolean z9 = false;
                    boolean z11 = false;
                    while (true) {
                        if (i13 > 0) {
                            if (i13 >= 6) {
                                if (!z9 && !z11) {
                                    Log.m7178d("BaseAudioRecorder", "skip : " + BaseAudioRecorder.this.f14308y);
                                    return;
                                }
                                Log.m7178d("BaseAudioRecorder", "get one : " + BaseAudioRecorder.this.f14308y + ",  " + z9 + " " + z11);
                                break;
                            }
                            try {
                                BaseAudioRecorder baseAudioRecorder14 = BaseAudioRecorder.this;
                                baseAudioRecorder14.f14286c[baseAudioRecorder14.f14296m].wait(1L);
                            } catch (InterruptedException e11) {
                                Log.m7177c("BaseAudioRecorder", "", e11);
                            }
                            i13++;
                            if (!z9) {
                                BaseAudioRecorder baseAudioRecorder15 = BaseAudioRecorder.this;
                                int[] iArr2 = baseAudioRecorder15.f14286c[baseAudioRecorder15.f14296m].f14273c;
                                BaseAudioRecorder baseAudioRecorder16 = BaseAudioRecorder.this;
                                iArr2[0] = baseAudioRecorder16.f14287d[0].read(baseAudioRecorder16.f14286c[baseAudioRecorder16.f14296m].f14271a[0], 0, BaseAudioRecorder.this.f14289f, 1);
                                baseAudioRecorder5 = BaseAudioRecorder.this;
                                if (baseAudioRecorder5.f14286c[baseAudioRecorder5.f14296m].f14273c[0] > 0) {
                                    z9 = true;
                                }
                            }
                            if (!z11) {
                                BaseAudioRecorder baseAudioRecorder17 = BaseAudioRecorder.this;
                                int[] iArr3 = baseAudioRecorder17.f14286c[baseAudioRecorder17.f14296m].f14273c;
                                BaseAudioRecorder baseAudioRecorder18 = BaseAudioRecorder.this;
                                iArr3[1] = baseAudioRecorder18.f14287d[1].read(baseAudioRecorder18.f14286c[baseAudioRecorder18.f14296m].f14271a[1], 0, BaseAudioRecorder.this.f14289f, 1);
                                baseAudioRecorder4 = BaseAudioRecorder.this;
                                if (baseAudioRecorder4.f14286c[baseAudioRecorder4.f14296m].f14273c[1] > 0) {
                                    z11 = true;
                                }
                            }
                            if (BaseAudioRecorder.this.f14290g) {
                                break;
                            } else {
                                break;
                            }
                        }
                        i13++;
                        if (!z9) {
                            BaseAudioRecorder baseAudioRecorder19 = BaseAudioRecorder.this;
                            int[] iArr4 = baseAudioRecorder19.f14286c[baseAudioRecorder19.f14296m].f14273c;
                            BaseAudioRecorder baseAudioRecorder110 = BaseAudioRecorder.this;
                            iArr4[0] = baseAudioRecorder110.f14287d[0].read(baseAudioRecorder110.f14286c[baseAudioRecorder110.f14296m].f14271a[0], 0, BaseAudioRecorder.this.f14289f, 1);
                            baseAudioRecorder5 = BaseAudioRecorder.this;
                            if (baseAudioRecorder5.f14286c[baseAudioRecorder5.f14296m].f14273c[0] > 0) {
                                z9 = true;
                            }
                        }
                        if (!z11) {
                            BaseAudioRecorder baseAudioRecorder111 = BaseAudioRecorder.this;
                            int[] iArr5 = baseAudioRecorder111.f14286c[baseAudioRecorder111.f14296m].f14273c;
                            BaseAudioRecorder baseAudioRecorder112 = BaseAudioRecorder.this;
                            iArr5[1] = baseAudioRecorder112.f14287d[1].read(baseAudioRecorder112.f14286c[baseAudioRecorder112.f14296m].f14271a[1], 0, BaseAudioRecorder.this.f14289f, 1);
                            baseAudioRecorder4 = BaseAudioRecorder.this;
                            if (baseAudioRecorder4.f14286c[baseAudioRecorder4.f14296m].f14273c[1] > 0) {
                                z11 = true;
                            }
                        }
                        if (BaseAudioRecorder.this.f14290g || ((BaseAudioRecorder.this.f14285b.f14330N && (z9 || z11)) || (z9 && z11))) {
                            break;
                        }
                    }
                    baseAudioRecorder2 = BaseAudioRecorder.this;
                    if (baseAudioRecorder2.f14303t == 4 && baseAudioRecorder2.f14305v < 70) {
                        i11 = 0;
                        while (true) {
                            baseAudioRecorder3 = BaseAudioRecorder.this;
                            if (i11 < baseAudioRecorder3.f14289f) {
                                break;
                            }
                            baseAudioRecorder3.f14286c[baseAudioRecorder3.f14296m].f14271a[0][i11] = 0;
                            i11++;
                        }
                        baseAudioRecorder3.f14305v++;
                    }
                    BaseAudioRecorder baseAudioRecorder113 = BaseAudioRecorder.this;
                    baseAudioRecorder113.f14286c[baseAudioRecorder113.f14296m].f14272b = System.nanoTime() / 1000;
                    BaseAudioRecorder baseAudioRecorder114 = BaseAudioRecorder.this;
                    baseAudioRecorder114.f14286c[baseAudioRecorder114.f14296m].f14274d = true;
                    BaseAudioRecorder baseAudioRecorder115 = BaseAudioRecorder.this;
                    baseAudioRecorder115.f14286c[baseAudioRecorder115.f14296m].notifyAll();
                    BaseAudioRecorder.this.f14296m++;
                    if (BaseAudioRecorder.this.f14296m == 60) {
                        BaseAudioRecorder.this.f14296m = 0;
                    }
                    return;
                }
            }
            Log.m7176b("BaseAudioRecorder", "AudioRecordThread !isAudioRecordInitialized()");
            BaseAudioRecorder.this.f14309z.shutdown();
        }
    };

    /* JADX INFO: renamed from: I */
    public final MediaCodec.Callback f14283I = new C24255();

    /* JADX INFO: renamed from: q */
    public int f14300q = -1;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.screenrecorder.recorder.core.BaseAudioRecorder$1 */
    class RunnableC24211 implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            Process.setThreadPriority(-19);
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.screenrecorder.recorder.core.BaseAudioRecorder$5 */
    public class C24255 extends MediaCodec.Callback {
        public C24255() {
        }

        @Override // android.media.MediaCodec.Callback
        public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
            Log.m7177c("BaseAudioRecorder", "[audio] stop", codecException);
            if (codecException.getErrorCode() != 1101 || BaseAudioRecorder.this.f14285b == null) {
                return;
            }
            new Handler(Looper.getMainLooper()).post(new RunnableC2434a(this, 0));
        }

        @Override // android.media.MediaCodec.Callback
        public final void onInputBufferAvailable(MediaCodec mediaCodec, int i11) {
            boolean z9;
            int iMax;
            synchronized (BaseAudioRecorder.this.f14285b) {
                try {
                    BaseAudioRecorder.this.f14280F = System.currentTimeMillis();
                    ByteBuffer inputBuffer = mediaCodec.getInputBuffer(i11);
                    AudioRecord[] audioRecordArr = BaseAudioRecorder.this.f14287d;
                    if (audioRecordArr == null) {
                        z9 = false;
                        break;
                    }
                    int length = audioRecordArr.length;
                    int i12 = 0;
                    while (true) {
                        if (i12 >= length) {
                            z9 = true;
                            break;
                        } else {
                            if (audioRecordArr[i12].getState() != 1) {
                                z9 = false;
                                break;
                            }
                            i12++;
                        }
                    }
                    if (z9) {
                        BaseAudioRecorder baseAudioRecorder = BaseAudioRecorder.this;
                        synchronized (baseAudioRecorder.f14286c[baseAudioRecorder.f14295l]) {
                            int i13 = 0;
                            while (true) {
                                BaseAudioRecorder baseAudioRecorder2 = BaseAudioRecorder.this;
                                if (baseAudioRecorder2.f14286c[baseAudioRecorder2.f14295l].f14274d) {
                                    BaseAudioRecorder baseAudioRecorder3 = BaseAudioRecorder.this;
                                    baseAudioRecorder3.f14286c[baseAudioRecorder3.f14295l].f14274d = false;
                                    BaseAudioRecorder baseAudioRecorder4 = BaseAudioRecorder.this;
                                    long j11 = baseAudioRecorder4.f14286c[baseAudioRecorder4.f14295l].f14272b;
                                    BaseAudioRecorder baseAudioRecorder5 = BaseAudioRecorder.this;
                                    long j12 = baseAudioRecorder5.f14279E;
                                    if (j11 >= j12) {
                                        BaseAudioRecorder.m7125a(baseAudioRecorder5, baseAudioRecorder5.f14286c[baseAudioRecorder5.f14295l], inputBuffer);
                                        BaseAudioRecorder baseAudioRecorder6 = BaseAudioRecorder.this;
                                        baseAudioRecorder6.f14279E = j11;
                                        if (baseAudioRecorder6.f14297n) {
                                            int i14 = baseAudioRecorder6.f14286c[baseAudioRecorder6.f14295l].f14273c[0];
                                            BaseAudioRecorder baseAudioRecorder7 = BaseAudioRecorder.this;
                                            iMax = Math.max(i14, baseAudioRecorder7.f14286c[baseAudioRecorder7.f14295l].f14273c[1]);
                                        } else {
                                            iMax = baseAudioRecorder6.f14286c[baseAudioRecorder6.f14295l].f14273c[0];
                                        }
                                        BaseAudioRecorder baseAudioRecorder8 = BaseAudioRecorder.this;
                                        baseAudioRecorder8.f14286c[baseAudioRecorder8.f14295l].notifyAll();
                                        BaseAudioRecorder.this.f14295l++;
                                        if (BaseAudioRecorder.this.f14295l == 60) {
                                            BaseAudioRecorder.this.f14295l = 0;
                                        }
                                        try {
                                            BaseAudioRecorder.this.f14298o.queueInputBuffer(i11, 0, iMax * 2, j11, 2);
                                            break;
                                        } catch (Exception e2) {
                                            Log.m7177c("BaseAudioRecorder", "[AudioInputException]", e2);
                                            break;
                                        }
                                    }
                                    try {
                                        baseAudioRecorder5.f14298o.queueInputBuffer(i11, 0, 0, j12, 2);
                                    } catch (Exception e11) {
                                        Log.m7177c("BaseAudioRecorder", "[AudioInputException 2]", e11);
                                    }
                                    Log.m7180f("BaseAudioRecorder", "[AudioInput] TimeOut!! : Callback was delayed. As a result, a packet will be discarded. " + j11 + " " + BaseAudioRecorder.this.f14279E + " " + BaseAudioRecorder.this.f14296m + " " + BaseAudioRecorder.this.f14295l + " 0");
                                    return;
                                    throw th;
                                }
                                if (i13 == 120) {
                                    try {
                                        BaseAudioRecorder baseAudioRecorder9 = BaseAudioRecorder.this;
                                        baseAudioRecorder9.f14298o.queueInputBuffer(i11, 0, 0, baseAudioRecorder9.f14279E, 2);
                                    } catch (Exception e12) {
                                        Log.m7177c("BaseAudioRecorder", "[AudioInputException 1]", e12);
                                    }
                                    Log.m7180f("BaseAudioRecorder", "[AudioInput] TimeOut!! : Read was delayed for 600ms.");
                                    return;
                                }
                                int i15 = i13 + 1;
                                try {
                                    BaseAudioRecorder baseAudioRecorder10 = BaseAudioRecorder.this;
                                    baseAudioRecorder10.f14286c[baseAudioRecorder10.f14295l].wait(5L);
                                } catch (InterruptedException e13) {
                                    Log.m7176b("BaseAudioRecorder", e13.getMessage());
                                }
                                i13 = i15;
                            }
                        }
                    }
                } catch (IllegalStateException unused) {
                } catch (Exception e14) {
                    Log.m7177c("BaseAudioRecorder", "", e14);
                }
            }
        }

        @Override // android.media.MediaCodec.Callback
        public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i11, MediaCodec.BufferInfo bufferInfo) {
            ByteBuffer outputBuffer;
            if (BaseAudioRecorder.this.f14291h) {
                try {
                    mediaCodec.releaseOutputBuffer(i11, false);
                    return;
                } catch (Exception e2) {
                    Log.m7177c("BaseAudioRecorder", "[AudioOutput]:exception", e2);
                    return;
                }
            }
            try {
                outputBuffer = mediaCodec.getOutputBuffer(i11);
            } catch (IllegalStateException unused) {
                return;
            } catch (Exception e11) {
                Log.m7177c("BaseAudioRecorder", "", e11);
                outputBuffer = null;
            }
            if ((bufferInfo.flags & 2) != 0) {
                bufferInfo.size = 0;
            }
            if (bufferInfo.size == 0) {
                try {
                    mediaCodec.releaseOutputBuffer(i11, false);
                } catch (Exception e12) {
                    Log.m7177c("BaseAudioRecorder", "", e12);
                }
            } else {
                if (!BaseAudioRecorder.this.f14285b.f14370t) {
                    try {
                        mediaCodec.releaseOutputBuffer(i11, false);
                        return;
                    } catch (Exception e13) {
                        Log.m7177c("BaseAudioRecorder", "", e13);
                        return;
                    }
                }
                BaseAudioRecorder baseAudioRecorder = BaseAudioRecorder.this;
                MediaCodec mediaCodec2 = baseAudioRecorder.f14298o;
                int i12 = baseAudioRecorder.f14300q;
                if (baseAudioRecorder.f14290g) {
                    long j11 = (((long) baseAudioRecorder.f14306w) * 1000) + (bufferInfo.presentationTimeUs - (baseAudioRecorder.f14292i / 1000));
                    bufferInfo.presentationTimeUs = j11;
                    if (j11 <= baseAudioRecorder.f14307x) {
                        try {
                            mediaCodec2.releaseOutputBuffer(i11, false);
                        } catch (Exception e14) {
                            Log.m7177c("BaseAudioRecorder", "", e14);
                        }
                    } else {
                        baseAudioRecorder.f14307x = j11;
                        try {
                            synchronized (baseAudioRecorder.f14302s) {
                                try {
                                    baseAudioRecorder.f14301r.m7157d(outputBuffer, bufferInfo);
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            try {
                                mediaCodec2.releaseOutputBuffer(i11, false);
                            } catch (Exception e15) {
                                Log.m7177c("BaseAudioRecorder", "", e15);
                            }
                            baseAudioRecorder.f14277C.post(baseAudioRecorder.new WriteSampleDataRunnable(i12, bufferInfo));
                        } catch (Exception e16) {
                            Log.m7177c("BaseAudioRecorder", "", e16);
                        }
                    }
                }
            }
            if ((bufferInfo.flags & 4) != 0) {
                Log.m7178d("BaseAudioRecorder", "BUFFER_FLAG_END_OF_STREAM");
            }
        }

        @Override // android.media.MediaCodec.Callback
        public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
            Log.m7178d("BaseAudioRecorder", "[audio] onOutputFormatChanged");
            try {
                BaseAudioRecorder baseAudioRecorder = BaseAudioRecorder.this;
                if (baseAudioRecorder.f14299p == null || baseAudioRecorder.f14285b.f14370t) {
                    return;
                }
                BaseAudioRecorder baseAudioRecorder2 = BaseAudioRecorder.this;
                baseAudioRecorder2.f14300q = baseAudioRecorder2.f14299p.addTrack(mediaFormat);
                MP4Recorder mP4Recorder = BaseAudioRecorder.this.f14285b;
                mP4Recorder.f14369s = true;
                Log.m7178d("MP4Recorder", "audio track ready to mux");
                mP4Recorder.m7139d();
            } catch (Exception e2) {
                Log.m7177c("BaseAudioRecorder", "", e2);
            }
        }
    }

    public class WriteSampleDataRunnable implements Runnable {

        /* JADX INFO: renamed from: a */
        public final int f14314a;

        /* JADX INFO: renamed from: b */
        public final MediaCodec.BufferInfo f14315b;

        public WriteSampleDataRunnable(int i11, MediaCodec.BufferInfo bufferInfo) {
            this.f14314a = i11;
            this.f14315b = bufferInfo;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Process.setThreadPriority(-19);
            try {
                synchronized (BaseAudioRecorder.this.f14302s) {
                    try {
                        BaseAudioRecorder baseAudioRecorder = BaseAudioRecorder.this;
                        if (baseAudioRecorder.f14301r != null) {
                            if (baseAudioRecorder.f14299p != null && baseAudioRecorder.f14285b.f14370t) {
                                BaseAudioRecorder baseAudioRecorder2 = BaseAudioRecorder.this;
                                baseAudioRecorder2.f14299p.writeSampleData(this.f14314a, baseAudioRecorder2.f14301r.m7155b(this.f14315b), this.f14315b);
                            }
                            ScreenRecorderCircularBuffer screenRecorderCircularBuffer = BaseAudioRecorder.this.f14301r;
                            if (screenRecorderCircularBuffer.m7156c()) {
                                throw new RuntimeException("Can't removeTail() in empty buffer");
                            }
                            screenRecorderCircularBuffer.f14402k = (screenRecorderCircularBuffer.f14402k + 1) % screenRecorderCircularBuffer.f14400i;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (IllegalStateException e2) {
                Log.m7176b("BaseAudioRecorder", e2.getMessage());
            } catch (Exception e11) {
                Log.m7177c("BaseAudioRecorder", "", e11);
            }
        }
    }

    public BaseAudioRecorder(MP4Recorder mP4Recorder) {
        this.f14285b = mP4Recorder;
    }

    /* JADX INFO: renamed from: a */
    public static void m7125a(BaseAudioRecorder baseAudioRecorder, AudioBuffer audioBuffer, ByteBuffer byteBuffer) {
        if (baseAudioRecorder.f14297n) {
            baseAudioRecorder.mo7131g(audioBuffer, byteBuffer);
            return;
        }
        int i11 = audioBuffer.f14273c[0];
        boolean z9 = i11 <= 0;
        if (i11 < 0) {
            Log.m7176b("BaseAudioRecorder", "error occurred but muted automatically. " + i11);
        }
        int iMin = Math.min(baseAudioRecorder.f14289f, byteBuffer.capacity() / 2);
        long jCurrentTimeMillis = System.currentTimeMillis() - baseAudioRecorder.f14280F;
        if (jCurrentTimeMillis > 900) {
            Log.m7175a("BaseAudioRecorder", "putShortArrToByteBuffer : Takes long time from get to put. takeTime : " + jCurrentTimeMillis);
        }
        for (int i12 = 0; i12 < iMin; i12++) {
            byteBuffer.putShort(z9 ? (short) 0 : audioBuffer.f14271a[0][i12]);
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo7126b();

    /* JADX INFO: renamed from: c */
    public abstract void mo7127c();

    /* JADX INFO: renamed from: d */
    public final void m7128d(MediaFormat mediaFormat) {
        try {
            this.f14284a = mediaFormat;
            this.f14298o = MediaCodec.createEncoderByType("audio/mp4a-latm");
            HandlerThread handlerThread = new HandlerThread("ScreenRecorder RecordingAudioThread");
            this.f14275A = handlerThread;
            handlerThread.start();
            Handler handler = new Handler(this.f14275A.getLooper());
            this.f14277C = handler;
            handler.post(new RunnableC24211());
            this.f14279E = System.nanoTime() / 1000;
            this.f14298o.setCallback(this.f14283I, this.f14277C);
            this.f14301r = new ScreenRecorderCircularBuffer(mediaFormat);
        } catch (IOException e2) {
            Log.m7176b("BaseAudioRecorder", e2.getMessage());
        }
    }

    /* JADX INFO: renamed from: e */
    public abstract void mo7129e();

    /* JADX INFO: renamed from: f */
    public final void m7130f(int i11, int i12, boolean z9) {
        try {
            this.f14288e = i11;
            this.f14297n = z9;
            if (z9) {
                this.f14287d = new AudioRecord[2];
            } else {
                this.f14287d = new AudioRecord[1];
            }
            mo7126b();
        } catch (IllegalArgumentException unused) {
            Log.m7176b("BaseAudioRecorder", "bufferSizeInBytes too small try again");
            AudioRecord[] audioRecordArr = this.f14287d;
            if (audioRecordArr != null) {
                for (AudioRecord audioRecord : audioRecordArr) {
                    try {
                        audioRecord.release();
                    } catch (Exception e2) {
                        Log.m7177c("BaseAudioRecorder", "", e2);
                    }
                }
            }
            this.f14288e = i12;
            mo7126b();
        }
    }

    /* JADX INFO: renamed from: g */
    public void mo7131g(AudioBuffer audioBuffer, ByteBuffer byteBuffer) {
    }

    /* JADX INFO: renamed from: h */
    public final void m7132h(Bundle bundle, String str) {
        MediaCodec mediaCodec = this.f14298o;
        if (mediaCodec != null) {
            try {
                mediaCodec.setParameters(bundle);
            } catch (MediaCodec.CodecException e2) {
                Log.m7177c("BaseAudioRecorder", str.concat(": setParameters failed"), e2);
                if (e2.getErrorCode() != 1101 || this.f14285b == null) {
                    return;
                }
                new Handler(Looper.getMainLooper()).post(new RunnableC7272e(15, this));
            } catch (IllegalStateException e11) {
                Log.m7177c("BaseAudioRecorder", str.concat(": setParameters failed"), e11);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public abstract void mo7133i();

    /* JADX INFO: renamed from: j */
    public final void m7134j() {
        this.f14290g = true;
        this.f14308y = 0;
        HandlerThread handlerThread = new HandlerThread("ScreenRecorder AudioReadThread");
        this.f14276B = handlerThread;
        handlerThread.start();
        this.f14278D = new Handler(this.f14276B.getLooper());
        try {
            this.f14294k = ((Boolean) ReflectionUtils.m6593b(null, "android.media.AudioSystem", "isMicrophoneMuted", new Object[0])).booleanValue();
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e2) {
            Log.m7177c("BaseAudioRecorder", "startRecordThread() Exception occurred: ", e2);
        }
        this.f14278D.post(new Runnable() { // from class: com.samsung.android.app.smartcapture.screenrecorder.recorder.core.BaseAudioRecorder.2
            @Override // java.lang.Runnable
            public final void run() {
                Process.setThreadPriority(-19);
                BaseAudioRecorder baseAudioRecorder = BaseAudioRecorder.this;
                baseAudioRecorder.f14309z.scheduleAtFixedRate(baseAudioRecorder.f14281G, 0L, 10L, TimeUnit.MILLISECONDS);
            }
        });
    }

    /* JADX INFO: renamed from: k */
    public final void m7135k() {
        this.f14290g = false;
        this.f14298o.stop();
        this.f14298o.release();
        AudioRecord[] audioRecordArr = this.f14287d;
        if (audioRecordArr != null) {
            for (AudioRecord audioRecord : audioRecordArr) {
                audioRecord.stop();
                audioRecord.release();
            }
        }
        HandlerThread handlerThread = this.f14275A;
        if (handlerThread != null && handlerThread.isAlive()) {
            this.f14275A.quitSafely();
        }
        HandlerThread handlerThread2 = this.f14276B;
        if (handlerThread2 == null || !handlerThread2.isAlive()) {
            return;
        }
        this.f14276B.quitSafely();
    }
}
