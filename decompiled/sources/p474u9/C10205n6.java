package p474u9;

import androidx.datastore.preferences.protobuf.C0371k;
import java.util.ArrayList;
import p005a4.C0099k;
import p410qz.C8783q;
import p578y9.AbstractC12503la;
import q00.AbstractC8471a;
import r50.C8886s;
import v30.C10668i;
import v30.C10670k;

/* JADX INFO: renamed from: u9.n6 */
/* JADX INFO: loaded from: classes.dex */
public final class C10205n6 {

    /* JADX INFO: renamed from: a */
    public Object f41256a;

    /* JADX INFO: renamed from: b */
    public Object f41257b;

    /* JADX INFO: renamed from: c */
    public Object f41258c;

    /* JADX INFO: renamed from: d */
    public Object f41259d;

    public C10205n6(C0371k c0371k) {
        if (c0371k == null) {
            throw new NullPointerException("params == null");
        }
        this.f41256a = c0371k;
        int i11 = c0371k.f1675b;
        this.f41257b = new C0099k(i11, (C8783q) c0371k.f1678e);
        this.f41258c = new byte[i11];
        this.f41259d = new byte[i11];
    }

    /* JADX INFO: renamed from: a */
    public byte[] m19469a(byte[] bArr, int i11, C10670k c10670k) {
        C0099k c0099k = (C0099k) this.f41257b;
        int i12 = ((C0371k) this.f41256a).f1675b;
        if (bArr.length != i12) {
            throw new IllegalArgumentException(AbstractC8471a.m17546g(i12, "startHash needs to be ", "bytes"));
        }
        c10670k.mo20014a();
        if (i11 > 15) {
            throw new IllegalArgumentException("max chain length must not be greater than w");
        }
        if (i11 == 0) {
            return bArr;
        }
        byte[] bArrM19469a = m19469a(bArr, i11 - 1, c10670k);
        C10668i c10668i = new C10668i(1);
        c10668i.f42605c = c10670k.f42603a;
        c10668i.f42604b = c10670k.f42604b;
        c10668i.f42592e = c10670k.f42598e;
        c10668i.f42593f = c10670k.f42599f;
        c10668i.f42594g = i11 - 1;
        c10668i.f42606d = 0;
        C10670k c10670k2 = new C10670k(c10668i);
        byte[] bArrM315l = c0099k.m315l((byte[]) this.f41259d, c10670k2.mo20014a());
        C10668i c10668i2 = new C10668i(1);
        c10668i2.f42605c = c10670k2.f42603a;
        c10668i2.f42604b = c10670k2.f42604b;
        c10668i2.f42592e = c10670k2.f42598e;
        c10668i2.f42593f = c10670k2.f42599f;
        c10668i2.f42594g = c10670k2.f42600g;
        c10668i2.f42606d = 1;
        byte[] bArrM315l2 = c0099k.m315l((byte[]) this.f41259d, new C10670k(c10668i2).mo20014a());
        byte[] bArr2 = new byte[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            bArr2[i13] = (byte) (bArrM19469a[i13] ^ bArrM315l2[i13]);
        }
        int length = bArrM315l.length;
        int i14 = c0099k.f267b;
        if (length != i14) {
            throw new IllegalArgumentException("wrong key length");
        }
        if (i12 == i14) {
            return c0099k.m320q(0, bArrM315l, bArr2);
        }
        throw new IllegalArgumentException("wrong in length");
    }

    /* JADX INFO: renamed from: b */
    public C8886s m19470b(C10670k c10670k) {
        C0371k c0371k = (C0371k) this.f41256a;
        byte[][] bArr = new byte[c0371k.f1677d][];
        int i11 = 0;
        while (true) {
            int i12 = c0371k.f1677d;
            if (i11 >= i12) {
                C8886s c8886s = new C8886s();
                if (c0371k == null) {
                    throw new NullPointerException("params == null");
                }
                for (byte[] bArr2 : bArr) {
                    if (bArr2 == null) {
                        throw new NullPointerException("publicKey byte array == null");
                    }
                }
                if (bArr.length != c0371k.f1677d) {
                    throw new IllegalArgumentException("wrong publicKey size");
                }
                for (byte[] bArr3 : bArr) {
                    if (bArr3.length != c0371k.f1675b) {
                        throw new IllegalArgumentException("wrong publicKey format");
                    }
                }
                c8886s.f37036a = AbstractC12503la.m22011c(bArr);
                return c8886s;
            }
            C10668i c10668i = new C10668i(1);
            c10668i.f42605c = c10670k.f42603a;
            c10668i.f42604b = c10670k.f42604b;
            c10668i.f42592e = c10670k.f42598e;
            c10668i.f42593f = i11;
            c10668i.f42594g = c10670k.f42600g;
            c10668i.f42606d = c10670k.f42606d;
            c10670k = new C10670k(c10668i);
            if (i11 < 0 || i11 >= i12) {
                throw new IllegalArgumentException("index out of bounds");
            }
            bArr[i11] = m19469a(((C0099k) this.f41257b).m315l((byte[]) this.f41258c, AbstractC12503la.m22016h(32, i11)), 15, c10670k);
            i11++;
        }
    }

    /* JADX INFO: renamed from: c */
    public byte[] m19471c(byte[] bArr, C10670k c10670k) {
        C10668i c10668i = new C10668i(1);
        c10668i.f42605c = c10670k.f42603a;
        c10668i.f42604b = c10670k.f42604b;
        c10668i.f42592e = c10670k.f42598e;
        return ((C0099k) this.f41257b).m315l(bArr, new C10670k(c10668i).mo20014a());
    }

    /* JADX INFO: renamed from: d */
    public void m19472d(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int i11 = ((C0371k) this.f41256a).f1675b;
        if (length != i11) {
            throw new IllegalArgumentException("size of secretKeySeed needs to be equal to size of digest");
        }
        if (bArr2 == null) {
            throw new NullPointerException("publicSeed == null");
        }
        if (bArr2.length != i11) {
            throw new IllegalArgumentException("size of publicSeed needs to be equal to size of digest");
        }
        this.f41258c = bArr;
        this.f41259d = bArr2;
    }

    public /* synthetic */ C10205n6(Object obj) {
        this.f41257b = null;
        this.f41258c = null;
        this.f41259d = null;
        this.f41256a = obj;
    }

    public /* synthetic */ C10205n6(Object obj, Object obj2, Object obj3, Object obj4) {
        this.f41256a = obj;
        this.f41257b = obj2;
        this.f41258c = obj3;
        this.f41259d = obj4;
    }

    public C10205n6(String str, String str2, ArrayList arrayList, String str3) {
        str.getClass();
        this.f41256a = str;
        str2.getClass();
        this.f41257b = str2;
        this.f41258c = arrayList;
        this.f41259d = str3;
    }
}
