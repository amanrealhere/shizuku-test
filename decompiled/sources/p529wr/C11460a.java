package p529wr;

import com.google.protobuf.AbstractC1993u;
import com.google.protobuf.C1795d5;
import com.google.protobuf.C1969s;
import com.google.protobuf.InterfaceC1870j8;
import com.google.protobuf.InterfaceC2026w8;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.logging.Logger;
import p403qr.InterfaceC8637j0;
import p403qr.InterfaceC8669u;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: wr.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C11460a extends InputStream implements InterfaceC8669u, InterfaceC8637j0 {

    /* JADX INFO: renamed from: a */
    public InterfaceC1870j8 f44387a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC2026w8 f44388b;

    /* JADX INFO: renamed from: c */
    public ByteArrayInputStream f44389c;

    public C11460a(InterfaceC1870j8 interfaceC1870j8, InterfaceC2026w8 interfaceC2026w8) {
        this.f44387a = interfaceC1870j8;
        this.f44388b = interfaceC2026w8;
    }

    @Override // p403qr.InterfaceC8669u
    /* JADX INFO: renamed from: a */
    public final int mo12324a(OutputStream outputStream) throws IOException {
        InterfaceC1870j8 interfaceC1870j8 = this.f44387a;
        if (interfaceC1870j8 != null) {
            int iMo3885k = interfaceC1870j8.mo3885k();
            this.f44387a.mo3947c(outputStream);
            this.f44387a = null;
            return iMo3885k;
        }
        ByteArrayInputStream byteArrayInputStream = this.f44389c;
        if (byteArrayInputStream == null) {
            return 0;
        }
        C1795d5 c1795d5 = AbstractC11462c.f44394a;
        AbstractC12580pf.m22112i(outputStream, "outputStream cannot be null!");
        byte[] bArr = new byte[SpenSettingSelectionInfo.FIND_TYPE_PAINTING];
        long j11 = 0;
        while (true) {
            int i11 = byteArrayInputStream.read(bArr);
            if (i11 == -1) {
                int i12 = (int) j11;
                this.f44389c = null;
                return i12;
            }
            outputStream.write(bArr, 0, i11);
            j11 += (long) i11;
        }
    }

    @Override // java.io.InputStream
    public final int available() {
        InterfaceC1870j8 interfaceC1870j8 = this.f44387a;
        if (interfaceC1870j8 != null) {
            return interfaceC1870j8.mo3885k();
        }
        ByteArrayInputStream byteArrayInputStream = this.f44389c;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.available();
        }
        return 0;
    }

    @Override // java.io.InputStream
    public final int read() {
        if (this.f44387a != null) {
            this.f44389c = new ByteArrayInputStream(this.f44387a.mo3951p());
            this.f44387a = null;
        }
        ByteArrayInputStream byteArrayInputStream = this.f44389c;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read();
        }
        return -1;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i11, int i12) {
        InterfaceC1870j8 interfaceC1870j8 = this.f44387a;
        if (interfaceC1870j8 != null) {
            int iMo3885k = interfaceC1870j8.mo3885k();
            if (iMo3885k == 0) {
                this.f44387a = null;
                this.f44389c = null;
                return -1;
            }
            if (i12 >= iMo3885k) {
                Logger logger = AbstractC1993u.f8112b;
                C1969s c1969s = new C1969s(i11, iMo3885k, bArr);
                this.f44387a.mo3884f(c1969s);
                c1969s.m4647b();
                this.f44387a = null;
                this.f44389c = null;
                return iMo3885k;
            }
            this.f44389c = new ByteArrayInputStream(this.f44387a.mo3951p());
            this.f44387a = null;
        }
        ByteArrayInputStream byteArrayInputStream = this.f44389c;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read(bArr, i11, i12);
        }
        return -1;
    }
}
