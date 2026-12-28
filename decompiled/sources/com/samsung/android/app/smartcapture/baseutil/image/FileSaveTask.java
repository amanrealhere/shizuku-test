package com.samsung.android.app.smartcapture.baseutil.image;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.samsung.android.app.smartcapture.baseutil.content.SmartClipDataExtractor;
import com.samsung.android.app.smartcapture.baseutil.file.FileStream;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.file.MediaSaveUtil;
import com.samsung.android.app.smartcapture.baseutil.file.MediaUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p566xx.AbstractC12165o;
import p578y9.AbstractC12417gd;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/image/FileSaveTask;", "", "Companion", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public class FileSaveTask {

    /* JADX INFO: renamed from: a */
    public final String f13128a;

    /* JADX INFO: renamed from: b */
    public final Bitmap f13129b;

    /* JADX INFO: renamed from: c */
    public final SmartClipDataExtractor.WebData f13130c;

    /* JADX INFO: renamed from: e */
    public ImageFileManager.PrepareListener f13132e;

    /* JADX INFO: renamed from: f */
    public C2paProvenance f13133f = C2paProvenance.SCREENSHOT;

    /* JADX INFO: renamed from: d */
    public int f13131d = 0;

    @Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/image/FileSaveTask$Companion;", "", "<init>", "()V", "TAG", "", "STATE_PENDING", "", "STATE_SAVING", "STATE_SAVED", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public FileSaveTask(String str, Bitmap bitmap, SmartClipDataExtractor.WebData webData) {
        this.f13128a = str;
        this.f13129b = bitmap;
        this.f13130c = webData;
    }

    /* JADX INFO: renamed from: a */
    public void mo6458a(Context context) {
        FileUtils.m6407i(context, getF13128a());
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public String getF13128a() {
        return this.f13128a;
    }

    /* JADX INFO: renamed from: c */
    public void mo6460c() {
    }

    /* JADX INFO: renamed from: d */
    public void mo6461d(Context context, ImageFileManager.PrepareListener prepareListener) {
        this.f13132e = prepareListener;
        int i11 = this.f13131d;
        Bitmap bitmap = this.f13129b;
        if (i11 == 2) {
            prepareListener.mo388g(new BitmapEncoder.Result(), getF13128a(), bitmap);
            return;
        }
        this.f13131d = 1;
        AbstractC6405j.m14275c(context);
        final Context applicationContext = context.getApplicationContext();
        AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
        AbstractC6405j.m14275c(bitmap);
        final String f13128a = getF13128a();
        AbstractC6405j.m14275c(f13128a);
        final FileSaveTask$prepare$1 fileSaveTask$prepare$1 = new FileSaveTask$prepare$1(this);
        long jCurrentTimeMillis = System.currentTimeMillis();
        FileUtils.m6408j(new File(f13128a).getParent());
        final ContentResolver contentResolver = applicationContext.getContentResolver();
        String name = new File(f13128a).getName();
        AbstractC6405j.m14275c(name);
        String strSubstring = name.substring(0, AbstractC12165o.m21651F(name, '.', 0, 6));
        AbstractC6405j.m14277e(strSubstring, "substring(...)");
        String strM6431a = MediaUtils.m6431a(f13128a);
        try {
            final ContentValues contentValues = new ContentValues();
            contentValues.put("title", strSubstring);
            contentValues.put("_display_name", name);
            contentValues.put(IParameterKey.DATE_TAKEN, Long.valueOf(jCurrentTimeMillis));
            long j11 = 1000;
            contentValues.put("date_added", Long.valueOf(jCurrentTimeMillis / j11));
            contentValues.put(IParameterKey.DATE_MODIFIED, Long.valueOf(jCurrentTimeMillis / j11));
            contentValues.put(IParameterKey.MIME_TYPE, strM6431a);
            contentValues.put(IParameterKey.SRC_WIDTH, Integer.valueOf(bitmap.getWidth()));
            contentValues.put(IParameterKey.SRC_HEIGHT, Integer.valueOf(bitmap.getHeight()));
            contentValues.put(IParameterKey.SIZE, Long.valueOf(new File(f13128a).length()));
            contentValues.put("media_type", (Integer) 1);
            contentValues.put("is_pending", (Integer) 1);
            Uri uriM6432b = MediaUtils.m6432b(applicationContext, f13128a);
            if (uriM6432b == null) {
                uriM6432b = MediaSaveUtil.m6426i(applicationContext, contentValues);
            }
            Log.m6504d("FileSaveTask", "savedUri : " + uriM6432b);
            final Uri uri = uriM6432b;
            new BitmapEncoder(applicationContext).m6441a(uri, f13128a, bitmap, new BitmapEncoder.Listener() { // from class: com.samsung.android.app.smartcapture.baseutil.image.FileSaveTask$saveBitmap$1
                @Override // com.samsung.android.app.smartcapture.baseutil.image.BitmapEncoder.Listener
                /* JADX INFO: renamed from: a */
                public final void mo6443a(final BitmapEncoder.Transaction transaction, final BitmapEncoder.Result result) {
                    boolean z9;
                    final Context context2 = applicationContext;
                    AbstractC6405j.m14278f(transaction, "transaction");
                    AbstractC6405j.m14278f(result, "result");
                    final String strM6445a = transaction.m6445a();
                    boolean zM6444a = result.m6444a();
                    final FileSaveTask$prepare$1 fileSaveTask$prepare$2 = fileSaveTask$prepare$1;
                    if (zM6444a) {
                        final Bitmap bitmap2 = transaction.f13119a.f13114c;
                        if (bitmap2 != null) {
                            Uri uri2 = uri;
                            if (uri2 != null) {
                                try {
                                    FileStream fileStream = new FileStream(context2, uri2, null);
                                    try {
                                        FileOutputStream fileOutputStream = fileStream.f13103b;
                                        try {
                                            AbstractC6405j.m14276d(fileOutputStream, "null cannot be cast to non-null type java.io.FileOutputStream");
                                            fileOutputStream.getChannel().position(0L);
                                            ParcelFileDescriptor parcelFileDescriptor = fileStream.f13102a;
                                            AbstractC6405j.m14277e(parcelFileDescriptor, "getParcelFileDescriptor(...)");
                                            ImageUtils.m6467d(parcelFileDescriptor, "Screenshot", context2);
                                            fileOutputStream.close();
                                            fileStream.close();
                                        } catch (Throwable th2) {
                                            try {
                                                throw th2;
                                            } catch (Throwable th3) {
                                                AbstractC12417gd.m21935a(fileOutputStream, th2);
                                                throw th3;
                                            }
                                        }
                                    } catch (Throwable th4) {
                                        try {
                                            throw th4;
                                        } catch (Throwable th5) {
                                            AbstractC12417gd.m21935a(fileStream, th4);
                                            throw th5;
                                        }
                                    }
                                } catch (IOException e2) {
                                    Log.m6503c("FileSaveTask", "saveBitmap", e2);
                                } catch (NullPointerException e11) {
                                    Log.m6503c("FileSaveTask", "saveBitmap", e11);
                                }
                                Uri uri3 = uri;
                                Uri uri4 = MediaUtils.f13108a;
                                try {
                                    Cursor cursorQuery = context2.getContentResolver().query(uri3, new String[]{"_id"}, null, null, null);
                                    z9 = cursorQuery != null;
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                } catch (Exception e12) {
                                    Log.m6503c("MediaUtils", "doesImageExist() : ", e12);
                                    z9 = false;
                                }
                                final ContentValues contentValues2 = contentValues;
                                if (z9) {
                                    contentValues2.put("is_pending", (Integer) 0);
                                    MediaSaveUtil.m6430m(context2, uri2, contentValues2);
                                }
                                final boolean z11 = z9;
                                final Uri uri5 = uri;
                                final ContentResolver contentResolver2 = contentResolver;
                                final FileSaveTask fileSaveTask = this;
                                final String str = f13128a;
                                Runnable runnable = new Runnable() { // from class: ui.d
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        if (z11) {
                                            Context context3 = context2;
                                            Uri uri6 = uri5;
                                            String str2 = strM6445a;
                                            MediaSaveUtil.m6429l(context3, uri6, str2);
                                            Long lValueOf = Long.valueOf(new File(str2).length());
                                            ContentValues contentValues3 = contentValues2;
                                            contentValues3.put(IParameterKey.SIZE, lValueOf);
                                            MediaSaveUtil.m6425h(context3.getApplicationContext(), contentResolver2, contentValues3, fileSaveTask.f13130c, str);
                                        }
                                        bitmap2.recycle();
                                        fileSaveTask$prepare$2.mo6443a(transaction, result);
                                    }
                                };
                                C2paProvenance c2paProvenance = fileSaveTask.f13133f;
                                if (c2paProvenance == null || !z11) {
                                    runnable.run();
                                    return;
                                } else {
                                    C2paEmbedder.m6449e(context2, str, c2paProvenance, runnable);
                                    return;
                                }
                            }
                            bitmap2.recycle();
                        } else {
                            Log.m6502b("FileSaveTask", "saveBitmap : Bitmap is null!");
                        }
                    } else {
                        Log.m6502b("FileSaveTask", "saveScrollCapturedImage : Failed to save image file! - " + strM6445a);
                    }
                    fileSaveTask$prepare$2.mo6443a(transaction, result);
                }
            });
        } catch (Exception e2) {
            Log.m6502b("FileSaveTask", e2.toString());
        }
    }
}
