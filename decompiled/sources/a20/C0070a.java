package a20;

import java.io.DataInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import p233j4.C6095z;

/* JADX INFO: renamed from: a20.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C0070a extends FilterInputStream {

    /* JADX INFO: renamed from: a */
    public final Cipher f149a;

    /* JADX INFO: renamed from: b */
    public final byte[] f150b;

    /* JADX INFO: renamed from: c */
    public boolean f151c;

    /* JADX INFO: renamed from: d */
    public boolean f152d;

    /* JADX INFO: renamed from: e */
    public byte[] f153e;

    /* JADX INFO: renamed from: f */
    public int f154f;

    /* JADX INFO: renamed from: s */
    public int f155s;

    public C0070a(DataInputStream dataInputStream, Cipher cipher) {
        super(dataInputStream);
        this.f150b = new byte[512];
        this.f151c = false;
        this.f152d = false;
        this.f149a = cipher;
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m137a() throws IOException {
        try {
            if (!this.f152d) {
                m138d();
            }
            if (this.f151c) {
                return null;
            }
            this.f151c = true;
            return this.f149a.doFinal();
        } catch (GeneralSecurityException e2) {
            throw new C6095z(2, e2, "Error finalising cipher");
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() {
        return this.f154f - this.f155s;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        try {
            ((FilterInputStream) this).in.close();
            if (!this.f151c) {
                m137a();
            }
            this.f155s = 0;
            this.f154f = 0;
        } catch (Throwable th2) {
            if (!this.f151c) {
                m137a();
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public final int m138d() throws IOException {
        if (!this.f151c) {
            this.f152d = true;
            this.f155s = 0;
            this.f154f = 0;
            while (true) {
                int i11 = this.f154f;
                if (i11 != 0) {
                    return i11;
                }
                int i12 = ((FilterInputStream) this).in.read(this.f150b);
                if (i12 == -1) {
                    byte[] bArrM137a = m137a();
                    this.f153e = bArrM137a;
                    if (bArrM137a != null && bArrM137a.length != 0) {
                        int length = bArrM137a.length;
                        this.f154f = length;
                        return length;
                    }
                } else {
                    byte[] bArrUpdate = this.f149a.update(this.f150b, 0, i12);
                    this.f153e = bArrUpdate;
                    if (bArrUpdate != null) {
                        this.f154f = bArrUpdate.length;
                    }
                }
            }
        }
        return -1;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void mark(int i11) {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        if (this.f155s >= this.f154f && m138d() < 0) {
            return -1;
        }
        byte[] bArr = this.f153e;
        int i11 = this.f155s;
        this.f155s = i11 + 1;
        return bArr[i11] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void reset() {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j11) {
        if (j11 <= 0) {
            return 0L;
        }
        int iMin = (int) Math.min(j11, available());
        this.f155s += iMin;
        return iMin;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i11, int i12) {
        if (this.f155s >= this.f154f && m138d() < 0) {
            return -1;
        }
        int iMin = Math.min(i12, available());
        System.arraycopy(this.f153e, this.f155s, bArr, i11, iMin);
        this.f155s += iMin;
        return iMin;
    }
}
