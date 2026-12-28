package w20;

import a30.AbstractC0084a;
import b50.AbstractC1064d;
import l00.C6489h0;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: w20.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C10925b extends AbstractC0084a {

    /* JADX INFO: renamed from: H */
    public final byte[] f43540H;

    /* JADX INFO: renamed from: L */
    public final byte[] f43541L;

    /* JADX INFO: renamed from: c */
    public final byte[] f43542c;

    /* JADX INFO: renamed from: d */
    public final byte[] f43543d;

    /* JADX INFO: renamed from: e */
    public final byte[] f43544e;

    /* JADX INFO: renamed from: f */
    public final byte[] f43545f;

    /* JADX INFO: renamed from: s */
    public final byte[] f43546s;

    public C10925b(C10924a c10924a, byte[] bArr, C10926c c10926c) {
        int i11;
        char c11;
        int i12;
        super((Object) c10924a, true);
        int i13 = c10924a.f43538a;
        new C6489h0(256);
        int i14 = 96;
        if (i13 != 2) {
            i11 = 5;
            if (i13 == 3) {
                i12 = 6;
                i14 = 128;
            } else {
                if (i13 != 5) {
                    throw new IllegalArgumentException(AbstractC8471a.m17546g(i13, "The mode ", "is not supported by Crystals Dilithium!"));
                }
                i12 = 8;
                i11 = 7;
            }
            c11 = 0;
        } else {
            i11 = 4;
            c11 = 0;
            i12 = 4;
        }
        new C6489h0(128);
        new C6489h0(256);
        if (c11 != 0 && c11 != 0) {
            throw new RuntimeException("Wrong Dilithium Gamma1!");
        }
        this.f43542c = AbstractC1064d.m2659t(0, 32, bArr);
        this.f43543d = AbstractC1064d.m2659t(32, 64, bArr);
        this.f43544e = AbstractC1064d.m2659t(64, 128, bArr);
        int i15 = (i11 * i14) + 128;
        this.f43545f = AbstractC1064d.m2659t(128, i15, bArr);
        int i16 = (i14 * i12) + i15;
        this.f43546s = AbstractC1064d.m2659t(i15, i16, bArr);
        this.f43540H = AbstractC1064d.m2659t(i16, (i12 * 416) + i16, bArr);
        if (c10926c != null) {
            this.f43541L = AbstractC1064d.m2647h(c10926c.f43548d);
        } else {
            this.f43541L = null;
        }
    }

    public C10925b(C10924a c10924a, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, byte[] bArr7) {
        super((Object) c10924a, true);
        this.f43542c = AbstractC1064d.m2647h(bArr);
        this.f43543d = AbstractC1064d.m2647h(bArr2);
        this.f43544e = AbstractC1064d.m2647h(bArr3);
        this.f43545f = AbstractC1064d.m2647h(bArr4);
        this.f43546s = AbstractC1064d.m2647h(bArr5);
        this.f43540H = AbstractC1064d.m2647h(bArr6);
        this.f43541L = AbstractC1064d.m2647h(bArr7);
    }
}
