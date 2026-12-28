package v30;

import b50.AbstractC1064d;
import b50.InterfaceC1063c;
import p474u9.C10205n6;
import p578y9.AbstractC12503la;
import r30.AbstractC8835a;

/* JADX INFO: renamed from: v30.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C10676q extends AbstractC8835a implements InterfaceC1063c {

    /* JADX INFO: renamed from: c */
    public final C10673n f42629c;

    /* JADX INFO: renamed from: d */
    public final int f42630d;

    /* JADX INFO: renamed from: e */
    public final byte[] f42631e;

    /* JADX INFO: renamed from: f */
    public final byte[] f42632f;

    /* JADX WARN: Illegal instructions before constructor call */
    public C10676q(C10205n6 c10205n6) {
        C10673n c10673n = (C10673n) c10205n6.f41256a;
        C10678s c10678s = c10673n.f42609b;
        super(false, c10678s.f42641f);
        this.f42629c = c10673n;
        int i11 = c10678s.f42642g;
        byte[] bArr = (byte[]) c10205n6.f41259d;
        if (bArr != null) {
            if (bArr.length == i11 + i11) {
                this.f42630d = 0;
                this.f42631e = AbstractC12503la.m22014f(0, i11, bArr);
                this.f42632f = AbstractC12503la.m22014f(i11, i11, bArr);
                return;
            } else {
                int i12 = i11 + 4;
                if (bArr.length != i12 + i11) {
                    throw new IllegalArgumentException("public key has wrong size");
                }
                this.f42630d = AbstractC1064d.m2643d(0, bArr);
                this.f42631e = AbstractC12503la.m22014f(4, i11, bArr);
                this.f42632f = AbstractC12503la.m22014f(i12, i11, bArr);
                return;
            }
        }
        C10663d c10663d = c10673n.f42608a;
        if (c10663d != null) {
            this.f42630d = c10663d.f42581a;
        } else {
            this.f42630d = 0;
        }
        byte[] bArr2 = (byte[]) c10205n6.f41257b;
        if (bArr2 == null) {
            this.f42631e = new byte[i11];
        } else {
            if (bArr2.length != i11) {
                throw new IllegalArgumentException("length of root must be equal to length of digest");
            }
            this.f42631e = bArr2;
        }
        byte[] bArr3 = (byte[]) c10205n6.f41258c;
        if (bArr3 == null) {
            this.f42632f = new byte[i11];
        } else {
            if (bArr3.length != i11) {
                throw new IllegalArgumentException("length of publicSeed must be equal to length of digest");
            }
            this.f42632f = bArr3;
        }
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m20017a() {
        byte[] bArr;
        int i11 = this.f42629c.f42609b.f42642g;
        int i12 = 0;
        int i13 = this.f42630d;
        if (i13 != 0) {
            bArr = new byte[i11 + 4 + i11];
            AbstractC1064d.m2615C(i13, 0, bArr);
            i12 = 4;
        } else {
            bArr = new byte[i11 + i11];
        }
        AbstractC12503la.m22012d(i12, bArr, this.f42631e);
        AbstractC12503la.m22012d(i12 + i11, bArr, this.f42632f);
        return bArr;
    }

    @Override // b50.InterfaceC1063c
    public final byte[] getEncoded() {
        return m20017a();
    }
}
