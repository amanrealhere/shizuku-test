package y00;

import c10.C1344e1;
import h00.AbstractC5251m0;
import h00.InterfaceC5232d;
import h00.InterfaceC5238g;
import java.util.Arrays;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: y00.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C12206e extends AbstractC5251m0 {

    /* JADX INFO: renamed from: H */
    public boolean f46204H;

    /* JADX INFO: renamed from: L */
    public int f46205L;

    /* JADX INFO: renamed from: b */
    public final byte[] f46206b;

    /* JADX INFO: renamed from: c */
    public final byte[] f46207c;

    /* JADX INFO: renamed from: d */
    public final byte[] f46208d;

    /* JADX INFO: renamed from: e */
    public final byte[] f46209e;

    /* JADX INFO: renamed from: f */
    public final int f46210f;

    /* JADX INFO: renamed from: s */
    public final InterfaceC5232d f46211s;

    public C12206e(InterfaceC5232d interfaceC5232d, int i11) {
        super(interfaceC5232d);
        this.f46211s = null;
        if (i11 > interfaceC5232d.mo11673p() * 8 || i11 < 8 || i11 % 8 != 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17546g(i11, "CFB", " not supported"));
        }
        this.f46211s = interfaceC5232d;
        int i12 = i11 / 8;
        this.f46210f = i12;
        this.f46206b = new byte[interfaceC5232d.mo11673p()];
        this.f46207c = new byte[interfaceC5232d.mo11673p()];
        this.f46208d = new byte[interfaceC5232d.mo11673p()];
        this.f46209e = new byte[i12];
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: a */
    public final void mo11668a(boolean z9, InterfaceC5238g interfaceC5238g) {
        this.f46204H = z9;
        boolean z11 = interfaceC5238g instanceof C1344e1;
        InterfaceC5232d interfaceC5232d = this.f46211s;
        if (!z11) {
            reset();
            if (interfaceC5238g != null) {
                interfaceC5232d.mo11668a(true, interfaceC5238g);
                return;
            }
            return;
        }
        C1344e1 c1344e1 = (C1344e1) interfaceC5238g;
        byte[] bArr = c1344e1.f5515a;
        int length = bArr.length;
        byte[] bArr2 = this.f46206b;
        if (length < bArr2.length) {
            System.arraycopy(bArr, 0, bArr2, bArr2.length - bArr.length, bArr.length);
            for (int i11 = 0; i11 < bArr2.length - bArr.length; i11++) {
                bArr2[i11] = 0;
            }
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
        }
        reset();
        InterfaceC5238g interfaceC5238g2 = c1344e1.f5516b;
        if (interfaceC5238g2 != null) {
            interfaceC5232d.mo11668a(true, interfaceC5238g2);
        }
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: b */
    public final String mo11669b() {
        return this.f46211s.mo11669b() + "/CFB" + (this.f46210f * 8);
    }

    @Override // h00.AbstractC5251m0
    /* JADX INFO: renamed from: e */
    public final byte mo12718e(byte b9) {
        boolean z9 = this.f46204H;
        InterfaceC5232d interfaceC5232d = this.f46211s;
        byte[] bArr = this.f46207c;
        byte[] bArr2 = this.f46208d;
        byte[] bArr3 = this.f46209e;
        int i11 = this.f46210f;
        if (z9) {
            if (this.f46205L == 0) {
                interfaceC5232d.mo11674q(bArr, bArr2, 0, 0);
            }
            int i12 = this.f46205L;
            byte b11 = (byte) (b9 ^ bArr2[i12]);
            int i13 = i12 + 1;
            this.f46205L = i13;
            bArr3[i12] = b11;
            if (i13 == i11) {
                this.f46205L = 0;
                System.arraycopy(bArr, i11, bArr, 0, bArr.length - i11);
                System.arraycopy(bArr3, 0, bArr, bArr.length - i11, i11);
            }
            return b11;
        }
        if (this.f46205L == 0) {
            interfaceC5232d.mo11674q(bArr, bArr2, 0, 0);
        }
        int i14 = this.f46205L;
        bArr3[i14] = b9;
        int i15 = i14 + 1;
        this.f46205L = i15;
        byte b12 = (byte) (b9 ^ bArr2[i14]);
        if (i15 == i11) {
            this.f46205L = 0;
            System.arraycopy(bArr, i11, bArr, 0, bArr.length - i11);
            System.arraycopy(bArr3, 0, bArr, bArr.length - i11, i11);
        }
        return b12;
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: p */
    public final int mo11673p() {
        return this.f46210f;
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: q */
    public final int mo11674q(byte[] bArr, byte[] bArr2, int i11, int i12) {
        mo12717d(bArr, i11, this.f46210f, bArr2, i12);
        return this.f46210f;
    }

    @Override // h00.InterfaceC5232d
    public final void reset() {
        byte[] bArr = this.f46207c;
        byte[] bArr2 = this.f46206b;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        Arrays.fill(this.f46209e, (byte) 0);
        this.f46205L = 0;
        this.f46211s.reset();
    }
}
