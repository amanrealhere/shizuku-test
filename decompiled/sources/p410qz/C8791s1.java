package p410qz;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: qz.s1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8791s1 extends AbstractC8800v1 {

    /* JADX INFO: renamed from: c */
    public int f36717c;

    /* JADX INFO: renamed from: d */
    public int f36718d;

    /* JADX INFO: renamed from: e */
    public boolean f36719e;

    /* JADX INFO: renamed from: f */
    public boolean f36720f;

    public C8791s1(InputStream inputStream, int i11) throws IOException {
        super(inputStream, i11);
        this.f36719e = false;
        this.f36720f = true;
        this.f36717c = inputStream.read();
        int i12 = inputStream.read();
        this.f36718d = i12;
        if (i12 < 0) {
            throw new EOFException();
        }
        m18029d();
    }

    /* JADX INFO: renamed from: d */
    public final boolean m18029d() {
        if (!this.f36719e && this.f36720f && this.f36717c == 0 && this.f36718d == 0) {
            this.f36719e = true;
            m18045a();
        }
        return this.f36719e;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (m18029d()) {
            return -1;
        }
        int i11 = this.f36737a.read();
        if (i11 < 0) {
            throw new EOFException();
        }
        int i12 = this.f36717c;
        this.f36717c = this.f36718d;
        this.f36718d = i11;
        return i12;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i11, int i12) throws IOException {
        if (this.f36720f || i12 < 3) {
            return super.read(bArr, i11, i12);
        }
        if (this.f36719e) {
            return -1;
        }
        InputStream inputStream = this.f36737a;
        int i13 = inputStream.read(bArr, i11 + 2, i12 - 2);
        if (i13 < 0) {
            throw new EOFException();
        }
        bArr[i11] = (byte) this.f36717c;
        bArr[i11 + 1] = (byte) this.f36718d;
        this.f36717c = inputStream.read();
        int i14 = inputStream.read();
        this.f36718d = i14;
        if (i14 >= 0) {
            return i13 + 2;
        }
        throw new EOFException();
    }
}
