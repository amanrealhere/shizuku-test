package com.samsung.android.app.smartcapture.baseutil.scrollcapture.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.view.CaptureUtils;
import com.samsung.android.app.smartcapture.baseutil.view.StatusBarUtils;
import com.samsung.android.app.smartcapture.screenshot.scroll.ScrollCaptureManager$estimateScrollArea$1;
import com.samsung.android.sdk.bixby2.Constants;
import com.samsung.android.sdk.scs.base.StatusCodes;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class ScrollCaptureUtils {

    /* JADX INFO: renamed from: a */
    public static final ArrayList f13371a = new ArrayList(Arrays.asList(Constants.BIXBY_AGENT_PKG_NAME, "com.facebook.orca", "com.samsung.android.smartsuggestions"));

    /* JADX INFO: renamed from: b */
    public static final ArrayList f13372b = new ArrayList(List.of("com.naver.map.core.webview.nestedscrollwebview.AndroidNestedScrollWebView"));

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.baseutil.scrollcapture.util.ScrollCaptureUtils$1 */
    class ViewTreeObserverOnDrawListenerC23521 implements ViewTreeObserver.OnDrawListener {

        /* JADX INFO: renamed from: a */
        public boolean f13373a = false;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ViewTreeObserver f13374b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ long f13375c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ScrollCaptureManager$estimateScrollArea$1 f13376d;

        public ViewTreeObserverOnDrawListenerC23521(ViewTreeObserver viewTreeObserver, long j11, ScrollCaptureManager$estimateScrollArea$1 scrollCaptureManager$estimateScrollArea$1) {
            this.f13374b = viewTreeObserver;
            this.f13375c = j11;
            this.f13376d = scrollCaptureManager$estimateScrollArea$1;
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public final void onDraw() {
            if (this.f13374b.isAlive()) {
                Log.m6501a("ScrollCaptureUtils", "runAfterScreenUpdate : onDraw() elapsed = " + (System.currentTimeMillis() - this.f13375c));
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.samsung.android.app.smartcapture.baseutil.scrollcapture.util.ScrollCaptureUtils.1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        ViewTreeObserverOnDrawListenerC23521 viewTreeObserverOnDrawListenerC23521 = ViewTreeObserverOnDrawListenerC23521.this;
                        Log.m6501a("ScrollCaptureUtils", "runAfterScreenUpdate : Wait elapsed = " + (jCurrentTimeMillis - viewTreeObserverOnDrawListenerC23521.f13375c));
                        viewTreeObserverOnDrawListenerC23521.f13374b.removeOnDrawListener(this);
                        if (viewTreeObserverOnDrawListenerC23521.f13373a) {
                            return;
                        }
                        viewTreeObserverOnDrawListenerC23521.f13373a = true;
                        viewTreeObserverOnDrawListenerC23521.f13376d.run();
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static Bitmap m6616a(Context context, float f11, boolean z9, String str) {
        boolean zContains = f13371a.contains(str);
        int i11 = StatusCodes.ERROR;
        if (!zContains && (DeviceUtils.m6315g0(context) || !z9 || !StatusBarUtils.m6749b())) {
            i11 = 1;
        }
        return CaptureUtils.m6724i("ScrollCaptureUtils", context, f11, i11, true);
    }

    /* JADX INFO: renamed from: b */
    public static String m6617b(String str, String str2) {
        String str3 = File.separator;
        if (str.endsWith(str3)) {
            Log.m6502b("ScrollCaptureUtils", "changeExtensionName : filename is not present : ".concat(str));
            return null;
        }
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf == -1) {
            return str + '.' + str2;
        }
        if (str.substring(iLastIndexOf + 1).contains(str3)) {
            return str + '.' + str2;
        }
        return str.substring(0, iLastIndexOf) + '.' + str2;
    }

    /* JADX INFO: renamed from: c */
    public static Rect m6618c(ImageView imageView) {
        Rect rect = new Rect();
        Point point = new Point();
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i11 = iArr[0];
        point.x = i11;
        int i12 = iArr[1];
        point.y = i12;
        rect.left = i11;
        rect.top = i12;
        rect.right = imageView.getWidth() + i11;
        rect.bottom = imageView.getHeight() + rect.top;
        return rect;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m6619d() {
        File file = new File(Environment.getExternalStorageDirectory() + "/scrollTest.txt");
        if (file.exists() && file.length() < 400) {
            ArrayList arrayList = new ArrayList();
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8));
                int i11 = 0;
                do {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        arrayList.add(line);
                        i11++;
                    } catch (Throwable th2) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } while (i11 <= 7);
                bufferedReader.close();
            } catch (IOException e2) {
                Log.m6503c("DebugImageFileUtil", "", e2);
            }
            if (arrayList.size() > 6) {
                try {
                    if (Integer.parseInt((String) arrayList.get(1)) % 17 == 16) {
                        return true;
                    }
                } catch (NumberFormatException e11) {
                    Log.m6502b("ScrollCaptureUtils", e11.toString());
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static void m6620e(View view, ScrollCaptureManager$estimateScrollArea$1 scrollCaptureManager$estimateScrollArea$1) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        viewTreeObserver.addOnDrawListener(new ViewTreeObserverOnDrawListenerC23521(viewTreeObserver, jCurrentTimeMillis, scrollCaptureManager$estimateScrollArea$1));
    }

    /* JADX INFO: renamed from: f */
    public static void m6621f(long j11) {
        try {
            Thread.sleep(j11);
        } catch (InterruptedException e2) {
            Log.m6502b("ScrollCaptureUtils", "sleep : e=" + e2);
            Log.m6502b("ScrollCaptureUtils", e2.toString());
        }
    }
}
