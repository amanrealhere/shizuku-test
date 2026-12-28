package d30;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import p004a3.AbstractC0073a;
import p474u9.AbstractC10256s6;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: d30.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C3848c extends AbstractC3852g {

    /* JADX INFO: renamed from: b */
    public final int f20383b;

    /* JADX INFO: renamed from: c */
    public final C3855j f20384c;

    public C3848c(int i11, C3855j c3855j) {
        super(false);
        if (c3855j == null) {
            throw new NullPointerException("lmsPublicKey");
        }
        this.f20383b = i11;
        this.f20384c = c3855j;
    }

    /* JADX INFO: renamed from: a */
    public static C3848c m11231a(Object obj) {
        if (obj instanceof C3848c) {
            return (C3848c) obj;
        }
        if (obj instanceof DataInputStream) {
            int i11 = ((DataInputStream) obj).readInt();
            if (i11 < 1 || i11 > 8) {
                throw new IOException(AbstractC8471a.m17545f(i11, "L value of HSS public key out of range: "));
            }
            return new C3848c(i11, C3855j.m11239a(obj));
        }
        if (!(obj instanceof byte[])) {
            if (obj instanceof InputStream) {
                return m11231a(AbstractC10256s6.m19524a((InputStream) obj));
            }
            throw new IllegalArgumentException(AbstractC0073a.m158j(obj, "cannot parse "));
        }
        DataInputStream dataInputStream = null;
        try {
            DataInputStream dataInputStream2 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
            try {
                C3848c c3848cM11231a = m11231a(dataInputStream2);
                if (dataInputStream2.available() != 0) {
                    throw new IOException("unexpected data found after HSS public key");
                }
                dataInputStream2.close();
                return c3848cM11231a;
            } catch (Throwable th2) {
                th = th2;
                dataInputStream = dataInputStream2;
                if (dataInputStream != null) {
                    dataInputStream.close();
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
        if (obj == null || C3848c.class != obj.getClass()) {
            return false;
        }
        C3848c c3848c = (C3848c) obj;
        if (this.f20383b != c3848c.f20383b) {
            return false;
        }
        return this.f20384c.equals(c3848c.f20384c);
    }

    @Override // b50.InterfaceC1063c
    public final byte[] getEncoded() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i11 = this.f20383b;
        byteArrayOutputStream.write((byte) (i11 >>> 24));
        byteArrayOutputStream.write((byte) (i11 >>> 16));
        byteArrayOutputStream.write((byte) (i11 >>> 8));
        byteArrayOutputStream.write((byte) i11);
        try {
            byteArrayOutputStream.write(this.f20384c.m11240b());
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e2) {
            throw new RuntimeException(e2.getMessage(), e2);
        }
    }

    public final int hashCode() {
        return this.f20384c.hashCode() + (this.f20383b * 31);
    }
}
