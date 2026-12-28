package com.google.protobuf;

import ac.AbstractC0239y;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.protobuf.d9 */
/* JADX INFO: loaded from: classes.dex */
public final class C1799d9 extends ByteString {

    /* JADX INFO: renamed from: L */
    public static final int[] f7519L = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, EnumC1814f0.EDITION_MAX_VALUE};

    /* JADX INFO: renamed from: H */
    public final int f7520H;

    /* JADX INFO: renamed from: d */
    public final int f7521d;

    /* JADX INFO: renamed from: e */
    public final ByteString f7522e;

    /* JADX INFO: renamed from: f */
    public final ByteString f7523f;

    /* JADX INFO: renamed from: s */
    public final int f7524s;

    public C1799d9(ByteString byteString, ByteString byteString2) {
        this.f7522e = byteString;
        this.f7523f = byteString2;
        int size = byteString.size();
        this.f7524s = size;
        this.f7521d = byteString2.size() + size;
        this.f7520H = Math.max(byteString.mo3842r(), byteString2.mo3842r()) + 1;
    }

    /* JADX INFO: renamed from: G */
    public static int m3992G(int i11) {
        return i11 >= 47 ? EnumC1814f0.EDITION_MAX_VALUE : f7519L[i11];
    }

    @Override // com.google.protobuf.ByteString
    /* JADX INFO: renamed from: A */
    public final ByteString mo3833A(int i11, int i12) {
        int i13 = this.f7521d;
        int iM3831k = ByteString.m3831k(i11, i12, i13);
        if (iM3831k == 0) {
            return ByteString.f7388b;
        }
        if (iM3831k == i13) {
            return this;
        }
        ByteString byteString = this.f7522e;
        int i14 = this.f7524s;
        if (i12 <= i14) {
            return byteString.mo3833A(i11, i12);
        }
        ByteString byteString2 = this.f7523f;
        return i11 >= i14 ? byteString2.mo3833A(i11 - i14, i12 - i14) : new C1799d9(byteString.mo3833A(i11, byteString.size()), byteString2.mo3833A(0, i12 - i14));
    }

    @Override // com.google.protobuf.ByteString
    /* JADX INFO: renamed from: C */
    public final String mo3835C(Charset charset) {
        return new String(m3834B(), charset);
    }

    @Override // com.google.protobuf.ByteString
    /* JADX INFO: renamed from: E */
    public final void mo3837E(C1909n c1909n) {
        this.f7522e.mo3837E(c1909n);
        this.f7523f.mo3837E(c1909n);
    }

    @Override // com.google.protobuf.ByteString
    /* JADX INFO: renamed from: F */
    public final void mo3838F(AbstractC1993u abstractC1993u) {
        this.f7522e.mo3838F(abstractC1993u);
        this.f7523f.mo3838F(abstractC1993u);
    }

    @Override // com.google.protobuf.ByteString
    /* JADX INFO: renamed from: e */
    public final ByteBuffer mo3839e() {
        return ByteBuffer.wrap(m3834B()).asReadOnlyBuffer();
    }

    @Override // com.google.protobuf.ByteString
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            int size = byteString.size();
            int i11 = this.f7521d;
            if (i11 == size) {
                if (i11 == 0) {
                    return true;
                }
                int i12 = this.f7390a;
                int i13 = byteString.f7390a;
                if (i12 == 0 || i13 == 0 || i12 == i13) {
                    C2025w7 c2025w7 = new C2025w7(this);
                    C1897m c1897mM4722a = c2025w7.m4722a();
                    C2025w7 c2025w8 = new C2025w7(byteString);
                    C1897m c1897mM4722a2 = c2025w8.m4722a();
                    int i14 = 0;
                    int i15 = 0;
                    int i16 = 0;
                    while (true) {
                        int size2 = c1897mM4722a.size() - i14;
                        int size3 = c1897mM4722a2.size() - i15;
                        int iMin = Math.min(size2, size3);
                        if (!(i14 == 0 ? c1897mM4722a.m4301G(c1897mM4722a2, i15, iMin) : c1897mM4722a2.m4301G(c1897mM4722a, i14, iMin))) {
                            break;
                        }
                        i16 += iMin;
                        if (i16 >= i11) {
                            if (i16 == i11) {
                                return true;
                            }
                            throw new IllegalStateException();
                        }
                        if (iMin == size2) {
                            c1897mM4722a = c2025w7.m4722a();
                            i14 = 0;
                        } else {
                            i14 += iMin;
                        }
                        if (iMin == size3) {
                            c1897mM4722a2 = c2025w8.m4722a();
                            i15 = 0;
                        } else {
                            i15 += iMin;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.protobuf.ByteString
    /* JADX INFO: renamed from: h */
    public final byte mo3840h(int i11) {
        ByteString.m3830j(i11, this.f7521d);
        return mo3843s(i11);
    }

    @Override // com.google.protobuf.ByteString, java.lang.Iterable
    public final Iterator iterator() {
        return new C1787c9(this);
    }

    @Override // com.google.protobuf.ByteString
    /* JADX INFO: renamed from: q */
    public final void mo3841q(byte[] bArr, int i11, int i12, int i13) {
        int i14 = i11 + i13;
        ByteString byteString = this.f7522e;
        int i15 = this.f7524s;
        if (i14 <= i15) {
            byteString.mo3841q(bArr, i11, i12, i13);
            return;
        }
        ByteString byteString2 = this.f7523f;
        if (i11 >= i15) {
            byteString2.mo3841q(bArr, i11 - i15, i12, i13);
            return;
        }
        int i16 = i15 - i11;
        byteString.mo3841q(bArr, i11, i12, i16);
        byteString2.mo3841q(bArr, 0, i12 + i16, i13 - i16);
    }

    @Override // com.google.protobuf.ByteString
    /* JADX INFO: renamed from: r */
    public final int mo3842r() {
        return this.f7520H;
    }

    @Override // com.google.protobuf.ByteString
    /* JADX INFO: renamed from: s */
    public final byte mo3843s(int i11) {
        int i12 = this.f7524s;
        return i11 < i12 ? this.f7522e.mo3843s(i11) : this.f7523f.mo3843s(i11 - i12);
    }

    @Override // com.google.protobuf.ByteString
    public final int size() {
        return this.f7521d;
    }

    @Override // com.google.protobuf.ByteString
    /* JADX INFO: renamed from: t */
    public final boolean mo3844t() {
        return this.f7521d >= m3992G(this.f7520H);
    }

    @Override // com.google.protobuf.ByteString
    /* JADX INFO: renamed from: v */
    public final boolean mo3845v() {
        int iMo3849z = this.f7522e.mo3849z(0, 0, this.f7524s);
        ByteString byteString = this.f7523f;
        return byteString.mo3849z(iMo3849z, 0, byteString.size()) == 0;
    }

    @Override // com.google.protobuf.ByteString
    /* JADX INFO: renamed from: w */
    public final AbstractC0239y iterator() {
        return new C1787c9(this);
    }

    @Override // com.google.protobuf.ByteString
    /* JADX INFO: renamed from: x */
    public final AbstractC1957r mo3847x() {
        C1897m c1897m;
        ArrayList<ByteBuffer> arrayList = new ArrayList();
        ArrayDeque arrayDeque = new ArrayDeque(this.f7520H);
        arrayDeque.push(this);
        ByteString byteString = this.f7522e;
        while (byteString instanceof C1799d9) {
            C1799d9 c1799d9 = (C1799d9) byteString;
            arrayDeque.push(c1799d9);
            byteString = c1799d9.f7522e;
        }
        C1897m c1897m2 = (C1897m) byteString;
        while (true) {
            if (!(c1897m2 != null)) {
                int i11 = 0;
                int iRemaining = 0;
                for (ByteBuffer byteBuffer : arrayList) {
                    iRemaining += byteBuffer.remaining();
                    i11 = byteBuffer.hasArray() ? i11 | 1 : byteBuffer.isDirect() ? i11 | 2 : i11 | 4;
                }
                if (i11 == 2) {
                    return new C1933p(iRemaining, arrayList);
                }
                C1773b7 c1773b7 = new C1773b7();
                c1773b7.f7452a = arrayList.iterator();
                c1773b7.f7454c = 0;
                for (ByteBuffer byteBuffer2 : arrayList) {
                    c1773b7.f7454c++;
                }
                c1773b7.f7455d = -1;
                if (!c1773b7.m3936a()) {
                    c1773b7.f7453b = AbstractC2048y6.f8321d;
                    c1773b7.f7455d = 0;
                    c1773b7.f7456e = 0;
                    c1773b7.f7451L = 0L;
                }
                return new C1945q(c1773b7);
            }
            if (c1897m2 == null) {
                throw new NoSuchElementException();
            }
            do {
                if (arrayDeque.isEmpty()) {
                    c1897m = null;
                    break;
                }
                ByteString byteString2 = ((C1799d9) arrayDeque.pop()).f7523f;
                while (byteString2 instanceof C1799d9) {
                    C1799d9 c1799d10 = (C1799d9) byteString2;
                    arrayDeque.push(c1799d10);
                    byteString2 = c1799d10.f7522e;
                }
                c1897m = (C1897m) byteString2;
            } while (c1897m.size() == 0);
            arrayList.add(c1897m2.mo3839e());
            c1897m2 = c1897m;
        }
    }

    @Override // com.google.protobuf.ByteString
    /* JADX INFO: renamed from: y */
    public final int mo3848y(int i11, int i12, int i13) {
        int i14 = i12 + i13;
        ByteString byteString = this.f7522e;
        int i15 = this.f7524s;
        if (i14 <= i15) {
            return byteString.mo3848y(i11, i12, i13);
        }
        ByteString byteString2 = this.f7523f;
        if (i12 >= i15) {
            return byteString2.mo3848y(i11, i12 - i15, i13);
        }
        int i16 = i15 - i12;
        return byteString2.mo3848y(byteString.mo3848y(i11, i12, i16), 0, i13 - i16);
    }

    @Override // com.google.protobuf.ByteString
    /* JADX INFO: renamed from: z */
    public final int mo3849z(int i11, int i12, int i13) {
        int i14 = i12 + i13;
        ByteString byteString = this.f7522e;
        int i15 = this.f7524s;
        if (i14 <= i15) {
            return byteString.mo3849z(i11, i12, i13);
        }
        ByteString byteString2 = this.f7523f;
        if (i12 >= i15) {
            return byteString2.mo3849z(i11, i12 - i15, i13);
        }
        int i16 = i15 - i12;
        return byteString2.mo3849z(byteString.mo3849z(i11, i12, i16), 0, i13 - i16);
    }
}
