package com.samsung.android.aidrawing.imagen.utils;

import android.content.Context;
import android.graphics.Bitmap;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/utils/FileUtils;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class FileUtils {

    /* JADX INFO: renamed from: a */
    public static final FileUtils f9329a = new FileUtils();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f9330b;

    static {
        Logger.f8663a.getClass();
        f9330b = Logger.Companion.m4849a("FileUtils");
    }

    private FileUtils() {
    }

    /* JADX INFO: renamed from: a */
    public static File m4984a(Context context, Bitmap bitmap, String str, String fileName) throws IOException {
        LoggerBase loggerBase = f9330b;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(fileName, "fileName");
        try {
            File file = new File(context.getCacheDir(), fileName);
            file.createNewFile();
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmap.compress(str.equals("image/jpg") ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            fileOutputStream.close();
            return file;
        } catch (FileNotFoundException e2) {
            loggerBase.m4852c("saveBitmapToCache : " + e2, new Object[0]);
            return null;
        } catch (IOException e11) {
            loggerBase.m4852c("saveBitmapToCache : " + e11, new Object[0]);
            return null;
        }
    }
}
