package com.samsung.android.app.smartcapture.screenwriter.capture;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.AsyncTask;
import android.os.Process;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
public class SaveImageInBackgroundTask extends AsyncTask<SaveImageInBackgroundData, Void, SaveImageInBackgroundData> {

    /* JADX INFO: renamed from: a */
    public final boolean f15432a;

    public SaveImageInBackgroundTask(Context context) {
        this.f15432a = ImageUtils.m6478o(context);
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x0104, code lost:
    
        if (r2 != null) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0106, code lost:
    
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0115, code lost:
    
        if (r2 != null) goto L49;
     */
    @Override // android.os.AsyncTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final SaveImageInBackgroundData doInBackground(SaveImageInBackgroundData[] saveImageInBackgroundDataArr) throws Throwable {
        String str;
        Bitmap.CompressFormat compressFormat;
        SaveImageInBackgroundData[] saveImageInBackgroundDataArr2 = saveImageInBackgroundDataArr;
        FileOutputStream fileOutputStream = null;
        if (saveImageInBackgroundDataArr2.length != 1) {
            return null;
        }
        Process.setThreadPriority(-2);
        SaveImageInBackgroundData saveImageInBackgroundData = saveImageInBackgroundDataArr2[0];
        Context context = saveImageInBackgroundData.f15426a;
        Bitmap bitmap = saveImageInBackgroundData.f15427b;
        File cacheDir = context != null ? context.getCacheDir() : null;
        if (cacheDir == null) {
            Log.m6502b("SaveImageInBackgroundTask", "doInBackground : failed to create cache directory");
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(cacheDir.getPath());
        try {
            try {
                try {
                    File file = new File(AbstractC0073a.m167s(sb2, File.separator, "Screenshots"));
                    if (!file.exists() && !file.mkdirs()) {
                        Log.m6502b("SaveImageInBackgroundTask", "doInBackground : make directory failed : " + file.getAbsolutePath());
                        return null;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (this.f15432a) {
                        str = ".png";
                        compressFormat = Bitmap.CompressFormat.PNG;
                    } else {
                        str = ".jpg";
                        compressFormat = Bitmap.CompressFormat.JPEG;
                    }
                    String strM6412n = FileUtils.m6412n(jCurrentTimeMillis, "Screenshot_%s_%s", saveImageInBackgroundDataArr2[0].f15431f);
                    File file2 = new File(file, strM6412n + str);
                    int i11 = 1;
                    while (file2.exists()) {
                        file2 = new File(file, strM6412n + "_" + i11 + str);
                        i11++;
                    }
                    String path = file2.getPath();
                    Log.m6501a("SaveImageInBackgroundTask", "imageFilePath : " + path);
                    FileOutputStream fileOutputStream2 = new FileOutputStream(path);
                    try {
                        bitmap.compress(compressFormat, 100, fileOutputStream2);
                        saveImageInBackgroundDataArr2[0].f15430e = path;
                        fileOutputStream2.flush();
                        fileOutputStream2.close();
                    } catch (FileNotFoundException e2) {
                        e = e2;
                        fileOutputStream = fileOutputStream2;
                        Log.m6502b("SaveImageInBackgroundTask", e.toString());
                        saveImageInBackgroundDataArr2[0].f15429d = 1;
                    } catch (IOException e11) {
                        e = e11;
                        fileOutputStream = fileOutputStream2;
                        Log.m6502b("SaveImageInBackgroundTask", e.toString());
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e12) {
                                Log.m6502b("SaveImageInBackgroundTask", e12.toString());
                            }
                        }
                        throw th;
                    }
                    return saveImageInBackgroundDataArr2[0];
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (FileNotFoundException e13) {
                e = e13;
            } catch (IOException e14) {
                e = e14;
            }
        } catch (IOException e15) {
            Log.m6502b("SaveImageInBackgroundTask", e15.toString());
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(SaveImageInBackgroundData saveImageInBackgroundData) {
        SaveImageInBackgroundData saveImageInBackgroundData2 = saveImageInBackgroundData;
        if (saveImageInBackgroundData2.f15429d != 1) {
            saveImageInBackgroundData2.f15428c.m575f(saveImageInBackgroundData2.f15430e);
        } else {
            saveImageInBackgroundData2.f15428c.m575f(null);
        }
    }
}
