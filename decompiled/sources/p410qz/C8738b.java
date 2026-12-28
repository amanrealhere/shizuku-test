package p410qz;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: qz.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C8738b extends OutputStream {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36617a = 1;

    /* JADX INFO: renamed from: b */
    public int f36618b = 0;

    /* JADX INFO: renamed from: c */
    public final Object f36619c;

    public C8738b(byte[] bArr) {
        this.f36619c = bArr;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i11, int i12) throws IOException {
        switch (this.f36617a) {
            case 0:
                System.arraycopy(bArr, i11, (byte[]) this.f36619c, this.f36618b, i12);
                this.f36618b += i12;
                break;
            default:
                ((ByteArrayOutputStream) this.f36619c).write(bArr, i11, i12);
                this.f36618b += i12;
                break;
        }
    }

    public C8738b(ByteArrayOutputStream byteArrayOutputStream) {
        this.f36619c = byteArrayOutputStream;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        switch (this.f36617a) {
            case 1:
                ((ByteArrayOutputStream) this.f36619c).write(bArr);
                this.f36618b += bArr.length;
                break;
            default:
                super.write(bArr);
                break;
        }
    }

    @Override // java.io.OutputStream
    public final void write(int i11) throws IOException {
        switch (this.f36617a) {
            case 0:
                byte[] bArr = (byte[]) this.f36619c;
                int i12 = this.f36618b;
                this.f36618b = i12 + 1;
                bArr[i12] = (byte) i11;
                break;
            default:
                ((ByteArrayOutputStream) this.f36619c).write(i11);
                this.f36618b++;
                break;
        }
    }
}
