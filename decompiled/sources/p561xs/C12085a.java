package p561xs;

import androidx.datastore.preferences.protobuf.C0374l;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.AbstractC6405j;
import lt.C6845c;
import lt.C6846d;
import mu.AbstractC7329l;
import p021ay.AbstractC0878d0;
import p077ct.AbstractC3551l;
import p077ct.AbstractC3556q;
import p077ct.C3550k;
import p106dy.C4068q;
import p257k3.AbstractC6317a;
import p334o2.C7774e;
import p405qu.C8703g;
import p522w9.AbstractC11153ke;
import p522w9.AbstractC11210ne;
import p522w9.AbstractC11346v1;
import p566xx.AbstractC12151a;
import ws.AbstractC11475g;
import ws.C11467c;
import ws.C11492o0;
import ws.EnumC11496q0;

/* JADX INFO: renamed from: xs.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C12085a implements InterfaceC12091g {

    /* JADX INFO: renamed from: a */
    public final C11467c f45996a;

    /* JADX INFO: renamed from: b */
    public final byte[] f45997b;

    /* JADX INFO: renamed from: c */
    public final Cipher f45998c;

    /* JADX INFO: renamed from: d */
    public final SecretKeySpec f45999d;

    /* JADX INFO: renamed from: e */
    public final Mac f46000e;

    /* JADX INFO: renamed from: f */
    public final Cipher f46001f;

    /* JADX INFO: renamed from: g */
    public final SecretKeySpec f46002g;

    /* JADX INFO: renamed from: h */
    public final Mac f46003h;

    /* JADX INFO: renamed from: i */
    public long f46004i;

    /* JADX INFO: renamed from: j */
    public long f46005j;

    public C12085a(C11467c suite, byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException {
        AbstractC6405j.m14278f(suite, "suite");
        this.f45996a = suite;
        this.f45997b = bArr;
        String str = suite.f44410e;
        Cipher cipher = Cipher.getInstance(str);
        AbstractC6405j.m14275c(cipher);
        this.f45998c = cipher;
        this.f45999d = AbstractC11475g.m20703a(suite, bArr);
        String str2 = suite.f44415j;
        Mac mac = Mac.getInstance(str2);
        AbstractC6405j.m14275c(mac);
        this.f46000e = mac;
        Cipher cipher2 = Cipher.getInstance(str);
        AbstractC6405j.m14275c(cipher2);
        this.f46001f = cipher2;
        this.f46002g = AbstractC11475g.m20704b(suite, bArr);
        Mac mac2 = Mac.getInstance(str2);
        AbstractC6405j.m14275c(mac2);
        this.f46003h = mac2;
    }

    @Override // p561xs.InterfaceC12091g
    /* JADX INFO: renamed from: a */
    public final C11492o0 mo21524a(C11492o0 record) throws InvalidKeyException, InvalidAlgorithmParameterException {
        int i11;
        AbstractC6405j.m14278f(record, "record");
        EnumC11496q0 enumC11496q0 = record.f44492a;
        C11467c c11467c = this.f45996a;
        int i12 = c11467c.f44412g;
        char[] cArr = AbstractC3551l.f19365a;
        C6845c c6845c = new C6845c();
        while (true) {
            try {
                i11 = 0;
                if ((c6845c.f29806e - c6845c.f29808s) + c6845c.f29801H >= i12) {
                    break;
                }
                String str = (String) C4068q.m11510b(AbstractC3556q.f19387b.mo11471i());
                if (str == null) {
                    AbstractC3556q.f19388c.start();
                    str = (String) AbstractC0878d0.m2349G(C8703g.f36530a, new C3550k(2, null, i11));
                }
                AbstractC11210ne.m20509e(c6845c, str, 0, str.length(), AbstractC12151a.f46090a);
            } catch (Throwable th2) {
                c6845c.close();
                throw th2;
            }
        }
        IvParameterSpec ivParameterSpec = new IvParameterSpec(AbstractC11210ne.m20506b(c6845c.m15032r(), i12));
        Cipher cipher = this.f45998c;
        cipher.init(1, this.f45999d, ivParameterSpec);
        byte[] bArrM20507c = AbstractC11210ne.m20507c(record.f44494c);
        Mac mac = this.f46000e;
        mac.reset();
        byte[] bArr = AbstractC11475g.f44438a;
        mac.init(new SecretKeySpec(this.f45997b, 0, c11467c.f44421p, c11467c.f44417l.m22369b()));
        byte[] bArr2 = new byte[13];
        AbstractC12086b.m21526a(this.f46005j, 0, bArr2);
        bArr2[8] = (byte) enumC11496q0.m20722b();
        bArr2[9] = 3;
        bArr2[10] = 3;
        AbstractC12086b.m21527b(bArr2, (short) bArrM20507c.length);
        this.f46005j++;
        mac.update(bArr2);
        byte[] bArrDoFinal = mac.doFinal(bArrM20507c);
        AbstractC6405j.m14277e(bArrDoFinal, "sendMac.doFinal(content)");
        C6845c c6845c2 = new C6845c();
        try {
            AbstractC11153ke.m20446a(c6845c2, bArrM20507c, 0, bArrM20507c.length);
            AbstractC11153ke.m20446a(c6845c2, bArrDoFinal, 0, bArrDoFinal.length);
            byte blockSize = (byte) (cipher.getBlockSize() - ((((c6845c2.f29806e - c6845c2.f29808s) + c6845c2.f29801H) + 1) % cipher.getBlockSize()));
            int i13 = blockSize + 1;
            while (i11 < i13) {
                c6845c2.m15035x(blockSize);
                i11++;
            }
            return new C11492o0(enumC11496q0, AbstractC12088d.m21528a(c6845c2.m15032r(), cipher, new C7774e(9, this)));
        } catch (Throwable th3) {
            c6845c2.close();
            throw th3;
        }
    }

    @Override // p561xs.InterfaceC12091g
    /* JADX INFO: renamed from: b */
    public final C11492o0 mo21525b(C11492o0 record) throws C0374l, InvalidKeyException, InvalidAlgorithmParameterException {
        AbstractC6405j.m14278f(record, "record");
        EnumC11496q0 enumC11496q0 = record.f44492a;
        C6846d c6846d = record.f44494c;
        C11467c c11467c = this.f45996a;
        IvParameterSpec ivParameterSpec = new IvParameterSpec(AbstractC11210ne.m20506b(c6846d, c11467c.f44412g));
        Cipher cipher = this.f46001f;
        cipher.init(2, this.f46002g, ivParameterSpec);
        byte[] bArrM20507c = AbstractC11210ne.m20507c(AbstractC12088d.m21528a(c6846d, cipher, C12087c.f46007b));
        int length = (bArrM20507c.length - (bArrM20507c[bArrM20507c.length - 1] & 255)) - 1;
        int i11 = c11467c.f44421p;
        int i12 = length - i11;
        int i13 = bArrM20507c[bArrM20507c.length - 1] & 255;
        int length2 = bArrM20507c.length;
        while (length < length2) {
            int i14 = bArrM20507c[length] & 255;
            if (i13 != i14) {
                throw new C0374l(AbstractC6317a.m14163g(i13, i14, "Padding invalid: expected ", ", actual "), 0);
            }
            length++;
        }
        Mac mac = this.f46003h;
        mac.reset();
        byte[] bArr = AbstractC11475g.f44438a;
        mac.init(new SecretKeySpec(this.f45997b, i11, i11, c11467c.f44417l.m22369b()));
        byte[] bArr2 = new byte[13];
        AbstractC12086b.m21526a(this.f46004i, 0, bArr2);
        bArr2[8] = (byte) enumC11496q0.m20722b();
        bArr2[9] = 3;
        bArr2[10] = 3;
        AbstractC12086b.m21527b(bArr2, (short) i12);
        this.f46004i++;
        mac.update(bArr2);
        mac.update(bArrM20507c, 0, i12);
        byte[] bArrDoFinal = mac.doFinal();
        AbstractC6405j.m14275c(bArrDoFinal);
        if (!MessageDigest.isEqual(bArrDoFinal, AbstractC7329l.m15675I(bArrM20507c, AbstractC11346v1.m20600g(i12, i11 + i12)))) {
            throw new C0374l("Failed to verify MAC content", 0);
        }
        C6845c c6845c = new C6845c();
        try {
            AbstractC11153ke.m20446a(c6845c, bArrM20507c, 0, i12);
            return new C11492o0(enumC11496q0, record.f44493b, c6845c.m15032r());
        } catch (Throwable th2) {
            c6845c.close();
            throw th2;
        }
    }
}
