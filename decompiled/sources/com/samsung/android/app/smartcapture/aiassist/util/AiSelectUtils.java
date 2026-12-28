package com.samsung.android.app.smartcapture.aiassist.util;

import android.graphics.Rect;
import android.os.Environment;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
public abstract class AiSelectUtils {
    /* JADX INFO: renamed from: a */
    public static void m6070a(Rect rect) {
        m6071b(rect.left + ArcCommonLog.TAG_COMMA + rect.top + ArcCommonLog.TAG_COMMA + rect.right + ArcCommonLog.TAG_COMMA + rect.bottom, "RectLog.txt");
    }

    /* JADX INFO: renamed from: b */
    public static void m6071b(String str, String str2) {
        if (!"mounted".equals(Environment.getExternalStorageState()) || "mounted_ro".equals(Environment.getExternalStorageState())) {
            Log.m6502b("AiSelectUtils", "saveTextToFile(): Fail");
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), str2));
            try {
                fileOutputStream.write(str.getBytes(StandardCharsets.UTF_8));
                fileOutputStream.close();
            } catch (Throwable th2) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (IOException e2) {
            Log.m6502b("AiSelectUtils", "saveTextToFile(): File error = " + e2);
        }
        Log.m6504d("AiSelectUtils", "saveTextToFile(): Finish");
    }
}
