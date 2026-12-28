package h00;

/* JADX INFO: renamed from: h00.m0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5251m0 extends AbstractC5260s implements InterfaceC5253n0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5232d f24430a;

    public AbstractC5251m0(InterfaceC5232d interfaceC5232d) {
        this.f24430a = interfaceC5232d;
    }

    @Override // h00.InterfaceC5253n0
    /* JADX INFO: renamed from: d */
    public int mo12717d(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) {
        int i14 = i11 + i12;
        if (i14 > bArr.length) {
            throw new C5258q("input buffer too small");
        }
        if (i13 + i12 > bArr2.length) {
            throw new C5231c0("output buffer too short");
        }
        while (i11 < i14) {
            bArr2[i13] = mo12718e(bArr[i11]);
            i13++;
            i11++;
        }
        return i12;
    }

    /* JADX INFO: renamed from: e */
    public abstract byte mo12718e(byte b9);
}
