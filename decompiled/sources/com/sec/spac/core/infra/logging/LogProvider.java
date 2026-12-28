package com.sec.spac.core.infra.logging;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import kotlin.jvm.internal.AbstractC6405j;
import p099dq.AbstractC4012c;
import p376pp.C8243b;

/* JADX INFO: loaded from: classes2.dex */
public final class LogProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        AbstractC6405j.m14278f(uri, "uri");
        throw new UnsupportedOperationException("Delete operation is not supported");
    }

    @Override // android.content.ContentProvider
    public final void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        AbstractC4012c.m11453e("LogProvider", "dump is called");
        if (printWriter == null) {
            AbstractC4012c.m11453e("LogProvider", "writer is null");
            return;
        }
        printWriter.println("######### SPAC SDK Log #########");
        printWriter.println("######### DataStore #########");
        printWriter.println("######### EventLog #########");
        AbstractC4012c.m11453e("LogProvider", "dump is done");
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        AbstractC6405j.m14278f(uri, "uri");
        return "application/octet-stream";
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        AbstractC6405j.m14278f(uri, "uri");
        throw new UnsupportedOperationException("Insert operation is not supported");
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        AbstractC4012c.m11453e("LogProvider", "onCreate() is called");
        return true;
    }

    @Override // android.content.ContentProvider
    public final ParcelFileDescriptor openFile(Uri uri, String mode) throws FileNotFoundException {
        int i11;
        AbstractC6405j.m14278f(uri, "uri");
        AbstractC6405j.m14278f(mode, "mode");
        String path = uri.getPath();
        if (path == null) {
            throw new FileNotFoundException("Invalid URI path");
        }
        File file = new File(path);
        if (!file.exists()) {
            throw new FileNotFoundException(AbstractC2834b.m8492i("File does not exist: ", file.getAbsolutePath()));
        }
        int iHashCode = mode.hashCode();
        if (iHashCode == 114) {
            if (mode.equals("r")) {
                i11 = 268435456;
                return ParcelFileDescriptor.open(file, i11);
            }
            throw new C8243b("mode: ".concat(mode), 2, (byte) 0);
        }
        if (iHashCode == 119) {
            if (mode.equals("w")) {
                i11 = 738197504;
                return ParcelFileDescriptor.open(file, i11);
            }
            throw new C8243b("mode: ".concat(mode), 2, (byte) 0);
        }
        if (iHashCode == 3653 && mode.equals("rw")) {
            i11 = 939524096;
            return ParcelFileDescriptor.open(file, i11);
        }
        throw new C8243b("mode: ".concat(mode), 2, (byte) 0);
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        AbstractC6405j.m14278f(uri, "uri");
        throw new UnsupportedOperationException("Query operation is not supported");
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        AbstractC6405j.m14278f(uri, "uri");
        throw new UnsupportedOperationException("Update operation is not supported");
    }
}
