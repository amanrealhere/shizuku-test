package com.samsung.android.app.smartcapture.baseutil.scrollcapture.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Environment;
import com.samsung.android.app.smartcapture.baseutil.image.BitmapEncoder;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
public abstract class DebugImageFileUtil {

    /* JADX INFO: renamed from: a */
    public static String f13360a;

    /* JADX INFO: renamed from: a */
    public static void m6603a() {
        f13360a = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date(System.currentTimeMillis()));
    }

    /* JADX INFO: renamed from: b */
    public static void m6604b(Context context, Bitmap bitmap, String str) {
        if (f13360a == null) {
            m6603a();
        }
        String absolutePath = Environment.getExternalStoragePublicDirectory("_Debug").getAbsolutePath();
        File file = new File(absolutePath);
        if (file.exists()) {
            Log.m6501a("DebugImageFileUtil", absolutePath + " is existed");
        } else if (!file.mkdir()) {
            Log.m6502b("DebugImageFileUtil", absolutePath + " is not maked.");
        }
        String str2 = new SimpleDateFormat("HHmmss").format(new Date(System.currentTimeMillis()));
        String str3 = f13360a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(absolutePath);
        sb2.append("/");
        sb2.append(str3);
        sb2.append("/");
        sb2.append(str2);
        BitmapEncoder.Result resultM6442b = new BitmapEncoder(context).m6442b(null, bitmap, AbstractC6317a.m14170n(sb2, "_", str, ".png"));
        if (resultM6442b.m6444a()) {
            return;
        }
        Log.m6502b("BitmapEncoder", "encode : Encoding failed. e=" + resultM6442b.f13118a);
    }

    /* JADX INFO: renamed from: c */
    public static void m6605c(String str, String str2) {
        if (f13360a == null) {
            m6603a();
        }
        String absolutePath = Environment.getExternalStoragePublicDirectory("_Debug").getAbsolutePath();
        File file = new File(absolutePath);
        if (file.exists()) {
            Log.m6501a("DebugImageFileUtil", absolutePath + " is existed");
        } else if (!file.mkdir()) {
            Log.m6502b("DebugImageFileUtil", absolutePath + " is not maked.");
        }
        File file2 = new File(absolutePath, f13360a);
        if (file2.exists()) {
            Log.m6501a("DebugImageFileUtil", file2 + " is existed");
        } else if (!file2.mkdir()) {
            Log.m6502b("DebugImageFileUtil", file2 + " is not maked.");
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(absolutePath + "/" + f13360a + "/" + str2 + ".txt", "rw");
            try {
                randomAccessFile.seek(randomAccessFile.length());
                randomAccessFile.write(str.getBytes(StandardCharsets.UTF_8));
                randomAccessFile.close();
            } catch (Throwable th2) {
                try {
                    randomAccessFile.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (IOException e2) {
            Log.m6503c("DebugImageFileUtil", "", e2);
        }
    }
}
