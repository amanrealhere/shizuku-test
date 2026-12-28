package com.samsung.android.app.smartcapture.screenrecorder.recorder;

import android.content.Context;
import android.graphics.Point;
import android.graphics.RectF;
import android.media.AudioRecord;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.ContextThemeWrapper;
import android.view.Display;
import android.view.WindowManager;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.file.MediaSaveUtil;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import com.samsung.android.app.smartcapture.screenrecorder.recorder.core.IRecorder$OnRecorderStateChangedListener;
import com.samsung.android.app.smartcapture.screenrecorder.recorder.core.MP4Recorder;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;
import com.samsung.android.app.smartcapture.screenrecorder.util.MediaUtil;
import com.samsung.android.app.smartcapture.screenrecorder.util.ScreenRecorderUtils;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardWatchEventKinds;
import java.nio.file.WatchEvent;
import java.nio.file.WatchKey;
import java.nio.file.WatchService;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import p375pj.RunnableC8230a;

/* JADX INFO: loaded from: classes.dex */
public class ScreenRecorder {

    /* JADX INFO: renamed from: a */
    public final Context f14226a;

    /* JADX INFO: renamed from: b */
    public ScreenRecorderListener f14227b;

    /* JADX INFO: renamed from: d */
    public MP4Recorder f14229d;

    /* JADX INFO: renamed from: e */
    public int f14230e;

    /* JADX INFO: renamed from: f */
    public int f14231f;

    /* JADX INFO: renamed from: g */
    public StorageChecker f14232g;

    /* JADX INFO: renamed from: h */
    public FileWatchManager f14233h;

    /* JADX INFO: renamed from: i */
    public FileNameMaker f14234i;

    /* JADX INFO: renamed from: j */
    public boolean f14235j;

    /* JADX INFO: renamed from: k */
    public long f14236k;

    /* JADX INFO: renamed from: c */
    public ScreenRecorderContext f14228c = null;

    /* JADX INFO: renamed from: l */
    public boolean f14237l = false;

    /* JADX INFO: renamed from: m */
    public boolean f14238m = false;

    /* JADX INFO: renamed from: n */
    public boolean f14239n = false;

    /* JADX INFO: renamed from: o */
    public boolean f14240o = false;

    /* JADX INFO: renamed from: p */
    public boolean f14241p = false;

    /* JADX INFO: renamed from: q */
    public boolean f14242q = false;

    /* JADX INFO: renamed from: r */
    public final RectF f14243r = new RectF(0.0f, 0.0f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: s */
    public final IRecorder$OnRecorderStateChangedListener f14244s = new IRecorder$OnRecorderStateChangedListener() { // from class: com.samsung.android.app.smartcapture.screenrecorder.recorder.ScreenRecorder.1
        @Override // com.samsung.android.app.smartcapture.screenrecorder.recorder.core.IRecorder$OnRecorderStateChangedListener
        /* JADX INFO: renamed from: a */
        public final void mo7119a() {
            ScreenRecorder screenRecorder = ScreenRecorder.this;
            if (screenRecorder.f14235j) {
                long jCurrentTimeMillis = System.currentTimeMillis() - screenRecorder.f14236k;
                screenRecorder.f14228c.getClass();
                Log.m7178d("ScreenRecorder", "recordingTime : " + jCurrentTimeMillis);
            }
        }

        @Override // com.samsung.android.app.smartcapture.screenrecorder.recorder.core.IRecorder$OnRecorderStateChangedListener
        /* JADX INFO: renamed from: b */
        public final void mo7120b() {
            Log.m7175a("ScreenRecorder", "onPrepared");
        }

        @Override // com.samsung.android.app.smartcapture.screenrecorder.recorder.core.IRecorder$OnRecorderStateChangedListener
        /* JADX INFO: renamed from: c */
        public final void mo7121c() {
            Log.m7178d("ScreenRecorder", "onMuxerStart");
            ScreenRecorder screenRecorder = ScreenRecorder.this;
            ScreenRecorderListener screenRecorderListener = screenRecorder.f14227b;
            if (screenRecorderListener != null) {
                screenRecorderListener.mo7041b();
            }
            Log.m7178d("ScreenRecorder", "startStorageChecker");
            StorageChecker storageChecker = new StorageChecker(screenRecorder, screenRecorder.f14228c);
            screenRecorder.f14232g = storageChecker;
            storageChecker.f14267d = 7000;
            storageChecker.sendEmptyMessage(1);
            Log.m7175a("ScreenRecorder", "add storage exception handling");
            Log.m7178d("ScreenRecorder", "startFileWatchManager");
            try {
                final FileWatchManager fileWatchManager = new FileWatchManager(screenRecorder, screenRecorder.f14228c);
                screenRecorder.f14233h = fileWatchManager;
                HandlerThread handlerThread = new HandlerThread("WatchFileThread");
                fileWatchManager.f14220c = handlerThread;
                handlerThread.start();
                new Handler(fileWatchManager.f14220c.getLooper()).post(new Runnable() { // from class: com.samsung.android.app.smartcapture.screenrecorder.recorder.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        final FileWatchManager fileWatchManager2 = fileWatchManager;
                        ScreenRecorder screenRecorder2 = fileWatchManager2.f14219b;
                        WatchService watchService = FileWatchManager.f14217e;
                        ScreenRecorderContext screenRecorderContext = fileWatchManager2.f14218a;
                        try {
                            try {
                                Path path = Paths.get(MediaSaveUtil.m6421d(screenRecorderContext.f14247b), new String[0]);
                                WatchKey watchKeyRegister = path.register(watchService, StandardWatchEventKinds.ENTRY_DELETE);
                                WatchKey watchKeyTake = null;
                                while (fileWatchManager2.f14221d) {
                                    try {
                                        watchKeyTake = watchService.take();
                                        Thread.sleep(1000L);
                                        Iterator<WatchEvent<?>> it = watchKeyTake.pollEvents().iterator();
                                        while (it.hasNext()) {
                                            if (it.next().kind().equals(StandardWatchEventKinds.ENTRY_DELETE) && watchKeyTake.watchable().equals(path) && !new File(Paths.get(MediaUtil.m7182b(screenRecorderContext.f14247b, screenRecorderContext.f14250e), new String[0]).toString()).exists()) {
                                                fileWatchManager2.f14221d = false;
                                                break;
                                            }
                                        }
                                        if (!fileWatchManager2.f14221d) {
                                            if (screenRecorder2.m7113d()) {
                                                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.samsung.android.app.smartcapture.screenrecorder.recorder.FileWatchManager.1
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        FileWatchManager.this.f14219b.m7117h(-60005);
                                                    }
                                                });
                                            }
                                            if (watchKeyTake.isValid()) {
                                                watchKeyTake.cancel();
                                            }
                                            if (watchKeyRegister == null || !watchKeyRegister.isValid()) {
                                                break;
                                                break;
                                            } else {
                                                watchKeyRegister.cancel();
                                                break;
                                            }
                                        }
                                        if (!watchKeyTake.reset()) {
                                            Log.m7176b("FileWatchManager", "watchTempFile : watchkey could not be reset");
                                            break;
                                        }
                                    } catch (InterruptedException unused) {
                                        if (watchKeyTake != null && watchKeyTake.isValid()) {
                                            watchKeyTake.cancel();
                                        }
                                        if (watchKeyRegister != null && watchKeyRegister.isValid()) {
                                            watchKeyRegister.cancel();
                                        }
                                    }
                                }
                            } catch (IOException e2) {
                                Log.m7177c("FileWatchManager", "watchFileRunnable()", e2);
                                if (screenRecorder2.m7113d()) {
                                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.samsung.android.app.smartcapture.screenrecorder.recorder.FileWatchManager.1
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            FileWatchManager.this.f14219b.m7117h(-60005);
                                        }
                                    });
                                }
                            } catch (NullPointerException e11) {
                                String str = "Skip watchFileRunnable : " + screenRecorderContext.f14250e.toString();
                                if (str == null) {
                                    str = "null";
                                }
                                android.util.Log.w("[SC_ScreenRecorder]_".concat("FileWatchManager"), str, e11);
                            }
                            fileWatchManager2.m7108a();
                            Log.m7178d("FileWatchManager", "watchFile : end");
                        } catch (Throwable th2) {
                            fileWatchManager2.m7108a();
                            throw th2;
                        }
                    }
                });
            } catch (IOException e2) {
                Log.m7177c("ScreenRecorder", "startFileWatchManager", e2);
            }
            if (screenRecorder.f14241p) {
                return;
            }
            screenRecorder.m7116g();
        }

        @Override // com.samsung.android.app.smartcapture.screenrecorder.recorder.core.IRecorder$OnRecorderStateChangedListener
        /* JADX INFO: renamed from: d */
        public final void mo7122d(int i11) {
            Log.m7178d("ScreenRecorder", "onFinished");
            ScreenRecorder screenRecorder = ScreenRecorder.this;
            ScreenRecorderContext screenRecorderContext = screenRecorder.f14228c;
            if (screenRecorderContext != null && i11 != 0) {
                screenRecorderContext.f14246a = i11;
            }
            Log.m7178d("ScreenRecorder", "stopStorageChecker");
            StorageChecker storageChecker = screenRecorder.f14232g;
            if (storageChecker != null) {
                if (storageChecker.hasMessages(1)) {
                    storageChecker.removeMessages(1);
                }
                storageChecker.f14266c = false;
                screenRecorder.f14232g = null;
                Log.m7175a("ScreenRecorder", "remove storage exception handling");
            }
            Log.m7178d("ScreenRecorder", "stopFileWatchManager");
            FileWatchManager fileWatchManager = screenRecorder.f14233h;
            if (fileWatchManager != null) {
                HandlerThread handlerThread = fileWatchManager.f14220c;
                if (handlerThread != null && handlerThread.isAlive()) {
                    fileWatchManager.f14220c.interrupt();
                }
                screenRecorder.f14233h = null;
            }
            Log.m7178d("ScreenRecorder", "stopFileNameMaker");
            FileNameMaker fileNameMaker = screenRecorder.f14234i;
            if (fileNameMaker != null) {
                Log.m7178d("FileNameMaker", "stop");
                Log.m7178d("FileNameMaker", "mMostRecordedAppName is : " + fileNameMaker.f14211b + " mMostRecordedAppCount is : " + fileNameMaker.f14212c);
                HandlerThread handlerThread2 = fileNameMaker.f14215f;
                if (handlerThread2 != null && handlerThread2.isAlive()) {
                    fileNameMaker.f14215f.interrupt();
                    fileNameMaker.f14215f.quitSafely();
                }
                fileNameMaker.f14214e.shutdown();
            }
            screenRecorder.m7114e();
        }

        @Override // com.samsung.android.app.smartcapture.screenrecorder.recorder.core.IRecorder$OnRecorderStateChangedListener
        /* JADX INFO: renamed from: e */
        public final void mo7123e() {
            Log.m7178d("ScreenRecorder", "onTimerStarted");
            ScreenRecorder screenRecorder = ScreenRecorder.this;
            ScreenRecorderListener screenRecorderListener = screenRecorder.f14227b;
            if (screenRecorderListener != null) {
                screenRecorderListener.mo7042c();
            }
            screenRecorder.f14235j = true;
            screenRecorder.f14236k = System.currentTimeMillis();
        }
    };

    public ScreenRecorder(ContextThemeWrapper contextThemeWrapper) {
        this.f14226a = contextThemeWrapper;
    }

    /* JADX INFO: renamed from: a */
    public final void m7110a() {
        synchronized (this.f14229d) {
            Log.m7178d("ScreenRecorder", "_startRecord");
            this.f14229d.f14345b = this.f14244s;
            m7112c();
            this.f14229d.m7150o();
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m7111b() {
        String string;
        FileNameMaker fileNameMaker = this.f14234i;
        if (fileNameMaker != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Context context = fileNameMaker.f14210a;
            StringBuilder sb2 = new StringBuilder("Screen_Recording_");
            sb2.append(new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date(jCurrentTimeMillis)));
            HashMap map = fileNameMaker.f14213d;
            if (map.isEmpty()) {
                Log.m7178d("FileNameMaker", "AppNames list is empty");
                fileNameMaker.f14211b = DeviceUtils.m6280E(context);
            } else if (map.size() == 1 && fileNameMaker.f14212c <= 1) {
                Log.m7178d("FileNameMaker", "less than 10 seconds");
                String strM6280E = DeviceUtils.m6280E(context);
                if (strM6280E != null && strM6280E.length() > 0) {
                    fileNameMaker.f14211b = strM6280E;
                }
            }
            if (FileNameMaker.f14209h.contains(fileNameMaker.f14211b)) {
                fileNameMaker.f14211b = ScreenRecorderUtils.m7206l() ? "One UI Cover Home" : "One UI Home";
            }
            String str = fileNameMaker.f14211b;
            if (str != null && str.length() > 0) {
                sb2.append("_");
                sb2.append(fileNameMaker.f14211b);
            }
            sb2.append(".mp4");
            string = sb2.toString();
        } else {
            Log.m7178d("ScreenRecorder", "FileNameMaker was not started.");
            string = "";
        }
        Log.m7178d("ScreenRecorder", "getFileName fileName is : " + string);
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0120  */
    /* JADX WARN: Code duplicated, block: B:36:0x0124 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x0126  */
    /* JADX WARN: Code duplicated, block: B:38:0x012c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0138  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final void m7112c() throws Exception {
        boolean z9;
        Throwable th2;
        AudioRecord audioRecord;
        ScreenRecorderContext screenRecorderContext;
        Point point = this.f14228c.f14248c;
        Context context = this.f14226a;
        Log.m7178d("ScreenRecorder", "prepareScreenSize : screenSize.x = " + point.x + ", screenSize.y = " + point.y);
        if (ScreenRecorderUtils.m7206l()) {
            Display.Mode mode = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMode();
            this.f14230e = mode.getPhysicalWidth();
            this.f14231f = mode.getPhysicalHeight();
        } else {
            Point pointM7183c = MediaUtil.m7183c(context, point.x, point.y);
            this.f14230e = pointM7183c.x;
            this.f14231f = pointM7183c.y;
        }
        Log.m7178d("ScreenRecorder", "prepareScreenSize : record width = " + this.f14230e + ", record height = " + this.f14231f);
        MP4Recorder mP4Recorder = this.f14229d;
        ScreenRecorderContext screenRecorderContext2 = this.f14228c;
        mP4Recorder.f14331O = screenRecorderContext2.f14258m;
        mP4Recorder.f14357h = screenRecorderContext2.f14250e;
        int i11 = this.f14230e;
        int i12 = this.f14231f;
        mP4Recorder.f14353f = i11;
        mP4Recorder.f14355g = i12;
        mP4Recorder.f14365o = screenRecorderContext2.f14249d;
        mP4Recorder.f14366p = screenRecorderContext2.f14252g;
        mP4Recorder.f14367q = screenRecorderContext2.f14251f;
        mP4Recorder.f14341Y.set(screenRecorderContext2.f14259n);
        Log.m7178d("ScreenRecorder", "getAvailableAudioOption");
        int iCheckCallingOrSelfPermission = context.checkCallingOrSelfPermission("com.sec.android.permission.IN_APP_SOUND");
        int i13 = 2;
        if (-1 != iCheckCallingOrSelfPermission) {
            z9 = false;
            AudioRecord audioRecord2 = null;
            try {
                try {
                    AudioRecord audioRecord3 = new AudioRecord(SepWrapper.MediaRecorder.m6659a(), 48000, 12, 2, AudioRecord.getMinBufferSize(48000, 12, 2));
                    try {
                        z9 = true;
                        if (audioRecord3.getState() != 1) {
                            Log.m7176b("AudioUtil", "isSystemAudioSupported : state not STATE_INITIALIZED");
                            audioRecord3.release();
                        } else {
                            audioRecord3.release();
                            Log.m7178d("AudioUtil", "isSystemAudioSupported : true");
                        }
                    } catch (Exception e2) {
                        e = e2;
                        audioRecord2 = audioRecord3;
                        Log.m7176b("AudioUtil", "e : " + e);
                        if (audioRecord2 != null) {
                            audioRecord2.release();
                        }
                    } catch (Throwable th3) {
                        th2 = th3;
                        audioRecord = audioRecord3;
                        if (audioRecord == 0) {
                            throw th2;
                        }
                        audioRecord.release();
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    audioRecord = z9;
                }
            } catch (Exception e11) {
                e = e11;
            }
            screenRecorderContext = this.f14228c;
            if (screenRecorderContext.f14253h || !screenRecorderContext.f14254i) {
                if (!screenRecorderContext.f14254i) {
                    i13 = 0;
                } else {
                    if (!z9) {
                        screenRecorderContext.f14246a = -31138;
                        throw new Exception("getAvailableAudioOption : IN_APP_SOUND not supported. stop recording");
                    }
                    Log.m7178d("ScreenRecorder", "getAvailableAudioOption : IN_APP_SOUND supported.");
                }
            } else if (z9) {
                Log.m7178d("ScreenRecorder", "getAvailableAudioOption : ENHANCED_MIC & IN_APP_SOUND supported.");
                i13 = 4;
            } else {
                i13 = 3;
            }
            MP4Recorder mP4Recorder2 = this.f14229d;
            mP4Recorder2.getClass();
            Log.m7175a("MP4Recorder", "setAudioOption:" + i13);
            mP4Recorder2.f14317A = i13;
            MP4Recorder mP4Recorder3 = this.f14229d;
            boolean z11 = this.f14239n;
            mP4Recorder3.getClass();
            Log.m7178d("MP4Recorder", "setCsCallStateEnabled callEnabled:" + z11);
            mP4Recorder3.f14329M = z11;
            MP4Recorder mP4Recorder4 = this.f14229d;
            boolean z12 = this.f14240o;
            mP4Recorder4.getClass();
            Log.m7178d("MP4Recorder", "setPsCallStateEnabled callEnabled:" + z12);
            mP4Recorder4.f14330N = z12;
            MP4Recorder mP4Recorder5 = this.f14229d;
            boolean z13 = this.f14228c.f14257l;
            mP4Recorder5.getClass();
            Log.m7175a("MP4Recorder", "setPlugState isPlugged:" + z13);
            mP4Recorder5.f14361k = z13;
            this.f14229d.f14323G = this.f14241p;
        }
        Log.m7176b("AudioUtil", "missing IN_APP_SOUND permission");
        z9 = false;
        screenRecorderContext = this.f14228c;
        if (screenRecorderContext.f14253h) {
            if (!screenRecorderContext.f14254i) {
                i13 = 0;
            } else {
                if (!z9) {
                    screenRecorderContext.f14246a = -31138;
                    throw new Exception("getAvailableAudioOption : IN_APP_SOUND not supported. stop recording");
                }
                Log.m7178d("ScreenRecorder", "getAvailableAudioOption : IN_APP_SOUND supported.");
            }
        } else if (!screenRecorderContext.f14254i) {
            i13 = 0;
        } else {
            if (!z9) {
                screenRecorderContext.f14246a = -31138;
                throw new Exception("getAvailableAudioOption : IN_APP_SOUND not supported. stop recording");
            }
            Log.m7178d("ScreenRecorder", "getAvailableAudioOption : IN_APP_SOUND supported.");
        }
        MP4Recorder mP4Recorder6 = this.f14229d;
        mP4Recorder6.getClass();
        Log.m7175a("MP4Recorder", "setAudioOption:" + i13);
        mP4Recorder6.f14317A = i13;
        MP4Recorder mP4Recorder7 = this.f14229d;
        boolean z14 = this.f14239n;
        mP4Recorder7.getClass();
        Log.m7178d("MP4Recorder", "setCsCallStateEnabled callEnabled:" + z14);
        mP4Recorder7.f14329M = z14;
        MP4Recorder mP4Recorder8 = this.f14229d;
        boolean z15 = this.f14240o;
        mP4Recorder8.getClass();
        Log.m7178d("MP4Recorder", "setPsCallStateEnabled callEnabled:" + z15);
        mP4Recorder8.f14330N = z15;
        MP4Recorder mP4Recorder9 = this.f14229d;
        boolean z16 = this.f14228c.f14257l;
        mP4Recorder9.getClass();
        Log.m7175a("MP4Recorder", "setPlugState isPlugged:" + z16);
        mP4Recorder9.f14361k = z16;
        this.f14229d.f14323G = this.f14241p;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m7113d() {
        Log.m7178d("ScreenRecorder", "isRecordingNotFinishing, mIsRecording is " + this.f14237l + ", mIsFinishing is " + this.f14238m);
        return this.f14237l && !this.f14238m;
    }

    /* JADX INFO: renamed from: e */
    public final void m7114e() {
        Log.m7175a("ScreenRecorder", "onRecordFinished");
        this.f14237l = false;
        this.f14238m = false;
        ScreenRecorderListener screenRecorderListener = this.f14227b;
        if (screenRecorderListener != null) {
            screenRecorderListener.mo7040a(this.f14228c);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m7115f() {
        ScreenRecorderContext screenRecorderContext = this.f14228c;
        if (screenRecorderContext != null) {
            if (screenRecorderContext.f14246a == 0) {
                screenRecorderContext.f14246a = 1006;
            }
        } else {
            Log.m7176b("ScreenRecorder", "recording context not initialized. create dummy context");
            ScreenRecorderContext screenRecorderContext2 = new ScreenRecorderContext();
            screenRecorderContext2.f14259n = new RectF(0.0f, 0.0f, 1.0f, 1.0f);
            screenRecorderContext2.f14246a = 1006;
            this.f14228c = screenRecorderContext2;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m7116g() {
        Log.m7178d("ScreenRecorder", "startFileNameMaker");
        FileNameMaker fileNameMaker = new FileNameMaker(this.f14226a);
        this.f14234i = fileNameMaker;
        Log.m7178d("FileNameMaker", "start");
        HandlerThread handlerThread = new HandlerThread("TopAppNameCheckThread");
        fileNameMaker.f14215f = handlerThread;
        handlerThread.start();
        new Handler(fileNameMaker.f14215f.getLooper()).post(new RunnableC8230a(fileNameMaker, 0));
    }

    /* JADX INFO: renamed from: h */
    public final synchronized void m7117h(int i11) {
        try {
            if (!m7113d() || this.f14228c == null) {
                Log.m7176b("ScreenRecorder", "_stopRecord ignored not recording: " + i11);
            } else {
                this.f14238m = true;
                Log.m7175a("ScreenRecorder", "stop:" + i11);
                this.f14228c.f14246a = i11;
                m7118i();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m7118i() {
        if (this.f14229d != null) {
            Log.m7175a("ScreenRecorder", "stopScreenRecorder : " + this.f14228c.f14246a);
            this.f14229d.m7151p(this.f14228c.f14246a);
        }
    }
}
