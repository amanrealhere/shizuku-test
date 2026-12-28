package p578y9;

import androidx.datastore.preferences.protobuf.C0374l;
import at.C0776a;
import io.ktor.utils.p222io.C5743c0;
import io.ktor.utils.p222io.InterfaceC5793k0;
import java.nio.ByteBuffer;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECPoint;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import lt.C6845c;
import lt.C6846d;
import mt.C7308b;
import p522w9.AbstractC11153ke;
import p522w9.AbstractC11172le;
import p522w9.AbstractC11267qe;
import q00.AbstractC8471a;
import ru.EnumC9174a;
import su.AbstractC9529c;
import ws.C11487m;
import ws.C11492o0;
import ws.EnumC11490n0;

/* JADX INFO: renamed from: y9.gc */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12416gc {
    /* JADX INFO: renamed from: a */
    public static final void m21929a(C6845c c6845c, byte[] bArr, int i11) {
        int i12 = (i11 + 7) >>> 3;
        int length = bArr.length;
        int i13 = 0;
        while (true) {
            if (i13 >= length) {
                i13 = -1;
                break;
            } else if (bArr[i13] != 0) {
                break;
            } else {
                i13++;
            }
        }
        int length2 = i12 - (bArr.length - i13);
        if (length2 > 0) {
            AbstractC11153ke.m20446a(c6845c, new byte[length2], 0, length2);
        }
        AbstractC11153ke.m20446a(c6845c, bArr, i13, bArr.length - i13);
    }

    /* JADX INFO: renamed from: b */
    public static final void m21930b(C6845c c6845c, ECPoint eCPoint, int i11) throws C0776a {
        C6845c c6845c2 = new C6845c();
        try {
            c6845c2.m15035x((byte) 4);
            byte[] byteArray = eCPoint.getAffineX().toByteArray();
            AbstractC6405j.m14277e(byteArray, "point.affineX.toByteArray()");
            m21929a(c6845c2, byteArray, i11);
            byte[] byteArray2 = eCPoint.getAffineY().toByteArray();
            AbstractC6405j.m14277e(byteArray2, "point.affineY.toByteArray()");
            m21929a(c6845c2, byteArray2, i11);
            C6846d c6846dM15032r = c6845c2.m15032r();
            c6845c.m15035x((byte) c6846dM15032r.m15046l());
            c6845c.m15036y(c6846dM15032r);
        } catch (Throwable th2) {
            c6845c2.close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m21931c(C6845c c6845c, byte[] bArr, PublicKey publicKey, SecureRandom secureRandom) throws BadPaddingException, C0374l, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, C0776a {
        if (bArr.length != 48) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        AbstractC6405j.m14275c(cipher);
        cipher.init(1, publicKey, secureRandom);
        byte[] bArrDoFinal = cipher.doFinal(bArr);
        if (bArrDoFinal.length > 65535) {
            throw new C0374l("Encrypted premaster secret is too long", 0);
        }
        AbstractC11172le.m20472a(c6845c, (short) bArrDoFinal.length);
        AbstractC11153ke.m20446a(c6845c, bArrDoFinal, 0, bArrDoFinal.length);
    }

    /* JADX INFO: renamed from: d */
    public static final void m21932d(C6845c c6845c, PublicKey publicKey) throws C0374l, C0776a {
        if (!(publicKey instanceof ECPublicKey)) {
            throw new C0374l("Unsupported public key type: " + publicKey, 0);
        }
        ECPublicKey eCPublicKey = (ECPublicKey) publicKey;
        int fieldSize = eCPublicKey.getParams().getCurve().getField().getFieldSize();
        ECPoint w3 = eCPublicKey.getW();
        AbstractC6405j.m14277e(w3, "key.w");
        m21930b(c6845c, w3, fieldSize);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00b5 A[PHI: r9 r10
      0x00b5: PHI (r9v4 ws.o0) = (r9v3 ws.o0), (r9v14 ws.o0) binds: [B:30:0x00b2, B:19:0x0047] A[DONT_GENERATE, DONT_INLINE]
      0x00b5: PHI (r10v4 io.ktor.utils.io.k0) = (r10v3 io.ktor.utils.io.k0), (r10v9 io.ktor.utils.io.k0) binds: [B:30:0x00b2, B:19:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x00d0 A[PHI: r9 r10
      0x00d0: PHI (r9v5 ws.o0) = (r9v4 ws.o0), (r9v15 ws.o0) binds: [B:33:0x00cd, B:18:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x00d0: PHI (r10v5 io.ktor.utils.io.k0) = (r10v4 io.ktor.utils.io.k0), (r10v10 io.ktor.utils.io.k0) binds: [B:33:0x00cd, B:18:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public static final Object m21933e(InterfaceC5793k0 interfaceC5793k0, C11492o0 c11492o0, AbstractC9529c abstractC9529c) {
        C11487m c11487m;
        InterfaceC5793k0 interfaceC5793k1;
        C11492o0 c11492o1;
        byte bM20731b;
        C5743c0 c5743c0;
        short sM15046l;
        C5743c0 c5743c1;
        C6846d c6846d;
        C5743c0 c5743c2;
        InterfaceC5793k0 interfaceC5793k2;
        if (abstractC9529c instanceof C11487m) {
            c11487m = (C11487m) abstractC9529c;
            int i11 = c11487m.f44488H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c11487m.f44488H = i11 - Integer.MIN_VALUE;
            } else {
                c11487m = new C11487m(abstractC9529c);
            }
        } else {
            c11487m = new C11487m(abstractC9529c);
        }
        Object obj = c11487m.f44491s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c11487m.f44488H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            byte bM20722b = (byte) c11492o0.f44492a.m20722b();
            c11487m.f44489e = interfaceC5793k0;
            c11487m.f44490f = c11492o0;
            c11487m.f44488H = 1;
            C5743c0 c5743c3 = (C5743c0) interfaceC5793k0;
            c5743c3.getClass();
            if (C5743c0.m13274l0(c5743c3, bM20722b, c11487m) != enumC9174a) {
            }
            return enumC9174a;
        }
        if (i12 == 1) {
            c11492o0 = c11487m.f44490f;
            interfaceC5793k0 = c11487m.f44489e;
            AbstractC11267qe.m20542b(obj);
        } else {
            if (i12 == 2) {
                c11492o1 = c11487m.f44490f;
                interfaceC5793k1 = c11487m.f44489e;
                AbstractC11267qe.m20542b(obj);
                bM20731b = (byte) c11492o1.f44493b.m20731b();
                c11487m.f44489e = interfaceC5793k1;
                c11487m.f44490f = c11492o1;
                c11487m.f44488H = 3;
                c5743c0 = (C5743c0) interfaceC5793k1;
                c5743c0.getClass();
                if (C5743c0.m13274l0(c5743c0, bM20731b, c11487m) != enumC9174a) {
                    sM15046l = (short) c11492o1.f44494c.m15046l();
                    c11487m.f44489e = interfaceC5793k1;
                    c11487m.f44490f = c11492o1;
                    c11487m.f44488H = 4;
                    c5743c1 = (C5743c0) interfaceC5793k1;
                    c5743c1.getClass();
                    if (C5743c0.m13275t0(c5743c1, sM15046l, c11487m) != enumC9174a) {
                        c6846d = c11492o1.f44494c;
                        c11487m.f44489e = interfaceC5793k1;
                        c11487m.f44490f = null;
                        c11487m.f44488H = 5;
                        c5743c2 = (C5743c0) interfaceC5793k1;
                        if (c5743c2.m13333r0(c6846d, c11487m) != enumC9174a) {
                            interfaceC5793k2 = c5743c2;
                        }
                    }
                }
                return enumC9174a;
            }
            if (i12 == 3) {
                c11492o1 = c11487m.f44490f;
                interfaceC5793k1 = c11487m.f44489e;
                AbstractC11267qe.m20542b(obj);
                sM15046l = (short) c11492o1.f44494c.m15046l();
                c11487m.f44489e = interfaceC5793k1;
                c11487m.f44490f = c11492o1;
                c11487m.f44488H = 4;
                c5743c1 = (C5743c0) interfaceC5793k1;
                c5743c1.getClass();
                if (C5743c0.m13275t0(c5743c1, sM15046l, c11487m) != enumC9174a) {
                    c6846d = c11492o1.f44494c;
                    c11487m.f44489e = interfaceC5793k1;
                    c11487m.f44490f = null;
                    c11487m.f44488H = 5;
                    c5743c2 = (C5743c0) interfaceC5793k1;
                    if (c5743c2.m13333r0(c6846d, c11487m) != enumC9174a) {
                        interfaceC5793k2 = c5743c2;
                    }
                }
                return enumC9174a;
            }
            if (i12 == 4) {
                c11492o1 = c11487m.f44490f;
                interfaceC5793k1 = c11487m.f44489e;
                AbstractC11267qe.m20542b(obj);
                c6846d = c11492o1.f44494c;
                c11487m.f44489e = interfaceC5793k1;
                c11487m.f44490f = null;
                c11487m.f44488H = 5;
                c5743c2 = (C5743c0) interfaceC5793k1;
                if (c5743c2.m13333r0(c6846d, c11487m) != enumC9174a) {
                    interfaceC5793k2 = c5743c2;
                }
                return enumC9174a;
            }
            if (i12 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC5793k2 = c11487m.f44489e;
            AbstractC11267qe.m20542b(obj);
        }
        ((C5743c0) interfaceC5793k2).m13334s(1);
        return Unit.f28134a;
        byte bM20731b2 = (byte) (c11492o0.f44493b.m20731b() >> 8);
        c11487m.f44489e = interfaceC5793k0;
        c11487m.f44490f = c11492o0;
        c11487m.f44488H = 2;
        C5743c0 c5743c4 = (C5743c0) interfaceC5793k0;
        c5743c4.getClass();
        if (C5743c0.m13274l0(c5743c4, bM20731b2, c11487m) != enumC9174a) {
            C11492o0 c11492o2 = c11492o0;
            interfaceC5793k1 = interfaceC5793k0;
            c11492o1 = c11492o2;
            bM20731b = (byte) c11492o1.f44493b.m20731b();
            c11487m.f44489e = interfaceC5793k1;
            c11487m.f44490f = c11492o1;
            c11487m.f44488H = 3;
            c5743c0 = (C5743c0) interfaceC5793k1;
            c5743c0.getClass();
            if (C5743c0.m13274l0(c5743c0, bM20731b, c11487m) != enumC9174a) {
                sM15046l = (short) c11492o1.f44494c.m15046l();
                c11487m.f44489e = interfaceC5793k1;
                c11487m.f44490f = c11492o1;
                c11487m.f44488H = 4;
                c5743c1 = (C5743c0) interfaceC5793k1;
                c5743c1.getClass();
                if (C5743c0.m13275t0(c5743c1, sM15046l, c11487m) != enumC9174a) {
                    c6846d = c11492o1.f44494c;
                    c11487m.f44489e = interfaceC5793k1;
                    c11487m.f44490f = null;
                    c11487m.f44488H = 5;
                    c5743c2 = (C5743c0) interfaceC5793k1;
                    if (c5743c2.m13333r0(c6846d, c11487m) != enumC9174a) {
                        interfaceC5793k2 = c5743c2;
                        ((C5743c0) interfaceC5793k2).m13334s(1);
                        return Unit.f28134a;
                    }
                }
            }
        }
        return enumC9174a;
    }

    /* JADX INFO: renamed from: f */
    public static final void m21934f(C6845c c6845c, EnumC11490n0 type, int i11) throws C0374l, C0776a {
        AbstractC6405j.m14278f(type, "type");
        if (i11 > 16777215) {
            throw new C0374l(AbstractC8471a.m17545f(i11, "TLS handshake size limit exceeded: "), 0);
        }
        int iM20718b = (type.m20718b() << 24) | i11;
        int i12 = c6845c.f29806e;
        if (c6845c.f29807f - i12 > 4) {
            c6845c.f29806e = i12 + 4;
            c6845c.f29805d.putInt(i12, iM20718b);
            return;
        }
        C7308b c7308bM15033s = c6845c.m15033s(4);
        ByteBuffer byteBuffer = c7308bM15033s.f29794a;
        int i13 = c7308bM15033s.f29796c;
        int i14 = c7308bM15033s.f29798e - i13;
        if (i14 < 4) {
            throw new C0776a("regular integer", 4, i14);
        }
        byteBuffer.putInt(i13, iM20718b);
        c7308bM15033s.m15020a(4);
        c6845c.m15026a();
    }
}
