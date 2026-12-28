package v30;

import b50.AbstractC1064d;
import b50.InterfaceC1063c;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import p474u9.C10205n6;
import p578y9.AbstractC12503la;
import r30.AbstractC8835a;

/* JADX INFO: renamed from: v30.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C10680u extends AbstractC8835a implements InterfaceC1063c {

    /* JADX INFO: renamed from: H */
    public volatile C10660a f42653H;

    /* JADX INFO: renamed from: c */
    public final C10678s f42654c;

    /* JADX INFO: renamed from: d */
    public final byte[] f42655d;

    /* JADX INFO: renamed from: e */
    public final byte[] f42656e;

    /* JADX INFO: renamed from: f */
    public final byte[] f42657f;

    /* JADX INFO: renamed from: s */
    public final byte[] f42658s;

    /* JADX WARN: Illegal instructions before constructor call */
    public C10680u(C10679t c10679t) {
        C10678s c10678s = (C10678s) c10679t.f42644H;
        super(true, c10678s.f42641f);
        this.f42654c = c10678s;
        int i11 = c10678s.f42642g;
        byte[] bArr = c10679t.f42652s;
        if (bArr != null) {
            int i12 = c10678s.f42637b;
            int iM2643d = AbstractC1064d.m2643d(0, bArr);
            if (!AbstractC12503la.m22015g(i12, iM2643d)) {
                throw new IllegalArgumentException("index out of bounds");
            }
            this.f42655d = AbstractC12503la.m22014f(4, i11, bArr);
            int i13 = 4 + i11;
            this.f42656e = AbstractC12503la.m22014f(i13, i11, bArr);
            int i14 = i13 + i11;
            this.f42657f = AbstractC12503la.m22014f(i14, i11, bArr);
            int i15 = i14 + i11;
            this.f42658s = AbstractC12503la.m22014f(i15, i11, bArr);
            int i16 = i15 + i11;
            try {
                C10660a c10660a = (C10660a) AbstractC12503la.m22013e(AbstractC12503la.m22014f(i16, bArr.length - i16, bArr), C10660a.class);
                if (c10660a.f42563L != iM2643d) {
                    throw new IllegalStateException("serialized BDS has wrong index");
                }
                C10678s c10678s2 = (C10678s) c10679t.f42644H;
                this.f42653H = new C10660a(c10660a, c10678s2.f42639d, c10678s2.f42642g);
                return;
            } catch (IOException e2) {
                throw new IllegalArgumentException(e2.getMessage(), e2);
            } catch (ClassNotFoundException e11) {
                throw new IllegalArgumentException(e11.getMessage(), e11);
            }
        }
        byte[] bArr2 = c10679t.f42646a;
        if (bArr2 == null) {
            this.f42655d = new byte[i11];
        } else {
            if (bArr2.length != i11) {
                throw new IllegalArgumentException("size of secretKeySeed needs to be equal size of digest");
            }
            this.f42655d = bArr2;
        }
        byte[] bArr3 = c10679t.f42647b;
        if (bArr3 == null) {
            this.f42656e = new byte[i11];
        } else {
            if (bArr3.length != i11) {
                throw new IllegalArgumentException("size of secretKeyPRF needs to be equal size of digest");
            }
            this.f42656e = bArr3;
        }
        byte[] bArr4 = c10679t.f42648c;
        if (bArr4 == null) {
            this.f42657f = new byte[i11];
        } else {
            if (bArr4.length != i11) {
                throw new IllegalArgumentException("size of publicSeed needs to be equal size of digest");
            }
            this.f42657f = bArr4;
        }
        byte[] bArr5 = c10679t.f42649d;
        if (bArr5 == null) {
            this.f42658s = new byte[i11];
        } else {
            if (bArr5.length != i11) {
                throw new IllegalArgumentException("size of root needs to be equal size of digest");
            }
            this.f42658s = bArr5;
        }
        C10660a c10660a2 = (C10660a) c10679t.f42645L;
        if (c10660a2 == null) {
            C10670k c10670k = new C10670k(new C10668i(1));
            int i17 = c10679t.f42650e;
            C10205n6 c10205n6 = new C10205n6(c10678s.f42643h);
            int i18 = c10678s.f42637b;
            c10660a2 = new C10660a(c10205n6, i18, c10678s.f42638c, (1 << i18) - 1);
            c10660a2.m20004a(bArr4, bArr2, c10670k);
            while (c10660a2.f42563L < i17) {
                c10660a2.m20005b(bArr4, bArr2, c10670k);
            }
        }
        this.f42653H = c10660a2;
        int i19 = c10679t.f42651f;
        if (i19 >= 0 && i19 != this.f42653H.f42564M) {
            throw new IllegalArgumentException("maxIndex set but not reflected in state");
        }
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m20019a() {
        byte[] bArrM2652m;
        synchronized (this) {
            try {
                int i11 = this.f42654c.f42642g;
                int i12 = i11 + 4;
                int i13 = i12 + i11;
                int i14 = i13 + i11;
                byte[] bArr = new byte[i11 + i14];
                AbstractC1064d.m2615C(this.f42653H.f42563L, 0, bArr);
                AbstractC12503la.m22012d(4, bArr, this.f42655d);
                AbstractC12503la.m22012d(i12, bArr, this.f42656e);
                AbstractC12503la.m22012d(i13, bArr, this.f42657f);
                AbstractC12503la.m22012d(i14, bArr, this.f42658s);
                try {
                    C10660a c10660a = this.f42653H;
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                    objectOutputStream.writeObject(c10660a);
                    objectOutputStream.flush();
                    bArrM2652m = AbstractC1064d.m2652m(bArr, byteArrayOutputStream.toByteArray());
                } catch (IOException e2) {
                    throw new RuntimeException("error serializing bds state: " + e2.getMessage());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bArrM2652m;
    }

    @Override // b50.InterfaceC1063c
    public final byte[] getEncoded() {
        byte[] bArrM20019a;
        synchronized (this) {
            bArrM20019a = m20019a();
        }
        return bArrM20019a;
    }
}
