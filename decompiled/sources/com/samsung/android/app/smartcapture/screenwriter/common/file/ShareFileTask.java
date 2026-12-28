package com.samsung.android.app.smartcapture.screenwriter.common.file;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import ck.C1706a;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.file.MediaUtils;
import com.samsung.android.app.smartcapture.baseutil.image.C2paEmbedder;
import com.samsung.android.app.smartcapture.baseutil.image.C2paProvenance;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.pkg.ShareUtils;
import com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity;
import com.samsung.android.app.smartcapture.screenwriter.utils.GifUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p005a4.C0091c;
import p014aj.C0265c;
import p257k3.AbstractC6317a;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
public class ShareFileTask extends AsyncTask {

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ int f15479k = 0;

    /* JADX INFO: renamed from: a */
    public Uri f15480a;

    /* JADX INFO: renamed from: b */
    public final View f15481b;

    /* JADX INFO: renamed from: c */
    public final ScreenWriterActivity f15482c;

    /* JADX INFO: renamed from: d */
    public final boolean f15483d;

    /* JADX INFO: renamed from: e */
    public final boolean f15484e;

    /* JADX INFO: renamed from: f */
    public boolean f15485f = false;

    /* JADX INFO: renamed from: g */
    public File f15486g;

    /* JADX INFO: renamed from: h */
    public final String f15487h;

    /* JADX INFO: renamed from: i */
    public final Bitmap f15488i;

    /* JADX INFO: renamed from: j */
    public int f15489j;

    public ShareFileTask(ScreenWriterActivity screenWriterActivity, View view, boolean z9, boolean z11, String str, Bitmap bitmap) {
        this.f15482c = screenWriterActivity;
        this.f15481b = view;
        this.f15483d = z9;
        this.f15484e = z11;
        this.f15487h = str;
        this.f15488i = bitmap;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x0121 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x0150 A[EXC_TOP_SPLITTER, PHI: r6 r9
      0x0150: PHI (r6v18 android.net.Uri) = (r6v17 android.net.Uri), (r6v22 android.net.Uri) binds: [B:77:0x0188, B:65:0x014e] A[DONT_GENERATE, DONT_INLINE]
      0x0150: PHI (r9v4 ??) = (r9v3 ??), (r9v13 ??) binds: [B:77:0x0188, B:65:0x014e] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x024a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x010d A[Catch: all -> 0x00e6, IOException -> 0x00eb, TryCatch #2 {all -> 0x00e6, blocks: (B:35:0x00e0, B:50:0x010d, B:52:0x0116, B:54:0x0121, B:70:0x015d, B:48:0x0106), top: B:115:0x00d2 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0116 A[Catch: all -> 0x00e6, IOException -> 0x00eb, TRY_LEAVE, TryCatch #2 {all -> 0x00e6, blocks: (B:35:0x00e0, B:50:0x010d, B:52:0x0116, B:54:0x0121, B:70:0x015d, B:48:0x0106), top: B:115:0x00d2 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0129  */
    /* JADX WARN: Code duplicated, block: B:95:0x020c A[Catch: Exception -> 0x01ba, TRY_LEAVE, TryCatch #1 {Exception -> 0x01ba, blocks: (B:80:0x0197, B:82:0x01a2, B:85:0x01a9, B:87:0x01b5, B:91:0x01be, B:93:0x01c4, B:94:0x01ca, B:90:0x01bc, B:95:0x020c), top: B:114:0x0197 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:95:0x020c, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r9v9 */
    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) throws Throwable {
        ?? r11;
        boolean z9;
        String strM19441g;
        Bitmap.CompressFormat compressFormat;
        File file;
        boolean zM7585b;
        Throwable th2;
        Uri uriM6435e;
        String path;
        File file2;
        boolean zCompress;
        FileOutputStream fileOutputStream;
        ?? r5 = 0;
        Bitmap bitmap = this.f15488i;
        if (bitmap != null) {
            File file3 = this.f15486g;
            ScreenWriterActivity screenWriterActivity = this.f15482c;
            try {
                try {
                    try {
                        try {
                            if (file3 == null || !file3.exists()) {
                                Log.m6501a("ShareFileTask", "createTempFolder");
                                File cacheDir = screenWriterActivity.getCacheDir();
                                if (cacheDir != null) {
                                    File file4 = new File(cacheDir.getAbsolutePath() + File.separator + Environment.DIRECTORY_PICTURES);
                                    this.f15486g = file4;
                                    if (!file4.exists() && !this.f15486g.mkdirs()) {
                                        Log.m6502b("ShareFileTask", "Default Save Path Creation Error");
                                    }
                                    this.f15480a = uriM6435e;
                                    return null;
                                }
                                Log.m6502b("ShareFileTask", "Failed to get cache directory. Cannot create temp folder.");
                            }
                            if (!this.f15485f) {
                                if (z9) {
                                    zM7585b = GifUtil.m7585b(bitmap, r11, strM19441g);
                                    r11 = 0;
                                } else {
                                    FileOutputStream fileOutputStream2 = new FileOutputStream(strM19441g);
                                    zCompress = bitmap.compress(compressFormat, 100, fileOutputStream2);
                                    fileOutputStream = fileOutputStream2;
                                }
                                if (r11 != 0) {
                                    r11.flush();
                                    r11.close();
                                    r11 = 0;
                                }
                                if (zM7585b) {
                                    C2paEmbedder.m6447b(screenWriterActivity, strM19441g, C2paProvenance.SCREEN_WRITE);
                                    uriM6435e = MediaUtils.m6435e(screenWriterActivity, file);
                                    if (uriM6435e == null) {
                                        try {
                                            Log.m6501a("ShareFileTask", "getShareImagePath : ShareImageUri is null");
                                        } catch (IOException e2) {
                                            e = e2;
                                            Log.m6502b("ShareFileTask", e.toString());
                                            if (!zM7585b && file.exists() && !file.delete()) {
                                                Log.m6502b("ShareFileTask", "getShareImagePath() : " + file.getAbsolutePath() + " failed to delete imageFile");
                                            }
                                            if (r11 != 0) {
                                                try {
                                                    r11.close();
                                                } catch (IOException e11) {
                                                    Log.m6502b("ShareFileTask", e11.toString());
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    uriM6435e = null;
                                }
                                if (!zM7585b && file.exists() && !file.delete()) {
                                    Log.m6502b("ShareFileTask", "getShareImagePath() : " + file.getAbsolutePath() + " failed to delete imageFile");
                                }
                                if (r11 != 0) {
                                    r11.close();
                                }
                                path = this.f15486g.getPath();
                                file2 = new File(path);
                                if (file2.exists() || !file2.isDirectory()) {
                                    Log.m6501a("ShareFileTask", "Directory does not exist or is not a directory: " + path);
                                } else {
                                    File[] fileArrListFiles = file2.listFiles(new C1706a(0));
                                    List listAsList = fileArrListFiles != null ? Arrays.asList(fileArrListFiles) : Collections.EMPTY_LIST;
                                    if (listAsList.isEmpty()) {
                                        Log.m6501a("ShareFileTask", "No ai_select_for_sharing files found");
                                    } else {
                                        Log.m6501a("ShareFileTask", "Found " + listAsList.size() + " ai_select_for_sharing files, kept 3 most recent, deleted " + ((int) listAsList.stream().sorted(new C0091c(4)).skip(3).filter(new C0265c(1)).count()) + " file(s)");
                                    }
                                }
                                this.f15480a = uriM6435e;
                                return null;
                            }
                            Log.m6501a("ShareFileTask", "set extension as PNG regardless of its preview mode");
                            FileOutputStream fileOutputStream3 = new FileOutputStream(strM19441g);
                            zCompress = bitmap.compress(compressFormat, 100, fileOutputStream3);
                            fileOutputStream = fileOutputStream3;
                            zM7585b = zCompress;
                            r11 = fileOutputStream;
                            if (r11 != 0) {
                                r11.flush();
                                r11.close();
                                r11 = 0;
                            }
                            if (zM7585b) {
                                C2paEmbedder.m6447b(screenWriterActivity, strM19441g, C2paProvenance.SCREEN_WRITE);
                                uriM6435e = MediaUtils.m6435e(screenWriterActivity, file);
                                if (uriM6435e == null) {
                                    Log.m6501a("ShareFileTask", "getShareImagePath : ShareImageUri is null");
                                }
                            } else {
                                uriM6435e = null;
                            }
                            if (!zM7585b) {
                                Log.m6502b("ShareFileTask", "getShareImagePath() : " + file.getAbsolutePath() + " failed to delete imageFile");
                            }
                            if (r11 != 0) {
                                r11.close();
                            }
                        } catch (IOException e12) {
                            e = e12;
                            uriM6435e = null;
                        }
                    } catch (Throwable th3) {
                        th2 = th3;
                        r5 = r11;
                        if (!zM7585b && file.exists() && !file.delete()) {
                            Log.m6502b("ShareFileTask", "getShareImagePath() : " + file.getAbsolutePath() + " failed to delete imageFile");
                        }
                        if (r5 != 0) {
                            throw th2;
                        }
                        try {
                            r5.close();
                            throw th2;
                        } catch (IOException e13) {
                            Log.m6502b("ShareFileTask", e13.toString());
                            throw th2;
                        }
                    }
                } catch (IOException e14) {
                    e = e14;
                    uriM6435e = null;
                    r11 = 0;
                } catch (Throwable th4) {
                    th2 = th4;
                    if (!zM7585b) {
                        Log.m6502b("ShareFileTask", "getShareImagePath() : " + file.getAbsolutePath() + " failed to delete imageFile");
                    }
                    if (r5 != 0) {
                        throw th2;
                    }
                    r5.close();
                    throw th2;
                }
                file2 = new File(path);
                if (file2.exists()) {
                    Log.m6501a("ShareFileTask", "Directory does not exist or is not a directory: " + path);
                } else {
                    Log.m6501a("ShareFileTask", "Directory does not exist or is not a directory: " + path);
                }
            } catch (Exception e15) {
                AbstractC6317a.m14175s(e15, "Error deleting old ai_select_for_sharing files: ", "ShareFileTask");
            }
            String str = this.f15486g.getPath() + "/screenwriter_temp_" + System.currentTimeMillis();
            boolean z11 = this.f15485f;
            r11 = this.f15487h;
            z9 = this.f15483d;
            if (z11) {
                Log.m6501a("ShareFileTask", "set extension as PNG regardless of its preview mode");
                strM19441g = str + ".png";
                compressFormat = Bitmap.CompressFormat.PNG;
            } else if (z9) {
                strM19441g = AbstractC10177l0.m19441g(str, ".gif");
                compressFormat = null;
            } else if (this.f15484e || (r11 != 0 && r11.endsWith(".png"))) {
                strM19441g = AbstractC10177l0.m19441g(str, ".png");
                compressFormat = Bitmap.CompressFormat.PNG;
            } else {
                strM19441g = AbstractC10177l0.m19441g(str, ".jpg");
                compressFormat = Bitmap.CompressFormat.JPEG;
            }
            file = new File(strM19441g);
            zM7585b = false;
            path = this.f15486g.getPath();
            this.f15480a = uriM6435e;
            return null;
        }
        Log.m6502b("ShareFileTask", "mSharedBitmap is null.");
        uriM6435e = null;
        this.f15480a = uriM6435e;
        return null;
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        super.onPostExecute(obj);
        View view = this.f15481b;
        if (view != null) {
            view.setVisibility(8);
        }
        if (this.f15480a == null) {
            Log.m6502b("ShareFileTask", "ShareTask : mSavedUri is null.");
            return;
        }
        File file = this.f15486g;
        if (file != null && !file.delete()) {
            Log.m6502b("ShareFileTask", "onPostExecute() : " + this.f15486g.getAbsolutePath() + " failed to delete temp folder");
        }
        boolean z9 = this.f15485f;
        String str = this.f15487h;
        String str2 = "image/png";
        if (!z9) {
            if (this.f15483d) {
                str2 = "image/gif";
            } else if (!this.f15484e && (str == null || !str.endsWith(".png"))) {
                str2 = "image/jpeg";
            }
        }
        Uri uri = this.f15480a;
        ShareUtils.f13322a.getClass();
        Intent intentM6562b = ShareUtils.Companion.m6562b(uri, str2, 268435459);
        ScreenWriterActivity screenWriterActivity = this.f15482c;
        if (!DeviceUtils.m6303a0(screenWriterActivity)) {
            intentM6562b.putExtra("more_actions_quick_connect", 1);
        }
        Bundle bundle = new Bundle();
        bundle.putString("originalImageFilePath", str);
        bundle.putInt("origin", this.f15489j);
        screenWriterActivity.startActivity(ShareUtils.Companion.m6561a(intentM6562b, null, "flash_annotate", bundle, FileUtils.m6411m(screenWriterActivity, this.f15480a)));
    }

    @Override // android.os.AsyncTask
    public final void onPreExecute() {
        super.onPreExecute();
        View view = this.f15481b;
        if (view != null) {
            view.setVisibility(0);
        }
    }
}
