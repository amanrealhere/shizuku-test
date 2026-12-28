package com.samsung.android.app.smartcapture.screenwriter.common.file;

import af.C0254l;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.os.SemSystemProperties;
import android.provider.MediaStore;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.smartcapture.baseutil.content.SmartClipDataExtractor;
import com.samsung.android.app.smartcapture.baseutil.file.FileStream;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.file.MediaSaveUtil;
import com.samsung.android.app.smartcapture.baseutil.file.MediaUtils;
import com.samsung.android.app.smartcapture.baseutil.image.C2paEmbedder;
import com.samsung.android.app.smartcapture.baseutil.image.C2paProvenance;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.notification.FlashAnnotateNotification;
import com.samsung.android.app.smartcapture.baseutil.notification.ScreenshotNotification;
import com.samsung.android.app.smartcapture.baseutil.notification.SmartSelectNotification;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import com.samsung.android.app.smartcapture.baseutil.setting.SmartCaptureConstants;
import com.samsung.android.app.smartcapture.baseutil.setting.SmartCaptureSettingsUtils;
import com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity;
import com.samsung.android.app.smartcapture.screenwriter.common.ClipInfo;
import com.samsung.android.app.smartcapture.screenwriter.utils.GifUtil;
import com.samsung.android.app.smartcapture.screenwriter.utils.ScreenWriterUtils;
import com.samsung.android.app.smartcapture.solution.scheduling.OnDemandScreenshotWorker;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import com.samsung.android.security.keystore.AttestationUtils;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC6405j;
import org.json.JSONException;
import org.json.JSONObject;
import p008a7.RunnableC0129f;
import p032bc.AbstractC1099d;
import p032bc.AbstractC1100e;
import p032bc.C1102g;
import p257k3.AbstractC6317a;
import p474u9.AbstractC10177l0;
import p474u9.AbstractC10219p;
import p578y9.AbstractC12417gd;
import pl.droidsonroids.gif.C8236c;

/* JADX INFO: loaded from: classes.dex */
public class SaveFileTask extends AsyncTask<Void, Void, Boolean> {

    /* JADX INFO: renamed from: b */
    public final Context f15462b;

    /* JADX INFO: renamed from: c */
    public final Bitmap f15463c;

    /* JADX INFO: renamed from: d */
    public final int f15464d;

    /* JADX INFO: renamed from: f */
    public final String f15466f;

    /* JADX INFO: renamed from: g */
    public String f15467g;

    /* JADX INFO: renamed from: h */
    public final boolean f15468h;

    /* JADX INFO: renamed from: i */
    public final boolean f15469i;

    /* JADX INFO: renamed from: j */
    public final SmartClipDataExtractor.WebData f15470j;

    /* JADX INFO: renamed from: k */
    public C0254l f15471k;

    /* JADX INFO: renamed from: l */
    public final ClipInfo f15472l;

    /* JADX INFO: renamed from: m */
    public final boolean f15473m;

    /* JADX INFO: renamed from: a */
    public final Uri f15461a = Uri.parse("content://secmedia/nondestruction");

    /* JADX INFO: renamed from: e */
    public String f15465e = null;

    public static class FileInfo {

        /* JADX INFO: renamed from: a */
        public String f15474a;

        /* JADX INFO: renamed from: b */
        public String f15475b;

        /* JADX INFO: renamed from: c */
        public Bitmap.CompressFormat f15476c;

        /* JADX INFO: renamed from: d */
        public String f15477d;

        /* JADX INFO: renamed from: e */
        public long f15478e;
    }

    public SaveFileTask(Context context, Bitmap bitmap, int i11, String str, SmartClipDataExtractor.WebData webData, boolean z9, ClipInfo clipInfo, boolean z11) {
        this.f15462b = context;
        this.f15463c = bitmap;
        this.f15464d = i11;
        this.f15466f = str;
        this.f15470j = webData;
        this.f15469i = z9;
        this.f15468h = i11 == 2 && ScreenWriterUtils.m7589d(str);
        this.f15472l = clipInfo;
        this.f15473m = z11;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m7517a() {
        Log.m6501a("SaveFileTask", "SaveFileTask() getStatus() : " + getStatus());
        return getStatus() == AsyncTask.Status.RUNNING || getStatus() == AsyncTask.Status.FINISHED || getStatus() == AsyncTask.Status.PENDING;
    }

    /* JADX WARN: Code duplicated, block: B:138:0x035c  */
    /* JADX WARN: Code duplicated, block: B:140:0x0377  */
    /* JADX WARN: Code duplicated, block: B:141:0x0379  */
    /* JADX WARN: Code duplicated, block: B:143:0x037c  */
    /* JADX WARN: Code duplicated, block: B:145:0x0382  */
    /* JADX WARN: Code duplicated, block: B:160:0x0402 A[Catch: all -> 0x0407, LOOP:0: B:158:0x03fb->B:160:0x0402, LOOP_END, TryCatch #3 {all -> 0x0407, blocks: (B:157:0x03f9, B:158:0x03fb, B:160:0x0402, B:163:0x040a, B:165:0x0417, B:166:0x0432), top: B:213:0x03f9 }] */
    /* JADX WARN: Code duplicated, block: B:165:0x0417 A[Catch: all -> 0x0407, LOOP:1: B:164:0x0415->B:165:0x0417, LOOP_END, TryCatch #3 {all -> 0x0407, blocks: (B:157:0x03f9, B:158:0x03fb, B:160:0x0402, B:163:0x040a, B:165:0x0417, B:166:0x0432), top: B:213:0x03f9 }] */
    /* JADX WARN: Code duplicated, block: B:179:0x0458 A[Catch: Exception -> 0x045d, TRY_LEAVE, TryCatch #7 {Exception -> 0x045d, blocks: (B:177:0x044d, B:179:0x0458), top: B:218:0x044d }] */
    /* JADX WARN: Code duplicated, block: B:183:0x045f  */
    /* JADX WARN: Code duplicated, block: B:196:0x0596  */
    /* JADX WARN: Code duplicated, block: B:198:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:201:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:223:0x0333 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:242:0x040a A[EDGE_INSN: B:242:0x040a->B:163:0x040a BREAK  A[LOOP:0: B:158:0x03fb->B:160:0x0402], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:? A[Catch: all -> 0x0328, SYNTHETIC, TRY_LEAVE, TryCatch #4 {all -> 0x0328, blocks: (B:111:0x0324, B:124:0x033b, B:123:0x0338, B:120:0x0333), top: B:215:0x02ac, inners: #10 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v19, types: [android.content.ContentValues] */
    /* JADX WARN: Type inference failed for: r19v12 */
    /* JADX WARN: Type inference failed for: r19v13 */
    /* JADX WARN: Type inference failed for: r19v8, types: [int] */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v9, types: [android.content.ContentValues] */
    @Override // android.os.AsyncTask
    public final Boolean doInBackground(Void[] voidArr) {
        File file;
        String strM6412n;
        String strM14170n;
        String strM19441g;
        Bitmap.CompressFormat compressFormat;
        String str;
        FileInfo fileInfo;
        Throwable th2;
        boolean z9;
        boolean zCompress;
        ?? r19;
        ?? r11;
        ?? r5;
        SaveFileTask saveFileTask;
        String str2;
        boolean z11;
        String str3;
        ClipInfo clipInfo;
        File file2;
        File file3;
        String string;
        long length;
        String string2;
        JSONObject jSONObject;
        String string3;
        String string4;
        File file4;
        MessageDigest messageDigest;
        FileInputStream fileInputStream;
        byte[] bArr;
        int i11;
        int i12;
        byte[] bArrDigest;
        StringBuilder sb2;
        int length2;
        Integer num;
        Object obj;
        Log.m6501a("SaveFileTask", "Enter to StrokeMgrAsyncTask doInBackground");
        Bitmap bitmap = this.f15463c;
        if (bitmap == null) {
            Log.m6501a("SaveFileTask", " StrokeMgrAsyncTask doInBackground mBitmap is null");
            return Boolean.FALSE;
        }
        Log.m6501a("SaveFileTask", "saveInkSrcImageToGallery entered");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Bitmap.CompressFormat compressFormat2 = Bitmap.CompressFormat.JPEG;
        String str4 = "Screenshot_%s_%s";
        Context context = this.f15462b;
        int i13 = this.f15464d;
        String str5 = this.f15466f;
        boolean z12 = this.f15468h;
        if (z12) {
            file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath(), "GIF");
            if (i13 != 1 && i13 != 3) {
                str4 = SmartCaptureConstants.f13410b;
            }
            strM6412n = FileUtils.m6412n(jCurrentTimeMillis, str4, FileUtils.m6417s(str5));
        } else {
            file = new File(MediaSaveUtil.m6422e(context));
            if (i13 != 1 && i13 != 3) {
                str4 = SmartCaptureConstants.f13410b;
            }
            strM6412n = FileUtils.m6412n(jCurrentTimeMillis, str4, FileUtils.m6417s(str5));
        }
        if (file.exists() || file.mkdirs()) {
            if (z12) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(file.getPath());
                strM14170n = AbstractC6317a.m14170n(sb3, File.separator, strM6412n, ".gif");
                strM19441g = AbstractC10177l0.m19441g(strM6412n, ".gif");
            } else {
                if (this.f15469i) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(file.getPath());
                    String strM14170n2 = AbstractC6317a.m14170n(sb4, File.separator, strM6412n, ".png");
                    compressFormat = Bitmap.CompressFormat.PNG;
                    strM19441g = AbstractC10177l0.m19441g(strM6412n, ".png");
                    str = strM14170n2;
                } else {
                    String str6 = ".jpg";
                    if (str5 != null && str5.endsWith(".png")) {
                        compressFormat2 = Bitmap.CompressFormat.PNG;
                        str6 = ".png";
                    }
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(file.getPath());
                    strM14170n = AbstractC6317a.m14170n(sb5, File.separator, strM6412n, str6);
                    strM19441g = AbstractC10177l0.m19441g(strM6412n, str6);
                }
                fileInfo = new FileInfo();
                fileInfo.f15474a = str;
                fileInfo.f15475b = strM6412n;
                fileInfo.f15476c = compressFormat;
                fileInfo.f15477d = strM19441g;
                fileInfo.f15478e = jCurrentTimeMillis;
            }
            str = strM14170n;
            compressFormat = compressFormat2;
            fileInfo = new FileInfo();
            fileInfo.f15474a = str;
            fileInfo.f15475b = strM6412n;
            fileInfo.f15476c = compressFormat;
            fileInfo.f15477d = strM19441g;
            fileInfo.f15478e = jCurrentTimeMillis;
        } else {
            fileInfo = null;
        }
        if (fileInfo == null) {
            Log.m6501a("SaveFileTask", "saveInkSrcImageToGallery() FileInfo is null");
            saveFileTask = this;
            str2 = null;
        } else {
            String str7 = fileInfo.f15474a;
            this.f15467g = str7;
            Object obj2 = IParameterKey.SRC_WIDTH;
            Integer num2 = 1;
            boolean z13 = this.f15473m;
            if (z12) {
                if (!z13 ? FileUtils.m6400b(str5, str7) : GifUtil.m7585b(bitmap, str5, str7)) {
                    File file5 = new File(fileInfo.f15474a);
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("_data", fileInfo.f15474a);
                    contentValues.put(IParameterKey.SIZE, Long.valueOf(file5.length()));
                    contentValues.put("title", fileInfo.f15475b);
                    contentValues.put("_display_name", fileInfo.f15477d);
                    contentValues.put(IParameterKey.MIME_TYPE, "image/gif");
                    contentValues.put(IParameterKey.DATE_TAKEN, Long.valueOf(fileInfo.f15478e));
                    contentValues.put("date_added", Long.valueOf(fileInfo.f15478e / 1000));
                    contentValues.put(IParameterKey.DATE_MODIFIED, Long.valueOf(fileInfo.f15478e / 1000));
                    String str8 = GifUtil.f15650b;
                    Point point = new Point();
                    try {
                        RandomAccessFile randomAccessFile = new RandomAccessFile(str5, "r");
                        try {
                            C8236c c8236c = new C8236c(randomAccessFile.getFD());
                            try {
                                point.set(c8236c.f34769i2, c8236c.f34770j2);
                                c8236c.m17348c();
                                randomAccessFile.close();
                            } catch (Throwable th3) {
                                c8236c.m17348c();
                                throw th3;
                            }
                        } catch (Throwable th4) {
                            try {
                                throw th4;
                            } catch (Throwable th5) {
                                AbstractC12417gd.m21935a(randomAccessFile, th4);
                                throw th5;
                            }
                        }
                    } catch (IOException e2) {
                        Log.m6502b(str8, e2.toString());
                    }
                    Log.m6501a(str8, "getSizeOfGif end : " + point.x + ArcCommonLog.TAG_COMMA + point.y);
                    contentValues.put(IParameterKey.SRC_WIDTH, Integer.valueOf(point.x));
                    contentValues.put(IParameterKey.SRC_HEIGHT, Integer.valueOf(point.y));
                    if (context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues) == null) {
                        Log.m6501a("SaveFileTask", "saveInkSrcImageToGallery() uri is null.");
                    } else {
                        saveFileTask = this;
                        str2 = fileInfo.f15474a;
                    }
                }
                str2 = null;
                saveFileTask = this;
            } else {
                ContentResolver contentResolver = context.getContentResolver();
                Uri uriM6432b = MediaUtils.m6432b(context, fileInfo.f15474a);
                if (uriM6432b != null) {
                    contentResolver.delete(uriM6432b, null, null);
                }
                File file6 = new File(fileInfo.f15474a);
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("title", fileInfo.f15475b);
                contentValues2.put("_display_name", fileInfo.f15477d);
                contentValues2.put(IParameterKey.MIME_TYPE, fileInfo.f15477d.endsWith(".png") ? "image/png" : "image/jpeg");
                contentValues2.put(IParameterKey.DATE_TAKEN, Long.valueOf(fileInfo.f15478e));
                contentValues2.put("date_added", Long.valueOf(fileInfo.f15478e / 1000));
                contentValues2.put(IParameterKey.DATE_MODIFIED, Long.valueOf(fileInfo.f15478e / 1000));
                contentValues2.put(IParameterKey.SRC_WIDTH, Integer.valueOf(bitmap.getWidth()));
                contentValues2.put(IParameterKey.SRC_HEIGHT, Integer.valueOf(bitmap.getHeight()));
                contentValues2.put("media_type", (Integer) 1);
                contentValues2.put("is_pending", (Integer) 1);
                Uri uriM6426i = MediaSaveUtil.m6426i(context, contentValues2);
                Log.m6504d("SaveFileTask", "imageUri : " + uriM6426i);
                if (uriM6426i != null) {
                    try {
                        try {
                            FileStream fileStream = new FileStream(context, uriM6426i, null);
                            ParcelFileDescriptor pfd = fileStream.f13102a;
                            try {
                                FileOutputStream fileOutputStream = fileStream.f13103b;
                                try {
                                    if (fileOutputStream != null) {
                                        try {
                                            z9 = false;
                                            try {
                                                zCompress = bitmap.compress(fileInfo.f15476c, 100, fileOutputStream);
                                            } catch (Throwable th6) {
                                                th = th6;
                                                th2 = th;
                                                if (fileOutputStream == null) {
                                                    throw th2;
                                                }
                                                try {
                                                    fileOutputStream.close();
                                                    throw th2;
                                                } catch (Throwable th7) {
                                                    th2.addSuppressed(th7);
                                                    throw th2;
                                                }
                                            }
                                        } catch (Throwable th8) {
                                            th = th8;
                                        }
                                    } else {
                                        z9 = false;
                                        try {
                                            Log.m6502b("SaveFileTask", "output stream is null");
                                            zCompress = false;
                                        } catch (Throwable th9) {
                                            th = th9;
                                            th2 = th;
                                            if (fileOutputStream == null) {
                                                throw th2;
                                            }
                                            fileOutputStream.close();
                                            throw th2;
                                        }
                                    }
                                    Log.m6501a("SaveFileTask", "saveInkSrcImageToGallery() isSuccess : " + zCompress);
                                    if (zCompress) {
                                        try {
                                            fileOutputStream.getChannel().position(0L);
                                            ImageUtils.m6480q(fileStream, bitmap.getWidth(), bitmap.getHeight(), fileInfo.f15478e);
                                            String strM6474k = ImageUtils.m6474k(str5);
                                            if (strM6474k != null) {
                                                AbstractC6405j.m14278f(pfd, "pfd");
                                                ImageUtils.f13144a.getClass();
                                                ImageUtils.m6464a(3153, pfd, "Samsung_Capture_Info", "Screenshot");
                                                ImageUtils.m6464a(3489, pfd, "Captured_App_Info", strM6474k);
                                            } else {
                                                ImageUtils.m6467d(pfd, "Screenshot", context);
                                            }
                                        } catch (Throwable th10) {
                                            th = th10;
                                            th2 = th;
                                            if (fileOutputStream == null) {
                                                throw th2;
                                            }
                                            fileOutputStream.close();
                                            throw th2;
                                        }
                                    }
                                    if (fileOutputStream != null) {
                                        fileOutputStream.close();
                                    }
                                    fileStream.close();
                                    r5 = zCompress;
                                    r11 = contentValues2;
                                    r19 = z9;
                                } catch (Throwable th11) {
                                    th = th11;
                                    Throwable th12 = th;
                                    try {
                                        fileStream.close();
                                        throw th12;
                                    } catch (Throwable th13) {
                                        th12.addSuppressed(th13);
                                        throw th12;
                                    }
                                }
                            } catch (Throwable th14) {
                                th = th14;
                            }
                        } catch (IOException | NullPointerException e11) {
                            e = e11;
                            Log.m6503c("SaveFileTask", "saveInkSrcImageToGallery", e);
                            obj = obj2;
                            num = num2;
                            r5 = num;
                            r11 = obj;
                            r19 = num;
                        }
                    } catch (IOException | NullPointerException e12) {
                        e = e12;
                        obj2 = contentValues2;
                        num2 = null;
                        Log.m6503c("SaveFileTask", "saveInkSrcImageToGallery", e);
                        obj = obj2;
                        num = num2;
                        r5 = num;
                        r11 = obj;
                        r19 = num;
                    }
                    if (r5 != 0) {
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("is_pending", Integer.valueOf((int) r19));
                        contentResolver.update(uriM6426i, contentValues3, null, null);
                        if (SmartCaptureSettingsUtils.m6695a(context, r19 == true ? 1 : 0, "save_original_screenshots") == 1) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z11) {
                            saveFileTask = this;
                            clipInfo = saveFileTask.f15472l;
                            if (clipInfo != null) {
                                File file7 = new File(str5);
                                file2 = new File("/data/sec/photoeditor/");
                                if (!file2.exists() || file2.mkdirs()) {
                                    file3 = new File(file2, SepWrapper.UserHandle.m6672a() + "");
                                    if (!file3.exists() && !file3.mkdir()) {
                                        Log.m6502b("SaveFileTask", "Cannot create file : " + file3.getAbsolutePath());
                                    }
                                    try {
                                        messageDigest = MessageDigest.getInstance(AttestationUtils.PUBKEY_DIGEST_ALGORITHM);
                                        fileInputStream = new FileInputStream(str5);
                                        try {
                                            bArr = new byte[SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN];
                                            while (true) {
                                                i11 = fileInputStream.read(bArr);
                                                if (i11 != -1) {
                                                    break;
                                                }
                                                messageDigest.update(bArr, 0, i11);
                                            }
                                            i12 = 0;
                                            bArrDigest = messageDigest.digest();
                                            sb2 = new StringBuilder();
                                            length2 = bArrDigest.length;
                                            while (i12 < length2) {
                                                sb2.append(Integer.toString((bArrDigest[i12] & 255) + 256, 16).substring(1));
                                                i12++;
                                                bArrDigest = bArrDigest;
                                            }
                                            string = sb2.toString();
                                            fileInputStream.close();
                                        } catch (Throwable th15) {
                                            try {
                                                fileInputStream.close();
                                                throw th15;
                                            } catch (Throwable th16) {
                                                th15.addSuppressed(th16);
                                                throw th15;
                                            }
                                        }
                                    } catch (IOException | NoSuchAlgorithmException e13) {
                                        AbstractC6317a.m14175s(e13, "getHashByPath() : ", "HashUtils");
                                        string = null;
                                    }
                                    try {
                                        file4 = new File(str5);
                                        if (file4.exists()) {
                                            length = file4.length();
                                        } else {
                                            length = 0;
                                        }
                                    } catch (Exception e14) {
                                        Log.m6502b("FileUtils", e14.toString());
                                    }
                                    File file8 = new File(file3, string + "_" + length + "." + FileUtils.m6409k(str5));
                                    FileUtils.m6400b(file7.getAbsolutePath(), file8.getAbsolutePath());
                                    FileUtils.m6416r(context, file8.getAbsolutePath(), file8.getAbsolutePath());
                                    StringBuilder sb6 = new StringBuilder();
                                    int i14 = AbstractC1100e.f4916a;
                                    C1102g c1102g = AbstractC1099d.f4915a;
                                    String absolutePath = file8.getAbsolutePath();
                                    Charset charset = StandardCharsets.UTF_8;
                                    c1102g.getClass();
                                    AbstractC10219p abstractC10219pMo2764a = c1102g.mo2764a();
                                    abstractC10219pMo2764a.mo2763c(absolutePath.toString().getBytes(charset));
                                    sb6.append(abstractC10219pMo2764a.mo2761a());
                                    sb6.append("/");
                                    sb6.append(length);
                                    string2 = sb6.toString();
                                    String absolutePath2 = file8.getAbsolutePath();
                                    ContentValues contentValues4 = new ContentValues();
                                    contentValues4.put("hash", string2);
                                    contentValues4.put("path", absolutePath2);
                                    Long lValueOf = Long.valueOf(length);
                                    str3 = IParameterKey.SIZE;
                                    contentValues4.put(str3, lValueOf);
                                    Log.m6504d("SaveFileTask", "insertNondestructiveTable result : " + context.getContentResolver().insert(saveFileTask.f15461a, contentValues4));
                                    ReEditData reEditData = new ReEditData();
                                    reEditData.f15457a = file8.getAbsolutePath();
                                    jSONObject = new JSONObject();
                                    try {
                                        jSONObject.put("mCenterX", clipInfo.f15446c);
                                        jSONObject.put("mCenterY", clipInfo.f15447d);
                                        jSONObject.put("mWidth", clipInfo.f15444a);
                                        jSONObject.put("mHeight", clipInfo.f15445b);
                                        string3 = jSONObject.toString();
                                    } catch (JSONException e15) {
                                        Log.m6502b("ClipInfo", e15.toString());
                                        string3 = jSONObject.toString();
                                    }
                                    reEditData.f15458b = string3;
                                    reEditData.f15459c = SemSystemProperties.get("ro.build.version.sep");
                                    reEditData.f15460d = z13;
                                    JSONObject jSONObject2 = new JSONObject();
                                    try {
                                        jSONObject2.put("originalPath", reEditData.f15457a);
                                        jSONObject2.put("clipInfoValue", reEditData.f15458b);
                                        jSONObject2.put("isNotReEdit", reEditData.f15460d);
                                        jSONObject2.put("sepVersion", reEditData.f15459c);
                                        string4 = jSONObject2.toString();
                                    } catch (JSONException e16) {
                                        Log.m6502b("ReEditData", e16.toString());
                                        string4 = null;
                                    }
                                    if (string4 != null) {
                                        ImageUtils.m6465b(2977, saveFileTask.f15467g, "PhotoEditor_Re_Edit_Data", string4);
                                        ImageUtils.m6465b(2977, saveFileTask.f15467g, "Original_Path_Hash_Key", string2);
                                    }
                                } else {
                                    Log.m6502b("SaveFileTask", "Cannot create directory : " + file2.getAbsolutePath());
                                }
                            }
                            C2paEmbedder.m6447b(context, fileInfo.f15474a, C2paProvenance.SCREEN_WRITE);
                            r11.put(str3, Long.valueOf(file6.length()));
                            MediaSaveUtil.m6425h(context, contentResolver, r11, saveFileTask.f15470j, fileInfo.f15474a);
                            OnDemandScreenshotWorker.f16944g.getClass();
                            OnDemandScreenshotWorker.Companion.m8033a(context);
                            str2 = fileInfo.f15474a;
                        } else {
                            saveFileTask = this;
                        }
                        str3 = IParameterKey.SIZE;
                        C2paEmbedder.m6447b(context, fileInfo.f15474a, C2paProvenance.SCREEN_WRITE);
                        r11.put(str3, Long.valueOf(file6.length()));
                        MediaSaveUtil.m6425h(context, contentResolver, r11, saveFileTask.f15470j, fileInfo.f15474a);
                        OnDemandScreenshotWorker.f16944g.getClass();
                        OnDemandScreenshotWorker.Companion.m8033a(context);
                        str2 = fileInfo.f15474a;
                    } else {
                        saveFileTask = this;
                        contentResolver.delete(uriM6426i, null, null);
                        str2 = null;
                    }
                } else {
                    obj = contentValues2;
                    num = null;
                }
                r5 = num;
                r11 = obj;
                r19 = num;
                if (r5 != 0) {
                    ContentValues contentValues5 = new ContentValues();
                    contentValues5.put("is_pending", Integer.valueOf((int) r19));
                    contentResolver.update(uriM6426i, contentValues5, null, null);
                    if (SmartCaptureSettingsUtils.m6695a(context, r19 == true ? 1 : 0, "save_original_screenshots") == 1) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        saveFileTask = this;
                        clipInfo = saveFileTask.f15472l;
                        if (clipInfo != null) {
                            File file9 = new File(str5);
                            file2 = new File("/data/sec/photoeditor/");
                            if (file2.exists()) {
                            }
                            file3 = new File(file2, SepWrapper.UserHandle.m6672a() + "");
                            if (!file3.exists()) {
                                Log.m6502b("SaveFileTask", "Cannot create file : " + file3.getAbsolutePath());
                            }
                            messageDigest = MessageDigest.getInstance(AttestationUtils.PUBKEY_DIGEST_ALGORITHM);
                            fileInputStream = new FileInputStream(str5);
                            bArr = new byte[SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN];
                            while (true) {
                                i11 = fileInputStream.read(bArr);
                                if (i11 != -1) {
                                    break;
                                    break;
                                }
                                messageDigest.update(bArr, 0, i11);
                            }
                            i12 = 0;
                            bArrDigest = messageDigest.digest();
                            sb2 = new StringBuilder();
                            length2 = bArrDigest.length;
                            while (i12 < length2) {
                                sb2.append(Integer.toString((bArrDigest[i12] & 255) + 256, 16).substring(1));
                                i12++;
                                bArrDigest = bArrDigest;
                            }
                            string = sb2.toString();
                            fileInputStream.close();
                            file4 = new File(str5);
                            if (file4.exists()) {
                                length = file4.length();
                            } else {
                                length = 0;
                            }
                            File file10 = new File(file3, string + "_" + length + "." + FileUtils.m6409k(str5));
                            FileUtils.m6400b(file9.getAbsolutePath(), file10.getAbsolutePath());
                            FileUtils.m6416r(context, file10.getAbsolutePath(), file10.getAbsolutePath());
                            StringBuilder sb7 = new StringBuilder();
                            int i15 = AbstractC1100e.f4916a;
                            C1102g c1102g2 = AbstractC1099d.f4915a;
                            String absolutePath3 = file10.getAbsolutePath();
                            Charset charset2 = StandardCharsets.UTF_8;
                            c1102g2.getClass();
                            AbstractC10219p abstractC10219pMo2764a2 = c1102g2.mo2764a();
                            abstractC10219pMo2764a2.mo2763c(absolutePath3.toString().getBytes(charset2));
                            sb7.append(abstractC10219pMo2764a2.mo2761a());
                            sb7.append("/");
                            sb7.append(length);
                            string2 = sb7.toString();
                            String absolutePath4 = file10.getAbsolutePath();
                            ContentValues contentValues6 = new ContentValues();
                            contentValues6.put("hash", string2);
                            contentValues6.put("path", absolutePath4);
                            Long lValueOf2 = Long.valueOf(length);
                            str3 = IParameterKey.SIZE;
                            contentValues6.put(str3, lValueOf2);
                            Log.m6504d("SaveFileTask", "insertNondestructiveTable result : " + context.getContentResolver().insert(saveFileTask.f15461a, contentValues6));
                            ReEditData reEditData2 = new ReEditData();
                            reEditData2.f15457a = file10.getAbsolutePath();
                            jSONObject = new JSONObject();
                            jSONObject.put("mCenterX", clipInfo.f15446c);
                            jSONObject.put("mCenterY", clipInfo.f15447d);
                            jSONObject.put("mWidth", clipInfo.f15444a);
                            jSONObject.put("mHeight", clipInfo.f15445b);
                            string3 = jSONObject.toString();
                            reEditData2.f15458b = string3;
                            reEditData2.f15459c = SemSystemProperties.get("ro.build.version.sep");
                            reEditData2.f15460d = z13;
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("originalPath", reEditData2.f15457a);
                            jSONObject3.put("clipInfoValue", reEditData2.f15458b);
                            jSONObject3.put("isNotReEdit", reEditData2.f15460d);
                            jSONObject3.put("sepVersion", reEditData2.f15459c);
                            string4 = jSONObject3.toString();
                            if (string4 != null) {
                                ImageUtils.m6465b(2977, saveFileTask.f15467g, "PhotoEditor_Re_Edit_Data", string4);
                                ImageUtils.m6465b(2977, saveFileTask.f15467g, "Original_Path_Hash_Key", string2);
                            }
                        }
                        C2paEmbedder.m6447b(context, fileInfo.f15474a, C2paProvenance.SCREEN_WRITE);
                        r11.put(str3, Long.valueOf(file6.length()));
                        MediaSaveUtil.m6425h(context, contentResolver, r11, saveFileTask.f15470j, fileInfo.f15474a);
                        OnDemandScreenshotWorker.f16944g.getClass();
                        OnDemandScreenshotWorker.Companion.m8033a(context);
                        str2 = fileInfo.f15474a;
                    } else {
                        saveFileTask = this;
                    }
                    str3 = IParameterKey.SIZE;
                    C2paEmbedder.m6447b(context, fileInfo.f15474a, C2paProvenance.SCREEN_WRITE);
                    r11.put(str3, Long.valueOf(file6.length()));
                    MediaSaveUtil.m6425h(context, contentResolver, r11, saveFileTask.f15470j, fileInfo.f15474a);
                    OnDemandScreenshotWorker.f16944g.getClass();
                    OnDemandScreenshotWorker.Companion.m8033a(context);
                    str2 = fileInfo.f15474a;
                } else {
                    saveFileTask = this;
                    contentResolver.delete(uriM6426i, null, null);
                    str2 = null;
                }
            }
        }
        saveFileTask.f15465e = str2;
        if (str2 != null) {
            return Boolean.TRUE;
        }
        Log.m6501a("SaveFileTask", " StrokeMgrAsyncTask doInBackground - fail to save stroke data to gallery DB because mSaveFilePath is null");
        return Boolean.FALSE;
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Boolean bool) {
        String str;
        Boolean bool2 = bool;
        super.onPostExecute(bool2);
        Log.m6501a("SaveFileTask", "onPostExecute enter");
        int i11 = 3;
        if (bool2.booleanValue()) {
            Log.m6501a("SaveFileTask", "saved to gallery done");
            String str2 = this.f15465e;
            Bitmap bitmap = this.f15463c;
            Context context = this.f15462b;
            int i12 = this.f15464d;
            if (i12 == 3 || i12 == 4) {
                new FlashAnnotateNotification(context).m6547c(bitmap, MediaUtils.m6431a(str2), str2, 5757, false, new ArrayList());
            } else if (i12 == 2) {
                SmartSelectNotification smartSelectNotification = new SmartSelectNotification(context);
                if (this.f15468h) {
                    bitmap = null;
                }
                smartSelectNotification.m6554d(bitmap, MediaUtils.m6431a(str2), str2);
            } else if (i12 != 1 || (str = this.f15466f) == null || str.contains("cache")) {
                new FlashAnnotateNotification(context).m6547c(bitmap, MediaUtils.m6431a(str2), str2, 5757, false, new ArrayList());
            } else {
                new ScreenshotNotification(context).m6547c(bitmap, MediaUtils.m6431a(str2), str2, 5758, false, new ArrayList());
            }
        }
        C0254l c0254l = this.f15471k;
        String str3 = this.f15465e;
        boolean zBooleanValue = bool2.booleanValue();
        ScreenWriterActivity screenWriterActivity = (ScreenWriterActivity) c0254l.f754b;
        boolean z9 = ScreenWriterActivity.f15264M3;
        if (zBooleanValue) {
            screenWriterActivity.m7470H(true);
            new Thread(new RunnableC0129f(i11, screenWriterActivity, str3)).start();
        }
        screenWriterActivity.m7491m(true, null);
    }
}
