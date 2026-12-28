package com.samsung.android.app.smartcapture.screenwriter.common.file;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.os.AsyncTask;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class LoadFileTask extends AsyncTask {

    /* JADX INFO: renamed from: a */
    public String f15449a;

    /* JADX INFO: renamed from: b */
    public final boolean f15450b;

    /* JADX INFO: renamed from: c */
    public final boolean f15451c;

    /* JADX INFO: renamed from: d */
    public boolean f15452d;

    /* JADX INFO: renamed from: e */
    public Bitmap f15453e;

    /* JADX INFO: renamed from: f */
    public ColorSpace f15454f;

    /* JADX INFO: renamed from: g */
    public FileLoadInterface f15455g;

    /* JADX INFO: renamed from: h */
    public final File f15456h;

    public LoadFileTask(String str, File file, boolean z9, boolean z11) {
        Log.m6501a("LoadFileTask", "LoadFileTask:create LoadFileTask");
        this.f15449a = str;
        this.f15456h = file;
        this.f15450b = z9;
        this.f15451c = z11;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m7516a() {
        Log.m6501a("LoadFileTask", "isRunningLoadFileTask() mLoadFileTask.getStatus() : " + getStatus());
        return getStatus() == AsyncTask.Status.RUNNING;
    }

    /* JADX WARN: Code duplicated, block: B:116:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:117:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:119:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:122:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:123:0x01fa  */
    /* JADX WARN: Instruction removed from duplicated block: B:123:0x01fa, please report this as an issue */
    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        Bitmap bitmap;
        String path;
        int i11;
        ExifInterface exifInterface;
        Log.m6501a("LoadFileTask", "LoadFileTask:doInBackground()");
        if (!isCancelled()) {
            String str = this.f15449a;
            if (str == null || !this.f15451c) {
                bitmap = this.f15453e;
                if (bitmap != null) {
                    this.f15454f = bitmap.getColorSpace();
                } else if (this.f15449a != null) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFile(this.f15449a, options);
                    this.f15454f = options.outColorSpace;
                }
                if (this.f15453e == null) {
                    Log.m6501a("LoadFileTask", "LoadFileTask:doInBackground() mBitmap is null");
                } else {
                    Log.m6501a("LoadFileTask", "LoadFileTask:doInBackground() width = " + this.f15453e.getWidth() + ", height = " + this.f15453e.getHeight());
                }
            } else {
                if (this.f15450b || str.toLowerCase().endsWith(".gif") || this.f15449a.toLowerCase().endsWith(".agif") || this.f15449a.toLowerCase().endsWith(".wbmp")) {
                    Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(this.f15449a);
                    if (bitmapDecodeFile == null) {
                        path = null;
                    } else {
                        File file = new File(this.f15456h, "bgimage.jpg");
                        if (file.exists() && !file.delete()) {
                            Log.m6502b("LoadFileTask", "getConvertedImage() : " + file.getAbsolutePath() + " failed to delete imageFile");
                        }
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(file.getPath());
                            try {
                                if (bitmapDecodeFile.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream)) {
                                    bitmapDecodeFile.recycle();
                                    path = file.getPath();
                                    fileOutputStream.close();
                                } else {
                                    if (file.exists() && !file.delete()) {
                                        Log.m6502b("LoadFileTask", "getConvertedImage() : " + file.getAbsolutePath() + " failed to delete imageFile");
                                    }
                                    fileOutputStream.close();
                                    bitmapDecodeFile.recycle();
                                    path = null;
                                }
                            } catch (Throwable th2) {
                                try {
                                    fileOutputStream.close();
                                    throw th2;
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                    throw th2;
                                }
                            }
                        } catch (IOException e2) {
                            Log.m6503c("LoadFileTask", "getConvertedImage", e2);
                        }
                    }
                    this.f15449a = path;
                    if (path == null) {
                        Log.m6501a("LoadFileTask", "LoadFileTask:doInBackground() getConvertedImage is null");
                        return null;
                    }
                }
                if (!isCancelled()) {
                    try {
                        this.f15453e = BitmapFactory.decodeFile(this.f15449a, new BitmapFactory.Options());
                    } catch (OutOfMemoryError e11) {
                        Log.m6502b("LoadFileTask", "LoadFileTask:doInBackground() OutOfMemoryError, " + e11);
                        Bitmap bitmap2 = this.f15453e;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                            this.f15453e = null;
                        }
                        this.f15453e = BitmapFactory.decodeFile(this.f15449a, new BitmapFactory.Options());
                    }
                    if (!isCancelled()) {
                        String str2 = this.f15449a;
                        synchronized (LoadFileTask.class) {
                            i11 = 0;
                            if (str2 != null) {
                                try {
                                    exifInterface = new ExifInterface(str2);
                                } catch (IOException e12) {
                                    Log.m6502b("LoadFileTask", "cannot read exif");
                                    Log.m6502b("LoadFileTask", e12.toString());
                                    exifInterface = null;
                                }
                                if (exifInterface != null) {
                                    int attributeInt = exifInterface.getAttributeInt("Orientation", 0);
                                    if (attributeInt == 3) {
                                        i11 = 180;
                                    } else if (attributeInt == 6) {
                                        i11 = 90;
                                    } else if (attributeInt == 8) {
                                        i11 = 270;
                                    }
                                }
                            }
                        }
                        if (i11 > 0) {
                            Bitmap bitmap3 = this.f15453e;
                            synchronized (LoadFileTask.class) {
                                if (i11 != 0 && bitmap3 != null) {
                                    Matrix matrix = new Matrix();
                                    matrix.setRotate(i11, bitmap3.getWidth() / 2.0f, bitmap3.getHeight() / 2.0f);
                                    try {
                                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap3, 0, 0, bitmap3.getWidth(), bitmap3.getHeight(), matrix, true);
                                        if (!bitmap3.equals(bitmapCreateBitmap)) {
                                            bitmap3.recycle();
                                            bitmap3 = bitmapCreateBitmap;
                                        }
                                    } catch (OutOfMemoryError unused) {
                                        Log.m6501a("LoadFileTask", "GetRotatedBitmap() OutOfMemoryError occurred");
                                        this.f15453e = bitmap3;
                                    }
                                }
                            }
                            this.f15453e = bitmap3;
                        }
                        Bitmap bitmap4 = this.f15453e;
                        if (bitmap4 != null) {
                            this.f15452d = bitmap4.hasAlpha();
                        }
                        bitmap = this.f15453e;
                        if (bitmap != null) {
                            this.f15454f = bitmap.getColorSpace();
                        } else if (this.f15449a != null) {
                            BitmapFactory.Options options2 = new BitmapFactory.Options();
                            options2.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(this.f15449a, options2);
                            this.f15454f = options2.outColorSpace;
                        }
                        if (this.f15453e == null) {
                            Log.m6501a("LoadFileTask", "LoadFileTask:doInBackground() mBitmap is null");
                        } else {
                            Log.m6501a("LoadFileTask", "LoadFileTask:doInBackground() width = " + this.f15453e.getWidth() + ", height = " + this.f15453e.getHeight());
                        }
                    }
                }
            }
        }
        return null;
    }

    @Override // android.os.AsyncTask
    public final void onCancelled() {
        this.f15455g.mo7508a();
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        Log.m6501a("LoadFileTask", "LoadFileTask:onPostExecute()");
        super.onPostExecute(obj);
        this.f15455g.mo7509b(this.f15453e, this.f15452d, this.f15454f);
    }
}
