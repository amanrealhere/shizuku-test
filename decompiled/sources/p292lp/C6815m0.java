package p292lp;

import androidx.lifecycle.C0548l0;
import androidx.lifecycle.C0550m0;
import androidx.lifecycle.C0559r;
import androidx.room.C0656l;
import androidx.room.C0663n0;
import ao.C0695c;
import ao.C0701g;
import ao.C0704j;
import ao.C0709o;
import ao.C0714t;
import ao.C0715u;
import co.C1710c;
import co.C1711d;
import co.C1713f;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.security.keystore.AttestationUtils;
import com.sec.spac.core.data.local.C3397t0;
import com.sec.spac.core.data.local.p075db.AppDatabase;
import com.sec.spac.core.data.local.p075db.model.FPTModel;
import com.sec.spac.core.data.local.p075db.model.LTTModel;
import com.sec.spac.core.data.local.p075db.model.TokenValidationPolicyModel;
import com.sec.spac.core.domain.model.CertificateContents;
import com.sec.spac.core.domain.model.CredentialRefreshResult;
import com.sec.spac.core.domain.model.ProactiveRenewalPolicy;
import com.sec.spac.core.domain.model.PublicMetadata;
import com.sec.spac.core.domain.model.RenewalWindow;
import com.sec.spac.core.domain.model.StagedFptCredentials;
import com.sec.spac.core.domain.model.TGSResponse;
import com.sec.spac.core.domain.model.Token;
import com.sec.spac.core.domain.model.TokenRequest;
import com.sec.spac.shaded.google.protobuf.AbstractC3443e0;
import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.AbstractC3458i;
import com.sec.spac.shaded.google.protobuf.C3454h;
import com.sec.spac.shaded.google.protobuf.C3517x1;
import com.sec.spac.shaded.google.protobuf.C3520y1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3483o0;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.interfaces.RSAPublicKey;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import jo.C6164b;
import jo.C6165c;
import jo.C6172j;
import jo.C6173k;
import jo.C6175m;
import jo.C6177o;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.AbstractC6422a;
import kotlinx.coroutines.sync.Mutex;
import lu.C6867p;
import mu.AbstractC7329l;
import mu.AbstractC7333p;
import mu.C7339v;
import my.C7414b;
import np.C7585e;
import p004a3.AbstractC0073a;
import p004a3.C0080h;
import p008a7.C0138j0;
import p008a7.C0154r0;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p099dq.AbstractC4012c;
import p108e0.C4152v;
import p115e8.C4206c;
import p127eq.C4290b;
import p203hy.C5518c;
import p243jn.AbstractC6161j;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p257k3.AbstractC6317a;
import p350op.C7889b;
import p350op.EnumC7888a;
import p376pp.C8242a;
import p376pp.C8243b;
import p376pp.C8245d;
import p376pp.C8246e;
import p376pp.C8247f;
import p376pp.C8248g;
import p376pp.C8249h;
import p403qr.C8677w1;
import p403qr.EnumC8665s1;
import p474u9.AbstractC10247r7;
import p508vs.C10789d;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11410yb;
import p545x9.AbstractC11960z6;
import p554xk.C12033a;
import p558xp.C12059a;
import p559xq.AbstractC12075o;
import p559xq.C12067g;
import p559xq.C12069i;
import p559xq.C12077q;
import p578y9.AbstractC12327bd;
import p578y9.AbstractC12345cd;
import p578y9.AbstractC12381ed;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: lp.m0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6815m0 {

    /* JADX INFO: renamed from: a */
    public final C3397t0 f29661a;

    /* JADX INFO: renamed from: b */
    public final C4206c f29662b;

    /* JADX INFO: renamed from: c */
    public final C0080h f29663c;

    /* JADX INFO: renamed from: d */
    public final C12077q f29664d;

    /* JADX INFO: renamed from: e */
    public final AbstractC6422a f29665e;

    /* JADX INFO: renamed from: f */
    public final C7414b f29666f;

    /* JADX INFO: renamed from: g */
    public final C5518c f29667g;

    /* JADX INFO: renamed from: h */
    public final AtomicBoolean f29668h;

    public C6815m0(C3397t0 tokenValidationPolicyLocalDataSource, C4206c lttLocalDataSource, C0080h fptLocalDataSource, C12077q userManager) {
        C6237f c6237f = AbstractC0899k0.f3948a;
        ExecutorC6236e ioDispatcher = ExecutorC6236e.f27668c;
        AbstractC6405j.m14278f(tokenValidationPolicyLocalDataSource, "tokenValidationPolicyLocalDataSource");
        AbstractC6405j.m14278f(lttLocalDataSource, "lttLocalDataSource");
        AbstractC6405j.m14278f(fptLocalDataSource, "fptLocalDataSource");
        AbstractC6405j.m14278f(userManager, "userManager");
        AbstractC6405j.m14278f(ioDispatcher, "ioDispatcher");
        this.f29661a = tokenValidationPolicyLocalDataSource;
        this.f29662b = lttLocalDataSource;
        this.f29663c = fptLocalDataSource;
        this.f29664d = userManager;
        this.f29665e = ioDispatcher;
        this.f29666f = new C7414b();
        this.f29667g = AbstractC0878d0.m2361c(AbstractC11960z6.m21366c(ioDispatcher, AbstractC0878d0.m2363e()));
        this.f29668h = new AtomicBoolean(false);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00dc  */
    /* JADX INFO: renamed from: a */
    public static TGSResponse m14991a(C0138j0 c0138j0, C6175m c6175m) {
        C12059a c12059a;
        Pair pair;
        ArrayList arrayList = new ArrayList();
        InterfaceC3483o0 interfaceC3483o0M13978t = c6175m.m13978t();
        AbstractC6405j.m14277e(interfaceC3483o0M13978t, "getOttBlindedSignaturesList(...)");
        Iterator<E> it = interfaceC3483o0M13978t.iterator();
        while (true) {
            Pair pair2 = null;
            if (!it.hasNext()) {
                break;
            }
            C6177o c6177o = (C6177o) it.next();
            byte[] bArrM10584v = c6177o.m13981s().m10584v();
            String strM13982t = c6177o.m13982t();
            AbstractC6405j.m14277e(strM13982t, "getMessageId(...)");
            c0138j0.getClass();
            HashMap map = (HashMap) c0138j0.f385b;
            AbstractC4012c.m11453e("BlindTokenManager", "Verifying OTT");
            HashMap map2 = (HashMap) c0138j0.f389f;
            TokenRequest tokenRequest = (TokenRequest) map2.get(strM13982t);
            if (tokenRequest == null || (c12059a = (C12059a) map.get(strM13982t)) == null) {
                pair = null;
            } else {
                byte[] bArrM21482c = c12059a.m21482c(bArrM10584v);
                boolean zM21480a = c12059a.m21480a(bArrM21482c, tokenRequest.m10304a());
                AbstractC4012c.m11453e("BlindTokenManager", "Verify OTT " + zM21480a);
                pair = new Pair(Boolean.valueOf(zM21480a), bArrM21482c);
            }
            if (pair != null) {
                TokenRequest tokenRequest2 = (TokenRequest) map2.get(strM13982t);
                if (((Boolean) pair.f28131a).booleanValue()) {
                    AbstractC6405j.m14275c(tokenRequest2);
                    byte[] ottAuthenticator = (byte[]) pair.f28132b;
                    AbstractC6405j.m14278f(ottAuthenticator, "ottAuthenticator");
                    AbstractC4012c.m11453e("BlindTokenManager", "Generating OTT");
                    try {
                        Token token = new Token(tokenRequest2.getTokenType(), tokenRequest2.getTokenKeyId(), tokenRequest2.getNonce(), tokenRequest2.getChallengeDigest(), ottAuthenticator);
                        ((HashMap) c0138j0.f391h).put(strM13982t, token);
                        AbstractC4012c.m11453e("BlindTokenManager", "Generation Successful");
                        Object obj = ((HashMap) c0138j0.f392i).get(strM13982t);
                        AbstractC6405j.m14275c(obj);
                        pair2 = new Pair(token, obj);
                    } catch (Exception e2) {
                        AbstractC4012c.m11452d("BlindTokenManager", "Generation Failed", null);
                        e2.printStackTrace();
                    }
                } else {
                    map2.clear();
                    map.clear();
                }
            } else {
                map2.clear();
                map.clear();
            }
            if (pair2 != null) {
                arrayList.add(pair2);
            }
        }
        if (!arrayList.isEmpty()) {
            return new TGSResponse(arrayList, c6175m.m13980v(), c6175m.m13979u());
        }
        AbstractC4012c.m11452d("TGSDataSource", "No OTTs unblinded from TGS response", null);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX INFO: renamed from: c */
    public static final Serializable m14992c(C6815m0 c6815m0, C8677w1 c8677w1, C6173k c6173k, PublicMetadata publicMetadata, AbstractC9529c abstractC9529c) throws Throwable {
        C6816n c6816n;
        byte[] bArr;
        Object objM15001g;
        C6173k c6173k2;
        byte[] bArr2;
        StagedFptCredentials stagedFptCredentials;
        if (abstractC9529c instanceof C6816n) {
            c6816n = (C6816n) abstractC9529c;
            int i11 = c6816n.f29672Q;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6816n.f29672Q = i11 - Integer.MIN_VALUE;
            } else {
                c6816n = new C6816n(c6815m0, abstractC9529c);
            }
        } else {
            c6816n = new C6816n(c6815m0, abstractC9529c);
        }
        C6816n c6816n2 = c6816n;
        Object objM15003i = c6816n2.f29670L;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6816n2.f29672Q;
        if (i12 != 0) {
            if (i12 == 1) {
                byte[] bArr3 = c6816n2.f29669H;
                bArr2 = c6816n2.f29675s;
                C6173k c6173k3 = c6816n2.f29674f;
                C6815m0 c6815m1 = (C6815m0) c6816n2.f29673e;
                AbstractC11267qe.m20542b(objM15003i);
                objM15001g = objM15003i;
                c6173k2 = c6173k3;
                bArr = bArr3;
                c6815m0 = c6815m1;
            } else {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                stagedFptCredentials = (StagedFptCredentials) c6816n2.f29673e;
                AbstractC11267qe.m20542b(objM15003i);
            }
            return new Pair((C6175m) objM15003i, stagedFptCredentials);
        }
        AbstractC11267qe.m20542b(objM15003i);
        C4290b c4290bM19517a = AbstractC10247r7.m19517a(c8677w1);
        C0701g c0701g = (c4290bM19517a.f21543a == EnumC8665s1.UNAUTHENTICATED && AbstractC6405j.m14274b(c4290bM19517a.f21544b, "TGS40003")) ? c4290bM19517a.f21546d : null;
        if (c0701g != null) {
            C6867p c6867pM14995r = m14995r(c0701g);
            byte[] bArr4 = (byte[]) c6867pM14995r.f29838a;
            byte[] bArr5 = (byte[]) c6867pM14995r.f29839b;
            bArr = (byte[]) c6867pM14995r.f29840c;
            AbstractC3458i abstractC3458iM13975B = c6173k.m13975B();
            AbstractC6405j.m14277e(abstractC3458iM13975B, "getPublicMetadataFpt(...)");
            C0715u c0715uM2200z = C0715u.m2200z(abstractC3458iM13975B);
            String strM2203x = c0715uM2200z.m2203x();
            AbstractC6405j.m14277e(strM2203x, "getTokenValidationPolicyId(...)");
            C3520y1 c3520y1M2202w = c0715uM2200z.m2202w();
            AbstractC6405j.m14277e(c3520y1M2202w, "getExpiresAtSeconds(...)");
            String strM2201v = c0715uM2200z.m2201v();
            AbstractC6405j.m14277e(strM2201v, "getAppId(...)");
            PublicMetadata publicMetadata2 = new PublicMetadata(strM2203x, c3520y1M2202w, strM2201v);
            Long l11 = new Long(publicMetadata.getExpiresAtSeconds().m10764w());
            c6816n2.f29673e = c6815m0;
            c6816n2.f29674f = c6173k;
            c6816n2.f29675s = bArr5;
            c6816n2.f29669H = bArr;
            c6816n2.f29672Q = 1;
            objM15001g = c6815m0.m15001g(publicMetadata2, bArr4, bArr5, bArr, l11, c6816n2);
            if (objM15001g != enumC9174a) {
                c6173k2 = c6173k;
                bArr2 = bArr5;
            }
            return enumC9174a;
        }
        return null;
        StagedFptCredentials stagedFptCredentials2 = (StagedFptCredentials) objM15001g;
        if (stagedFptCredentials2 != null) {
            AbstractC3443e0 abstractC3443e0 = (AbstractC3443e0) c6173k2.mo2151g(EnumC3451g0.NEW_BUILDER);
            AbstractC3455h0 abstractC3455h0 = abstractC3443e0.f19180a;
            if (!abstractC3455h0.getClass().isInstance(c6173k2)) {
                throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
            }
            if (!abstractC3455h0.equals(c6173k2)) {
                abstractC3443e0.m10468c();
                AbstractC3443e0.m10464d(abstractC3443e0.f19181b, c6173k2);
            }
            C6172j c6172j = (C6172j) abstractC3443e0;
            byte[] fpt = stagedFptCredentials2.getFpt();
            C3454h c3454hM10582h = AbstractC3458i.m10582h(0, fpt.length, fpt);
            c6172j.m10468c();
            C6173k.m13969u((C6173k) c6172j.f19181b, c3454hM10582h);
            C3454h c3454hM10582h2 = AbstractC3458i.m10582h(0, bArr2.length, bArr2);
            c6172j.m10468c();
            C6173k.m13971w((C6173k) c6172j.f19181b, c3454hM10582h2);
            C3454h c3454hM10582h3 = AbstractC3458i.m10582h(0, bArr.length, bArr);
            c6172j.m10468c();
            C6173k.m13972x((C6173k) c6172j.f19181b, c3454hM10582h3);
            C6173k c6173k4 = (C6173k) c6172j.m10466a();
            c6816n2.f29673e = stagedFptCredentials2;
            c6816n2.f29674f = null;
            c6816n2.f29675s = null;
            c6816n2.f29669H = null;
            c6816n2.f29672Q = 2;
            objM15003i = c6815m0.m15003i(c6173k4, "TGS_ISSUE_OTTS_RPC_AFTER_CHALLENGE_MS", c6816n2);
            if (objM15003i != enumC9174a) {
                stagedFptCredentials = stagedFptCredentials2;
                return new Pair((C6175m) objM15003i, stagedFptCredentials);
            }
            return enumC9174a;
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    public static C6173k m14993p(C0138j0 c0138j0, byte[] bArr, PublicMetadata publicMetadata, PublicMetadata publicMetadata2, C6825s c6825s) {
        return m14994q(c0138j0, bArr, publicMetadata, c6825s.f29721a, c6825s.f29722b, c6825s.f29723c, c6825s.f29724d, publicMetadata2);
    }

    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX INFO: renamed from: q */
    public static C6173k m14994q(C0138j0 c0138j0, byte[] bArr, PublicMetadata publicMetadata, byte[] bArr2, PublicMetadata publicMetadata2, byte[] bArr3, byte[] bArr4, PublicMetadata publicMetadata3) {
        int i11;
        TokenRequest tokenRequest;
        byte[] bArr5;
        byte[] bArr6 = bArr;
        byte[] bArr7 = AbstractC12327bd.f46636e;
        AbstractC6405j.m14275c(bArr7);
        int i12 = 2;
        String strM15670D = AbstractC7329l.m15670D(bArr7, "", new C12033a((char) 2), 30);
        C6172j c6172jM13966D = C6173k.m13966D();
        c6172jM13966D.m10468c();
        C6173k.m13973y((C6173k) c6172jM13966D.f19181b, strM15670D);
        C3454h c3454hM10582h = AbstractC3458i.m10582h(0, bArr6.length, bArr6);
        c6172jM13966D.m10468c();
        C6173k.m13967s((C6173k) c6172jM13966D.f19181b, c3454hM10582h);
        C3454h c3454hM10582h2 = AbstractC3458i.m10582h(0, bArr2.length, bArr2);
        c6172jM13966D.m10468c();
        C6173k.m13969u((C6173k) c6172jM13966D.f19181b, c3454hM10582h2);
        C3454h c3454hM20679b = AbstractC11410yb.m20679b(publicMetadata2);
        c6172jM13966D.m10468c();
        C6173k.m13970v((C6173k) c6172jM13966D.f19181b, c3454hM20679b);
        C3454h c3454hM10582h3 = AbstractC3458i.m10582h(0, bArr4.length, bArr4);
        c6172jM13966D.m10468c();
        C6173k.m13971w((C6173k) c6172jM13966D.f19181b, c3454hM10582h3);
        ArrayList arrayList = new ArrayList();
        C12069i c12069i = AbstractC12075o.f45965a;
        int i13 = 0;
        while (i13 < 10) {
            String messageId = String.valueOf(i13);
            byte[] bArrM10276d = publicMetadata3.m10276d();
            c0138j0.getClass();
            AbstractC6405j.m14278f(messageId, "messageId");
            AbstractC4012c.m11453e("BlindTokenManager", "Generating OTT Request");
            try {
                byte[] bArr8 = new byte[i12];
                bArr8[1] = i12;
                byte[] bArr9 = new byte[32];
                new SecureRandom().nextBytes(bArr9);
                byte[] bArr10 = AbstractC12327bd.f46636e;
                AbstractC6405j.m14275c(bArr10);
                byte[] bArrDigest = MessageDigest.getInstance(AttestationUtils.PUBKEY_DIGEST_ALGORITHM).digest(AbstractC7329l.m15673G(bArr6, bArr9));
                AbstractC6405j.m14277e(bArrDigest, "digest(...)");
                byte[] bArr11 = new byte[32];
                i11 = i13;
                try {
                    new SecureRandom().nextBytes(bArr11);
                    byte[] bArrDigest2 = MessageDigest.getInstance(AttestationUtils.PUBKEY_DIGEST_ALGORITHM).digest(bArr11);
                    AbstractC6405j.m14277e(bArrDigest2, "digest(...)");
                    tokenRequest = new TokenRequest(bArr8, bArr10, bArrDigest, bArrDigest2);
                    ((HashMap) c0138j0.f392i).put(messageId, bArr9);
                    ((HashMap) c0138j0.f389f).put(messageId, tokenRequest);
                    AbstractC4012c.m11453e("BlindTokenManager", "Generation Successful");
                } catch (Exception e2) {
                    e = e2;
                    AbstractC4012c.m11452d("BlindTokenManager", "Generation Failed", null);
                    e.printStackTrace();
                    tokenRequest = null;
                }
            } catch (Exception e11) {
                e = e11;
                i11 = i13;
            }
            if (tokenRequest == null) {
                bArr5 = null;
            } else {
                AbstractC4012c.m11453e("BlindTokenManager", "Blinding OTT Request");
                try {
                    PublicKey publicKey = AbstractC12327bd.f46633b;
                    AbstractC6405j.m14276d(publicKey, "null cannot be cast to non-null type java.security.interfaces.RSAPublicKey");
                    C12059a c12059a = new C12059a(AbstractC12381ed.m21901c((RSAPublicKey) publicKey, bArrM10276d));
                    byte[] bArrM21481b = c12059a.m21481b(tokenRequest.m10304a());
                    ((HashMap) c0138j0.f385b).put(messageId, c12059a);
                    AbstractC4012c.m11453e("BlindTokenManager", "Blinding Successful");
                    bArr5 = bArrM21481b;
                } catch (Exception e12) {
                    AbstractC6317a.m14177u("Blinding Failed: ", e12.getMessage(), "BlindTokenManager", null);
                    bArr5 = null;
                }
            }
            C6164b c6164bM13958v = C6165c.m13958v();
            String strValueOf = String.valueOf(i11);
            c6164bM13958v.m10468c();
            C6165c.m13955s((C6165c) c6164bM13958v.f19181b, strValueOf);
            C3454h c3454hM10582h4 = AbstractC3458i.m10582h(0, bArr5.length, bArr5);
            c6164bM13958v.m10468c();
            C6165c.m13956t((C6165c) c6164bM13958v.f19181b, c3454hM10582h4);
            C0714t c0714tM2199y = C0715u.m2199y();
            c0714tM2199y.m2195i(publicMetadata3.getTokenValidationPolicyId());
            c0714tM2199y.m2194g(publicMetadata3.getExpiresAtSeconds());
            c0714tM2199y.m2193f(publicMetadata3.getAppId());
            byte[] bArrM10433c = ((C0715u) c0714tM2199y.m10466a()).m10433c();
            C3454h c3454hM10582h5 = AbstractC3458i.m10582h(0, bArrM10433c.length, bArrM10433c);
            AbstractC6405j.m14277e(c3454hM10582h5, "copyFrom(...)");
            c6164bM13958v.m10468c();
            C6165c.m13957u((C6165c) c6164bM13958v.f19181b, c3454hM10582h5);
            arrayList.add(c6164bM13958v.m10466a());
            i13 = i11 + 1;
            bArr6 = bArr;
            i12 = 2;
        }
        c6172jM13966D.m10468c();
        C6173k.m13974z((C6173k) c6172jM13966D.f19181b, arrayList);
        C3454h c3454hM20679b2 = AbstractC11410yb.m20679b(publicMetadata);
        c6172jM13966D.m10468c();
        C6173k.m13968t((C6173k) c6172jM13966D.f19181b, c3454hM20679b2);
        C3454h c3454hM10582h6 = AbstractC3458i.m10582h(0, bArr3.length, bArr3);
        c6172jM13966D.m10468c();
        C6173k.m13972x((C6173k) c6172jM13966D.f19181b, c3454hM10582h6);
        return (C6173k) c6172jM13966D.m10466a();
    }

    /* JADX INFO: renamed from: r */
    public static C6867p m14995r(C0701g c0701g) {
        byte[] bArrM10584v = c0701g.m2172s().m10584v();
        byte[] bArrM10584v2 = c0701g.m2174v().m10584v();
        byte[] bArrM10584v3 = c0701g.m2173t().m10584v();
        if (bArrM10584v.length != 0 && bArrM10584v2.length != 0 && bArrM10584v3.length != 0) {
            return new C6867p(bArrM10584v, bArrM10584v2, bArrM10584v3);
        }
        int length = bArrM10584v.length;
        int length2 = bArrM10584v2.length;
        throw new C8243b(AbstractC6317a.m14169m(AbstractC2834b.m8502s("Invalid fraud challenge from TGS (challenge=", "B, fraudNonce=", "B, challengeKeyId=", length, length2), bArrM10584v3.length, "B)"), 0, 6);
    }

    /* JADX INFO: renamed from: s */
    public static void m14996s(C4290b c4290b, C8677w1 c8677w1, String str) {
        EnumC8665s1 enumC8665s1 = c4290b.f21543a;
        if (enumC8665s1 == EnumC8665s1.UNAUTHENTICATED && AbstractC6405j.m14274b(c4290b.f21544b, "TGS40004")) {
            String msg = str.concat(" rejected because LTT is invalid or expired");
            AbstractC6405j.m14278f(msg, "msg");
            throw new C8248g(800016, "Authentication renewal required: ".concat(msg), c8677w1);
        }
        if (enumC8665s1 == EnumC8665s1.INVALID_ARGUMENT) {
            throw new C8249h(800200, str + " rejected due to invalid request: " + c8677w1.f36480a, c8677w1);
        }
        if (enumC8665s1 != EnumC8665s1.RESOURCE_EXHAUSTED) {
            return;
        }
        throw new C8249h(str + " quota exhausted: " + c8677w1.f36480a, 0, c8677w1, 2);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Type inference failed for: r1v17, types: [byte[], java.io.Serializable, java.lang.Object] */
    /* JADX INFO: renamed from: b */
    public final Serializable m14997b(PublicMetadata publicMetadata, byte[] bArr, byte[] bArr2, AbstractC9529c abstractC9529c) throws Throwable {
        C6832z c6832z;
        byte[] bArrM21481b;
        C0138j0 c0138j0;
        byte[] originalMessage;
        if (abstractC9529c instanceof C6832z) {
            c6832z = (C6832z) abstractC9529c;
            int i11 = c6832z.f29759L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6832z.f29759L = i11 - Integer.MIN_VALUE;
            } else {
                c6832z = new C6832z(this, abstractC9529c);
            }
        } else {
            c6832z = new C6832z(this, abstractC9529c);
        }
        C6832z c6832z2 = c6832z;
        Object obj = c6832z2.f29762s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6832z2.f29759L;
        int i13 = 2;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            byte[] bArrArray = ByteBuffer.allocate(2).put((byte) 2).array();
            byte[] bArr3 = AbstractC12327bd.f46637f;
            AbstractC6405j.m14275c(bArr3);
            byte[][] bArr4 = {bArrArray, bArr3, bArr2, bArr, ByteBuffer.allocate(8).putDouble(1.0d).array()};
            int length = 0;
            for (int i14 = 0; i14 < 5; i14++) {
                length += bArr4[i14].length;
            }
            byte[] bArr5 = new byte[length];
            int length2 = 0;
            for (int i15 = 0; i15 < 5; i15++) {
                byte[] bArr6 = bArr4[i15];
                System.arraycopy(bArr6, 0, bArr5, length2, bArr6.length);
                length2 += bArr6.length;
            }
            C0138j0 c0138j1 = new C0138j0(5);
            CertificateContents certificateContents = C7889b.f32807a;
            C12077q c12077q = this.f29664d;
            C0695c c0695cM16622a = C7889b.m16622a(c12077q);
            EnumC7888a enumC7888a = EnumC7888a.f32804b;
            C0704j c0704jM16623b = C7889b.m16623b(c12077q, enumC7888a, false);
            String strM21511c = c12077q.m21511c();
            byte[] bArrM10276d = publicMetadata.m10276d();
            AbstractC4012c.m11453e("BlindTokenManager", "Blinding FPT Request");
            Continuation continuation = null;
            try {
                PublicKey publicKey = AbstractC12327bd.f46634c;
                AbstractC6405j.m14276d(publicKey, "null cannot be cast to non-null type java.security.interfaces.RSAPublicKey");
                C12059a c12059a = new C12059a(AbstractC12381ed.m21901c((RSAPublicKey) publicKey, bArrM10276d));
                bArrM21481b = c12059a.m21481b(bArr5);
                c0138j1.f387d = c12059a;
                AbstractC4012c.m11453e("BlindTokenManager", "Blinding Successful");
            } catch (Exception e2) {
                AbstractC6317a.m14177u("Blinding Failed: ", e2.getMessage(), "BlindTokenManager", null);
                bArrM21481b = null;
            }
            if (bArrM21481b == null) {
                AbstractC4012c.m11452d("TGSDataSource", "Failed to generate blind FPT request", null);
                throw new C8245d("Failed to generate blind FPT request", 800004, 0);
            }
            C0709o c0709oM16624c = C7889b.m16624c(c12077q, bArrM21481b, enumC7888a);
            C1710c c1710cM3541B = C1711d.m3541B();
            C3454h c3454hM10582h = AbstractC3458i.m10582h(0, bArrM21481b.length, bArrM21481b);
            c1710cM3541B.m10468c();
            C1711d.m3548y((C1711d) c1710cM3541B.f19181b, c3454hM10582h);
            byte[] bArr7 = AbstractC12327bd.f46637f;
            AbstractC6405j.m14275c(bArr7);
            String strM15670D = AbstractC7329l.m15670D(bArr7, "", new C12033a(i13), 30);
            c1710cM3541B.m10468c();
            C1711d.m3547x((C1711d) c1710cM3541B.f19181b, strM15670D);
            C0714t c0714tM2199y = C0715u.m2199y();
            c0714tM2199y.m2195i(publicMetadata.getTokenValidationPolicyId());
            c0714tM2199y.m2194g(publicMetadata.getExpiresAtSeconds());
            c0714tM2199y.m2193f(publicMetadata.getAppId());
            byte[] bArrM10433c = ((C0715u) c0714tM2199y.m10466a()).m10433c();
            C3454h c3454hM10582h2 = AbstractC3458i.m10582h(0, bArrM10433c.length, bArrM10433c);
            AbstractC6405j.m14277e(c3454hM10582h2, "copyFrom(...)");
            c1710cM3541B.m10468c();
            C1711d.m3549z((C1711d) c1710cM3541B.f19181b, c3454hM10582h2);
            c1710cM3541B.m10468c();
            C1711d.m3542s((C1711d) c1710cM3541B.f19181b, c0709oM16624c);
            c1710cM3541B.m10468c();
            C1711d.m3544u((C1711d) c1710cM3541B.f19181b, c0695cM16622a);
            c1710cM3541B.m10468c();
            C1711d.m3545v((C1711d) c1710cM3541B.f19181b, c0704jM16623b);
            c1710cM3541B.m10468c();
            C1711d.m3546w((C1711d) c1710cM3541B.f19181b, strM21511c);
            c1710cM3541B.m10468c();
            C1711d.m3543t((C1711d) c1710cM3541B.f19181b);
            C1711d c1711d = (C1711d) c1710cM3541B.m10466a();
            C12067g c12067g = C12067g.f45921a;
            List listM15779i = C12067g.f45932l;
            if (listM15779i.isEmpty()) {
                String str = C12067g.f45933m;
                if (str.length() <= 0) {
                    str = null;
                }
                listM15779i = str != null ? AbstractC7333p.m15779i(str) : C7339v.f30921a;
            }
            String str2 = C12067g.f45933m;
            C0656l c0656l = new C0656l(1, c12067g, C12067g.class, "updateFdsServerTarget", "updateFdsServerTarget(Ljava/lang/String;)V", 0, 13);
            C0559r c0559r = new C0559r(c1711d, continuation, 4);
            c6832z2.f29760e = bArr5;
            c6832z2.f29761f = c0138j1;
            c6832z2.f29759L = 1;
            ConcurrentHashMap concurrentHashMap = AbstractC6808j.f29637a;
            Object objM14990d = AbstractC6808j.m14990d(listM15779i, str2, c0656l, "FDS", C6806i.f29627a, c0559r, c6832z2);
            if (objM14990d == enumC9174a) {
                return enumC9174a;
            }
            obj = objM14990d;
            c0138j0 = c0138j1;
            originalMessage = bArr5;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0138j0 = c6832z2.f29761f;
            originalMessage = c6832z2.f29760e;
            AbstractC11267qe.m20542b(obj);
        }
        byte[] bArrM10584v = ((C1713f) obj).m3551s().m10584v();
        c0138j0.getClass();
        AbstractC6405j.m14278f(originalMessage, "originalMessage");
        AbstractC4012c.m11453e("BlindTokenManager", "Verifying FPT");
        C12059a c12059a2 = (C12059a) c0138j0.f387d;
        AbstractC6405j.m14275c(c12059a2);
        byte[] bArrM21482c = c12059a2.m21482c(bArrM10584v);
        C12059a c12059a3 = (C12059a) c0138j0.f387d;
        AbstractC6405j.m14275c(c12059a3);
        boolean zM21480a = c12059a3.m21480a(bArrM21482c, originalMessage);
        AbstractC4012c.m11453e("BlindTokenManager", "Verify FPT " + zM21480a);
        if (!zM21480a) {
            throw new C8243b("Failed to unblind Fpt signature", 0, 6);
        }
        byte[][] bArr8 = {originalMessage, bArrM21482c};
        int length3 = 0;
        for (int i16 = 0; i16 < 2; i16++) {
            length3 += bArr8[i16].length;
        }
        ?? r1 = new byte[length3];
        int length4 = 0;
        for (int i17 = 0; i17 < 2; i17++) {
            byte[] bArr9 = bArr8[i17];
            System.arraycopy(bArr9, 0, r1, length4, bArr9.length);
            length4 += bArr9.length;
        }
        return r1;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01f0 A[Catch: all -> 0x01f8, TRY_LEAVE, TryCatch #3 {all -> 0x01f8, blocks: (B:119:0x023e, B:121:0x0242, B:125:0x024f, B:127:0x0263, B:130:0x0288, B:132:0x029b, B:134:0x02a6, B:135:0x02b7, B:145:0x02df, B:146:0x02e6, B:99:0x01eb, B:101:0x01f0, B:106:0x01fb, B:108:0x0201, B:111:0x0209, B:113:0x020f, B:116:0x021f, B:115:0x0216), top: B:155:0x01eb }] */
    /* JADX WARN: Code duplicated, block: B:106:0x01fb A[Catch: all -> 0x01f8, TRY_ENTER, TryCatch #3 {all -> 0x01f8, blocks: (B:119:0x023e, B:121:0x0242, B:125:0x024f, B:127:0x0263, B:130:0x0288, B:132:0x029b, B:134:0x02a6, B:135:0x02b7, B:145:0x02df, B:146:0x02e6, B:99:0x01eb, B:101:0x01f0, B:106:0x01fb, B:108:0x0201, B:111:0x0209, B:113:0x020f, B:116:0x021f, B:115:0x0216), top: B:155:0x01eb }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0201 A[Catch: all -> 0x01f8, TRY_LEAVE, TryCatch #3 {all -> 0x01f8, blocks: (B:119:0x023e, B:121:0x0242, B:125:0x024f, B:127:0x0263, B:130:0x0288, B:132:0x029b, B:134:0x02a6, B:135:0x02b7, B:145:0x02df, B:146:0x02e6, B:99:0x01eb, B:101:0x01f0, B:106:0x01fb, B:108:0x0201, B:111:0x0209, B:113:0x020f, B:116:0x021f, B:115:0x0216), top: B:155:0x01eb }] */
    /* JADX WARN: Code duplicated, block: B:111:0x0209 A[Catch: all -> 0x01f8, TRY_ENTER, TryCatch #3 {all -> 0x01f8, blocks: (B:119:0x023e, B:121:0x0242, B:125:0x024f, B:127:0x0263, B:130:0x0288, B:132:0x029b, B:134:0x02a6, B:135:0x02b7, B:145:0x02df, B:146:0x02e6, B:99:0x01eb, B:101:0x01f0, B:106:0x01fb, B:108:0x0201, B:111:0x0209, B:113:0x020f, B:116:0x021f, B:115:0x0216), top: B:155:0x01eb }] */
    /* JADX WARN: Code duplicated, block: B:113:0x020f A[Catch: all -> 0x01f8, TryCatch #3 {all -> 0x01f8, blocks: (B:119:0x023e, B:121:0x0242, B:125:0x024f, B:127:0x0263, B:130:0x0288, B:132:0x029b, B:134:0x02a6, B:135:0x02b7, B:145:0x02df, B:146:0x02e6, B:99:0x01eb, B:101:0x01f0, B:106:0x01fb, B:108:0x0201, B:111:0x0209, B:113:0x020f, B:116:0x021f, B:115:0x0216), top: B:155:0x01eb }] */
    /* JADX WARN: Code duplicated, block: B:115:0x0216 A[Catch: all -> 0x01f8, TryCatch #3 {all -> 0x01f8, blocks: (B:119:0x023e, B:121:0x0242, B:125:0x024f, B:127:0x0263, B:130:0x0288, B:132:0x029b, B:134:0x02a6, B:135:0x02b7, B:145:0x02df, B:146:0x02e6, B:99:0x01eb, B:101:0x01f0, B:106:0x01fb, B:108:0x0201, B:111:0x0209, B:113:0x020f, B:116:0x021f, B:115:0x0216), top: B:155:0x01eb }] */
    /* JADX WARN: Code duplicated, block: B:118:0x023c  */
    /* JADX WARN: Code duplicated, block: B:121:0x0242 A[Catch: all -> 0x01f8, TryCatch #3 {all -> 0x01f8, blocks: (B:119:0x023e, B:121:0x0242, B:125:0x024f, B:127:0x0263, B:130:0x0288, B:132:0x029b, B:134:0x02a6, B:135:0x02b7, B:145:0x02df, B:146:0x02e6, B:99:0x01eb, B:101:0x01f0, B:106:0x01fb, B:108:0x0201, B:111:0x0209, B:113:0x020f, B:116:0x021f, B:115:0x0216), top: B:155:0x01eb }] */
    /* JADX WARN: Code duplicated, block: B:122:0x0249  */
    /* JADX WARN: Code duplicated, block: B:125:0x024f A[Catch: all -> 0x01f8, TryCatch #3 {all -> 0x01f8, blocks: (B:119:0x023e, B:121:0x0242, B:125:0x024f, B:127:0x0263, B:130:0x0288, B:132:0x029b, B:134:0x02a6, B:135:0x02b7, B:145:0x02df, B:146:0x02e6, B:99:0x01eb, B:101:0x01f0, B:106:0x01fb, B:108:0x0201, B:111:0x0209, B:113:0x020f, B:116:0x021f, B:115:0x0216), top: B:155:0x01eb }] */
    /* JADX WARN: Code duplicated, block: B:127:0x0263 A[Catch: all -> 0x01f8, TRY_LEAVE, TryCatch #3 {all -> 0x01f8, blocks: (B:119:0x023e, B:121:0x0242, B:125:0x024f, B:127:0x0263, B:130:0x0288, B:132:0x029b, B:134:0x02a6, B:135:0x02b7, B:145:0x02df, B:146:0x02e6, B:99:0x01eb, B:101:0x01f0, B:106:0x01fb, B:108:0x0201, B:111:0x0209, B:113:0x020f, B:116:0x021f, B:115:0x0216), top: B:155:0x01eb }] */
    /* JADX WARN: Code duplicated, block: B:132:0x029b A[Catch: all -> 0x01f8, TryCatch #3 {all -> 0x01f8, blocks: (B:119:0x023e, B:121:0x0242, B:125:0x024f, B:127:0x0263, B:130:0x0288, B:132:0x029b, B:134:0x02a6, B:135:0x02b7, B:145:0x02df, B:146:0x02e6, B:99:0x01eb, B:101:0x01f0, B:106:0x01fb, B:108:0x0201, B:111:0x0209, B:113:0x020f, B:116:0x021f, B:115:0x0216), top: B:155:0x01eb }] */
    /* JADX WARN: Code duplicated, block: B:134:0x02a6 A[Catch: all -> 0x01f8, LOOP:0: B:133:0x02a4->B:134:0x02a6, LOOP_END, TryCatch #3 {all -> 0x01f8, blocks: (B:119:0x023e, B:121:0x0242, B:125:0x024f, B:127:0x0263, B:130:0x0288, B:132:0x029b, B:134:0x02a6, B:135:0x02b7, B:145:0x02df, B:146:0x02e6, B:99:0x01eb, B:101:0x01f0, B:106:0x01fb, B:108:0x0201, B:111:0x0209, B:113:0x020f, B:116:0x021f, B:115:0x0216), top: B:155:0x01eb }] */
    /* JADX WARN: Code duplicated, block: B:138:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:141:0x02d3 A[Catch: all -> 0x003c, TryCatch #5 {all -> 0x003c, blocks: (B:13:0x0037, B:139:0x02cb, B:141:0x02d3, B:142:0x02d6, B:60:0x0124, B:56:0x0108, B:48:0x00d3, B:50:0x00df, B:53:0x00ea), top: B:158:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:142:0x02d6 A[Catch: all -> 0x003c, TRY_LEAVE, TryCatch #5 {all -> 0x003c, blocks: (B:13:0x0037, B:139:0x02cb, B:141:0x02d3, B:142:0x02d6, B:60:0x0124, B:56:0x0108, B:48:0x00d3, B:50:0x00df, B:53:0x00ea), top: B:158:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:145:0x02df A[Catch: all -> 0x01f8, TRY_ENTER, TryCatch #3 {all -> 0x01f8, blocks: (B:119:0x023e, B:121:0x0242, B:125:0x024f, B:127:0x0263, B:130:0x0288, B:132:0x029b, B:134:0x02a6, B:135:0x02b7, B:145:0x02df, B:146:0x02e6, B:99:0x01eb, B:101:0x01f0, B:106:0x01fb, B:108:0x0201, B:111:0x0209, B:113:0x020f, B:116:0x021f, B:115:0x0216), top: B:155:0x01eb }] */
    /* JADX WARN: Code duplicated, block: B:20:0x005a A[PHI: r0 r1 r5 r8 r10 r11 r13 r16 r19
      0x005a: PHI (r0v45 java.lang.Object) = (r0v40 java.lang.Object), (r0v1 java.lang.Object) binds: [B:117:0x023a, B:19:0x0056] A[DONT_GENERATE, DONT_INLINE]
      0x005a: PHI (r1v30 com.sec.spac.core.domain.model.PublicMetadata) = (r1v25 com.sec.spac.core.domain.model.PublicMetadata), (r1v37 com.sec.spac.core.domain.model.PublicMetadata) binds: [B:117:0x023a, B:19:0x0056] A[DONT_GENERATE, DONT_INLINE]
      0x005a: PHI (r5v19 com.sec.spac.core.data.local.db.model.LTTModel) = (r5v17 com.sec.spac.core.data.local.db.model.LTTModel), (r5v22 com.sec.spac.core.data.local.db.model.LTTModel) binds: [B:117:0x023a, B:19:0x0056] A[DONT_GENERATE, DONT_INLINE]
      0x005a: PHI (r8v8 lp.m0) = (r8v6 lp.m0), (r8v9 lp.m0) binds: [B:117:0x023a, B:19:0x0056] A[DONT_GENERATE, DONT_INLINE]
      0x005a: PHI (r10v16 kotlin.jvm.functions.Function0) = (r10v13 kotlin.jvm.functions.Function0), (r10v17 kotlin.jvm.functions.Function0) binds: [B:117:0x023a, B:19:0x0056] A[DONT_GENERATE, DONT_INLINE]
      0x005a: PHI (r11v11 long) = (r11v9 long), (r11v15 long) binds: [B:117:0x023a, B:19:0x0056] A[DONT_GENERATE, DONT_INLINE]
      0x005a: PHI (r13v2 long) = (r13v1 long), (r13v4 long) binds: [B:117:0x023a, B:19:0x0056] A[DONT_GENERATE, DONT_INLINE]
      0x005a: PHI (r16v9 long) = (r16v7 long), (r16v10 long) binds: [B:117:0x023a, B:19:0x0056] A[DONT_GENERATE, DONT_INLINE]
      0x005a: PHI (r19v8 long) = (r19v6 long), (r19v9 long) binds: [B:117:0x023a, B:19:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x011d  */
    /* JADX WARN: Code duplicated, block: B:59:0x011f  */
    /* JADX WARN: Code duplicated, block: B:63:0x013d  */
    /* JADX WARN: Code duplicated, block: B:66:0x0149 A[Catch: all -> 0x0154, TryCatch #0 {all -> 0x0154, blocks: (B:64:0x0145, B:66:0x0149, B:68:0x014f, B:75:0x0160, B:77:0x016d, B:80:0x0178, B:83:0x0187, B:91:0x01bd, B:95:0x01cc, B:86:0x01a7, B:82:0x017e), top: B:150:0x0145 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0158  */
    /* JADX WARN: Code duplicated, block: B:73:0x015c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:94:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:98:0x01e6  */
    /* JADX WARN: Instruction removed from duplicated block: B:127:0x0263, please report this as an issue */
    /* JADX INFO: renamed from: d */
    public final Enum m14998d(Function0 function0, AbstractC9529c abstractC9529c) {
        C6818o c6818o;
        long j11;
        long epochSecond;
        Function0 function1;
        TokenValidationPolicyModel tokenValidationPolicyModel;
        Object objM10192b;
        TokenValidationPolicyModel tokenValidationPolicyModel2;
        TokenValidationPolicyModel tokenValidationPolicyModel3;
        Object objM285u;
        TokenValidationPolicyModel tokenValidationPolicyModel4;
        C6815m0 c6815m0;
        long j12;
        C6815m0 c6815m1;
        FPTModel fPTModel;
        long jLongValue;
        long j13;
        Function0 function2;
        long j14;
        RenewalWindow renewalWindow;
        Long ttlInSeconds;
        C6815m0 c6815m2;
        long j15;
        LTTModel lTTModel;
        PublicMetadata publicMetadata;
        Long ttlInSeconds2;
        long jM10764w;
        long j16;
        long j17;
        long j18;
        TokenValidationPolicyModel tokenValidationPolicyModel5;
        long validitySeconds;
        String hex;
        int length;
        byte[] bArr;
        int i11;
        C6815m0 c6815m3;
        Long l11;
        long j19;
        CredentialRefreshResult credentialRefreshResult;
        C6815m0 c6815m4 = this;
        if (abstractC9529c instanceof C6818o) {
            c6818o = (C6818o) abstractC9529c;
            int i12 = c6818o.f29684Z;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c6818o.f29684Z = i12 - Integer.MIN_VALUE;
            } else {
                c6818o = new C6818o(c6815m4, abstractC9529c);
            }
        } else {
            c6818o = new C6818o(c6815m4, abstractC9529c);
        }
        Object objM10192b2 = c6818o.f29682X;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        boolean z9 = true;
        try {
            switch (c6818o.f29684Z) {
                case 0:
                    j11 = 0;
                    AbstractC11267qe.m20542b(objM10192b2);
                    AtomicBoolean atomicBoolean = c6815m4.f29668h;
                    if (!atomicBoolean.compareAndSet(false, true)) {
                        AbstractC4012c.m11453e("TGSDataSource", "FPT refresh already in progress, skipping");
                        return CredentialRefreshResult.SKIPPED_IN_PROGRESS;
                    }
                    if (!((Boolean) function0.invoke()).booleanValue()) {
                        AbstractC4012c.m11453e("TGSDataSource", "FPT refresh aborted: session no longer valid");
                        CredentialRefreshResult credentialRefreshResult2 = CredentialRefreshResult.FAILED;
                        atomicBoolean.set(false);
                        return credentialRefreshResult2;
                    }
                    epochSecond = Instant.now().getEpochSecond();
                    C3397t0 c3397t0 = c6815m4.f29661a;
                    c6818o.f29685e = c6815m4;
                    function1 = function0;
                    c6818o.f29686f = function1;
                    c6818o.f29679L = epochSecond;
                    c6818o.f29684Z = 1;
                    objM10192b2 = c3397t0.m10192b(ProactiveRenewalPolicy.TOKEN_OTT, c6818o);
                    if (objM10192b2 != enumC9174a) {
                        tokenValidationPolicyModel = (TokenValidationPolicyModel) objM10192b2;
                        C3397t0 c3397t1 = c6815m4.f29661a;
                        c6818o.f29685e = c6815m4;
                        c6818o.f29686f = function1;
                        c6818o.f29687s = tokenValidationPolicyModel;
                        c6818o.f29679L = epochSecond;
                        c6818o.f29684Z = 2;
                        objM10192b = c3397t1.m10192b(ProactiveRenewalPolicy.TOKEN_FPT, c6818o);
                        if (objM10192b == enumC9174a) {
                            tokenValidationPolicyModel2 = tokenValidationPolicyModel;
                            objM10192b2 = objM10192b;
                            tokenValidationPolicyModel3 = (TokenValidationPolicyModel) objM10192b2;
                            C0080h c0080h = c6815m4.f29663c;
                            c6818o.f29685e = c6815m4;
                            c6818o.f29686f = function1;
                            c6818o.f29687s = tokenValidationPolicyModel2;
                            c6818o.f29678H = tokenValidationPolicyModel3;
                            c6818o.f29679L = epochSecond;
                            c6818o.f29684Z = 3;
                            objM285u = c0080h.m285u(c6818o);
                            if (objM285u != enumC9174a) {
                                C6815m0 c6815m5 = c6815m4;
                                tokenValidationPolicyModel4 = tokenValidationPolicyModel3;
                                objM10192b2 = objM285u;
                                c6815m0 = c6815m5;
                                j12 = epochSecond;
                                try {
                                    fPTModel = (FPTModel) objM10192b2;
                                    if (fPTModel != null || (ttlInSeconds = fPTModel.getTtlInSeconds()) == null) {
                                        jLongValue = j11;
                                    } else {
                                        jLongValue = ttlInSeconds.longValue();
                                    }
                                    if (tokenValidationPolicyModel2 != null || jLongValue <= j11) {
                                        j13 = j12;
                                    } else {
                                        ProactiveRenewalPolicy proactiveRenewalPolicy = ProactiveRenewalPolicy.INSTANCE;
                                        Long l12 = new Long(jLongValue);
                                        long validitySeconds2 = tokenValidationPolicyModel2.getValiditySeconds();
                                        long validitySeconds3 = tokenValidationPolicyModel4 != null ? tokenValidationPolicyModel4.getValiditySeconds() : j11;
                                        if (tokenValidationPolicyModel4 == null || (renewalWindow = tokenValidationPolicyModel4.getRenewalWindow()) == null) {
                                            RenewalWindow.INSTANCE.getClass();
                                            renewalWindow = RenewalWindow.DISABLED;
                                        }
                                        String jitterSeed = c6815m0.m15013w();
                                        proactiveRenewalPolicy.getClass();
                                        AbstractC6405j.m14278f(renewalWindow, "renewalWindow");
                                        AbstractC6405j.m14278f(jitterSeed, "jitterSeed");
                                        if (l12.longValue() - j12 <= j11) {
                                            j13 = j12;
                                        } else {
                                            long jM10262a = ProactiveRenewalPolicy.m10262a(l12.longValue(), validitySeconds2, j12, validitySeconds3, renewalWindow, jitterSeed, ProactiveRenewalPolicy.TOKEN_FPT);
                                            j13 = j12;
                                            if (j13 < jM10262a) {
                                                z9 = false;
                                            }
                                        }
                                        if (!z9) {
                                            AbstractC4012c.m11453e("TGSDataSource", "FPT not yet at proactive renewal deadline, skipping refresh");
                                            CredentialRefreshResult credentialRefreshResult3 = CredentialRefreshResult.SKIPPED_NOT_DUE;
                                            c6815m0.f29668h.set(false);
                                            return credentialRefreshResult3;
                                        }
                                    }
                                    C4206c c4206c = c6815m0.f29662b;
                                    c6818o.f29685e = c6815m0;
                                    c6818o.f29686f = function1;
                                    c6818o.f29687s = null;
                                    c6818o.f29678H = null;
                                    c6818o.f29679L = j13;
                                    c6818o.f29680M = jLongValue;
                                    c6818o.f29684Z = 4;
                                    objM10192b2 = c4206c.m11601G(c6818o);
                                    if (objM10192b2 != enumC9174a) {
                                        function2 = function1;
                                        c6815m1 = c6815m0;
                                        j14 = j13;
                                        j15 = jLongValue;
                                        try {
                                            lTTModel = (LTTModel) objM10192b2;
                                            if (lTTModel == null) {
                                                CredentialRefreshResult credentialRefreshResult4 = CredentialRefreshResult.FAILED;
                                                c6815m1.f29668h.set(false);
                                                return credentialRefreshResult4;
                                            }
                                            publicMetadata = lTTModel.getPublicMetadata();
                                            if (publicMetadata == null) {
                                                CredentialRefreshResult credentialRefreshResult5 = CredentialRefreshResult.FAILED;
                                                c6815m1.f29668h.set(false);
                                                return credentialRefreshResult5;
                                            }
                                            ttlInSeconds2 = lTTModel.getTtlInSeconds();
                                            if (ttlInSeconds2 != null) {
                                                jM10764w = ttlInSeconds2.longValue();
                                            } else {
                                                jM10764w = publicMetadata.getExpiresAtSeconds().m10764w();
                                            }
                                            long j21 = jM10764w;
                                            C3397t0 c3397t2 = c6815m1.f29661a;
                                            c6818o.f29685e = c6815m1;
                                            c6818o.f29686f = function2;
                                            c6818o.f29687s = lTTModel;
                                            c6818o.f29678H = publicMetadata;
                                            c6818o.f29679L = j14;
                                            c6818o.f29680M = j15;
                                            j16 = j15;
                                            j17 = j21;
                                            c6818o.f29681Q = j17;
                                            c6818o.f29684Z = 5;
                                            objM10192b2 = c3397t2.m10192b(ProactiveRenewalPolicy.TOKEN_FPT, c6818o);
                                            if (objM10192b2 != enumC9174a) {
                                                j18 = j14;
                                                tokenValidationPolicyModel5 = (TokenValidationPolicyModel) objM10192b2;
                                                if (tokenValidationPolicyModel5 != null) {
                                                    validitySeconds = tokenValidationPolicyModel5.getValiditySeconds();
                                                } else {
                                                    validitySeconds = j11;
                                                }
                                                if (j16 > j11) {
                                                    ProactiveRenewalPolicy proactiveRenewalPolicy2 = ProactiveRenewalPolicy.INSTANCE;
                                                    l11 = new Long(j17);
                                                    proactiveRenewalPolicy2.getClass();
                                                    j19 = j16;
                                                    if (!ProactiveRenewalPolicy.m10266e(j16, l11, validitySeconds, j18)) {
                                                        AbstractC4012c.m11453e("TGSDataSource", "FPT local TTL bound by LTT (local=" + j19 + ", ltt=" + j17 + "); skipping proactive FPT refresh");
                                                        CredentialRefreshResult credentialRefreshResult6 = CredentialRefreshResult.SKIPPED_BOUND_BY_LTT;
                                                        c6815m1.f29668h.set(false);
                                                        return credentialRefreshResult6;
                                                    }
                                                }
                                                hex = lTTModel.getLtt();
                                                AbstractC6405j.m14278f(hex, "hex");
                                                if (hex.length() % 2 == 0) {
                                                    throw new IllegalStateException("Must have an even length");
                                                }
                                                length = hex.length() / 2;
                                                bArr = new byte[length];
                                                i11 = 0;
                                                while (i11 < length) {
                                                    int i13 = i11 + 1;
                                                    bArr[i11] = (byte) Integer.parseInt(hex, i11 * 2, i13 * 2, 16);
                                                    i11 = i13;
                                                }
                                                c6818o.f29685e = c6815m1;
                                                c6818o.f29686f = null;
                                                c6818o.f29687s = null;
                                                c6818o.f29678H = null;
                                                c6818o.f29684Z = 6;
                                                objM10192b2 = c6815m1.m15015y(bArr, publicMetadata, function2, c6818o);
                                                if (objM10192b2 != enumC9174a) {
                                                    c6815m3 = c6815m1;
                                                    if (((Boolean) objM10192b2).booleanValue()) {
                                                        credentialRefreshResult = CredentialRefreshResult.REFRESHED;
                                                    } else {
                                                        credentialRefreshResult = CredentialRefreshResult.FAILED;
                                                    }
                                                    c6815m3.f29668h.set(false);
                                                    return credentialRefreshResult;
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            c6815m4 = c6815m1;
                                            c6815m4.f29668h.set(false);
                                            throw th;
                                        }
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    c6815m1 = c6815m0;
                                    c6815m4 = c6815m1;
                                    c6815m4.f29668h.set(false);
                                    throw th;
                                }
                            }
                        }
                    }
                    return enumC9174a;
                case 1:
                    j11 = 0;
                    epochSecond = c6818o.f29679L;
                    Function0 function3 = c6818o.f29686f;
                    C6815m0 c6815m6 = c6818o.f29685e;
                    try {
                        AbstractC11267qe.m20542b(objM10192b2);
                        function1 = function3;
                        c6815m4 = c6815m6;
                        tokenValidationPolicyModel = (TokenValidationPolicyModel) objM10192b2;
                        C3397t0 c3397t3 = c6815m4.f29661a;
                        c6818o.f29685e = c6815m4;
                        c6818o.f29686f = function1;
                        c6818o.f29687s = tokenValidationPolicyModel;
                        c6818o.f29679L = epochSecond;
                        c6818o.f29684Z = 2;
                        objM10192b = c3397t3.m10192b(ProactiveRenewalPolicy.TOKEN_FPT, c6818o);
                        if (objM10192b == enumC9174a) {
                            tokenValidationPolicyModel2 = tokenValidationPolicyModel;
                            objM10192b2 = objM10192b;
                            tokenValidationPolicyModel3 = (TokenValidationPolicyModel) objM10192b2;
                            C0080h c0080h2 = c6815m4.f29663c;
                            c6818o.f29685e = c6815m4;
                            c6818o.f29686f = function1;
                            c6818o.f29687s = tokenValidationPolicyModel2;
                            c6818o.f29678H = tokenValidationPolicyModel3;
                            c6818o.f29679L = epochSecond;
                            c6818o.f29684Z = 3;
                            objM285u = c0080h2.m285u(c6818o);
                            if (objM285u != enumC9174a) {
                                C6815m0 c6815m7 = c6815m4;
                                tokenValidationPolicyModel4 = tokenValidationPolicyModel3;
                                objM10192b2 = objM285u;
                                c6815m0 = c6815m7;
                                j12 = epochSecond;
                                fPTModel = (FPTModel) objM10192b2;
                                if (fPTModel != null) {
                                    jLongValue = j11;
                                } else {
                                    jLongValue = j11;
                                }
                                if (tokenValidationPolicyModel2 != null) {
                                    j13 = j12;
                                } else {
                                    j13 = j12;
                                }
                                C4206c c4206c2 = c6815m0.f29662b;
                                c6818o.f29685e = c6815m0;
                                c6818o.f29686f = function1;
                                c6818o.f29687s = null;
                                c6818o.f29678H = null;
                                c6818o.f29679L = j13;
                                c6818o.f29680M = jLongValue;
                                c6818o.f29684Z = 4;
                                objM10192b2 = c4206c2.m11601G(c6818o);
                                if (objM10192b2 != enumC9174a) {
                                    function2 = function1;
                                    c6815m1 = c6815m0;
                                    j14 = j13;
                                    j15 = jLongValue;
                                    lTTModel = (LTTModel) objM10192b2;
                                    if (lTTModel == null) {
                                        CredentialRefreshResult credentialRefreshResult7 = CredentialRefreshResult.FAILED;
                                        c6815m1.f29668h.set(false);
                                        return credentialRefreshResult7;
                                    }
                                    publicMetadata = lTTModel.getPublicMetadata();
                                    if (publicMetadata == null) {
                                        CredentialRefreshResult credentialRefreshResult8 = CredentialRefreshResult.FAILED;
                                        c6815m1.f29668h.set(false);
                                        return credentialRefreshResult8;
                                    }
                                    ttlInSeconds2 = lTTModel.getTtlInSeconds();
                                    if (ttlInSeconds2 != null) {
                                        jM10764w = ttlInSeconds2.longValue();
                                    } else {
                                        jM10764w = publicMetadata.getExpiresAtSeconds().m10764w();
                                    }
                                    long j22 = jM10764w;
                                    C3397t0 c3397t4 = c6815m1.f29661a;
                                    c6818o.f29685e = c6815m1;
                                    c6818o.f29686f = function2;
                                    c6818o.f29687s = lTTModel;
                                    c6818o.f29678H = publicMetadata;
                                    c6818o.f29679L = j14;
                                    c6818o.f29680M = j15;
                                    j16 = j15;
                                    j17 = j22;
                                    c6818o.f29681Q = j17;
                                    c6818o.f29684Z = 5;
                                    objM10192b2 = c3397t4.m10192b(ProactiveRenewalPolicy.TOKEN_FPT, c6818o);
                                    if (objM10192b2 != enumC9174a) {
                                        j18 = j14;
                                        tokenValidationPolicyModel5 = (TokenValidationPolicyModel) objM10192b2;
                                        if (tokenValidationPolicyModel5 != null) {
                                            validitySeconds = tokenValidationPolicyModel5.getValiditySeconds();
                                        } else {
                                            validitySeconds = j11;
                                        }
                                        if (j16 > j11) {
                                            ProactiveRenewalPolicy proactiveRenewalPolicy3 = ProactiveRenewalPolicy.INSTANCE;
                                            l11 = new Long(j17);
                                            proactiveRenewalPolicy3.getClass();
                                            j19 = j16;
                                            if (!ProactiveRenewalPolicy.m10266e(j16, l11, validitySeconds, j18)) {
                                                AbstractC4012c.m11453e("TGSDataSource", "FPT local TTL bound by LTT (local=" + j19 + ", ltt=" + j17 + "); skipping proactive FPT refresh");
                                                CredentialRefreshResult credentialRefreshResult9 = CredentialRefreshResult.SKIPPED_BOUND_BY_LTT;
                                                c6815m1.f29668h.set(false);
                                                return credentialRefreshResult9;
                                            }
                                        }
                                        hex = lTTModel.getLtt();
                                        AbstractC6405j.m14278f(hex, "hex");
                                        if (hex.length() % 2 == 0) {
                                            throw new IllegalStateException("Must have an even length");
                                        }
                                        length = hex.length() / 2;
                                        bArr = new byte[length];
                                        i11 = 0;
                                        while (i11 < length) {
                                            int i14 = i11 + 1;
                                            bArr[i11] = (byte) Integer.parseInt(hex, i11 * 2, i14 * 2, 16);
                                            i11 = i14;
                                        }
                                        c6818o.f29685e = c6815m1;
                                        c6818o.f29686f = null;
                                        c6818o.f29687s = null;
                                        c6818o.f29678H = null;
                                        c6818o.f29684Z = 6;
                                        objM10192b2 = c6815m1.m15015y(bArr, publicMetadata, function2, c6818o);
                                        if (objM10192b2 != enumC9174a) {
                                            c6815m3 = c6815m1;
                                            if (((Boolean) objM10192b2).booleanValue()) {
                                                credentialRefreshResult = CredentialRefreshResult.REFRESHED;
                                            } else {
                                                credentialRefreshResult = CredentialRefreshResult.FAILED;
                                            }
                                            c6815m3.f29668h.set(false);
                                            return credentialRefreshResult;
                                        }
                                    }
                                }
                            }
                        }
                        return enumC9174a;
                    } catch (Throwable th4) {
                        th = th4;
                        c6815m4 = c6815m6;
                        c6815m4.f29668h.set(false);
                        throw th;
                    }
                case 2:
                    j11 = 0;
                    epochSecond = c6818o.f29679L;
                    TokenValidationPolicyModel tokenValidationPolicyModel6 = (TokenValidationPolicyModel) c6818o.f29687s;
                    Function0 function4 = c6818o.f29686f;
                    C6815m0 c6815m8 = c6818o.f29685e;
                    try {
                        AbstractC11267qe.m20542b(objM10192b2);
                        tokenValidationPolicyModel2 = tokenValidationPolicyModel6;
                        c6815m4 = c6815m8;
                        function1 = function4;
                        tokenValidationPolicyModel3 = (TokenValidationPolicyModel) objM10192b2;
                        C0080h c0080h3 = c6815m4.f29663c;
                        c6818o.f29685e = c6815m4;
                        c6818o.f29686f = function1;
                        c6818o.f29687s = tokenValidationPolicyModel2;
                        c6818o.f29678H = tokenValidationPolicyModel3;
                        c6818o.f29679L = epochSecond;
                        c6818o.f29684Z = 3;
                        objM285u = c0080h3.m285u(c6818o);
                        if (objM285u != enumC9174a) {
                            C6815m0 c6815m9 = c6815m4;
                            tokenValidationPolicyModel4 = tokenValidationPolicyModel3;
                            objM10192b2 = objM285u;
                            c6815m0 = c6815m9;
                            j12 = epochSecond;
                            fPTModel = (FPTModel) objM10192b2;
                            if (fPTModel != null) {
                                jLongValue = j11;
                            } else {
                                jLongValue = j11;
                            }
                            if (tokenValidationPolicyModel2 != null) {
                                j13 = j12;
                            } else {
                                j13 = j12;
                            }
                            C4206c c4206c3 = c6815m0.f29662b;
                            c6818o.f29685e = c6815m0;
                            c6818o.f29686f = function1;
                            c6818o.f29687s = null;
                            c6818o.f29678H = null;
                            c6818o.f29679L = j13;
                            c6818o.f29680M = jLongValue;
                            c6818o.f29684Z = 4;
                            objM10192b2 = c4206c3.m11601G(c6818o);
                            if (objM10192b2 != enumC9174a) {
                                function2 = function1;
                                c6815m1 = c6815m0;
                                j14 = j13;
                                j15 = jLongValue;
                                lTTModel = (LTTModel) objM10192b2;
                                if (lTTModel == null) {
                                    CredentialRefreshResult credentialRefreshResult10 = CredentialRefreshResult.FAILED;
                                    c6815m1.f29668h.set(false);
                                    return credentialRefreshResult10;
                                }
                                publicMetadata = lTTModel.getPublicMetadata();
                                if (publicMetadata == null) {
                                    CredentialRefreshResult credentialRefreshResult11 = CredentialRefreshResult.FAILED;
                                    c6815m1.f29668h.set(false);
                                    return credentialRefreshResult11;
                                }
                                ttlInSeconds2 = lTTModel.getTtlInSeconds();
                                if (ttlInSeconds2 != null) {
                                    jM10764w = ttlInSeconds2.longValue();
                                } else {
                                    jM10764w = publicMetadata.getExpiresAtSeconds().m10764w();
                                }
                                long j23 = jM10764w;
                                C3397t0 c3397t5 = c6815m1.f29661a;
                                c6818o.f29685e = c6815m1;
                                c6818o.f29686f = function2;
                                c6818o.f29687s = lTTModel;
                                c6818o.f29678H = publicMetadata;
                                c6818o.f29679L = j14;
                                c6818o.f29680M = j15;
                                j16 = j15;
                                j17 = j23;
                                c6818o.f29681Q = j17;
                                c6818o.f29684Z = 5;
                                objM10192b2 = c3397t5.m10192b(ProactiveRenewalPolicy.TOKEN_FPT, c6818o);
                                if (objM10192b2 != enumC9174a) {
                                    j18 = j14;
                                    tokenValidationPolicyModel5 = (TokenValidationPolicyModel) objM10192b2;
                                    if (tokenValidationPolicyModel5 != null) {
                                        validitySeconds = tokenValidationPolicyModel5.getValiditySeconds();
                                    } else {
                                        validitySeconds = j11;
                                    }
                                    if (j16 > j11) {
                                        ProactiveRenewalPolicy proactiveRenewalPolicy4 = ProactiveRenewalPolicy.INSTANCE;
                                        l11 = new Long(j17);
                                        proactiveRenewalPolicy4.getClass();
                                        j19 = j16;
                                        if (!ProactiveRenewalPolicy.m10266e(j16, l11, validitySeconds, j18)) {
                                            AbstractC4012c.m11453e("TGSDataSource", "FPT local TTL bound by LTT (local=" + j19 + ", ltt=" + j17 + "); skipping proactive FPT refresh");
                                            CredentialRefreshResult credentialRefreshResult12 = CredentialRefreshResult.SKIPPED_BOUND_BY_LTT;
                                            c6815m1.f29668h.set(false);
                                            return credentialRefreshResult12;
                                        }
                                    }
                                    hex = lTTModel.getLtt();
                                    AbstractC6405j.m14278f(hex, "hex");
                                    if (hex.length() % 2 == 0) {
                                        throw new IllegalStateException("Must have an even length");
                                    }
                                    length = hex.length() / 2;
                                    bArr = new byte[length];
                                    i11 = 0;
                                    while (i11 < length) {
                                        int i15 = i11 + 1;
                                        bArr[i11] = (byte) Integer.parseInt(hex, i11 * 2, i15 * 2, 16);
                                        i11 = i15;
                                    }
                                    c6818o.f29685e = c6815m1;
                                    c6818o.f29686f = null;
                                    c6818o.f29687s = null;
                                    c6818o.f29678H = null;
                                    c6818o.f29684Z = 6;
                                    objM10192b2 = c6815m1.m15015y(bArr, publicMetadata, function2, c6818o);
                                    if (objM10192b2 != enumC9174a) {
                                        c6815m3 = c6815m1;
                                        if (((Boolean) objM10192b2).booleanValue()) {
                                            credentialRefreshResult = CredentialRefreshResult.REFRESHED;
                                        } else {
                                            credentialRefreshResult = CredentialRefreshResult.FAILED;
                                        }
                                        c6815m3.f29668h.set(false);
                                        return credentialRefreshResult;
                                    }
                                }
                            }
                        }
                        return enumC9174a;
                    } catch (Throwable th5) {
                        th = th5;
                        c6815m4 = c6815m8;
                        c6815m4.f29668h.set(false);
                        throw th;
                    }
                case 3:
                    j11 = 0;
                    epochSecond = c6818o.f29679L;
                    tokenValidationPolicyModel4 = (TokenValidationPolicyModel) c6818o.f29678H;
                    tokenValidationPolicyModel2 = (TokenValidationPolicyModel) c6818o.f29687s;
                    function1 = c6818o.f29686f;
                    c6815m0 = c6818o.f29685e;
                    try {
                        AbstractC11267qe.m20542b(objM10192b2);
                        j12 = epochSecond;
                        fPTModel = (FPTModel) objM10192b2;
                        if (fPTModel != null) {
                            jLongValue = j11;
                        } else {
                            jLongValue = j11;
                        }
                        if (tokenValidationPolicyModel2 != null) {
                            j13 = j12;
                        } else {
                            j13 = j12;
                        }
                        C4206c c4206c4 = c6815m0.f29662b;
                        c6818o.f29685e = c6815m0;
                        c6818o.f29686f = function1;
                        c6818o.f29687s = null;
                        c6818o.f29678H = null;
                        c6818o.f29679L = j13;
                        c6818o.f29680M = jLongValue;
                        c6818o.f29684Z = 4;
                        objM10192b2 = c4206c4.m11601G(c6818o);
                        if (objM10192b2 != enumC9174a) {
                            function2 = function1;
                            c6815m1 = c6815m0;
                            j14 = j13;
                            j15 = jLongValue;
                            lTTModel = (LTTModel) objM10192b2;
                            if (lTTModel == null) {
                                CredentialRefreshResult credentialRefreshResult13 = CredentialRefreshResult.FAILED;
                                c6815m1.f29668h.set(false);
                                return credentialRefreshResult13;
                            }
                            publicMetadata = lTTModel.getPublicMetadata();
                            if (publicMetadata == null) {
                                CredentialRefreshResult credentialRefreshResult14 = CredentialRefreshResult.FAILED;
                                c6815m1.f29668h.set(false);
                                return credentialRefreshResult14;
                            }
                            ttlInSeconds2 = lTTModel.getTtlInSeconds();
                            if (ttlInSeconds2 != null) {
                                jM10764w = ttlInSeconds2.longValue();
                            } else {
                                jM10764w = publicMetadata.getExpiresAtSeconds().m10764w();
                            }
                            long j24 = jM10764w;
                            C3397t0 c3397t6 = c6815m1.f29661a;
                            c6818o.f29685e = c6815m1;
                            c6818o.f29686f = function2;
                            c6818o.f29687s = lTTModel;
                            c6818o.f29678H = publicMetadata;
                            c6818o.f29679L = j14;
                            c6818o.f29680M = j15;
                            j16 = j15;
                            j17 = j24;
                            c6818o.f29681Q = j17;
                            c6818o.f29684Z = 5;
                            objM10192b2 = c3397t6.m10192b(ProactiveRenewalPolicy.TOKEN_FPT, c6818o);
                            if (objM10192b2 != enumC9174a) {
                                j18 = j14;
                                tokenValidationPolicyModel5 = (TokenValidationPolicyModel) objM10192b2;
                                if (tokenValidationPolicyModel5 != null) {
                                    validitySeconds = tokenValidationPolicyModel5.getValiditySeconds();
                                } else {
                                    validitySeconds = j11;
                                }
                                if (j16 > j11) {
                                    ProactiveRenewalPolicy proactiveRenewalPolicy5 = ProactiveRenewalPolicy.INSTANCE;
                                    l11 = new Long(j17);
                                    proactiveRenewalPolicy5.getClass();
                                    j19 = j16;
                                    if (!ProactiveRenewalPolicy.m10266e(j16, l11, validitySeconds, j18)) {
                                        AbstractC4012c.m11453e("TGSDataSource", "FPT local TTL bound by LTT (local=" + j19 + ", ltt=" + j17 + "); skipping proactive FPT refresh");
                                        CredentialRefreshResult credentialRefreshResult15 = CredentialRefreshResult.SKIPPED_BOUND_BY_LTT;
                                        c6815m1.f29668h.set(false);
                                        return credentialRefreshResult15;
                                    }
                                }
                                hex = lTTModel.getLtt();
                                AbstractC6405j.m14278f(hex, "hex");
                                if (hex.length() % 2 == 0) {
                                    throw new IllegalStateException("Must have an even length");
                                }
                                length = hex.length() / 2;
                                bArr = new byte[length];
                                i11 = 0;
                                while (i11 < length) {
                                    int i16 = i11 + 1;
                                    bArr[i11] = (byte) Integer.parseInt(hex, i11 * 2, i16 * 2, 16);
                                    i11 = i16;
                                }
                                c6818o.f29685e = c6815m1;
                                c6818o.f29686f = null;
                                c6818o.f29687s = null;
                                c6818o.f29678H = null;
                                c6818o.f29684Z = 6;
                                objM10192b2 = c6815m1.m15015y(bArr, publicMetadata, function2, c6818o);
                                if (objM10192b2 != enumC9174a) {
                                    c6815m3 = c6815m1;
                                    if (((Boolean) objM10192b2).booleanValue()) {
                                        credentialRefreshResult = CredentialRefreshResult.REFRESHED;
                                    } else {
                                        credentialRefreshResult = CredentialRefreshResult.FAILED;
                                    }
                                    c6815m3.f29668h.set(false);
                                    return credentialRefreshResult;
                                }
                            }
                        }
                        return enumC9174a;
                    } catch (Throwable th6) {
                        th = th6;
                        c6815m2 = c6815m0;
                        c6815m4 = c6815m2;
                        c6815m4.f29668h.set(false);
                        throw th;
                    }
                case 4:
                    j11 = 0;
                    jLongValue = c6818o.f29680M;
                    long j25 = c6818o.f29679L;
                    Function0 function5 = c6818o.f29686f;
                    c6815m1 = c6818o.f29685e;
                    try {
                        AbstractC11267qe.m20542b(objM10192b2);
                        j14 = j25;
                        function2 = function5;
                        j15 = jLongValue;
                        lTTModel = (LTTModel) objM10192b2;
                        if (lTTModel == null) {
                            CredentialRefreshResult credentialRefreshResult16 = CredentialRefreshResult.FAILED;
                            c6815m1.f29668h.set(false);
                            return credentialRefreshResult16;
                        }
                        publicMetadata = lTTModel.getPublicMetadata();
                        if (publicMetadata == null) {
                            CredentialRefreshResult credentialRefreshResult17 = CredentialRefreshResult.FAILED;
                            c6815m1.f29668h.set(false);
                            return credentialRefreshResult17;
                        }
                        ttlInSeconds2 = lTTModel.getTtlInSeconds();
                        if (ttlInSeconds2 != null) {
                            jM10764w = ttlInSeconds2.longValue();
                        } else {
                            jM10764w = publicMetadata.getExpiresAtSeconds().m10764w();
                        }
                        long j26 = jM10764w;
                        C3397t0 c3397t7 = c6815m1.f29661a;
                        c6818o.f29685e = c6815m1;
                        c6818o.f29686f = function2;
                        c6818o.f29687s = lTTModel;
                        c6818o.f29678H = publicMetadata;
                        c6818o.f29679L = j14;
                        c6818o.f29680M = j15;
                        j16 = j15;
                        j17 = j26;
                        c6818o.f29681Q = j17;
                        c6818o.f29684Z = 5;
                        objM10192b2 = c3397t7.m10192b(ProactiveRenewalPolicy.TOKEN_FPT, c6818o);
                        if (objM10192b2 != enumC9174a) {
                            j18 = j14;
                            tokenValidationPolicyModel5 = (TokenValidationPolicyModel) objM10192b2;
                            if (tokenValidationPolicyModel5 != null) {
                                validitySeconds = tokenValidationPolicyModel5.getValiditySeconds();
                            } else {
                                validitySeconds = j11;
                            }
                            if (j16 > j11) {
                                ProactiveRenewalPolicy proactiveRenewalPolicy6 = ProactiveRenewalPolicy.INSTANCE;
                                l11 = new Long(j17);
                                proactiveRenewalPolicy6.getClass();
                                j19 = j16;
                                if (!ProactiveRenewalPolicy.m10266e(j16, l11, validitySeconds, j18)) {
                                    AbstractC4012c.m11453e("TGSDataSource", "FPT local TTL bound by LTT (local=" + j19 + ", ltt=" + j17 + "); skipping proactive FPT refresh");
                                    CredentialRefreshResult credentialRefreshResult18 = CredentialRefreshResult.SKIPPED_BOUND_BY_LTT;
                                    c6815m1.f29668h.set(false);
                                    return credentialRefreshResult18;
                                }
                            }
                            hex = lTTModel.getLtt();
                            AbstractC6405j.m14278f(hex, "hex");
                            if (hex.length() % 2 == 0) {
                                throw new IllegalStateException("Must have an even length");
                            }
                            length = hex.length() / 2;
                            bArr = new byte[length];
                            i11 = 0;
                            while (i11 < length) {
                                int i17 = i11 + 1;
                                bArr[i11] = (byte) Integer.parseInt(hex, i11 * 2, i17 * 2, 16);
                                i11 = i17;
                            }
                            c6818o.f29685e = c6815m1;
                            c6818o.f29686f = null;
                            c6818o.f29687s = null;
                            c6818o.f29678H = null;
                            c6818o.f29684Z = 6;
                            objM10192b2 = c6815m1.m15015y(bArr, publicMetadata, function2, c6818o);
                            if (objM10192b2 != enumC9174a) {
                                c6815m3 = c6815m1;
                                if (((Boolean) objM10192b2).booleanValue()) {
                                    credentialRefreshResult = CredentialRefreshResult.REFRESHED;
                                } else {
                                    credentialRefreshResult = CredentialRefreshResult.FAILED;
                                }
                                c6815m3.f29668h.set(false);
                                return credentialRefreshResult;
                            }
                        }
                        return enumC9174a;
                    } catch (Throwable th7) {
                        th = th7;
                        c6815m2 = c6815m1;
                        c6815m4 = c6815m2;
                        c6815m4.f29668h.set(false);
                        throw th;
                    }
                case 5:
                    long j27 = c6818o.f29681Q;
                    long j28 = c6818o.f29680M;
                    j11 = 0;
                    j14 = c6818o.f29679L;
                    publicMetadata = (PublicMetadata) c6818o.f29678H;
                    lTTModel = (LTTModel) c6818o.f29687s;
                    function2 = c6818o.f29686f;
                    c6815m2 = c6818o.f29685e;
                    try {
                        AbstractC11267qe.m20542b(objM10192b2);
                        j16 = j28;
                        j17 = j27;
                        c6815m1 = c6815m2;
                        j18 = j14;
                        tokenValidationPolicyModel5 = (TokenValidationPolicyModel) objM10192b2;
                        if (tokenValidationPolicyModel5 != null) {
                            validitySeconds = tokenValidationPolicyModel5.getValiditySeconds();
                        } else {
                            validitySeconds = j11;
                        }
                        if (j16 > j11) {
                            ProactiveRenewalPolicy proactiveRenewalPolicy7 = ProactiveRenewalPolicy.INSTANCE;
                            l11 = new Long(j17);
                            proactiveRenewalPolicy7.getClass();
                            j19 = j16;
                            if (!ProactiveRenewalPolicy.m10266e(j16, l11, validitySeconds, j18)) {
                                AbstractC4012c.m11453e("TGSDataSource", "FPT local TTL bound by LTT (local=" + j19 + ", ltt=" + j17 + "); skipping proactive FPT refresh");
                                CredentialRefreshResult credentialRefreshResult19 = CredentialRefreshResult.SKIPPED_BOUND_BY_LTT;
                                c6815m1.f29668h.set(false);
                                return credentialRefreshResult19;
                            }
                        }
                        hex = lTTModel.getLtt();
                        AbstractC6405j.m14278f(hex, "hex");
                        if (hex.length() % 2 == 0) {
                            throw new IllegalStateException("Must have an even length");
                        }
                        length = hex.length() / 2;
                        bArr = new byte[length];
                        i11 = 0;
                        while (i11 < length) {
                            int i18 = i11 + 1;
                            bArr[i11] = (byte) Integer.parseInt(hex, i11 * 2, i18 * 2, 16);
                            i11 = i18;
                        }
                        c6818o.f29685e = c6815m1;
                        c6818o.f29686f = null;
                        c6818o.f29687s = null;
                        c6818o.f29678H = null;
                        c6818o.f29684Z = 6;
                        objM10192b2 = c6815m1.m15015y(bArr, publicMetadata, function2, c6818o);
                        if (objM10192b2 != enumC9174a) {
                            c6815m3 = c6815m1;
                            if (((Boolean) objM10192b2).booleanValue()) {
                                credentialRefreshResult = CredentialRefreshResult.REFRESHED;
                            } else {
                                credentialRefreshResult = CredentialRefreshResult.FAILED;
                            }
                            c6815m3.f29668h.set(false);
                            return credentialRefreshResult;
                        }
                        return enumC9174a;
                    } catch (Throwable th8) {
                        th = th8;
                        c6815m4 = c6815m2;
                        c6815m4.f29668h.set(false);
                        throw th;
                    }
                case 6:
                    c6815m3 = c6818o.f29685e;
                    AbstractC11267qe.m20542b(objM10192b2);
                    if (((Boolean) objM10192b2).booleanValue()) {
                        credentialRefreshResult = CredentialRefreshResult.REFRESHED;
                    } else {
                        credentialRefreshResult = CredentialRefreshResult.FAILED;
                    }
                    c6815m3.f29668h.set(false);
                    return credentialRefreshResult;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th9) {
            th = th9;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00f5, code lost:
    
        if (r3 == r5) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:?, code lost:
    
        throw r0;
     */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m14999e(C0138j0 c0138j0, byte[] bArr, PublicMetadata publicMetadata, PublicMetadata publicMetadata2, C7585e c7585e, AbstractC9529c abstractC9529c) {
        C6807i0 c6807i0;
        PublicMetadata publicMetadata3;
        byte[] bArr2;
        long j11;
        C0138j0 c0138j1;
        C6815m0 c6815m0;
        C6815m0 c6815m1;
        C0138j0 c0138j2;
        C6175m c6175m;
        C0138j0 c0138j3;
        C6173k c6173kM14993p;
        C8677w1 c8677w1;
        C8677w1 e2;
        PublicMetadata publicMetadata4 = publicMetadata;
        if (abstractC9529c instanceof C6807i0) {
            c6807i0 = (C6807i0) abstractC9529c;
            int i11 = c6807i0.f29633Y;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6807i0.f29633Y = i11 - Integer.MIN_VALUE;
            } else {
                c6807i0 = new C6807i0(this, abstractC9529c);
            }
        } else {
            c6807i0 = new C6807i0(this, abstractC9529c);
        }
        Object objM15005k = c6807i0.f29631Q;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6807i0.f29633Y;
        String str = "TGSDataSource";
        try {
            try {
                try {
                    try {
                        if (i12 == 0) {
                            AbstractC11267qe.m20542b(objM15005k);
                            c6807i0.f29634e = this;
                            c6807i0.f29635f = c0138j0;
                            c6807i0.f29636s = bArr;
                            c6807i0.f29628H = publicMetadata4;
                            publicMetadata3 = publicMetadata2;
                            c6807i0.f29629L = publicMetadata3;
                            c6807i0.f29630M = 0L;
                            c6807i0.f29633Y = 1;
                            Object objM15011u = m15011u(bArr, publicMetadata4, c7585e, c6807i0);
                            if (objM15011u != enumC9174a) {
                                bArr2 = bArr;
                                j11 = 0;
                                c0138j1 = c0138j0;
                                objM15005k = objM15011u;
                                c6815m0 = this;
                            }
                            return enumC9174a;
                        }
                        if (i12 != 1) {
                            try {
                                if (i12 != 2) {
                                    if (i12 != 3) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    c0138j2 = c6807i0.f29635f;
                                    C6815m0 c6815m2 = c6807i0.f29634e;
                                    AbstractC11267qe.m20542b(objM15005k);
                                    c6815m1 = c6815m2;
                                    c6175m = (C6175m) objM15005k;
                                    c0138j3 = c0138j2;
                                    c6815m1.getClass();
                                    return m14991a(c0138j3, c6175m);
                                }
                                long j12 = c6807i0.f29630M;
                                c6173kM14993p = (C6173k) c6807i0.f29636s;
                                c0138j3 = c6807i0.f29635f;
                                c6815m1 = c6807i0.f29634e;
                                try {
                                    AbstractC11267qe.m20542b(objM15005k);
                                    j11 = j12;
                                    try {
                                        c6175m = (C6175m) objM15005k;
                                    } catch (C8677w1 e11) {
                                        e2 = e11;
                                        c8677w1 = e2;
                                        c0138j2 = c0138j3;
                                        c6807i0.f29634e = c6815m1;
                                        c6807i0.f29635f = c0138j2;
                                        c6807i0.f29636s = null;
                                        c6807i0.f29628H = null;
                                        c6807i0.f29629L = null;
                                        c6807i0.f29630M = j11;
                                        c6807i0.f29633Y = 3;
                                        objM15005k = c6815m1.m15005k(c8677w1, c6173kM14993p, true, c6807i0);
                                    }
                                } catch (C8677w1 e12) {
                                    e2 = e12;
                                    j11 = j12;
                                    c8677w1 = e2;
                                    c0138j2 = c0138j3;
                                    c6807i0.f29634e = c6815m1;
                                    c6807i0.f29635f = c0138j2;
                                    c6807i0.f29636s = null;
                                    c6807i0.f29628H = null;
                                    c6807i0.f29629L = null;
                                    c6807i0.f29630M = j11;
                                    c6807i0.f29633Y = 3;
                                    objM15005k = c6815m1.m15005k(c8677w1, c6173kM14993p, true, c6807i0);
                                }
                                c6815m1.getClass();
                                return m14991a(c0138j3, c6175m);
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        long j13 = c6807i0.f29630M;
                        PublicMetadata publicMetadata5 = c6807i0.f29629L;
                        PublicMetadata publicMetadata6 = c6807i0.f29628H;
                        bArr2 = (byte[]) c6807i0.f29636s;
                        c0138j1 = c6807i0.f29635f;
                        c6815m0 = c6807i0.f29634e;
                        AbstractC11267qe.m20542b(objM15005k);
                        j11 = j13;
                        publicMetadata3 = publicMetadata5;
                        publicMetadata4 = publicMetadata6;
                        c6807i0.f29634e = c6815m0;
                        c6807i0.f29635f = c0138j1;
                        c6807i0.f29636s = c6173kM14993p;
                        c6807i0.f29628H = null;
                        c6807i0.f29629L = null;
                        c6807i0.f29630M = j11;
                        c6807i0.f29633Y = 2;
                        objM15005k = c6815m0.m15003i(c6173kM14993p, "TGS_ISSUE_OTTS_RPC_FIRST_MS", c6807i0);
                        if (objM15005k != enumC9174a) {
                            c0138j3 = c0138j1;
                            c6815m1 = c6815m0;
                            c6175m = (C6175m) objM15005k;
                            c6815m1.getClass();
                            return m14991a(c0138j3, c6175m);
                        }
                    } catch (C8677w1 e13) {
                        c8677w1 = e13;
                        c0138j2 = c0138j1;
                        c6815m1 = c6815m0;
                        c6807i0.f29634e = c6815m1;
                        c6807i0.f29635f = c0138j2;
                        c6807i0.f29636s = null;
                        c6807i0.f29628H = null;
                        c6807i0.f29629L = null;
                        c6807i0.f29630M = j11;
                        c6807i0.f29633Y = 3;
                        objM15005k = c6815m1.m15005k(c8677w1, c6173kM14993p, true, c6807i0);
                    }
                    c6815m0.getClass();
                    c6173kM14993p = m14993p(c0138j1, bArr2, publicMetadata4, publicMetadata3, (C6825s) objM15005k);
                    return enumC9174a;
                } catch (C8242a e14) {
                    e = e14;
                    AbstractC6317a.m14177u("IssueOTTs: authentication failure during FPT/challenge issuance - ", e.getMessage(), str, null);
                    return null;
                } catch (C8246e e15) {
                    e = e15;
                    AbstractC6317a.m14177u("IssueOTTs: network failure - ", e.getMessage(), str, null);
                    return null;
                } catch (C8677w1 e16) {
                    e = e16;
                    AbstractC4012c.m11452d(str, "IssueOTTs: TGS rpc failed (" + e.f36480a + ") - " + e.getMessage(), null);
                    return null;
                } catch (Exception e17) {
                    e = e17;
                    AbstractC6317a.m14177u("IssueOTTs: General Exception during request construction or response processing - ", e.getMessage(), str, null);
                    return null;
                }
            } catch (C8248g e18) {
                throw e18;
            } catch (C8249h e19) {
                throw e19;
            }
        } catch (C8242a e21) {
            e = e21;
            str = "TGSDataSource";
        } catch (C8246e e22) {
            e = e22;
            str = "TGSDataSource";
        } catch (C8677w1 e23) {
            e = e23;
            str = "TGSDataSource";
        } catch (Exception e24) {
            e = e24;
            str = "TGSDataSource";
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX INFO: renamed from: f */
    public final Object m15000f(C0138j0 c0138j0, byte[] bArr, PublicMetadata publicMetadata, PublicMetadata publicMetadata2, AbstractC9529c abstractC9529c) {
        C6809j0 c6809j0;
        C6815m0 c6815m0;
        byte[] bArr2;
        PublicMetadata publicMetadata3;
        C0138j0 c0138j1;
        PublicMetadata publicMetadata4;
        if (abstractC9529c instanceof C6809j0) {
            c6809j0 = (C6809j0) abstractC9529c;
            int i11 = c6809j0.f29642X;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6809j0.f29642X = i11 - Integer.MIN_VALUE;
            } else {
                c6809j0 = new C6809j0(this, abstractC9529c);
            }
        } else {
            c6809j0 = new C6809j0(this, abstractC9529c);
        }
        Object obj = c6809j0.f29640M;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6809j0.f29642X;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(obj);
                c6809j0.f29643e = this;
                c6809j0.f29644f = c0138j0;
                c6809j0.f29645s = bArr;
                c6809j0.f29638H = publicMetadata;
                c6809j0.f29639L = publicMetadata2;
                c6809j0.f29642X = 1;
                Object objM15008n = m15008n(bArr, publicMetadata, c6809j0);
                if (objM15008n != enumC9174a) {
                    c6815m0 = this;
                    bArr2 = bArr;
                    publicMetadata3 = publicMetadata;
                    c0138j1 = c0138j0;
                    publicMetadata4 = publicMetadata2;
                    obj = objM15008n;
                }
            }
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                return obj;
            }
            PublicMetadata publicMetadata5 = c6809j0.f29639L;
            PublicMetadata publicMetadata6 = c6809j0.f29638H;
            byte[] bArr3 = c6809j0.f29645s;
            C0138j0 c0138j2 = c6809j0.f29644f;
            C6815m0 c6815m1 = c6809j0.f29643e;
            AbstractC11267qe.m20542b(obj);
            publicMetadata4 = publicMetadata5;
            publicMetadata3 = publicMetadata6;
            bArr2 = bArr3;
            c0138j1 = c0138j2;
            c6815m0 = c6815m1;
            StagedFptCredentials stagedFptCredentials = (StagedFptCredentials) obj;
            if (stagedFptCredentials == null) {
                return null;
            }
            AbstractC6422a abstractC6422a = c6815m0.f29665e;
            C4152v c4152v = new C4152v(c6815m0, c0138j1, bArr2, publicMetadata3, stagedFptCredentials, publicMetadata4, null);
            c6809j0.f29643e = null;
            c6809j0.f29644f = null;
            c6809j0.f29645s = null;
            c6809j0.f29638H = null;
            c6809j0.f29639L = null;
            c6809j0.f29642X = 2;
            Object objM2355M = AbstractC0878d0.m2355M(abstractC6422a, c4152v, c6809j0);
            return objM2355M == enumC9174a ? enumC9174a : objM2355M;
        } catch (C8248g e2) {
            throw e2;
        } catch (Exception e11) {
            AbstractC6317a.m14176t("Staged OTT/FPT: IssueFraudChallenge failed: ", e11.getMessage(), "TGSDataSource", e11);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public final Object m15001g(PublicMetadata publicMetadata, byte[] bArr, byte[] bArr2, byte[] bArr3, Long l11, AbstractC9529c abstractC9529c) throws Throwable {
        C6827u c6827u;
        if (abstractC9529c instanceof C6827u) {
            c6827u = (C6827u) abstractC9529c;
            int i11 = c6827u.f29732Q;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6827u.f29732Q = i11 - Integer.MIN_VALUE;
            } else {
                c6827u = new C6827u(this, abstractC9529c);
            }
        } else {
            c6827u = new C6827u(this, abstractC9529c);
        }
        Object objM14997b = c6827u.f29730L;
        Object obj = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6827u.f29732Q;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(objM14997b);
                c6827u.f29733e = publicMetadata;
                c6827u.f29734f = bArr2;
                c6827u.f29735s = bArr3;
                c6827u.f29729H = l11;
                c6827u.f29732Q = 1;
                objM14997b = m14997b(publicMetadata, bArr, bArr2, c6827u);
                if (objM14997b == obj) {
                    return obj;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l11 = c6827u.f29729H;
                bArr3 = c6827u.f29735s;
                bArr2 = c6827u.f29734f;
                publicMetadata = c6827u.f29733e;
                AbstractC11267qe.m20542b(objM14997b);
            }
            return new StagedFptCredentials((byte[]) objM14997b, publicMetadata, bArr3, bArr2, l11);
        } catch (Exception e2) {
            AbstractC6317a.m14176t("Failed to create FPT from challenge: ", e2.getMessage(), "TGSDataSource", e2);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: h */
    public final Object m15002h(String str, AbstractC9529c abstractC9529c) {
        C6826t c6826t;
        if (abstractC9529c instanceof C6826t) {
            c6826t = (C6826t) abstractC9529c;
            int i11 = c6826t.f29725H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6826t.f29725H = i11 - Integer.MIN_VALUE;
            } else {
                c6826t = new C6826t(this, abstractC9529c);
            }
        } else {
            c6826t = new C6826t(this, abstractC9529c);
        }
        Object objM10192b = c6826t.f29727f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6826t.f29725H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM10192b);
            c6826t.f29726e = str;
            c6826t.f29725H = 1;
            objM10192b = this.f29661a.m10192b(ProactiveRenewalPolicy.TOKEN_FPT, c6826t);
            if (objM10192b == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = c6826t.f29726e;
            AbstractC11267qe.m20542b(objM10192b);
        }
        TokenValidationPolicyModel tokenValidationPolicyModel = (TokenValidationPolicyModel) objM10192b;
        if (tokenValidationPolicyModel == null) {
            return null;
        }
        long epochSecond = Instant.now().getEpochSecond();
        long validitySeconds = tokenValidationPolicyModel.getValiditySeconds();
        long windowSizeSeconds = tokenValidationPolicyModel.getWindowSizeSeconds();
        long j11 = ((epochSecond + validitySeconds) / windowSizeSeconds) * windowSizeSeconds;
        String tokenValidationPolicyId = tokenValidationPolicyModel.getTokenValidationPolicyId();
        C3517x1 c3517x1M10761x = C3520y1.m10761x();
        c3517x1M10761x.m10753f(j11);
        return new PublicMetadata(tokenValidationPolicyId, (C3520y1) c3517x1M10761x.m10466a(), str);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: i */
    public final Object m15003i(C6173k c6173k, String str, AbstractC9529c abstractC9529c) throws Throwable {
        C6801f0 c6801f0;
        if (abstractC9529c instanceof C6801f0) {
            c6801f0 = (C6801f0) abstractC9529c;
            int i11 = c6801f0.f29595s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6801f0.f29595s = i11 - Integer.MIN_VALUE;
            } else {
                c6801f0 = new C6801f0(this, abstractC9529c);
            }
        } else {
            c6801f0 = new C6801f0(this, abstractC9529c);
        }
        Object objM2355M = c6801f0.f29593e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6801f0.f29595s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM2355M);
            C6803g0 c6803g0 = new C6803g0(c6173k, str, null, 0);
            c6801f0.f29595s = 1;
            objM2355M = AbstractC0878d0.m2355M(this.f29665e, c6803g0, c6801f0);
            if (objM2355M == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objM2355M);
        }
        AbstractC6405j.m14277e(objM2355M, "withContext(...)");
        return objM2355M;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x015a  */
    /* JADX WARN: Code duplicated, block: B:47:0x0161  */
    /* JADX WARN: Code duplicated, block: B:51:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:60:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x01cf, code lost:
    
        if (r2 == r12) goto L57;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v6, types: [byte[], java.lang.Object, jo.k, lp.m0] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX INFO: renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15004j(C8677w1 c8677w1, C4290b c4290b, C6173k c6173k, AbstractC9529c abstractC9529c) throws Throwable {
        C6813l0 c6813l0;
        byte[] bArr;
        C6173k c6173k2;
        C6815m0 c6815m0;
        byte[] bArr2;
        PublicMetadata publicMetadata;
        PublicMetadata publicMetadata2;
        byte[] bArr3;
        byte[] bArr4;
        C6173k c6173k3;
        C6815m0 c6815m1;
        byte[] bArr5;
        AbstractC3443e0 abstractC3443e0;
        AbstractC3455h0 abstractC3455h0;
        C6173k c6173k4;
        Object objM15003i;
        C8677w1 e2;
        if (abstractC9529c instanceof C6813l0) {
            c6813l0 = (C6813l0) abstractC9529c;
            int i11 = c6813l0.f29657Y;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6813l0.f29657Y = i11 - Integer.MIN_VALUE;
            } else {
                c6813l0 = new C6813l0(this, abstractC9529c);
            }
        } else {
            c6813l0 = new C6813l0(this, abstractC9529c);
        }
        C6813l0 c6813l1 = c6813l0;
        Object objM15005k = c6813l1.f29655Q;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6813l1.f29657Y;
        ?? r11 = 0;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM15005k);
            C0701g c0701g = (c4290b.f21543a == EnumC8665s1.UNAUTHENTICATED && AbstractC6405j.m14274b(c4290b.f21544b, "TGS40003")) ? c4290b.f21546d : null;
            if (c0701g == null) {
                return null;
            }
            AbstractC4012c.m11453e("TGSDataSource", "issueOTTs: FPT rejected by TGS (" + c8677w1.f36480a + "); rebuilding FPT from challenge and retrying once.");
            C6867p c6867pM14995r = m14995r(c0701g);
            byte[] bArr6 = (byte[]) c6867pM14995r.f29838a;
            byte[] bArr7 = (byte[]) c6867pM14995r.f29839b;
            bArr = (byte[]) c6867pM14995r.f29840c;
            AbstractC3458i abstractC3458iM13975B = c6173k.m13975B();
            AbstractC6405j.m14277e(abstractC3458iM13975B, "getPublicMetadataFpt(...)");
            PublicMetadata publicMetadataM20678a = AbstractC11410yb.m20678a(abstractC3458iM13975B);
            AbstractC3458i abstractC3458iM13976C = c6173k.m13976C();
            AbstractC6405j.m14277e(abstractC3458iM13976C, "getPublicMetadataLtt(...)");
            PublicMetadata publicMetadataM20678a2 = AbstractC11410yb.m20678a(abstractC3458iM13976C);
            C0550m0 c0550m0 = new C0550m0(this, publicMetadataM20678a, bArr6, bArr7, null, 15);
            c6813l1.f29658e = this;
            c6173k2 = c6173k;
            c6813l1.f29659f = c6173k2;
            c6813l1.f29660s = bArr7;
            c6813l1.f29652H = bArr;
            c6813l1.f29653L = publicMetadataM20678a;
            c6813l1.f29654M = publicMetadataM20678a2;
            c6813l1.f29657Y = 1;
            Object objM2355M = AbstractC0878d0.m2355M(this.f29665e, c0550m0, c6813l1);
            if (objM2355M != enumC9174a) {
                c6815m0 = this;
                bArr2 = bArr7;
                publicMetadata = publicMetadataM20678a;
                objM15005k = objM2355M;
                publicMetadata2 = publicMetadataM20678a2;
            }
            return enumC9174a;
        }
        if (i12 == 1) {
            publicMetadata2 = c6813l1.f29654M;
            PublicMetadata publicMetadata3 = (PublicMetadata) c6813l1.f29653L;
            byte[] bArr8 = c6813l1.f29652H;
            byte[] bArr9 = c6813l1.f29660s;
            C6173k c6173k5 = c6813l1.f29659f;
            C6815m0 c6815m2 = c6813l1.f29658e;
            AbstractC11267qe.m20542b(objM15005k);
            publicMetadata = publicMetadata3;
            bArr2 = bArr9;
            c6815m0 = c6815m2;
            bArr = bArr8;
            c6173k2 = c6173k5;
        } else if (i12 == 2) {
            bArr5 = (byte[]) c6813l1.f29653L;
            byte[] bArr10 = c6813l1.f29652H;
            byte[] bArr11 = c6813l1.f29660s;
            c6173k3 = c6813l1.f29659f;
            C6815m0 c6815m3 = c6813l1.f29658e;
            AbstractC11267qe.m20542b(objM15005k);
            bArr3 = bArr10;
            bArr4 = bArr11;
            c6815m1 = c6815m3;
            abstractC3443e0 = (AbstractC3443e0) c6173k3.mo2151g(EnumC3451g0.NEW_BUILDER);
            abstractC3455h0 = abstractC3443e0.f19180a;
            if (abstractC3455h0.getClass().isInstance(c6173k3)) {
                throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
            }
            if (!abstractC3455h0.equals(c6173k3)) {
                abstractC3443e0.m10468c();
                AbstractC3443e0.m10464d(abstractC3443e0.f19181b, c6173k3);
            }
            C6172j c6172j = (C6172j) abstractC3443e0;
            C3454h c3454hM10582h = AbstractC3458i.m10582h(0, bArr5.length, bArr5);
            c6172j.m10468c();
            C6173k.m13969u((C6173k) c6172j.f19181b, c3454hM10582h);
            C3454h c3454hM10582h2 = AbstractC3458i.m10582h(0, bArr4.length, bArr4);
            c6172j.m10468c();
            C6173k.m13971w((C6173k) c6172j.f19181b, c3454hM10582h2);
            C3454h c3454hM10582h3 = AbstractC3458i.m10582h(0, bArr3.length, bArr3);
            c6172j.m10468c();
            C6173k.m13972x((C6173k) c6172j.f19181b, c3454hM10582h3);
            c6173k4 = (C6173k) c6172j.m10466a();
            try {
                c6813l1.f29658e = c6815m1;
                c6813l1.f29659f = c6173k4;
                c6813l1.f29660s = r11;
                c6813l1.f29652H = r11;
                c6813l1.f29653L = r11;
                c6813l1.f29657Y = 3;
                objM15003i = c6815m1.m15003i(c6173k4, "TGS_ISSUE_OTTS_RPC_AFTER_CHALLENGE_MS", c6813l1);
                if (objM15003i == enumC9174a) {
                    return enumC9174a;
                }
            } catch (C8677w1 e11) {
                e2 = e11;
                AbstractC6405j.m14275c(c6173k4);
                c6813l1.f29658e = r11;
                c6813l1.f29659f = r11;
                c6813l1.f29660s = r11;
                c6813l1.f29652H = r11;
                c6813l1.f29653L = r11;
                c6813l1.f29657Y = 4;
                objM15005k = c6815m1.m15005k(e2, c6173k4, false, c6813l1);
            }
        } else {
            if (i12 != 3) {
                if (i12 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(objM15005k);
                return (C6175m) objM15005k;
            }
            C6173k c6173k6 = c6813l1.f29659f;
            c6815m1 = c6813l1.f29658e;
            try {
                AbstractC11267qe.m20542b(objM15005k);
                c6173k4 = c6173k6;
                objM15003i = objM15005k;
                r11 = 0;
            } catch (C8677w1 e12) {
                e2 = e12;
                c6173k4 = c6173k6;
                r11 = 0;
                AbstractC6405j.m14275c(c6173k4);
                c6813l1.f29658e = r11;
                c6813l1.f29659f = r11;
                c6813l1.f29660s = r11;
                c6813l1.f29652H = r11;
                c6813l1.f29653L = r11;
                c6813l1.f29657Y = 4;
                objM15005k = c6815m1.m15005k(e2, c6173k4, false, c6813l1);
            }
        }
        return (C6175m) objM15003i;
        byte[] bArr12 = (byte[]) objM15005k;
        Long l11 = new Long(publicMetadata2.getExpiresAtSeconds().m10764w());
        c6813l1.f29658e = c6815m0;
        c6813l1.f29659f = c6173k2;
        c6813l1.f29660s = bArr2;
        c6813l1.f29652H = bArr;
        c6813l1.f29653L = bArr12;
        c6813l1.f29654M = null;
        c6813l1.f29657Y = 2;
        bArr3 = bArr;
        bArr4 = bArr2;
        if (c6815m0.m15009o(bArr12, publicMetadata, bArr3, bArr4, l11, new C6824r(1, null), c6813l1) != enumC9174a) {
            C6815m0 c6815m4 = c6815m0;
            c6173k3 = c6173k2;
            c6815m1 = c6815m4;
            bArr5 = bArr12;
            abstractC3443e0 = (AbstractC3443e0) c6173k3.mo2151g(EnumC3451g0.NEW_BUILDER);
            abstractC3455h0 = abstractC3443e0.f19180a;
            if (abstractC3455h0.getClass().isInstance(c6173k3)) {
                throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
            }
            if (!abstractC3455h0.equals(c6173k3)) {
                abstractC3443e0.m10468c();
                AbstractC3443e0.m10464d(abstractC3443e0.f19181b, c6173k3);
            }
            C6172j c6172j2 = (C6172j) abstractC3443e0;
            C3454h c3454hM10582h4 = AbstractC3458i.m10582h(0, bArr5.length, bArr5);
            c6172j2.m10468c();
            C6173k.m13969u((C6173k) c6172j2.f19181b, c3454hM10582h4);
            C3454h c3454hM10582h5 = AbstractC3458i.m10582h(0, bArr4.length, bArr4);
            c6172j2.m10468c();
            C6173k.m13971w((C6173k) c6172j2.f19181b, c3454hM10582h5);
            C3454h c3454hM10582h6 = AbstractC3458i.m10582h(0, bArr3.length, bArr3);
            c6172j2.m10468c();
            C6173k.m13972x((C6173k) c6172j2.f19181b, c3454hM10582h6);
            c6173k4 = (C6173k) c6172j2.m10466a();
            c6813l1.f29658e = c6815m1;
            c6813l1.f29659f = c6173k4;
            c6813l1.f29660s = r11;
            c6813l1.f29652H = r11;
            c6813l1.f29653L = r11;
            c6813l1.f29657Y = 3;
            objM15003i = c6815m1.m15003i(c6173k4, "TGS_ISSUE_OTTS_RPC_AFTER_CHALLENGE_MS", c6813l1);
            if (objM15003i == enumC9174a) {
            }
            return (C6175m) objM15003i;
        }
        return enumC9174a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: k */
    public final Object m15005k(C8677w1 c8677w1, C6173k c6173k, boolean z9, AbstractC9529c abstractC9529c) {
        C6797d0 c6797d0;
        if (abstractC9529c instanceof C6797d0) {
            c6797d0 = (C6797d0) abstractC9529c;
            int i11 = c6797d0.f29582H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6797d0.f29582H = i11 - Integer.MIN_VALUE;
            } else {
                c6797d0 = new C6797d0(this, abstractC9529c);
            }
        } else {
            c6797d0 = new C6797d0(this, abstractC9529c);
        }
        Object objM15004j = c6797d0.f29584f;
        Object obj = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6797d0.f29582H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM15004j);
            C4290b c4290bM19517a = AbstractC10247r7.m19517a(c8677w1);
            m14996s(c4290bM19517a, c8677w1, "IssueOtts");
            if (!z9) {
                throw c8677w1;
            }
            c6797d0.f29583e = c8677w1;
            c6797d0.f29582H = 1;
            objM15004j = m15004j(c8677w1, c4290bM19517a, c6173k, c6797d0);
            if (objM15004j == obj) {
                return obj;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c8677w1 = c6797d0.f29583e;
            AbstractC11267qe.m20542b(objM15004j);
        }
        C6175m c6175m = (C6175m) objM15004j;
        if (c6175m != null) {
            return c6175m;
        }
        throw c8677w1;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: l */
    public final Object m15006l(AbstractC9529c abstractC9529c) throws Throwable {
        C6829w c6829w;
        Mutex mutex;
        Mutex mutex2;
        if (abstractC9529c instanceof C6829w) {
            c6829w = (C6829w) abstractC9529c;
            int i11 = c6829w.f29743L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6829w.f29743L = i11 - Integer.MIN_VALUE;
            } else {
                c6829w = new C6829w(this, abstractC9529c);
            }
        } else {
            c6829w = new C6829w(this, abstractC9529c);
        }
        Object obj = c6829w.f29746s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6829w.f29743L;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(obj);
                c6829w.f29744e = this;
                C7414b c7414b = this.f29666f;
                c6829w.f29745f = c7414b;
                c6829w.f29743L = 1;
                Object objMo14314a = c7414b.mo14314a(c6829w);
                mutex = c7414b;
                if (objMo14314a != enumC9174a) {
                }
                return enumC9174a;
            }
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex2 = (Mutex) c6829w.f29744e;
                try {
                    AbstractC11267qe.m20542b(obj);
                    mutex2 = mutex2;
                    AbstractC4012c.m11453e("TGSDataSource", "FPT cache cleared");
                    Unit unit = Unit.f28134a;
                    mutex2.mo14315d(null);
                    return unit;
                } catch (Throwable th2) {
                    mutex = mutex2;
                    th = th2;
                    mutex.mo14315d(null);
                    throw th;
                }
            }
            C7414b c7414b2 = c6829w.f29745f;
            C6815m0 c6815m0 = (C6815m0) c6829w.f29744e;
            AbstractC11267qe.m20542b(obj);
            mutex = c7414b2;
            this = c6815m0;
            C0080h c0080h = this.f29663c;
            c6829w.f29744e = mutex;
            c6829w.f29745f = null;
            c6829w.f29743L = 2;
            if (c0080h.m282q(c6829w) != enumC9174a) {
                mutex2 = mutex;
                AbstractC4012c.m11453e("TGSDataSource", "FPT cache cleared");
                Unit unit2 = Unit.f28134a;
                mutex2.mo14315d(null);
                return unit2;
            }
            return enumC9174a;
        } catch (Throwable th3) {
            th = th3;
            mutex.mo14315d(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0096, code lost:
    
        if (r13 == r0) goto L25;
     */
    /* JADX INFO: renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15007m(byte[] bytes, PublicMetadata publicMetadata, Function0 function0, AbstractC9529c abstractC9529c) throws Throwable {
        C6830x c6830x;
        StagedFptCredentials stagedFptCredentials;
        if (abstractC9529c instanceof C6830x) {
            c6830x = (C6830x) abstractC9529c;
            int i11 = c6830x.f29749M;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6830x.f29749M = i11 - Integer.MIN_VALUE;
            } else {
                c6830x = new C6830x(this, abstractC9529c);
            }
        } else {
            c6830x = new C6830x(this, abstractC9529c);
        }
        C6830x c6830x2 = c6830x;
        Object objM15008n = c6830x2.f29747H;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6830x2.f29749M;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM15008n);
            c6830x2.f29750e = this;
            c6830x2.f29751f = bytes;
            c6830x2.f29752s = function0;
            c6830x2.f29749M = 1;
            objM15008n = m15008n(bytes, publicMetadata, c6830x2);
            if (objM15008n != enumC9174a) {
            }
            return enumC9174a;
        }
        if (i12 == 1) {
            function0 = c6830x2.f29752s;
            bytes = c6830x2.f29751f;
            this = (C6815m0) c6830x2.f29750e;
            AbstractC11267qe.m20542b(objM15008n);
        } else {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            stagedFptCredentials = (StagedFptCredentials) c6830x2.f29750e;
            AbstractC11267qe.m20542b(objM15008n);
        }
        if (((Boolean) objM15008n).booleanValue()) {
            return new C6825s(stagedFptCredentials.getFpt(), stagedFptCredentials.getMetadata(), stagedFptCredentials.getChallengeKeyId(), stagedFptCredentials.getFraudNonce());
        }
        throw new C8243b("Session changed during FPT creation; discarding FPT", 0, 6);
        C6815m0 c6815m0 = this;
        stagedFptCredentials = (StagedFptCredentials) objM15008n;
        if (stagedFptCredentials == null) {
            throw new C8247f("No token validation policy present for fpt", 4);
        }
        AbstractC6405j.m14278f(bytes, "bytes");
        String strM15670D = AbstractC7329l.m15670D(bytes, "", new C12033a(2), 30);
        byte[] fpt = stagedFptCredentials.getFpt();
        PublicMetadata metadata = stagedFptCredentials.getMetadata();
        byte[] challengeKeyId = stagedFptCredentials.getChallengeKeyId();
        byte[] fraudNonce = stagedFptCredentials.getFraudNonce();
        Long lttExpirySeconds = stagedFptCredentials.getLttExpirySeconds();
        C6831y c6831y = new C6831y(function0, c6815m0, strM15670D, (Continuation) null);
        c6830x2.f29750e = stagedFptCredentials;
        c6830x2.f29751f = null;
        c6830x2.f29752s = null;
        c6830x2.f29749M = 2;
        objM15008n = c6815m0.m15009o(fpt, metadata, challengeKeyId, fraudNonce, lttExpirySeconds, c6831y, c6830x2);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00c2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: n */
    public final Object m15008n(byte[] bArr, PublicMetadata publicMetadata, AbstractC9529c abstractC9529c) throws Throwable {
        C6828v c6828v;
        C6815m0 c6815m0;
        PublicMetadata publicMetadata2;
        PublicMetadata publicMetadata3;
        Object objM15001g;
        if (abstractC9529c instanceof C6828v) {
            c6828v = (C6828v) abstractC9529c;
            int i11 = c6828v.f29738M;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6828v.f29738M = i11 - Integer.MIN_VALUE;
            } else {
                c6828v = new C6828v(this, abstractC9529c);
            }
        } else {
            c6828v = new C6828v(this, abstractC9529c);
        }
        C6828v c6828v2 = c6828v;
        Object objM15002h = c6828v2.f29736H;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6828v2.f29738M;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM15002h);
            String strM21509a = this.f29664d.m21509a();
            if (strM21509a.length() <= 0) {
                strM21509a = null;
            }
            if (strM21509a != null) {
                c6828v2.f29739e = this;
                c6828v2.f29740f = bArr;
                c6828v2.f29741s = publicMetadata;
                c6828v2.f29738M = 1;
                objM15002h = m15002h(strM21509a, c6828v2);
                if (objM15002h != enumC9174a) {
                }
                return enumC9174a;
            }
            return null;
        }
        if (i12 == 1) {
            publicMetadata = c6828v2.f29741s;
            bArr = (byte[]) c6828v2.f29740f;
            this = c6828v2.f29739e;
            AbstractC11267qe.m20542b(objM15002h);
        } else {
            if (i12 != 2) {
                if (i12 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(objM15002h);
                return objM15002h;
            }
            publicMetadata2 = c6828v2.f29741s;
            publicMetadata3 = (PublicMetadata) c6828v2.f29740f;
            C6815m0 c6815m1 = c6828v2.f29739e;
            AbstractC11267qe.m20542b(objM15002h);
            c6815m0 = c6815m1;
        }
        c6815m0.getClass();
        C6867p c6867pM14995r = m14995r((C0701g) objM15002h);
        byte[] bArr2 = (byte[]) c6867pM14995r.f29838a;
        byte[] bArr3 = (byte[]) c6867pM14995r.f29839b;
        byte[] bArr4 = (byte[]) c6867pM14995r.f29840c;
        Long l11 = new Long(publicMetadata3.getExpiresAtSeconds().m10764w());
        c6828v2.f29739e = null;
        c6828v2.f29740f = null;
        c6828v2.f29741s = null;
        c6828v2.f29738M = 3;
        objM15001g = c6815m0.m15001g(publicMetadata2, bArr2, bArr3, bArr4, l11, c6828v2);
        if (objM15001g != enumC9174a) {
            return enumC9174a;
        }
        return objM15001g;
        PublicMetadata publicMetadata4 = (PublicMetadata) objM15002h;
        if (publicMetadata4 != null) {
            c6828v2.f29739e = this;
            c6828v2.f29740f = publicMetadata;
            c6828v2.f29741s = publicMetadata4;
            c6828v2.f29738M = 2;
            Object objM15012v = this.m15012v(bArr, publicMetadata, c6828v2);
            if (objM15012v != enumC9174a) {
                c6815m0 = this;
                publicMetadata2 = publicMetadata4;
                objM15002h = objM15012v;
                publicMetadata3 = publicMetadata;
                c6815m0.getClass();
                C6867p c6867pM14995r2 = m14995r((C0701g) objM15002h);
                byte[] bArr5 = (byte[]) c6867pM14995r2.f29838a;
                byte[] bArr6 = (byte[]) c6867pM14995r2.f29839b;
                byte[] bArr7 = (byte[]) c6867pM14995r2.f29840c;
                Long l12 = new Long(publicMetadata3.getExpiresAtSeconds().m10764w());
                c6828v2.f29739e = null;
                c6828v2.f29740f = null;
                c6828v2.f29741s = null;
                c6828v2.f29738M = 3;
                objM15001g = c6815m0.m15001g(publicMetadata2, bArr5, bArr6, bArr7, l12, c6828v2);
                if (objM15001g != enumC9174a) {
                    return objM15001g;
                }
            }
            return enumC9174a;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x010d A[Catch: all -> 0x006e, TryCatch #2 {all -> 0x006e, blocks: (B:22:0x0062, B:49:0x0153, B:51:0x0157, B:56:0x0173, B:27:0x0087, B:38:0x0105, B:40:0x010d, B:41:0x0117, B:43:0x0121, B:45:0x012b), top: B:74:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0117 A[Catch: all -> 0x006e, TryCatch #2 {all -> 0x006e, blocks: (B:22:0x0062, B:49:0x0153, B:51:0x0157, B:56:0x0173, B:27:0x0087, B:38:0x0105, B:40:0x010d, B:41:0x0117, B:43:0x0121, B:45:0x012b), top: B:74:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0121 A[Catch: all -> 0x006e, TryCatch #2 {all -> 0x006e, blocks: (B:22:0x0062, B:49:0x0153, B:51:0x0157, B:56:0x0173, B:27:0x0087, B:38:0x0105, B:40:0x010d, B:41:0x0117, B:43:0x0121, B:45:0x012b), top: B:74:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:44:0x012a  */
    /* JADX WARN: Code duplicated, block: B:47:0x0149  */
    /* JADX WARN: Code duplicated, block: B:48:0x014b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0157 A[Catch: all -> 0x006e, TryCatch #2 {all -> 0x006e, blocks: (B:22:0x0062, B:49:0x0153, B:51:0x0157, B:56:0x0173, B:27:0x0087, B:38:0x0105, B:40:0x010d, B:41:0x0117, B:43:0x0121, B:45:0x012b), top: B:74:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:53:0x016c  */
    /* JADX WARN: Code duplicated, block: B:54:0x016f  */
    /* JADX WARN: Code duplicated, block: B:59:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v11, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object] */
    /* JADX INFO: renamed from: o */
    public final Object m15009o(byte[] bArr, PublicMetadata publicMetadata, byte[] bArr2, byte[] bArr3, Long l11, Function1 function1, AbstractC9529c abstractC9529c) throws Throwable {
        C6822q c6822q;
        ?? r5;
        ?? r1;
        byte[] bArr4;
        byte[] bArr5;
        Long l12;
        byte[] bArr6;
        PublicMetadata publicMetadata2;
        Function1 function2;
        C6815m0 c6815m0;
        ?? r11;
        byte[] bArr7;
        byte[] bArr8;
        byte[] bArr9;
        C6815m0 c6815m1;
        PublicMetadata publicMetadata3;
        long jM10764w;
        long jMin;
        Object objM11601G;
        byte[] bArr10;
        PublicMetadata publicMetadata4;
        long j11;
        boolean z9;
        ?? r12;
        LTTModel lTTModel;
        byte[] bArr11;
        C0080h c0080h;
        FPTModel fPTModel;
        AppDatabase appDatabase;
        ?? r13;
        long j12;
        if (abstractC9529c instanceof C6822q) {
            c6822q = (C6822q) abstractC9529c;
            int i11 = c6822q.f29712i2;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6822q.f29712i2 = i11 - Integer.MIN_VALUE;
            } else {
                c6822q = new C6822q(this, abstractC9529c);
            }
        } else {
            c6822q = new C6822q(this, abstractC9529c);
        }
        Object obj = c6822q.f29705V1;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        ?? r14 = c6822q.f29712i2;
        try {
            try {
                if (r14 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    c6822q.f29709e = this;
                    c6822q.f29710f = bArr;
                    c6822q.f29713s = publicMetadata;
                    bArr4 = bArr2;
                    c6822q.f29701H = bArr4;
                    bArr5 = bArr3;
                    c6822q.f29702L = bArr5;
                    l12 = l11;
                    c6822q.f29703M = l12;
                    c6822q.f29704Q = function1;
                    C7414b c7414b = this.f29666f;
                    c6822q.f29706X = c7414b;
                    c6822q.f29712i2 = 1;
                    if (c7414b.mo14314a(c6822q) != enumC9174a) {
                        bArr6 = bArr;
                        r1 = c7414b;
                        publicMetadata2 = publicMetadata;
                        function2 = function1;
                        c6815m0 = this;
                    }
                    return enumC9174a;
                }
                if (r14 != 1) {
                    if (r14 != 2) {
                        if (r14 != 3) {
                            if (r14 != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            j12 = c6822q.f29708Z;
                            j11 = c6822q.f29707Y;
                            r5 = (Mutex) c6822q.f29709e;
                            try {
                                AbstractC11267qe.m20542b(obj);
                                r13 = r5;
                                AbstractC4012c.m11453e("TGSDataSource", "Created and cached new FPT (expires at: " + j11 + ", local expires at: " + j12 + ")");
                                z9 = true;
                                r5 = r13;
                                Boolean boolValueOf = Boolean.valueOf(z9);
                                r5.mo14315d(null);
                                return boolValueOf;
                            } catch (Throwable th2) {
                                th = th2;
                                r1 = r5;
                                r1.mo14315d(null);
                                throw th;
                            }
                        }
                        long j13 = c6822q.f29708Z;
                        long j14 = c6822q.f29707Y;
                        Mutex mutex = (Mutex) c6822q.f29703M;
                        bArr10 = c6822q.f29702L;
                        bArr7 = c6822q.f29701H;
                        PublicMetadata publicMetadata5 = c6822q.f29713s;
                        bArr8 = c6822q.f29710f;
                        c6815m1 = (C6815m0) c6822q.f29709e;
                        AbstractC11267qe.m20542b(obj);
                        jMin = j13;
                        j11 = j14;
                        publicMetadata4 = publicMetadata5;
                        r12 = mutex;
                        lTTModel = (LTTModel) obj;
                        if (lTTModel != null) {
                            bArr11 = bArr10;
                            Long l13 = new Long(lTTModel.getId());
                            Long l14 = l13.longValue() > 0 ? l13 : null;
                            c0080h = c6815m1.f29663c;
                            fPTModel = new FPTModel(AbstractC12345cd.m21879b(bArr8), publicMetadata4, new Long(jMin), AbstractC12345cd.m21879b(bArr7), AbstractC12345cd.m21879b(bArr11), l14);
                            c6822q.f29709e = r12;
                            c6822q.f29710f = null;
                            c6822q.f29713s = null;
                            c6822q.f29701H = null;
                            c6822q.f29702L = null;
                            c6822q.f29703M = null;
                            c6822q.f29707Y = j11;
                            c6822q.f29708Z = jMin;
                            c6822q.f29712i2 = 4;
                            appDatabase = (AppDatabase) c0080h.f203c;
                            if (AbstractC6161j.m13954b(appDatabase, c6822q, new C0663n0(appDatabase, (Continuation) null, new C0663n0(c0080h, fPTModel, null, 2))) != enumC9174a) {
                                r13 = r12;
                                j12 = jMin;
                                AbstractC4012c.m11453e("TGSDataSource", "Created and cached new FPT (expires at: " + j11 + ", local expires at: " + j12 + ")");
                                z9 = true;
                                r5 = r13;
                                Boolean boolValueOf2 = Boolean.valueOf(z9);
                                r5.mo14315d(null);
                                return boolValueOf2;
                            }
                            return enumC9174a;
                        }
                        bArr11 = bArr10;
                        c0080h = c6815m1.f29663c;
                        fPTModel = new FPTModel(AbstractC12345cd.m21879b(bArr8), publicMetadata4, new Long(jMin), AbstractC12345cd.m21879b(bArr7), AbstractC12345cd.m21879b(bArr11), l14);
                        c6822q.f29709e = r12;
                        c6822q.f29710f = null;
                        c6822q.f29713s = null;
                        c6822q.f29701H = null;
                        c6822q.f29702L = null;
                        c6822q.f29703M = null;
                        c6822q.f29707Y = j11;
                        c6822q.f29708Z = jMin;
                        c6822q.f29712i2 = 4;
                        appDatabase = (AppDatabase) c0080h.f203c;
                        if (AbstractC6161j.m13954b(appDatabase, c6822q, new C0663n0(appDatabase, (Continuation) null, new C0663n0(c0080h, fPTModel, null, 2))) != enumC9174a) {
                            r13 = r12;
                            j12 = jMin;
                            AbstractC4012c.m11453e("TGSDataSource", "Created and cached new FPT (expires at: " + j11 + ", local expires at: " + j12 + ")");
                            z9 = true;
                            r5 = r13;
                            Boolean boolValueOf3 = Boolean.valueOf(z9);
                            r5.mo14315d(null);
                            return boolValueOf3;
                        }
                        return enumC9174a;
                    }
                    Mutex mutex2 = (Mutex) c6822q.f29704Q;
                    Long l15 = (Long) c6822q.f29703M;
                    bArr9 = c6822q.f29702L;
                    byte[] bArr12 = c6822q.f29701H;
                    PublicMetadata publicMetadata6 = c6822q.f29713s;
                    byte[] bArr13 = c6822q.f29710f;
                    C6815m0 c6815m2 = (C6815m0) c6822q.f29709e;
                    AbstractC11267qe.m20542b(obj);
                    bArr7 = bArr12;
                    publicMetadata3 = publicMetadata6;
                    bArr8 = bArr13;
                    c6815m1 = c6815m2;
                    l12 = l15;
                    r11 = mutex2;
                    if (((Boolean) obj).booleanValue()) {
                        jM10764w = publicMetadata3.getExpiresAtSeconds().m10764w();
                        if (l12 != null) {
                            jMin = Math.min(jM10764w, l12.longValue());
                        } else {
                            jMin = jM10764w;
                        }
                        C4206c c4206c = c6815m1.f29662b;
                        c6822q.f29709e = c6815m1;
                        c6822q.f29710f = bArr8;
                        c6822q.f29713s = publicMetadata3;
                        c6822q.f29701H = bArr7;
                        c6822q.f29702L = bArr9;
                        c6822q.f29703M = r11;
                        c6822q.f29704Q = null;
                        c6822q.f29707Y = jM10764w;
                        c6822q.f29708Z = jMin;
                        c6822q.f29712i2 = 3;
                        objM11601G = c4206c.m11601G(c6822q);
                        if (objM11601G == enumC9174a) {
                            obj = objM11601G;
                            bArr10 = bArr9;
                            publicMetadata4 = publicMetadata3;
                            j11 = jM10764w;
                            r12 = r11;
                            lTTModel = (LTTModel) obj;
                            if (lTTModel != null) {
                                bArr11 = bArr10;
                                Long l16 = new Long(lTTModel.getId());
                                if (l16.longValue() > 0) {
                                }
                                c0080h = c6815m1.f29663c;
                                fPTModel = new FPTModel(AbstractC12345cd.m21879b(bArr8), publicMetadata4, new Long(jMin), AbstractC12345cd.m21879b(bArr7), AbstractC12345cd.m21879b(bArr11), l14);
                                c6822q.f29709e = r12;
                                c6822q.f29710f = null;
                                c6822q.f29713s = null;
                                c6822q.f29701H = null;
                                c6822q.f29702L = null;
                                c6822q.f29703M = null;
                                c6822q.f29707Y = j11;
                                c6822q.f29708Z = jMin;
                                c6822q.f29712i2 = 4;
                                appDatabase = (AppDatabase) c0080h.f203c;
                                if (AbstractC6161j.m13954b(appDatabase, c6822q, new C0663n0(appDatabase, (Continuation) null, new C0663n0(c0080h, fPTModel, null, 2))) != enumC9174a) {
                                    r13 = r12;
                                    j12 = jMin;
                                    AbstractC4012c.m11453e("TGSDataSource", "Created and cached new FPT (expires at: " + j11 + ", local expires at: " + j12 + ")");
                                    z9 = true;
                                    r5 = r13;
                                }
                            } else {
                                bArr11 = bArr10;
                            }
                            c0080h = c6815m1.f29663c;
                            fPTModel = new FPTModel(AbstractC12345cd.m21879b(bArr8), publicMetadata4, new Long(jMin), AbstractC12345cd.m21879b(bArr7), AbstractC12345cd.m21879b(bArr11), l14);
                            c6822q.f29709e = r12;
                            c6822q.f29710f = null;
                            c6822q.f29713s = null;
                            c6822q.f29701H = null;
                            c6822q.f29702L = null;
                            c6822q.f29703M = null;
                            c6822q.f29707Y = j11;
                            c6822q.f29708Z = jMin;
                            c6822q.f29712i2 = 4;
                            appDatabase = (AppDatabase) c0080h.f203c;
                            if (AbstractC6161j.m13954b(appDatabase, c6822q, new C0663n0(appDatabase, (Continuation) null, new C0663n0(c0080h, fPTModel, null, 2))) != enumC9174a) {
                                r13 = r12;
                                j12 = jMin;
                                AbstractC4012c.m11453e("TGSDataSource", "Created and cached new FPT (expires at: " + j11 + ", local expires at: " + j12 + ")");
                                z9 = true;
                                r5 = r13;
                            }
                        }
                        return enumC9174a;
                    }
                    AbstractC4012c.m11454f("TGSDataSource", "Discarding FPT save; session no longer valid", null);
                    z9 = false;
                    r5 = r11;
                    Boolean boolValueOf4 = Boolean.valueOf(z9);
                    r5.mo14315d(null);
                    return boolValueOf4;
                }
                C7414b c7414b2 = c6822q.f29706X;
                function2 = (Function1) c6822q.f29704Q;
                Long l17 = (Long) c6822q.f29703M;
                bArr5 = c6822q.f29702L;
                byte[] bArr14 = c6822q.f29701H;
                publicMetadata2 = c6822q.f29713s;
                bArr6 = c6822q.f29710f;
                c6815m0 = (C6815m0) c6822q.f29709e;
                AbstractC11267qe.m20542b(obj);
                l12 = l17;
                bArr4 = bArr14;
                r1 = c7414b2;
                c6822q.f29709e = c6815m0;
                c6822q.f29710f = bArr6;
                c6822q.f29713s = publicMetadata2;
                c6822q.f29701H = bArr4;
                c6822q.f29702L = bArr5;
                c6822q.f29703M = l12;
                c6822q.f29704Q = r1;
                c6822q.f29706X = null;
                c6822q.f29712i2 = 2;
                Object objInvoke = function2.invoke(c6822q);
                if (objInvoke != enumC9174a) {
                    r11 = r1;
                    obj = objInvoke;
                    byte[] bArr15 = bArr6;
                    bArr7 = bArr4;
                    bArr8 = bArr15;
                    bArr9 = bArr5;
                    c6815m1 = c6815m0;
                    publicMetadata3 = publicMetadata2;
                    if (((Boolean) obj).booleanValue()) {
                        AbstractC4012c.m11454f("TGSDataSource", "Discarding FPT save; session no longer valid", null);
                        z9 = false;
                        r5 = r11;
                    } else {
                        jM10764w = publicMetadata3.getExpiresAtSeconds().m10764w();
                        if (l12 != null) {
                            jMin = Math.min(jM10764w, l12.longValue());
                        } else {
                            jMin = jM10764w;
                        }
                        C4206c c4206c2 = c6815m1.f29662b;
                        c6822q.f29709e = c6815m1;
                        c6822q.f29710f = bArr8;
                        c6822q.f29713s = publicMetadata3;
                        c6822q.f29701H = bArr7;
                        c6822q.f29702L = bArr9;
                        c6822q.f29703M = r11;
                        c6822q.f29704Q = null;
                        c6822q.f29707Y = jM10764w;
                        c6822q.f29708Z = jMin;
                        c6822q.f29712i2 = 3;
                        objM11601G = c4206c2.m11601G(c6822q);
                        if (objM11601G == enumC9174a) {
                            obj = objM11601G;
                            bArr10 = bArr9;
                            publicMetadata4 = publicMetadata3;
                            j11 = jM10764w;
                            r12 = r11;
                            lTTModel = (LTTModel) obj;
                            if (lTTModel != null) {
                                bArr11 = bArr10;
                                Long l18 = new Long(lTTModel.getId());
                                if (l18.longValue() > 0) {
                                }
                                c0080h = c6815m1.f29663c;
                                fPTModel = new FPTModel(AbstractC12345cd.m21879b(bArr8), publicMetadata4, new Long(jMin), AbstractC12345cd.m21879b(bArr7), AbstractC12345cd.m21879b(bArr11), l14);
                                c6822q.f29709e = r12;
                                c6822q.f29710f = null;
                                c6822q.f29713s = null;
                                c6822q.f29701H = null;
                                c6822q.f29702L = null;
                                c6822q.f29703M = null;
                                c6822q.f29707Y = j11;
                                c6822q.f29708Z = jMin;
                                c6822q.f29712i2 = 4;
                                appDatabase = (AppDatabase) c0080h.f203c;
                                if (AbstractC6161j.m13954b(appDatabase, c6822q, new C0663n0(appDatabase, (Continuation) null, new C0663n0(c0080h, fPTModel, null, 2))) != enumC9174a) {
                                    r13 = r12;
                                    j12 = jMin;
                                    AbstractC4012c.m11453e("TGSDataSource", "Created and cached new FPT (expires at: " + j11 + ", local expires at: " + j12 + ")");
                                    z9 = true;
                                    r5 = r13;
                                }
                            } else {
                                bArr11 = bArr10;
                            }
                            c0080h = c6815m1.f29663c;
                            fPTModel = new FPTModel(AbstractC12345cd.m21879b(bArr8), publicMetadata4, new Long(jMin), AbstractC12345cd.m21879b(bArr7), AbstractC12345cd.m21879b(bArr11), l14);
                            c6822q.f29709e = r12;
                            c6822q.f29710f = null;
                            c6822q.f29713s = null;
                            c6822q.f29701H = null;
                            c6822q.f29702L = null;
                            c6822q.f29703M = null;
                            c6822q.f29707Y = j11;
                            c6822q.f29708Z = jMin;
                            c6822q.f29712i2 = 4;
                            appDatabase = (AppDatabase) c0080h.f203c;
                            if (AbstractC6161j.m13954b(appDatabase, c6822q, new C0663n0(appDatabase, (Continuation) null, new C0663n0(c0080h, fPTModel, null, 2))) != enumC9174a) {
                                r13 = r12;
                                j12 = jMin;
                                AbstractC4012c.m11453e("TGSDataSource", "Created and cached new FPT (expires at: " + j11 + ", local expires at: " + j12 + ")");
                                z9 = true;
                                r5 = r13;
                            }
                        }
                    }
                    Boolean boolValueOf5 = Boolean.valueOf(z9);
                    r5.mo14315d(null);
                    return boolValueOf5;
                }
                return enumC9174a;
            } catch (Throwable th3) {
                th = th3;
                r1.mo14315d(null);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            r5 = r14;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0058, code lost:
    
        if (r7 == r1) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v5, types: [my.b] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX INFO: renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15010t(AbstractC9529c abstractC9529c) {
        C6791a0 c6791a0;
        ?? r11;
        if (abstractC9529c instanceof C6791a0) {
            c6791a0 = (C6791a0) abstractC9529c;
            int i11 = c6791a0.f29545H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6791a0.f29545H = i11 - Integer.MIN_VALUE;
            } else {
                c6791a0 = new C6791a0(this, abstractC9529c);
            }
        } else {
            c6791a0 = new C6791a0(this, abstractC9529c);
        }
        Object objM15016z = c6791a0.f29547f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6791a0.f29545H;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(objM15016z);
                if (this.f29666f.m15945f()) {
                    c6791a0.f29546e = this;
                    c6791a0.f29545H = 2;
                    objM15016z = m15016z(c6791a0);
                    this = this;
                } else {
                    c6791a0.f29545H = 1;
                    Object objM15016z2 = m15016z(c6791a0);
                    if (objM15016z2 != enumC9174a) {
                        return objM15016z2;
                    }
                }
                return enumC9174a;
            }
            if (i12 == 1) {
                AbstractC11267qe.m20542b(objM15016z);
                return objM15016z;
            }
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C6815m0 c6815m0 = c6791a0.f29546e;
            AbstractC11267qe.m20542b(objM15016z);
            r11 = c6815m0;
            this = r11.f29666f;
            this.mo14315d(null);
            return objM15016z;
        } catch (Throwable th2) {
            this.f29666f.mo14315d(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0278  */
    /* JADX WARN: Code duplicated, block: B:101:0x029d  */
    /* JADX WARN: Code duplicated, block: B:103:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:106:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:108:0x0308 A[PHI: r3
      0x0308: PHI (r3v3 ru.a) = (r3v0 ru.a), (r3v0 ru.a), (r3v0 ru.a), (r3v2 ru.a), (r3v4 ru.a) binds: [B:33:0x00e3, B:38:0x0106, B:56:0x016c, B:64:0x01b4, B:107:0x0306] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:109:0x0309 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x0115  */
    /* JADX WARN: Code duplicated, block: B:48:0x012c A[Catch: all -> 0x006c, TryCatch #1 {all -> 0x006c, blocks: (B:20:0x005b, B:26:0x0085, B:58:0x017c, B:60:0x0180, B:62:0x0189, B:29:0x00a6, B:40:0x0111, B:43:0x0117, B:46:0x011e, B:48:0x012c, B:50:0x0136, B:54:0x0143, B:36:0x00e8), top: B:116:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0134  */
    /* JADX WARN: Code duplicated, block: B:54:0x0143 A[Catch: all -> 0x006c, TryCatch #1 {all -> 0x006c, blocks: (B:20:0x005b, B:26:0x0085, B:58:0x017c, B:60:0x0180, B:62:0x0189, B:29:0x00a6, B:40:0x0111, B:43:0x0117, B:46:0x011e, B:48:0x012c, B:50:0x0136, B:54:0x0143, B:36:0x00e8), top: B:116:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x016c  */
    /* JADX WARN: Code duplicated, block: B:57:0x016e  */
    /* JADX WARN: Code duplicated, block: B:60:0x0180 A[Catch: all -> 0x006c, TryCatch #1 {all -> 0x006c, blocks: (B:20:0x005b, B:26:0x0085, B:58:0x017c, B:60:0x0180, B:62:0x0189, B:29:0x00a6, B:40:0x0111, B:43:0x0117, B:46:0x011e, B:48:0x012c, B:50:0x0136, B:54:0x0143, B:36:0x00e8), top: B:116:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0187  */
    /* JADX WARN: Code duplicated, block: B:66:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:69:0x01c4 A[Catch: all -> 0x01cb, TryCatch #0 {all -> 0x01cb, blocks: (B:67:0x01c0, B:69:0x01c4, B:73:0x01d0, B:75:0x01d9, B:78:0x01e8, B:85:0x021c, B:94:0x025c, B:81:0x0208, B:77:0x01df), top: B:114:0x01c0 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:77:0x01df A[Catch: all -> 0x01cb, TryCatch #0 {all -> 0x01cb, blocks: (B:67:0x01c0, B:69:0x01c4, B:73:0x01d0, B:75:0x01d9, B:78:0x01e8, B:85:0x021c, B:94:0x025c, B:81:0x0208, B:77:0x01df), top: B:114:0x01c0 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:87:0x024c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:89:0x0251  */
    /* JADX WARN: Code duplicated, block: B:91:0x0255 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:93:0x025a  */
    /* JADX WARN: Code duplicated, block: B:98:0x0270  */
    /* JADX WARN: Instruction removed from duplicated block: B:100:0x0278, please report this as an issue */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x030c: MOVE (r15 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]), block:B:111:0x030c */
    /* JADX INFO: renamed from: u */
    public final Object m15011u(byte[] bArr, PublicMetadata publicMetadata, Function0 function0, AbstractC9529c abstractC9529c) throws Throwable {
        C6793b0 c6793b0;
        Mutex mutex;
        Mutex mutex2;
        long j11;
        byte[] bArr2;
        PublicMetadata publicMetadata2;
        Function0 function1;
        Mutex mutex3;
        C6815m0 c6815m0;
        byte[] bArr3;
        Function0 function2;
        PublicMetadata publicMetadata3;
        long j12;
        FPTModel fPTModel;
        PublicMetadata publicMetadata4;
        long jM10764w;
        Long ttlInSeconds;
        long jLongValue;
        C6815m0 c6815m1;
        byte[] bArr4;
        Function0 function3;
        Object objM10192b;
        FPTModel fPTModel2;
        PublicMetadata publicMetadata5;
        C6815m0 c6815m2;
        long j13;
        long j14;
        long j15;
        Function0 function4;
        byte[] bArr5;
        C6795c0 c6795c0;
        TokenValidationPolicyModel tokenValidationPolicyModel;
        long validitySeconds;
        Function0 function5;
        long j16;
        long j17;
        long j18;
        Function0 function6;
        long j19;
        Object objM15007m;
        long j21;
        long j22;
        TokenValidationPolicyModel tokenValidationPolicyModel2;
        long validitySeconds2;
        RenewalWindow renewalWindow;
        boolean z9;
        boolean z11;
        boolean z12;
        C6815m0 c6815m3 = this;
        if (abstractC9529c instanceof C6793b0) {
            c6793b0 = (C6793b0) abstractC9529c;
            int i11 = c6793b0.f29565j2;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6793b0.f29565j2 = i11 - Integer.MIN_VALUE;
            } else {
                c6793b0 = new C6793b0(c6815m3, abstractC9529c);
            }
        } else {
            c6793b0 = new C6793b0(c6815m3, abstractC9529c);
        }
        Object objM10192b2 = c6793b0.f29563h2;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6793b0.f29565j2;
        try {
            if (i12 == 0) {
                j11 = 0;
                AbstractC11267qe.m20542b(objM10192b2);
                c6793b0.f29561e = c6815m3;
                bArr2 = bArr;
                c6793b0.f29562f = bArr2;
                publicMetadata2 = publicMetadata;
                c6793b0.f29566s = publicMetadata2;
                function1 = function0;
                c6793b0.f29553H = function1;
                C7414b c7414b = c6815m3.f29666f;
                c6793b0.f29554L = c7414b;
                c6793b0.f29565j2 = 1;
                if (c7414b.mo14314a(c6793b0) != enumC9174a) {
                    mutex3 = c7414b;
                }
                return enumC9174a;
            }
            try {
                if (i12 == 1) {
                    j11 = 0;
                    Mutex mutex4 = c6793b0.f29554L;
                    Function0 function7 = c6793b0.f29553H;
                    PublicMetadata publicMetadata6 = c6793b0.f29566s;
                    byte[] bArr6 = c6793b0.f29562f;
                    C6815m0 c6815m4 = c6793b0.f29561e;
                    AbstractC11267qe.m20542b(objM10192b2);
                    function1 = function7;
                    publicMetadata2 = publicMetadata6;
                    mutex3 = mutex4;
                    bArr2 = bArr6;
                    c6815m3 = c6815m4;
                } else {
                    if (i12 == 2) {
                        j11 = 0;
                        j12 = c6793b0.f29558X;
                        mutex3 = c6793b0.f29554L;
                        function2 = c6793b0.f29553H;
                        publicMetadata3 = c6793b0.f29566s;
                        byte[] bArr7 = c6793b0.f29562f;
                        C6815m0 c6815m5 = c6793b0.f29561e;
                        AbstractC11267qe.m20542b(objM10192b2);
                        c6815m0 = c6815m5;
                        bArr3 = bArr7;
                        fPTModel = (FPTModel) objM10192b2;
                        if (fPTModel == null && (publicMetadata4 = fPTModel.getPublicMetadata()) != null) {
                            jM10764w = publicMetadata4.getExpiresAtSeconds().m10764w();
                            ttlInSeconds = fPTModel.getTtlInSeconds();
                            if (ttlInSeconds != null) {
                                jLongValue = ttlInSeconds.longValue();
                            } else {
                                jLongValue = jM10764w;
                            }
                            if (jLongValue > j12 + 30) {
                                C3397t0 c3397t0 = c6815m0.f29661a;
                                c6793b0.f29561e = c6815m0;
                                c6815m1 = c6815m0;
                                bArr4 = bArr3;
                                c6793b0.f29562f = bArr4;
                                c6793b0.f29566s = publicMetadata3;
                                c6793b0.f29553H = function2;
                                c6793b0.f29554L = mutex3;
                                c6793b0.f29555M = publicMetadata4;
                                c6793b0.f29556Q = fPTModel;
                                c6793b0.f29558X = j12;
                                c6793b0.f29559Y = jM10764w;
                                c6793b0.f29560Z = jLongValue;
                                function3 = function2;
                                c6793b0.f29565j2 = 3;
                                objM10192b = c3397t0.m10192b(ProactiveRenewalPolicy.TOKEN_OTT, c6793b0);
                                if (objM10192b == enumC9174a) {
                                    objM10192b2 = objM10192b;
                                    fPTModel2 = fPTModel;
                                    publicMetadata5 = publicMetadata3;
                                    c6815m2 = c6815m1;
                                    j13 = j12;
                                    j14 = jLongValue;
                                    j15 = jM10764w;
                                    function4 = function3;
                                    tokenValidationPolicyModel = (TokenValidationPolicyModel) objM10192b2;
                                    if (tokenValidationPolicyModel != null) {
                                        validitySeconds = tokenValidationPolicyModel.getValiditySeconds();
                                    } else {
                                        validitySeconds = j11;
                                    }
                                    C3397t0 c3397t1 = c6815m2.f29661a;
                                    c6793b0.f29561e = c6815m2;
                                    c6793b0.f29562f = bArr4;
                                    c6793b0.f29566s = publicMetadata5;
                                    c6793b0.f29553H = function4;
                                    c6793b0.f29554L = mutex3;
                                    c6793b0.f29555M = publicMetadata4;
                                    c6793b0.f29556Q = fPTModel2;
                                    c6793b0.f29558X = j13;
                                    c6793b0.f29559Y = j15;
                                    c6793b0.f29560Z = j14;
                                    function5 = function4;
                                    j16 = j14;
                                    j17 = validitySeconds;
                                    c6793b0.f29557V1 = j17;
                                    c6793b0.f29565j2 = 4;
                                    objM10192b2 = c3397t1.m10192b(ProactiveRenewalPolicy.TOKEN_FPT, c6793b0);
                                    enumC9174a = enumC9174a;
                                    if (objM10192b2 != enumC9174a) {
                                        j18 = j17;
                                        function6 = function5;
                                        j19 = j16;
                                    }
                                }
                            }
                            return enumC9174a;
                        }
                        bArr3 = bArr3;
                        bArr5 = bArr3;
                        c6795c0 = null;
                        mutex3.mo14315d(null);
                        if (c6795c0 != null) {
                            AbstractC4012c.m11453e("TGSDataSource", "FPT cache expired or invalid. Creating new FPT via IssueFraudChallenge.");
                            c6793b0.f29561e = null;
                            c6793b0.f29562f = null;
                            c6793b0.f29566s = null;
                            c6793b0.f29553H = null;
                            c6793b0.f29554L = null;
                            c6793b0.f29555M = null;
                            c6793b0.f29556Q = null;
                            c6793b0.f29565j2 = 5;
                            objM15007m = c6815m0.m15007m(bArr5, publicMetadata3, function2, c6793b0);
                            if (objM15007m == enumC9174a) {
                                return enumC9174a;
                            }
                            return objM15007m;
                        }
                        long j23 = c6795c0.f29575f;
                        j21 = c6795c0.f29576g;
                        if (c6795c0.f29577h) {
                            AbstractC4012c.m11453e("TGSDataSource", "FPT past proactive renewal deadline (local expires at: " + j21 + "). Triggering background refresh; reusing still-valid cached FPT.");
                            AbstractC0878d0.m2345C(c6815m0.f29667g, null, null, new C0548l0(c6815m0, function2, null, 29), 3);
                        } else if (c6795c0.f29578i) {
                            AbstractC4012c.m11453e("TGSDataSource", "FPT past proactive deadline but local TTL bound by LTT; skipping background FPT refresh (defer to LTT)");
                        }
                        StringBuilder sbM169u = AbstractC0073a.m169u(j23, "Reusing cached FPT (expires at: ", ", local expires at: ");
                        sbM169u.append(j21);
                        sbM169u.append(")");
                        AbstractC4012c.m11453e("TGSDataSource", sbM169u.toString());
                        byte[] bArrM21878a = AbstractC12345cd.m21878a(c6795c0.f29570a);
                        String str = c6795c0.f29571b;
                        C3517x1 c3517x1M10761x = C3520y1.m10761x();
                        c3517x1M10761x.m10753f(j23);
                        return new C6825s(bArrM21878a, new PublicMetadata(str, (C3520y1) c3517x1M10761x.m10466a(), c6795c0.f29572c), AbstractC12345cd.m21878a(c6795c0.f29573d), AbstractC12345cd.m21878a(c6795c0.f29574e));
                    }
                    if (i12 == 3) {
                        j11 = 0;
                        long j24 = c6793b0.f29560Z;
                        long j25 = c6793b0.f29559Y;
                        long j26 = c6793b0.f29558X;
                        fPTModel2 = c6793b0.f29556Q;
                        PublicMetadata publicMetadata7 = c6793b0.f29555M;
                        mutex3 = c6793b0.f29554L;
                        Function0 function8 = c6793b0.f29553H;
                        PublicMetadata publicMetadata8 = c6793b0.f29566s;
                        byte[] bArr8 = c6793b0.f29562f;
                        C6815m0 c6815m6 = c6793b0.f29561e;
                        AbstractC11267qe.m20542b(objM10192b2);
                        c6815m2 = c6815m6;
                        j15 = j25;
                        j14 = j24;
                        function4 = function8;
                        publicMetadata4 = publicMetadata7;
                        bArr4 = bArr8;
                        publicMetadata5 = publicMetadata8;
                        j13 = j26;
                        tokenValidationPolicyModel = (TokenValidationPolicyModel) objM10192b2;
                        if (tokenValidationPolicyModel != null) {
                            validitySeconds = tokenValidationPolicyModel.getValiditySeconds();
                        } else {
                            validitySeconds = j11;
                        }
                        C3397t0 c3397t2 = c6815m2.f29661a;
                        c6793b0.f29561e = c6815m2;
                        c6793b0.f29562f = bArr4;
                        c6793b0.f29566s = publicMetadata5;
                        c6793b0.f29553H = function4;
                        c6793b0.f29554L = mutex3;
                        c6793b0.f29555M = publicMetadata4;
                        c6793b0.f29556Q = fPTModel2;
                        c6793b0.f29558X = j13;
                        c6793b0.f29559Y = j15;
                        c6793b0.f29560Z = j14;
                        function5 = function4;
                        j16 = j14;
                        j17 = validitySeconds;
                        c6793b0.f29557V1 = j17;
                        c6793b0.f29565j2 = 4;
                        objM10192b2 = c3397t2.m10192b(ProactiveRenewalPolicy.TOKEN_FPT, c6793b0);
                        enumC9174a = enumC9174a;
                        if (objM10192b2 != enumC9174a) {
                            j18 = j17;
                            function6 = function5;
                            j19 = j16;
                        }
                        return enumC9174a;
                    }
                    if (i12 != 4) {
                        if (i12 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC11267qe.m20542b(objM10192b2);
                        return objM10192b2;
                    }
                    long j27 = c6793b0.f29557V1;
                    j19 = c6793b0.f29560Z;
                    j15 = c6793b0.f29559Y;
                    j13 = c6793b0.f29558X;
                    fPTModel2 = c6793b0.f29556Q;
                    publicMetadata4 = c6793b0.f29555M;
                    mutex3 = c6793b0.f29554L;
                    function6 = c6793b0.f29553H;
                    j11 = 0;
                    publicMetadata5 = c6793b0.f29566s;
                    bArr4 = c6793b0.f29562f;
                    c6815m2 = c6793b0.f29561e;
                    AbstractC11267qe.m20542b(objM10192b2);
                    j18 = j27;
                }
                tokenValidationPolicyModel2 = (TokenValidationPolicyModel) objM10192b2;
                if (tokenValidationPolicyModel2 != null) {
                    validitySeconds2 = tokenValidationPolicyModel2.getValiditySeconds();
                } else {
                    validitySeconds2 = j11;
                }
                ProactiveRenewalPolicy proactiveRenewalPolicy = ProactiveRenewalPolicy.INSTANCE;
                Long l11 = new Long(j19);
                if (tokenValidationPolicyModel2 != null || (renewalWindow = tokenValidationPolicyModel2.getRenewalWindow()) == null) {
                    RenewalWindow.INSTANCE.getClass();
                    renewalWindow = RenewalWindow.DISABLED;
                }
                String jitterSeed = c6815m0.m15013w();
                proactiveRenewalPolicy.getClass();
                AbstractC6405j.m14278f(renewalWindow, "renewalWindow");
                AbstractC6405j.m14278f(jitterSeed, "jitterSeed");
                z9 = l11.longValue() - j22 <= j11 || j22 >= ProactiveRenewalPolicy.m10262a(l11.longValue(), j18, j22, validitySeconds2, renewalWindow, jitterSeed, ProactiveRenewalPolicy.TOKEN_FPT);
                boolean zM10266e = ProactiveRenewalPolicy.m10266e(j19, new Long(publicMetadata.getExpiresAtSeconds().m10764w()), validitySeconds2, j22);
                long j28 = j19;
                String fpt = fPTModel2.getFpt();
                String tokenValidationPolicyId = publicMetadata.getTokenValidationPolicyId();
                String appId = publicMetadata.getAppId();
                String challengeKeyId = fPTModel2.getChallengeKeyId();
                String fraudNonce = fPTModel2.getFraudNonce();
                if (z9 || !zM10266e) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (z9 || zM10266e) {
                    z12 = false;
                } else {
                    z12 = true;
                }
                function2 = function6;
                bArr5 = bArr;
                c6815m0 = c6815m0;
                mutex3 = mutex2;
                c6795c0 = new C6795c0(fpt, tokenValidationPolicyId, appId, challengeKeyId, fraudNonce, j, j28, z11, z12);
                publicMetadata3 = publicMetadata;
                mutex3.mo14315d(null);
                if (c6795c0 != null) {
                    AbstractC4012c.m11453e("TGSDataSource", "FPT cache expired or invalid. Creating new FPT via IssueFraudChallenge.");
                    c6793b0.f29561e = null;
                    c6793b0.f29562f = null;
                    c6793b0.f29566s = null;
                    c6793b0.f29553H = null;
                    c6793b0.f29554L = null;
                    c6793b0.f29555M = null;
                    c6793b0.f29556Q = null;
                    c6793b0.f29565j2 = 5;
                    objM15007m = c6815m0.m15007m(bArr5, publicMetadata3, function2, c6793b0);
                    if (objM15007m == enumC9174a) {
                        return enumC9174a;
                    }
                    return objM15007m;
                }
                long j29 = c6795c0.f29575f;
                j21 = c6795c0.f29576g;
                if (c6795c0.f29577h) {
                    AbstractC4012c.m11453e("TGSDataSource", "FPT past proactive renewal deadline (local expires at: " + j21 + "). Triggering background refresh; reusing still-valid cached FPT.");
                    AbstractC0878d0.m2345C(c6815m0.f29667g, null, null, new C0548l0(c6815m0, function2, null, 29), 3);
                } else if (c6795c0.f29578i) {
                    AbstractC4012c.m11453e("TGSDataSource", "FPT past proactive deadline but local TTL bound by LTT; skipping background FPT refresh (defer to LTT)");
                }
                StringBuilder sbM169u2 = AbstractC0073a.m169u(j29, "Reusing cached FPT (expires at: ", ", local expires at: ");
                sbM169u2.append(j21);
                sbM169u2.append(")");
                AbstractC4012c.m11453e("TGSDataSource", sbM169u2.toString());
                byte[] bArrM21878a2 = AbstractC12345cd.m21878a(c6795c0.f29570a);
                String str2 = c6795c0.f29571b;
                C3517x1 c3517x1M10761x2 = C3520y1.m10761x();
                c3517x1M10761x2.m10753f(j29);
                return new C6825s(bArrM21878a2, new PublicMetadata(str2, (C3520y1) c3517x1M10761x2.m10466a(), c6795c0.f29572c), AbstractC12345cd.m21878a(c6795c0.f29573d), AbstractC12345cd.m21878a(c6795c0.f29574e));
            } catch (Throwable th2) {
                th = th2;
                mutex2.mo14315d(null);
                throw th;
            }
            long j31 = j15;
            j22 = j13;
            PublicMetadata publicMetadata9 = publicMetadata5;
            byte[] bArr9 = bArr4;
            PublicMetadata publicMetadata10 = publicMetadata4;
            mutex2 = mutex3;
            C6815m0 c6815m7 = c6815m2;
            long epochSecond = Instant.now().getEpochSecond();
            C0080h c0080h = c6815m3.f29663c;
            c6793b0.f29561e = c6815m3;
            c6793b0.f29562f = bArr2;
            c6793b0.f29566s = publicMetadata2;
            c6793b0.f29553H = function1;
            c6793b0.f29554L = mutex3;
            c6793b0.f29558X = epochSecond;
            c6793b0.f29565j2 = 2;
            Object objM285u = c0080h.m285u(c6793b0);
            if (objM285u != enumC9174a) {
                c6815m0 = c6815m3;
                bArr3 = bArr2;
                function2 = function1;
                objM10192b2 = objM285u;
                publicMetadata3 = publicMetadata2;
                j12 = epochSecond;
                fPTModel = (FPTModel) objM10192b2;
                if (fPTModel == null) {
                    bArr3 = bArr3;
                    bArr5 = bArr3;
                    c6795c0 = null;
                    mutex3.mo14315d(null);
                    if (c6795c0 != null) {
                        long j210 = c6795c0.f29575f;
                        j21 = c6795c0.f29576g;
                        if (c6795c0.f29577h) {
                            AbstractC4012c.m11453e("TGSDataSource", "FPT past proactive renewal deadline (local expires at: " + j21 + "). Triggering background refresh; reusing still-valid cached FPT.");
                            AbstractC0878d0.m2345C(c6815m0.f29667g, null, null, new C0548l0(c6815m0, function2, null, 29), 3);
                        } else if (c6795c0.f29578i) {
                            AbstractC4012c.m11453e("TGSDataSource", "FPT past proactive deadline but local TTL bound by LTT; skipping background FPT refresh (defer to LTT)");
                        }
                        StringBuilder sbM169u3 = AbstractC0073a.m169u(j210, "Reusing cached FPT (expires at: ", ", local expires at: ");
                        sbM169u3.append(j21);
                        sbM169u3.append(")");
                        AbstractC4012c.m11453e("TGSDataSource", sbM169u3.toString());
                        byte[] bArrM21878a3 = AbstractC12345cd.m21878a(c6795c0.f29570a);
                        String str3 = c6795c0.f29571b;
                        C3517x1 c3517x1M10761x3 = C3520y1.m10761x();
                        c3517x1M10761x3.m10753f(j210);
                        return new C6825s(bArrM21878a3, new PublicMetadata(str3, (C3520y1) c3517x1M10761x3.m10466a(), c6795c0.f29572c), AbstractC12345cd.m21878a(c6795c0.f29573d), AbstractC12345cd.m21878a(c6795c0.f29574e));
                    }
                    AbstractC4012c.m11453e("TGSDataSource", "FPT cache expired or invalid. Creating new FPT via IssueFraudChallenge.");
                    c6793b0.f29561e = null;
                    c6793b0.f29562f = null;
                    c6793b0.f29566s = null;
                    c6793b0.f29553H = null;
                    c6793b0.f29554L = null;
                    c6793b0.f29555M = null;
                    c6793b0.f29556Q = null;
                    c6793b0.f29565j2 = 5;
                    objM15007m = c6815m0.m15007m(bArr5, publicMetadata3, function2, c6793b0);
                    if (objM15007m == enumC9174a) {
                        return objM15007m;
                    }
                } else {
                    jM10764w = publicMetadata4.getExpiresAtSeconds().m10764w();
                    ttlInSeconds = fPTModel.getTtlInSeconds();
                    if (ttlInSeconds != null) {
                        jLongValue = ttlInSeconds.longValue();
                    } else {
                        jLongValue = jM10764w;
                    }
                    if (jLongValue > j12 + 30) {
                        bArr5 = bArr3;
                        c6795c0 = null;
                        mutex3.mo14315d(null);
                        if (c6795c0 != null) {
                            long j211 = c6795c0.f29575f;
                            j21 = c6795c0.f29576g;
                            if (c6795c0.f29577h) {
                                AbstractC4012c.m11453e("TGSDataSource", "FPT past proactive renewal deadline (local expires at: " + j21 + "). Triggering background refresh; reusing still-valid cached FPT.");
                                AbstractC0878d0.m2345C(c6815m0.f29667g, null, null, new C0548l0(c6815m0, function2, null, 29), 3);
                            } else if (c6795c0.f29578i) {
                                AbstractC4012c.m11453e("TGSDataSource", "FPT past proactive deadline but local TTL bound by LTT; skipping background FPT refresh (defer to LTT)");
                            }
                            StringBuilder sbM169u4 = AbstractC0073a.m169u(j211, "Reusing cached FPT (expires at: ", ", local expires at: ");
                            sbM169u4.append(j21);
                            sbM169u4.append(")");
                            AbstractC4012c.m11453e("TGSDataSource", sbM169u4.toString());
                            byte[] bArrM21878a4 = AbstractC12345cd.m21878a(c6795c0.f29570a);
                            String str4 = c6795c0.f29571b;
                            C3517x1 c3517x1M10761x4 = C3520y1.m10761x();
                            c3517x1M10761x4.m10753f(j211);
                            return new C6825s(bArrM21878a4, new PublicMetadata(str4, (C3520y1) c3517x1M10761x4.m10466a(), c6795c0.f29572c), AbstractC12345cd.m21878a(c6795c0.f29573d), AbstractC12345cd.m21878a(c6795c0.f29574e));
                        }
                        AbstractC4012c.m11453e("TGSDataSource", "FPT cache expired or invalid. Creating new FPT via IssueFraudChallenge.");
                        c6793b0.f29561e = null;
                        c6793b0.f29562f = null;
                        c6793b0.f29566s = null;
                        c6793b0.f29553H = null;
                        c6793b0.f29554L = null;
                        c6793b0.f29555M = null;
                        c6793b0.f29556Q = null;
                        c6793b0.f29565j2 = 5;
                        objM15007m = c6815m0.m15007m(bArr5, publicMetadata3, function2, c6793b0);
                        if (objM15007m == enumC9174a) {
                            return objM15007m;
                        }
                    } else {
                        C3397t0 c3397t3 = c6815m0.f29661a;
                        c6793b0.f29561e = c6815m0;
                        c6815m1 = c6815m0;
                        bArr4 = bArr3;
                        c6793b0.f29562f = bArr4;
                        c6793b0.f29566s = publicMetadata3;
                        c6793b0.f29553H = function2;
                        c6793b0.f29554L = mutex3;
                        c6793b0.f29555M = publicMetadata4;
                        c6793b0.f29556Q = fPTModel;
                        c6793b0.f29558X = j12;
                        c6793b0.f29559Y = jM10764w;
                        c6793b0.f29560Z = jLongValue;
                        function3 = function2;
                        c6793b0.f29565j2 = 3;
                        objM10192b = c3397t3.m10192b(ProactiveRenewalPolicy.TOKEN_OTT, c6793b0);
                        if (objM10192b == enumC9174a) {
                            objM10192b2 = objM10192b;
                            fPTModel2 = fPTModel;
                            publicMetadata5 = publicMetadata3;
                            c6815m2 = c6815m1;
                            j13 = j12;
                            j14 = jLongValue;
                            j15 = jM10764w;
                            function4 = function3;
                            tokenValidationPolicyModel = (TokenValidationPolicyModel) objM10192b2;
                            if (tokenValidationPolicyModel != null) {
                                validitySeconds = tokenValidationPolicyModel.getValiditySeconds();
                            } else {
                                validitySeconds = j11;
                            }
                            C3397t0 c3397t4 = c6815m2.f29661a;
                            c6793b0.f29561e = c6815m2;
                            c6793b0.f29562f = bArr4;
                            c6793b0.f29566s = publicMetadata5;
                            c6793b0.f29553H = function4;
                            c6793b0.f29554L = mutex3;
                            c6793b0.f29555M = publicMetadata4;
                            c6793b0.f29556Q = fPTModel2;
                            c6793b0.f29558X = j13;
                            c6793b0.f29559Y = j15;
                            c6793b0.f29560Z = j14;
                            function5 = function4;
                            j16 = j14;
                            j17 = validitySeconds;
                            c6793b0.f29557V1 = j17;
                            c6793b0.f29565j2 = 4;
                            objM10192b2 = c3397t4.m10192b(ProactiveRenewalPolicy.TOKEN_FPT, c6793b0);
                            enumC9174a = enumC9174a;
                            if (objM10192b2 != enumC9174a) {
                                j18 = j17;
                                function6 = function5;
                                j19 = j16;
                                long j32 = j15;
                                j22 = j13;
                                PublicMetadata publicMetadata11 = publicMetadata5;
                                byte[] bArr10 = bArr4;
                                PublicMetadata publicMetadata12 = publicMetadata4;
                                mutex2 = mutex3;
                                C6815m0 c6815m8 = c6815m2;
                                tokenValidationPolicyModel2 = (TokenValidationPolicyModel) objM10192b2;
                                if (tokenValidationPolicyModel2 != null) {
                                    validitySeconds2 = tokenValidationPolicyModel2.getValiditySeconds();
                                } else {
                                    validitySeconds2 = j11;
                                }
                                ProactiveRenewalPolicy proactiveRenewalPolicy2 = ProactiveRenewalPolicy.INSTANCE;
                                Long l12 = new Long(j19);
                                if (tokenValidationPolicyModel2 != null) {
                                    RenewalWindow.INSTANCE.getClass();
                                    renewalWindow = RenewalWindow.DISABLED;
                                } else {
                                    RenewalWindow.INSTANCE.getClass();
                                    renewalWindow = RenewalWindow.DISABLED;
                                }
                                String jitterSeed2 = c6815m8.m15013w();
                                proactiveRenewalPolicy2.getClass();
                                AbstractC6405j.m14278f(renewalWindow, "renewalWindow");
                                AbstractC6405j.m14278f(jitterSeed2, "jitterSeed");
                                if (l12.longValue() - j22 <= j11) {
                                    boolean zM10266e2 = ProactiveRenewalPolicy.m10266e(j19, new Long(publicMetadata11.getExpiresAtSeconds().m10764w()), validitySeconds2, j22);
                                    long j212 = j19;
                                    String fpt2 = fPTModel2.getFpt();
                                    String tokenValidationPolicyId2 = publicMetadata12.getTokenValidationPolicyId();
                                    String appId2 = publicMetadata12.getAppId();
                                    String challengeKeyId2 = fPTModel2.getChallengeKeyId();
                                    String fraudNonce2 = fPTModel2.getFraudNonce();
                                    if (z9) {
                                        z11 = false;
                                    } else {
                                        z11 = false;
                                    }
                                    if (z9) {
                                        z12 = false;
                                    } else {
                                        z12 = false;
                                    }
                                    function2 = function6;
                                    bArr5 = bArr10;
                                    c6815m0 = c6815m8;
                                    mutex3 = mutex2;
                                    c6795c0 = new C6795c0(fpt2, tokenValidationPolicyId2, appId2, challengeKeyId2, fraudNonce2, j32, j212, z11, z12);
                                    publicMetadata3 = publicMetadata11;
                                    mutex3.mo14315d(null);
                                    if (c6795c0 != null) {
                                        long j213 = c6795c0.f29575f;
                                        j21 = c6795c0.f29576g;
                                        if (c6795c0.f29577h) {
                                            AbstractC4012c.m11453e("TGSDataSource", "FPT past proactive renewal deadline (local expires at: " + j21 + "). Triggering background refresh; reusing still-valid cached FPT.");
                                            AbstractC0878d0.m2345C(c6815m0.f29667g, null, null, new C0548l0(c6815m0, function2, null, 29), 3);
                                        } else if (c6795c0.f29578i) {
                                            AbstractC4012c.m11453e("TGSDataSource", "FPT past proactive deadline but local TTL bound by LTT; skipping background FPT refresh (defer to LTT)");
                                        }
                                        StringBuilder sbM169u5 = AbstractC0073a.m169u(j213, "Reusing cached FPT (expires at: ", ", local expires at: ");
                                        sbM169u5.append(j21);
                                        sbM169u5.append(")");
                                        AbstractC4012c.m11453e("TGSDataSource", sbM169u5.toString());
                                        byte[] bArrM21878a5 = AbstractC12345cd.m21878a(c6795c0.f29570a);
                                        String str5 = c6795c0.f29571b;
                                        C3517x1 c3517x1M10761x5 = C3520y1.m10761x();
                                        c3517x1M10761x5.m10753f(j213);
                                        return new C6825s(bArrM21878a5, new PublicMetadata(str5, (C3520y1) c3517x1M10761x5.m10466a(), c6795c0.f29572c), AbstractC12345cd.m21878a(c6795c0.f29573d), AbstractC12345cd.m21878a(c6795c0.f29574e));
                                    }
                                    AbstractC4012c.m11453e("TGSDataSource", "FPT cache expired or invalid. Creating new FPT via IssueFraudChallenge.");
                                    c6793b0.f29561e = null;
                                    c6793b0.f29562f = null;
                                    c6793b0.f29566s = null;
                                    c6793b0.f29553H = null;
                                    c6793b0.f29554L = null;
                                    c6793b0.f29555M = null;
                                    c6793b0.f29556Q = null;
                                    c6793b0.f29565j2 = 5;
                                    objM15007m = c6815m0.m15007m(bArr5, publicMetadata3, function2, c6793b0);
                                    if (objM15007m == enumC9174a) {
                                        return objM15007m;
                                    }
                                }
                                boolean zM10266e3 = ProactiveRenewalPolicy.m10266e(j19, new Long(publicMetadata11.getExpiresAtSeconds().m10764w()), validitySeconds2, j22);
                                long j214 = j19;
                                String fpt3 = fPTModel2.getFpt();
                                String tokenValidationPolicyId3 = publicMetadata12.getTokenValidationPolicyId();
                                String appId3 = publicMetadata12.getAppId();
                                String challengeKeyId3 = fPTModel2.getChallengeKeyId();
                                String fraudNonce3 = fPTModel2.getFraudNonce();
                                if (z9) {
                                    z11 = false;
                                } else {
                                    z11 = false;
                                }
                                if (z9) {
                                    z12 = false;
                                } else {
                                    z12 = false;
                                }
                                function2 = function6;
                                bArr5 = bArr10;
                                c6815m0 = c6815m8;
                                mutex3 = mutex2;
                                c6795c0 = new C6795c0(fpt3, tokenValidationPolicyId3, appId3, challengeKeyId3, fraudNonce3, j32, j214, z11, z12);
                                publicMetadata3 = publicMetadata11;
                                mutex3.mo14315d(null);
                                if (c6795c0 != null) {
                                    long j215 = c6795c0.f29575f;
                                    j21 = c6795c0.f29576g;
                                    if (c6795c0.f29577h) {
                                        AbstractC4012c.m11453e("TGSDataSource", "FPT past proactive renewal deadline (local expires at: " + j21 + "). Triggering background refresh; reusing still-valid cached FPT.");
                                        AbstractC0878d0.m2345C(c6815m0.f29667g, null, null, new C0548l0(c6815m0, function2, null, 29), 3);
                                    } else if (c6795c0.f29578i) {
                                        AbstractC4012c.m11453e("TGSDataSource", "FPT past proactive deadline but local TTL bound by LTT; skipping background FPT refresh (defer to LTT)");
                                    }
                                    StringBuilder sbM169u6 = AbstractC0073a.m169u(j215, "Reusing cached FPT (expires at: ", ", local expires at: ");
                                    sbM169u6.append(j21);
                                    sbM169u6.append(")");
                                    AbstractC4012c.m11453e("TGSDataSource", sbM169u6.toString());
                                    byte[] bArrM21878a6 = AbstractC12345cd.m21878a(c6795c0.f29570a);
                                    String str6 = c6795c0.f29571b;
                                    C3517x1 c3517x1M10761x6 = C3520y1.m10761x();
                                    c3517x1M10761x6.m10753f(j215);
                                    return new C6825s(bArrM21878a6, new PublicMetadata(str6, (C3520y1) c3517x1M10761x6.m10466a(), c6795c0.f29572c), AbstractC12345cd.m21878a(c6795c0.f29573d), AbstractC12345cd.m21878a(c6795c0.f29574e));
                                }
                                AbstractC4012c.m11453e("TGSDataSource", "FPT cache expired or invalid. Creating new FPT via IssueFraudChallenge.");
                                c6793b0.f29561e = null;
                                c6793b0.f29562f = null;
                                c6793b0.f29566s = null;
                                c6793b0.f29553H = null;
                                c6793b0.f29554L = null;
                                c6793b0.f29555M = null;
                                c6793b0.f29556Q = null;
                                c6793b0.f29565j2 = 5;
                                objM15007m = c6815m0.m15007m(bArr5, publicMetadata3, function2, c6793b0);
                                if (objM15007m == enumC9174a) {
                                    return objM15007m;
                                }
                            }
                        }
                    }
                }
            }
            return enumC9174a;
        } catch (Throwable th3) {
            th = th3;
            mutex2 = mutex;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: v */
    public final Object m15012v(byte[] bArr, PublicMetadata publicMetadata, AbstractC9529c abstractC9529c) throws Throwable {
        C6805h0 c6805h0;
        if (abstractC9529c instanceof C6805h0) {
            c6805h0 = (C6805h0) abstractC9529c;
            int i11 = c6805h0.f29626s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6805h0.f29626s = i11 - Integer.MIN_VALUE;
            } else {
                c6805h0 = new C6805h0(this, abstractC9529c);
            }
        } else {
            c6805h0 = new C6805h0(this, abstractC9529c);
        }
        Object objM2355M = c6805h0.f29624e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6805h0.f29626s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM2355M);
            C0154r0 c0154r0 = new C0154r0(bArr, publicMetadata, this, null, 29);
            c6805h0.f29626s = 1;
            objM2355M = AbstractC0878d0.m2355M(this.f29665e, c0154r0, c6805h0);
            if (objM2355M == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objM2355M);
        }
        AbstractC6405j.m14277e(objM2355M, "withContext(...)");
        return objM2355M;
    }

    /* JADX INFO: renamed from: w */
    public final String m15013w() {
        try {
            return this.f29664d.m21511c();
        } catch (Exception e2) {
            AbstractC2834b.m8480A("Failed to read app instance id for renewal jitter: ", e2.getMessage(), "TGSDataSource", null);
            return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: x */
    public final Object m15014x(AbstractC9529c abstractC9529c) {
        C6799e0 c6799e0;
        if (abstractC9529c instanceof C6799e0) {
            c6799e0 = (C6799e0) abstractC9529c;
            int i11 = c6799e0.f29591s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6799e0.f29591s = i11 - Integer.MIN_VALUE;
            } else {
                c6799e0 = new C6799e0(this, abstractC9529c);
            }
        } else {
            c6799e0 = new C6799e0(this, abstractC9529c);
        }
        Object objM11601G = c6799e0.f29589e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6799e0.f29591s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM11601G);
            if (this.f29664d.m21509a().length() == 0) {
                return Boolean.FALSE;
            }
            c6799e0.f29591s = 1;
            objM11601G = this.f29662b.m11601G(c6799e0);
            if (objM11601G == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objM11601G);
        }
        return Boolean.valueOf(objM11601G != null);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x009f  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:46:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: y */
    public final Object m15015y(byte[] bArr, PublicMetadata publicMetadata, Function0 function0, AbstractC9529c abstractC9529c) throws Throwable {
        C6820p c6820p;
        C6815m0 c6815m0;
        StagedFptCredentials stagedFptCredentials;
        byte[] bytes;
        Function0 function1;
        LTTModel lTTModel;
        String ltt;
        Object objM15009o;
        if (abstractC9529c instanceof C6820p) {
            c6820p = (C6820p) abstractC9529c;
            int i11 = c6820p.f29691Q;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6820p.f29691Q = i11 - Integer.MIN_VALUE;
            } else {
                c6820p = new C6820p(this, abstractC9529c);
            }
        } else {
            c6820p = new C6820p(this, abstractC9529c);
        }
        C6820p c6820p2 = c6820p;
        Object objM15008n = c6820p2.f29689L;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6820p2.f29691Q;
        Continuation continuation = null;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(objM15008n);
                c6820p2.f29692e = this;
                c6820p2.f29693f = bArr;
                c6820p2.f29694s = function0;
                c6820p2.f29691Q = 1;
                objM15008n = m15008n(bArr, publicMetadata, c6820p2);
                if (objM15008n == enumC9174a) {
                }
                return enumC9174a;
            }
            if (i12 == 1) {
                function0 = c6820p2.f29694s;
                bArr = c6820p2.f29693f;
                this = c6820p2.f29692e;
                AbstractC11267qe.m20542b(objM15008n);
            } else {
                if (i12 != 2) {
                    if (i12 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(objM15008n);
                    return objM15008n;
                }
                stagedFptCredentials = c6820p2.f29688H;
                function1 = c6820p2.f29694s;
                bytes = c6820p2.f29693f;
                C6815m0 c6815m1 = c6820p2.f29692e;
                AbstractC11267qe.m20542b(objM15008n);
                c6815m0 = c6815m1;
            }
            lTTModel = (LTTModel) objM15008n;
            if (lTTModel == null) {
                return Boolean.FALSE;
            }
            ltt = lTTModel.getLtt();
            AbstractC6405j.m14278f(bytes, "bytes");
            if (!AbstractC6405j.m14274b(ltt, AbstractC7329l.m15670D(bytes, "", new C12033a(2), 30))) {
                AbstractC4012c.m11454f("TGSDataSource", "Discarding staged FPT; LTT changed during refresh", null);
                return Boolean.FALSE;
            }
            byte[] fpt = stagedFptCredentials.getFpt();
            PublicMetadata metadata = stagedFptCredentials.getMetadata();
            byte[] challengeKeyId = stagedFptCredentials.getChallengeKeyId();
            byte[] fraudNonce = stagedFptCredentials.getFraudNonce();
            Long lttExpirySeconds = stagedFptCredentials.getLttExpirySeconds();
            C10789d c10789d = new C10789d(function1, continuation, 2);
            c6820p2.f29692e = null;
            c6820p2.f29693f = null;
            c6820p2.f29694s = null;
            c6820p2.f29688H = null;
            c6820p2.f29691Q = 3;
            objM15009o = c6815m0.m15009o(fpt, metadata, challengeKeyId, fraudNonce, lttExpirySeconds, c10789d, c6820p2);
            if (objM15009o != enumC9174a) {
                return enumC9174a;
            }
            return objM15009o;
            StagedFptCredentials stagedFptCredentials2 = (StagedFptCredentials) objM15008n;
            if (stagedFptCredentials2 == null) {
                return Boolean.FALSE;
            }
            if (!((Boolean) function0.invoke()).booleanValue()) {
                AbstractC4012c.m11454f("TGSDataSource", "Discarding staged FPT; session changed during refresh", null);
                return Boolean.FALSE;
            }
            C4206c c4206c = this.f29662b;
            c6820p2.f29692e = this;
            c6820p2.f29693f = bArr;
            c6820p2.f29694s = function0;
            c6820p2.f29688H = stagedFptCredentials2;
            c6820p2.f29691Q = 2;
            objM15008n = c4206c.m11601G(c6820p2);
            if (objM15008n != enumC9174a) {
                c6815m0 = this;
                stagedFptCredentials = stagedFptCredentials2;
                bytes = bArr;
                function1 = function0;
                lTTModel = (LTTModel) objM15008n;
                if (lTTModel == null) {
                    return Boolean.FALSE;
                }
                ltt = lTTModel.getLtt();
                AbstractC6405j.m14278f(bytes, "bytes");
                if (!AbstractC6405j.m14274b(ltt, AbstractC7329l.m15670D(bytes, "", new C12033a(2), 30))) {
                    AbstractC4012c.m11454f("TGSDataSource", "Discarding staged FPT; LTT changed during refresh", null);
                    return Boolean.FALSE;
                }
                byte[] fpt2 = stagedFptCredentials.getFpt();
                PublicMetadata metadata2 = stagedFptCredentials.getMetadata();
                byte[] challengeKeyId2 = stagedFptCredentials.getChallengeKeyId();
                byte[] fraudNonce2 = stagedFptCredentials.getFraudNonce();
                Long lttExpirySeconds2 = stagedFptCredentials.getLttExpirySeconds();
                C10789d c10789d2 = new C10789d(function1, continuation, 2);
                c6820p2.f29692e = null;
                c6820p2.f29693f = null;
                c6820p2.f29694s = null;
                c6820p2.f29688H = null;
                c6820p2.f29691Q = 3;
                objM15009o = c6815m0.m15009o(fpt2, metadata2, challengeKeyId2, fraudNonce2, lttExpirySeconds2, c10789d2, c6820p2);
                if (objM15009o != enumC9174a) {
                    return objM15009o;
                }
            }
            return enumC9174a;
        } catch (C8248g e2) {
            throw e2;
        } catch (Exception e11) {
            AbstractC6317a.m14176t("FPT refresh via IssueFraudChallenge failed: ", e11.getMessage(), "TGSDataSource", e11);
            return Boolean.FALSE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: z */
    public final Object m15016z(AbstractC9529c abstractC9529c) {
        C6811k0 c6811k0;
        C3520y1 expiresAtSeconds;
        if (abstractC9529c instanceof C6811k0) {
            c6811k0 = (C6811k0) abstractC9529c;
            int i11 = c6811k0.f29649s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6811k0.f29649s = i11 - Integer.MIN_VALUE;
            } else {
                c6811k0 = new C6811k0(this, abstractC9529c);
            }
        } else {
            c6811k0 = new C6811k0(this, abstractC9529c);
        }
        Object objM286v = c6811k0.f29647e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6811k0.f29649s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM286v);
            c6811k0.f29649s = 1;
            objM286v = this.f29663c.m286v(c6811k0);
            if (objM286v == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objM286v);
        }
        FPTModel fPTModel = (FPTModel) objM286v;
        if (fPTModel != null) {
            Long ttlInSeconds = fPTModel.getTtlInSeconds();
            if (ttlInSeconds != null) {
                if (ttlInSeconds.longValue() <= 0) {
                    ttlInSeconds = null;
                }
                if (ttlInSeconds != null) {
                    return ttlInSeconds;
                }
            }
            PublicMetadata publicMetadata = fPTModel.getPublicMetadata();
            if (publicMetadata != null && (expiresAtSeconds = publicMetadata.getExpiresAtSeconds()) != null) {
                Long l11 = new Long(expiresAtSeconds.m10764w());
                if (l11.longValue() > 0) {
                    return l11;
                }
            }
        }
        return null;
    }
}
