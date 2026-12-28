package d30;

import b50.InterfaceC1063c;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import p004a3.AbstractC0073a;
import p474u9.AbstractC10256s6;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: d30.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C3851f implements InterfaceC1063c {

    /* JADX INFO: renamed from: a */
    public final C3850e f20392a;

    /* JADX INFO: renamed from: b */
    public final byte[] f20393b;

    /* JADX INFO: renamed from: c */
    public final byte[] f20394c;

    public C3851f(C3850e c3850e, byte[] bArr, byte[] bArr2) {
        this.f20392a = c3850e;
        this.f20393b = bArr;
        this.f20394c = bArr2;
    }

    /* JADX INFO: renamed from: a */
    public static C3851f m11232a(Object obj) throws Throwable {
        if (obj instanceof C3851f) {
            return (C3851f) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            int i11 = dataInputStream.readInt();
            C3850e c3850e = (C3850e) C3850e.f20385g.get(Integer.valueOf(i11));
            if (c3850e == null) {
                throw new IOException(AbstractC8471a.m17545f(i11, "unknown LM-OTS type code: "));
            }
            int i12 = c3850e.f20387b;
            byte[] bArr = new byte[i12];
            dataInputStream.readFully(bArr);
            byte[] bArr2 = new byte[c3850e.f20389d * i12];
            dataInputStream.readFully(bArr2);
            return new C3851f(c3850e, bArr, bArr2);
        }
        if (!(obj instanceof byte[])) {
            if (obj instanceof InputStream) {
                return m11232a(AbstractC10256s6.m19524a((InputStream) obj));
            }
            throw new IllegalArgumentException(AbstractC0073a.m158j(obj, "cannot parse "));
        }
        DataInputStream dataInputStream2 = null;
        try {
            DataInputStream dataInputStream3 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
            try {
                C3851f c3851fM11232a = m11232a(dataInputStream3);
                dataInputStream3.close();
                return c3851fM11232a;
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
        if (obj == null || C3851f.class != obj.getClass()) {
            return false;
        }
        C3851f c3851f = (C3851f) obj;
        C3850e c3850e = c3851f.f20392a;
        C3850e c3850e2 = this.f20392a;
        if (c3850e2 == null ? c3850e != null : !c3850e2.equals(c3850e)) {
            return false;
        }
        if (Arrays.equals(this.f20393b, c3851f.f20393b)) {
            return Arrays.equals(this.f20394c, c3851f.f20394c);
        }
        return false;
    }

    @Override // b50.InterfaceC1063c
    public final byte[] getEncoded() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i11 = this.f20392a.f20386a;
        byteArrayOutputStream.write((byte) 0);
        byteArrayOutputStream.write((byte) 0);
        byteArrayOutputStream.write((byte) 0);
        byteArrayOutputStream.write((byte) i11);
        try {
            byteArrayOutputStream.write(this.f20393b);
            try {
                byteArrayOutputStream.write(this.f20394c);
                return byteArrayOutputStream.toByteArray();
            } catch (Exception e2) {
                throw new RuntimeException(e2.getMessage(), e2);
            }
        } catch (Exception e11) {
            throw new RuntimeException(e11.getMessage(), e11);
        }
    }

    public final int hashCode() {
        C3850e c3850e = this.f20392a;
        return Arrays.hashCode(this.f20394c) + AbstractC0073a.m152d((c3850e != null ? c3850e.hashCode() : 0) * 31, 31, this.f20393b);
    }
}
