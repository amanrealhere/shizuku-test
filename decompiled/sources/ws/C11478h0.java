package ws;

import androidx.datastore.preferences.protobuf.C0374l;
import androidx.fragment.app.C0436e0;
import androidx.lifecycle.C0550m0;
import com.samsung.android.ocr.AbstractC2834b;
import io.ktor.utils.p222io.InterfaceC5753h0;
import io.ktor.utils.p222io.InterfaceC5793k0;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.cert.Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.crypto.KeyAgreement;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import lt.AbstractC6848f;
import lt.C6845c;
import lt.C6846d;
import lu.C6866o;
import mu.AbstractC7329l;
import mu.C7339v;
import p004a3.AbstractC0073a;
import p010a9.C0179d;
import p021ay.AbstractC0878d0;
import p021ay.C0868a0;
import p106dy.C4048a;
import p106dy.C4061j;
import p106dy.C4073v;
import p106dy.C4076y;
import p160fy.C4926p;
import p207i1.C5596d;
import p334o2.C7774e;
import p405qu.C8703g;
import p474u9.AbstractC10074b7;
import p474u9.AbstractC10177l0;
import p474u9.AbstractC10326z6;
import p522w9.AbstractC11097he;
import p522w9.AbstractC11116ie;
import p522w9.AbstractC11153ke;
import p522w9.AbstractC11210ne;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11698d8;
import p566xx.AbstractC12166p;
import p578y9.AbstractC12380ec;
import p578y9.AbstractC12416gc;
import p595ys.AbstractC12886k;
import p595ys.C12878c;
import p595ys.C12887l;
import p595ys.EnumC12889n;
import q00.AbstractC8471a;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ws.h0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C11478h0 implements CoroutineScope {

    /* JADX INFO: renamed from: H */
    public final C4048a f44453H;

    /* JADX INFO: renamed from: L */
    public final C4076y f44454L;

    /* JADX INFO: renamed from: a */
    public final C0179d f44455a;

    /* JADX INFO: renamed from: b */
    public final CoroutineContext f44456b;

    /* JADX INFO: renamed from: c */
    public final C6845c f44457c;

    /* JADX INFO: renamed from: d */
    public final byte[] f44458d;

    /* JADX INFO: renamed from: e */
    public final C6866o f44459e;

    /* JADX INFO: renamed from: f */
    public final C6866o f44460f;
    private volatile SecretKeySpec masterSecret;

    /* JADX INFO: renamed from: s */
    public final C4076y f44461s;
    private volatile C11500s0 serverHello;

    public C11478h0(InterfaceC5753h0 rawInput, InterfaceC5793k0 rawOutput, C0179d config, CoroutineContext coroutineContext) {
        C4048a c4048a;
        AbstractC6405j.m14278f(rawInput, "rawInput");
        AbstractC6405j.m14278f(rawOutput, "rawOutput");
        AbstractC6405j.m14278f(config, "config");
        AbstractC6405j.m14278f(coroutineContext, "coroutineContext");
        this.f44455a = config;
        this.f44456b = coroutineContext;
        this.f44457c = new C6845c();
        byte[] bArr = new byte[32];
        ((SecureRandom) config.f523b).nextBytes(bArr);
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        bArr[0] = (byte) (jCurrentTimeMillis >> 24);
        bArr[1] = (byte) (jCurrentTimeMillis >> 16);
        bArr[2] = (byte) (jCurrentTimeMillis >> 8);
        bArr[3] = (byte) jCurrentTimeMillis;
        this.f44458d = bArr;
        this.f44459e = AbstractC11248pe.m20529b(new C11505v(this, 1));
        this.f44460f = AbstractC11248pe.m20529b(new C11505v(this, 0));
        Continuation continuation = null;
        this.f44461s = AbstractC10074b7.m19330b(this, new C0868a0("cio-tls-parser"), new C4926p(rawInput, this, null), 2);
        CoroutineContext c0868a0 = new C0868a0("cio-tls-encoder");
        Function2 c11464a0 = new C11464a0(this, rawOutput, null);
        c0868a0 = (14 & 1) != 0 ? C8703g.f36530a : c0868a0;
        CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
        CoroutineContext coroutineContextM2346D = AbstractC0878d0.m2346D(this, c0868a0);
        C4061j c4061jM19579a = AbstractC10326z6.m19579a(0, 6, null);
        coroutineStart.getClass();
        if (coroutineStart == CoroutineStart.LAZY) {
            C4073v c4073v = new C4073v(coroutineContextM2346D, c4061jM19579a, false);
            c4073v.f20961e = AbstractC11698d8.m20976a(c4073v, c4073v, c11464a0);
            c4048a = c4073v;
        } else {
            c4048a = new C4048a(coroutineContextM2346D, c4061jM19579a, true);
        }
        c4048a.m2331s0(coroutineStart, c4048a, c11464a0);
        this.f44453H = c4048a;
        this.f44454L = AbstractC10074b7.m19330b(this, new C0868a0("cio-tls-handshake"), new C0550m0(this, continuation, 18), 2);
    }

    /* JADX WARN: Code duplicated, block: B:151:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:153:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:154:0x0404  */
    /* JADX WARN: Code duplicated, block: B:321:0x03e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:322:0x0407 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:325:? A[LOOP:13: B:149:0x03e9->B:325:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3, types: [java.lang.Enum, ys.e] */
    /* JADX WARN: Type inference failed for: r16v4, types: [ys.e] */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v10 */
    /* JADX WARN: Type inference failed for: r19v11 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v7, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r19v8 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v29, types: [mu.v] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v50, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v57, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r22v0, types: [java.lang.Iterable, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v46, types: [java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r4v50, types: [ys.e[]] */
    /* JADX WARN: Type inference failed for: r4v69 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [kotlin.jvm.internal.t, ws.b, ws.f, ws.h0, ws.n] */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v35 */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v53 */
    /* JADX WARN: Type inference failed for: r8v54 */
    /* JADX WARN: Type inference failed for: r8v55 */
    /* JADX WARN: Type inference failed for: r8v56 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0078 -> B:16:0x004a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: c */
    public final java.lang.Object m20707c(su.AbstractC9529c r29) {
        /*
            Method dump skipped, instruction units count: 1629
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ws.C11478h0.m20707c(su.c):java.lang.Object");
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: d */
    public final CoroutineContext mo1514d() {
        return this.f44456b;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0214  */
    /* JADX WARN: Code duplicated, block: B:104:0x021a A[Catch: all -> 0x0218, TRY_ENTER, TryCatch #2 {all -> 0x0218, blocks: (B:62:0x0153, B:104:0x021a, B:105:0x0222), top: B:116:0x0151 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0227  */
    /* JADX WARN: Code duplicated, block: B:110:0x0230  */
    /* JADX WARN: Code duplicated, block: B:40:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:42:0x00db A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:51:0x0123 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0125  */
    /* JADX WARN: Code duplicated, block: B:58:0x0146  */
    /* JADX WARN: Code duplicated, block: B:60:0x014c  */
    /* JADX WARN: Code duplicated, block: B:62:0x0153 A[Catch: all -> 0x0218, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0218, blocks: (B:62:0x0153, B:104:0x021a, B:105:0x0222), top: B:116:0x0151 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x016a  */
    /* JADX WARN: Code duplicated, block: B:69:0x016f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0177  */
    /* JADX WARN: Code duplicated, block: B:74:0x0188  */
    /* JADX WARN: Code duplicated, block: B:78:0x01bc A[PHI: r0 r16
      0x01bc: PHI (r0v14 ws.h0) = (r0v13 ws.h0), (r0v26 ws.h0) binds: [B:76:0x01b9, B:19:0x0048] A[DONT_GENERATE, DONT_INLINE]
      0x01bc: PHI (r16v5 int) = (r16v4 int), (r16v9 int) binds: [B:76:0x01b9, B:19:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:80:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:82:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:87:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:90:0x0200 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:94:0x0206  */
    /* JADX WARN: Code duplicated, block: B:96:0x020a  */
    /* JADX WARN: Code duplicated, block: B:98:0x0210  */
    /* JADX INFO: renamed from: e */
    public final Object m20708e(EnumC11489n enumC11489n, Certificate certificate, C11465b c11465b, C11473f c11473f, AbstractC9529c abstractC9529c) throws Throwable {
        C11509x c11509x;
        byte b9;
        int i11;
        Certificate certificate2;
        C11473f c11473f2;
        EnumC11489n enumC11489n2;
        C11500s0 c11500s0;
        int i12;
        KeyAgreement keyAgreement;
        byte[] bArrGenerateSecret;
        int i13;
        C6845c c6845c;
        C6846d c6846dM15032r;
        Object objM20714k;
        C11478h0 c11478h0;
        byte[] bArr;
        C6845c c6845c2;
        SecretKeySpec secretKeySpec;
        C11500s0 c11500s1;
        byte[] clientRandom;
        C11500s0 c11500s2;
        C11478h0 c11478h1;
        SecretKeySpec secretKeySpec2;
        C6845c c6845c3;
        C11500s0 c11500s3;
        C6845c c6845c4;
        Object objM20714k2;
        C11478h0 c11478h2 = this;
        C11465b c11465b2 = c11465b;
        Unit unit = Unit.f28134a;
        if (abstractC9529c instanceof C11509x) {
            c11509x = (C11509x) abstractC9529c;
            int i14 = c11509x.f44535X;
            if ((i14 & Integer.MIN_VALUE) != 0) {
                c11509x.f44535X = i14 - Integer.MIN_VALUE;
            } else {
                c11509x = new C11509x(c11478h2, abstractC9529c);
            }
        } else {
            c11509x = new C11509x(c11478h2, abstractC9529c);
        }
        Object obj = c11509x.f44533M;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i15 = c11509x.f44535X;
        if (i15 != 0) {
            if (i15 == 1) {
                C11473f c11473f3 = c11509x.f44532L;
                c11465b2 = (C11465b) c11509x.f44531H;
                certificate2 = c11509x.f44538s;
                b9 = 3;
                enumC11489n2 = (EnumC11489n) c11509x.f44537f;
                i11 = 0;
                C11478h0 c11478h3 = c11509x.f44536e;
                AbstractC11267qe.m20542b(obj);
                c11473f2 = c11473f3;
                c11478h2 = c11478h3;
            } else {
                if (i15 == 2) {
                    bArr = (byte[]) c11509x.f44531H;
                    if (c11509x.f44538s != null) {
                        throw new ClassCastException();
                    }
                    c11478h0 = c11509x.f44536e;
                    AbstractC11267qe.m20542b(obj);
                    i11 = 0;
                    c11500s1 = c11478h0.serverHello;
                    if (c11500s1 == null) {
                        AbstractC6405j.m14283k("serverHello");
                        throw null;
                    }
                    secretKeySpec = new SecretKeySpec(bArr, c11500s1.f44498c.f44417l.m22369b());
                    clientRandom = c11478h0.f44458d;
                    c11500s2 = c11478h0.serverHello;
                    if (c11500s2 == null) {
                        AbstractC6405j.m14283k("serverHello");
                        throw null;
                    }
                    byte[] bArr2 = c11500s2.f44496a;
                    byte[] bArr3 = AbstractC11475g.f44438a;
                    AbstractC6405j.m14278f(clientRandom, "clientRandom");
                    c11478h0.masterSecret = new SecretKeySpec(AbstractC12380ec.m21898a(secretKeySpec, AbstractC11475g.f44438a, AbstractC7329l.m15673G(clientRandom, bArr2), 48), secretKeySpec.getAlgorithm());
                    AbstractC7329l.m15701r(bArr);
                    c11478h1 = c11478h0;
                    c11509x.f44536e = c11478h1;
                    c11509x.f44537f = null;
                    c11509x.f44538s = null;
                    c11509x.f44531H = null;
                    c11509x.f44535X = 4;
                    if (c11478h1.m20712i(c11509x) != enumC9174a) {
                    }
                    return enumC9174a;
                }
                if (i15 == 3) {
                    c11478h1 = c11509x.f44536e;
                    AbstractC11267qe.m20542b(obj);
                    i11 = 0;
                    c11509x.f44536e = c11478h1;
                    c11509x.f44537f = null;
                    c11509x.f44538s = null;
                    c11509x.f44531H = null;
                    c11509x.f44535X = 4;
                    if (c11478h1.m20712i(c11509x) != enumC9174a) {
                    }
                    return enumC9174a;
                }
                if (i15 != 4) {
                    if (i15 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return unit;
                }
                c11478h1 = c11509x.f44536e;
                AbstractC11267qe.m20542b(obj);
                i11 = 0;
            }
            secretKeySpec2 = c11478h1.masterSecret;
            if (secretKeySpec2 == null) {
                AbstractC6405j.m14283k("masterSecret");
                throw null;
            }
            c11509x.f44536e = null;
            c11509x.f44535X = 5;
            c6845c3 = c11478h1.f44457c;
            c11500s3 = c11478h1.serverHello;
            if (c11500s3 == null) {
                AbstractC6405j.m14283k("serverHello");
                throw null;
            }
            byte[] bArrM20701a = C11471e.m20701a(c6845c3, c11500s3.f44498c.f44417l.m22370c());
            c6845c4 = new C6845c();
            try {
                byte[] bArrM21898a = AbstractC12380ec.m21898a(secretKeySpec2, AbstractC11475g.f44440c, bArrM20701a, 12);
                int i16 = i11;
                AbstractC11153ke.m20446a(c6845c4, bArrM21898a, i16, bArrM21898a.length);
                objM20714k2 = c11478h1.m20714k(EnumC11490n0.Finished, new C11474f0(c6845c4.m15032r(), i16), c11509x);
                if (objM20714k2 != enumC9174a) {
                    objM20714k2 = unit;
                }
                if (objM20714k2 == enumC9174a) {
                    return enumC9174a;
                }
                return unit;
            } catch (Throwable th2) {
                c6845c4.close();
                throw th2;
            }
        }
        b9 = 3;
        i11 = 0;
        AbstractC11267qe.m20542b(obj);
        if (c11465b2 != null) {
            c11509x.f44536e = c11478h2;
            c11509x.f44537f = enumC11489n;
            certificate2 = certificate;
            c11509x.f44538s = certificate2;
            c11509x.f44531H = c11465b2;
            c11473f2 = c11473f;
            c11509x.f44532L = c11473f2;
            c11509x.f44535X = 1;
            EnumC9174a enumC9174aM20713j = c11478h2.m20713j(c11509x);
            if (enumC9174aM20713j != enumC9174a) {
                enumC11489n2 = enumC11489n;
                obj = enumC9174aM20713j;
            }
        } else {
            certificate2 = certificate;
            c11473f2 = c11473f;
            enumC11489n2 = enumC11489n;
            c11500s0 = c11478h2.serverHello;
            if (c11500s0 != null) {
                AbstractC6405j.m14283k("serverHello");
                throw null;
            }
            EnumC11489n enumC11489n3 = c11500s0.f44498c.f44409d;
            int[] iArr = AbstractC11503u.f44501a;
            i12 = iArr[enumC11489n3.ordinal()];
            if (i12 != 1) {
                keyAgreement = KeyAgreement.getInstance("ECDH");
                AbstractC6405j.m14275c(keyAgreement);
                if (c11473f2 != null) {
                    throw new C0374l("ECDHE_ECDSA: Encryption info should be provided", 0);
                }
                keyAgreement.init(c11473f2.f44435c);
                keyAgreement.doPhase(c11473f2.f44433a, true);
                bArrGenerateSecret = keyAgreement.generateSecret();
                AbstractC6405j.m14275c(bArrGenerateSecret);
            } else {
                if (i12 == 2) {
                    throw new C0436e0(7);
                }
                bArrGenerateSecret = new byte[48];
                ((SecureRandom) c11478h2.f44455a.f523b).nextBytes(bArrGenerateSecret);
                bArrGenerateSecret[i11] = b9;
                bArrGenerateSecret[1] = b9;
            }
            c11509x.f44536e = c11478h2;
            c11509x.f44537f = c11465b2;
            c11509x.f44538s = null;
            c11509x.f44531H = bArrGenerateSecret;
            c11509x.f44532L = null;
            c11509x.f44535X = 2;
            i13 = iArr[enumC11489n2.ordinal()];
            if (i13 != 1) {
                c6845c = new C6845c();
                try {
                    if (c11473f2 != null) {
                        throw new C0374l("ECDHE: Encryption info should be provided", 0);
                    }
                    AbstractC12416gc.m21932d(c6845c, c11473f2.f44434b);
                    c6846dM15032r = c6845c.m15032r();
                } catch (Throwable th3) {
                    c6845c.close();
                    throw th3;
                }
            } else {
                if (i13 == 2) {
                    throw new C0436e0(7);
                }
                c6845c2 = new C6845c();
                try {
                    PublicKey publicKey = certificate2.getPublicKey();
                    AbstractC6405j.m14277e(publicKey, "serverCertificate.publicKey");
                    AbstractC12416gc.m21931c(c6845c2, bArrGenerateSecret, publicKey, (SecureRandom) c11478h2.f44455a.f523b);
                    c6846dM15032r = c6845c2.m15032r();
                } catch (Throwable th4) {
                    c6845c2.close();
                    throw th4;
                }
            }
            objM20714k = c11478h2.m20714k(EnumC11490n0.ClientKeyExchange, new C11474f0(c6846dM15032r, 1), c11509x);
            if (objM20714k != enumC9174a) {
                objM20714k = unit;
            }
            if (objM20714k != enumC9174a) {
                c11478h0 = c11478h2;
                bArr = bArrGenerateSecret;
                c11500s1 = c11478h0.serverHello;
                if (c11500s1 == null) {
                    AbstractC6405j.m14283k("serverHello");
                    throw null;
                }
                secretKeySpec = new SecretKeySpec(bArr, c11500s1.f44498c.f44417l.m22369b());
                clientRandom = c11478h0.f44458d;
                c11500s2 = c11478h0.serverHello;
                if (c11500s2 == null) {
                    AbstractC6405j.m14283k("serverHello");
                    throw null;
                }
                byte[] bArr4 = c11500s2.f44496a;
                byte[] bArr5 = AbstractC11475g.f44438a;
                AbstractC6405j.m14278f(clientRandom, "clientRandom");
                c11478h0.masterSecret = new SecretKeySpec(AbstractC12380ec.m21898a(secretKeySpec, AbstractC11475g.f44438a, AbstractC7329l.m15673G(clientRandom, bArr4), 48), secretKeySpec.getAlgorithm());
                AbstractC7329l.m15701r(bArr);
                c11478h1 = c11478h0;
                c11509x.f44536e = c11478h1;
                c11509x.f44537f = null;
                c11509x.f44538s = null;
                c11509x.f44531H = null;
                c11509x.f44535X = 4;
                if (c11478h1.m20712i(c11509x) != enumC9174a) {
                    secretKeySpec2 = c11478h1.masterSecret;
                    if (secretKeySpec2 == null) {
                        AbstractC6405j.m14283k("masterSecret");
                        throw null;
                    }
                    c11509x.f44536e = null;
                    c11509x.f44535X = 5;
                    c6845c3 = c11478h1.f44457c;
                    c11500s3 = c11478h1.serverHello;
                    if (c11500s3 == null) {
                        AbstractC6405j.m14283k("serverHello");
                        throw null;
                    }
                    byte[] bArrM20701a2 = C11471e.m20701a(c6845c3, c11500s3.f44498c.f44417l.m22370c());
                    c6845c4 = new C6845c();
                    byte[] bArrM21898a2 = AbstractC12380ec.m21898a(secretKeySpec2, AbstractC11475g.f44440c, bArrM20701a2, 12);
                    int i17 = i11;
                    AbstractC11153ke.m20446a(c6845c4, bArrM21898a2, i17, bArrM21898a2.length);
                    objM20714k2 = c11478h1.m20714k(EnumC11490n0.Finished, new C11474f0(c6845c4.m15032r(), i17), c11509x);
                    if (objM20714k2 != enumC9174a) {
                        objM20714k2 = unit;
                    }
                    if (objM20714k2 == enumC9174a) {
                        return unit;
                    }
                }
            }
        }
        return enumC9174a;
        if (obj != null) {
            throw new ClassCastException();
        }
        c11500s0 = c11478h2.serverHello;
        if (c11500s0 != null) {
            AbstractC6405j.m14283k("serverHello");
            throw null;
        }
        EnumC11489n enumC11489n4 = c11500s0.f44498c.f44409d;
        int[] iArr2 = AbstractC11503u.f44501a;
        i12 = iArr2[enumC11489n4.ordinal()];
        if (i12 != 1) {
            keyAgreement = KeyAgreement.getInstance("ECDH");
            AbstractC6405j.m14275c(keyAgreement);
            if (c11473f2 != null) {
                throw new C0374l("ECDHE_ECDSA: Encryption info should be provided", 0);
            }
            keyAgreement.init(c11473f2.f44435c);
            keyAgreement.doPhase(c11473f2.f44433a, true);
            bArrGenerateSecret = keyAgreement.generateSecret();
            AbstractC6405j.m14275c(bArrGenerateSecret);
        } else {
            if (i12 == 2) {
                throw new C0436e0(7);
            }
            bArrGenerateSecret = new byte[48];
            ((SecureRandom) c11478h2.f44455a.f523b).nextBytes(bArrGenerateSecret);
            bArrGenerateSecret[i11] = b9;
            bArrGenerateSecret[1] = b9;
        }
        c11509x.f44536e = c11478h2;
        c11509x.f44537f = c11465b2;
        c11509x.f44538s = null;
        c11509x.f44531H = bArrGenerateSecret;
        c11509x.f44532L = null;
        c11509x.f44535X = 2;
        i13 = iArr2[enumC11489n2.ordinal()];
        if (i13 != 1) {
            c6845c = new C6845c();
            if (c11473f2 != null) {
                throw new C0374l("ECDHE: Encryption info should be provided", 0);
            }
            AbstractC12416gc.m21932d(c6845c, c11473f2.f44434b);
            c6846dM15032r = c6845c.m15032r();
        } else {
            if (i13 == 2) {
                throw new C0436e0(7);
            }
            c6845c2 = new C6845c();
            PublicKey publicKey2 = certificate2.getPublicKey();
            AbstractC6405j.m14277e(publicKey2, "serverCertificate.publicKey");
            AbstractC12416gc.m21931c(c6845c2, bArrGenerateSecret, publicKey2, (SecureRandom) c11478h2.f44455a.f523b);
            c6846dM15032r = c6845c2.m15032r();
        }
        objM20714k = c11478h2.m20714k(EnumC11490n0.ClientKeyExchange, new C11474f0(c6846dM15032r, 1), c11509x);
        if (objM20714k != enumC9174a) {
            objM20714k = unit;
        }
        if (objM20714k != enumC9174a) {
            c11478h0 = c11478h2;
            bArr = bArrGenerateSecret;
            c11500s1 = c11478h0.serverHello;
            if (c11500s1 == null) {
                AbstractC6405j.m14283k("serverHello");
                throw null;
            }
            secretKeySpec = new SecretKeySpec(bArr, c11500s1.f44498c.f44417l.m22369b());
            clientRandom = c11478h0.f44458d;
            c11500s2 = c11478h0.serverHello;
            if (c11500s2 == null) {
                AbstractC6405j.m14283k("serverHello");
                throw null;
            }
            byte[] bArr6 = c11500s2.f44496a;
            byte[] bArr7 = AbstractC11475g.f44438a;
            AbstractC6405j.m14278f(clientRandom, "clientRandom");
            c11478h0.masterSecret = new SecretKeySpec(AbstractC12380ec.m21898a(secretKeySpec, AbstractC11475g.f44438a, AbstractC7329l.m15673G(clientRandom, bArr6), 48), secretKeySpec.getAlgorithm());
            AbstractC7329l.m15701r(bArr);
            c11478h1 = c11478h0;
            c11509x.f44536e = c11478h1;
            c11509x.f44537f = null;
            c11509x.f44538s = null;
            c11509x.f44531H = null;
            c11509x.f44535X = 4;
            if (c11478h1.m20712i(c11509x) != enumC9174a) {
                secretKeySpec2 = c11478h1.masterSecret;
                if (secretKeySpec2 == null) {
                    AbstractC6405j.m14283k("masterSecret");
                    throw null;
                }
                c11509x.f44536e = null;
                c11509x.f44535X = 5;
                c6845c3 = c11478h1.f44457c;
                c11500s3 = c11478h1.serverHello;
                if (c11500s3 == null) {
                    AbstractC6405j.m14283k("serverHello");
                    throw null;
                }
                byte[] bArrM20701a3 = C11471e.m20701a(c6845c3, c11500s3.f44498c.f44417l.m22370c());
                c6845c4 = new C6845c();
                byte[] bArrM21898a3 = AbstractC12380ec.m21898a(secretKeySpec2, AbstractC11475g.f44440c, bArrM20701a3, 12);
                int i18 = i11;
                AbstractC11153ke.m20446a(c6845c4, bArrM21898a3, i18, bArrM21898a3.length);
                objM20714k2 = c11478h1.m20714k(EnumC11490n0.Finished, new C11474f0(c6845c4.m15032r(), i18), c11509x);
                if (objM20714k2 != enumC9174a) {
                    objM20714k2 = unit;
                }
                if (objM20714k2 == enumC9174a) {
                    return unit;
                }
            }
        }
        return enumC9174a;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00bd A[Catch: all -> 0x0038, TryCatch #3 {all -> 0x0038, blocks: (B:15:0x0033, B:52:0x00d2, B:46:0x00b5, B:48:0x00bd, B:57:0x00e5, B:58:0x00ea), top: B:67:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e5 A[Catch: all -> 0x0038, TRY_ENTER, TryCatch #3 {all -> 0x0038, blocks: (B:15:0x0033, B:52:0x00d2, B:46:0x00b5, B:48:0x00bd, B:57:0x00e5, B:58:0x00ea), top: B:67:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00de, code lost:
    
        if (r5.m20710g(r1) == r2) goto L54;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, ws.h0] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v2, types: [ws.e] */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.Object, ws.h0] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [ws.e] */
    /* JADX WARN: Type inference failed for: r12v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v9, types: [ws.e] */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2, types: [ws.e] */
    /* JADX WARN: Type inference failed for: r3v3, types: [ws.e] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [ws.h0] */
    /* JADX WARN: Type inference failed for: r3v8, types: [ws.e] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [ws.h0] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object, ws.h0] */
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m20709f(AbstractC9529c abstractC9529c) throws Throwable {
        C11513z c11513z;
        int i11;
        Object objM20711h;
        ?? r12;
        ?? r5;
        ?? r11;
        C11500s0 c11500s0;
        ?? r13;
        ?? r14;
        ?? r15;
        Unit unit = Unit.f28134a;
        if (abstractC9529c instanceof C11513z) {
            c11513z = (C11513z) abstractC9529c;
            int i12 = c11513z.f44547Q;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c11513z.f44547Q = i12 - Integer.MIN_VALUE;
            } else {
                c11513z = new C11513z(this, abstractC9529c);
            }
        } else {
            c11513z = new C11513z(this, abstractC9529c);
        }
        Object obj = c11513z.f44545L;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        ?? c11471e = c11513z.f44547Q;
        try {
            try {
                if (c11471e == 0) {
                    AbstractC11267qe.m20542b(obj);
                    c11471e = new C11471e(this.f44457c);
                    c11513z.f44548e = this;
                    c11513z.f44549f = c11471e;
                    i11 = 0;
                    c11513z.f44544H = 0;
                    c11513z.f44547Q = 1;
                    try {
                        Object objM20714k = m20714k(EnumC11490n0.ClientHello, new C7774e(8, this), c11513z);
                        if (objM20714k != enumC9174a) {
                            objM20714k = unit;
                        }
                        if (objM20714k != enumC9174a) {
                        }
                        return enumC9174a;
                    } catch (Throwable th2) {
                        th = th2;
                        this = c11471e;
                        this.close();
                        throw th;
                    }
                }
                if (c11471e == 1) {
                    int i13 = c11513z.f44544H;
                    c11471e = c11513z.f44549f;
                    C11478h0 c11478h0 = (C11478h0) c11513z.f44548e;
                    AbstractC11267qe.m20542b(obj);
                    i11 = i13;
                    this = c11478h0;
                } else {
                    if (c11471e == 2) {
                        int i14 = c11513z.f44544H;
                        C11478h0 c11478h1 = c11513z.f44550s;
                        C11471e c11471e2 = c11513z.f44549f;
                        C11478h0 c11478h2 = (C11478h0) c11513z.f44548e;
                        try {
                            AbstractC11267qe.m20542b(obj);
                            i11 = i14;
                            r12 = c11471e2;
                            objM20711h = obj;
                            r5 = c11478h1;
                            r11 = c11478h2;
                            r5.serverHello = (C11500s0) objM20711h;
                            c11500s0 = r11.serverHello;
                            if (c11500s0 != null) {
                                AbstractC6405j.m14283k("serverHello");
                                throw null;
                            }
                            r11.m20715l(c11500s0);
                            c11513z.f44548e = r11;
                            c11513z.f44549f = r12;
                            c11513z.f44550s = null;
                            c11513z.f44544H = i11;
                            c11513z.f44547Q = 3;
                            if (r11.m20707c(c11513z) == enumC9174a) {
                                r13 = r11;
                                r14 = r12;
                                c11513z.f44548e = r14;
                                c11513z.f44549f = null;
                                c11513z.f44544H = i11;
                                c11513z.f44547Q = 4;
                                r15 = r14;
                            }
                            return enumC9174a;
                        } catch (Throwable th3) {
                            th = th3;
                            this = c11471e2;
                            try {
                                this.close();
                            } catch (Throwable th4) {
                                AbstractC6848f.m15038a(th, th4);
                            }
                            throw th;
                        }
                    }
                    if (c11471e == 3) {
                        int i15 = c11513z.f44544H;
                        C11471e c11471e3 = c11513z.f44549f;
                        C11478h0 c11478h3 = (C11478h0) c11513z.f44548e;
                        AbstractC11267qe.m20542b(obj);
                        i11 = i15;
                        r14 = c11471e3;
                        r13 = c11478h3;
                        c11513z.f44548e = r14;
                        c11513z.f44549f = null;
                        c11513z.f44544H = i11;
                        c11513z.f44547Q = 4;
                        r15 = r14;
                    } else {
                        if (c11471e != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C11471e c11471e4 = (C11471e) c11513z.f44548e;
                        AbstractC11267qe.m20542b(obj);
                        r15 = c11471e4;
                    }
                }
                r15.close();
                return unit;
                c11513z.f44548e = this;
                c11513z.f44549f = c11471e;
                c11513z.f44550s = this;
                c11513z.f44544H = i11;
                c11513z.f44547Q = 2;
                objM20711h = this.m20711h(c11513z);
                if (objM20711h != enumC9174a) {
                    ?? r16 = this;
                    r12 = c11471e;
                    r5 = r16;
                    r11 = r16;
                    r5.serverHello = (C11500s0) objM20711h;
                    c11500s0 = r11.serverHello;
                    if (c11500s0 != null) {
                        AbstractC6405j.m14283k("serverHello");
                        throw null;
                    }
                    r11.m20715l(c11500s0);
                    c11513z.f44548e = r11;
                    c11513z.f44549f = r12;
                    c11513z.f44550s = null;
                    c11513z.f44544H = i11;
                    c11513z.f44547Q = 3;
                    if (r11.m20707c(c11513z) == enumC9174a) {
                        r13 = r11;
                        r14 = r12;
                        c11513z.f44548e = r14;
                        c11513z.f44549f = null;
                        c11513z.f44544H = i11;
                        c11513z.f44547Q = 4;
                        r15 = r14;
                    }
                }
                return enumC9174a;
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public final Object m20710g(AbstractC9529c abstractC9529c) throws Throwable {
        C11466b0 c11466b0;
        if (abstractC9529c instanceof C11466b0) {
            c11466b0 = (C11466b0) abstractC9529c;
            int i11 = c11466b0.f44402H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c11466b0.f44402H = i11 - Integer.MIN_VALUE;
            } else {
                c11466b0 = new C11466b0(this, abstractC9529c);
            }
        } else {
            c11466b0 = new C11466b0(this, abstractC9529c);
        }
        Object objM11484C = c11466b0.f44404f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c11466b0.f44402H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM11484C);
            C4076y c4076y = this.f44454L;
            c11466b0.f44403e = this;
            c11466b0.f44402H = 1;
            objM11484C = c4076y.f20954d.m11484C(c11466b0);
            if (objM11484C == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c11466b0.f44403e;
            AbstractC11267qe.m20542b(objM11484C);
        }
        C11486l0 c11486l0 = (C11486l0) objM11484C;
        if (c11486l0.f44486a != EnumC11490n0.Finished) {
            throw new C0374l("Finished handshake expected, received: " + c11486l0, 0);
        }
        byte[] bArrM20507c = AbstractC11210ne.m20507c(c11486l0.f44487b);
        C6845c c6845c = this.f44457c;
        C11500s0 c11500s0 = this.serverHello;
        if (c11500s0 == null) {
            AbstractC6405j.m14283k("serverHello");
            throw null;
        }
        byte[] bArrM20701a = C11471e.m20701a(c6845c, c11500s0.f44498c.f44417l.m22370c());
        SecretKeySpec secretKeySpec = this.masterSecret;
        if (secretKeySpec == null) {
            AbstractC6405j.m14283k("masterSecret");
            throw null;
        }
        byte[] bArrM21898a = AbstractC12380ec.m21898a(secretKeySpec, AbstractC11475g.f44441d, bArrM20701a, bArrM20507c.length);
        if (Arrays.equals(bArrM20507c, bArrM21898a)) {
            return Unit.f28134a;
        }
        throw new C0374l(AbstractC12166p.m21683d("Handshake: ServerFinished verification failed:\n                |Expected: " + AbstractC7329l.m15670D(bArrM21898a, null, null, 63) + "\n                |Actual: " + AbstractC7329l.m15670D(bArrM20507c, null, null, 63) + "\n                "), 0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: h */
    public final Object m20711h(AbstractC9529c abstractC9529c) throws Throwable {
        C11468c0 c11468c0;
        EnumC12889n enumC12889n;
        if (abstractC9529c instanceof C11468c0) {
            c11468c0 = (C11468c0) abstractC9529c;
            int i11 = c11468c0.f44424s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c11468c0.f44424s = i11 - Integer.MIN_VALUE;
            } else {
                c11468c0 = new C11468c0(this, abstractC9529c);
            }
        } else {
            c11468c0 = new C11468c0(this, abstractC9529c);
        }
        Object objM11484C = c11468c0.f44422e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c11468c0.f44424s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM11484C);
            c11468c0.f44424s = 1;
            objM11484C = this.f44454L.f20954d.m11484C(c11468c0);
            if (objM11484C == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objM11484C);
        }
        C11486l0 c11486l0 = (C11486l0) objM11484C;
        if (c11486l0.f44486a != EnumC11490n0.ServerHello) {
            throw new IllegalStateException(("Expected TLS handshake ServerHello but got " + c11486l0.f44486a).toString());
        }
        C6846d c6846d = c11486l0.f44487b;
        AbstractC6405j.m14278f(c6846d, "<this>");
        C11512y0 c11512y0 = EnumC11514z0.Companion;
        int iM20413a = AbstractC11116ie.m20413a(c6846d) & 65535;
        c11512y0.getClass();
        EnumC11514z0 enumC11514z0M20729a = C11512y0.m20729a(iM20413a);
        byte[] bArr = new byte[32];
        AbstractC11097he.m20402a(c6846d, bArr, 32);
        int i13 = c6846d.readByte() & 255;
        if (i13 > 32) {
            throw new C0374l(AbstractC8471a.m17546g(i13, "sessionId length limit of 32 bytes exceeded: ", " specified"), 0);
        }
        byte[] bArr2 = new byte[32];
        AbstractC11097he.m20402a(c6846d, bArr2, i13);
        short sM20413a = AbstractC11116ie.m20413a(c6846d);
        short s5 = (short) (c6846d.readByte() & 255);
        if (s5 != 0) {
            throw new C0374l(AbstractC8471a.m17546g(s5, "Unsupported TLS compression method ", " (only null 0 compression method is supported)"), 0);
        }
        if (((int) c6846d.m15046l()) == 0) {
            return new C11500s0(enumC11514z0M20729a, bArr, bArr2, sM20413a, C7339v.f30921a);
        }
        int iM20413a2 = AbstractC11116ie.m20413a(c6846d) & 65535;
        if (((int) c6846d.m15046l()) != iM20413a2) {
            StringBuilder sbM19444j = AbstractC10177l0.m19444j(iM20413a2, "Invalid extensions size: requested ", ", available ");
            sbM19444j.append(c6846d.m15046l());
            throw new C0374l(sbM19444j.toString(), 0);
        }
        ArrayList arrayList = new ArrayList();
        while (c6846d.m15046l() > 0) {
            int iM20413a3 = AbstractC11116ie.m20413a(c6846d) & 65535;
            int iM20413a4 = AbstractC11116ie.m20413a(c6846d) & 65535;
            EnumC12889n.Companion.getClass();
            EnumC12889n[] enumC12889nArrValues = EnumC12889n.values();
            int length = enumC12889nArrValues.length;
            int i14 = 0;
            while (true) {
                if (i14 >= length) {
                    enumC12889n = null;
                    break;
                }
                enumC12889n = enumC12889nArrValues[i14];
                if (enumC12889n.m22376a() == ((short) iM20413a3)) {
                    break;
                }
                i14++;
            }
            if (enumC12889n == null) {
                throw new C0374l(AbstractC8471a.m17545f(iM20413a3, "Unknown server hello extension type: "), 0);
            }
            C6845c c6845c = new C6845c();
            try {
                byte[] bArrM20506b = AbstractC11210ne.m20506b(c6846d, iM20413a4);
                AbstractC11153ke.m20446a(c6845c, bArrM20506b, 0, bArrM20506b.length);
                arrayList.add(new C12887l(enumC12889n, c6845c.m15032r()));
            } catch (Throwable th2) {
                c6845c.close();
                throw th2;
            }
        }
        return new C11500s0(enumC11514z0M20729a, bArr, bArr2, sM20413a, arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: i */
    public final Object m20712i(AbstractC9529c abstractC9529c) throws Throwable {
        C11470d0 c11470d0;
        Throwable th2;
        C6846d c6846d;
        if (abstractC9529c instanceof C11470d0) {
            c11470d0 = (C11470d0) abstractC9529c;
            int i11 = c11470d0.f44425H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c11470d0.f44425H = i11 - Integer.MIN_VALUE;
            } else {
                c11470d0 = new C11470d0(this, abstractC9529c);
            }
        } else {
            c11470d0 = new C11470d0(this, abstractC9529c);
        }
        Object obj = c11470d0.f44427f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c11470d0.f44425H;
        if (i12 != 0) {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6846d = c11470d0.f44426e;
            try {
                AbstractC11267qe.m20542b(obj);
                return Unit.f28134a;
            } catch (Throwable th3) {
                th2 = th3;
                c6846d.m15048s();
                throw th2;
            }
        }
        AbstractC11267qe.m20542b(obj);
        C6845c c6845c = new C6845c();
        try {
            c6845c.m15035x((byte) 1);
            C6846d c6846dM15032r = c6845c.m15032r();
            try {
                C4048a c4048a = this.f44453H;
                C11492o0 c11492o0 = new C11492o0(EnumC11496q0.ChangeCipherSpec, c6846dM15032r);
                c11470d0.f44426e = c6846dM15032r;
                c11470d0.f44425H = 1;
                if (c4048a.mo11474k(c11492o0, c11470d0) == enumC9174a) {
                    return enumC9174a;
                }
                return Unit.f28134a;
            } catch (Throwable th4) {
                th2 = th4;
                c6846d = c6846dM15032r;
                c6846d.m15048s();
                throw th2;
            }
        } catch (Throwable th5) {
            c6845c.close();
            throw th5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: j */
    public final EnumC9174a m20713j(AbstractC9529c abstractC9529c) {
        C11472e0 c11472e0;
        if (abstractC9529c instanceof C11472e0) {
            c11472e0 = (C11472e0) abstractC9529c;
            int i11 = c11472e0.f44432s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c11472e0.f44432s = i11 - Integer.MIN_VALUE;
            } else {
                c11472e0 = new C11472e0(this, abstractC9529c);
            }
        } else {
            c11472e0 = new C11472e0(this, abstractC9529c);
        }
        Object obj = c11472e0.f44430e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c11472e0.f44432s;
        int i13 = 1;
        if (i12 != 0) {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            return null;
        }
        AbstractC11267qe.m20542b(obj);
        Iterator it = ((List) this.f44455a.f524c).iterator();
        if (it.hasNext()) {
            throw AbstractC2834b.m8490g(it);
        }
        EnumC11490n0 enumC11490n0 = EnumC11490n0.Certificate;
        Function1 c5596d = new C5596d(i13);
        c11472e0.f44432s = 1;
        if (m20714k(enumC11490n0, c5596d, c11472e0) == enumC9174a) {
            return enumC9174a;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: k */
    public final Object m20714k(EnumC11490n0 enumC11490n0, Function1 function1, AbstractC9529c abstractC9529c) throws Throwable {
        C11476g0 c11476g0;
        C11492o0 c11492o0;
        if (abstractC9529c instanceof C11476g0) {
            c11476g0 = (C11476g0) abstractC9529c;
            int i11 = c11476g0.f44442H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c11476g0.f44442H = i11 - Integer.MIN_VALUE;
            } else {
                c11476g0 = new C11476g0(this, abstractC9529c);
            }
        } else {
            c11476g0 = new C11476g0(this, abstractC9529c);
        }
        Object obj = c11476g0.f44444f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c11476g0.f44442H;
        if (i12 != 0) {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c11492o0 = c11476g0.f44443e;
            try {
                AbstractC11267qe.m20542b(obj);
                return Unit.f28134a;
            } catch (Throwable th2) {
                th = th2;
                c11492o0.f44494c.m15048s();
                throw th;
            }
        }
        AbstractC11267qe.m20542b(obj);
        C6845c c6845c = new C6845c();
        try {
            function1.invoke(c6845c);
            C6846d c6846dM15032r = c6845c.m15032r();
            C6845c c6845c2 = new C6845c();
            try {
                AbstractC12416gc.m21934f(c6845c2, enumC11490n0, (int) c6846dM15032r.m15046l());
                c6845c2.m15036y(c6846dM15032r);
                C6846d c6846dM15032r2 = c6845c2.m15032r();
                C11471e.m20702d(this.f44457c, c6846dM15032r2);
                C11492o0 c11492o1 = new C11492o0(EnumC11496q0.Handshake, c6846dM15032r2);
                try {
                    C4048a c4048a = this.f44453H;
                    c11476g0.f44443e = c11492o1;
                    c11476g0.f44442H = 1;
                    if (c4048a.mo11474k(c11492o1, c11476g0) == enumC9174a) {
                        return enumC9174a;
                    }
                    return Unit.f28134a;
                } catch (Throwable th3) {
                    th = th3;
                    c11492o0 = c11492o1;
                    c11492o0.f44494c.m15048s();
                    throw th;
                }
            } catch (Throwable th4) {
                c6845c2.close();
                throw th4;
            }
        } catch (Throwable th5) {
            c6845c.close();
            throw th5;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m20715l(C11500s0 c11500s0) throws C0374l {
        C11467c c11467c = c11500s0.f44498c;
        if (!((List) this.f44455a.f526e).contains(c11467c)) {
            throw new IllegalStateException(AbstractC0073a.m167s(new StringBuilder("Unsupported cipher suite "), c11467c.f44407b, " in SERVER_HELLO").toString());
        }
        List list = AbstractC12886k.f47649a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            C12878c c12878c = (C12878c) obj;
            if (c12878c.f47643a == c11467c.f44417l && c12878c.f47644b == c11467c.f44418m) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            throw new C0374l("No appropriate hash algorithm for suite: " + c11467c, 0);
        }
        ArrayList arrayList2 = c11500s0.f44499d;
        if (arrayList2.isEmpty()) {
            return;
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (arrayList2.contains((C12878c) it.next())) {
                    return;
                }
            }
        }
        throw new C0374l("No sign algorithms in common. \nServer candidates: " + arrayList2 + " \nClient candidates: " + arrayList, 0);
    }
}
