package com.samsung.android.app.smartcapture.baseutil.file;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.Flushable;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class FileStream implements Closeable, Flushable {

    /* JADX INFO: renamed from: a */
    public final ParcelFileDescriptor f13102a;

    /* JADX INFO: renamed from: b */
    public final FileOutputStream f13103b;

    public FileStream(Context context, Uri uri, String str) throws FileNotFoundException {
        if (uri == null) {
            Log.m6504d("FileStream", "imageUri is null");
            this.f13103b = new FileOutputStream(str);
            this.f13102a = ParcelFileDescriptor.open(new File(str), 805306368);
        } else {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "w");
            this.f13102a = parcelFileDescriptorOpenFileDescriptor;
            if (parcelFileDescriptorOpenFileDescriptor != null) {
                this.f13103b = new FileOutputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        ParcelFileDescriptor parcelFileDescriptor = this.f13102a;
        if (parcelFileDescriptor != null) {
            parcelFileDescriptor.close();
        }
        FileOutputStream fileOutputStream = this.f13103b;
        if (fileOutputStream != null) {
            fileOutputStream.close();
        }
    }

    @Override // java.io.Flushable
    public final void flush() throws IOException {
        FileOutputStream fileOutputStream = this.f13103b;
        if (fileOutputStream != null) {
            fileOutputStream.flush();
        }
    }

    public FileStream(File file) {
        this.f13103b = new FileOutputStream(file);
        this.f13102a = ParcelFileDescriptor.open(file, 805306368);
    }
}
