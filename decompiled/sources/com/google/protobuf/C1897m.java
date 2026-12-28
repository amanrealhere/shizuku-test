package com.google.protobuf;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.protobuf.m */
/* JADX INFO: loaded from: classes.dex */
public class C1897m extends ByteString {

    /* JADX INFO: renamed from: d */
    public final byte[] f7812d;

    public C1897m(byte[] bArr) {
        bArr.getClass();
        this.f7812d = bArr;
    }

    @Override // com.google.protobuf.ByteString
    /* JADX INFO: renamed from: A */
    public final ByteString mo3833A(int i11, int i12) {
        int iM3831k = ByteString.m3831k(i11, i12, size());
        return iM3831k == 0 ? ByteString.f7388b : new C1885l(mo4240H() + i11, iM3831k, this.f7812d);
    }

    @Override // com.google.protobuf.ByteString
    /* JADX INFO: renamed from: C */
    public final String mo3835C(Charset charset) {
        return new String(this.f7812d, mo4240H(), size(), charset);
    }

    @Override // com.google.protobuf.ByteString
    /* JADX INFO: renamed from: E */
    public final void mo3837E(C1909n c1909n) throws IOException {
        c1909n.write(m3834B());
    }

    @Override // com.google.protobuf.ByteString
    /* JADX INFO: renamed from: F */
    public final void mo3838F(AbstractC1993u abstractC1993u) {
        abstractC1993u.mo4584a(mo4240H(), size(), this.f7812d);
    }

    /* JADX INFO: renamed from: G */
    public final boolean m4301G(C1897m c1897m, int i11, int i12) {
        if (i12 > c1897m.size()) {
            throw new IllegalArgumentException("Length too large: " + i12 + size());
        }
        int i13 = i11 + i12;
        if (i13 > c1897m.size()) {
            StringBuilder sbM8502s = AbstractC2834b.m8502s("Ran off end of other: ", ArcCommonLog.TAG_COMMA, ArcCommonLog.TAG_COMMA, i11, i12);
            sbM8502s.append(c1897m.size());
            throw new IllegalArgumentException(sbM8502s.toString());
        }
        if (!(c1897m instanceof C1897m)) {
            return c1897m.mo3833A(i11, i13).equals(mo3833A(0, i12));
        }
        byte[] bArr = c1897m.f7812d;
        int iMo4240H = mo4240H() + i12;
        int iMo4240H2 = mo4240H();
        int iMo4240H3 = c1897m.mo4240H() + i11;
        while (iMo4240H2 < iMo4240H) {
            if (this.f7812d[iMo4240H2] != bArr[iMo4240H3]) {
                return false;
            }
            iMo4240H2++;
            iMo4240H3++;
        }
        return true;
    }

    /* JADX INFO: renamed from: H */
    public int mo4240H() {
        return 0;
    }

    @Override // com.google.protobuf.ByteString
    /* JADX INFO: renamed from: e */
    public final ByteBuffer mo3839e() {
        return ByteBuffer.wrap(this.f7812d, mo4240H(), size()).asReadOnlyBuffer();
    }

    @Override // com.google.protobuf.ByteString
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof ByteString) && size() == ((ByteString) obj).size()) {
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof C1897m)) {
                return obj.equals(this);
            }
            C1897m c1897m = (C1897m) obj;
            int i11 = this.f7390a;
            int i12 = c1897m.f7390a;
            if (i11 == 0 || i12 == 0 || i11 == i12) {
                return m4301G(c1897m, 0, size());
            }
        }
        return false;
    }

    @Override // com.google.protobuf.ByteString
    /* JADX INFO: renamed from: h */
    public byte mo3840h(int i11) {
        return this.f7812d[i11];
    }

    @Override // com.google.protobuf.ByteString, java.lang.Iterable
    public final Iterator iterator() {
        return new C1873k(this);
    }

    @Override // com.google.protobuf.ByteString
    /* JADX INFO: renamed from: q */
    public void mo3841q(byte[] bArr, int i11, int i12, int i13) {
        System.arraycopy(this.f7812d, i11, bArr, i12, i13);
    }

    @Override // com.google.protobuf.ByteString
    /* JADX INFO: renamed from: r */
    public final int mo3842r() {
        return 0;
    }

    @Override // com.google.protobuf.ByteString
    /* JADX INFO: renamed from: s */
    public byte mo3843s(int i11) {
        return this.f7812d[i11];
    }

    @Override // com.google.protobuf.ByteString
    public int size() {
        return this.f7812d.length;
    }

    @Override // com.google.protobuf.ByteString
    /* JADX INFO: renamed from: t */
    public final boolean mo3844t() {
        return true;
    }

    @Override // com.google.protobuf.ByteString
    /* JADX INFO: renamed from: v */
    public final boolean mo3845v() {
        int iMo4240H = mo4240H();
        return AbstractC1932oa.f7904a.m4315d(iMo4240H, size() + iMo4240H, this.f7812d);
    }

    @Override // com.google.protobuf.ByteString
    /* JADX INFO: renamed from: x */
    public final AbstractC1957r mo3847x() {
        return AbstractC1957r.m4544h(this.f7812d, mo4240H(), size(), true);
    }

    @Override // com.google.protobuf.ByteString
    /* JADX INFO: renamed from: y */
    public final int mo3848y(int i11, int i12, int i13) {
        int iMo4240H = mo4240H() + i12;
        Charset charset = AbstractC2048y6.f8318a;
        for (int i14 = iMo4240H; i14 < iMo4240H + i13; i14++) {
            i11 = (i11 * 31) + this.f7812d[i14];
        }
        return i11;
    }

    @Override // com.google.protobuf.ByteString
    /* JADX INFO: renamed from: z */
    public final int mo3849z(int i11, int i12, int i13) {
        int iMo4240H = mo4240H() + i12;
        return AbstractC1932oa.f7904a.m4316e(this.f7812d, i11, iMo4240H, i13 + iMo4240H);
    }
}
