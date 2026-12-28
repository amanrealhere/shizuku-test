package com.samsung.android.app.smartcapture.baseutil.view;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Environment;
import android.os.PersistableBundle;
import android.view.Display;
import android.view.WindowManager;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.file.MediaUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.reflections.IWindowManager;
import com.samsung.android.app.smartcapture.baseutil.reflections.ReflectionUtils;
import com.samsung.android.app.smartcapture.baseutil.reflections.ServiceManager;
import com.samsung.android.app.smartcapture.baseutil.sep.SemWindowManagerWrapper;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.File;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
public abstract class CaptureUtils {
    /* JADX INFO: renamed from: a */
    public static Bitmap m6716a(Context context) {
        Display displayM6725j = m6725j(context);
        Rect rectM6336r = DeviceUtils.m6336r(context);
        int rotation = displayM6725j.getRotation();
        Log.m6501a("CaptureUtils", "captureFullScreen screenWidth : " + rectM6336r.width() + ", screenHeight : " + rectM6336r.height());
        StringBuilder sb2 = new StringBuilder("captureFullScreen currentRotation : ");
        sb2.append(rotation);
        Log.m6501a("CaptureUtils", sb2.toString());
        return m6718c(context, displayM6725j.getDisplayId(), rectM6336r, rectM6336r.width(), rectM6336r.height(), rotation, 1);
    }

    /* JADX INFO: renamed from: b */
    public static Bitmap m6717b(Context context, Rect rect, int i11) {
        if (context == null) {
            Log.m6502b("CaptureUtils", "captureMagnifierTargetScreen() : context is null");
            return null;
        }
        try {
            return IWindowManager.Stub.m6575a(ServiceManager.m6595a()).m6574c(m6725j(context).getDisplayId(), i11, false, rect, rect.width(), rect.height());
        } catch (Exception e2) {
            AbstractC6317a.m14175s(e2, "Screenshot Exception: ", "CaptureUtils");
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static Bitmap m6718c(Context context, int i11, Rect rect, int i12, int i13, int i14, int i15) {
        Exception exc;
        Bitmap bitmap;
        Bitmap bitmapCopy;
        if (context == null) {
            Log.m6502b("CaptureUtils", "captureRectScreen() : mContext is NULL!!!");
            return null;
        }
        Rect rect2 = new Rect(rect);
        try {
            if (DeviceUtils.m6323k0(context)) {
                rect2.set(m6721f(context, rect2));
            }
            try {
                bitmapCopy = IWindowManager.Stub.m6575a(ServiceManager.m6595a()).m6574c(i11, i15, false, rect2, i12, i13);
            } catch (Exception e2) {
                android.util.Log.e("CaptureUtils", "semSetProcessForeground : e = " + e2);
                bitmapCopy = null;
            }
            if (bitmapCopy != null) {
                try {
                    bitmapCopy = bitmapCopy.copy(Bitmap.Config.ARGB_8888, true);
                } catch (Exception e11) {
                    bitmap = bitmapCopy;
                    exc = e11;
                    Log.m6502b("CaptureUtils", "captureRectScreen : failed to access screenshot API : " + exc);
                    Log.m6502b("CaptureUtils", exc.toString());
                    bitmapCopy = bitmap;
                }
            }
        } catch (Exception e12) {
            exc = e12;
            bitmap = null;
        }
        if (bitmapCopy != null) {
            Log.m6501a("CaptureUtils", "captureRectScreen : finished successfully");
            bitmapCopy.setDensity((int) (context.getResources().getDisplayMetrics().density * 160.0f));
            return bitmapCopy;
        }
        Log.m6502b("CaptureUtils", "captureRectScreen : Could not capture the screen! screenBitmap == null, rotation=" + i14);
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static Bitmap m6719d(Context context, Rect rect) {
        if (context == null) {
            Log.m6502b("CaptureUtils", "captureRectScreen() : mContext is NULL!!!");
            return null;
        }
        Display displayM6725j = m6725j(context);
        Rect rectM6336r = DeviceUtils.m6336r(context);
        int rotation = displayM6725j.getRotation();
        Log.m6501a("CaptureUtils", "width : " + rect.width() + ", height : " + rect.height() + " screenWidth : " + rectM6336r.width() + ", screenHeight : " + rectM6336r.height());
        StringBuilder sb2 = new StringBuilder("currentRotation : ");
        sb2.append(rotation);
        Log.m6501a("CaptureUtils", sb2.toString());
        return m6718c(context, displayM6725j.getDisplayId(), rect, rect.width(), rect.height(), rotation, 2440);
    }

    /* JADX INFO: renamed from: e */
    public static Bitmap m6720e(Context context) {
        Point pointM6342u = DeviceUtils.m6342u(context);
        return m6719d(context, new Rect(0, 0, pointM6342u.x, pointM6342u.y));
    }

    /* JADX INFO: renamed from: f */
    public static Rect m6721f(Context context, Rect rect) {
        float[] fArrM6338s = DeviceUtils.m6338s(context);
        Rect rect2 = new Rect();
        int i11 = (int) fArrM6338s[0];
        int i12 = (int) fArrM6338s[1];
        float f11 = fArrM6338s[2];
        rect2.set(Math.round(rect.left * f11), Math.round(rect.top * f11), Math.round(rect.right * f11), Math.round(rect.bottom * f11));
        rect2.offset(i11, i12);
        Rect rectM6336r = DeviceUtils.m6336r(context);
        if (rect2.left < 0) {
            rect2.left = 0;
        }
        if (rect2.top < 0) {
            rect2.top = 0;
        }
        int i13 = rect2.right;
        int i14 = rectM6336r.right;
        if (i13 > i14) {
            rect2.right = i14;
        }
        int i15 = rect2.bottom;
        int i16 = rectM6336r.bottom;
        if (i15 > i16) {
            rect2.bottom = i16;
        }
        return rect2;
    }

    /* JADX INFO: renamed from: g */
    public static void m6722g(Context context, String str, boolean z9) {
        ClipData clipDataNewUri;
        if (str == null) {
            Log.m6504d("CaptureUtils", "imageFilePath is null");
            return;
        }
        File file = new File(context.getCacheDir(), "capture_temp.jpg");
        if (file.exists()) {
            FileUtils.m6404f(file.getAbsolutePath());
        }
        FileUtils.m6400b(str, file.getAbsolutePath());
        Uri uriM6434d = MediaUtils.m6434d(context, file);
        ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
        String strM6431a = MediaUtils.m6431a(str);
        if (strM6431a != null) {
            clipDataNewUri = new ClipData("", new String[]{strM6431a}, new ClipData.Item(uriM6434d));
        } else {
            clipDataNewUri = ClipData.newUri(context.getContentResolver(), "", uriM6434d);
        }
        if (!z9) {
            clipboardManager.setPrimaryClip(clipDataNewUri);
            return;
        }
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putBoolean("direct_clip", true);
        clipDataNewUri.getDescription().setExtras(persistableBundle);
        clipboardManager.setPrimaryClip(clipDataNewUri);
        FileUtils.m6404f(file.getAbsolutePath());
    }

    /* JADX INFO: renamed from: h */
    public static float m6723h(float f11) {
        return f11 * Resources.getSystem().getDisplayMetrics().density;
    }

    /* JADX INFO: renamed from: i */
    public static Bitmap m6724i(String str, Context context, float f11, int i11, boolean z9) {
        Bitmap bitmapM6574c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (context == null) {
            Log.m6502b(str, "captureScreenUtils() : context is NULL!!!");
            return null;
        }
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Rect rectM6336r = DeviceUtils.m6336r(context);
        int iWidth = rectM6336r.width();
        int iHeight = rectM6336r.height();
        int rotation = defaultDisplay.getRotation();
        if (z9) {
            try {
                bitmapM6574c = IWindowManager.Stub.m6575a(ServiceManager.m6595a()).m6574c(defaultDisplay.getDisplayId(), i11, true, new Rect(0, 0, 0, 0), Math.round(iWidth * f11), Math.round(iHeight * f11));
            } catch (Exception e2) {
                android.util.Log.e(str, "semSetProcessForeground : e = " + e2);
                bitmapM6574c = null;
            }
            if (bitmapM6574c == null) {
                StringBuilder sbM8502s = AbstractC2834b.m8502s("captureScreenUtils : Could not capture the screen! lcdWidth=", " lcdHeight=", " rotation=", iWidth, iHeight);
                sbM8502s.append(rotation);
                Log.m6502b(str, sbM8502s.toString());
                bitmapM6574c = null;
            }
        } else {
            try {
                bitmapM6574c = (Bitmap) ReflectionUtils.m6593b(SemWindowManagerWrapper.m6636b(), null, "screenshot", Integer.valueOf(defaultDisplay.getDisplayId()), Integer.valueOf(i11), Boolean.TRUE, new Rect(0, 0, 0, 0), Integer.valueOf(Math.round(iWidth * f11)), Integer.valueOf(Math.round(iHeight * f11)), Boolean.FALSE);
            } catch (Exception e11) {
                android.util.Log.e(str, "semSetProcessForeground : e = " + e11);
                bitmapM6574c = null;
            }
            if (bitmapM6574c == null) {
                StringBuilder sbM8502s2 = AbstractC2834b.m8502s("captureScreenUtils : Could not capture the screen! lcdWidth=", " lcdHeight=", " rotation=", iWidth, iHeight);
                sbM8502s2.append(rotation);
                Log.m6502b(str, sbM8502s2.toString());
                bitmapM6574c = null;
            }
        }
        if (bitmapM6574c == null) {
            return null;
        }
        Bitmap bitmapCopy = bitmapM6574c.copy(Bitmap.Config.ARGB_8888, true);
        Log.m6501a(str, "screenBitmap :: width = " + bitmapCopy.getWidth() + " height = " + bitmapCopy.getHeight());
        StringBuilder sb2 = new StringBuilder("captureScreenUtils : finished successfully. Elapsed = ");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb2.append("ms");
        Log.m6501a(str, sb2.toString());
        return bitmapCopy;
    }

    /* JADX INFO: renamed from: j */
    public static Display m6725j(Context context) {
        return ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
    }

    /* JADX INFO: renamed from: k */
    public static String m6726k(Context context) {
        String string;
        File filesDir = context.getFilesDir();
        if (filesDir != null) {
            string = filesDir.toString();
        } else {
            Log.m6502b("CaptureUtils", "getScreenShotDirPath : Could not get files dir path!");
            string = null;
        }
        return AbstractC0073a.m167s(AbstractC0073a.m170v(string), File.separator, "Screenshots");
    }

    /* JADX INFO: renamed from: l */
    public static String m6727l(Context context, boolean z9) {
        String string;
        if (z9) {
            string = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath();
        } else {
            File cacheDir = context.getCacheDir();
            if (cacheDir != null) {
                string = cacheDir.toString();
            } else {
                Log.m6502b("CaptureUtils", "getScreenShotDirPath : Could not get cache dir path!");
                string = null;
            }
        }
        StringBuilder sbM170v = AbstractC0073a.m170v(string);
        sbM170v.append(File.separator);
        sbM170v.append(Environment.DIRECTORY_SCREENSHOTS);
        return sbM170v.toString();
    }
}
