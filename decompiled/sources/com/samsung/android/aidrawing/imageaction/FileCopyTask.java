package com.samsung.android.aidrawing.imageaction;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.core.content.FileProvider;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p474u9.AbstractC10177l0;
import p578y9.AbstractC12417gd;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imageaction/FileCopyTask;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class FileCopyTask {

    /* JADX INFO: renamed from: a */
    public final Context f8941a;

    /* JADX INFO: renamed from: b */
    public final Bitmap f8942b;

    /* JADX INFO: renamed from: c */
    public final LoggerBase f8943c;

    public FileCopyTask(Context context, Bitmap bitmap) {
        AbstractC6405j.m14278f(context, "context");
        this.f8941a = context;
        this.f8942b = bitmap;
        Logger.f8663a.getClass();
        this.f8943c = Logger.Companion.m4849a("FileCopyTask");
    }

    /* JADX INFO: renamed from: a */
    public final void m4929a() throws IOException {
        Uri uriM814d;
        Bitmap bitmap = this.f8942b;
        AbstractC6405j.m14275c(bitmap);
        Context context = this.f8941a;
        File file = new File(context.getFilesDir(), "AiDrawing");
        boolean zExists = file.exists();
        LoggerBase loggerBase = this.f8943c;
        if (zExists || file.mkdir()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    if (!file2.delete()) {
                        loggerBase.m4850a(AbstractC2834b.m8492i("Delete is failed, ", file2.getAbsolutePath()), new Object[0]);
                    }
                }
            }
            String absolutePath = new File(file, "CLIP_IMAGE.jpg").getAbsolutePath();
            File file3 = absolutePath != null ? new File(absolutePath) : null;
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file3);
                try {
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        AbstractC12417gd.m21935a(fileOutputStream, th2);
                        throw th3;
                    }
                }
            } catch (IllegalArgumentException unused) {
                loggerBase.m4852c("saveBitmap() fail to save bitmap to png by Illegal Arguments. ", new Object[0]);
                file3 = null;
            } catch (Exception e2) {
                loggerBase.m4852c(AbstractC10177l0.m19440f(e2, "saveBitmap() fail to save bitmap to png: "), new Object[0]);
                file3 = null;
            }
            AbstractC6405j.m14275c(file3);
            uriM814d = FileProvider.m814d(context, file3, context.getApplicationContext().getPackageName() + ".fileprovider");
        } else {
            loggerBase.m4850a(AbstractC2834b.m8492i("mkdir is failed, ", file.getAbsolutePath()), new Object[0]);
            uriM814d = null;
        }
        ClipData clipDataNewUri = ClipData.newUri(context.getContentResolver(), null, uriM814d);
        Object systemService = context.getSystemService("clipboard");
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setPrimaryClip(clipDataNewUri);
    }
}
