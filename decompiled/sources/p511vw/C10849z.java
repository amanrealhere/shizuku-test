package p511vw;

import com.google.protobuf.C1883k9;
import com.google.protobuf.C2025w7;
import com.google.protobuf.EnumC1814f0;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: vw.z */
/* JADX INFO: loaded from: classes2.dex */
public final class C10849z extends AbstractC10817d {

    /* JADX INFO: renamed from: H */
    public static final int[] f43173H;

    /* JADX INFO: renamed from: b */
    public final int f43174b;

    /* JADX INFO: renamed from: c */
    public final AbstractC10817d f43175c;

    /* JADX INFO: renamed from: d */
    public final AbstractC10817d f43176d;

    /* JADX INFO: renamed from: e */
    public final int f43177e;

    /* JADX INFO: renamed from: f */
    public final int f43178f;

    /* JADX INFO: renamed from: s */
    public int f43179s = 0;

    static {
        ArrayList arrayList = new ArrayList();
        int i11 = 1;
        int i12 = 1;
        while (i11 > 0) {
            arrayList.add(Integer.valueOf(i11));
            int i13 = i12 + i11;
            i12 = i11;
            i11 = i13;
        }
        arrayList.add(Integer.valueOf(EnumC1814f0.EDITION_MAX_VALUE));
        f43173H = new int[arrayList.size()];
        int i14 = 0;
        while (true) {
            int[] iArr = f43173H;
            if (i14 >= iArr.length) {
                return;
            }
            iArr[i14] = ((Integer) arrayList.get(i14)).intValue();
            i14++;
        }
    }

    public C10849z(AbstractC10817d abstractC10817d, AbstractC10817d abstractC10817d2) {
        this.f43175c = abstractC10817d;
        this.f43176d = abstractC10817d2;
        int size = abstractC10817d.size();
        this.f43177e = size;
        this.f43174b = abstractC10817d2.size() + size;
        this.f43178f = Math.max(abstractC10817d.mo20160k(), abstractC10817d2.mo20160k()) + 1;
    }

    public final boolean equals(Object obj) {
        int iMo20165t;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC10817d) {
            AbstractC10817d abstractC10817d = (AbstractC10817d) obj;
            int size = abstractC10817d.size();
            int i11 = this.f43174b;
            if (i11 == size) {
                if (i11 == 0) {
                    return true;
                }
                if (this.f43179s == 0 || (iMo20165t = abstractC10817d.mo20165t()) == 0 || this.f43179s == iMo20165t) {
                    C2025w7 c2025w7 = new C2025w7(this);
                    C10846w c10846wM4723b = c2025w7.m4723b();
                    C2025w7 c2025w8 = new C2025w7(abstractC10817d);
                    C10846w c10846wM4723b2 = c2025w8.m4723b();
                    int i12 = 0;
                    int i13 = 0;
                    int i14 = 0;
                    while (true) {
                        int length = c10846wM4723b.f43171b.length - i12;
                        int length2 = c10846wM4723b2.f43171b.length - i13;
                        int iMin = Math.min(length, length2);
                        if (!(i12 == 0 ? c10846wM4723b.m20224y(c10846wM4723b2, i13, iMin) : c10846wM4723b2.m20224y(c10846wM4723b, i12, iMin))) {
                            break;
                        }
                        i14 += iMin;
                        if (i14 >= i11) {
                            if (i14 == i11) {
                                return true;
                            }
                            throw new IllegalStateException();
                        }
                        if (iMin == length) {
                            c10846wM4723b = c2025w7.m4723b();
                            i12 = 0;
                        } else {
                            i12 += iMin;
                        }
                        if (iMin == length2) {
                            c10846wM4723b2 = c2025w8.m4723b();
                            i13 = 0;
                        } else {
                            i13 += iMin;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iMo20163r = this.f43179s;
        if (iMo20163r == 0) {
            int i11 = this.f43174b;
            iMo20163r = mo20163r(i11, 0, i11);
            if (iMo20163r == 0) {
                iMo20163r = 1;
            }
            this.f43179s = iMo20163r;
        }
        return iMo20163r;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C1883k9(this);
    }

    @Override // p511vw.AbstractC10817d
    /* JADX INFO: renamed from: j */
    public final void mo20159j(byte[] bArr, int i11, int i12, int i13) {
        int i14 = i11 + i13;
        AbstractC10817d abstractC10817d = this.f43175c;
        int i15 = this.f43177e;
        if (i14 <= i15) {
            abstractC10817d.mo20159j(bArr, i11, i12, i13);
            return;
        }
        AbstractC10817d abstractC10817d2 = this.f43176d;
        if (i11 >= i15) {
            abstractC10817d2.mo20159j(bArr, i11 - i15, i12, i13);
            return;
        }
        int i16 = i15 - i11;
        abstractC10817d.mo20159j(bArr, i11, i12, i16);
        abstractC10817d2.mo20159j(bArr, 0, i12 + i16, i13 - i16);
    }

    @Override // p511vw.AbstractC10817d
    /* JADX INFO: renamed from: k */
    public final int mo20160k() {
        return this.f43178f;
    }

    @Override // p511vw.AbstractC10817d
    /* JADX INFO: renamed from: l */
    public final boolean mo20161l() {
        return this.f43174b >= f43173H[this.f43178f];
    }

    @Override // p511vw.AbstractC10817d
    /* JADX INFO: renamed from: m */
    public final boolean mo20162m() {
        int iMo20164s = this.f43175c.mo20164s(0, 0, this.f43177e);
        AbstractC10817d abstractC10817d = this.f43176d;
        return abstractC10817d.mo20164s(iMo20164s, 0, abstractC10817d.size()) == 0;
    }

    @Override // p511vw.AbstractC10817d
    /* JADX INFO: renamed from: r */
    public final int mo20163r(int i11, int i12, int i13) {
        int i14 = i12 + i13;
        AbstractC10817d abstractC10817d = this.f43175c;
        int i15 = this.f43177e;
        if (i14 <= i15) {
            return abstractC10817d.mo20163r(i11, i12, i13);
        }
        AbstractC10817d abstractC10817d2 = this.f43176d;
        if (i12 >= i15) {
            return abstractC10817d2.mo20163r(i11, i12 - i15, i13);
        }
        int i16 = i15 - i12;
        return abstractC10817d2.mo20163r(abstractC10817d.mo20163r(i11, i12, i16), 0, i13 - i16);
    }

    @Override // p511vw.AbstractC10817d
    /* JADX INFO: renamed from: s */
    public final int mo20164s(int i11, int i12, int i13) {
        int i14 = i12 + i13;
        AbstractC10817d abstractC10817d = this.f43175c;
        int i15 = this.f43177e;
        if (i14 <= i15) {
            return abstractC10817d.mo20164s(i11, i12, i13);
        }
        AbstractC10817d abstractC10817d2 = this.f43176d;
        if (i12 >= i15) {
            return abstractC10817d2.mo20164s(i11, i12 - i15, i13);
        }
        int i16 = i15 - i12;
        return abstractC10817d2.mo20164s(abstractC10817d.mo20164s(i11, i12, i16), 0, i13 - i16);
    }

    @Override // p511vw.AbstractC10817d
    public final int size() {
        return this.f43174b;
    }

    @Override // p511vw.AbstractC10817d
    /* JADX INFO: renamed from: t */
    public final int mo20165t() {
        return this.f43179s;
    }

    @Override // p511vw.AbstractC10817d
    /* JADX INFO: renamed from: v */
    public final String mo20166v() {
        byte[] bArr;
        int i11 = this.f43174b;
        if (i11 == 0) {
            bArr = AbstractC10842s.f43167a;
        } else {
            byte[] bArr2 = new byte[i11];
            mo20159j(bArr2, 0, 0, i11);
            bArr = bArr2;
        }
        return new String(bArr, "UTF-8");
    }

    @Override // p511vw.AbstractC10817d
    /* JADX INFO: renamed from: x */
    public final void mo20168x(OutputStream outputStream, int i11, int i12) {
        int i13 = i11 + i12;
        AbstractC10817d abstractC10817d = this.f43175c;
        int i14 = this.f43177e;
        if (i13 <= i14) {
            abstractC10817d.mo20168x(outputStream, i11, i12);
            return;
        }
        AbstractC10817d abstractC10817d2 = this.f43176d;
        if (i11 >= i14) {
            abstractC10817d2.mo20168x(outputStream, i11 - i14, i12);
            return;
        }
        int i15 = i14 - i11;
        abstractC10817d.mo20168x(outputStream, i11, i15);
        abstractC10817d2.mo20168x(outputStream, 0, i12 - i15);
    }
}
