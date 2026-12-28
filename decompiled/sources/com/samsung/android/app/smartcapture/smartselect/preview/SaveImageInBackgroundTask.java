package com.samsung.android.app.smartcapture.smartselect.preview;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Process;
import com.samsung.android.app.smartcapture.baseutil.content.SmartClipDataExtractor;
import com.samsung.android.app.smartcapture.baseutil.file.FileStream;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.file.MediaSaveUtil;
import com.samsung.android.app.smartcapture.baseutil.image.C2paEmbedder;
import com.samsung.android.app.smartcapture.baseutil.image.C2paProvenance;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.notification.SmartSelectNotification;
import com.samsung.android.app.smartcapture.baseutil.setting.SmartCaptureConstants;
import com.samsung.android.app.smartcapture.baseutil.view.CaptureUtils;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import p265kk.C6370f;

/* JADX INFO: loaded from: classes.dex */
class SaveImageInBackgroundTask extends AsyncTask<SaveImageInBackgroundData, Void, SaveImageInBackgroundData> {

    /* JADX INFO: renamed from: a */
    public Context f15994a;

    /* JADX INFO: renamed from: b */
    public String f15995b;

    /* JADX INFO: renamed from: c */
    public String f15996c;

    /* JADX INFO: renamed from: d */
    public C6370f f15997d;

    /* JADX WARN: Code duplicated, block: B:104:0x01d1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x019a A[Catch: IOException -> 0x019e, TRY_ENTER, TRY_LEAVE, TryCatch #19 {IOException -> 0x019e, blocks: (B:72:0x019a, B:91:0x01c9), top: B:113:0x0041 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x01c9 A[Catch: IOException -> 0x019e, TRY_ENTER, TRY_LEAVE, TryCatch #19 {IOException -> 0x019e, blocks: (B:72:0x019a, B:91:0x01c9), top: B:113:0x0041 }] */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0056, code lost:
    
        if (r14.mkdirs() == false) goto L13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0, types: [com.samsung.android.app.smartcapture.smartselect.preview.SaveImageInBackgroundData[]] */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v10 */
    /* JADX WARN: Type inference failed for: r19v11 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    @Override // android.os.AsyncTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final SaveImageInBackgroundData doInBackground(SaveImageInBackgroundData[] saveImageInBackgroundDataArr) throws Throwable {
        String str;
        ?? r11;
        Throwable th2;
        ?? r12;
        boolean zCompress;
        Object obj;
        Throwable th3;
        SaveImageInBackgroundData[] saveImageInBackgroundDataArr2 = (SaveImageInBackgroundData[]) saveImageInBackgroundDataArr;
        ?? r13 = 0;
        r13 = 0;
        r13 = 0;
        r13 = 0;
        if (saveImageInBackgroundDataArr2.length == 1) {
            Process.setThreadPriority(-2);
            SaveImageInBackgroundData saveImageInBackgroundData = saveImageInBackgroundDataArr2[0];
            this.f15994a = saveImageInBackgroundData.f15989a;
            Bitmap bitmap = saveImageInBackgroundData.f15990b;
            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
            this.f15996c = "image/png";
            SmartClipDataExtractor.WebData webData = saveImageInBackgroundData.f15993e;
            Bitmap.CompressFormat compressFormat2 = Bitmap.CompressFormat.JPEG;
            if (compressFormat2.equals(saveImageInBackgroundData.f15991c)) {
                this.f15996c = "image/jpeg";
                str = ".jpg";
                compressFormat = compressFormat2;
            } else {
                str = ".png";
            }
            try {
                try {
                    try {
                        String strM6422e = MediaSaveUtil.m6422e(this.f15994a);
                        File file = new File(strM6422e);
                        if (file.exists()) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            saveImageInBackgroundDataArr = 0;
                            try {
                                Long lValueOf = Long.valueOf(jCurrentTimeMillis);
                                try {
                                    try {
                                        saveImageInBackgroundDataArr2 = saveImageInBackgroundDataArr2;
                                        try {
                                            String strM6412n = FileUtils.m6412n(jCurrentTimeMillis, SmartCaptureConstants.f13410b, saveImageInBackgroundDataArr2[0].f15992d);
                                            String str2 = strM6412n + str;
                                            this.f15995b = strM6422e + File.separator + str2;
                                            try {
                                                try {
                                                    ContentResolver contentResolver = this.f15994a.getContentResolver();
                                                    ContentValues contentValues = new ContentValues();
                                                    contentValues.put("title", strM6412n);
                                                    contentValues.put("_display_name", str2);
                                                    contentValues.put(IParameterKey.DATE_TAKEN, lValueOf);
                                                    contentValues.put(IParameterKey.MIME_TYPE, this.f15996c);
                                                    contentValues.put("media_type", (Integer) 1);
                                                    contentValues.put("is_pending", (Integer) 1);
                                                    Uri uriM6426i = MediaSaveUtil.m6426i(this.f15994a, contentValues);
                                                    Log.m6504d("SaveImageInBackgroundTaskSvc", "imageUri : " + uriM6426i);
                                                    try {
                                                        try {
                                                            FileStream fileStream = new FileStream(this.f15994a, uriM6426i, null);
                                                            try {
                                                                FileOutputStream fileOutputStream = fileStream.f13103b;
                                                                try {
                                                                    if (bitmap == null || fileOutputStream == null) {
                                                                        Log.m6502b("SaveImageInBackgroundTaskSvc", "output stream or bitmap is null");
                                                                        zCompress = false;
                                                                    } else {
                                                                        zCompress = bitmap.compress(compressFormat, 100, fileOutputStream);
                                                                    }
                                                                    Log.m6501a("SaveImageInBackgroundTaskSvc", "isImageCompressed : " + zCompress);
                                                                    if (zCompress) {
                                                                        fileOutputStream.getChannel().position(0L);
                                                                        ImageUtils.m6480q(fileStream, bitmap.getWidth(), bitmap.getHeight(), jCurrentTimeMillis);
                                                                        ImageUtils.m6467d(fileStream.f13102a, "Smart select", this.f15994a);
                                                                    }
                                                                    if (fileOutputStream != null) {
                                                                        fileOutputStream.close();
                                                                    }
                                                                    fileStream.close();
                                                                    obj = fileOutputStream;
                                                                } catch (Throwable th4) {
                                                                    th3 = th4;
                                                                    try {
                                                                        fileStream.close();
                                                                        throw th3;
                                                                    } catch (Throwable th5) {
                                                                        th3.addSuppressed(th5);
                                                                        throw th3;
                                                                    }
                                                                }
                                                            } catch (Throwable th6) {
                                                                th3 = th6;
                                                            }
                                                        } catch (IOException | NullPointerException e2) {
                                                            e = e2;
                                                            Log.m6502b("SaveImageInBackgroundTaskSvc", e.toString());
                                                            zCompress = false;
                                                            obj = str2;
                                                        }
                                                    } catch (IOException | NullPointerException e11) {
                                                        e = e11;
                                                        str2 = null;
                                                        Log.m6502b("SaveImageInBackgroundTaskSvc", e.toString());
                                                        zCompress = false;
                                                        obj = str2;
                                                    } catch (Exception e12) {
                                                        e = e12;
                                                        r13 = 0;
                                                        try {
                                                            Log.m6502b("SaveImageInBackgroundTaskSvc", e.toString());
                                                            r12 = r13;
                                                            if (r12 != 0) {
                                                                r12.close();
                                                                saveImageInBackgroundDataArr = 0;
                                                            }
                                                        } catch (Exception e13) {
                                                            e = e13;
                                                            Log.m6502b("SaveImageInBackgroundTaskSvc", e.toString());
                                                            if (r13 != 0) {
                                                                r13.close();
                                                                saveImageInBackgroundDataArr = saveImageInBackgroundDataArr;
                                                            }
                                                            return saveImageInBackgroundDataArr2[saveImageInBackgroundDataArr];
                                                        }
                                                        return saveImageInBackgroundDataArr2[saveImageInBackgroundDataArr];
                                                    } catch (Throwable th7) {
                                                        th2 = th7;
                                                        r11 = 0;
                                                        if (r11 == 0) {
                                                            throw th2;
                                                        }
                                                        r11.close();
                                                        throw th2;
                                                    }
                                                    if (zCompress) {
                                                        ContentValues contentValues2 = new ContentValues();
                                                        contentValues2.put("is_pending", (Integer) 0);
                                                        contentResolver.update(uriM6426i, contentValues2, null, null);
                                                        C2paEmbedder.m6447b(this.f15994a, this.f15995b, C2paProvenance.SMART_SELECT);
                                                        MediaSaveUtil.m6425h(this.f15994a, contentResolver, contentValues, webData, this.f15995b);
                                                        r12 = obj;
                                                    } else {
                                                        contentResolver.delete(uriM6426i, null, null);
                                                        r12 = obj;
                                                    }
                                                } catch (Exception e14) {
                                                    e = e14;
                                                    r13 = 0;
                                                }
                                            } catch (Exception e15) {
                                                e = e15;
                                                r13 = str2;
                                            } catch (Throwable th8) {
                                                th2 = th8;
                                                r11 = str2;
                                            }
                                            if (r12 != 0) {
                                                r12.close();
                                                saveImageInBackgroundDataArr = 0;
                                            }
                                        } catch (Exception e16) {
                                            e = e16;
                                            r13 = 0;
                                            Log.m6502b("SaveImageInBackgroundTaskSvc", e.toString());
                                            if (r13 != 0) {
                                                r13.close();
                                                saveImageInBackgroundDataArr = saveImageInBackgroundDataArr;
                                            }
                                            return saveImageInBackgroundDataArr2[saveImageInBackgroundDataArr];
                                        }
                                    } catch (Exception e17) {
                                        e = e17;
                                        saveImageInBackgroundDataArr2 = saveImageInBackgroundDataArr2;
                                    }
                                } catch (Throwable th9) {
                                    th2 = th9;
                                    r11 = 0;
                                }
                            } catch (Exception e18) {
                                e = e18;
                                saveImageInBackgroundDataArr = 0;
                                Log.m6502b("SaveImageInBackgroundTaskSvc", e.toString());
                                if (r13 != 0) {
                                    r13.close();
                                    saveImageInBackgroundDataArr = saveImageInBackgroundDataArr;
                                }
                                return saveImageInBackgroundDataArr2[saveImageInBackgroundDataArr];
                            }
                        } else {
                            try {
                                try {
                                } catch (Exception e19) {
                                    e = e19;
                                    saveImageInBackgroundDataArr2 = saveImageInBackgroundDataArr2;
                                    saveImageInBackgroundDataArr = 0;
                                    Log.m6502b("SaveImageInBackgroundTaskSvc", e.toString());
                                    if (r13 != 0) {
                                        r13.close();
                                        saveImageInBackgroundDataArr = saveImageInBackgroundDataArr;
                                    }
                                    return saveImageInBackgroundDataArr2[saveImageInBackgroundDataArr];
                                }
                            } catch (Throwable th10) {
                                th = th10;
                                th2 = th;
                                r11 = r13;
                                if (r11 == 0) {
                                    throw th2;
                                }
                                try {
                                    r11.close();
                                    throw th2;
                                } catch (IOException e21) {
                                    Log.m6502b("SaveImageInBackgroundTaskSvc", e21.toString());
                                    throw th2;
                                }
                            }
                        }
                    } catch (Throwable th11) {
                        th = th11;
                        th2 = th;
                        r11 = r13;
                        if (r11 == 0) {
                            throw th2;
                        }
                        r11.close();
                        throw th2;
                    }
                } catch (Exception e22) {
                    e = e22;
                    saveImageInBackgroundDataArr = 0;
                }
            } catch (IOException e23) {
                Log.m6502b("SaveImageInBackgroundTaskSvc", e23.toString());
            }
            return saveImageInBackgroundDataArr2[saveImageInBackgroundDataArr];
        }
        return null;
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(SaveImageInBackgroundData saveImageInBackgroundData) {
        new SmartSelectNotification(this.f15994a).m6554d(saveImageInBackgroundData.f15990b, this.f15996c, this.f15995b);
        C6370f c6370f = this.f15997d;
        if (c6370f != null) {
            String str = this.f15995b;
            ShapePreviewActivity shapePreviewActivity = c6370f.f28086a;
            int i11 = ShapePreviewActivity.f16024W3;
            if (str == null) {
                Log.m6504d("PreviewActivity", "addImageToClipboard() imageFilePath is null.");
            } else {
                CaptureUtils.m6722g(shapePreviewActivity.f15934a, str, true);
            }
        }
    }
}
