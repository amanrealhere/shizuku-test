package p292lp;

import androidx.lifecycle.C0550m0;
import ao.C0695c;
import ao.C0704j;
import ao.C0709o;
import ao.C0714t;
import ao.C0715u;
import com.samsung.android.ocr.AbstractC2834b;
import com.sec.spac.core.domain.model.AuthResult;
import com.sec.spac.core.domain.model.CertificateContents;
import com.sec.spac.core.domain.model.PublicMetadata;
import com.sec.spac.core.domain.model.Token;
import com.sec.spac.core.domain.model.TokenRequest;
import com.sec.spac.shaded.google.protobuf.AbstractC3458i;
import com.sec.spac.shaded.google.protobuf.C3454h;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p008a7.C0138j0;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p099dq.AbstractC4012c;
import p125eo.C4279b;
import p125eo.C4280c;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p350op.C7889b;
import p350op.EnumC7888a;
import p403qr.C8668t1;
import p403qr.C8677w1;
import p522w9.AbstractC11267qe;
import p554xk.C12033a;
import p558xp.C12059a;
import p559xq.C12077q;
import p578y9.AbstractC12327bd;
import ru.EnumC9174a;
import su.AbstractC9529c;
import t00.C9699a;

/* JADX INFO: renamed from: lp.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C6800f {

    /* JADX INFO: renamed from: a */
    public final C12077q f29592a;

    public C6800f(C12077q userManager) {
        AbstractC6405j.m14278f(userManager, "userManager");
        this.f29592a = userManager;
    }

    /* JADX INFO: renamed from: a */
    public static final Token m14982a(C6800f c6800f, C0138j0 c0138j0, byte[] bArr) {
        TokenRequest tokenRequest = (TokenRequest) c0138j0.f388e;
        AbstractC6405j.m14275c(tokenRequest);
        AbstractC4012c.m11453e("BlindTokenManager", "Verifying LTT");
        C12059a c12059a = (C12059a) c0138j0.f386c;
        AbstractC6405j.m14275c(c12059a);
        byte[] bArrM21482c = c12059a.m21482c(bArr);
        C12059a c12059a2 = (C12059a) c0138j0.f386c;
        AbstractC6405j.m14275c(c12059a2);
        boolean zM21480a = c12059a2.m21480a(bArrM21482c, tokenRequest.m10304a());
        AbstractC4012c.m11453e("BlindTokenManager", "Verify LTT " + zM21480a);
        if (zM21480a) {
            AbstractC4012c.m11453e("BlindTokenManager", "Generating LTT");
            try {
                c0138j0.f390g = new Token(tokenRequest.getTokenType(), tokenRequest.getTokenKeyId(), tokenRequest.getNonce(), tokenRequest.getChallengeDigest(), bArrM21482c);
                AbstractC4012c.m11453e("BlindTokenManager", "Generation Successful");
                return (Token) c0138j0.f390g;
            } catch (Exception e2) {
                AbstractC4012c.m11452d("BlindTokenManager", "Generation Failed", null);
                e2.printStackTrace();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final C4280c m14983b(C6800f c6800f, byte[] bArr, PublicMetadata publicMetadata) {
        CertificateContents certificateContents = C7889b.f32807a;
        C12077q c12077q = c6800f.f29592a;
        C0695c c0695cM16622a = C7889b.m16622a(c12077q);
        EnumC7888a enumC7888a = EnumC7888a.f32803a;
        C0704j c0704jM16623b = C7889b.m16623b(c12077q, enumC7888a, false);
        C4279b c4279bM11745z = C4280c.m11745z();
        C0709o c0709oM16624c = C7889b.m16624c(c12077q, bArr, enumC7888a);
        c4279bM11745z.m10468c();
        C4280c.m11738s((C4280c) c4279bM11745z.f19181b, c0709oM16624c);
        byte[] bArr2 = AbstractC12327bd.f46635d;
        AbstractC6405j.m14275c(bArr2);
        String strM15670D = AbstractC7329l.m15670D(bArr2, "", new C12033a(2), 30);
        c4279bM11745z.m10468c();
        C4280c.m11741v((C4280c) c4279bM11745z.f19181b, strM15670D);
        C3454h c3454hM10582h = AbstractC3458i.m10582h(0, bArr.length, bArr);
        c4279bM11745z.m10468c();
        C4280c.m11742w((C4280c) c4279bM11745z.f19181b, c3454hM10582h);
        AbstractC6405j.m14278f(publicMetadata, "publicMetadata");
        C0714t c0714tM2199y = C0715u.m2199y();
        c0714tM2199y.m2195i(publicMetadata.getTokenValidationPolicyId());
        c0714tM2199y.m2194g(publicMetadata.getExpiresAtSeconds());
        c0714tM2199y.m2193f(publicMetadata.getAppId());
        byte[] bArrM10433c = ((C0715u) c0714tM2199y.m10466a()).m10433c();
        C3454h c3454hM10582h2 = AbstractC3458i.m10582h(0, bArrM10433c.length, bArrM10433c);
        AbstractC6405j.m14277e(c3454hM10582h2, "copyFrom(...)");
        c4279bM11745z.m10468c();
        C4280c.m11743x((C4280c) c4279bM11745z.f19181b, c3454hM10582h2);
        c4279bM11745z.m10468c();
        C4280c.m11739t((C4280c) c4279bM11745z.f19181b, c0695cM16622a);
        c4279bM11745z.m10468c();
        C4280c.m11740u((C4280c) c4279bM11745z.f19181b, c0704jM16623b);
        return (C4280c) c4279bM11745z.m10466a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: c */
    public final Object m14984c(C0138j0 c0138j0, PublicMetadata publicMetadata, AbstractC9529c abstractC9529c) {
        C6796d c6796d;
        if (abstractC9529c instanceof C6796d) {
            c6796d = (C6796d) abstractC9529c;
            int i11 = c6796d.f29581s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6796d.f29581s = i11 - Integer.MIN_VALUE;
            } else {
                c6796d = new C6796d(this, abstractC9529c);
            }
        } else {
            c6796d = new C6796d(this, abstractC9529c);
        }
        Object obj = c6796d.f29579e;
        Object obj2 = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6796d.f29581s;
        try {
            if (i12 != 0) {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                return obj;
            }
            AbstractC11267qe.m20542b(obj);
            AbstractC4012c.m11453e("AuthDataSource", "authenticateWithSak");
            byte[] bArrM362a = c0138j0.m362a(publicMetadata.m10276d());
            if (bArrM362a == null) {
                AbstractC4012c.m11452d("AuthDataSource", "Failed to generate blind LTT request", null);
                return new AuthResult(AuthResult.Status.FAILURE, null, "Failed to generate blind LTT request");
            }
            c6796d.f29581s = 1;
            Object objM14986e = m14986e(c0138j0, bArrM362a, publicMetadata, c6796d);
            return objM14986e == obj2 ? obj2 : objM14986e;
        } catch (C8677w1 e2) {
            StringBuilder sb2 = new StringBuilder("authenticateWithSak: ");
            C8668t1 c8668t1 = e2.f36480a;
            sb2.append(c8668t1);
            AbstractC4012c.m11452d("AuthDataSource", sb2.toString(), null);
            return new AuthResult(AuthResult.Status.FAILURE, null, "authenticateWithSak: " + c8668t1);
        } catch (Exception e11) {
            AbstractC4012c.m11452d("AuthDataSource", "authenticateWithSak: " + e11.getMessage(), null);
            return new AuthResult(AuthResult.Status.FAILURE, null, AbstractC2834b.m8492i("authenticateWithSak: ", e11.getMessage()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m14985d(C0138j0 c0138j0, byte[] bArr, PublicMetadata publicMetadata, AbstractC9529c abstractC9529c) throws Throwable {
        C6794c c6794c;
        if (abstractC9529c instanceof C6794c) {
            c6794c = (C6794c) abstractC9529c;
            int i11 = c6794c.f29569s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6794c.f29569s = i11 - Integer.MIN_VALUE;
            } else {
                c6794c = new C6794c(this, abstractC9529c);
            }
        } else {
            c6794c = new C6794c(this, abstractC9529c);
        }
        Object objM2355M = c6794c.f29567e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6794c.f29569s;
        Continuation continuation = null;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM2355M);
            C9699a c9699a = new C9699a(bArr, publicMetadata);
            c6794c.f29569s = 1;
            C6237f c6237f = AbstractC0899k0.f3948a;
            objM2355M = AbstractC0878d0.m2355M(ExecutorC6236e.f27668c, new C0550m0(this, c9699a, c0138j0, continuation, 14), c6794c);
            if (objM2355M == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objM2355M);
        }
        Token token = (Token) objM2355M;
        return new AuthResult(token == null ? AuthResult.Status.FAILURE : AuthResult.Status.SUCCESS, token, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m14986e(C0138j0 c0138j0, byte[] bArr, PublicMetadata publicMetadata, AbstractC9529c abstractC9529c) throws Throwable {
        C6798e c6798e;
        if (abstractC9529c instanceof C6798e) {
            c6798e = (C6798e) abstractC9529c;
            int i11 = c6798e.f29588s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6798e.f29588s = i11 - Integer.MIN_VALUE;
            } else {
                c6798e = new C6798e(this, abstractC9529c);
            }
        } else {
            c6798e = new C6798e(this, abstractC9529c);
        }
        Object objM14985d = c6798e.f29586e;
        Object obj = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6798e.f29588s;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(objM14985d);
                c6798e.f29588s = 1;
                objM14985d = m14985d(c0138j0, bArr, publicMetadata, c6798e);
                if (objM14985d == obj) {
                    return obj;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(objM14985d);
            }
            return (AuthResult) objM14985d;
        } catch (Exception e2) {
            AbstractC4012c.m11452d("AuthDataSource", "Authentication failed: " + e2.getMessage(), null);
            return new AuthResult(AuthResult.Status.FAILURE, null, AbstractC2834b.m8492i("Authentication failed: ", e2.getMessage()));
        }
    }
}
