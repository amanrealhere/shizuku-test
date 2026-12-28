package g50;

import java.io.IOException;
import java.io.InputStream;
import p474u9.AbstractC10177l0;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: g50.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5072b extends InputStream {

    /* JADX INFO: renamed from: a */
    public final byte[] f23819a;

    /* JADX INFO: renamed from: b */
    public int f23820b;

    /* JADX INFO: renamed from: c */
    public int f23821c;

    /* JADX INFO: renamed from: d */
    public final C5076f f23822d;

    public C5072b(InputStream inputStream) throws IOException {
        C5076f c5076f = new C5076f();
        this.f23822d = c5076f;
        if (inputStream == null) {
            throw new IllegalArgumentException("source is null");
        }
        this.f23819a = new byte[16384];
        this.f23820b = 0;
        this.f23821c = 0;
        try {
            C5076f.m12544a(c5076f, inputStream);
        } catch (C5073c e2) {
            throw new IOException("Brotli decoder initialization failed", e2);
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        C5076f c5076f = this.f23822d;
        int i11 = c5076f.f23867a;
        if (i11 == 0) {
            throw new IllegalStateException("State MUST be initialized");
        }
        if (i11 == 11) {
            return;
        }
        c5076f.f23867a = 11;
        C5071a c5071a = c5076f.f23869c;
        InputStream inputStream = c5071a.f23813d;
        c5071a.f23813d = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        int i11 = this.f23821c;
        int i12 = this.f23820b;
        byte[] bArr = this.f23819a;
        if (i11 >= i12) {
            int i13 = read(bArr, 0, bArr.length);
            this.f23820b = i13;
            this.f23821c = 0;
            if (i13 == -1) {
                return -1;
            }
        }
        int i14 = this.f23821c;
        this.f23821c = i14 + 1;
        return bArr[i14] & 255;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i11, int i12) throws IOException {
        C5076f c5076f = this.f23822d;
        if (i11 < 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "Bad offset: "));
        }
        if (i12 >= 0) {
            int i13 = i11 + i12;
            if (i13 > bArr.length) {
                StringBuilder sbM19444j = AbstractC10177l0.m19444j(i13, "Buffer overflow: ", " > ");
                sbM19444j.append(bArr.length);
                throw new IllegalArgumentException(sbM19444j.toString());
            }
            if (i12 == 0) {
                return 0;
            }
            int iMax = Math.max(this.f23820b - this.f23821c, 0);
            if (iMax != 0) {
                iMax = Math.min(iMax, i12);
                System.arraycopy(this.f23819a, this.f23821c, bArr, i11, iMax);
                this.f23821c += iMax;
                i11 += iMax;
                i12 -= iMax;
                if (i12 == 0) {
                    return iMax;
                }
            }
            try {
                c5076f.f23866Y = bArr;
                c5076f.f23861T = i11;
                c5076f.f23862U = i12;
                c5076f.f23863V = 0;
                AbstractC5074d.m12541e(c5076f);
                int i14 = c5076f.f23863V;
                if (i14 == 0) {
                    return -1;
                }
                return i14 + iMax;
            } catch (C5073c e2) {
                throw new IOException("Brotli stream decoding failed", e2);
            }
        }
        throw new IllegalArgumentException(AbstractC8471a.m17545f(i12, "Bad length: "));
    }
}
