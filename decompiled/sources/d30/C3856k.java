package d30;

import b50.InterfaceC1063c;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import p004a3.AbstractC0073a;
import p115e8.C4208e;
import p474u9.AbstractC10256s6;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: d30.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C3856k implements InterfaceC1063c {

    /* JADX INFO: renamed from: a */
    public final int f20412a;

    /* JADX INFO: renamed from: b */
    public final C3851f f20413b;

    /* JADX INFO: renamed from: c */
    public final C3857l f20414c;

    /* JADX INFO: renamed from: d */
    public final byte[][] f20415d;

    public C3856k(int i11, C3851f c3851f, C3857l c3857l, byte[][] bArr) {
        this.f20412a = i11;
        this.f20413b = c3851f;
        this.f20414c = c3857l;
        this.f20415d = bArr;
    }

    /* JADX INFO: renamed from: a */
    public static C3856k m11241a(Object obj) throws Throwable {
        if (obj instanceof C3856k) {
            return (C3856k) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            int i11 = dataInputStream.readInt();
            C3851f c3851fM11232a = C3851f.m11232a(obj);
            int i12 = dataInputStream.readInt();
            C3857l c3857l = (C3857l) C3857l.f20416e.get(Integer.valueOf(i12));
            if (c3857l == null) {
                throw new IOException(AbstractC8471a.m17545f(i12, "unknown LMS type code: "));
            }
            int i13 = c3857l.f20419c;
            byte[][] bArr = new byte[i13][];
            for (int i14 = 0; i14 < i13; i14++) {
                byte[] bArr2 = new byte[c3857l.f20418b];
                bArr[i14] = bArr2;
                dataInputStream.readFully(bArr2);
            }
            return new C3856k(i11, c3851fM11232a, c3857l, bArr);
        }
        if (!(obj instanceof byte[])) {
            if (obj instanceof InputStream) {
                return m11241a(AbstractC10256s6.m19524a((InputStream) obj));
            }
            throw new IllegalArgumentException(AbstractC0073a.m158j(obj, "cannot parse "));
        }
        DataInputStream dataInputStream2 = null;
        try {
            DataInputStream dataInputStream3 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
            try {
                C3856k c3856kM11241a = m11241a(dataInputStream3);
                dataInputStream3.close();
                return c3856kM11241a;
            } catch (Throwable th2) {
                th = th2;
                dataInputStream2 = dataInputStream3;
                if (dataInputStream2 != null) {
                    dataInputStream2.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C3856k.class != obj.getClass()) {
            return false;
        }
        C3856k c3856k = (C3856k) obj;
        C3857l c3857l = c3856k.f20414c;
        C3851f c3851f = c3856k.f20413b;
        if (this.f20412a != c3856k.f20412a) {
            return false;
        }
        C3851f c3851f2 = this.f20413b;
        if (c3851f2 == null ? c3851f != null : !c3851f2.equals(c3851f)) {
            return false;
        }
        C3857l c3857l2 = this.f20414c;
        if (c3857l2 == null ? c3857l == null : c3857l2.equals(c3857l)) {
            return Arrays.deepEquals(this.f20415d, c3856k.f20415d);
        }
        return false;
    }

    @Override // b50.InterfaceC1063c
    public final byte[] getEncoded() {
        C4208e c4208e = new C4208e(7);
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) c4208e.f21324b;
        c4208e.m11672d0(this.f20412a);
        c4208e.m11655I(this.f20413b.getEncoded());
        c4208e.m11672d0(this.f20414c.f20417a);
        try {
            for (byte[] bArr : this.f20415d) {
                byteArrayOutputStream.write(bArr);
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e2) {
            throw new RuntimeException(e2.getMessage(), e2);
        }
    }

    public final int hashCode() {
        int i11 = this.f20412a * 31;
        C3851f c3851f = this.f20413b;
        int iHashCode = (i11 + (c3851f != null ? c3851f.hashCode() : 0)) * 31;
        C3857l c3857l = this.f20414c;
        return Arrays.deepHashCode(this.f20415d) + ((iHashCode + (c3857l != null ? c3857l.hashCode() : 0)) * 31);
    }
}
