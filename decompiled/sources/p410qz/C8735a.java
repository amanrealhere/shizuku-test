package p410qz;

import p031b8.AbstractC1084g;

/* JADX INFO: renamed from: qz.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C8735a extends AbstractC1084g {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f36613c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8735a(int i11, Class cls) {
        super(6, cls);
        this.f36613c = i11;
    }

    @Override // p031b8.AbstractC1084g
    /* JADX INFO: renamed from: M0 */
    public AbstractC8792t mo2703M0(AbstractC8801w abstractC8801w) {
        switch (this.f36613c) {
            case 1:
                return abstractC8801w.mo17945H();
            case 4:
                return abstractC8801w.mo17946I();
            case 12:
                throw new IllegalStateException("unexpected implicit constructed encoding");
            case 14:
                return abstractC8801w.mo17947J();
            case 17:
                return abstractC8801w;
            case 18:
                return abstractC8801w.mo17948K();
            default:
                return super.mo2703M0(abstractC8801w);
        }
    }

    @Override // p031b8.AbstractC1084g
    /* JADX INFO: renamed from: N0 */
    public AbstractC8792t mo2704N0(C8805x0 c8805x0) {
        switch (this.f36613c) {
            case 0:
                return new C8775n0(c8805x0.f36714a);
            case 1:
                return AbstractC8741c.m17952B(c8805x0.f36714a);
            case 2:
                byte[] bArr = c8805x0.f36714a;
                if (bArr.length != 1) {
                    throw new IllegalArgumentException("BOOLEAN value should have 1 byte in it");
                }
                byte b9 = bArr[0];
                if (b9 == 0) {
                    return C8747e.f36633c;
                }
                return b9 == -1 ? C8747e.f36634d : new C8747e(b9);
            case 3:
                byte[] bArr2 = c8805x0.f36714a;
                int length = bArr2.length;
                if (length > 1) {
                    return new C8759i(bArr2);
                }
                if (length == 0) {
                    throw new IllegalArgumentException("ENUMERATED has zero length");
                }
                int i11 = bArr2[0] & 255;
                if (i11 >= 16) {
                    return new C8759i(bArr2);
                }
                C8759i[] c8759iArr = C8759i.f36656d;
                C8759i c8759i = c8759iArr[i11];
                if (c8759i == null) {
                    c8759i = new C8759i(bArr2);
                    c8759iArr[i11] = c8759i;
                }
                return c8759i;
            case 4:
            case 17:
            case 18:
            default:
                return super.mo2704N0(c8805x0);
            case 5:
                return new C8787r0(c8805x0.f36714a);
            case 6:
                return C8762j.m17977D(c8805x0.f36714a);
            case 7:
                return new C8793t0(c8805x0.f36714a);
            case 8:
                return new C8796u0(c8805x0.f36714a);
            case 9:
                return new C8768l(c8805x0.f36714a);
            case 10:
                if (c8805x0.f36714a.length == 0) {
                    return C8799v0.f36735b;
                }
                throw new IllegalStateException("malformed NULL encoding encountered");
            case 11:
                return new C8802w0(c8805x0.f36714a);
            case 12:
                return new C8777o(new C8793t0(c8805x0.f36714a));
            case 13:
                byte[] bArr3 = c8805x0.f36714a;
                int length2 = bArr3.length;
                C8783q.m18010C(length2);
                return C8783q.m18011D(length2, false, bArr3);
            case 14:
                return c8805x0;
            case 15:
                return new C8809z0(c8805x0.f36714a);
            case 16:
                byte[] bArr4 = c8805x0.f36714a;
                int length3 = bArr4.length;
                if (length3 <= 4096) {
                    return C8795u.m18035B(length3, false, bArr4);
                }
                throw new IllegalArgumentException("exceeded relative OID contents length limit");
            case 19:
                return new C8743c1(c8805x0.f36714a);
            case 20:
                return C8736a0.m17937B(c8805x0.f36714a);
            case 21:
                return new C8749e1(c8805x0.f36714a);
            case 22:
                return new C8752f1(c8805x0.f36714a);
            case 23:
                return new C8755g1(c8805x0.f36714a);
            case 24:
                return new C8758h1(c8805x0.f36714a);
        }
    }
}
