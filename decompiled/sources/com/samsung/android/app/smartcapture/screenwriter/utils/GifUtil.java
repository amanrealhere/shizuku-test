package com.samsung.android.app.smartcapture.screenwriter.utils;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import com.quramsoft.agifEncoder.QuramAGIFEncoder;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import java.io.IOException;
import java.io.RandomAccessFile;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p578y9.AbstractC12417gd;
import pl.droidsonroids.gif.C8236c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenwriter/utils/GifUtil;", "", "<init>", "()V", "screenwriter_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class GifUtil {

    /* JADX INFO: renamed from: a */
    public static final GifUtil f15649a = new GifUtil();

    /* JADX INFO: renamed from: b */
    public static final String f15650b = "GifUtil";

    /* JADX INFO: renamed from: c */
    public static int f15651c = 100;

    private GifUtil() {
    }

    /* JADX INFO: renamed from: a */
    public static boolean m7584a(C8236c c8236c, String str, Bitmap bitmap) {
        Point point = new Point(c8236c.f34769i2, c8236c.f34770j2);
        int iM17347b = c8236c.m17347b();
        QuramAGIFEncoder quramAGIFEncoder = new QuramAGIFEncoder();
        quramAGIFEncoder.setDelay(100);
        quramAGIFEncoder.setDispose(0);
        quramAGIFEncoder.setPosition(0, 0);
        quramAGIFEncoder.setRepeat(0);
        quramAGIFEncoder.setGlobalSize(point.x, point.y);
        quramAGIFEncoder.setSize(point.x, point.y);
        quramAGIFEncoder.setTransparent(-1);
        quramAGIFEncoder.setWriteFunc(2);
        quramAGIFEncoder.setDither(1);
        if (iM17347b > 3) {
            quramAGIFEncoder.setMaxTaskTP(3);
        }
        boolean zStart = quramAGIFEncoder.start(str);
        String str2 = f15650b;
        if (!zStart) {
            Log.m6502b(str2, "start error");
            return false;
        }
        Bitmap drawingBmp = Bitmap.createScaledBitmap(bitmap, point.x, point.y, true);
        for (int i11 = 0; i11 < iM17347b; i11++) {
            Bitmap bitmapM17349d = c8236c.m17349d(i11);
            f15651c = c8236c.m17346a(i11);
            AbstractC6405j.m14278f(drawingBmp, "drawingBmp");
            int width = bitmapM17349d.getWidth();
            int height = bitmapM17349d.getHeight();
            Bitmap.Config config = bitmapM17349d.getConfig();
            AbstractC6405j.m14275c(config);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, config);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            canvas.drawBitmap(bitmapM17349d, new Matrix(), null);
            canvas.drawBitmap(drawingBmp, 0.0f, 0.0f, (Paint) null);
            if (!quramAGIFEncoder.addFrameTP(bitmapCreateBitmap)) {
                Log.m6502b(str2, "addFrame error");
            }
            quramAGIFEncoder.setDelay(f15651c);
            quramAGIFEncoder.setDispose(0);
            quramAGIFEncoder.setPosition(0, 0);
        }
        drawingBmp.recycle();
        if (!quramAGIFEncoder.finish()) {
            Log.m6502b(str2, "finish error");
        }
        Log.m6501a(str2, "Encoding finished");
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m7585b(Bitmap drawingBmp, String str, String str2) {
        AbstractC6405j.m14278f(drawingBmp, "drawingBmp");
        String str3 = f15650b;
        Log.m6501a(str3, "Encoding start");
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
            try {
                C8236c c8236c = new C8236c(randomAccessFile.getFD());
                try {
                    f15649a.getClass();
                    boolean zM7584a = m7584a(c8236c, str2, drawingBmp);
                    c8236c.m17348c();
                    randomAccessFile.close();
                    return zM7584a;
                } catch (Throwable th2) {
                    c8236c.m17348c();
                    throw th2;
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    AbstractC12417gd.m21935a(randomAccessFile, th3);
                    throw th4;
                }
            }
        } catch (IOException e2) {
            Log.m6502b(str3, e2.getMessage());
            return false;
        }
    }
}
