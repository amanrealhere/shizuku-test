package p474u9;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: u9.e */
/* JADX INFO: loaded from: classes.dex */
public final class C10099e extends OutputStream {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f41151a;

    /* JADX INFO: renamed from: b */
    public long f41152b;

    @Override // java.io.OutputStream
    public final void write(int i11) {
        switch (this.f41151a) {
            case 0:
                this.f41152b++;
                break;
            case 1:
                this.f41152b++;
                break;
            case 2:
                this.f41152b++;
                break;
            case 3:
                this.f41152b++;
                break;
            default:
                this.f41152b++;
                break;
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        switch (this.f41151a) {
            case 0:
                this.f41152b += (long) bArr.length;
                break;
            case 1:
            default:
                super.write(bArr);
                break;
            case 2:
                this.f41152b += (long) bArr.length;
                break;
            case 3:
                this.f41152b += (long) bArr.length;
                break;
            case 4:
                this.f41152b += (long) bArr.length;
                break;
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i11, int i12) {
        int length;
        int i13;
        int length2;
        int i14;
        int length3;
        int i15;
        int length4;
        int i16;
        switch (this.f41151a) {
            case 0:
                if (i11 >= 0 && i11 <= (length = bArr.length) && i12 >= 0 && (i13 = i11 + i12) <= length && i13 >= 0) {
                    this.f41152b += (long) i12;
                    return;
                }
                throw new IndexOutOfBoundsException();
            case 1:
                this.f41152b += (long) i12;
                return;
            case 2:
                if (i11 >= 0 && i11 <= (length2 = bArr.length) && i12 >= 0 && (i14 = i11 + i12) <= length2 && i14 >= 0) {
                    this.f41152b += (long) i12;
                    return;
                }
                throw new IndexOutOfBoundsException();
            case 3:
                if (i11 >= 0 && i11 <= (length3 = bArr.length) && i12 >= 0 && (i15 = i11 + i12) <= length3 && i15 >= 0) {
                    this.f41152b += (long) i12;
                    return;
                }
                throw new IndexOutOfBoundsException();
            default:
                if (i11 >= 0 && i11 <= (length4 = bArr.length) && i12 >= 0 && (i16 = i11 + i12) <= length4 && i16 >= 0) {
                    this.f41152b += (long) i12;
                    return;
                }
                throw new IndexOutOfBoundsException();
        }
    }
}
