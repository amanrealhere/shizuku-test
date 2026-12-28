package com.samsung.android.sdk.scs.p071ai.asr.p072io;

import com.samsung.android.sdk.scs.base.utils.Log;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class NullOutputStream extends OutputStream {
    private final String TAG = "NullOutputStream@" + hashCode();
    private volatile boolean closed;

    private void ensureOpen() throws IOException {
        if (this.closed) {
            throw new IOException("Stream closed");
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.closed = true;
        Log.m9293i(this.TAG, "closed");
    }

    @Override // java.io.OutputStream
    public void write(int i11) throws IOException {
        ensureOpen();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i11, int i12) throws IOException {
        Objects.checkFromIndexSize(i11, i12, bArr.length);
        ensureOpen();
    }
}
