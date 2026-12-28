package com.samsung.android.app.smartcapture.baseutil.image;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.provider.Settings;
import android.util.Base64;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.file.FileStream;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.media.SemExtendedFormat;
import com.samsung.android.media.vision.SemSegmentation;
import com.samsung.android.sdk.cover.ScoverState;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import org.json.JSONObject;
import p004a3.AbstractC0073a;
import p415r4.C8844g;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12151a;
import p566xx.AbstractC12165o;
import p578y9.AbstractC12417gd;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/image/ImageUtils;", "", "<init>", "()V", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ImageUtils {

    /* JADX INFO: renamed from: a */
    public static final ImageUtils f13144a = new ImageUtils();

    /* JADX INFO: renamed from: b */
    public static final String f13145b = "ImageUtils";

    private ImageUtils() {
    }

    /* JADX INFO: renamed from: a */
    public static void m6464a(int i11, ParcelFileDescriptor pfd, String str, String str2) {
        AbstractC6405j.m14278f(pfd, "pfd");
        Charset charset = StandardCharsets.UTF_8;
        SemExtendedFormat.addData(pfd, str, AbstractC8471a.m17564y(charset, "UTF_8", str2, charset, "getBytes(...)"), i11, 1);
    }

    /* JADX INFO: renamed from: b */
    public static final void m6465b(int i11, String filePath, String str, String data) {
        AbstractC6405j.m14278f(filePath, "filePath");
        AbstractC6405j.m14278f(data, "data");
        try {
            File file = new File(filePath);
            Charset UTF_8 = StandardCharsets.UTF_8;
            AbstractC6405j.m14277e(UTF_8, "UTF_8");
            byte[] bytes = data.getBytes(UTF_8);
            AbstractC6405j.m14277e(bytes, "getBytes(...)");
            SemExtendedFormat.addData(file, str, bytes, i11, 1);
        } catch (IOException e2) {
            Log.m6502b(f13145b, e2.toString());
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m6466c(Context context, String filePath) {
        AbstractC6405j.m14278f(filePath, "filePath");
        AbstractC6405j.m14278f(context, "context");
        f13144a.getClass();
        String strM6473j = m6473j(context);
        m6465b(3153, filePath, "Samsung_Capture_Info", "Smart select");
        m6465b(3489, filePath, "Captured_App_Info", strM6473j);
    }

    /* JADX INFO: renamed from: d */
    public static final void m6467d(ParcelFileDescriptor pfd, String str, Context context) {
        AbstractC6405j.m14278f(pfd, "pfd");
        AbstractC6405j.m14278f(context, "context");
        f13144a.getClass();
        String strM6473j = m6473j(context);
        m6464a(3153, pfd, "Samsung_Capture_Info", str);
        m6464a(3489, pfd, "Captured_App_Info", strM6473j);
    }

    /* JADX INFO: renamed from: e */
    public static final Rect m6468e(Point point, Point[] poly) {
        AbstractC6405j.m14278f(poly, "poly");
        ArrayList arrayList = new ArrayList();
        AbstractC7329l.m15679M(poly, arrayList);
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(((Point) it.next()).x));
        }
        List listM15753o0 = AbstractC7332o.m15753o0(arrayList2);
        ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList3.add(Integer.valueOf(((Point) it2.next()).y));
        }
        List listM15753o1 = AbstractC7332o.m15753o0(arrayList3);
        Rect rect = new Rect(((Number) AbstractC7332o.m15720H(listM15753o0)).intValue(), ((Number) AbstractC7332o.m15720H(listM15753o1)).intValue(), ((Number) AbstractC7332o.m15729Q(listM15753o0)).intValue(), ((Number) AbstractC7332o.m15729Q(listM15753o1)).intValue());
        rect.sort();
        if (point != null) {
            rect.intersect(0, 0, point.x, point.y);
        }
        return rect;
    }

    /* JADX INFO: renamed from: f */
    public static final Bitmap m6469f(Bitmap bitmap, float f11, float f12, float f13, int i11, int i12) {
        Rect rect;
        int i13 = (int) f11;
        int i14 = (int) f12;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i13, i14, Bitmap.Config.ARGB_8888);
        AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        Paint paint2 = new Paint();
        Rect rect2 = new Rect(0, 0, i13, i14);
        paint.setColor(-1);
        paint.setAntiAlias(true);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setColor(i11);
        paint2.setStrokeWidth(f13);
        paint2.setAntiAlias(true);
        RectF rectF = new RectF(rect2);
        float f14 = i12;
        canvas.drawRoundRect(rectF, f14, f14, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        if (bitmap.getWidth() / bitmap.getHeight() > rect2.width() / rect2.height()) {
            float height = bitmap.getHeight() / rect2.height();
            int width = ((int) (bitmap.getWidth() - (rect2.width() * height))) / 2;
            rect = new Rect(width, 0, ((int) (rect2.width() * height)) + width, bitmap.getHeight());
        } else {
            float width2 = bitmap.getWidth() / rect2.width();
            int height2 = ((int) (bitmap.getHeight() - (rect2.height() * width2))) / 2;
            rect = new Rect(0, height2, bitmap.getWidth(), ((int) (rect2.height() * width2)) + height2);
        }
        canvas.drawBitmap(bitmap, rect, rect2, paint);
        float f15 = f13 / 2;
        rectF.inset(f15, f15);
        canvas.drawRoundRect(rectF, f14, f14, paint2);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: g */
    public static final Bitmap m6470g(Bitmap customThumbnail, Rect rect, Rect destRect) {
        AbstractC6405j.m14278f(customThumbnail, "customThumbnail");
        AbstractC6405j.m14278f(destRect, "destRect");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(destRect.width(), destRect.height(), Bitmap.Config.ARGB_8888);
        AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setFlags(2);
        canvas.drawBitmap(customThumbnail, rect, destRect, paint);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: h */
    public static final void m6471h(Bitmap bitmap, String str, Bitmap.CompressFormat compressFormat) {
        AbstractC6405j.m14278f(compressFormat, "compressFormat");
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str2 = f13145b;
        if (bitmap == null) {
            Log.m6502b(str2, "encodeImageToFile : bitmap is null!");
            return;
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                Log.m6501a(str2, "encodeImageToFile : Path=" + str + ", bitmapToSave size = [" + bitmap.getWidth() + "," + bitmap.getHeight() + "]");
                File file = new File(str);
                File parentFile = file.getParentFile();
                if (parentFile == null) {
                    Log.m6502b(str2, "encodeImageToFile : failed to create files");
                    return;
                }
                if (!parentFile.exists() && !parentFile.mkdirs()) {
                    Log.m6502b(str2, "encodeImageToFile : Failed to create " + parentFile.getAbsolutePath());
                }
                if (!file.createNewFile()) {
                    Log.m6502b(str2, "encodeImageToFile : Failed to create file:" + file);
                }
                try {
                    FileStream fileStream = new FileStream(file);
                    try {
                        fileOutputStream = fileStream.f13103b;
                        if (fileOutputStream != null ? bitmap.compress(compressFormat, 100, fileOutputStream) : false) {
                            AbstractC6405j.m14276d(fileOutputStream, "null cannot be cast to non-null type java.io.FileOutputStream");
                            fileOutputStream.getChannel().position(0L);
                            m6480q(fileStream, bitmap.getWidth(), bitmap.getHeight(), System.currentTimeMillis());
                        }
                        if (fileOutputStream != null) {
                            fileOutputStream.flush();
                        }
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        fileStream.close();
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            AbstractC12417gd.m21935a(fileStream, th2);
                            throw th3;
                        }
                    }
                } catch (IOException e2) {
                    Log.m6502b(str2, "encodeImageToFile : " + e2);
                } catch (NullPointerException e11) {
                    Log.m6502b(str2, "encodeImageToFile : " + e11);
                }
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e12) {
                        Log.m6502b(str2, e12.toString());
                    }
                }
                Log.m6501a(str2, "encodeImageToFile : Encoding finished. elapsed = " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
            } catch (Exception e13) {
                Log.m6502b(str2, "encodeImageToFile : File saving failed : " + e13);
                if (0 != 0) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e14) {
                        Log.m6502b(str2, e14.toString());
                    }
                }
            }
        } catch (Throwable th4) {
            if (0 != 0) {
                try {
                    fileOutputStream.close();
                } catch (IOException e15) {
                    Log.m6502b(str2, e15.toString());
                }
            }
            throw th4;
        }
    }

    /* JADX INFO: renamed from: i */
    public static final Bitmap m6472i(String str) {
        if (str == null || str.length() <= 0) {
            return null;
        }
        File file = new File(str);
        if (!file.exists()) {
            return null;
        }
        Log.m6501a(f13145b, "getBitmapFromFile() : ".concat(str));
        return BitmapFactory.decodeFile(file.getAbsolutePath());
    }

    /* JADX INFO: renamed from: j */
    public static String m6473j(Context context) {
        String strFlattenToShortString;
        JSONObject jSONObject = new JSONObject();
        try {
            if (context != null) {
                List listM6346w = DeviceUtils.m6346w(context, 2);
                if (listM6346w != null && !listM6346w.isEmpty()) {
                    int i11 = 0;
                    while (true) {
                        if (i11 < listM6346w.size()) {
                            ComponentName componentName = ((ActivityManager.RunningTaskInfo) listM6346w.get(i11)).topActivity;
                            if (componentName != null) {
                                strFlattenToShortString = componentName.flattenToShortString();
                                break;
                            }
                            i11++;
                        }
                    }
                }
                jSONObject.put("comp", strFlattenToShortString);
                String string = jSONObject.toString();
                AbstractC6405j.m14277e(string, "toString(...)");
                byte[] bytes = string.getBytes(AbstractC12151a.f46090a);
                AbstractC6405j.m14277e(bytes, "getBytes(...)");
                String strEncodeToString = Base64.encodeToString(bytes, 2);
                AbstractC6405j.m14277e(strEncodeToString, "encodeToString(...)");
                return strEncodeToString;
            }
            HashMap map = DeviceUtils.f12964a;
            strFlattenToShortString = null;
            jSONObject.put("comp", strFlattenToShortString);
        } catch (Exception e2) {
            Log.m6502b(f13145b, e2.toString());
        }
        String string2 = jSONObject.toString();
        AbstractC6405j.m14277e(string2, "toString(...)");
        byte[] bytes2 = string2.getBytes(AbstractC12151a.f46090a);
        AbstractC6405j.m14277e(bytes2, "getBytes(...)");
        String strEncodeToString2 = Base64.encodeToString(bytes2, 2);
        AbstractC6405j.m14277e(strEncodeToString2, "encodeToString(...)");
        return strEncodeToString2;
    }

    /* JADX INFO: renamed from: k */
    public static final String m6474k(String str) {
        List list;
        Object objM20541a;
        Object objM20541a2;
        if (str != null) {
            f13144a.getClass();
            byte[] data = SemExtendedFormat.getData(new File(str), "Captured_App_Info");
            if (data != null) {
                try {
                    objM20541a = Base64.decode(data, 2);
                } catch (Throwable th2) {
                    objM20541a = AbstractC11267qe.m20541a(th2);
                }
                Throwable thM14262a = Result.m14262a(objM20541a);
                String str2 = f13145b;
                if (thM14262a != null) {
                    Log.m6502b(str2, String.valueOf(thM14262a.getMessage()));
                }
                Object obj = data;
                if (!(objM20541a instanceof C6864m)) {
                    obj = objM20541a;
                }
                byte[] bArr = (byte[]) obj;
                try {
                    AbstractC6405j.m14275c(bArr);
                    String string = new JSONObject(new String(bArr, AbstractC12151a.f46090a)).getString("comp");
                    Log.m6504d(str2, "getComponentInfoFromUri: " + string);
                    AbstractC6405j.m14275c(string);
                    objM20541a2 = AbstractC12165o.m21661P(string, new String[]{"/"}, 6);
                } catch (Throwable th3) {
                    objM20541a2 = AbstractC11267qe.m20541a(th3);
                }
                Throwable thM14262a2 = Result.m14262a(objM20541a2);
                if (thM14262a2 != null) {
                    Log.m6502b(str2, String.valueOf(thM14262a2.getMessage()));
                }
                if (objM20541a2 instanceof C6864m) {
                    objM20541a2 = C7339v.f30921a;
                }
                list = (List) objM20541a2;
            } else {
                list = null;
            }
            if (list != null && !list.isEmpty()) {
                return (String) list.get(0);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static final Bitmap m6475l(Bitmap segmentInitBitmap) {
        AbstractC6405j.m14278f(segmentInitBitmap, "segmentInitBitmap");
        Log.m6506f(f13145b, "getSegmentResultBitmap()");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(segmentInitBitmap);
        AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        new Canvas(bitmapCreateBitmap).drawBitmap(SemSegmentation.Result.maskBitmap, 0.0f, 0.0f, paint);
        paint.setXfermode(null);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: m */
    public static byte[] m6476m(int i11) {
        return new byte[]{(byte) ((i11 >> 24) & ScoverState.TYPE_NFC_SMART_COVER), (byte) ((i11 >> 16) & ScoverState.TYPE_NFC_SMART_COVER), (byte) ((i11 >> 8) & ScoverState.TYPE_NFC_SMART_COVER), (byte) (i11 & ScoverState.TYPE_NFC_SMART_COVER)};
    }

    /* JADX INFO: renamed from: n */
    public static boolean m6477n(Bitmap bitmap, int i11, int i12) {
        return ((bitmap.getPixel(i11, i12) >> 24) & ScoverState.TYPE_NFC_SMART_COVER) == 0;
    }

    /* JADX INFO: renamed from: o */
    public static final boolean m6478o(Context context) {
        AbstractC6405j.m14278f(context, "context");
        String string = Settings.System.getString(context.getContentResolver(), "smart_capture_screenshot_format");
        AbstractC0073a.m148D("screenshotFormatValue : ", string, f13145b);
        return string != null && string.equals("PNG");
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c6, code lost:
    
        if (r7 != 0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c8, code lost:
    
        r7.close();
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0116, code lost:
    
        if (r7 != 0) goto L37;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX INFO: renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean m6479p(Bitmap bitmap, String imageFilePathName) throws Throwable {
        String str = f13145b;
        AbstractC6405j.m14278f(imageFilePathName, "imageFilePathName");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        File file = new File(imageFilePathName);
        boolean zCompress = false;
        ?? r11 = 0;
        r11 = 0;
        r11 = 0;
        r11 = 0;
        try {
            try {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(imageFilePathName);
                    try {
                        r11 = 100;
                        zCompress = bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                        fileOutputStream.flush();
                        if (!zCompress && file.exists()) {
                            if (file.delete()) {
                                Log.m6504d(str, "drag image file() : " + file.getAbsolutePath() + " deleted");
                            } else {
                                Log.m6504d(str, "drag image file() : " + file.getAbsolutePath() + " failed to delete imageFile");
                            }
                        }
                        fileOutputStream.close();
                    } catch (FileNotFoundException e2) {
                        e = e2;
                        r11 = fileOutputStream;
                        Log.m6502b(str, "saveWindowBitmap not able to compress file: " + e);
                        if (!zCompress && file.exists()) {
                            if (file.delete()) {
                                Log.m6504d(str, "drag image file() : " + file.getAbsolutePath() + " deleted");
                            } else {
                                Log.m6504d(str, "drag image file() : " + file.getAbsolutePath() + " failed to delete imageFile");
                            }
                        }
                    } catch (IOException e11) {
                        e = e11;
                        r11 = fileOutputStream;
                        Log.m6503c(str, "saveWindowBitmap() IOException occurred: ", e);
                        if (!zCompress && file.exists()) {
                            if (file.delete()) {
                                Log.m6504d(str, "drag image file() : " + file.getAbsolutePath() + " deleted");
                            } else {
                                Log.m6504d(str, "drag image file() : " + file.getAbsolutePath() + " failed to delete imageFile");
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = fileOutputStream;
                        if (!zCompress && file.exists()) {
                            if (file.delete()) {
                                Log.m6504d(str, "drag image file() : " + file.getAbsolutePath() + " deleted");
                            } else {
                                Log.m6504d(str, "drag image file() : " + file.getAbsolutePath() + " failed to delete imageFile");
                            }
                        }
                        if (r11 != 0) {
                            try {
                                r11.close();
                            } catch (IOException e12) {
                                Log.m6502b(str, e12.toString());
                            }
                        }
                        throw th;
                    }
                } catch (IOException e13) {
                    Log.m6502b(str, e13.toString());
                }
            } catch (FileNotFoundException e14) {
                e = e14;
            } catch (IOException e15) {
                e = e15;
            }
            return zCompress;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: q */
    public static final void m6480q(FileStream fileStream, int i11, int i12, long j11) {
        String str = f13145b;
        try {
            C8844g c8844g = new C8844g(fileStream.f13102a.getFileDescriptor());
            c8844g.m18096C("Software", "Android " + Build.DISPLAY);
            c8844g.m18096C("ImageWidth", String.valueOf(i11));
            c8844g.m18096C("ImageLength", String.valueOf(i12));
            ZonedDateTime zonedDateTimeOfInstant = ZonedDateTime.ofInstant(Instant.ofEpochMilli(j11), ZoneId.systemDefault());
            c8844g.m18096C("DateTimeOriginal", DateTimeFormatter.ofPattern("yyyy:MM:dd HH:mm:ss").format(zonedDateTimeOfInstant));
            c8844g.m18096C("SubSecTimeOriginal", DateTimeFormatter.ofPattern("SSS").format(zonedDateTimeOfInstant));
            if (AbstractC6405j.m14274b(zonedDateTimeOfInstant.getOffset(), ZoneOffset.UTC)) {
                c8844g.m18096C("OffsetTimeOriginal", "+00:00");
            } else {
                c8844g.m18096C("OffsetTimeOriginal", DateTimeFormatter.ofPattern("XXX").format(zonedDateTimeOfInstant));
            }
            c8844g.m18123y();
        } catch (IOException e2) {
            Log.m6502b(str, "ExifInterface exception: " + e2);
        } catch (NullPointerException e11) {
            Log.m6502b(str, "ExifInterface exception: " + e11);
        }
    }
}
