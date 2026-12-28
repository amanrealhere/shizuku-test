package l00;

import b50.InterfaceC1065e;
import h00.C5231c0;
import h00.InterfaceC5263v;
import java.io.IOException;
import java.util.Arrays;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: l00.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6475a0 implements InterfaceC5263v, InterfaceC1065e {

    /* JADX INFO: renamed from: a */
    public final C6508s f28296a;

    public C6475a0() {
        this.f28296a = new C6508s(1);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: b */
    public final String mo11224b() {
        return "SHA1-INTERLEAVE";
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: c */
    public final int mo11225c(int i11, byte[] bArr) {
        if (bArr.length - i11 < 40) {
            throw new C5231c0("output buffer too short");
        }
        byte[] byteArray = this.f28296a.toByteArray();
        int i12 = 0;
        while (i12 < byteArray.length && byteArray[i12] == 0) {
            i12++;
        }
        if (((byteArray.length - i12) & 1) != 0) {
            i12++;
        }
        int length = (byteArray.length - i12) / 2;
        C6515z c6515z = new C6515z();
        byte[] bArr2 = new byte[20];
        byte[] bArr3 = new byte[20];
        for (int i13 = 0; i13 != length; i13++) {
            c6515z.mo11226d(byteArray[(i13 * 2) + i12]);
        }
        c6515z.mo11225c(0, bArr2);
        for (int i14 = 0; i14 != length; i14++) {
            c6515z.mo11226d(byteArray[AbstractC10177l0.m19434B(i14, 2, i12, 1)]);
        }
        c6515z.mo11225c(0, bArr3);
        for (int i15 = 0; i15 != 20; i15++) {
            int i16 = (i15 * 2) + i11;
            bArr[i16] = bArr2[i15];
            bArr[i16 + 1] = bArr3[i15];
        }
        Arrays.fill(byteArray, (byte) 0);
        Arrays.fill(bArr2, (byte) 0);
        Arrays.fill(bArr3, (byte) 0);
        reset();
        return 40;
    }

    @Override // b50.InterfaceC1065e
    public final InterfaceC1065e copy() {
        return new C6475a0(this);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: d */
    public final void mo11226d(byte b9) throws IOException {
        this.f28296a.write(b9);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: e */
    public final void mo11227e(int i11, int i12, byte[] bArr) throws IOException {
        this.f28296a.write(bArr, i11, i12);
    }

    @Override // b50.InterfaceC1065e
    /* JADX INFO: renamed from: f */
    public final void mo2666f(InterfaceC1065e interfaceC1065e) throws IOException {
        C6508s c6508s = this.f28296a;
        c6508s.reset();
        ((C6475a0) interfaceC1065e).f28296a.m14476d(c6508s);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: i */
    public final int mo11228i() {
        return 40;
    }

    @Override // h00.InterfaceC5263v
    public final void reset() {
        this.f28296a.reset();
    }

    public C6475a0(C6475a0 c6475a0) throws IOException {
        C6508s c6508s = new C6508s(1);
        this.f28296a = c6508s;
        c6475a0.f28296a.m14476d(c6508s);
    }
}
