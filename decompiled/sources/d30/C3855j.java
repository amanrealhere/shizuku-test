package d30;

import b50.AbstractC1064d;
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

/* JADX INFO: renamed from: d30.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C3855j extends AbstractC3852g {

    /* JADX INFO: renamed from: b */
    public final C3857l f20408b;

    /* JADX INFO: renamed from: c */
    public final C3850e f20409c;

    /* JADX INFO: renamed from: d */
    public final byte[] f20410d;

    /* JADX INFO: renamed from: e */
    public final byte[] f20411e;

    public C3855j(C3857l c3857l, C3850e c3850e, byte[] bArr, byte[] bArr2) {
        super(false);
        this.f20408b = c3857l;
        this.f20409c = c3850e;
        this.f20410d = AbstractC1064d.m2647h(bArr2);
        this.f20411e = AbstractC1064d.m2647h(bArr);
    }

    /* JADX INFO: renamed from: a */
    public static C3855j m11239a(Object obj) throws Throwable {
        if (obj instanceof C3855j) {
            return (C3855j) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            int i11 = dataInputStream.readInt();
            C3857l c3857l = (C3857l) C3857l.f20416e.get(Integer.valueOf(i11));
            if (c3857l == null) {
                throw new IOException(AbstractC8471a.m17545f(i11, "unknown LMS type code: "));
            }
            int i12 = dataInputStream.readInt();
            C3850e c3850e = (C3850e) C3850e.f20385g.get(Integer.valueOf(i12));
            if (c3850e == null) {
                throw new IOException(AbstractC8471a.m17545f(i12, "unknown LM-OTS type code: "));
            }
            byte[] bArr = new byte[16];
            dataInputStream.readFully(bArr);
            byte[] bArr2 = new byte[c3857l.f20418b];
            dataInputStream.readFully(bArr2);
            return new C3855j(c3857l, c3850e, bArr2, bArr);
        }
        if (!(obj instanceof byte[])) {
            if (obj instanceof InputStream) {
                return m11239a(AbstractC10256s6.m19524a((InputStream) obj));
            }
            throw new IllegalArgumentException(AbstractC0073a.m158j(obj, "cannot parse "));
        }
        DataInputStream dataInputStream2 = null;
        try {
            DataInputStream dataInputStream3 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
            try {
                C3855j c3855jM11239a = m11239a(dataInputStream3);
                if (dataInputStream3.available() != 0) {
                    throw new IOException("unexpected data found after LMS public key");
                }
                dataInputStream3.close();
                return c3855jM11239a;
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

    /* JADX INFO: renamed from: b */
    public final byte[] m11240b() {
        C4208e c4208e = new C4208e(7);
        c4208e.m11672d0(this.f20408b.f20417a);
        c4208e.m11672d0(this.f20409c.f20386a);
        c4208e.m11655I(this.f20410d);
        c4208e.m11655I(this.f20411e);
        return ((ByteArrayOutputStream) c4208e.f21324b).toByteArray();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C3855j.class != obj.getClass()) {
            return false;
        }
        C3855j c3855j = (C3855j) obj;
        if (this.f20408b.equals(c3855j.f20408b) && this.f20409c.equals(c3855j.f20409c) && Arrays.equals(this.f20410d, c3855j.f20410d)) {
            return Arrays.equals(this.f20411e, c3855j.f20411e);
        }
        return false;
    }

    @Override // b50.InterfaceC1063c
    public final byte[] getEncoded() {
        return m11240b();
    }

    public final int hashCode() {
        return AbstractC1064d.m2664y(this.f20411e) + ((AbstractC1064d.m2664y(this.f20410d) + ((this.f20409c.hashCode() + (this.f20408b.hashCode() * 31)) * 31)) * 31);
    }
}
