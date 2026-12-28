package p430rr;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.InvalidMarkException;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: rr.d4 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8998d4 extends AbstractC8993d {

    /* JADX INFO: renamed from: a */
    public int f37378a;

    /* JADX INFO: renamed from: b */
    public final int f37379b;

    /* JADX INFO: renamed from: c */
    public final byte[] f37380c;

    /* JADX INFO: renamed from: d */
    public int f37381d = -1;

    public C8998d4(int i11, int i12, byte[] bArr) {
        AbstractC12580pf.m22108e(i11 >= 0, "offset must be >= 0");
        AbstractC12580pf.m22108e(i12 >= 0, "length must be >= 0");
        int i13 = i12 + i11;
        AbstractC12580pf.m22108e(i13 <= bArr.length, "offset + length exceeds array boundary");
        this.f37380c = bArr;
        this.f37378a = i11;
        this.f37379b = i13;
    }

    @Override // p430rr.AbstractC8993d
    /* JADX INFO: renamed from: d */
    public final void mo18287d() {
        this.f37381d = this.f37378a;
    }

    @Override // p430rr.AbstractC8993d
    /* JADX INFO: renamed from: h */
    public final AbstractC8993d mo18289h(int i11) {
        m18286a(i11);
        int i12 = this.f37378a;
        this.f37378a = i12 + i11;
        return new C8998d4(i12, i11, this.f37380c);
    }

    @Override // p430rr.AbstractC8993d
    /* JADX INFO: renamed from: j */
    public final void mo18290j(int i11, int i12, byte[] bArr) {
        System.arraycopy(this.f37380c, this.f37378a, bArr, i11, i12);
        this.f37378a += i12;
    }

    @Override // p430rr.AbstractC8993d
    /* JADX INFO: renamed from: l */
    public final void mo18291l(OutputStream outputStream, int i11) throws IOException {
        m18286a(i11);
        outputStream.write(this.f37380c, this.f37378a, i11);
        this.f37378a += i11;
    }

    @Override // p430rr.AbstractC8993d
    /* JADX INFO: renamed from: r */
    public final int mo18292r() {
        m18286a(1);
        int i11 = this.f37378a;
        this.f37378a = i11 + 1;
        return this.f37380c[i11] & 255;
    }

    @Override // p430rr.AbstractC8993d
    public final void reset() {
        int i11 = this.f37381d;
        if (i11 == -1) {
            throw new InvalidMarkException();
        }
        this.f37378a = i11;
    }

    @Override // p430rr.AbstractC8993d
    /* JADX INFO: renamed from: s */
    public final int mo18293s() {
        return this.f37379b - this.f37378a;
    }

    @Override // p430rr.AbstractC8993d
    /* JADX INFO: renamed from: t */
    public final void mo18294t(int i11) {
        m18286a(i11);
        this.f37378a += i11;
    }
}
