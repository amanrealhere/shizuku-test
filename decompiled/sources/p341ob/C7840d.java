package p341ob;

import com.google.protobuf.EnumC1814f0;
import java.io.ByteArrayInputStream;
import java.io.FilterInputStream;
import java.io.IOException;

/* JADX INFO: renamed from: ob.d */
/* JADX INFO: loaded from: classes.dex */
public final class C7840d extends FilterInputStream {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f32668a = 1;

    /* JADX INFO: renamed from: b */
    public int f32669b;

    public C7840d(C7838b c7838b) {
        super(c7838b);
        this.f32669b = 0;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() {
        switch (this.f32668a) {
            case 0:
                if (this.f32669b > -1) {
                    return EnumC1814f0.EDITION_MAX_VALUE;
                }
                return 0;
            default:
                return Math.min(super.available(), this.f32669b);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        switch (this.f32668a) {
            case 0:
                int i11 = super.read(bArr);
                this.f32669b = i11;
                return i11;
            default:
                return super.read(bArr);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j11) throws IOException {
        switch (this.f32668a) {
            case 1:
                long jSkip = super.skip(Math.min(j11, this.f32669b));
                if (jSkip >= 0) {
                    this.f32669b = (int) (((long) this.f32669b) - jSkip);
                }
                return jSkip;
            default:
                return super.skip(j11);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        switch (this.f32668a) {
            case 0:
                int i11 = super.read();
                this.f32669b = i11;
                return i11;
            default:
                if (this.f32669b <= 0) {
                    return -1;
                }
                int i12 = super.read();
                if (i12 >= 0) {
                    this.f32669b--;
                }
                return i12;
        }
    }

    public C7840d(ByteArrayInputStream byteArrayInputStream, int i11) {
        super(byteArrayInputStream);
        this.f32669b = i11;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i11, int i12) throws IOException {
        switch (this.f32668a) {
            case 0:
                int i13 = super.read(bArr, i11, i12);
                this.f32669b = i13;
                return i13;
            default:
                int i14 = this.f32669b;
                if (i14 <= 0) {
                    return -1;
                }
                int i15 = super.read(bArr, i11, Math.min(i12, i14));
                if (i15 >= 0) {
                    this.f32669b -= i15;
                }
                return i15;
        }
    }
}
