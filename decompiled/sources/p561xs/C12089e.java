package p561xs;

import io.ktor.client.engine.cio.C5720h;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.AbstractC6405j;
import lt.C6846d;
import mt.AbstractC7309c;
import mt.C7308b;
import mu.AbstractC7329l;
import p522w9.AbstractC11210ne;
import q00.AbstractC8471a;
import ws.AbstractC11475g;
import ws.C11467c;
import ws.C11492o0;
import ws.EnumC11496q0;

/* JADX INFO: renamed from: xs.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C12089e implements InterfaceC12091g {

    /* JADX INFO: renamed from: a */
    public final C11467c f46009a;

    /* JADX INFO: renamed from: b */
    public final byte[] f46010b;

    /* JADX INFO: renamed from: c */
    public long f46011c;

    /* JADX INFO: renamed from: d */
    public long f46012d;

    public C12089e(C11467c suite, byte[] bArr) {
        AbstractC6405j.m14278f(suite, "suite");
        this.f46009a = suite;
        this.f46010b = bArr;
    }

    @Override // p561xs.InterfaceC12091g
    /* JADX INFO: renamed from: a */
    public final C11492o0 mo21524a(C11492o0 record) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        AbstractC6405j.m14278f(record, "record");
        EnumC11496q0 enumC11496q0 = record.f44492a;
        C6846d c6846d = record.f44494c;
        int iM15046l = (int) c6846d.m15046l();
        long j11 = this.f46012d;
        C11467c c11467c = this.f46009a;
        Cipher cipher = Cipher.getInstance(c11467c.f44410e);
        AbstractC6405j.m14275c(cipher);
        byte[] bArr = this.f46010b;
        SecretKeySpec secretKeySpecM20703a = AbstractC11475g.m20703a(c11467c, bArr);
        int i11 = (c11467c.f44420o * 2) + (c11467c.f44421p * 2);
        int i12 = c11467c.f44412g;
        byte[] bArrCopyOf = Arrays.copyOf(AbstractC7329l.m15697n(i11, i11 + i12, bArr), c11467c.f44413h);
        AbstractC6405j.m14277e(bArrCopyOf, "copyOf(this, newSize)");
        AbstractC12086b.m21526a(j11, i12, bArrCopyOf);
        cipher.init(1, secretKeySpecM20703a, new GCMParameterSpec(c11467c.f44414i * 8, bArrCopyOf));
        byte[] bArr2 = new byte[13];
        AbstractC12086b.m21526a(j11, 0, bArr2);
        bArr2[8] = (byte) enumC11496q0.m20722b();
        bArr2[9] = 3;
        bArr2[10] = 3;
        AbstractC12086b.m21527b(bArr2, (short) iM15046l);
        cipher.updateAAD(bArr2);
        C6846d c6846dM21528a = AbstractC12088d.m21528a(c6846d, cipher, new C5720h(1, this.f46012d));
        this.f46012d++;
        return new C11492o0(enumC11496q0, c6846dM21528a);
    }

    @Override // p561xs.InterfaceC12091g
    /* JADX INFO: renamed from: b */
    public final C11492o0 mo21525b(C11492o0 record) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, EOFException, InvalidAlgorithmParameterException {
        long j11;
        AbstractC6405j.m14278f(record, "record");
        EnumC11496q0 enumC11496q0 = record.f44492a;
        C6846d c6846d = record.f44494c;
        long jM15046l = c6846d.m15046l();
        int i11 = c6846d.f29818e;
        int i12 = c6846d.f29817d;
        if (i11 - i12 > 8) {
            c6846d.f29817d = i12 + 8;
            j11 = c6846d.f29816c.getLong(i12);
        } else {
            C7308b c7308bM15633d = AbstractC7309c.m15633d(c6846d, 8);
            if (c7308bM15633d == null) {
                AbstractC11210ne.m20505a(8);
                throw null;
            }
            ByteBuffer byteBuffer = c7308bM15633d.f29794a;
            int i13 = c7308bM15633d.f29795b;
            if (c7308bM15633d.f29796c - i13 < 8) {
                throw new EOFException("Not enough bytes to read a long integer of size 8.");
            }
            long j12 = byteBuffer.getLong(i13);
            c7308bM15633d.m15022c(8);
            AbstractC7309c.m15630a(c6846d, c7308bM15633d);
            j11 = j12;
        }
        long j13 = this.f46011c;
        this.f46011c = 1 + j13;
        C11467c c11467c = this.f46009a;
        Cipher cipher = Cipher.getInstance(c11467c.f44410e);
        AbstractC6405j.m14275c(cipher);
        byte[] bArr = this.f46010b;
        SecretKeySpec secretKeySpecM20704b = AbstractC11475g.m20704b(c11467c, bArr);
        int i14 = (c11467c.f44420o * 2) + (c11467c.f44421p * 2);
        int i15 = c11467c.f44412g;
        byte[] bArrM15697n = AbstractC7329l.m15697n(i14 + i15, (i15 * 2) + i14, bArr);
        int i16 = c11467c.f44413h;
        byte[] bArrCopyOf = Arrays.copyOf(bArrM15697n, i16);
        AbstractC6405j.m14277e(bArrCopyOf, "copyOf(this, newSize)");
        AbstractC12086b.m21526a(j11, i15, bArrCopyOf);
        int i17 = c11467c.f44414i;
        cipher.init(2, secretKeySpecM20704b, new GCMParameterSpec(i17 * 8, bArrCopyOf));
        int i18 = (((int) jM15046l) - (i16 - i15)) - i17;
        if (i18 >= 65536) {
            throw new IllegalStateException(AbstractC8471a.m17545f(i18, "Content size should fit in 2 bytes, actual: ").toString());
        }
        byte[] bArr2 = new byte[13];
        AbstractC12086b.m21526a(j13, 0, bArr2);
        bArr2[8] = (byte) enumC11496q0.m20722b();
        bArr2[9] = 3;
        bArr2[10] = 3;
        AbstractC12086b.m21527b(bArr2, (short) i18);
        cipher.updateAAD(bArr2);
        return new C11492o0(enumC11496q0, record.f44493b, AbstractC12088d.m21528a(c6846d, cipher, C12087c.f46007b));
    }
}
