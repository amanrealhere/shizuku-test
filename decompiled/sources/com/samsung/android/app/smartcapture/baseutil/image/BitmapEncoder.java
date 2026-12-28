package com.samsung.android.app.smartcapture.baseutil.image;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Process;
import com.samsung.android.app.smartcapture.baseutil.file.FileStream;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Assert;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
public class BitmapEncoder {

    /* JADX INFO: renamed from: a */
    public final Context f13110a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f13111b = new ArrayList();

    public class EncodingTask extends AsyncTask<Void, Void, Result> {

        /* JADX INFO: renamed from: a */
        public final Uri f13112a;

        /* JADX INFO: renamed from: b */
        public final String f13113b;

        /* JADX INFO: renamed from: c */
        public final Bitmap f13114c;

        /* JADX INFO: renamed from: d */
        public final Listener f13115d;

        /* JADX INFO: renamed from: e */
        public Transaction f13116e;

        public EncodingTask(Uri uri, String str, Bitmap bitmap, Listener listener) {
            this.f13112a = uri;
            this.f13113b = str;
            this.f13114c = bitmap;
            this.f13115d = listener;
        }

        @Override // android.os.AsyncTask
        public final Result doInBackground(Void[] voidArr) {
            Result result;
            Result result2;
            Process.setThreadPriority(-2);
            Thread.currentThread().setName("BitmapEncoder");
            String str = this.f13113b;
            Bitmap bitmap = this.f13114c;
            if (bitmap != null && bitmap.isRecycled()) {
                return new Result(AbstractC2834b.m8492i("Recycled bitmap : ", str));
            }
            if (str != null) {
                result2 = BitmapEncoder.this.m6442b(this.f13112a, bitmap, str);
            } else {
                Log.m6501a("BitmapEncoder", "encodeBitmapToByteArray");
                if (bitmap == null) {
                    result2 = new Result("Empty bitmap");
                } else if (bitmap.isRecycled()) {
                    result2 = new Result("Recycled bitmap");
                } else {
                    new Result();
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            System.currentTimeMillis();
                            result = new Result("Unsupported encoding type : 0");
                            byteArrayOutputStream.close();
                        } catch (Throwable th2) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    } catch (Exception e2) {
                        Log.m6502b("BitmapEncoder", "encodeBitmapToByteArray : e = " + e2);
                        Log.m6502b("BitmapEncoder", e2.toString());
                        result = new Result(e2);
                        if (!result.m6444a()) {
                            Log.m6502b("BitmapEncoder", "encodeBitmapToByteArray : Encoding failed. " + result.f13118a);
                        }
                    }
                    result2 = result;
                }
            }
            if (!result2.m6444a()) {
                Log.m6502b("BitmapEncoder", "EncodingTask : Failed to save image file! - " + this.f13116e.m6445a() + " e=" + result2.f13118a);
            }
            return result2;
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(Result result) {
            Result result2 = result;
            super.onPostExecute(result2);
            this.f13116e.getClass();
            Listener listener = this.f13115d;
            if (listener != null) {
                listener.mo6443a(this.f13116e, result2);
            }
            ArrayList arrayList = BitmapEncoder.this.f13111b;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (((Transaction) arrayList.get(size)).f13119a == this) {
                    arrayList.remove(size);
                }
            }
        }

        @Override // android.os.AsyncTask
        public final void onPreExecute() {
            super.onPreExecute();
            Listener listener = this.f13115d;
            if (listener != null) {
                listener.getClass();
            }
        }
    }

    public static abstract class Listener {
        /* JADX INFO: renamed from: a */
        public abstract void mo6443a(Transaction transaction, Result result);
    }

    public static class Result {

        /* JADX INFO: renamed from: a */
        public final Exception f13118a;

        public Result() {
            this((Exception) null);
        }

        /* JADX INFO: renamed from: a */
        public final boolean m6444a() {
            return this.f13118a == null;
        }

        public Result(String str) {
            this(new RuntimeException(str));
        }

        public Result(Exception exc) {
            this.f13118a = exc;
        }
    }

    public static class Transaction {

        /* JADX INFO: renamed from: a */
        public final EncodingTask f13119a;

        public Transaction(EncodingTask encodingTask) {
            this.f13119a = encodingTask;
        }

        /* JADX INFO: renamed from: a */
        public final String m6445a() {
            EncodingTask encodingTask = this.f13119a;
            if (encodingTask != null) {
                return encodingTask.f13113b;
            }
            return null;
        }
    }

    public BitmapEncoder(Context context) {
        this.f13110a = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m6441a(Uri uri, String str, Bitmap bitmap, Listener listener) {
        EncodingTask encodingTask = new EncodingTask(uri, str, bitmap, listener);
        Transaction transaction = new Transaction(encodingTask);
        ArrayList arrayList = this.f13111b;
        arrayList.add(transaction);
        if (arrayList.size() > 1) {
            Log.m6501a("BitmapEncoder", "encodeAsync : Concurrent encoding task count = " + arrayList.size());
        }
        encodingTask.f13116e = transaction;
        encodingTask.execute(null);
    }

    /* JADX INFO: renamed from: b */
    public final Result m6442b(Uri uri, Bitmap bitmap, String str) {
        char c11;
        Bitmap.CompressFormat compressFormat;
        AbstractC0073a.m148D("encodeBitmapAsImageFile : Path = ", str, "BitmapEncoder");
        if (bitmap == null) {
            return new Result(AbstractC2834b.m8492i("Empty bitmap : ", str));
        }
        if (bitmap.isRecycled()) {
            return new Result(AbstractC2834b.m8492i("Recycled bitmap : ", str));
        }
        if (!FileUtils.m6408j(new File(str).getParent())) {
            return new Result(AbstractC2834b.m8492i("Could not create dest directory : ", str));
        }
        Result result = new Result();
        try {
            FileStream fileStream = new FileStream(this.f13110a, uri, str);
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Assert.m6495c(str);
                String lowerCase = str.toLowerCase();
                if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".jpeg")) {
                    c11 = 1;
                } else if (lowerCase.endsWith(".png")) {
                    c11 = 2;
                } else {
                    Assert.m6493a("Unsupported encoding format! ".concat(str));
                    c11 = 0;
                }
                if (c11 != 1) {
                    compressFormat = c11 != 2 ? null : Bitmap.CompressFormat.PNG;
                } else {
                    compressFormat = Bitmap.CompressFormat.JPEG;
                }
                if (compressFormat == null) {
                    Result result2 = new Result("Unsupported encoding type : ".concat(str));
                    fileStream.close();
                    return result2;
                }
                FileOutputStream fileOutputStream = fileStream.f13103b;
                if (fileOutputStream == null) {
                    Log.m6502b("BitmapEncoder", "output stream is null");
                } else if (bitmap.compress(compressFormat, 100, fileOutputStream)) {
                    Log.m6504d("BitmapEncoder", "encodeBitmapAsImageFile : Finished successfully. Elapsed = " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
                    fileOutputStream.getChannel().position(0L);
                    ImageUtils.m6480q(fileStream, bitmap.getWidth(), bitmap.getHeight(), jCurrentTimeMillis);
                } else {
                    Log.m6502b("BitmapEncoder", "encodeBitmapAsImageFile : Encoding failed!");
                    result = new Result("Internal encoding error");
                    FileUtils.m6404f(str);
                }
                fileStream.close();
                if (!result.m6444a()) {
                    Log.m6502b("BitmapEncoder", "encodeBitmapAsImageFile : Encoding failed. " + result.f13118a);
                }
                return result;
            } catch (Throwable th2) {
                try {
                    fileStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (IOException | NullPointerException e2) {
            Log.m6502b("BitmapEncoder", "encodeBitmapAsImageFile : e = " + e2);
            Log.m6502b("BitmapEncoder", e2.toString());
            result = new Result(e2);
        }
    }
}
