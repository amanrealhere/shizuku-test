package x00;

import b50.InterfaceC1065e;
import c10.C1388t0;
import com.samsung.android.security.keystore.AttestationUtils;
import h00.InterfaceC5227a0;
import h00.InterfaceC5238g;
import h00.InterfaceC5263v;
import h00.InterfaceC5264w;
import java.util.Hashtable;

/* JADX INFO: renamed from: x00.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C11592b implements InterfaceC5227a0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5264w f44850a;

    /* JADX INFO: renamed from: b */
    public final int f44851b;

    /* JADX INFO: renamed from: c */
    public final int f44852c;

    /* JADX INFO: renamed from: d */
    public InterfaceC1065e f44853d;

    /* JADX INFO: renamed from: e */
    public InterfaceC1065e f44854e;

    /* JADX INFO: renamed from: f */
    public final byte[] f44855f;

    /* JADX INFO: renamed from: s */
    public final byte[] f44856s;

    static {
        Hashtable hashtable = new Hashtable();
        hashtable.put("GOST3411", 32);
        hashtable.put("MD2", 16);
        hashtable.put("MD4", 64);
        hashtable.put("MD5", 64);
        hashtable.put("RIPEMD128", 64);
        hashtable.put("RIPEMD160", 64);
        hashtable.put("SHA-1", 64);
        hashtable.put("SHA-224", 64);
        hashtable.put(AttestationUtils.PUBKEY_DIGEST_ALGORITHM, 64);
        hashtable.put("SHA-384", 128);
        hashtable.put("SHA-512", 128);
        hashtable.put("Tiger", 64);
        hashtable.put("Whirlpool", 64);
    }

    public C11592b(InterfaceC5264w interfaceC5264w) {
        int iMo12732g = interfaceC5264w.mo12732g();
        this.f44850a = interfaceC5264w;
        int iMo11228i = interfaceC5264w.mo11228i();
        this.f44851b = iMo11228i;
        this.f44852c = iMo12732g;
        this.f44855f = new byte[iMo12732g];
        this.f44856s = new byte[iMo12732g + iMo11228i];
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: a */
    public final void mo307a(InterfaceC5238g interfaceC5238g) {
        InterfaceC5264w interfaceC5264w = this.f44850a;
        interfaceC5264w.reset();
        byte[] bArr = ((C1388t0) interfaceC5238g).f5653a;
        int length = bArr.length;
        byte[] bArr2 = this.f44855f;
        int i11 = this.f44852c;
        if (length > i11) {
            interfaceC5264w.mo11227e(0, length, bArr);
            interfaceC5264w.mo11225c(0, bArr2);
            length = this.f44851b;
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, length);
        }
        while (length < bArr2.length) {
            bArr2[length] = 0;
            length++;
        }
        byte[] bArr3 = this.f44856s;
        System.arraycopy(bArr2, 0, bArr3, 0, i11);
        for (int i12 = 0; i12 < i11; i12++) {
            bArr2[i12] = (byte) (bArr2[i12] ^ 54);
        }
        for (int i13 = 0; i13 < i11; i13++) {
            bArr3[i13] = (byte) (bArr3[i13] ^ 92);
        }
        boolean z9 = interfaceC5264w instanceof InterfaceC1065e;
        if (z9) {
            InterfaceC1065e interfaceC1065eCopy = ((InterfaceC1065e) interfaceC5264w).copy();
            this.f44854e = interfaceC1065eCopy;
            ((InterfaceC5263v) interfaceC1065eCopy).mo11227e(0, i11, bArr3);
        }
        interfaceC5264w.mo11227e(0, bArr2.length, bArr2);
        if (z9) {
            this.f44853d = ((InterfaceC1065e) interfaceC5264w).copy();
        }
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: b */
    public final String mo308b() {
        return this.f44850a.mo11224b() + "/HMAC";
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: c */
    public final int mo309c(int i11, byte[] bArr) {
        InterfaceC5264w interfaceC5264w = this.f44850a;
        int i12 = this.f44852c;
        byte[] bArr2 = this.f44856s;
        interfaceC5264w.mo11225c(i12, bArr2);
        InterfaceC1065e interfaceC1065e = this.f44854e;
        if (interfaceC1065e != null) {
            ((InterfaceC1065e) interfaceC5264w).mo2666f(interfaceC1065e);
            interfaceC5264w.mo11227e(i12, interfaceC5264w.mo11228i(), bArr2);
        } else {
            interfaceC5264w.mo11227e(0, bArr2.length, bArr2);
        }
        int iMo11225c = interfaceC5264w.mo11225c(0, bArr);
        while (i12 < bArr2.length) {
            bArr2[i12] = 0;
            i12++;
        }
        InterfaceC1065e interfaceC1065e2 = this.f44853d;
        if (interfaceC1065e2 != null) {
            ((InterfaceC1065e) interfaceC5264w).mo2666f(interfaceC1065e2);
            return iMo11225c;
        }
        byte[] bArr3 = this.f44855f;
        interfaceC5264w.mo11227e(0, bArr3.length, bArr3);
        return iMo11225c;
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: d */
    public final void mo310d(byte b9) {
        this.f44850a.mo11226d(b9);
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: e */
    public final void mo311e(int i11, int i12, byte[] bArr) {
        this.f44850a.mo11227e(i11, i12, bArr);
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: k */
    public final int mo314k() {
        return this.f44851b;
    }

    @Override // h00.InterfaceC5227a0
    public final void reset() {
        InterfaceC1065e interfaceC1065e = this.f44853d;
        InterfaceC5264w interfaceC5264w = this.f44850a;
        if (interfaceC1065e != null) {
            ((InterfaceC1065e) interfaceC5264w).mo2666f(interfaceC1065e);
            return;
        }
        interfaceC5264w.reset();
        byte[] bArr = this.f44855f;
        interfaceC5264w.mo11227e(0, bArr.length, bArr);
    }
}
