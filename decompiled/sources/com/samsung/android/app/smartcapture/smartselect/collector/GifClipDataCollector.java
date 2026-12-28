package com.samsung.android.app.smartcapture.smartselect.collector;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Environment;
import android.os.PowerManager;
import android.provider.Settings;
import android.view.Display;
import android.view.WindowManager;
import com.quramsoft.agifEncoder.QuramAGIFEncoder;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.view.CaptureUtils;
import fj.RunnableC4750h;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
public class GifClipDataCollector extends ClipDataCollector {

    /* JADX INFO: renamed from: v */
    public static PowerManager f15787v;

    /* JADX INFO: renamed from: w */
    public static PowerManager.WakeLock f15788w;

    /* JADX INFO: renamed from: a */
    public final Context f15789a;

    /* JADX INFO: renamed from: c */
    public final Rect f15791c;

    /* JADX INFO: renamed from: d */
    public final ClipDataCollectListener f15792d;

    /* JADX INFO: renamed from: e */
    public final QuramAGIFEncoder f15793e;

    /* JADX INFO: renamed from: f */
    public Thread f15794f;

    /* JADX INFO: renamed from: g */
    public final List f15795g;

    /* JADX INFO: renamed from: i */
    public String f15797i;

    /* JADX INFO: renamed from: j */
    public int f15798j;

    /* JADX INFO: renamed from: k */
    public int f15799k;

    /* JADX INFO: renamed from: l */
    public int f15800l;

    /* JADX INFO: renamed from: m */
    public int f15801m;

    /* JADX INFO: renamed from: n */
    public int f15802n;

    /* JADX INFO: renamed from: o */
    public int f15803o;

    /* JADX INFO: renamed from: p */
    public int f15804p;

    /* JADX INFO: renamed from: q */
    public final int f15805q;

    /* JADX INFO: renamed from: r */
    public final String f15806r;

    /* JADX INFO: renamed from: b */
    public long f15790b = 0;

    /* JADX INFO: renamed from: h */
    public boolean f15796h = false;

    /* JADX INFO: renamed from: s */
    public boolean f15807s = false;

    /* JADX INFO: renamed from: t */
    public int f15808t = 0;

    /* JADX INFO: renamed from: u */
    public final Runnable f15809u = new Runnable() { // from class: com.samsung.android.app.smartcapture.smartselect.collector.GifClipDataCollector.1
        @Override // java.lang.Runnable
        public final void run() {
            Bitmap bitmap;
            long jCurrentTimeMillis = System.currentTimeMillis();
            GifClipDataCollector gifClipDataCollector = GifClipDataCollector.this;
            gifClipDataCollector.f15790b = jCurrentTimeMillis;
            while (true) {
                if (!gifClipDataCollector.f15796h && gifClipDataCollector.f15795g.isEmpty()) {
                    break;
                }
                try {
                    Thread.sleep(10L);
                    if (!gifClipDataCollector.f15795g.isEmpty()) {
                        try {
                            bitmap = (Bitmap) gifClipDataCollector.f15795g.remove(0);
                        } catch (IndexOutOfBoundsException e2) {
                            Log.m6502b("GifClipDataCollector", e2.toString());
                            bitmap = null;
                        }
                        if (bitmap != null) {
                            try {
                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                int i11 = (int) (jCurrentTimeMillis2 - gifClipDataCollector.f15790b);
                                gifClipDataCollector.f15790b = jCurrentTimeMillis2;
                                gifClipDataCollector.f15793e.setDelay(i11);
                                gifClipDataCollector.f15793e.setDispose(0);
                                gifClipDataCollector.f15793e.setPosition(0, 0);
                                if (!gifClipDataCollector.f15793e.addFrameTP(bitmap)) {
                                    Log.m6502b("GifClipDataCollector", "QuramAGIFEncoder addFrame error");
                                }
                            } catch (ArrayIndexOutOfBoundsException e11) {
                                Log.m6502b("GifClipDataCollector", e11.toString());
                            }
                            bitmap.recycle();
                        }
                        Log.m6501a("GifClipDataCollector", "addFrameTP, remain Frame(" + gifClipDataCollector.f15795g.size() + ")");
                    }
                } catch (InterruptedException e12) {
                    Log.m6502b("GifClipDataCollector", "encode thread, Exception occurred : " + e12.toString());
                    return;
                }
            }
            if (!gifClipDataCollector.f15793e.finish()) {
                Log.m6502b("GifClipDataCollector", "QuramAGIFEncoder finish error");
            }
            Log.m6501a("GifClipDataCollector", "Encoding finished");
        }
    };

    public GifClipDataCollector(Context context, Rect rect, ClipDataCollectListener clipDataCollectListener) {
        String absolutePath = null;
        this.f15793e = null;
        this.f15789a = context;
        this.f15791c = rect;
        this.f15792d = clipDataCollectListener;
        Log.m6501a("GifClipDataCollector", "initQuramEncoder");
        QuramAGIFEncoder quramAGIFEncoder = new QuramAGIFEncoder();
        this.f15793e = quramAGIFEncoder;
        quramAGIFEncoder.setRepeat(0);
        this.f15793e.setTransparent(0);
        this.f15793e.setWriteFunc(2);
        this.f15793e.setDither(1);
        this.f15793e.setMaxTaskTP(3);
        this.f15805q = Settings.System.getInt(context.getContentResolver(), "screen_off_timeout", 15000);
        this.f15795g = Collections.synchronizedList(new ArrayList());
        StringBuilder sb2 = new StringBuilder();
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            Log.m6502b("FileUtils", "Cache directory is unavailable (context.cacheDir is null). Cannot create cache folder '.GifFolder'.");
        } else {
            File file = new File(cacheDir.getAbsolutePath() + File.separator + Environment.DIRECTORY_PICTURES, ".GifFolder");
            FileUtils.m6406h(file);
            if (!file.exists() && !file.mkdirs()) {
                Log.m6502b("FileUtils", "Failed to create folder");
            }
            absolutePath = file.getAbsolutePath();
        }
        this.f15806r = AbstractC0073a.m167s(sb2, absolutePath, "/gif_image.jpg");
        f15787v = (PowerManager) context.getSystemService("power");
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.collector.ClipDataCollector
    /* JADX INFO: renamed from: a */
    public final void mo7641a() {
        m7644d(Boolean.TRUE);
        FileUtils.m6404f(this.f15797i);
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.collector.ClipDataCollector
    /* JADX INFO: renamed from: b */
    public final void mo7642b(ClipDataCollectorParams clipDataCollectorParams) {
        StringBuilder sb2 = new StringBuilder("start() rect :");
        sb2.append(clipDataCollectorParams.f15771a);
        sb2.append("  file :");
        String str = clipDataCollectorParams.f15772b;
        sb2.append(str);
        sb2.append(" scaleRae : ");
        int i11 = clipDataCollectorParams.f15773c;
        sb2.append(i11);
        Log.m6501a("GifClipDataCollector", sb2.toString());
        this.f15797i = str;
        this.f15798j = i11;
        this.f15795g.clear();
        Rect rect = this.f15791c;
        if (rect.width() <= 640 && rect.height() <= 640) {
            this.f15799k = rect.width();
            this.f15800l = rect.height();
        } else if (rect.width() > rect.height()) {
            this.f15799k = 640;
            this.f15800l = (rect.height() * 640) / rect.width();
        } else {
            this.f15800l = 640;
            this.f15799k = (rect.width() * 640) / rect.height();
        }
        int i12 = this.f15798j;
        Context context = this.f15789a;
        if (i12 == context.getResources().getInteger(R.integer.gif_down_scale_low_rate)) {
            this.f15799k /= 2;
            this.f15800l /= 2;
        }
        int i13 = this.f15799k;
        int i14 = this.f15800l;
        QuramAGIFEncoder quramAGIFEncoder = this.f15793e;
        quramAGIFEncoder.setGlobalSize(i13, i14);
        quramAGIFEncoder.setSize(this.f15799k, this.f15800l);
        if (!quramAGIFEncoder.start(this.f15797i)) {
            Log.m6502b("GifClipDataCollector", "QuramAGIFEncoder start error");
        }
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Rect rectM6336r = DeviceUtils.m6336r(context);
        this.f15801m = rectM6336r.width();
        this.f15802n = rectM6336r.height();
        this.f15803o = defaultDisplay.getRotation();
        this.f15804p = defaultDisplay.getDisplayId();
        Log.m6501a("GifClipDataCollector", "width : " + this.f15799k + ", height : " + this.f15800l + " screenWidth : " + this.f15801m + ", screenHeight : " + this.f15802n);
        StringBuilder sb3 = new StringBuilder("currentRotation : ");
        sb3.append(this.f15803o);
        Log.m6501a("GifClipDataCollector", sb3.toString());
        boolean z9 = Rune.f13075n && DeviceUtils.m6295T(context);
        this.f15807s = z9;
        if (z9) {
            Log.m6504d("GifClipDataCollector", "Edge Device and Edge is Activated");
            this.f15808t = DeviceUtils.m6324l(context);
            DeviceUtils.m6347w0(context, 100);
            try {
                Thread.sleep(100L);
            } catch (InterruptedException unused) {
                Log.m6502b("GifClipDataCollector", "InterruptedException occurred");
            }
        }
        Thread thread = new Thread(new RunnableC4750h(12, this));
        this.f15794f = thread;
        thread.start();
        this.f15796h = true;
        new Thread(this.f15809u).start();
        PowerManager powerManager = f15787v;
        if (powerManager != null) {
            PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(805306394, "GifClipDataCollector");
            f15788w = wakeLockNewWakeLock;
            if (wakeLockNewWakeLock != null) {
                wakeLockNewWakeLock.setReferenceCounted(true);
                f15788w.acquire(this.f15805q);
            }
        }
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.collector.ClipDataCollector
    /* JADX INFO: renamed from: c */
    public final void mo7643c() {
        m7644d(Boolean.FALSE);
        ClipDataCollectListener clipDataCollectListener = this.f15792d;
        if (clipDataCollectListener != null) {
            clipDataCollectListener.mo7640a(null, null, this.f15797i, this.f15806r);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m7644d(Boolean bool) {
        Thread thread = this.f15794f;
        if (thread != null) {
            thread.interrupt();
        }
        boolean z9 = this.f15807s;
        Context context = this.f15789a;
        if (z9) {
            Log.m6504d("GifClipDataCollector", "Reset edge to previous value : " + this.f15808t);
            DeviceUtils.m6347w0(context, this.f15808t);
        }
        this.f15796h = false;
        PowerManager.WakeLock wakeLock = f15788w;
        if (wakeLock != null) {
            wakeLock.release();
            f15788w = null;
        }
        if (bool.booleanValue()) {
            return;
        }
        Point pointM6332p = DeviceUtils.m6332p(context, null);
        Bitmap bitmapM6719d = CaptureUtils.m6719d(context, new Rect(0, 0, pointM6332p.x, pointM6332p.y));
        Log.m6501a("GifClipDataCollector", "saveFile : " + this.f15806r);
        ImageUtils.m6471h(bitmapM6719d, this.f15806r, Bitmap.CompressFormat.JPEG);
    }
}
