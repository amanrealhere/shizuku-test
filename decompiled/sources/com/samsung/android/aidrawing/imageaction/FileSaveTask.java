package com.samsung.android.aidrawing.imageaction;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.provider.Settings;
import android.widget.Toast;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.common.rune.AiDrawingRune;
import com.samsung.android.aidrawing.common.utils.ChnWatermarkUtil;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.image.C2paEmbedder;
import com.samsung.android.app.smartcapture.baseutil.image.C2paProvenance;
import com.samsung.android.livetranslation.text.RunnableC2794a;
import com.samsung.android.media.SemExtendedFormat;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import java.io.File;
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
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p415r4.C8844g;
import p474u9.AbstractC10177l0;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12417gd;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imageaction/FileSaveTask;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class FileSaveTask {

    /* JADX INFO: renamed from: a */
    public final Context f8949a;

    /* JADX INFO: renamed from: b */
    public final Bitmap f8950b;

    /* JADX INFO: renamed from: c */
    public final String f8951c;

    /* JADX INFO: renamed from: d */
    public final String f8952d;

    /* JADX INFO: renamed from: e */
    public final LoggerBase f8953e;

    /* JADX INFO: renamed from: f */
    public String f8954f;

    /* JADX INFO: renamed from: g */
    public final String f8955g;

    /* JADX INFO: renamed from: h */
    public final String f8956h;

    /* JADX INFO: renamed from: i */
    public final String f8957i;

    /* JADX INFO: renamed from: j */
    public final String f8958j;

    /* JADX INFO: renamed from: k */
    public final String f8959k;

    /* JADX INFO: renamed from: l */
    public final int f8960l;

    /* JADX INFO: renamed from: m */
    public final String f8961m;

    /* JADX INFO: renamed from: n */
    public String f8962n;

    /* JADX INFO: renamed from: o */
    public String f8963o;

    public FileSaveTask(Context context, Bitmap bitmap, String str, String str2) {
        AbstractC6405j.m14278f(context, "context");
        this.f8949a = context;
        this.f8950b = bitmap;
        this.f8951c = str;
        this.f8952d = str2;
        Logger.f8663a.getClass();
        this.f8953e = Logger.Companion.m4849a("FileSaveTask");
        this.f8955g = "storage";
        this.f8956h = "external_primary:DCIM/Sketch to image";
        this.f8957i = "aidrawing_current_save_dir";
        this.f8958j = "external_primary";
        this.f8959k = ":";
        this.f8960l = 3473;
        this.f8961m = "PEg_Info";
    }

    /* JADX WARN: Code duplicated, block: B:107:0x029c  */
    /* JADX WARN: Code duplicated, block: B:108:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:109:0x02c2 A[PHI: r1
      0x02c2: PHI (r1v1 com.samsung.android.aidrawing.imageaction.FileSaveTask) = 
      (r1v0 com.samsung.android.aidrawing.imageaction.FileSaveTask)
      (r1v4 com.samsung.android.aidrawing.imageaction.FileSaveTask)
     binds: [B:44:0x01cd, B:107:0x029c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:112:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:114:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:116:0x02da A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:121:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:123:0x030c  */
    /* JADX WARN: Code duplicated, block: B:134:0x01d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:39:0x0107  */
    /* JADX WARN: Code duplicated, block: B:42:0x0190  */
    /* JADX WARN: Code duplicated, block: B:45:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:52:0x0203 A[Catch: all -> 0x023b, TRY_LEAVE, TryCatch #17 {all -> 0x023b, blocks: (B:50:0x01e2, B:52:0x0203), top: B:142:0x01e2 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x023d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0262  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    /* JADX INFO: renamed from: a */
    public final void m4930a(boolean z9) throws Exception {
        FileInfo fileInfo;
        Uri uriWithAppendedPath;
        ContentValues contentValues;
        Bitmap bitmap;
        String str;
        Uri uriInsert;
        boolean zCompress;
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        Throwable th2;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        Throwable th3;
        File file;
        Charset charset;
        FileSaveTask fileSaveTask = this;
        ContentResolver contentResolver = null;
        File file2 = new File(fileSaveTask.m4931b());
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        String path = file2.getPath();
        String str2 = File.separator;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(path);
        sb2.append(str2);
        String str3 = fileSaveTask.f8951c;
        sb2.append(str3);
        sb2.append(".jpg");
        String string = sb2.toString();
        String strM19441g = AbstractC10177l0.m19441g(str3, ".jpg");
        String str4 = null;
        if (file2.exists() || file2.mkdirs()) {
            FileInfo fileInfo2 = new FileInfo();
            fileInfo2.f8944a = string;
            fileInfo2.f8945b = str3;
            fileInfo2.f8946c = compressFormat;
            fileInfo2.f8947d = strM19441g;
            fileInfo2.f8948e = System.currentTimeMillis();
            fileInfo = fileInfo2;
        } else {
            fileInfo = null;
        }
        Context context = fileSaveTask.f8949a;
        LoggerBase loggerBase = fileSaveTask.f8953e;
        if (fileInfo == null) {
            loggerBase.m4850a("saveSrcImageToGallery() FileInfo is null", new Object[0]);
        } else {
            ContentResolver contentResolver2 = context.getContentResolver();
            String str5 = fileInfo.f8944a;
            AbstractC6405j.m14275c(str5);
            String strSubstring = str5.substring(AbstractC12165o.m21650E(0, 6, str5, "/") + 1);
            AbstractC6405j.m14277e(strSubstring, "substring(...)");
            try {
                ContentResolver contentResolver3 = context.getContentResolver();
                Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                Cursor cursorQuery = contentResolver3.query(uri, new String[]{"_id"}, "_display_name=?", new String[]{strSubstring}, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            int i11 = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("_id"));
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(i11);
                            uriWithAppendedPath = Uri.withAppendedPath(uri, sb3.toString());
                        } else {
                            uriWithAppendedPath = null;
                        }
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            AbstractC12417gd.m21935a(cursorQuery, th4);
                            throw th5;
                        }
                    }
                } else {
                    uriWithAppendedPath = null;
                }
                try {
                    AbstractC12417gd.m21935a(cursorQuery, null);
                } catch (SQLiteDatabaseCorruptException e2) {
                    e = e2;
                    loggerBase.m4852c("getImageContentUri : " + e, new Object[0]);
                } catch (IllegalArgumentException e11) {
                    e = e11;
                    loggerBase.m4852c("getImageContentUri : " + e, new Object[0]);
                }
            } catch (SQLiteDatabaseCorruptException e12) {
                e = e12;
                uriWithAppendedPath = null;
                loggerBase.m4852c("getImageContentUri : " + e, new Object[0]);
                if (uriWithAppendedPath != null) {
                    contentResolver2.delete(uriWithAppendedPath, null, null);
                }
                String str6 = fileInfo.f8944a;
                AbstractC6405j.m14275c(str6);
                File file3 = new File(str6);
                contentValues = new ContentValues();
                contentValues.put(IParameterKey.SIZE, Long.valueOf(file3.length()));
                contentValues.put("title", fileInfo.f8945b);
                contentValues.put("_display_name", fileInfo.f8947d);
                contentValues.put(IParameterKey.DATE_TAKEN, Long.valueOf(fileInfo.f8948e));
                long j11 = 1000;
                contentValues.put("date_added", Long.valueOf(fileInfo.f8948e / j11));
                contentValues.put(IParameterKey.DATE_MODIFIED, Long.valueOf(fileInfo.f8948e / j11));
                bitmap = fileSaveTask.f8950b;
                AbstractC6405j.m14275c(bitmap);
                contentValues.put(IParameterKey.SRC_WIDTH, Integer.valueOf(bitmap.getWidth()));
                contentValues.put(IParameterKey.SRC_HEIGHT, Integer.valueOf(bitmap.getHeight()));
                contentValues.put("media_type", (Integer) 1);
                contentValues.put("is_pending", (Integer) 1);
                str = fileSaveTask.f8963o;
                AbstractC6405j.m14275c(str);
                if (str.length() == 0) {
                    str = File.separator;
                }
                contentValues.put("relative_path", str);
                ContentResolver contentResolver4 = context.getContentResolver();
                String str7 = fileSaveTask.f8962n;
                AbstractC6405j.m14275c(str7);
                Locale locale = Locale.getDefault();
                AbstractC6405j.m14277e(locale, "getDefault(...)");
                String lowerCase = str7.toLowerCase(locale);
                AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
                uriInsert = contentResolver4.insert(MediaStore.Images.Media.getContentUri(lowerCase), contentValues);
                loggerBase.m4853d("imageUri : " + uriInsert, new Object[0]);
                if (uriInsert != null) {
                    try {
                        parcelFileDescriptorOpenFileDescriptor = contentResolver2.openFileDescriptor(uriInsert, "w");
                        try {
                            if (parcelFileDescriptorOpenFileDescriptor != null) {
                                try {
                                    try {
                                        fileOutputStream = new FileOutputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                                        try {
                                            Bitmap.CompressFormat compressFormat2 = fileInfo.f8946c;
                                            AbstractC6405j.m14275c(compressFormat2);
                                            zCompress = bitmap.compress(compressFormat2, 100, fileOutputStream);
                                            loggerBase.m4850a("saveInkSrcImageToGallery() isSuccess : " + zCompress, new Object[0]);
                                            if (zCompress) {
                                                try {
                                                    fileOutputStream.getChannel().position(0L);
                                                    parcelFileDescriptorOpenFileDescriptor = parcelFileDescriptorOpenFileDescriptor;
                                                    try {
                                                        try {
                                                            fileOutputStream2 = fileOutputStream;
                                                            fileSaveTask = this;
                                                            contentResolver = contentResolver2;
                                                            try {
                                                                fileSaveTask.m4932c(parcelFileDescriptorOpenFileDescriptor, bitmap.getWidth(), bitmap.getHeight(), fileInfo.f8948e);
                                                            } catch (Throwable th6) {
                                                                th = th6;
                                                                th3 = th;
                                                                try {
                                                                    throw th3;
                                                                } catch (Throwable th7) {
                                                                    AbstractC12417gd.m21935a(fileOutputStream2, th3);
                                                                    throw th7;
                                                                }
                                                            }
                                                        } catch (Throwable th8) {
                                                            th = th8;
                                                            fileOutputStream2 = fileOutputStream;
                                                            contentResolver = contentResolver2;
                                                            fileSaveTask = this;
                                                        }
                                                    } catch (Throwable th9) {
                                                        th = th9;
                                                        fileSaveTask = this;
                                                        contentResolver = contentResolver2;
                                                        fileOutputStream2 = fileOutputStream;
                                                        th3 = th;
                                                        throw th3;
                                                    }
                                                } catch (Throwable th10) {
                                                    th = th10;
                                                    fileSaveTask = this;
                                                    parcelFileDescriptorOpenFileDescriptor = parcelFileDescriptorOpenFileDescriptor;
                                                }
                                            } else {
                                                fileOutputStream2 = fileOutputStream;
                                                contentResolver = contentResolver2;
                                            }
                                            fileOutputStream2.close();
                                            parcelFileDescriptorOpenFileDescriptor.close();
                                        } catch (Throwable th11) {
                                            th = th11;
                                        }
                                    } catch (Throwable th12) {
                                        th = th12;
                                        th2 = th;
                                        try {
                                            throw th2;
                                        } catch (Throwable th13) {
                                            AbstractC12417gd.m21935a(parcelFileDescriptorOpenFileDescriptor, th2);
                                            throw th13;
                                        }
                                    }
                                } catch (Throwable th14) {
                                    th = th14;
                                    contentResolver = contentResolver2;
                                    th2 = th;
                                    throw th2;
                                }
                            } else {
                                contentResolver = contentResolver2;
                                zCompress = false;
                            }
                        } catch (IOException e13) {
                            e = e13;
                            loggerBase.m4852c("saveInkSrcImageToGallery " + e, new Object[0]);
                            zCompress = false;
                            if (zCompress) {
                                ContentValues contentValues2 = new ContentValues();
                                contentValues2.put("is_pending", (Integer) 0);
                                contentResolver.update(uriInsert, contentValues2, null, null);
                                String str8 = fileInfo.f8944a;
                                contentValues.put("is_pending", (Integer) 0);
                                contentValues.put("_data", str8);
                                contentResolver.insert(Uri.parse("content://secmedia/media"), contentValues);
                                str4 = fileInfo.f8944a;
                            } else {
                                contentResolver.delete(uriInsert, null, null);
                                str4 = null;
                            }
                            fileSaveTask.f8954f = str4;
                            if (str4 == null) {
                                loggerBase.m4850a("executeSaveFile() : fail to save stroke data to gallery DB because mSaveFilePath is null", new Object[0]);
                                return;
                            }
                            AiDrawingRune.f8676a.getClass();
                            if (AiDrawingRune.f8678c) {
                                ChnWatermarkUtil chnWatermarkUtil = ChnWatermarkUtil.f8704a;
                                File file4 = new File(fileSaveTask.f8954f);
                                chnWatermarkUtil.getClass();
                                ChnWatermarkUtil.m4879a(file4);
                            }
                            file = new File(fileSaveTask.f8954f);
                            if (z9) {
                                charset = StandardCharsets.UTF_8;
                                if (SemExtendedFormat.addData(file, fileSaveTask.f8961m, AbstractC8471a.m17564y(charset, "UTF_8", "Generated", charset, "getBytes(...)"), fileSaveTask.f8960l, 3) == 0) {
                                    loggerBase.m4853d("SefDataDebug", "Failed to add SEF Data");
                                }
                            }
                            C2paEmbedder.m6449e(context, fileSaveTask.f8954f, C2paProvenance.AI_DRAWING, new RunnableC2794a(9));
                            loggerBase.m4853d(AbstractC2834b.m8492i("executeSaveFile saveFilePath=", fileSaveTask.f8954f), new Object[0]);
                            Toast.makeText(context, context.getText(R.string.ai_drawing_saved_in_gallery_toast), 0).show();
                        } catch (NullPointerException e14) {
                            e = e14;
                            loggerBase.m4852c("saveInkSrcImageToGallery " + e, new Object[0]);
                            zCompress = false;
                            if (zCompress) {
                                ContentValues contentValues3 = new ContentValues();
                                contentValues3.put("is_pending", (Integer) 0);
                                contentResolver.update(uriInsert, contentValues3, null, null);
                                String str9 = fileInfo.f8944a;
                                contentValues.put("is_pending", (Integer) 0);
                                contentValues.put("_data", str9);
                                contentResolver.insert(Uri.parse("content://secmedia/media"), contentValues);
                                str4 = fileInfo.f8944a;
                            } else {
                                contentResolver.delete(uriInsert, null, null);
                                str4 = null;
                            }
                            fileSaveTask.f8954f = str4;
                            if (str4 == null) {
                                loggerBase.m4850a("executeSaveFile() : fail to save stroke data to gallery DB because mSaveFilePath is null", new Object[0]);
                                return;
                            }
                            AiDrawingRune.f8676a.getClass();
                            if (AiDrawingRune.f8678c) {
                                ChnWatermarkUtil chnWatermarkUtil2 = ChnWatermarkUtil.f8704a;
                                File file5 = new File(fileSaveTask.f8954f);
                                chnWatermarkUtil2.getClass();
                                ChnWatermarkUtil.m4879a(file5);
                            }
                            file = new File(fileSaveTask.f8954f);
                            if (z9) {
                                charset = StandardCharsets.UTF_8;
                                if (SemExtendedFormat.addData(file, fileSaveTask.f8961m, AbstractC8471a.m17564y(charset, "UTF_8", "Generated", charset, "getBytes(...)"), fileSaveTask.f8960l, 3) == 0) {
                                    loggerBase.m4853d("SefDataDebug", "Failed to add SEF Data");
                                }
                            }
                            C2paEmbedder.m6449e(context, fileSaveTask.f8954f, C2paProvenance.AI_DRAWING, new RunnableC2794a(9));
                            loggerBase.m4853d(AbstractC2834b.m8492i("executeSaveFile saveFilePath=", fileSaveTask.f8954f), new Object[0]);
                            Toast.makeText(context, context.getText(R.string.ai_drawing_saved_in_gallery_toast), 0).show();
                        }
                    } catch (IOException e15) {
                        e = e15;
                        contentResolver = contentResolver2;
                    } catch (NullPointerException e16) {
                        e = e16;
                        contentResolver = contentResolver2;
                    }
                    if (zCompress) {
                        ContentValues contentValues4 = new ContentValues();
                        contentValues4.put("is_pending", (Integer) 0);
                        contentResolver.update(uriInsert, contentValues4, null, null);
                        String str10 = fileInfo.f8944a;
                        contentValues.put("is_pending", (Integer) 0);
                        contentValues.put("_data", str10);
                        contentResolver.insert(Uri.parse("content://secmedia/media"), contentValues);
                        str4 = fileInfo.f8944a;
                    } else {
                        contentResolver.delete(uriInsert, null, null);
                        str4 = null;
                    }
                } else {
                    str4 = fileInfo.f8944a;
                }
                fileSaveTask.f8954f = str4;
                if (str4 == null) {
                    loggerBase.m4850a("executeSaveFile() : fail to save stroke data to gallery DB because mSaveFilePath is null", new Object[0]);
                    return;
                }
                AiDrawingRune.f8676a.getClass();
                if (AiDrawingRune.f8678c) {
                    ChnWatermarkUtil chnWatermarkUtil3 = ChnWatermarkUtil.f8704a;
                    File file6 = new File(fileSaveTask.f8954f);
                    chnWatermarkUtil3.getClass();
                    ChnWatermarkUtil.m4879a(file6);
                }
                file = new File(fileSaveTask.f8954f);
                if (z9) {
                    charset = StandardCharsets.UTF_8;
                    if (SemExtendedFormat.addData(file, fileSaveTask.f8961m, AbstractC8471a.m17564y(charset, "UTF_8", "Generated", charset, "getBytes(...)"), fileSaveTask.f8960l, 3) == 0) {
                        loggerBase.m4853d("SefDataDebug", "Failed to add SEF Data");
                    }
                }
                C2paEmbedder.m6449e(context, fileSaveTask.f8954f, C2paProvenance.AI_DRAWING, new RunnableC2794a(9));
                loggerBase.m4853d(AbstractC2834b.m8492i("executeSaveFile saveFilePath=", fileSaveTask.f8954f), new Object[0]);
                Toast.makeText(context, context.getText(R.string.ai_drawing_saved_in_gallery_toast), 0).show();
            } catch (IllegalArgumentException e17) {
                e = e17;
                uriWithAppendedPath = null;
                loggerBase.m4852c("getImageContentUri : " + e, new Object[0]);
                if (uriWithAppendedPath != null) {
                    contentResolver2.delete(uriWithAppendedPath, null, null);
                }
                String str11 = fileInfo.f8944a;
                AbstractC6405j.m14275c(str11);
                File file7 = new File(str11);
                contentValues = new ContentValues();
                contentValues.put(IParameterKey.SIZE, Long.valueOf(file7.length()));
                contentValues.put("title", fileInfo.f8945b);
                contentValues.put("_display_name", fileInfo.f8947d);
                contentValues.put(IParameterKey.DATE_TAKEN, Long.valueOf(fileInfo.f8948e));
                long j12 = 1000;
                contentValues.put("date_added", Long.valueOf(fileInfo.f8948e / j12));
                contentValues.put(IParameterKey.DATE_MODIFIED, Long.valueOf(fileInfo.f8948e / j12));
                bitmap = fileSaveTask.f8950b;
                AbstractC6405j.m14275c(bitmap);
                contentValues.put(IParameterKey.SRC_WIDTH, Integer.valueOf(bitmap.getWidth()));
                contentValues.put(IParameterKey.SRC_HEIGHT, Integer.valueOf(bitmap.getHeight()));
                contentValues.put("media_type", (Integer) 1);
                contentValues.put("is_pending", (Integer) 1);
                str = fileSaveTask.f8963o;
                AbstractC6405j.m14275c(str);
                if (str.length() == 0) {
                    str = File.separator;
                }
                contentValues.put("relative_path", str);
                ContentResolver contentResolver5 = context.getContentResolver();
                String str12 = fileSaveTask.f8962n;
                AbstractC6405j.m14275c(str12);
                Locale locale2 = Locale.getDefault();
                AbstractC6405j.m14277e(locale2, "getDefault(...)");
                String lowerCase2 = str12.toLowerCase(locale2);
                AbstractC6405j.m14277e(lowerCase2, "toLowerCase(...)");
                uriInsert = contentResolver5.insert(MediaStore.Images.Media.getContentUri(lowerCase2), contentValues);
                loggerBase.m4853d("imageUri : " + uriInsert, new Object[0]);
                if (uriInsert != null) {
                    parcelFileDescriptorOpenFileDescriptor = contentResolver2.openFileDescriptor(uriInsert, "w");
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        fileOutputStream = new FileOutputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                        Bitmap.CompressFormat compressFormat3 = fileInfo.f8946c;
                        AbstractC6405j.m14275c(compressFormat3);
                        zCompress = bitmap.compress(compressFormat3, 100, fileOutputStream);
                        loggerBase.m4850a("saveInkSrcImageToGallery() isSuccess : " + zCompress, new Object[0]);
                        if (zCompress) {
                            fileOutputStream.getChannel().position(0L);
                            parcelFileDescriptorOpenFileDescriptor = parcelFileDescriptorOpenFileDescriptor;
                            fileOutputStream2 = fileOutputStream;
                            fileSaveTask = this;
                            contentResolver = contentResolver2;
                            fileSaveTask.m4932c(parcelFileDescriptorOpenFileDescriptor, bitmap.getWidth(), bitmap.getHeight(), fileInfo.f8948e);
                        } else {
                            fileOutputStream2 = fileOutputStream;
                            contentResolver = contentResolver2;
                        }
                        fileOutputStream2.close();
                        parcelFileDescriptorOpenFileDescriptor.close();
                    } else {
                        contentResolver = contentResolver2;
                        zCompress = false;
                    }
                    if (zCompress) {
                        ContentValues contentValues5 = new ContentValues();
                        contentValues5.put("is_pending", (Integer) 0);
                        contentResolver.update(uriInsert, contentValues5, null, null);
                        String str13 = fileInfo.f8944a;
                        contentValues.put("is_pending", (Integer) 0);
                        contentValues.put("_data", str13);
                        contentResolver.insert(Uri.parse("content://secmedia/media"), contentValues);
                        str4 = fileInfo.f8944a;
                    } else {
                        contentResolver.delete(uriInsert, null, null);
                        str4 = null;
                    }
                } else {
                    str4 = fileInfo.f8944a;
                }
                fileSaveTask.f8954f = str4;
                if (str4 == null) {
                    loggerBase.m4850a("executeSaveFile() : fail to save stroke data to gallery DB because mSaveFilePath is null", new Object[0]);
                    return;
                }
                AiDrawingRune.f8676a.getClass();
                if (AiDrawingRune.f8678c) {
                    ChnWatermarkUtil chnWatermarkUtil4 = ChnWatermarkUtil.f8704a;
                    File file8 = new File(fileSaveTask.f8954f);
                    chnWatermarkUtil4.getClass();
                    ChnWatermarkUtil.m4879a(file8);
                }
                file = new File(fileSaveTask.f8954f);
                if (z9) {
                    charset = StandardCharsets.UTF_8;
                    if (SemExtendedFormat.addData(file, fileSaveTask.f8961m, AbstractC8471a.m17564y(charset, "UTF_8", "Generated", charset, "getBytes(...)"), fileSaveTask.f8960l, 3) == 0) {
                        loggerBase.m4853d("SefDataDebug", "Failed to add SEF Data");
                    }
                }
                C2paEmbedder.m6449e(context, fileSaveTask.f8954f, C2paProvenance.AI_DRAWING, new RunnableC2794a(9));
                loggerBase.m4853d(AbstractC2834b.m8492i("executeSaveFile saveFilePath=", fileSaveTask.f8954f), new Object[0]);
                Toast.makeText(context, context.getText(R.string.ai_drawing_saved_in_gallery_toast), 0).show();
            }
            if (uriWithAppendedPath != null) {
                contentResolver2.delete(uriWithAppendedPath, null, null);
            }
            String str14 = fileInfo.f8944a;
            AbstractC6405j.m14275c(str14);
            File file9 = new File(str14);
            contentValues = new ContentValues();
            contentValues.put(IParameterKey.SIZE, Long.valueOf(file9.length()));
            contentValues.put("title", fileInfo.f8945b);
            contentValues.put("_display_name", fileInfo.f8947d);
            contentValues.put(IParameterKey.DATE_TAKEN, Long.valueOf(fileInfo.f8948e));
            long j13 = 1000;
            contentValues.put("date_added", Long.valueOf(fileInfo.f8948e / j13));
            contentValues.put(IParameterKey.DATE_MODIFIED, Long.valueOf(fileInfo.f8948e / j13));
            bitmap = fileSaveTask.f8950b;
            AbstractC6405j.m14275c(bitmap);
            contentValues.put(IParameterKey.SRC_WIDTH, Integer.valueOf(bitmap.getWidth()));
            contentValues.put(IParameterKey.SRC_HEIGHT, Integer.valueOf(bitmap.getHeight()));
            contentValues.put("media_type", (Integer) 1);
            contentValues.put("is_pending", (Integer) 1);
            str = fileSaveTask.f8963o;
            AbstractC6405j.m14275c(str);
            if (str.length() == 0) {
                str = File.separator;
            }
            contentValues.put("relative_path", str);
            ContentResolver contentResolver6 = context.getContentResolver();
            String str15 = fileSaveTask.f8962n;
            AbstractC6405j.m14275c(str15);
            Locale locale3 = Locale.getDefault();
            AbstractC6405j.m14277e(locale3, "getDefault(...)");
            String lowerCase3 = str15.toLowerCase(locale3);
            AbstractC6405j.m14277e(lowerCase3, "toLowerCase(...)");
            uriInsert = contentResolver6.insert(MediaStore.Images.Media.getContentUri(lowerCase3), contentValues);
            loggerBase.m4853d("imageUri : " + uriInsert, new Object[0]);
            if (uriInsert != null) {
                parcelFileDescriptorOpenFileDescriptor = contentResolver2.openFileDescriptor(uriInsert, "w");
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    fileOutputStream = new FileOutputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    Bitmap.CompressFormat compressFormat4 = fileInfo.f8946c;
                    AbstractC6405j.m14275c(compressFormat4);
                    zCompress = bitmap.compress(compressFormat4, 100, fileOutputStream);
                    loggerBase.m4850a("saveInkSrcImageToGallery() isSuccess : " + zCompress, new Object[0]);
                    if (zCompress) {
                        fileOutputStream.getChannel().position(0L);
                        parcelFileDescriptorOpenFileDescriptor = parcelFileDescriptorOpenFileDescriptor;
                        fileOutputStream2 = fileOutputStream;
                        fileSaveTask = this;
                        contentResolver = contentResolver2;
                        fileSaveTask.m4932c(parcelFileDescriptorOpenFileDescriptor, bitmap.getWidth(), bitmap.getHeight(), fileInfo.f8948e);
                    } else {
                        fileOutputStream2 = fileOutputStream;
                        contentResolver = contentResolver2;
                    }
                    fileOutputStream2.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                } else {
                    contentResolver = contentResolver2;
                    zCompress = false;
                }
                if (zCompress) {
                    ContentValues contentValues6 = new ContentValues();
                    contentValues6.put("is_pending", (Integer) 0);
                    contentResolver.update(uriInsert, contentValues6, null, null);
                    String str16 = fileInfo.f8944a;
                    contentValues.put("is_pending", (Integer) 0);
                    contentValues.put("_data", str16);
                    contentResolver.insert(Uri.parse("content://secmedia/media"), contentValues);
                    str4 = fileInfo.f8944a;
                } else {
                    contentResolver.delete(uriInsert, null, null);
                    str4 = null;
                }
            } else {
                str4 = fileInfo.f8944a;
            }
        }
        fileSaveTask.f8954f = str4;
        if (str4 == null) {
            loggerBase.m4850a("executeSaveFile() : fail to save stroke data to gallery DB because mSaveFilePath is null", new Object[0]);
            return;
        }
        AiDrawingRune.f8676a.getClass();
        if (AiDrawingRune.f8678c && z9) {
            ChnWatermarkUtil chnWatermarkUtil5 = ChnWatermarkUtil.f8704a;
            File file10 = new File(fileSaveTask.f8954f);
            chnWatermarkUtil5.getClass();
            ChnWatermarkUtil.m4879a(file10);
        }
        file = new File(fileSaveTask.f8954f);
        if (z9) {
            charset = StandardCharsets.UTF_8;
            if (SemExtendedFormat.addData(file, fileSaveTask.f8961m, AbstractC8471a.m17564y(charset, "UTF_8", "Generated", charset, "getBytes(...)"), fileSaveTask.f8960l, 3) == 0) {
                loggerBase.m4853d("SefDataDebug", "Failed to add SEF Data");
            }
        }
        C2paEmbedder.m6449e(context, fileSaveTask.f8954f, C2paProvenance.AI_DRAWING, new RunnableC2794a(9));
        loggerBase.m4853d(AbstractC2834b.m8492i("executeSaveFile saveFilePath=", fileSaveTask.f8954f), new Object[0]);
        Toast.makeText(context, context.getText(R.string.ai_drawing_saved_in_gallery_toast), 0).show();
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0100  */
    /* JADX INFO: renamed from: b */
    public final String m4931b() throws IOException {
        String input;
        List listM15779i;
        Collection collectionM15755q0;
        String string;
        String str = this.f8957i;
        LoggerBase loggerBase = this.f8953e;
        Context context = this.f8949a;
        try {
            input = Settings.System.getString(context.getContentResolver(), str);
        } catch (Exception e2) {
            loggerBase.m4852c(AbstractC10177l0.m19440f(e2, "getScreenshotSaveInfoDB() Settings.System "), new Object[0]);
            input = null;
        }
        loggerBase.m4853d(AbstractC2834b.m8492i("getScreenshotSaveInfoDB() ", input), new Object[0]);
        String strM19442h = this.f8956h;
        String pattern = this.f8959k;
        if (input == null || !AbstractC12165o.m21672s(input, pattern, false)) {
            input = strM19442h;
        }
        AbstractC6405j.m14278f(pattern, "pattern");
        Pattern patternCompile = Pattern.compile(pattern);
        AbstractC6405j.m14277e(patternCompile, "compile(...)");
        AbstractC6405j.m14278f(input, "input");
        AbstractC12165o.m21658M(0);
        Matcher matcher = patternCompile.matcher(input);
        if (matcher.find()) {
            ArrayList arrayList = new ArrayList(10);
            int iEnd = 0;
            do {
                arrayList.add(input.subSequence(iEnd, matcher.start()).toString());
                iEnd = matcher.end();
            } while (matcher.find());
            arrayList.add(input.subSequence(iEnd, input.length()).toString());
            listM15779i = arrayList;
        } else {
            listM15779i = AbstractC7333p.m15779i(input.toString());
        }
        if (!listM15779i.isEmpty()) {
            ListIterator listIterator = listM15779i.listIterator(listM15779i.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    collectionM15755q0 = C7339v.f30921a;
                    break;
                }
                if (((String) listIterator.previous()).length() != 0) {
                    collectionM15755q0 = AbstractC7332o.m15755q0(listM15779i, listIterator.nextIndex() + 1);
                    break;
                }
            }
        } else {
            collectionM15755q0 = C7339v.f30921a;
            break;
        }
        String str2 = ((String[]) collectionM15755q0.toArray(new String[0]))[0];
        String str3 = this.f8958j;
        if (AbstractC6405j.m14274b(str2, str3)) {
            strM19442h = input;
        } else {
            Set<String> externalVolumeNames = MediaStore.getExternalVolumeNames(context);
            Locale locale = Locale.getDefault();
            AbstractC6405j.m14277e(locale, "getDefault(...)");
            String lowerCase = str2.toLowerCase(locale);
            AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
            if (externalVolumeNames.contains(lowerCase)) {
                strM19442h = input;
            } else {
                try {
                    Settings.System.putString(context.getContentResolver(), str, strM19442h);
                } catch (Exception e11) {
                    loggerBase.m4852c(AbstractC10177l0.m19440f(e11, "setScreenshotSaveInfoDB() Settings.System "), new Object[0]);
                }
            }
        }
        String str4 = this.f8952d;
        if (str4 != null) {
            strM19442h = AbstractC10177l0.m19442h(strM19442h, "/", str4);
        }
        List listM21661P = AbstractC12165o.m21661P(strM19442h, new String[]{pattern}, 6);
        this.f8962n = (String) listM21661P.get(0);
        this.f8963o = (String) listM21661P.get(1);
        if (AbstractC12172v.m21687h(this.f8962n, str3, false)) {
            string = Environment.getExternalStorageDirectory().toString();
            AbstractC6405j.m14275c(string);
        } else {
            String str5 = File.separator;
            string = str5 + this.f8955g + str5 + this.f8962n;
        }
        String str6 = this.f8963o;
        AbstractC6405j.m14275c(str6);
        return str6.length() > 0 ? AbstractC10177l0.m19442h(string, File.separator, this.f8963o) : string;
    }

    /* JADX INFO: renamed from: c */
    public final void m4932c(ParcelFileDescriptor parcelFileDescriptor, int i11, int i12, long j11) throws IOException {
        LoggerBase loggerBase = this.f8953e;
        try {
            C8844g c8844g = new C8844g(parcelFileDescriptor.getFileDescriptor());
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
            loggerBase.m4852c("ExifInterface exception: " + e2, new Object[0]);
        } catch (NullPointerException e11) {
            loggerBase.m4852c("ExifInterface exception: " + e11, new Object[0]);
        }
    }
}
