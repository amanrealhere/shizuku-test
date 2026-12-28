package p511vw;

import ac.C0225k;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: vw.w */
/* JADX INFO: loaded from: classes2.dex */
public class C10846w extends AbstractC10817d {

    /* JADX INFO: renamed from: b */
    public final byte[] f43171b;

    /* JADX INFO: renamed from: c */
    public int f43172c = 0;

    public C10846w(byte[] bArr) {
        this.f43171b = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC10817d) || size() != ((AbstractC10817d) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (obj instanceof C10846w) {
            return m20224y((C10846w) obj, 0, size());
        }
        if (obj instanceof C10849z) {
            return obj.equals(this);
        }
        String strValueOf = String.valueOf(obj.getClass());
        throw new IllegalArgumentException(AbstractC0073a.m167s(new StringBuilder(strValueOf.length() + 49), "Has a new type of ByteString been created? Found ", strValueOf));
    }

    public final int hashCode() {
        int iMo20163r = this.f43172c;
        if (iMo20163r == 0) {
            int size = size();
            iMo20163r = mo20163r(size, 0, size);
            if (iMo20163r == 0) {
                iMo20163r = 1;
            }
            this.f43172c = iMo20163r;
        }
        return iMo20163r;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new C0225k(this);
    }

    @Override // p511vw.AbstractC10817d
    /* JADX INFO: renamed from: j */
    public void mo20159j(byte[] bArr, int i11, int i12, int i13) {
        System.arraycopy(this.f43171b, i11, bArr, i12, i13);
    }

    @Override // p511vw.AbstractC10817d
    /* JADX INFO: renamed from: k */
    public final int mo20160k() {
        return 0;
    }

    @Override // p511vw.AbstractC10817d
    /* JADX INFO: renamed from: l */
    public final boolean mo20161l() {
        return true;
    }

    @Override // p511vw.AbstractC10817d
    /* JADX INFO: renamed from: m */
    public final boolean mo20162m() {
        byte[] bArr = this.f43171b;
        return AbstractC10818d0.m20171c(0, bArr.length, bArr) == 0;
    }

    @Override // p511vw.AbstractC10817d
    /* JADX INFO: renamed from: r */
    public final int mo20163r(int i11, int i12, int i13) {
        for (int i14 = i12; i14 < i12 + i13; i14++) {
            i11 = (i11 * 31) + this.f43171b[i14];
        }
        return i11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0018, code lost:
    
        if (r6[r8] > (-65)) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x001c, code lost:
    
        r8 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0049, code lost:
    
        if (r6[r8] > (-65)) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0092, code lost:
    
        if (r6[r7] > (-65)) goto L59;
     */
    @Override // p511vw.AbstractC10817d
    /* JADX INFO: renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int mo20164s(int i11, int i12, int i13) {
        byte b9;
        int i14;
        int i15;
        int i16 = i13 + i12;
        byte[] bArr = this.f43171b;
        if (i11 != 0) {
            if (i12 >= i16) {
                return i11;
            }
            byte b11 = (byte) i11;
            if (b11 < -32) {
                if (b11 >= -62) {
                    i15 = i12 + 1;
                }
                return -1;
            }
            if (b11 < -16) {
                byte b12 = (byte) (~(i11 >> 8));
                if (b12 == 0) {
                    int i17 = i12 + 1;
                    byte b13 = bArr[i12];
                    if (i17 >= i16) {
                        return AbstractC10818d0.m20169a(b11, b13);
                    }
                    i12 = i17;
                    b12 = b13;
                }
                if (b12 <= -65 && ((b11 != -32 || b12 >= -96) && (b11 != -19 || b12 < -96))) {
                    i15 = i12 + 1;
                }
            } else {
                byte b14 = (byte) (~(i11 >> 8));
                if (b14 == 0) {
                    i14 = i12 + 1;
                    b14 = bArr[i12];
                    if (i14 >= i16) {
                        return AbstractC10818d0.m20169a(b11, b14);
                    }
                    b9 = 0;
                } else {
                    b9 = (byte) (i11 >> 16);
                    i14 = i12;
                }
                if (b9 == 0) {
                    int i18 = i14 + 1;
                    byte b15 = bArr[i14];
                    if (i18 >= i16) {
                        if (b11 > -12 || b14 > -65 || b15 > -65) {
                            return -1;
                        }
                        return ((b14 << 8) ^ b11) ^ (b15 << 16);
                    }
                    b9 = b15;
                    i14 = i18;
                }
                if (b14 <= -65) {
                    if ((((b14 + 112) + (b11 << 28)) >> 30) == 0 && b9 <= -65) {
                        i12 = i14 + 1;
                    }
                }
            }
            return -1;
        }
        return AbstractC10818d0.m20171c(i12, i16, bArr);
    }

    @Override // p511vw.AbstractC10817d
    public int size() {
        return this.f43171b.length;
    }

    @Override // p511vw.AbstractC10817d
    /* JADX INFO: renamed from: t */
    public final int mo20165t() {
        return this.f43172c;
    }

    @Override // p511vw.AbstractC10817d
    /* JADX INFO: renamed from: v */
    public final String mo20166v() {
        byte[] bArr = this.f43171b;
        return new String(bArr, 0, bArr.length, "UTF-8");
    }

    @Override // p511vw.AbstractC10817d
    /* JADX INFO: renamed from: x */
    public final void mo20168x(OutputStream outputStream, int i11, int i12) throws IOException {
        outputStream.write(this.f43171b, i11, i12);
    }

    /* JADX INFO: renamed from: y */
    public final boolean m20224y(C10846w c10846w, int i11, int i12) {
        byte[] bArr = c10846w.f43171b;
        int length = bArr.length;
        byte[] bArr2 = this.f43171b;
        if (i12 > length) {
            int length2 = bArr2.length;
            StringBuilder sb2 = new StringBuilder(40);
            sb2.append("Length too large: ");
            sb2.append(i12);
            sb2.append(length2);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (i11 + i12 <= bArr.length) {
            int i13 = 0;
            while (i13 < i12) {
                if (bArr2[i13] != bArr[i11]) {
                    return false;
                }
                i13++;
                i11++;
            }
            return true;
        }
        int length3 = c10846w.f43171b.length;
        StringBuilder sb3 = new StringBuilder(59);
        sb3.append("Ran off end of other: ");
        sb3.append(i11);
        sb3.append(ArcCommonLog.TAG_COMMA);
        sb3.append(i12);
        sb3.append(ArcCommonLog.TAG_COMMA);
        sb3.append(length3);
        throw new IllegalArgumentException(sb3.toString());
    }
}
