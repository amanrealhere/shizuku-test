package v30;

import b50.AbstractC1064d;
import b50.InterfaceC1063c;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import p578y9.AbstractC12503la;
import r30.AbstractC8835a;

/* JADX INFO: renamed from: v30.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C10675p extends AbstractC8835a implements InterfaceC1063c {

    /* JADX INFO: renamed from: H */
    public volatile long f42622H;

    /* JADX INFO: renamed from: L */
    public volatile C10661b f42623L;

    /* JADX INFO: renamed from: c */
    public final C10673n f42624c;

    /* JADX INFO: renamed from: d */
    public final byte[] f42625d;

    /* JADX INFO: renamed from: e */
    public final byte[] f42626e;

    /* JADX INFO: renamed from: f */
    public final byte[] f42627f;

    /* JADX INFO: renamed from: s */
    public final byte[] f42628s;

    /* JADX WARN: Illegal instructions before constructor call */
    public C10675p(C10674o c10674o) {
        C10673n c10673n = c10674o.f42612a;
        C10678s c10678s = c10673n.f42609b;
        super(true, c10678s.f42641f);
        this.f42624c = c10673n;
        int i11 = c10678s.f42642g;
        byte[] bArr = c10674o.f42620i;
        if (bArr != null) {
            if (c10674o.f42621j == null) {
                throw new NullPointerException("xmss == null");
            }
            int i12 = c10673n.f42610c;
            int i13 = (i12 + 7) / 8;
            this.f42622H = AbstractC12503la.m22009a(i13, bArr);
            if (!AbstractC12503la.m22015g(i12, this.f42622H)) {
                throw new IllegalArgumentException("index out of bounds");
            }
            this.f42625d = AbstractC12503la.m22014f(i13, i11, bArr);
            int i14 = i13 + i11;
            this.f42626e = AbstractC12503la.m22014f(i14, i11, bArr);
            int i15 = i14 + i11;
            this.f42627f = AbstractC12503la.m22014f(i15, i11, bArr);
            int i16 = i15 + i11;
            this.f42628s = AbstractC12503la.m22014f(i16, i11, bArr);
            int i17 = i16 + i11;
            try {
                C10661b c10661b = (C10661b) AbstractC12503la.m22013e(AbstractC12503la.m22014f(i17, bArr.length - i17, bArr), C10661b.class);
                C10678s c10678s2 = c10674o.f42621j;
                this.f42623L = c10661b.m20006a(c10678s2.f42642g, c10678s2.f42639d);
                return;
            } catch (IOException e2) {
                throw new IllegalArgumentException(e2.getMessage(), e2);
            } catch (ClassNotFoundException e11) {
                throw new IllegalArgumentException(e11.getMessage(), e11);
            }
        }
        this.f42622H = c10674o.f42613b;
        byte[] bArr2 = c10674o.f42615d;
        if (bArr2 == null) {
            this.f42625d = new byte[i11];
        } else {
            if (bArr2.length != i11) {
                throw new IllegalArgumentException("size of secretKeySeed needs to be equal size of digest");
            }
            this.f42625d = bArr2;
        }
        byte[] bArr3 = c10674o.f42616e;
        if (bArr3 == null) {
            this.f42626e = new byte[i11];
        } else {
            if (bArr3.length != i11) {
                throw new IllegalArgumentException("size of secretKeyPRF needs to be equal size of digest");
            }
            this.f42626e = bArr3;
        }
        byte[] bArr4 = c10674o.f42617f;
        if (bArr4 == null) {
            this.f42627f = new byte[i11];
        } else {
            if (bArr4.length != i11) {
                throw new IllegalArgumentException("size of publicSeed needs to be equal size of digest");
            }
            this.f42627f = bArr4;
        }
        byte[] bArr5 = c10674o.f42618g;
        if (bArr5 == null) {
            this.f42628s = new byte[i11];
        } else {
            if (bArr5.length != i11) {
                throw new IllegalArgumentException("size of root needs to be equal size of digest");
            }
            this.f42628s = bArr5;
        }
        C10661b c10661b2 = c10674o.f42619h;
        if (c10661b2 == null) {
            c10661b2 = (!AbstractC12503la.m22015g(c10673n.f42610c, c10674o.f42613b) || bArr4 == null || bArr2 == null) ? new C10661b(c10674o.f42614c + 1) : new C10661b(c10673n, c10674o.f42613b, bArr4, bArr2);
        }
        this.f42623L = c10661b2;
        long j11 = c10674o.f42614c;
        if (j11 >= 0 && j11 != this.f42623L.f42573b) {
            throw new IllegalArgumentException("maxIndex set but not reflected in state");
        }
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m20016a() {
        byte[] bArrM2652m;
        synchronized (this) {
            try {
                C10673n c10673n = this.f42624c;
                int i11 = c10673n.f42609b.f42642g;
                int i12 = (c10673n.f42610c + 7) / 8;
                int i13 = i12 + i11;
                int i14 = i13 + i11;
                int i15 = i14 + i11;
                byte[] bArr = new byte[i11 + i15];
                AbstractC12503la.m22012d(0, bArr, AbstractC12503la.m22016h(i12, this.f42622H));
                AbstractC12503la.m22012d(i12, bArr, this.f42625d);
                AbstractC12503la.m22012d(i13, bArr, this.f42626e);
                AbstractC12503la.m22012d(i14, bArr, this.f42627f);
                AbstractC12503la.m22012d(i15, bArr, this.f42628s);
                try {
                    C10661b c10661b = this.f42623L;
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                    objectOutputStream.writeObject(c10661b);
                    objectOutputStream.flush();
                    bArrM2652m = AbstractC1064d.m2652m(bArr, byteArrayOutputStream.toByteArray());
                } catch (IOException e2) {
                    throw new IllegalStateException("error serializing bds state: " + e2.getMessage(), e2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bArrM2652m;
    }

    @Override // b50.InterfaceC1063c
    public final byte[] getEncoded() {
        byte[] bArrM20016a;
        synchronized (this) {
            bArrM20016a = m20016a();
        }
        return bArrM20016a;
    }
}
