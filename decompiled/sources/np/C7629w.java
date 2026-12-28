package np;

import androidx.room.C0637e1;
import androidx.room.C0663n0;
import com.samsung.android.ocr.AbstractC2834b;
import com.sec.spac.core.data.local.C3397t0;
import com.sec.spac.core.data.local.p075db.AppDatabase;
import com.sec.spac.core.data.local.p075db.model.LTTModel;
import com.sec.spac.core.data.local.p075db.model.OTTModel;
import com.sec.spac.core.data.local.p075db.model.TokenValidationPolicyModel;
import com.sec.spac.core.domain.model.AnonymousTokens;
import com.sec.spac.core.domain.model.AuthResult;
import com.sec.spac.core.domain.model.CredentialRefreshResult;
import com.sec.spac.core.domain.model.ProactiveRenewalPolicy;
import com.sec.spac.core.domain.model.PublicMetadata;
import com.sec.spac.core.domain.model.RenewalWindow;
import com.sec.spac.core.domain.model.StagedFptCredentials;
import com.sec.spac.core.domain.model.TGSResponse;
import com.sec.spac.core.domain.model.Token;
import com.sec.spac.shaded.google.protobuf.C3517x1;
import com.sec.spac.shaded.google.protobuf.C3520y1;
import io.ktor.utils.p222io.jvm.javaio.C5778a;
import java.io.Serializable;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6414s;
import kotlinx.coroutines.sync.Mutex;
import mu.AbstractC7329l;
import mu.AbstractC7333p;
import my.C7414b;
import p004a3.AbstractC0073a;
import p004a3.C0080h;
import p008a7.C0120a0;
import p008a7.C0138j0;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p099dq.AbstractC4012c;
import p115e8.C4206c;
import p115e8.C4208e;
import p203hy.C5518c;
import p243jn.AbstractC6161j;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p257k3.AbstractC6317a;
import p292lp.C6800f;
import p292lp.C6803g0;
import p292lp.C6815m0;
import p376pp.AbstractC8244c;
import p376pp.C8242a;
import p376pp.C8243b;
import p376pp.C8245d;
import p376pp.C8247f;
import p376pp.C8248g;
import p376pp.C8249h;
import p428rp.InterfaceC8966a;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11960z6;
import p554xk.C12033a;
import p559xq.AbstractC12075o;
import p559xq.C12069i;
import p559xq.C12077q;
import p578y9.AbstractC12345cd;
import p578y9.AbstractC12490kf;
import q00.AbstractC8471a;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: np.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C7629w implements InterfaceC8966a {

    /* JADX INFO: renamed from: a */
    public final C6800f f31984a;

    /* JADX INFO: renamed from: b */
    public final C6815m0 f31985b;

    /* JADX INFO: renamed from: c */
    public final C4206c f31986c;

    /* JADX INFO: renamed from: d */
    public final C4208e f31987d;

    /* JADX INFO: renamed from: e */
    public final C0080h f31988e;

    /* JADX INFO: renamed from: f */
    public final C3397t0 f31989f;

    /* JADX INFO: renamed from: g */
    public final C12077q f31990g;

    /* JADX INFO: renamed from: h */
    public final AppDatabase f31991h;

    /* JADX INFO: renamed from: i */
    public final C7414b f31992i;

    /* JADX INFO: renamed from: j */
    public final C7414b f31993j;

    /* JADX INFO: renamed from: k */
    public final C7414b f31994k;

    /* JADX INFO: renamed from: l */
    public final C5518c f31995l;

    /* JADX INFO: renamed from: m */
    public final AtomicBoolean f31996m;

    /* JADX INFO: renamed from: n */
    public final AtomicBoolean f31997n;

    /* JADX INFO: renamed from: o */
    public final AtomicLong f31998o;

    public C7629w(C6800f authDataSource, C6815m0 tgsDataSource, C4206c lttLocalDataSource, C4208e ottLocalDataSource, C0080h fptLocalDataSource, C3397t0 tokenValidationPolicyLocalDataSource, C12077q userManager, AppDatabase appDatabase) {
        C6237f c6237f = AbstractC0899k0.f3948a;
        ExecutorC6236e ioDispatcher = ExecutorC6236e.f27668c;
        AbstractC6405j.m14278f(authDataSource, "authDataSource");
        AbstractC6405j.m14278f(tgsDataSource, "tgsDataSource");
        AbstractC6405j.m14278f(lttLocalDataSource, "lttLocalDataSource");
        AbstractC6405j.m14278f(ottLocalDataSource, "ottLocalDataSource");
        AbstractC6405j.m14278f(fptLocalDataSource, "fptLocalDataSource");
        AbstractC6405j.m14278f(tokenValidationPolicyLocalDataSource, "tokenValidationPolicyLocalDataSource");
        AbstractC6405j.m14278f(userManager, "userManager");
        AbstractC6405j.m14278f(appDatabase, "appDatabase");
        AbstractC6405j.m14278f(ioDispatcher, "ioDispatcher");
        this.f31984a = authDataSource;
        this.f31985b = tgsDataSource;
        this.f31986c = lttLocalDataSource;
        this.f31987d = ottLocalDataSource;
        this.f31988e = fptLocalDataSource;
        this.f31989f = tokenValidationPolicyLocalDataSource;
        this.f31990g = userManager;
        this.f31991h = appDatabase;
        this.f31992i = new C7414b();
        this.f31993j = new C7414b();
        this.f31994k = new C7414b();
        this.f31995l = AbstractC0878d0.m2361c(AbstractC11960z6.m21366c(ioDispatcher, AbstractC0878d0.m2363e()));
        this.f31996m = new AtomicBoolean(false);
        this.f31997n = new AtomicBoolean(false);
        this.f31998o = new AtomicLong(0L);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:44:0x0115  */
    /* JADX WARN: Code duplicated, block: B:46:0x015c  */
    /* JADX WARN: Code duplicated, block: B:47:0x015e  */
    /* JADX WARN: Code duplicated, block: B:50:0x016a  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX INFO: renamed from: a */
    public final Serializable m16145a(LTTModel lTTModel, AbstractC9529c abstractC9529c) {
        C7606l c7606l;
        LTTModel lTTModel2;
        Object objM16159o;
        PublicMetadata publicMetadata;
        LTTModel lTTModel3;
        PublicMetadata publicMetadata2;
        TGSResponse tGSResponse;
        Long ttlInSeconds;
        long jLongValue;
        long jMin;
        ArrayList arrayList;
        Long l11;
        Long l12;
        C7629w c7629w = this;
        if (abstractC9529c instanceof C7606l) {
            c7606l = (C7606l) abstractC9529c;
            int i11 = c7606l.f31854M;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7606l.f31854M = i11 - Integer.MIN_VALUE;
            } else {
                c7606l = new C7606l(c7629w, abstractC9529c);
            }
        } else {
            c7606l = new C7606l(c7629w, abstractC9529c);
        }
        C7606l c7606l2 = c7606l;
        Object obj = c7606l2.f31852H;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c7606l2.f31854M;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            if (lTTModel.getLtt().length() == 0) {
                throw new C8242a("LTT not found or expired", null, 4);
            }
            PublicMetadata publicMetadata3 = lTTModel.getPublicMetadata();
            if (publicMetadata3 == null) {
                AbstractC4012c.m11452d("AuthRepositoryImpl", "No token validation policy present for ltt", null);
                throw new C8247f("No token validation policy present for ltt", 4);
            }
            c7606l2.f31855e = c7629w;
            lTTModel2 = lTTModel;
            c7606l2.f31856f = lTTModel2;
            c7606l2.f31857s = publicMetadata3;
            c7606l2.f31854M = 1;
            objM16159o = c7629w.m16159o(c7606l2);
            if (objM16159o != enumC9174a) {
                publicMetadata = publicMetadata3;
            }
            return enumC9174a;
        }
        if (i12 == 1) {
            PublicMetadata publicMetadata4 = c7606l2.f31857s;
            lTTModel2 = (LTTModel) c7606l2.f31856f;
            C7629w c7629w2 = (C7629w) c7606l2.f31855e;
            AbstractC11267qe.m20542b(obj);
            publicMetadata = publicMetadata4;
            c7629w = c7629w2;
            objM16159o = obj;
        } else {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            PublicMetadata publicMetadata5 = (PublicMetadata) c7606l2.f31856f;
            lTTModel3 = (LTTModel) c7606l2.f31855e;
            AbstractC11267qe.m20542b(obj);
            publicMetadata2 = publicMetadata5;
        }
        tGSResponse = (TGSResponse) obj;
        if (tGSResponse != null) {
            throw new C8249h("Error during ott issuance", 800200, null, 4);
        }
        ttlInSeconds = lTTModel3.getTtlInSeconds();
        if (ttlInSeconds != null) {
            jLongValue = ttlInSeconds.longValue();
        } else {
            jLongValue = Long.MAX_VALUE;
        }
        jMin = Math.min(publicMetadata2.getExpiresAtSeconds().m10764w(), jLongValue);
        List<Pair> ottList = tGSResponse.getOttList();
        arrayList = new ArrayList(AbstractC7333p.m15774d(ottList, 10));
        for (Pair pair : ottList) {
            String strM15670D = AbstractC7329l.m15670D(((Token) pair.f28131a).m10303a(), "", new C12033a(2), 30);
            byte[] bytes = (byte[]) pair.f28132b;
            AbstractC6405j.m14278f(bytes, "bytes");
            String strM15670D2 = AbstractC7329l.m15670D(bytes, "", new C12033a(2), 30);
            Long l13 = new Long(jMin);
            l11 = new Long(lTTModel3.getId());
            if (l11.longValue() > 0) {
                l12 = l11;
            } else {
                l12 = null;
            }
            arrayList.add(new OTTModel(strM15670D, strM15670D2, publicMetadata2, l13, l12));
        }
        return arrayList;
        LTTModel lTTModel4 = lTTModel2;
        PublicMetadata publicMetadata6 = (PublicMetadata) objM16159o;
        long j11 = c7629w.f31998o.get();
        C6815m0 c6815m0 = c7629w.f31985b;
        C0138j0 c0138j0 = new C0138j0(5);
        String hex = lTTModel4.getLtt();
        AbstractC6405j.m14278f(hex, "hex");
        if (hex.length() % 2 != 0) {
            throw new IllegalStateException("Must have an even length");
        }
        int length = hex.length() / 2;
        byte[] bArr = new byte[length];
        int i13 = 0;
        while (i13 < length) {
            int i14 = i13 + 1;
            bArr[i13] = (byte) Integer.parseInt(hex, i13 * 2, i14 * 2, 16);
            c6815m0 = c6815m0;
            i13 = i14;
        }
        C7585e c7585e = new C7585e(c7629w, j11);
        c7606l2.f31855e = lTTModel4;
        c7606l2.f31856f = publicMetadata6;
        c7606l2.f31857s = null;
        c7606l2.f31854M = 2;
        Object objM14999e = c6815m0.m14999e(c0138j0, bArr, publicMetadata, publicMetadata6, c7585e, c7606l2);
        if (objM14999e != enumC9174a) {
            lTTModel3 = lTTModel4;
            publicMetadata2 = publicMetadata6;
            obj = objM14999e;
            tGSResponse = (TGSResponse) obj;
            if (tGSResponse != null) {
                throw new C8249h("Error during ott issuance", 800200, null, 4);
            }
            ttlInSeconds = lTTModel3.getTtlInSeconds();
            if (ttlInSeconds != null) {
                jLongValue = ttlInSeconds.longValue();
            } else {
                jLongValue = Long.MAX_VALUE;
            }
            jMin = Math.min(publicMetadata2.getExpiresAtSeconds().m10764w(), jLongValue);
            List<Pair> ottList2 = tGSResponse.getOttList();
            arrayList = new ArrayList(AbstractC7333p.m15774d(ottList2, 10));
            while (r0.hasNext()) {
                String strM15670D3 = AbstractC7329l.m15670D(((Token) pair.f28131a).m10303a(), "", new C12033a(2), 30);
                byte[] bytes2 = (byte[]) pair.f28132b;
                AbstractC6405j.m14278f(bytes2, "bytes");
                String strM15670D4 = AbstractC7329l.m15670D(bytes2, "", new C12033a(2), 30);
                Long l14 = new Long(jMin);
                l11 = new Long(lTTModel3.getId());
                if (l11.longValue() > 0) {
                    l12 = l11;
                } else {
                    l12 = null;
                }
                arrayList.add(new OTTModel(strM15670D3, strM15670D4, publicMetadata2, l14, l12));
            }
            return arrayList;
        }
        return enumC9174a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Enum m16146b(AbstractC9529c abstractC9529c) {
        C7623t c7623t;
        long j11;
        if (abstractC9529c instanceof C7623t) {
            c7623t = (C7623t) abstractC9529c;
            int i11 = c7623t.f31954L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7623t.f31954L = i11 - Integer.MIN_VALUE;
            } else {
                c7623t = new C7623t(this, abstractC9529c);
            }
        } else {
            c7623t = new C7623t(this, abstractC9529c);
        }
        Object objM14998d = c7623t.f31957s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c7623t.f31954L;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(objM14998d);
                AbstractC4012c.m11453e("AuthRepositoryImpl", "Refreshing FPT in background");
                if (this.f31997n.get()) {
                    AbstractC4012c.m11453e("AuthRepositoryImpl", "Skipping FPT refresh while LTT refresh is in progress");
                    return CredentialRefreshResult.SKIPPED_IN_PROGRESS;
                }
                long j12 = this.f31998o.get();
                C6815m0 c6815m0 = this.f31985b;
                C7585e c7585e = new C7585e(this, j12);
                c7623t.f31955e = this;
                c7623t.f31956f = j12;
                c7623t.f31954L = 1;
                objM14998d = c6815m0.m14998d(c7585e, c7623t);
                if (objM14998d == enumC9174a) {
                    return enumC9174a;
                }
                j11 = j12;
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j11 = c7623t.f31956f;
                this = c7623t.f31955e;
                AbstractC11267qe.m20542b(objM14998d);
            }
            CredentialRefreshResult credentialRefreshResult = (CredentialRefreshResult) objM14998d;
            if (credentialRefreshResult != CredentialRefreshResult.REFRESHED || this.f31998o.get() == j11) {
                return credentialRefreshResult;
            }
            AbstractC4012c.m11454f("AuthRepositoryImpl", "Session changed during FPT refresh; not rescheduling from stale refresh", null);
            return CredentialRefreshResult.FAILED;
        } catch (C8248g unused) {
            AbstractC4012c.m11453e("AuthRepositoryImpl", "FPT refresh found the LTT invalid at TGS; deferring to reactive re-auth on next getTokens");
            return CredentialRefreshResult.FAILED;
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00bb A[Catch: Exception -> 0x0041, IllegalStateException -> 0x0044, IllegalArgumentException -> 0x0047, CancellationException -> 0x0159, TryCatch #2 {IllegalArgumentException -> 0x0047, CancellationException -> 0x0159, IllegalStateException -> 0x0044, Exception -> 0x0041, blocks: (B:14:0x0039, B:53:0x00f1, B:55:0x00f5, B:57:0x00f8, B:25:0x005c, B:43:0x00b7, B:45:0x00bb, B:47:0x00d3, B:49:0x00d6, B:58:0x010e, B:39:0x00a2), top: B:67:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00d3 A[Catch: Exception -> 0x0041, IllegalStateException -> 0x0044, IllegalArgumentException -> 0x0047, CancellationException -> 0x0159, TryCatch #2 {IllegalArgumentException -> 0x0047, CancellationException -> 0x0159, IllegalStateException -> 0x0044, Exception -> 0x0041, blocks: (B:14:0x0039, B:53:0x00f1, B:55:0x00f5, B:57:0x00f8, B:25:0x005c, B:43:0x00b7, B:45:0x00bb, B:47:0x00d3, B:49:0x00d6, B:58:0x010e, B:39:0x00a2), top: B:67:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00d6 A[Catch: Exception -> 0x0041, IllegalStateException -> 0x0044, IllegalArgumentException -> 0x0047, CancellationException -> 0x0159, TryCatch #2 {IllegalArgumentException -> 0x0047, CancellationException -> 0x0159, IllegalStateException -> 0x0044, Exception -> 0x0041, blocks: (B:14:0x0039, B:53:0x00f1, B:55:0x00f5, B:57:0x00f8, B:25:0x005c, B:43:0x00b7, B:45:0x00bb, B:47:0x00d3, B:49:0x00d6, B:58:0x010e, B:39:0x00a2), top: B:67:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f5 A[Catch: Exception -> 0x0041, IllegalStateException -> 0x0044, IllegalArgumentException -> 0x0047, CancellationException -> 0x0159, TryCatch #2 {IllegalArgumentException -> 0x0047, CancellationException -> 0x0159, IllegalStateException -> 0x0044, Exception -> 0x0041, blocks: (B:14:0x0039, B:53:0x00f1, B:55:0x00f5, B:57:0x00f8, B:25:0x005c, B:43:0x00b7, B:45:0x00bb, B:47:0x00d3, B:49:0x00d6, B:58:0x010e, B:39:0x00a2), top: B:67:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00f8 A[Catch: Exception -> 0x0041, IllegalStateException -> 0x0044, IllegalArgumentException -> 0x0047, CancellationException -> 0x0159, TryCatch #2 {IllegalArgumentException -> 0x0047, CancellationException -> 0x0159, IllegalStateException -> 0x0044, Exception -> 0x0041, blocks: (B:14:0x0039, B:53:0x00f1, B:55:0x00f5, B:57:0x00f8, B:25:0x005c, B:43:0x00b7, B:45:0x00bb, B:47:0x00d3, B:49:0x00d6, B:58:0x010e, B:39:0x00a2), top: B:67:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x010e A[Catch: Exception -> 0x0041, IllegalStateException -> 0x0044, IllegalArgumentException -> 0x0047, CancellationException -> 0x0159, TRY_LEAVE, TryCatch #2 {IllegalArgumentException -> 0x0047, CancellationException -> 0x0159, IllegalStateException -> 0x0044, Exception -> 0x0041, blocks: (B:14:0x0039, B:53:0x00f1, B:55:0x00f5, B:57:0x00f8, B:25:0x005c, B:43:0x00b7, B:45:0x00bb, B:47:0x00d3, B:49:0x00d6, B:58:0x010e, B:39:0x00a2), top: B:67:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: c */
    public final Object m16147c(long j11, long j12, AbstractC9529c abstractC9529c) {
        C7615p c7615p;
        long j13;
        long j14;
        TokenValidationPolicyModel tokenValidationPolicyModel;
        Object objM11660P;
        C7629w c7629w;
        RenewalWindow renewalWindow;
        Long l11;
        long jLongValue;
        Long l12;
        String strM16151g;
        Object objM11601G;
        TokenValidationPolicyModel tokenValidationPolicyModel2;
        long j15;
        long j16;
        LTTModel lTTModel;
        C7629w c7629w2 = this;
        if (abstractC9529c instanceof C7615p) {
            c7615p = (C7615p) abstractC9529c;
            int i11 = c7615p.f31914X;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7615p.f31914X = i11 - Integer.MIN_VALUE;
            } else {
                c7615p = new C7615p(c7629w2, abstractC9529c);
            }
        } else {
            c7615p = new C7615p(c7629w2, abstractC9529c);
        }
        Object objM10192b = c7615p.f31912M;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c7615p.f31914X;
        boolean zM10267f = false;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(objM10192b);
                c7615p.f31915e = c7629w2;
                j13 = j11;
                c7615p.f31910H = j13;
                j14 = j12;
                c7615p.f31911L = j14;
                c7615p.f31914X = 1;
                objM10192b = c7629w2.f31989f.m10192b(ProactiveRenewalPolicy.TOKEN_OTT, c7615p);
                if (objM10192b != enumC9174a) {
                }
                return enumC9174a;
            }
            if (i12 == 1) {
                long j17 = c7615p.f31911L;
                long j18 = c7615p.f31910H;
                c7629w2 = (C7629w) c7615p.f31915e;
                AbstractC11267qe.m20542b(objM10192b);
                j14 = j17;
                j13 = j18;
            } else {
                if (i12 == 2) {
                    long j19 = c7615p.f31910H;
                    renewalWindow = c7615p.f31917s;
                    TokenValidationPolicyModel tokenValidationPolicyModel3 = c7615p.f31916f;
                    c7629w = (C7629w) c7615p.f31915e;
                    AbstractC11267qe.m20542b(objM10192b);
                    j14 = j19;
                    objM11660P = objM10192b;
                    tokenValidationPolicyModel = tokenValidationPolicyModel3;
                    l11 = (Long) objM11660P;
                    if (l11 != null) {
                        return Boolean.FALSE;
                    }
                    jLongValue = l11.longValue();
                    ProactiveRenewalPolicy proactiveRenewalPolicy = ProactiveRenewalPolicy.INSTANCE;
                    l12 = new Long(jLongValue);
                    strM16151g = c7629w.m16151g();
                    proactiveRenewalPolicy.getClass();
                    if (!ProactiveRenewalPolicy.m10268g(l12, j14, renewalWindow, strM16151g)) {
                        return Boolean.FALSE;
                    }
                    C4206c c4206c = c7629w.f31986c;
                    c7615p.f31915e = tokenValidationPolicyModel;
                    c7615p.f31916f = null;
                    c7615p.f31917s = null;
                    c7615p.f31910H = j14;
                    c7615p.f31911L = jLongValue;
                    c7615p.f31914X = 3;
                    objM11601G = c4206c.m11601G(c7615p);
                    if (objM11601G != enumC9174a) {
                        TokenValidationPolicyModel tokenValidationPolicyModel4 = tokenValidationPolicyModel;
                        objM10192b = objM11601G;
                        tokenValidationPolicyModel2 = tokenValidationPolicyModel4;
                        j15 = jLongValue;
                        j16 = j14;
                    }
                    return enumC9174a;
                }
                if (i12 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j21 = c7615p.f31911L;
                long j22 = c7615p.f31910H;
                tokenValidationPolicyModel2 = (TokenValidationPolicyModel) c7615p.f31915e;
                AbstractC11267qe.m20542b(objM10192b);
                j15 = j21;
                j16 = j22;
            }
            lTTModel = (LTTModel) objM10192b;
            if (lTTModel == null) {
                return Boolean.FALSE;
            }
            ProactiveRenewalPolicy proactiveRenewalPolicy2 = ProactiveRenewalPolicy.INSTANCE;
            Long ttlInSeconds = lTTModel.getTtlInSeconds();
            long validitySeconds = tokenValidationPolicyModel2.getValiditySeconds();
            long windowSizeSeconds = tokenValidationPolicyModel2.getWindowSizeSeconds();
            proactiveRenewalPolicy2.getClass();
            zM10267f = ProactiveRenewalPolicy.m10267f(j15, ttlInSeconds, validitySeconds, j16, windowSizeSeconds);
            return Boolean.valueOf(zM10267f);
            tokenValidationPolicyModel = (TokenValidationPolicyModel) objM10192b;
            if (tokenValidationPolicyModel == null) {
                return Boolean.FALSE;
            }
            RenewalWindow renewalWindow2 = tokenValidationPolicyModel.getRenewalWindow();
            if (!renewalWindow2.m10281e()) {
                return Boolean.FALSE;
            }
            C4208e c4208e = c7629w2.f31987d;
            c7615p.f31915e = c7629w2;
            c7615p.f31916f = tokenValidationPolicyModel;
            c7615p.f31917s = renewalWindow2;
            c7615p.f31910H = j14;
            c7615p.f31914X = 2;
            objM11660P = c4208e.m11660P(j13, c7615p);
            if (objM11660P != enumC9174a) {
                c7629w = c7629w2;
                renewalWindow = renewalWindow2;
                l11 = (Long) objM11660P;
                if (l11 != null) {
                    return Boolean.FALSE;
                }
                jLongValue = l11.longValue();
                ProactiveRenewalPolicy proactiveRenewalPolicy3 = ProactiveRenewalPolicy.INSTANCE;
                l12 = new Long(jLongValue);
                strM16151g = c7629w.m16151g();
                proactiveRenewalPolicy3.getClass();
                if (!ProactiveRenewalPolicy.m10268g(l12, j14, renewalWindow, strM16151g)) {
                    return Boolean.FALSE;
                }
                C4206c c4206c2 = c7629w.f31986c;
                c7615p.f31915e = tokenValidationPolicyModel;
                c7615p.f31916f = null;
                c7615p.f31917s = null;
                c7615p.f31910H = j14;
                c7615p.f31911L = jLongValue;
                c7615p.f31914X = 3;
                objM11601G = c4206c2.m11601G(c7615p);
                if (objM11601G != enumC9174a) {
                    TokenValidationPolicyModel tokenValidationPolicyModel5 = tokenValidationPolicyModel;
                    objM10192b = objM11601G;
                    tokenValidationPolicyModel2 = tokenValidationPolicyModel5;
                    j15 = jLongValue;
                    j16 = j14;
                    lTTModel = (LTTModel) objM10192b;
                    if (lTTModel == null) {
                        return Boolean.FALSE;
                    }
                    ProactiveRenewalPolicy proactiveRenewalPolicy4 = ProactiveRenewalPolicy.INSTANCE;
                    Long ttlInSeconds2 = lTTModel.getTtlInSeconds();
                    long validitySeconds2 = tokenValidationPolicyModel2.getValiditySeconds();
                    long windowSizeSeconds2 = tokenValidationPolicyModel2.getWindowSizeSeconds();
                    proactiveRenewalPolicy4.getClass();
                    zM10267f = ProactiveRenewalPolicy.m10267f(j15, ttlInSeconds2, validitySeconds2, j16, windowSizeSeconds2);
                    return Boolean.valueOf(zM10267f);
                }
            }
            return enumC9174a;
        } catch (IllegalArgumentException e2) {
            AbstractC4012c.m11452d("AuthRepositoryImpl", "Failed to evaluate OTT renewal window (logic error): " + e2.getMessage(), e2);
        } catch (CancellationException e11) {
            throw e11;
        } catch (IllegalStateException e12) {
            AbstractC4012c.m11452d("AuthRepositoryImpl", "Failed to evaluate OTT renewal window (state error): " + e12.getMessage(), e12);
        } catch (Exception e13) {
            AbstractC4012c.m11454f("AuthRepositoryImpl", AbstractC0073a.m162n("Failed to evaluate OTT renewal window (", e13.getClass().getSimpleName(), "): ", e13.getMessage()), null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c0 A[Catch: all -> 0x0033, TRY_ENTER, TryCatch #0 {all -> 0x0033, blocks: (B:14:0x002e, B:41:0x00b2, B:43:0x00ba, B:46:0x00c0, B:47:0x00cb), top: B:55:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m16148d(long j11, AbstractC9529c abstractC9529c) throws Throwable {
        C7621s c7621s;
        Mutex mutex;
        Mutex mutex2;
        C7629w c7629w;
        long j12;
        Mutex mutex3;
        LTTModel lTTModel;
        Throwable th2;
        if (abstractC9529c instanceof C7621s) {
            c7621s = (C7621s) abstractC9529c;
            int i11 = c7621s.f31944M;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7621s.f31944M = i11 - Integer.MIN_VALUE;
            } else {
                c7621s = new C7621s(this, abstractC9529c);
            }
        } else {
            c7621s = new C7621s(this, abstractC9529c);
        }
        Object objM16149e = c7621s.f31942H;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c7621s.f31944M;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(objM16149e);
                c7621s.f31945e = this;
                mutex = this.f31994k;
                c7621s.f31946f = mutex;
                c7621s.f31947s = j11;
                c7621s.f31944M = 1;
                if (mutex.mo14314a(c7621s) != enumC9174a) {
                }
                return enumC9174a;
            }
            if (i12 != 1) {
                if (i12 == 2) {
                    j12 = c7621s.f31947s;
                    mutex3 = c7621s.f31946f;
                    c7629w = (C7629w) c7621s.f31945e;
                    try {
                        AbstractC11267qe.m20542b(objM16149e);
                        lTTModel = (LTTModel) objM16149e;
                        if (lTTModel != null || lTTModel.getId() == j12) {
                            AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT rejected by TGS. Re-authenticating and replacing LTT/FPT/OTT chain.");
                            c7621s.f31945e = mutex3;
                            c7621s.f31946f = null;
                            c7621s.f31944M = 3;
                            c7629w.getClass();
                            AbstractC4012c.m11453e("AuthRepositoryImpl", "Authenticating LTT clearExisting: true");
                            objM16149e = c7629w.m16149e(true, c7621s);
                            if (objM16149e != enumC9174a) {
                                mutex2 = mutex3;
                            }
                            return enumC9174a;
                        }
                        AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT already replaced by a concurrent re-auth; skipping duplicate re-auth.");
                        mutex2 = mutex3;
                        Unit unit = Unit.f28134a;
                        mutex2.mo14315d(null);
                        return unit;
                    } catch (Throwable th3) {
                        th2 = th3;
                        mutex3.mo14315d(null);
                        throw th2;
                    }
                }
                if (i12 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex2 = (Mutex) c7621s.f31945e;
                try {
                    AbstractC11267qe.m20542b(objM16149e);
                } catch (Throwable th4) {
                    th = th4;
                    mutex3 = mutex2;
                    th2 = th;
                    mutex3.mo14315d(null);
                    throw th2;
                }
                if (!((Boolean) objM16149e).booleanValue()) {
                    throw new C8245d("LTT authentication failed.", 800101, 0);
                }
                Unit unit2 = Unit.f28134a;
                mutex2.mo14315d(null);
                return unit2;
            }
            j11 = c7621s.f31947s;
            Mutex mutex4 = c7621s.f31946f;
            C7629w c7629w2 = (C7629w) c7621s.f31945e;
            AbstractC11267qe.m20542b(objM16149e);
            mutex = mutex4;
            this = c7629w2;
            C4206c c4206c = this.f31986c;
            c7621s.f31945e = this;
            c7621s.f31946f = mutex;
            c7621s.f31947s = j11;
            c7621s.f31944M = 2;
            Object objM11601G = c4206c.m11601G(c7621s);
            if (objM11601G != enumC9174a) {
                c7629w = this;
                j12 = j11;
                mutex3 = mutex;
                objM16149e = objM11601G;
                lTTModel = (LTTModel) objM16149e;
                if (lTTModel != null) {
                }
                AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT rejected by TGS. Re-authenticating and replacing LTT/FPT/OTT chain.");
                c7621s.f31945e = mutex3;
                c7621s.f31946f = null;
                c7621s.f31944M = 3;
                c7629w.getClass();
                AbstractC4012c.m11453e("AuthRepositoryImpl", "Authenticating LTT clearExisting: true");
                objM16149e = c7629w.m16149e(true, c7621s);
                if (objM16149e != enumC9174a) {
                    mutex2 = mutex3;
                    if (!((Boolean) objM16149e).booleanValue()) {
                        throw new C8245d("LTT authentication failed.", 800101, 0);
                    }
                    Unit unit3 = Unit.f28134a;
                    mutex2.mo14315d(null);
                    return unit3;
                }
            }
            return enumC9174a;
        } catch (Throwable th5) {
            th = th5;
            mutex2 = mutex;
            mutex3 = mutex2;
            th2 = th;
            mutex3.mo14315d(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0098  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:33:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c1, code lost:
    
        if (r2.m16155k(false, r0) == r1) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00f7, code lost:
    
        if (r12.m11597C(r2, r0) == r1) goto L42;
     */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m16149e(boolean z9, AbstractC9529c abstractC9529c) {
        C7591g c7591g;
        C7629w c7629w;
        boolean z11;
        PublicMetadata publicMetadata;
        AuthResult authResult;
        Token body;
        Token token;
        if (abstractC9529c instanceof C7591g) {
            c7591g = (C7591g) abstractC9529c;
            int i11 = c7591g.f31778Q;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7591g.f31778Q = i11 - Integer.MIN_VALUE;
            } else {
                c7591g = new C7591g(this, abstractC9529c);
            }
        } else {
            c7591g = new C7591g(this, abstractC9529c);
        }
        Object objM16160p = c7591g.f31776L;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c7591g.f31778Q;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM16160p);
            AbstractC4012c.m11453e("AuthRepositoryImpl", "authenticateWithSak");
            c7591g.f31779e = this;
            c7591g.f31775H = z9;
            c7591g.f31778Q = 1;
            objM16160p = m16160p(c7591g);
            if (objM16160p != enumC9174a) {
            }
            return enumC9174a;
        }
        if (i12 == 1) {
            z9 = c7591g.f31775H;
            this = c7591g.f31779e;
            AbstractC11267qe.m20542b(objM16160p);
        } else if (i12 == 2) {
            z11 = c7591g.f31775H;
            publicMetadata = c7591g.f31780f;
            c7629w = c7591g.f31779e;
            AbstractC11267qe.m20542b(objM16160p);
            authResult = (AuthResult) objM16160p;
            if (authResult.getStatus() == AuthResult.Status.FAILURE) {
                AbstractC6317a.m14177u("authenticateWithSak failed: ", authResult.getMsg(), "AuthRepositoryImpl", null);
                return Boolean.FALSE;
            }
            body = authResult.getBody();
            if (body == null) {
                AbstractC4012c.m11452d("AuthRepositoryImpl", "authenticateWithSak succeeded without LTT body", null);
                return Boolean.FALSE;
            }
            if (z11) {
                c7591g.f31779e = c7629w;
                c7591g.f31780f = publicMetadata;
                c7591g.f31781s = body;
                c7591g.f31778Q = 3;
            }
            token = body;
            C4206c c4206c = c7629w.f31986c;
            LTTModel lTTModel = new LTTModel(AbstractC7329l.m15670D(token.m10303a(), "", new C12033a(2), 30), publicMetadata, new Long(publicMetadata.getExpiresAtSeconds().m10764w()));
            c7591g.f31779e = null;
            c7591g.f31780f = null;
            c7591g.f31781s = null;
            c7591g.f31778Q = 4;
        } else if (i12 == 3) {
            token = c7591g.f31781s;
            publicMetadata = c7591g.f31780f;
            c7629w = c7591g.f31779e;
            AbstractC11267qe.m20542b(objM16160p);
            C4206c c4206c2 = c7629w.f31986c;
            LTTModel lTTModel2 = new LTTModel(AbstractC7329l.m15670D(token.m10303a(), "", new C12033a(2), 30), publicMetadata, new Long(publicMetadata.getExpiresAtSeconds().m10764w()));
            c7591g.f31779e = null;
            c7591g.f31780f = null;
            c7591g.f31781s = null;
            c7591g.f31778Q = 4;
        } else {
            if (i12 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objM16160p);
        }
        return Boolean.TRUE;
        PublicMetadata publicMetadata2 = (PublicMetadata) objM16160p;
        C0138j0 c0138j0 = new C0138j0(5);
        C6800f c6800f = this.f31984a;
        c7591g.f31779e = this;
        c7591g.f31780f = publicMetadata2;
        c7591g.f31775H = z9;
        c7591g.f31778Q = 2;
        Object objM14984c = c6800f.m14984c(c0138j0, publicMetadata2, c7591g);
        if (objM14984c != enumC9174a) {
            c7629w = this;
            z11 = z9;
            publicMetadata = publicMetadata2;
            objM16160p = objM14984c;
            authResult = (AuthResult) objM16160p;
            if (authResult.getStatus() == AuthResult.Status.FAILURE) {
                AbstractC6317a.m14177u("authenticateWithSak failed: ", authResult.getMsg(), "AuthRepositoryImpl", null);
                return Boolean.FALSE;
            }
            body = authResult.getBody();
            if (body == null) {
                AbstractC4012c.m11452d("AuthRepositoryImpl", "authenticateWithSak succeeded without LTT body", null);
                return Boolean.FALSE;
            }
            if (z11) {
                c7591g.f31779e = c7629w;
                c7591g.f31780f = publicMetadata;
                c7591g.f31781s = body;
                c7591g.f31778Q = 3;
            }
            token = body;
            C4206c c4206c3 = c7629w.f31986c;
            LTTModel lTTModel3 = new LTTModel(AbstractC7329l.m15670D(token.m10303a(), "", new C12033a(2), 30), publicMetadata, new Long(publicMetadata.getExpiresAtSeconds().m10764w()));
            c7591g.f31779e = null;
            c7591g.f31780f = null;
            c7591g.f31781s = null;
            c7591g.f31778Q = 4;
        }
        return enumC9174a;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c7 A[Catch: all -> 0x0057, TryCatch #3 {all -> 0x0057, blocks: (B:21:0x0052, B:51:0x00ed, B:53:0x00f5, B:26:0x0063, B:43:0x00c3, B:45:0x00c7, B:47:0x00cf, B:67:0x0148, B:68:0x014f), top: B:90:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00cf A[Catch: all -> 0x0057, TryCatch #3 {all -> 0x0057, blocks: (B:21:0x0052, B:51:0x00ed, B:53:0x00f5, B:26:0x0063, B:43:0x00c3, B:45:0x00c7, B:47:0x00cf, B:67:0x0148, B:68:0x014f), top: B:90:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f5 A[Catch: all -> 0x0057, TRY_LEAVE, TryCatch #3 {all -> 0x0057, blocks: (B:21:0x0052, B:51:0x00ed, B:53:0x00f5, B:26:0x0063, B:43:0x00c3, B:45:0x00c7, B:47:0x00cf, B:67:0x0148, B:68:0x014f), top: B:90:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x011a  */
    /* JADX WARN: Code duplicated, block: B:56:0x011b A[PHI: r3 r6 r11 r13 r14
      0x011b: PHI (r3v12 ??) = (r3v23 ??), (r3v24 ??) binds: [B:46:0x00cd, B:55:0x011a] A[DONT_GENERATE, DONT_INLINE]
      0x011b: PHI (r6v10 ??) = (r6v15 ??), (r6v16 ??) binds: [B:46:0x00cd, B:55:0x011a] A[DONT_GENERATE, DONT_INLINE]
      0x011b: PHI (r11v20 boolean) = (r11v18 boolean), (r11v21 boolean) binds: [B:46:0x00cd, B:55:0x011a] A[DONT_GENERATE, DONT_INLINE]
      0x011b: PHI (r13v14 ??) = (r13v32 ??), (r13v33 ??) binds: [B:46:0x00cd, B:55:0x011a] A[DONT_GENERATE, DONT_INLINE]
      0x011b: PHI (r14v15 com.sec.spac.core.data.local.db.model.LTTModel) = (r14v12 com.sec.spac.core.data.local.db.model.LTTModel), (r14v20 com.sec.spac.core.data.local.db.model.LTTModel) binds: [B:46:0x00cd, B:55:0x011a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:67:0x0148 A[Catch: all -> 0x0057, TRY_ENTER, TryCatch #3 {all -> 0x0057, blocks: (B:21:0x0052, B:51:0x00ed, B:53:0x00f5, B:26:0x0063, B:43:0x00c3, B:45:0x00c7, B:47:0x00cf, B:67:0x0148, B:68:0x014f), top: B:90:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0162  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code duplicated, block: B:80:0x0176  */
    /* JADX WARN: Code duplicated, block: B:84:0x0184 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:85:0x0185  */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x012e, code lost:
    
        if (r14 == r2) goto L83;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:53:0x00f5, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0069: MOVE (r11 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]), block:B:28:0x0068 */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [np.w] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r11v0, types: [np.w] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10, types: [np.w] */
    /* JADX WARN: Type inference failed for: r11v13, types: [np.w] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v33 */
    /* JADX WARN: Type inference failed for: r11v34 */
    /* JADX WARN: Type inference failed for: r11v35 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v22, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v29 */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [np.w] */
    /* JADX WARN: Type inference failed for: r13v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15, types: [kotlin.jvm.internal.s] */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v18, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v3, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r13v30 */
    /* JADX WARN: Type inference failed for: r13v31 */
    /* JADX WARN: Type inference failed for: r13v32 */
    /* JADX WARN: Type inference failed for: r13v33 */
    /* JADX WARN: Type inference failed for: r13v34 */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10, types: [kotlin.jvm.internal.s] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v3, types: [kotlin.jvm.internal.s] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [kotlin.jvm.internal.s] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v8, types: [np.w] */
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m16150f(boolean z9, boolean z11, AbstractC9529c abstractC9529c) throws Throwable {
        C7619r c7619r;
        ?? r14;
        Object obj;
        ?? r11;
        ?? r12;
        C8248g e2;
        ?? r13;
        ?? r5;
        long j11;
        ?? r15;
        Object objM16150f;
        ?? r16;
        Object objM11601G;
        ?? r17;
        boolean z12;
        ?? r18;
        ?? r19;
        ?? r20;
        LTTModel lTTModel;
        Object objM11652F;
        LTTModel lTTModel2;
        ?? r110;
        ?? r21;
        ?? r22;
        ?? r111;
        ?? r23;
        ?? r24;
        int iIntValue;
        ?? r112;
        ?? r113;
        ?? r114;
        ?? r25;
        ?? r115;
        ?? r116;
        ?? r1 = "OTTs already present for LTT ";
        if (abstractC9529c instanceof C7619r) {
            c7619r = (C7619r) abstractC9529c;
            int i11 = c7619r.f31935Y;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7619r.f31935Y = i11 - Integer.MIN_VALUE;
            } else {
                c7619r = new C7619r(this, abstractC9529c);
            }
        } else {
            c7619r = new C7619r(this, abstractC9529c);
        }
        Object obj2 = c7619r.f31933Q;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        ?? r26 = c7619r.f31935Y;
        try {
            try {
                switch (r26) {
                    case 0:
                        AbstractC11267qe.m20542b(obj2);
                        C6414s c6414s = new C6414s();
                        c6414s.f28154a = -1L;
                        try {
                            C7414b c7414b = this.f31993j;
                            c7619r.f31936e = this;
                            c7619r.f31937f = c6414s;
                            c7619r.f31938s = c7414b;
                            c7619r.f31931L = z9;
                            c7619r.f31932M = z11;
                            c7619r.f31935Y = 1;
                            if (c7414b.mo14314a(c7619r) != enumC9174a) {
                                r14 = z11;
                                z11 = c7414b;
                                r26 = c6414s;
                                this = this;
                                r16 = z9;
                                try {
                                    C4206c c4206c = r11.f31986c;
                                    c7619r.f31936e = r11;
                                    c7619r.f31937f = r26;
                                    c7619r.f31938s = z11;
                                    c7619r.f31931L = r16;
                                    c7619r.f31932M = r14;
                                    c7619r.f31935Y = 2;
                                    objM11601G = c4206c.m11601G(c7619r);
                                    if (objM11601G != enumC9174a) {
                                        r17 = r11;
                                        z12 = r14 == true ? 1 : 0;
                                        obj2 = objM11601G;
                                        r20 = r26;
                                        r19 = r16;
                                        r18 = z11;
                                        lTTModel = (LTTModel) obj2;
                                        if (lTTModel == null) {
                                            throw new C8242a("LTT not found or expired", null, 4);
                                        }
                                        r20.f28154a = lTTModel.getId();
                                        r22 = r20;
                                        r21 = r17;
                                        r110 = r18;
                                        if (r19 == 0) {
                                            ?? r117 = r110;
                                            ?? r118 = r22;
                                            ?? r27 = r21;
                                            c7619r.f31936e = r27;
                                            c7619r.f31937f = r118;
                                            c7619r.f31938s = r117;
                                            c7619r.f31930H = null;
                                            c7619r.f31931L = z12;
                                            c7619r.f31935Y = 4;
                                            Object objM16152h = r27.m16152h(lTTModel, c7619r);
                                            r1 = r27;
                                            r116 = r117;
                                            r115 = r118;
                                        } else {
                                            C4208e c4208e = r17.f31987d;
                                            long id2 = lTTModel.getId();
                                            c7619r.f31936e = r17;
                                            c7619r.f31937f = r20;
                                            c7619r.f31938s = r18;
                                            c7619r.f31930H = lTTModel;
                                            c7619r.f31931L = z12;
                                            c7619r.f31935Y = 3;
                                            objM11652F = c4208e.m11652F(id2, c7619r);
                                            if (objM11652F != enumC9174a) {
                                                obj2 = objM11652F;
                                                lTTModel2 = lTTModel;
                                                r24 = r20;
                                                r23 = r17;
                                                r111 = r18;
                                                iIntValue = ((Number) obj2).intValue();
                                                if (iIntValue > 0) {
                                                    lTTModel = lTTModel2;
                                                    r22 = r24;
                                                    r21 = r23;
                                                    r110 = r111;
                                                    ?? r119 = r110;
                                                    ?? r1110 = r22;
                                                    ?? r28 = r21;
                                                    c7619r.f31936e = r28;
                                                    c7619r.f31937f = r1110;
                                                    c7619r.f31938s = r119;
                                                    c7619r.f31930H = null;
                                                    c7619r.f31931L = z12;
                                                    c7619r.f31935Y = 4;
                                                    Object objM16152h2 = r28.m16152h(lTTModel, c7619r);
                                                    r1 = r28;
                                                    r116 = r119;
                                                    r115 = r1110;
                                                } else {
                                                    AbstractC4012c.m11453e("AuthRepositoryImpl", "OTTs already present for LTT " + lTTModel2.getId() + " (count=" + iIntValue + "); skipping duplicate issuance");
                                                    r112 = z12 ? 1 : 0;
                                                    r113 = r23;
                                                    r25 = r24;
                                                    r114 = r111;
                                                }
                                                try {
                                                    r114.mo14315d(null);
                                                    return Boolean.TRUE;
                                                } catch (C8248g e11) {
                                                    ?? r120 = r112;
                                                    r12 = r113;
                                                    e2 = e11;
                                                    r13 = r120 == true ? 1 : 0;
                                                    r5 = r25;
                                                    if (r13 != 0) {
                                                        throw e2;
                                                    }
                                                    j11 = r5.f28154a;
                                                    c7619r.f31936e = r12;
                                                    c7619r.f31937f = null;
                                                    c7619r.f31938s = null;
                                                    c7619r.f31930H = null;
                                                    c7619r.f31935Y = 5;
                                                    if (r12.m16148d(j11, c7619r) != enumC9174a) {
                                                        r15 = r12;
                                                        c7619r.f31936e = null;
                                                        c7619r.f31935Y = 6;
                                                        objM16150f = r15.m16150f(false, false, c7619r);
                                                        if (objM16150f == enumC9174a) {
                                                            return objM16150f;
                                                        }
                                                    }
                                                    return enumC9174a;
                                                }
                                            }
                                        }
                                    }
                                    break;
                                } catch (Throwable th2) {
                                    th = th2;
                                    try {
                                        z11.mo14315d(null);
                                        throw th;
                                    } catch (C8248g e12) {
                                        r12 = r11;
                                        e2 = e12;
                                        r13 = r14;
                                        r5 = r26;
                                        if (r13 != 0) {
                                            throw e2;
                                        }
                                        j11 = r5.f28154a;
                                        c7619r.f31936e = r12;
                                        c7619r.f31937f = null;
                                        c7619r.f31938s = null;
                                        c7619r.f31930H = null;
                                        c7619r.f31935Y = 5;
                                        if (r12.m16148d(j11, c7619r) != enumC9174a) {
                                            r15 = r12;
                                            c7619r.f31936e = null;
                                            c7619r.f31935Y = 6;
                                            objM16150f = r15.m16150f(false, false, c7619r);
                                            if (objM16150f == enumC9174a) {
                                                return objM16150f;
                                            }
                                        }
                                        return enumC9174a;
                                    }
                                }
                            }
                        } catch (C8248g e13) {
                            r12 = this;
                            e2 = e13;
                            r5 = c6414s;
                            r13 = z11;
                            if (r13 != 0) {
                                throw e2;
                            }
                            j11 = r5.f28154a;
                            c7619r.f31936e = r12;
                            c7619r.f31937f = null;
                            c7619r.f31938s = null;
                            c7619r.f31930H = null;
                            c7619r.f31935Y = 5;
                            if (r12.m16148d(j11, c7619r) != enumC9174a) {
                                r15 = r12;
                                c7619r.f31936e = null;
                                c7619r.f31935Y = 6;
                                objM16150f = r15.m16150f(false, false, c7619r);
                                if (objM16150f == enumC9174a) {
                                    return objM16150f;
                                }
                            }
                            return enumC9174a;
                        }
                        return enumC9174a;
                    case 1:
                        boolean z13 = c7619r.f31932M;
                        boolean z14 = c7619r.f31931L;
                        Mutex mutex = c7619r.f31938s;
                        C6414s c6414s2 = c7619r.f31937f;
                        C7629w c7629w = c7619r.f31936e;
                        try {
                            AbstractC11267qe.m20542b(obj2);
                            r14 = z13;
                            z11 = mutex;
                            r11 = c7629w;
                            r26 = c6414s2;
                            r16 = z14;
                            C4206c c4206c2 = r11.f31986c;
                            c7619r.f31936e = r11;
                            c7619r.f31937f = r26;
                            c7619r.f31938s = z11;
                            c7619r.f31931L = r16;
                            c7619r.f31932M = r14;
                            c7619r.f31935Y = 2;
                            objM11601G = c4206c2.m11601G(c7619r);
                            if (objM11601G != enumC9174a) {
                                r17 = r11;
                                z12 = r14 == true ? 1 : 0;
                                obj2 = objM11601G;
                                r20 = r26;
                                r19 = r16;
                                r18 = z11;
                                lTTModel = (LTTModel) obj2;
                                if (lTTModel == null) {
                                    throw new C8242a("LTT not found or expired", null, 4);
                                }
                                r20.f28154a = lTTModel.getId();
                                r22 = r20;
                                r21 = r17;
                                r110 = r18;
                                if (r19 == 0) {
                                    ?? r1111 = r110;
                                    ?? r1112 = r22;
                                    ?? r29 = r21;
                                    c7619r.f31936e = r29;
                                    c7619r.f31937f = r1112;
                                    c7619r.f31938s = r1111;
                                    c7619r.f31930H = null;
                                    c7619r.f31931L = z12;
                                    c7619r.f31935Y = 4;
                                    Object objM16152h3 = r29.m16152h(lTTModel, c7619r);
                                    r1 = r29;
                                    r116 = r1111;
                                    r115 = r1112;
                                } else {
                                    C4208e c4208e2 = r17.f31987d;
                                    long id3 = lTTModel.getId();
                                    c7619r.f31936e = r17;
                                    c7619r.f31937f = r20;
                                    c7619r.f31938s = r18;
                                    c7619r.f31930H = lTTModel;
                                    c7619r.f31931L = z12;
                                    c7619r.f31935Y = 3;
                                    objM11652F = c4208e2.m11652F(id3, c7619r);
                                    if (objM11652F != enumC9174a) {
                                        obj2 = objM11652F;
                                        lTTModel2 = lTTModel;
                                        r24 = r20;
                                        r23 = r17;
                                        r111 = r18;
                                        iIntValue = ((Number) obj2).intValue();
                                        if (iIntValue > 0) {
                                            lTTModel = lTTModel2;
                                            r22 = r24;
                                            r21 = r23;
                                            r110 = r111;
                                            ?? r1113 = r110;
                                            ?? r1114 = r22;
                                            ?? r210 = r21;
                                            c7619r.f31936e = r210;
                                            c7619r.f31937f = r1114;
                                            c7619r.f31938s = r1113;
                                            c7619r.f31930H = null;
                                            c7619r.f31931L = z12;
                                            c7619r.f31935Y = 4;
                                            Object objM16152h4 = r210.m16152h(lTTModel, c7619r);
                                            r1 = r210;
                                            r116 = r1113;
                                            r115 = r1114;
                                            break;
                                        } else {
                                            AbstractC4012c.m11453e("AuthRepositoryImpl", "OTTs already present for LTT " + lTTModel2.getId() + " (count=" + iIntValue + "); skipping duplicate issuance");
                                            r112 = z12 ? 1 : 0;
                                            r113 = r23;
                                            r25 = r24;
                                            r114 = r111;
                                        }
                                        r114.mo14315d(null);
                                        return Boolean.TRUE;
                                    }
                                }
                            }
                            break;
                        } catch (C8248g e14) {
                            e2 = e14;
                            r12 = c7629w;
                            r5 = c6414s2;
                            r13 = z13;
                            if (r13 != 0) {
                                throw e2;
                            }
                            j11 = r5.f28154a;
                            c7619r.f31936e = r12;
                            c7619r.f31937f = null;
                            c7619r.f31938s = null;
                            c7619r.f31930H = null;
                            c7619r.f31935Y = 5;
                            if (r12.m16148d(j11, c7619r) != enumC9174a) {
                                r15 = r12;
                                c7619r.f31936e = null;
                                c7619r.f31935Y = 6;
                                objM16150f = r15.m16150f(false, false, c7619r);
                                if (objM16150f == enumC9174a) {
                                    return objM16150f;
                                }
                            }
                            return enumC9174a;
                        }
                        return enumC9174a;
                    case 2:
                        z12 = c7619r.f31932M;
                        boolean z15 = c7619r.f31931L;
                        Mutex mutex2 = c7619r.f31938s;
                        C6414s c6414s3 = c7619r.f31937f;
                        C7629w c7629w2 = c7619r.f31936e;
                        AbstractC11267qe.m20542b(obj2);
                        r20 = c6414s3;
                        r17 = c7629w2;
                        r19 = z15;
                        r18 = mutex2;
                        lTTModel = (LTTModel) obj2;
                        if (lTTModel == null) {
                            throw new C8242a("LTT not found or expired", null, 4);
                        }
                        r20.f28154a = lTTModel.getId();
                        r22 = r20;
                        r21 = r17;
                        r110 = r18;
                        if (r19 == 0) {
                            ?? r1115 = r110;
                            ?? r1116 = r22;
                            ?? r211 = r21;
                            c7619r.f31936e = r211;
                            c7619r.f31937f = r1116;
                            c7619r.f31938s = r1115;
                            c7619r.f31930H = null;
                            c7619r.f31931L = z12;
                            c7619r.f31935Y = 4;
                            Object objM16152h5 = r211.m16152h(lTTModel, c7619r);
                            r1 = r211;
                            r116 = r1115;
                            r115 = r1116;
                            break;
                        } else {
                            C4208e c4208e3 = r17.f31987d;
                            long id4 = lTTModel.getId();
                            c7619r.f31936e = r17;
                            c7619r.f31937f = r20;
                            c7619r.f31938s = r18;
                            c7619r.f31930H = lTTModel;
                            c7619r.f31931L = z12;
                            c7619r.f31935Y = 3;
                            objM11652F = c4208e3.m11652F(id4, c7619r);
                            if (objM11652F != enumC9174a) {
                                obj2 = objM11652F;
                                lTTModel2 = lTTModel;
                                r24 = r20;
                                r23 = r17;
                                r111 = r18;
                                iIntValue = ((Number) obj2).intValue();
                                if (iIntValue > 0) {
                                    lTTModel = lTTModel2;
                                    r22 = r24;
                                    r21 = r23;
                                    r110 = r111;
                                    ?? r1117 = r110;
                                    ?? r1118 = r22;
                                    ?? r212 = r21;
                                    c7619r.f31936e = r212;
                                    c7619r.f31937f = r1118;
                                    c7619r.f31938s = r1117;
                                    c7619r.f31930H = null;
                                    c7619r.f31931L = z12;
                                    c7619r.f31935Y = 4;
                                    Object objM16152h6 = r212.m16152h(lTTModel, c7619r);
                                    r1 = r212;
                                    r116 = r1117;
                                    r115 = r1118;
                                    break;
                                } else {
                                    AbstractC4012c.m11453e("AuthRepositoryImpl", "OTTs already present for LTT " + lTTModel2.getId() + " (count=" + iIntValue + "); skipping duplicate issuance");
                                    r112 = z12 ? 1 : 0;
                                    r113 = r23;
                                    r25 = r24;
                                    r114 = r111;
                                }
                                r114.mo14315d(null);
                                return Boolean.TRUE;
                            }
                        }
                        return enumC9174a;
                    case 3:
                        z12 = c7619r.f31931L;
                        lTTModel2 = c7619r.f31930H;
                        Mutex mutex3 = c7619r.f31938s;
                        C6414s c6414s4 = c7619r.f31937f;
                        C7629w c7629w3 = c7619r.f31936e;
                        AbstractC11267qe.m20542b(obj2);
                        r24 = c6414s4;
                        r23 = c7629w3;
                        r111 = mutex3;
                        iIntValue = ((Number) obj2).intValue();
                        if (iIntValue > 0) {
                            lTTModel = lTTModel2;
                            r22 = r24;
                            r21 = r23;
                            r110 = r111;
                            ?? r1119 = r110;
                            ?? r11110 = r22;
                            ?? r213 = r21;
                            c7619r.f31936e = r213;
                            c7619r.f31937f = r11110;
                            c7619r.f31938s = r1119;
                            c7619r.f31930H = null;
                            c7619r.f31931L = z12;
                            c7619r.f31935Y = 4;
                            Object objM16152h7 = r213.m16152h(lTTModel, c7619r);
                            r1 = r213;
                            r116 = r1119;
                            r115 = r11110;
                            break;
                        } else {
                            AbstractC4012c.m11453e("AuthRepositoryImpl", "OTTs already present for LTT " + lTTModel2.getId() + " (count=" + iIntValue + "); skipping duplicate issuance");
                            r112 = z12 ? 1 : 0;
                            r113 = r23;
                            r25 = r24;
                            r114 = r111;
                        }
                        r114.mo14315d(null);
                        return Boolean.TRUE;
                    case 4:
                        z12 = c7619r.f31931L;
                        Mutex mutex4 = c7619r.f31938s;
                        C6414s c6414s5 = c7619r.f31937f;
                        C7629w c7629w4 = c7619r.f31936e;
                        AbstractC11267qe.m20542b(obj2);
                        r1 = c7629w4;
                        r116 = mutex4;
                        r115 = c6414s5;
                        r25 = r115;
                        z11 = r116;
                        z9 = z12;
                        this = r1;
                        r113 = this;
                        r112 = z9;
                        r114 = z11;
                        r114.mo14315d(null);
                        return Boolean.TRUE;
                    case 5:
                        C7629w c7629w5 = c7619r.f31936e;
                        AbstractC11267qe.m20542b(obj2);
                        r15 = c7629w5;
                        c7619r.f31936e = null;
                        c7619r.f31935Y = 6;
                        objM16150f = r15.m16150f(false, false, c7619r);
                        if (objM16150f == enumC9174a) {
                            return enumC9174a;
                        }
                        return objM16150f;
                    case 6:
                        AbstractC11267qe.m20542b(obj2);
                        return obj2;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th3) {
                r26 = z11;
                z11 = z9;
                th = th3;
                r14 = this;
                r11 = r1;
            }
        } catch (Throwable th4) {
            th = th4;
            r14 = this;
            r11 = obj;
        }
    }

    /* JADX INFO: renamed from: g */
    public final String m16151g() {
        try {
            return this.f31990g.m21511c();
        } catch (Exception e2) {
            AbstractC2834b.m8480A("Failed to read app instance id for renewal jitter: ", e2.getMessage(), "AuthRepositoryImpl", null);
            return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:? A[LOOP:0: B:20:0x0058->B:30:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004d, code lost:
    
        if (r15 == r1) goto L24;
     */
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m16152h(LTTModel lTTModel, AbstractC9529c abstractC9529c) {
        C7617q c7617q;
        C7629w c7629w;
        Iterator it;
        C4208e c4208e;
        OTTModel oTTModel;
        if (abstractC9529c instanceof C7617q) {
            c7617q = (C7617q) abstractC9529c;
            int i11 = c7617q.f31923M;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7617q.f31923M = i11 - Integer.MIN_VALUE;
            } else {
                c7617q = new C7617q(this, abstractC9529c);
            }
        } else {
            c7617q = new C7617q(this, abstractC9529c);
        }
        Object objM16145a = c7617q.f31921H;
        Object obj = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c7617q.f31923M;
        if (i12 != 0) {
            if (i12 == 1) {
                lTTModel = c7617q.f31925f;
                this = c7617q.f31924e;
                AbstractC11267qe.m20542b(objM16145a);
            } else {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = c7617q.f31926s;
                lTTModel = c7617q.f31925f;
                c7629w = c7617q.f31924e;
                AbstractC11267qe.m20542b(objM16145a);
            }
            while (it.hasNext()) {
                OTTModel oTTModel2 = (OTTModel) it.next();
                c4208e = c7629w.f31987d;
                oTTModel = new OTTModel(oTTModel2.getOtt(), oTTModel2.getOttSalt(), oTTModel2.getPublicMetadata(), oTTModel2.getTtlInSeconds(), new Long(lTTModel.getId()));
                c7617q.f31924e = c7629w;
                c7617q.f31925f = lTTModel;
                c7617q.f31926s = it;
                c7617q.f31923M = 2;
                if (c4208e.m11678y(oTTModel, c7617q) == obj) {
                    return obj;
                }
            }
            return Boolean.TRUE;
        }
        AbstractC11267qe.m20542b(objM16145a);
        c7617q.f31924e = this;
        c7617q.f31925f = lTTModel;
        c7617q.f31923M = 1;
        objM16145a = m16145a(lTTModel, c7617q);
        c7629w = this;
        it = ((List) objM16145a).iterator();
        while (it.hasNext()) {
            OTTModel oTTModel3 = (OTTModel) it.next();
            c4208e = c7629w.f31987d;
            oTTModel = new OTTModel(oTTModel3.getOtt(), oTTModel3.getOttSalt(), oTTModel3.getPublicMetadata(), oTTModel3.getTtlInSeconds(), new Long(lTTModel.getId()));
            c7617q.f31924e = c7629w;
            c7617q.f31925f = lTTModel;
            c7617q.f31926s = it;
            c7617q.f31923M = 2;
            if (c4208e.m11678y(oTTModel, c7617q) == obj) {
                return obj;
            }
        }
        return Boolean.TRUE;
    }

    /* JADX INFO: renamed from: i */
    public final Object m16153i(AbstractC9529c abstractC9529c) throws Throwable {
        AbstractC4012c.m11453e("AuthRepositoryImpl", "Clearing all tokens from local database");
        Object objM16155k = m16155k(true, abstractC9529c);
        return objM16155k == EnumC9174a.COROUTINE_SUSPENDED ? objM16155k : Unit.f28134a;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:40:0x00de  */
    /* JADX WARN: Code duplicated, block: B:44:0x0108  */
    /* JADX WARN: Code duplicated, block: B:46:0x014f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0152  */
    /* JADX WARN: Code duplicated, block: B:51:0x0163  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX INFO: renamed from: j */
    public final Object m16154j(LTTModel lTTModel, AbstractC9529c abstractC9529c) {
        C7627v c7627v;
        LTTModel lTTModel2;
        Object objM16159o;
        PublicMetadata publicMetadata;
        LTTModel lTTModel3;
        PublicMetadata publicMetadata2;
        Pair pair;
        Long ttlInSeconds;
        long jLongValue;
        long jMin;
        ArrayList arrayList;
        Long l11;
        Long l12;
        C7629w c7629w = this;
        if (abstractC9529c instanceof C7627v) {
            c7627v = (C7627v) abstractC9529c;
            int i11 = c7627v.f31975M;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7627v.f31975M = i11 - Integer.MIN_VALUE;
            } else {
                c7627v = new C7627v(c7629w, abstractC9529c);
            }
        } else {
            c7627v = new C7627v(c7629w, abstractC9529c);
        }
        C7627v c7627v2 = c7627v;
        Object obj = c7627v2.f31973H;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c7627v2.f31975M;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            if (lTTModel.getLtt().length() == 0) {
                throw new C8242a("LTT not found or expired", null, 4);
            }
            PublicMetadata publicMetadata3 = lTTModel.getPublicMetadata();
            if (publicMetadata3 == null) {
                AbstractC4012c.m11452d("AuthRepositoryImpl", "No token validation policy present for ltt", null);
                throw new C8247f("No token validation policy present for ltt", 4);
            }
            c7627v2.f31976e = c7629w;
            lTTModel2 = lTTModel;
            c7627v2.f31977f = lTTModel2;
            c7627v2.f31978s = publicMetadata3;
            c7627v2.f31975M = 1;
            objM16159o = c7629w.m16159o(c7627v2);
            if (objM16159o != enumC9174a) {
                publicMetadata = publicMetadata3;
            }
            return enumC9174a;
        }
        if (i12 == 1) {
            PublicMetadata publicMetadata4 = c7627v2.f31978s;
            lTTModel2 = (LTTModel) c7627v2.f31977f;
            C7629w c7629w2 = (C7629w) c7627v2.f31976e;
            AbstractC11267qe.m20542b(obj);
            publicMetadata = publicMetadata4;
            c7629w = c7629w2;
            objM16159o = obj;
        } else {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            PublicMetadata publicMetadata5 = (PublicMetadata) c7627v2.f31977f;
            lTTModel3 = (LTTModel) c7627v2.f31976e;
            AbstractC11267qe.m20542b(obj);
            publicMetadata2 = publicMetadata5;
        }
        pair = (Pair) obj;
        if (pair != null) {
            throw new C8249h("Error during staged ott/fpt issuance", 800200, null, 4);
        }
        TGSResponse tGSResponse = (TGSResponse) pair.f28131a;
        StagedFptCredentials stagedFptCredentials = (StagedFptCredentials) pair.f28132b;
        ttlInSeconds = lTTModel3.getTtlInSeconds();
        if (ttlInSeconds != null) {
            jLongValue = ttlInSeconds.longValue();
        } else {
            jLongValue = Long.MAX_VALUE;
        }
        jMin = Math.min(publicMetadata2.getExpiresAtSeconds().m10764w(), jLongValue);
        List<Pair> ottList = tGSResponse.getOttList();
        arrayList = new ArrayList(AbstractC7333p.m15774d(ottList, 10));
        for (Pair pair2 : ottList) {
            String strM15670D = AbstractC7329l.m15670D(((Token) pair2.f28131a).m10303a(), "", new C12033a(2), 30);
            byte[] bytes = (byte[]) pair2.f28132b;
            AbstractC6405j.m14278f(bytes, "bytes");
            String strM15670D2 = AbstractC7329l.m15670D(bytes, "", new C12033a(2), 30);
            Long l13 = new Long(jMin);
            l11 = new Long(lTTModel3.getId());
            if (l11.longValue() > 0) {
                l12 = l11;
            } else {
                l12 = null;
            }
            arrayList.add(new OTTModel(strM15670D, strM15670D2, publicMetadata2, l13, l12));
        }
        return new C7588f(lTTModel3, arrayList, stagedFptCredentials);
        LTTModel lTTModel4 = lTTModel2;
        PublicMetadata publicMetadata6 = (PublicMetadata) objM16159o;
        C6815m0 c6815m0 = c7629w.f31985b;
        C0138j0 c0138j0 = new C0138j0(5);
        String hex = lTTModel4.getLtt();
        AbstractC6405j.m14278f(hex, "hex");
        if (hex.length() % 2 != 0) {
            throw new IllegalStateException("Must have an even length");
        }
        int length = hex.length() / 2;
        byte[] bArr = new byte[length];
        int i13 = 0;
        while (i13 < length) {
            int i14 = i13 + 1;
            bArr[i13] = (byte) Integer.parseInt(hex, i13 * 2, i14 * 2, 16);
            i13 = i14;
        }
        c7627v2.f31976e = lTTModel4;
        c7627v2.f31977f = publicMetadata6;
        c7627v2.f31978s = null;
        c7627v2.f31975M = 2;
        Object objM15000f = c6815m0.m15000f(c0138j0, bArr, publicMetadata, publicMetadata6, c7627v2);
        if (objM15000f != enumC9174a) {
            lTTModel3 = lTTModel4;
            publicMetadata2 = publicMetadata6;
            obj = objM15000f;
            pair = (Pair) obj;
            if (pair != null) {
                throw new C8249h("Error during staged ott/fpt issuance", 800200, null, 4);
            }
            TGSResponse tGSResponse2 = (TGSResponse) pair.f28131a;
            StagedFptCredentials stagedFptCredentials2 = (StagedFptCredentials) pair.f28132b;
            ttlInSeconds = lTTModel3.getTtlInSeconds();
            if (ttlInSeconds != null) {
                jLongValue = ttlInSeconds.longValue();
            } else {
                jLongValue = Long.MAX_VALUE;
            }
            jMin = Math.min(publicMetadata2.getExpiresAtSeconds().m10764w(), jLongValue);
            List<Pair> ottList2 = tGSResponse2.getOttList();
            arrayList = new ArrayList(AbstractC7333p.m15774d(ottList2, 10));
            while (r0.hasNext()) {
                String strM15670D3 = AbstractC7329l.m15670D(((Token) pair2.f28131a).m10303a(), "", new C12033a(2), 30);
                byte[] bytes2 = (byte[]) pair2.f28132b;
                AbstractC6405j.m14278f(bytes2, "bytes");
                String strM15670D4 = AbstractC7329l.m15670D(bytes2, "", new C12033a(2), 30);
                Long l14 = new Long(jMin);
                l11 = new Long(lTTModel3.getId());
                if (l11.longValue() > 0) {
                    l12 = l11;
                } else {
                    l12 = null;
                }
                arrayList.add(new OTTModel(strM15670D3, strM15670D4, publicMetadata2, l14, l12));
            }
            return new C7588f(lTTModel3, arrayList, stagedFptCredentials2);
        }
        return enumC9174a;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d1 A[Catch: all -> 0x003b, PHI: r2 r11 r13
      0x00d1: PHI (r2v8 ??) = (r2v16 ??), (r2v17 ??) binds: [B:44:0x00ce, B:29:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x00d1: PHI (r11v6 kotlinx.coroutines.sync.Mutex) = (r11v5 kotlinx.coroutines.sync.Mutex), (r11v25 kotlinx.coroutines.sync.Mutex) binds: [B:44:0x00ce, B:29:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x00d1: PHI (r13v11 ??) = (r13v17 ??), (r13v16 ??) binds: [B:44:0x00ce, B:29:0x005d] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #2 {all -> 0x003b, blocks: (B:16:0x0036, B:46:0x00d1, B:43:0x00c0), top: B:67:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e6 A[Catch: all -> 0x0051, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0051, blocks: (B:23:0x004c, B:51:0x00e6, B:28:0x005a, B:31:0x0067, B:39:0x00a2), top: B:67:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00fe, code lost:
    
        if (r11 == r1) goto L56;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r11v0, types: [np.w] */
    /* JADX WARN: Type inference failed for: r11v1, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r11v15, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v30 */
    /* JADX WARN: Type inference failed for: r11v31 */
    /* JADX WARN: Type inference failed for: r11v4, types: [np.w] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15, types: [np.w] */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r13v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [np.w] */
    /* JADX WARN: Type inference failed for: r2v8, types: [np.w] */
    /* JADX WARN: Type inference failed for: r2v9, types: [np.w] */
    /* JADX INFO: renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m16155k(boolean z9, AbstractC9529c abstractC9529c) throws Throwable {
        C7597i c7597i;
        ?? r13;
        Mutex mutex;
        ?? r11;
        ?? r5;
        ?? r14;
        Mutex mutex2;
        C4208e c4208e;
        ?? r15;
        ?? r12;
        C6815m0 c6815m0;
        ?? r16;
        ?? r17;
        ?? r18;
        ?? r19;
        Object objM10394c;
        if (abstractC9529c instanceof C7597i) {
            c7597i = (C7597i) abstractC9529c;
            int i11 = c7597i.f31807M;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7597i.f31807M = i11 - Integer.MIN_VALUE;
            } else {
                c7597i = new C7597i(this, abstractC9529c);
            }
        } else {
            c7597i = new C7597i(this, abstractC9529c);
        }
        Object obj = c7597i.f31805H;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c7597i.f31807M;
        Unit unit = Unit.f28134a;
        try {
            try {
                if (i12 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    AbstractC0878d0.m2371m(this.f31995l.f25365b);
                    AbstractC0878d0.m2371m(this.f31985b.f29667g.f25365b);
                    c7597i.f31808e = this;
                    C7414b c7414b = this.f31993j;
                    c7597i.f31809f = c7414b;
                    c7597i.f31810s = z9;
                    c7597i.f31807M = 1;
                    if (c7414b.mo14314a(c7597i) != enumC9174a) {
                        r13 = z9;
                        mutex = c7414b;
                        this = this;
                    }
                    return enumC9174a;
                }
                if (i12 == 1) {
                    boolean z11 = c7597i.f31810s;
                    Mutex mutex3 = c7597i.f31809f;
                    C7629w c7629w = c7597i.f31808e;
                    AbstractC11267qe.m20542b(obj);
                    r13 = z11;
                    mutex = mutex3;
                    r11 = c7629w;
                } else {
                    if (i12 == 2) {
                        boolean z12 = c7597i.f31810s;
                        mutex = c7597i.f31809f;
                        C7629w c7629w2 = c7597i.f31808e;
                        AbstractC11267qe.m20542b(obj);
                        r14 = z12;
                        r5 = c7629w2;
                        mutex2 = mutex;
                        c4208e = r5.f31987d;
                        c7597i.f31808e = r5;
                        c7597i.f31809f = mutex2;
                        c7597i.f31810s = r14;
                        c7597i.f31807M = 3;
                        r12 = r5;
                        r15 = r14;
                        if (c4208e.m11679z(c7597i) == enumC9174a) {
                            c6815m0 = r12.f31985b;
                            c7597i.f31808e = r12;
                            c7597i.f31809f = mutex2;
                            c7597i.f31810s = r15;
                            c7597i.f31807M = 4;
                            if (c6815m0.m15006l(c7597i) != enumC9174a) {
                                z9 = mutex2;
                                r16 = r15;
                                r17 = r12;
                                if (r16 != 0) {
                                    C12077q c12077q = r17.f31990g;
                                    c7597i.f31808e = r17;
                                    c7597i.f31809f = z9;
                                    c7597i.f31807M = 5;
                                    objM10394c = c12077q.f45976b.m10394c(new C12033a(3), c7597i);
                                    if (objM10394c != enumC9174a) {
                                        objM10394c = unit;
                                    }
                                }
                                r18 = z9;
                                r19 = r17;
                            }
                        }
                        return enumC9174a;
                    }
                    if (i12 == 3) {
                        boolean z13 = c7597i.f31810s;
                        Mutex mutex4 = c7597i.f31809f;
                        C7629w c7629w3 = c7597i.f31808e;
                        AbstractC11267qe.m20542b(obj);
                        r15 = z13;
                        mutex2 = mutex4;
                        r12 = c7629w3;
                        c6815m0 = r12.f31985b;
                        c7597i.f31808e = r12;
                        c7597i.f31809f = mutex2;
                        c7597i.f31810s = r15;
                        c7597i.f31807M = 4;
                        if (c6815m0.m15006l(c7597i) != enumC9174a) {
                            z9 = mutex2;
                            r16 = r15;
                            r17 = r12;
                            if (r16 != 0) {
                                C12077q c12077q2 = r17.f31990g;
                                c7597i.f31808e = r17;
                                c7597i.f31809f = z9;
                                c7597i.f31807M = 5;
                                objM10394c = c12077q2.f45976b.m10394c(new C12033a(3), c7597i);
                                if (objM10394c != enumC9174a) {
                                    objM10394c = unit;
                                }
                            }
                            r18 = z9;
                            r19 = r17;
                        }
                        return enumC9174a;
                    }
                    if (i12 == 4) {
                        boolean z14 = c7597i.f31810s;
                        Mutex mutex5 = c7597i.f31809f;
                        C7629w c7629w4 = c7597i.f31808e;
                        AbstractC11267qe.m20542b(obj);
                        r17 = c7629w4;
                        r16 = z14;
                        z9 = mutex5;
                        if (r16 != 0) {
                            C12077q c12077q3 = r17.f31990g;
                            c7597i.f31808e = r17;
                            c7597i.f31809f = z9;
                            c7597i.f31807M = 5;
                            objM10394c = c12077q3.f45976b.m10394c(new C12033a(3), c7597i);
                            if (objM10394c != enumC9174a) {
                                objM10394c = unit;
                            }
                        }
                        r18 = z9;
                        r19 = r17;
                    } else {
                        if (i12 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Mutex mutex6 = c7597i.f31809f;
                        C7629w c7629w5 = c7597i.f31808e;
                        AbstractC11267qe.m20542b(obj);
                        r18 = mutex6;
                        r19 = c7629w5;
                    }
                }
                r18.mo14315d(null);
                try {
                    C0120a0 c0120a0M22000a = AbstractC12490kf.m22000a(r19.f31990g.f45975a);
                    c0120a0M22000a.m343b("LttRefresh");
                    c0120a0M22000a.m343b("FptRefresh");
                    c0120a0M22000a.m343b("OttRefresh");
                    return unit;
                } catch (Exception e2) {
                    AbstractC6317a.m14177u("Failed to cancel background workers: ", e2.getMessage(), "AuthRepositoryImpl", null);
                    return unit;
                }
                r11.f31998o.incrementAndGet();
                r11.f31996m.set(false);
                C4206c c4206c = r11.f31986c;
                c7597i.f31808e = r11;
                c7597i.f31809f = mutex;
                c7597i.f31810s = r13;
                c7597i.f31807M = 2;
                if (c4206c.m11598D(c7597i) != enumC9174a) {
                    r5 = r11;
                    r14 = r13;
                    mutex2 = mutex;
                    c4208e = r5.f31987d;
                    c7597i.f31808e = r5;
                    c7597i.f31809f = mutex2;
                    c7597i.f31810s = r14;
                    c7597i.f31807M = 3;
                    r12 = r5;
                    r15 = r14;
                    if (c4208e.m11679z(c7597i) == enumC9174a) {
                        c6815m0 = r12.f31985b;
                        c7597i.f31808e = r12;
                        c7597i.f31809f = mutex2;
                        c7597i.f31810s = r15;
                        c7597i.f31807M = 4;
                        if (c6815m0.m15006l(c7597i) != enumC9174a) {
                            z9 = mutex2;
                            r16 = r15;
                            r17 = r12;
                            if (r16 != 0) {
                                C12077q c12077q4 = r17.f31990g;
                                c7597i.f31808e = r17;
                                c7597i.f31809f = z9;
                                c7597i.f31807M = 5;
                                objM10394c = c12077q4.f45976b.m10394c(new C12033a(3), c7597i);
                                if (objM10394c != enumC9174a) {
                                    objM10394c = unit;
                                }
                            }
                            r18 = z9;
                            r19 = r17;
                            r18.mo14315d(null);
                            C0120a0 c0120a0M22000a2 = AbstractC12490kf.m22000a(r19.f31990g.f45975a);
                            c0120a0M22000a2.m343b("LttRefresh");
                            c0120a0M22000a2.m343b("FptRefresh");
                            c0120a0M22000a2.m343b("OttRefresh");
                            return unit;
                        }
                    }
                }
                return enumC9174a;
            } catch (Throwable th2) {
                ?? r110 = z9;
                th = th2;
                this = r110;
                this.mo14315d(null);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            this.mo14315d(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0077, code lost:
    
        if (r10.m11598D(r0) == r1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b5, code lost:
    
        if (r10.m11598D(r0) == r1) goto L37;
     */
    /* JADX INFO: renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m16156l(AbstractC9529c abstractC9529c) {
        C7613o c7613o;
        if (abstractC9529c instanceof C7613o) {
            c7613o = (C7613o) abstractC9529c;
            int i11 = c7613o.f31904H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7613o.f31904H = i11 - Integer.MIN_VALUE;
            } else {
                c7613o = new C7613o(this, abstractC9529c);
            }
        } else {
            c7613o = new C7613o(this, abstractC9529c);
        }
        Object objM11601G = c7613o.f31906f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c7613o.f31904H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM11601G);
            c7613o.f31905e = this;
            c7613o.f31904H = 1;
            objM11601G = this.f31986c.m11601G(c7613o);
            if (objM11601G != enumC9174a) {
            }
            return enumC9174a;
        }
        if (i12 != 1) {
            if (i12 == 2) {
                AbstractC11267qe.m20542b(objM11601G);
                return Boolean.FALSE;
            }
            if (i12 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objM11601G);
            return Boolean.FALSE;
        }
        this = c7613o.f31905e;
        AbstractC11267qe.m20542b(objM11601G);
        LTTModel lTTModel = (LTTModel) objM11601G;
        if (lTTModel == null || lTTModel.getLtt().length() == 0) {
            AbstractC4012c.m11453e("AuthRepositoryImpl", "No LTT found in local storage");
            return Boolean.FALSE;
        }
        Long ttlInSeconds = lTTModel.getTtlInSeconds();
        if (ttlInSeconds == null) {
            AbstractC4012c.m11454f("AuthRepositoryImpl", "LTT has no expiry time, marking as invalid", null);
            C4206c c4206c = this.f31986c;
            c7613o.f31905e = null;
            c7613o.f31904H = 2;
        } else {
            long epochSecond = Instant.now().getEpochSecond();
            if (ttlInSeconds.longValue() > epochSecond) {
                AbstractC4012c.m11453e("AuthRepositoryImpl", "Valid LTT session found (expires at: " + ttlInSeconds + ")");
                return Boolean.TRUE;
            }
            AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT has expired (ttl: " + ttlInSeconds + ", current: " + epochSecond + ")");
            C4206c c4206c2 = this.f31986c;
            c7613o.f31905e = null;
            c7613o.f31904H = 3;
        }
        return enumC9174a;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:104:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:107:0x01db A[Catch: all -> 0x00a2, TRY_LEAVE, TryCatch #1 {all -> 0x00a2, blocks: (B:137:0x028a, B:139:0x0291, B:113:0x021b, B:114:0x021d, B:116:0x0227, B:119:0x0234, B:158:0x02c7, B:105:0x01d1, B:107:0x01db, B:110:0x01e3, B:161:0x02e2, B:100:0x01b0, B:101:0x01b2, B:168:0x0302, B:42:0x009d, B:69:0x0122, B:71:0x0130, B:74:0x0139, B:77:0x0142, B:79:0x014a, B:82:0x0159, B:93:0x018f, B:85:0x016f, B:88:0x017a, B:81:0x0150, B:96:0x019c), top: B:175:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:116:0x0227 A[Catch: all -> 0x00a2, TRY_LEAVE, TryCatch #1 {all -> 0x00a2, blocks: (B:137:0x028a, B:139:0x0291, B:113:0x021b, B:114:0x021d, B:116:0x0227, B:119:0x0234, B:158:0x02c7, B:105:0x01d1, B:107:0x01db, B:110:0x01e3, B:161:0x02e2, B:100:0x01b0, B:101:0x01b2, B:168:0x0302, B:42:0x009d, B:69:0x0122, B:71:0x0130, B:74:0x0139, B:77:0x0142, B:79:0x014a, B:82:0x0159, B:93:0x018f, B:85:0x016f, B:88:0x017a, B:81:0x0150, B:96:0x019c), top: B:175:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:122:0x0248  */
    /* JADX WARN: Code duplicated, block: B:125:0x0253 A[Catch: all -> 0x025b, TryCatch #11 {all -> 0x025b, blocks: (B:123:0x0249, B:125:0x0253, B:128:0x025d, B:131:0x027a), top: B:186:0x0249 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x025d A[Catch: all -> 0x025b, TryCatch #11 {all -> 0x025b, blocks: (B:123:0x0249, B:125:0x0253, B:128:0x025d, B:131:0x027a), top: B:186:0x0249 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x0279  */
    /* JADX WARN: Code duplicated, block: B:131:0x027a A[Catch: all -> 0x025b, TRY_LEAVE, TryCatch #11 {all -> 0x025b, blocks: (B:123:0x0249, B:125:0x0253, B:128:0x025d, B:131:0x027a), top: B:186:0x0249 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x027f  */
    /* JADX WARN: Code duplicated, block: B:139:0x0291 A[Catch: all -> 0x00a2, Exception -> 0x0297, TRY_LEAVE, TryCatch #1 {all -> 0x00a2, blocks: (B:137:0x028a, B:139:0x0291, B:113:0x021b, B:114:0x021d, B:116:0x0227, B:119:0x0234, B:158:0x02c7, B:105:0x01d1, B:107:0x01db, B:110:0x01e3, B:161:0x02e2, B:100:0x01b0, B:101:0x01b2, B:168:0x0302, B:42:0x009d, B:69:0x0122, B:71:0x0130, B:74:0x0139, B:77:0x0142, B:79:0x014a, B:82:0x0159, B:93:0x018f, B:85:0x016f, B:88:0x017a, B:81:0x0150, B:96:0x019c), top: B:175:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:178:0x0234 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0101  */
    /* JADX WARN: Code duplicated, block: B:64:0x0103  */
    /* JADX WARN: Code duplicated, block: B:68:0x011f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0130 A[Catch: all -> 0x00a2, TryCatch #1 {all -> 0x00a2, blocks: (B:137:0x028a, B:139:0x0291, B:113:0x021b, B:114:0x021d, B:116:0x0227, B:119:0x0234, B:158:0x02c7, B:105:0x01d1, B:107:0x01db, B:110:0x01e3, B:161:0x02e2, B:100:0x01b0, B:101:0x01b2, B:168:0x0302, B:42:0x009d, B:69:0x0122, B:71:0x0130, B:74:0x0139, B:77:0x0142, B:79:0x014a, B:82:0x0159, B:93:0x018f, B:85:0x016f, B:88:0x017a, B:81:0x0150, B:96:0x019c), top: B:175:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0135  */
    /* JADX WARN: Code duplicated, block: B:74:0x0139 A[Catch: all -> 0x00a2, TryCatch #1 {all -> 0x00a2, blocks: (B:137:0x028a, B:139:0x0291, B:113:0x021b, B:114:0x021d, B:116:0x0227, B:119:0x0234, B:158:0x02c7, B:105:0x01d1, B:107:0x01db, B:110:0x01e3, B:161:0x02e2, B:100:0x01b0, B:101:0x01b2, B:168:0x0302, B:42:0x009d, B:69:0x0122, B:71:0x0130, B:74:0x0139, B:77:0x0142, B:79:0x014a, B:82:0x0159, B:93:0x018f, B:85:0x016f, B:88:0x017a, B:81:0x0150, B:96:0x019c), top: B:175:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:75:0x013e  */
    /* JADX WARN: Code duplicated, block: B:77:0x0142 A[Catch: all -> 0x00a2, TryCatch #1 {all -> 0x00a2, blocks: (B:137:0x028a, B:139:0x0291, B:113:0x021b, B:114:0x021d, B:116:0x0227, B:119:0x0234, B:158:0x02c7, B:105:0x01d1, B:107:0x01db, B:110:0x01e3, B:161:0x02e2, B:100:0x01b0, B:101:0x01b2, B:168:0x0302, B:42:0x009d, B:69:0x0122, B:71:0x0130, B:74:0x0139, B:77:0x0142, B:79:0x014a, B:82:0x0159, B:93:0x018f, B:85:0x016f, B:88:0x017a, B:81:0x0150, B:96:0x019c), top: B:175:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:79:0x014a A[Catch: all -> 0x00a2, TryCatch #1 {all -> 0x00a2, blocks: (B:137:0x028a, B:139:0x0291, B:113:0x021b, B:114:0x021d, B:116:0x0227, B:119:0x0234, B:158:0x02c7, B:105:0x01d1, B:107:0x01db, B:110:0x01e3, B:161:0x02e2, B:100:0x01b0, B:101:0x01b2, B:168:0x0302, B:42:0x009d, B:69:0x0122, B:71:0x0130, B:74:0x0139, B:77:0x0142, B:79:0x014a, B:82:0x0159, B:93:0x018f, B:85:0x016f, B:88:0x017a, B:81:0x0150, B:96:0x019c), top: B:175:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0150 A[Catch: all -> 0x00a2, TryCatch #1 {all -> 0x00a2, blocks: (B:137:0x028a, B:139:0x0291, B:113:0x021b, B:114:0x021d, B:116:0x0227, B:119:0x0234, B:158:0x02c7, B:105:0x01d1, B:107:0x01db, B:110:0x01e3, B:161:0x02e2, B:100:0x01b0, B:101:0x01b2, B:168:0x0302, B:42:0x009d, B:69:0x0122, B:71:0x0130, B:74:0x0139, B:77:0x0142, B:79:0x014a, B:82:0x0159, B:93:0x018f, B:85:0x016f, B:88:0x017a, B:81:0x0150, B:96:0x019c), top: B:175:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:84:0x016e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:85:0x016f A[Catch: all -> 0x00a2, TryCatch #1 {all -> 0x00a2, blocks: (B:137:0x028a, B:139:0x0291, B:113:0x021b, B:114:0x021d, B:116:0x0227, B:119:0x0234, B:158:0x02c7, B:105:0x01d1, B:107:0x01db, B:110:0x01e3, B:161:0x02e2, B:100:0x01b0, B:101:0x01b2, B:168:0x0302, B:42:0x009d, B:69:0x0122, B:71:0x0130, B:74:0x0139, B:77:0x0142, B:79:0x014a, B:82:0x0159, B:93:0x018f, B:85:0x016f, B:88:0x017a, B:81:0x0150, B:96:0x019c), top: B:175:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:93:0x018f A[Catch: all -> 0x00a2, TRY_LEAVE, TryCatch #1 {all -> 0x00a2, blocks: (B:137:0x028a, B:139:0x0291, B:113:0x021b, B:114:0x021d, B:116:0x0227, B:119:0x0234, B:158:0x02c7, B:105:0x01d1, B:107:0x01db, B:110:0x01e3, B:161:0x02e2, B:100:0x01b0, B:101:0x01b2, B:168:0x0302, B:42:0x009d, B:69:0x0122, B:71:0x0130, B:74:0x0139, B:77:0x0142, B:79:0x014a, B:82:0x0159, B:93:0x018f, B:85:0x016f, B:88:0x017a, B:81:0x0150, B:96:0x019c), top: B:175:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:99:0x01af  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v2, types: [np.w] */
    /* JADX WARN: Type inference failed for: r15v22 */
    /* JADX WARN: Type inference failed for: r8v0, types: [int] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX INFO: renamed from: m */
    public final Enum m16157m(AbstractC9529c abstractC9529c) throws Throwable {
        C7625u c7625u;
        ?? r15;
        long j11;
        TokenValidationPolicyModel tokenValidationPolicyModel;
        Object objM10192b;
        TokenValidationPolicyModel tokenValidationPolicyModel2;
        TokenValidationPolicyModel tokenValidationPolicyModel3;
        Object objM11601G;
        C7629w c7629w;
        TokenValidationPolicyModel tokenValidationPolicyModel4;
        LTTModel lTTModel;
        long epochSecond;
        long validitySeconds;
        long validitySeconds2;
        long j12;
        Long ttlInSeconds;
        RenewalWindow renewalWindow;
        String jitterSeed;
        C7629w c7629w2;
        PublicMetadata publicMetadata;
        Object objM14984c;
        PublicMetadata publicMetadata2;
        long j13;
        AuthResult authResult;
        Exception e2;
        C7588f c7588f;
        Mutex mutex;
        C7588f c7588f2;
        Mutex mutex2;
        C7629w c7629w3;
        Object objM13954b;
        CredentialRefreshResult credentialRefreshResult;
        C7629w c7629w4;
        C7629w c7629w5 = this;
        if (abstractC9529c instanceof C7625u) {
            c7625u = (C7625u) abstractC9529c;
            int i11 = c7625u.f31966Q;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7625u.f31966Q = i11 - Integer.MIN_VALUE;
            } else {
                c7625u = new C7625u(c7629w5, abstractC9529c);
            }
        } else {
            c7625u = new C7625u(c7629w5, abstractC9529c);
        }
        Object objM10192b2 = c7625u.f31964L;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        ?? r11 = c7625u.f31966Q;
        try {
            try {
                try {
                    switch (r11) {
                        case 0:
                            AbstractC11267qe.m20542b(objM10192b2);
                            if (!c7629w5.f31997n.compareAndSet(false, true)) {
                                AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT refresh already in progress, skipping");
                                return CredentialRefreshResult.SKIPPED_IN_PROGRESS;
                            }
                            j11 = c7629w5.f31998o.get();
                            C3397t0 c3397t0 = c7629w5.f31989f;
                            c7625u.f31967e = c7629w5;
                            c7625u.f31963H = j11;
                            c7625u.f31966Q = 1;
                            objM10192b2 = c3397t0.m10192b(ProactiveRenewalPolicy.TOKEN_LTT, c7625u);
                            if (objM10192b2 != enumC9174a) {
                                tokenValidationPolicyModel = (TokenValidationPolicyModel) objM10192b2;
                                C3397t0 c3397t1 = c7629w5.f31989f;
                                c7625u.f31967e = c7629w5;
                                c7625u.f31968f = tokenValidationPolicyModel;
                                c7625u.f31963H = j11;
                                c7625u.f31966Q = 2;
                                objM10192b = c3397t1.m10192b(ProactiveRenewalPolicy.TOKEN_FPT, c7625u);
                                if (objM10192b == enumC9174a) {
                                    tokenValidationPolicyModel2 = tokenValidationPolicyModel;
                                    objM10192b2 = objM10192b;
                                    tokenValidationPolicyModel3 = (TokenValidationPolicyModel) objM10192b2;
                                    C4206c c4206c = c7629w5.f31986c;
                                    c7625u.f31967e = c7629w5;
                                    c7625u.f31968f = tokenValidationPolicyModel2;
                                    c7625u.f31969s = tokenValidationPolicyModel3;
                                    c7625u.f31963H = j11;
                                    c7625u.f31966Q = 3;
                                    objM11601G = c4206c.m11601G(c7625u);
                                    if (objM11601G != enumC9174a) {
                                        c7629w = c7629w5;
                                        tokenValidationPolicyModel4 = tokenValidationPolicyModel3;
                                        objM10192b2 = objM11601G;
                                        lTTModel = (LTTModel) objM10192b2;
                                        epochSecond = Instant.now().getEpochSecond();
                                        if (tokenValidationPolicyModel4 != null) {
                                            validitySeconds = tokenValidationPolicyModel4.getValiditySeconds();
                                        } else {
                                            validitySeconds = 0;
                                        }
                                        if (tokenValidationPolicyModel2 != null) {
                                            validitySeconds2 = tokenValidationPolicyModel2.getValiditySeconds();
                                        } else {
                                            validitySeconds2 = 0;
                                        }
                                        if (lTTModel != null) {
                                            ProactiveRenewalPolicy proactiveRenewalPolicy = ProactiveRenewalPolicy.INSTANCE;
                                            ttlInSeconds = lTTModel.getTtlInSeconds();
                                            if (tokenValidationPolicyModel2 != null || (renewalWindow = tokenValidationPolicyModel2.getRenewalWindow()) == null) {
                                                RenewalWindow.INSTANCE.getClass();
                                                renewalWindow = RenewalWindow.DISABLED;
                                            }
                                            jitterSeed = c7629w.m16151g();
                                            proactiveRenewalPolicy.getClass();
                                            AbstractC6405j.m14278f(renewalWindow, "renewalWindow");
                                            AbstractC6405j.m14278f(jitterSeed, "jitterSeed");
                                            if (!(ttlInSeconds != null && (ttlInSeconds.longValue() - epochSecond <= 0 || epochSecond >= ProactiveRenewalPolicy.m10262a(ttlInSeconds.longValue(), validitySeconds, epochSecond, validitySeconds2, renewalWindow, jitterSeed, ProactiveRenewalPolicy.TOKEN_LTT)))) {
                                                AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT not yet due for proactive renewal, skipping refresh");
                                                CredentialRefreshResult credentialRefreshResult2 = CredentialRefreshResult.SKIPPED_NOT_DUE;
                                                c7629w.f31997n.set(false);
                                                return credentialRefreshResult2;
                                            }
                                        }
                                        try {
                                            c7625u.f31967e = c7629w;
                                            c7625u.f31968f = null;
                                            c7625u.f31969s = null;
                                            c7625u.f31963H = j11;
                                            c7625u.f31966Q = 4;
                                            objM10192b2 = c7629w.m16160p(c7625u);
                                            if (objM10192b2 != enumC9174a) {
                                                j12 = j11;
                                                try {
                                                    publicMetadata = (PublicMetadata) objM10192b2;
                                                    C0138j0 c0138j0 = new C0138j0(5);
                                                    C6800f c6800f = c7629w.f31984a;
                                                    c7625u.f31967e = c7629w;
                                                    c7625u.f31968f = publicMetadata;
                                                    c7625u.f31963H = j12;
                                                    c7625u.f31966Q = 5;
                                                    objM14984c = c6800f.m14984c(c0138j0, publicMetadata, c7625u);
                                                    if (objM14984c != enumC9174a) {
                                                        long j14 = j12;
                                                        publicMetadata2 = publicMetadata;
                                                        objM10192b2 = objM14984c;
                                                        j13 = j14;
                                                        authResult = (AuthResult) objM10192b2;
                                                        if (authResult.getStatus() != AuthResult.Status.FAILURE || authResult.getBody() == null) {
                                                            AbstractC4012c.m11452d("AuthRepositoryImpl", "LTT refresh authentication failed: " + authResult.getMsg(), null);
                                                            CredentialRefreshResult credentialRefreshResult3 = CredentialRefreshResult.FAILED;
                                                            c7629w.f31997n.set(false);
                                                            return credentialRefreshResult3;
                                                        }
                                                        try {
                                                            LTTModel lTTModel2 = new LTTModel(AbstractC7329l.m15670D(authResult.getBody().m10303a(), "", new C12033a(2), 30), publicMetadata2, new Long(publicMetadata2.getExpiresAtSeconds().m10764w()));
                                                            c7625u.f31967e = c7629w;
                                                            c7625u.f31968f = null;
                                                            c7625u.f31963H = j13;
                                                            c7625u.f31966Q = 6;
                                                            objM10192b2 = c7629w.m16154j(lTTModel2, c7625u);
                                                            if (objM10192b2 != enumC9174a) {
                                                                c7588f = (C7588f) objM10192b2;
                                                                if (c7629w.f31998o.get() != j13) {
                                                                    AbstractC4012c.m11454f("AuthRepositoryImpl", "Session changed during LTT stage; discarding staged chain", null);
                                                                    CredentialRefreshResult credentialRefreshResult4 = CredentialRefreshResult.FAILED;
                                                                    c7629w.f31997n.set(false);
                                                                    return credentialRefreshResult4;
                                                                }
                                                                try {
                                                                    mutex = c7629w.f31993j;
                                                                    c7625u.f31967e = c7629w;
                                                                    c7625u.f31968f = c7588f;
                                                                    c7625u.f31969s = mutex;
                                                                    c7625u.f31963H = j13;
                                                                    c7625u.f31966Q = 7;
                                                                    if (mutex.mo14314a(c7625u) != enumC9174a) {
                                                                        c7588f2 = c7588f;
                                                                        try {
                                                                            if (c7629w.f31998o.get() == j13) {
                                                                                AbstractC4012c.m11454f("AuthRepositoryImpl", "Session changed before LTT commit; discarding staged chain", null);
                                                                                credentialRefreshResult = CredentialRefreshResult.FAILED;
                                                                            } else {
                                                                                c7625u.f31967e = c7629w;
                                                                                c7625u.f31968f = mutex;
                                                                                c7625u.f31969s = null;
                                                                                c7625u.f31966Q = 8;
                                                                                AppDatabase appDatabase = c7629w.f31991h;
                                                                                objM13954b = AbstractC6161j.m13954b(appDatabase, c7625u, new C0663n0(appDatabase, (Continuation) null, new C7600j(c7629w, c7588f2, null)));
                                                                                if (objM13954b != enumC9174a) {
                                                                                    objM13954b = Unit.f28134a;
                                                                                }
                                                                                if (objM13954b != enumC9174a) {
                                                                                    mutex2 = mutex;
                                                                                    c7629w3 = c7629w;
                                                                                    c7629w3.f31998o.incrementAndGet();
                                                                                    credentialRefreshResult = CredentialRefreshResult.REFRESHED;
                                                                                    mutex = mutex2;
                                                                                    c7629w = c7629w3;
                                                                                }
                                                                            }
                                                                            mutex.mo14315d(null);
                                                                            if (credentialRefreshResult == CredentialRefreshResult.REFRESHED) {
                                                                                AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT refresh completed; previous tokens expired and new LTT/FPT/OTT activated");
                                                                                break;
                                                                            }
                                                                            c7629w.f31997n.set(false);
                                                                            return credentialRefreshResult;
                                                                        } catch (Throwable th2) {
                                                                            th = th2;
                                                                            mutex2 = mutex;
                                                                            c7629w3 = c7629w;
                                                                            try {
                                                                                mutex2.mo14315d(null);
                                                                                throw th;
                                                                            } catch (Exception e11) {
                                                                                e = e11;
                                                                                c7629w4 = c7629w3;
                                                                                AbstractC4012c.m11452d("AuthRepositoryImpl", "Failed to commit staged LTT/FPT/OTT: " + e.getMessage(), e);
                                                                                credentialRefreshResult = CredentialRefreshResult.FAILED;
                                                                                c7629w = c7629w4;
                                                                                c7629w.f31997n.set(false);
                                                                                return credentialRefreshResult;
                                                                            } catch (Throwable th3) {
                                                                                th = th3;
                                                                                r15 = c7629w3;
                                                                                r15.f31997n.set(false);
                                                                                throw th;
                                                                            }
                                                                        }
                                                                    }
                                                                } catch (Exception e12) {
                                                                    e = e12;
                                                                    c7629w4 = c7629w;
                                                                    AbstractC4012c.m11452d("AuthRepositoryImpl", "Failed to commit staged LTT/FPT/OTT: " + e.getMessage(), e);
                                                                    credentialRefreshResult = CredentialRefreshResult.FAILED;
                                                                    c7629w = c7629w4;
                                                                }
                                                            }
                                                        } catch (Exception e13) {
                                                            e2 = e13;
                                                            AbstractC4012c.m11452d("AuthRepositoryImpl", "Failed to stage LTT/FPT/OTT during refresh; keeping previous session: " + e2.getMessage(), e2);
                                                            CredentialRefreshResult credentialRefreshResult5 = CredentialRefreshResult.FAILED;
                                                            c7629w.f31997n.set(false);
                                                            return credentialRefreshResult5;
                                                        }
                                                    }
                                                } catch (Exception e14) {
                                                    e = e14;
                                                    c7629w2 = c7629w;
                                                    c7629w = c7629w2;
                                                    AbstractC4012c.m11452d("AuthRepositoryImpl", "Failed to create LTT public metadata for refresh: " + e.getMessage(), e);
                                                    CredentialRefreshResult credentialRefreshResult6 = CredentialRefreshResult.FAILED;
                                                    c7629w.f31997n.set(false);
                                                    return credentialRefreshResult6;
                                                }
                                            }
                                        } catch (Exception e15) {
                                            e = e15;
                                            AbstractC4012c.m11452d("AuthRepositoryImpl", "Failed to create LTT public metadata for refresh: " + e.getMessage(), e);
                                            CredentialRefreshResult credentialRefreshResult7 = CredentialRefreshResult.FAILED;
                                            c7629w.f31997n.set(false);
                                            return credentialRefreshResult7;
                                        }
                                    }
                                }
                            }
                            return enumC9174a;
                        case 1:
                            j11 = c7625u.f31963H;
                            c7629w5 = c7625u.f31967e;
                            AbstractC11267qe.m20542b(objM10192b2);
                            tokenValidationPolicyModel = (TokenValidationPolicyModel) objM10192b2;
                            C3397t0 c3397t2 = c7629w5.f31989f;
                            c7625u.f31967e = c7629w5;
                            c7625u.f31968f = tokenValidationPolicyModel;
                            c7625u.f31963H = j11;
                            c7625u.f31966Q = 2;
                            objM10192b = c3397t2.m10192b(ProactiveRenewalPolicy.TOKEN_FPT, c7625u);
                            if (objM10192b == enumC9174a) {
                                tokenValidationPolicyModel2 = tokenValidationPolicyModel;
                                objM10192b2 = objM10192b;
                                tokenValidationPolicyModel3 = (TokenValidationPolicyModel) objM10192b2;
                                C4206c c4206c2 = c7629w5.f31986c;
                                c7625u.f31967e = c7629w5;
                                c7625u.f31968f = tokenValidationPolicyModel2;
                                c7625u.f31969s = tokenValidationPolicyModel3;
                                c7625u.f31963H = j11;
                                c7625u.f31966Q = 3;
                                objM11601G = c4206c2.m11601G(c7625u);
                                if (objM11601G != enumC9174a) {
                                    c7629w = c7629w5;
                                    tokenValidationPolicyModel4 = tokenValidationPolicyModel3;
                                    objM10192b2 = objM11601G;
                                    lTTModel = (LTTModel) objM10192b2;
                                    epochSecond = Instant.now().getEpochSecond();
                                    if (tokenValidationPolicyModel4 != null) {
                                        validitySeconds = tokenValidationPolicyModel4.getValiditySeconds();
                                    } else {
                                        validitySeconds = 0;
                                    }
                                    if (tokenValidationPolicyModel2 != null) {
                                        validitySeconds2 = tokenValidationPolicyModel2.getValiditySeconds();
                                    } else {
                                        validitySeconds2 = 0;
                                    }
                                    if (lTTModel != null) {
                                        ProactiveRenewalPolicy proactiveRenewalPolicy2 = ProactiveRenewalPolicy.INSTANCE;
                                        ttlInSeconds = lTTModel.getTtlInSeconds();
                                        if (tokenValidationPolicyModel2 != null) {
                                            RenewalWindow.INSTANCE.getClass();
                                            renewalWindow = RenewalWindow.DISABLED;
                                        } else {
                                            RenewalWindow.INSTANCE.getClass();
                                            renewalWindow = RenewalWindow.DISABLED;
                                        }
                                        jitterSeed = c7629w.m16151g();
                                        proactiveRenewalPolicy2.getClass();
                                        AbstractC6405j.m14278f(renewalWindow, "renewalWindow");
                                        AbstractC6405j.m14278f(jitterSeed, "jitterSeed");
                                        if (ttlInSeconds != null) {
                                            if (!(ttlInSeconds != null && (ttlInSeconds.longValue() - epochSecond <= 0 || epochSecond >= ProactiveRenewalPolicy.m10262a(ttlInSeconds.longValue(), validitySeconds, epochSecond, validitySeconds2, renewalWindow, jitterSeed, ProactiveRenewalPolicy.TOKEN_LTT)))) {
                                                AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT not yet due for proactive renewal, skipping refresh");
                                                CredentialRefreshResult credentialRefreshResult8 = CredentialRefreshResult.SKIPPED_NOT_DUE;
                                                c7629w.f31997n.set(false);
                                                return credentialRefreshResult8;
                                            }
                                        }
                                        if (!(ttlInSeconds != null && (ttlInSeconds.longValue() - epochSecond <= 0 || epochSecond >= ProactiveRenewalPolicy.m10262a(ttlInSeconds.longValue(), validitySeconds, epochSecond, validitySeconds2, renewalWindow, jitterSeed, ProactiveRenewalPolicy.TOKEN_LTT)))) {
                                            AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT not yet due for proactive renewal, skipping refresh");
                                            CredentialRefreshResult credentialRefreshResult9 = CredentialRefreshResult.SKIPPED_NOT_DUE;
                                            c7629w.f31997n.set(false);
                                            return credentialRefreshResult9;
                                        }
                                    }
                                    c7625u.f31967e = c7629w;
                                    c7625u.f31968f = null;
                                    c7625u.f31969s = null;
                                    c7625u.f31963H = j11;
                                    c7625u.f31966Q = 4;
                                    objM10192b2 = c7629w.m16160p(c7625u);
                                    if (objM10192b2 != enumC9174a) {
                                        j12 = j11;
                                        publicMetadata = (PublicMetadata) objM10192b2;
                                        C0138j0 c0138j1 = new C0138j0(5);
                                        C6800f c6800f2 = c7629w.f31984a;
                                        c7625u.f31967e = c7629w;
                                        c7625u.f31968f = publicMetadata;
                                        c7625u.f31963H = j12;
                                        c7625u.f31966Q = 5;
                                        objM14984c = c6800f2.m14984c(c0138j1, publicMetadata, c7625u);
                                        if (objM14984c != enumC9174a) {
                                            long j15 = j12;
                                            publicMetadata2 = publicMetadata;
                                            objM10192b2 = objM14984c;
                                            j13 = j15;
                                            authResult = (AuthResult) objM10192b2;
                                            if (authResult.getStatus() != AuthResult.Status.FAILURE) {
                                                break;
                                            }
                                            AbstractC4012c.m11452d("AuthRepositoryImpl", "LTT refresh authentication failed: " + authResult.getMsg(), null);
                                            CredentialRefreshResult credentialRefreshResult10 = CredentialRefreshResult.FAILED;
                                            c7629w.f31997n.set(false);
                                            return credentialRefreshResult10;
                                        }
                                    }
                                }
                            }
                            return enumC9174a;
                        case 2:
                            j11 = c7625u.f31963H;
                            TokenValidationPolicyModel tokenValidationPolicyModel5 = (TokenValidationPolicyModel) c7625u.f31968f;
                            C7629w c7629w6 = c7625u.f31967e;
                            AbstractC11267qe.m20542b(objM10192b2);
                            tokenValidationPolicyModel2 = tokenValidationPolicyModel5;
                            c7629w5 = c7629w6;
                            tokenValidationPolicyModel3 = (TokenValidationPolicyModel) objM10192b2;
                            C4206c c4206c3 = c7629w5.f31986c;
                            c7625u.f31967e = c7629w5;
                            c7625u.f31968f = tokenValidationPolicyModel2;
                            c7625u.f31969s = tokenValidationPolicyModel3;
                            c7625u.f31963H = j11;
                            c7625u.f31966Q = 3;
                            objM11601G = c4206c3.m11601G(c7625u);
                            if (objM11601G != enumC9174a) {
                                c7629w = c7629w5;
                                tokenValidationPolicyModel4 = tokenValidationPolicyModel3;
                                objM10192b2 = objM11601G;
                                lTTModel = (LTTModel) objM10192b2;
                                epochSecond = Instant.now().getEpochSecond();
                                if (tokenValidationPolicyModel4 != null) {
                                    validitySeconds = tokenValidationPolicyModel4.getValiditySeconds();
                                } else {
                                    validitySeconds = 0;
                                }
                                if (tokenValidationPolicyModel2 != null) {
                                    validitySeconds2 = tokenValidationPolicyModel2.getValiditySeconds();
                                } else {
                                    validitySeconds2 = 0;
                                }
                                if (lTTModel != null) {
                                    ProactiveRenewalPolicy proactiveRenewalPolicy3 = ProactiveRenewalPolicy.INSTANCE;
                                    ttlInSeconds = lTTModel.getTtlInSeconds();
                                    if (tokenValidationPolicyModel2 != null) {
                                        RenewalWindow.INSTANCE.getClass();
                                        renewalWindow = RenewalWindow.DISABLED;
                                    } else {
                                        RenewalWindow.INSTANCE.getClass();
                                        renewalWindow = RenewalWindow.DISABLED;
                                    }
                                    jitterSeed = c7629w.m16151g();
                                    proactiveRenewalPolicy3.getClass();
                                    AbstractC6405j.m14278f(renewalWindow, "renewalWindow");
                                    AbstractC6405j.m14278f(jitterSeed, "jitterSeed");
                                    if (ttlInSeconds != null) {
                                        if (!(ttlInSeconds != null && (ttlInSeconds.longValue() - epochSecond <= 0 || epochSecond >= ProactiveRenewalPolicy.m10262a(ttlInSeconds.longValue(), validitySeconds, epochSecond, validitySeconds2, renewalWindow, jitterSeed, ProactiveRenewalPolicy.TOKEN_LTT)))) {
                                            AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT not yet due for proactive renewal, skipping refresh");
                                            CredentialRefreshResult credentialRefreshResult11 = CredentialRefreshResult.SKIPPED_NOT_DUE;
                                            c7629w.f31997n.set(false);
                                            return credentialRefreshResult11;
                                        }
                                    }
                                    if (!(ttlInSeconds != null && (ttlInSeconds.longValue() - epochSecond <= 0 || epochSecond >= ProactiveRenewalPolicy.m10262a(ttlInSeconds.longValue(), validitySeconds, epochSecond, validitySeconds2, renewalWindow, jitterSeed, ProactiveRenewalPolicy.TOKEN_LTT)))) {
                                        AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT not yet due for proactive renewal, skipping refresh");
                                        CredentialRefreshResult credentialRefreshResult12 = CredentialRefreshResult.SKIPPED_NOT_DUE;
                                        c7629w.f31997n.set(false);
                                        return credentialRefreshResult12;
                                    }
                                }
                                c7625u.f31967e = c7629w;
                                c7625u.f31968f = null;
                                c7625u.f31969s = null;
                                c7625u.f31963H = j11;
                                c7625u.f31966Q = 4;
                                objM10192b2 = c7629w.m16160p(c7625u);
                                if (objM10192b2 != enumC9174a) {
                                    j12 = j11;
                                    publicMetadata = (PublicMetadata) objM10192b2;
                                    C0138j0 c0138j2 = new C0138j0(5);
                                    C6800f c6800f3 = c7629w.f31984a;
                                    c7625u.f31967e = c7629w;
                                    c7625u.f31968f = publicMetadata;
                                    c7625u.f31963H = j12;
                                    c7625u.f31966Q = 5;
                                    objM14984c = c6800f3.m14984c(c0138j2, publicMetadata, c7625u);
                                    if (objM14984c != enumC9174a) {
                                        long j16 = j12;
                                        publicMetadata2 = publicMetadata;
                                        objM10192b2 = objM14984c;
                                        j13 = j16;
                                        authResult = (AuthResult) objM10192b2;
                                        if (authResult.getStatus() != AuthResult.Status.FAILURE) {
                                            break;
                                        }
                                        AbstractC4012c.m11452d("AuthRepositoryImpl", "LTT refresh authentication failed: " + authResult.getMsg(), null);
                                        CredentialRefreshResult credentialRefreshResult13 = CredentialRefreshResult.FAILED;
                                        c7629w.f31997n.set(false);
                                        return credentialRefreshResult13;
                                    }
                                }
                            }
                            return enumC9174a;
                        case 3:
                            j11 = c7625u.f31963H;
                            tokenValidationPolicyModel4 = (TokenValidationPolicyModel) c7625u.f31969s;
                            tokenValidationPolicyModel2 = (TokenValidationPolicyModel) c7625u.f31968f;
                            c7629w = c7625u.f31967e;
                            AbstractC11267qe.m20542b(objM10192b2);
                            lTTModel = (LTTModel) objM10192b2;
                            epochSecond = Instant.now().getEpochSecond();
                            if (tokenValidationPolicyModel4 != null) {
                                validitySeconds = tokenValidationPolicyModel4.getValiditySeconds();
                            } else {
                                validitySeconds = 0;
                            }
                            if (tokenValidationPolicyModel2 != null) {
                                validitySeconds2 = tokenValidationPolicyModel2.getValiditySeconds();
                            } else {
                                validitySeconds2 = 0;
                            }
                            if (lTTModel != null) {
                                ProactiveRenewalPolicy proactiveRenewalPolicy4 = ProactiveRenewalPolicy.INSTANCE;
                                ttlInSeconds = lTTModel.getTtlInSeconds();
                                if (tokenValidationPolicyModel2 != null) {
                                    RenewalWindow.INSTANCE.getClass();
                                    renewalWindow = RenewalWindow.DISABLED;
                                } else {
                                    RenewalWindow.INSTANCE.getClass();
                                    renewalWindow = RenewalWindow.DISABLED;
                                }
                                jitterSeed = c7629w.m16151g();
                                proactiveRenewalPolicy4.getClass();
                                AbstractC6405j.m14278f(renewalWindow, "renewalWindow");
                                AbstractC6405j.m14278f(jitterSeed, "jitterSeed");
                                if (ttlInSeconds != null) {
                                    if (!(ttlInSeconds != null && (ttlInSeconds.longValue() - epochSecond <= 0 || epochSecond >= ProactiveRenewalPolicy.m10262a(ttlInSeconds.longValue(), validitySeconds, epochSecond, validitySeconds2, renewalWindow, jitterSeed, ProactiveRenewalPolicy.TOKEN_LTT)))) {
                                        AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT not yet due for proactive renewal, skipping refresh");
                                        CredentialRefreshResult credentialRefreshResult14 = CredentialRefreshResult.SKIPPED_NOT_DUE;
                                        c7629w.f31997n.set(false);
                                        return credentialRefreshResult14;
                                    }
                                }
                                if (!(ttlInSeconds != null && (ttlInSeconds.longValue() - epochSecond <= 0 || epochSecond >= ProactiveRenewalPolicy.m10262a(ttlInSeconds.longValue(), validitySeconds, epochSecond, validitySeconds2, renewalWindow, jitterSeed, ProactiveRenewalPolicy.TOKEN_LTT)))) {
                                    AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT not yet due for proactive renewal, skipping refresh");
                                    CredentialRefreshResult credentialRefreshResult15 = CredentialRefreshResult.SKIPPED_NOT_DUE;
                                    c7629w.f31997n.set(false);
                                    return credentialRefreshResult15;
                                }
                            }
                            c7625u.f31967e = c7629w;
                            c7625u.f31968f = null;
                            c7625u.f31969s = null;
                            c7625u.f31963H = j11;
                            c7625u.f31966Q = 4;
                            objM10192b2 = c7629w.m16160p(c7625u);
                            if (objM10192b2 != enumC9174a) {
                                j12 = j11;
                                publicMetadata = (PublicMetadata) objM10192b2;
                                C0138j0 c0138j3 = new C0138j0(5);
                                C6800f c6800f4 = c7629w.f31984a;
                                c7625u.f31967e = c7629w;
                                c7625u.f31968f = publicMetadata;
                                c7625u.f31963H = j12;
                                c7625u.f31966Q = 5;
                                objM14984c = c6800f4.m14984c(c0138j3, publicMetadata, c7625u);
                                if (objM14984c != enumC9174a) {
                                    long j17 = j12;
                                    publicMetadata2 = publicMetadata;
                                    objM10192b2 = objM14984c;
                                    j13 = j17;
                                    authResult = (AuthResult) objM10192b2;
                                    if (authResult.getStatus() != AuthResult.Status.FAILURE) {
                                        break;
                                    }
                                    AbstractC4012c.m11452d("AuthRepositoryImpl", "LTT refresh authentication failed: " + authResult.getMsg(), null);
                                    CredentialRefreshResult credentialRefreshResult16 = CredentialRefreshResult.FAILED;
                                    c7629w.f31997n.set(false);
                                    return credentialRefreshResult16;
                                }
                            }
                            return enumC9174a;
                        case 4:
                            j12 = c7625u.f31963H;
                            c7629w2 = c7625u.f31967e;
                            try {
                                AbstractC11267qe.m20542b(objM10192b2);
                                c7629w = c7629w2;
                                publicMetadata = (PublicMetadata) objM10192b2;
                                C0138j0 c0138j4 = new C0138j0(5);
                                C6800f c6800f5 = c7629w.f31984a;
                                c7625u.f31967e = c7629w;
                                c7625u.f31968f = publicMetadata;
                                c7625u.f31963H = j12;
                                c7625u.f31966Q = 5;
                                objM14984c = c6800f5.m14984c(c0138j4, publicMetadata, c7625u);
                                if (objM14984c != enumC9174a) {
                                    long j18 = j12;
                                    publicMetadata2 = publicMetadata;
                                    objM10192b2 = objM14984c;
                                    j13 = j18;
                                    authResult = (AuthResult) objM10192b2;
                                    if (authResult.getStatus() != AuthResult.Status.FAILURE) {
                                        break;
                                    }
                                    AbstractC4012c.m11452d("AuthRepositoryImpl", "LTT refresh authentication failed: " + authResult.getMsg(), null);
                                    CredentialRefreshResult credentialRefreshResult17 = CredentialRefreshResult.FAILED;
                                    c7629w.f31997n.set(false);
                                    return credentialRefreshResult17;
                                }
                                return enumC9174a;
                            } catch (Exception e16) {
                                e = e16;
                                c7629w = c7629w2;
                                AbstractC4012c.m11452d("AuthRepositoryImpl", "Failed to create LTT public metadata for refresh: " + e.getMessage(), e);
                                CredentialRefreshResult credentialRefreshResult18 = CredentialRefreshResult.FAILED;
                                c7629w.f31997n.set(false);
                                return credentialRefreshResult18;
                            }
                        case 5:
                            j13 = c7625u.f31963H;
                            publicMetadata2 = (PublicMetadata) c7625u.f31968f;
                            C7629w c7629w7 = c7625u.f31967e;
                            try {
                                AbstractC11267qe.m20542b(objM10192b2);
                                c7629w = c7629w7;
                                authResult = (AuthResult) objM10192b2;
                                if (authResult.getStatus() != AuthResult.Status.FAILURE) {
                                    break;
                                }
                                AbstractC4012c.m11452d("AuthRepositoryImpl", "LTT refresh authentication failed: " + authResult.getMsg(), null);
                                CredentialRefreshResult credentialRefreshResult19 = CredentialRefreshResult.FAILED;
                                c7629w.f31997n.set(false);
                                return credentialRefreshResult19;
                            } catch (Throwable th4) {
                                th = th4;
                                r11 = c7629w7;
                                r15 = r11;
                                r15.f31997n.set(false);
                                throw th;
                            }
                        case 6:
                            j13 = c7625u.f31963H;
                            C7629w c7629w8 = c7625u.f31967e;
                            try {
                                AbstractC11267qe.m20542b(objM10192b2);
                                c7629w = c7629w8;
                                c7588f = (C7588f) objM10192b2;
                                if (c7629w.f31998o.get() != j13) {
                                    AbstractC4012c.m11454f("AuthRepositoryImpl", "Session changed during LTT stage; discarding staged chain", null);
                                    CredentialRefreshResult credentialRefreshResult20 = CredentialRefreshResult.FAILED;
                                    c7629w.f31997n.set(false);
                                    return credentialRefreshResult20;
                                }
                                mutex = c7629w.f31993j;
                                c7625u.f31967e = c7629w;
                                c7625u.f31968f = c7588f;
                                c7625u.f31969s = mutex;
                                c7625u.f31963H = j13;
                                c7625u.f31966Q = 7;
                                if (mutex.mo14314a(c7625u) != enumC9174a) {
                                    c7588f2 = c7588f;
                                    if (c7629w.f31998o.get() == j13) {
                                        AbstractC4012c.m11454f("AuthRepositoryImpl", "Session changed before LTT commit; discarding staged chain", null);
                                        credentialRefreshResult = CredentialRefreshResult.FAILED;
                                    } else {
                                        c7625u.f31967e = c7629w;
                                        c7625u.f31968f = mutex;
                                        c7625u.f31969s = null;
                                        c7625u.f31966Q = 8;
                                        AppDatabase appDatabase2 = c7629w.f31991h;
                                        objM13954b = AbstractC6161j.m13954b(appDatabase2, c7625u, new C0663n0(appDatabase2, (Continuation) null, new C7600j(c7629w, c7588f2, null)));
                                        if (objM13954b != enumC9174a) {
                                            objM13954b = Unit.f28134a;
                                        }
                                        if (objM13954b != enumC9174a) {
                                            mutex2 = mutex;
                                            c7629w3 = c7629w;
                                            c7629w3.f31998o.incrementAndGet();
                                            credentialRefreshResult = CredentialRefreshResult.REFRESHED;
                                            mutex = mutex2;
                                            c7629w = c7629w3;
                                        }
                                    }
                                    mutex.mo14315d(null);
                                    if (credentialRefreshResult == CredentialRefreshResult.REFRESHED) {
                                        AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT refresh completed; previous tokens expired and new LTT/FPT/OTT activated");
                                        break;
                                    }
                                    c7629w.f31997n.set(false);
                                    return credentialRefreshResult;
                                }
                                return enumC9174a;
                            } catch (Exception e17) {
                                e2 = e17;
                                c7629w = c7629w8;
                                AbstractC4012c.m11452d("AuthRepositoryImpl", "Failed to stage LTT/FPT/OTT during refresh; keeping previous session: " + e2.getMessage(), e2);
                                CredentialRefreshResult credentialRefreshResult21 = CredentialRefreshResult.FAILED;
                                c7629w.f31997n.set(false);
                                return credentialRefreshResult21;
                            } catch (Throwable th5) {
                                th = th5;
                                r15 = c7629w8;
                                r15.f31997n.set(false);
                                throw th;
                            }
                        case 7:
                            j13 = c7625u.f31963H;
                            mutex = (Mutex) c7625u.f31969s;
                            c7588f2 = (C7588f) c7625u.f31968f;
                            c7629w4 = c7625u.f31967e;
                            try {
                                AbstractC11267qe.m20542b(objM10192b2);
                                c7629w = c7629w4;
                                if (c7629w.f31998o.get() == j13) {
                                    c7625u.f31967e = c7629w;
                                    c7625u.f31968f = mutex;
                                    c7625u.f31969s = null;
                                    c7625u.f31966Q = 8;
                                    AppDatabase appDatabase3 = c7629w.f31991h;
                                    objM13954b = AbstractC6161j.m13954b(appDatabase3, c7625u, new C0663n0(appDatabase3, (Continuation) null, new C7600j(c7629w, c7588f2, null)));
                                    if (objM13954b != enumC9174a) {
                                        objM13954b = Unit.f28134a;
                                    }
                                    if (objM13954b != enumC9174a) {
                                        mutex2 = mutex;
                                        c7629w3 = c7629w;
                                        c7629w3.f31998o.incrementAndGet();
                                        credentialRefreshResult = CredentialRefreshResult.REFRESHED;
                                        mutex = mutex2;
                                        c7629w = c7629w3;
                                    }
                                    return enumC9174a;
                                }
                                AbstractC4012c.m11454f("AuthRepositoryImpl", "Session changed before LTT commit; discarding staged chain", null);
                                credentialRefreshResult = CredentialRefreshResult.FAILED;
                                mutex.mo14315d(null);
                                if (credentialRefreshResult == CredentialRefreshResult.REFRESHED) {
                                    AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT refresh completed; previous tokens expired and new LTT/FPT/OTT activated");
                                }
                                break;
                            } catch (Exception e18) {
                                e = e18;
                                AbstractC4012c.m11452d("AuthRepositoryImpl", "Failed to commit staged LTT/FPT/OTT: " + e.getMessage(), e);
                                credentialRefreshResult = CredentialRefreshResult.FAILED;
                                c7629w = c7629w4;
                            }
                            c7629w.f31997n.set(false);
                            return credentialRefreshResult;
                        case 8:
                            mutex2 = (Mutex) c7625u.f31968f;
                            c7629w3 = c7625u.f31967e;
                            try {
                                AbstractC11267qe.m20542b(objM10192b2);
                                c7629w3.f31998o.incrementAndGet();
                                credentialRefreshResult = CredentialRefreshResult.REFRESHED;
                                mutex = mutex2;
                                c7629w = c7629w3;
                                mutex.mo14315d(null);
                                if (credentialRefreshResult == CredentialRefreshResult.REFRESHED) {
                                    AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT refresh completed; previous tokens expired and new LTT/FPT/OTT activated");
                                    break;
                                }
                                c7629w.f31997n.set(false);
                                return credentialRefreshResult;
                            } catch (Throwable th6) {
                                th = th6;
                                mutex2.mo14315d(null);
                                throw th;
                            }
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (Throwable th7) {
                    th = th7;
                }
            } catch (Throwable th8) {
                th = th8;
            }
        } catch (Throwable th9) {
            th = th9;
            r15 = c7629w5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0066, code lost:
    
        if (r7 == r1) goto L30;
     */
    /* JADX INFO: renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m16158n(AbstractC9529c abstractC9529c) throws Throwable {
        C7609m c7609m;
        if (abstractC9529c instanceof C7609m) {
            c7609m = (C7609m) abstractC9529c;
            int i11 = c7609m.f31874H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7609m.f31874H = i11 - Integer.MIN_VALUE;
            } else {
                c7609m = new C7609m(this, abstractC9529c);
            }
        } else {
            c7609m = new C7609m(this, abstractC9529c);
        }
        Object objM16161q = c7609m.f31876f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c7609m.f31874H;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(objM16161q);
                c7609m.f31875e = this;
                c7609m.f31874H = 1;
                objM16161q = m16161q(c7609m);
                if (objM16161q == enumC9174a) {
                    return enumC9174a;
                }
            } else {
                if (i12 != 1) {
                    if (i12 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(objM16161q);
                    return (AnonymousTokens) objM16161q;
                }
                this = c7609m.f31875e;
                AbstractC11267qe.m20542b(objM16161q);
            }
            return (AnonymousTokens) objM16161q;
        } catch (AbstractC8244c e2) {
            if (e2.f34775a != 800300) {
                throw e2;
            }
            AbstractC2834b.m8480A("getTokens hit invalid state (likely LTT id race); retrying once: ", e2.getMessage(), "AuthRepositoryImpl", null);
            c7609m.f31875e = null;
            c7609m.f31874H = 2;
            objM16161q = this.m16161q(c7609m);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: o */
    public final Object m16159o(AbstractC9529c abstractC9529c) {
        C7594h c7594h;
        if (abstractC9529c instanceof C7594h) {
            c7594h = (C7594h) abstractC9529c;
            int i11 = c7594h.f31793H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7594h.f31793H = i11 - Integer.MIN_VALUE;
            } else {
                c7594h = new C7594h(this, abstractC9529c);
            }
        } else {
            c7594h = new C7594h(this, abstractC9529c);
        }
        Object objM10192b = c7594h.f31795f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c7594h.f31793H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM10192b);
            c7594h.f31794e = this;
            c7594h.f31793H = 1;
            objM10192b = this.f31989f.m10192b(ProactiveRenewalPolicy.TOKEN_OTT, c7594h);
            if (objM10192b == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c7594h.f31794e;
            AbstractC11267qe.m20542b(objM10192b);
        }
        TokenValidationPolicyModel tokenValidationPolicyModel = (TokenValidationPolicyModel) objM10192b;
        if (tokenValidationPolicyModel == null) {
            AbstractC4012c.m11452d("AuthRepositoryImpl", "No token validation policy present for ott", null);
            throw new C8247f("No token validation policy present for ott", 4);
        }
        String tokenValidationPolicyId = tokenValidationPolicyModel.getTokenValidationPolicyId();
        C3517x1 c3517x1M10761x = C3520y1.m10761x();
        long epochSecond = Instant.now().getEpochSecond();
        long validitySeconds = tokenValidationPolicyModel.getValiditySeconds();
        long windowSizeSeconds = tokenValidationPolicyModel.getWindowSizeSeconds();
        c3517x1M10761x.m10753f(((epochSecond + validitySeconds) / windowSizeSeconds) * windowSizeSeconds);
        return new PublicMetadata(tokenValidationPolicyId, (C3520y1) c3517x1M10761x.m10466a(), this.f31990g.m21509a());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: p */
    public final Object m16160p(AbstractC9529c abstractC9529c) {
        C7603k c7603k;
        if (abstractC9529c instanceof C7603k) {
            c7603k = (C7603k) abstractC9529c;
            int i11 = c7603k.f31839H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7603k.f31839H = i11 - Integer.MIN_VALUE;
            } else {
                c7603k = new C7603k(this, abstractC9529c);
            }
        } else {
            c7603k = new C7603k(this, abstractC9529c);
        }
        Object objM10192b = c7603k.f31841f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c7603k.f31839H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM10192b);
            c7603k.f31840e = this;
            c7603k.f31839H = 1;
            objM10192b = this.f31989f.m10192b(ProactiveRenewalPolicy.TOKEN_LTT, c7603k);
            if (objM10192b == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c7603k.f31840e;
            AbstractC11267qe.m20542b(objM10192b);
        }
        TokenValidationPolicyModel tokenValidationPolicyModel = (TokenValidationPolicyModel) objM10192b;
        if (tokenValidationPolicyModel == null) {
            AbstractC4012c.m11452d("AuthRepositoryImpl", "No token validation policy present for ltt", null);
            throw new C8243b(6, (Exception) null, "No token validation policy present for ltt");
        }
        String tokenValidationPolicyId = tokenValidationPolicyModel.getTokenValidationPolicyId();
        long validitySeconds = tokenValidationPolicyModel.getValiditySeconds();
        long windowSizeSeconds = tokenValidationPolicyModel.getWindowSizeSeconds();
        C3517x1 c3517x1M10761x = C3520y1.m10761x();
        c3517x1M10761x.m10753f(((Instant.now().getEpochSecond() + validitySeconds) / windowSizeSeconds) * windowSizeSeconds);
        return new PublicMetadata(tokenValidationPolicyId, (C3520y1) c3517x1M10761x.m10466a(), this.f31990g.m21509a());
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0300  */
    /* JADX WARN: Code duplicated, block: B:108:0x0314  */
    /* JADX WARN: Code duplicated, block: B:109:0x0316  */
    /* JADX WARN: Code duplicated, block: B:112:0x031f A[Catch: all -> 0x0324, TryCatch #0 {all -> 0x0324, blocks: (B:125:0x0359, B:127:0x0361, B:226:0x05e4, B:227:0x05ee, B:110:0x031b, B:112:0x031f, B:118:0x032d, B:122:0x033b, B:106:0x0303), top: B:230:0x0303 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x0328  */
    /* JADX WARN: Code duplicated, block: B:117:0x032b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:124:0x0357  */
    /* JADX WARN: Code duplicated, block: B:125:0x0359 A[Catch: all -> 0x0324, PHI: r0 r3 r4 r9 r31
      0x0359: PHI (r0v35 np.w) = (r0v29 np.w), (r0v38 np.w) binds: [B:123:0x0355, B:40:0x0164] A[DONT_GENERATE, DONT_INLINE]
      0x0359: PHI (r3v29 java.lang.Object) = (r3v22 java.lang.Object), (r3v36 java.lang.Object) binds: [B:123:0x0355, B:40:0x0164] A[DONT_GENERATE, DONT_INLINE]
      0x0359: PHI (r4v16 kotlinx.coroutines.sync.Mutex) = (r4v12 kotlinx.coroutines.sync.Mutex), (r4v17 kotlinx.coroutines.sync.Mutex) binds: [B:123:0x0355, B:40:0x0164] A[DONT_GENERATE, DONT_INLINE]
      0x0359: PHI (r9v16 long) = (r9v12 long), (r9v17 long) binds: [B:123:0x0355, B:40:0x0164] A[DONT_GENERATE, DONT_INLINE]
      0x0359: PHI (r31v10 int) = (r31v6 int), (r31v11 int) binds: [B:123:0x0355, B:40:0x0164] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0324, blocks: (B:125:0x0359, B:127:0x0361, B:226:0x05e4, B:227:0x05ee, B:110:0x031b, B:112:0x031f, B:118:0x032d, B:122:0x033b, B:106:0x0303), top: B:230:0x0303 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x0361 A[Catch: all -> 0x0324, TRY_LEAVE, TryCatch #0 {all -> 0x0324, blocks: (B:125:0x0359, B:127:0x0361, B:226:0x05e4, B:227:0x05ee, B:110:0x031b, B:112:0x031f, B:118:0x032d, B:122:0x033b, B:106:0x0303), top: B:230:0x0303 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x0381  */
    /* JADX WARN: Code duplicated, block: B:136:0x0386  */
    /* JADX WARN: Code duplicated, block: B:138:0x0397  */
    /* JADX WARN: Code duplicated, block: B:140:0x03a2 A[LOOP:0: B:139:0x03a0->B:140:0x03a2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:147:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:150:0x03fd A[Catch: all -> 0x0109, TRY_LEAVE, TryCatch #3 {all -> 0x0109, blocks: (B:28:0x0101, B:34:0x011f, B:148:0x03f9, B:150:0x03fd), top: B:235:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:153:0x041d  */
    /* JADX WARN: Code duplicated, block: B:154:0x0421  */
    /* JADX WARN: Code duplicated, block: B:157:0x042a  */
    /* JADX WARN: Code duplicated, block: B:160:0x044a  */
    /* JADX WARN: Code duplicated, block: B:167:0x0481  */
    /* JADX WARN: Code duplicated, block: B:170:0x048b A[Catch: all -> 0x0099, TRY_LEAVE, TryCatch #4 {all -> 0x0099, blocks: (B:17:0x0091, B:176:0x04b5, B:177:0x04c1, B:22:0x00af, B:168:0x0486, B:170:0x048b), top: B:235:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:184:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:188:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:191:0x0511  */
    /* JADX WARN: Code duplicated, block: B:192:0x0513  */
    /* JADX WARN: Code duplicated, block: B:194:0x0516  */
    /* JADX WARN: Code duplicated, block: B:197:0x0533  */
    /* JADX WARN: Code duplicated, block: B:200:0x0545  */
    /* JADX WARN: Code duplicated, block: B:201:0x054d  */
    /* JADX WARN: Code duplicated, block: B:202:0x0556  */
    /* JADX WARN: Code duplicated, block: B:205:0x0561 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:206:0x0563  */
    /* JADX WARN: Code duplicated, block: B:208:0x0567  */
    /* JADX WARN: Code duplicated, block: B:209:0x0570  */
    /* JADX WARN: Code duplicated, block: B:212:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:221:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:223:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:225:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:231:0x03d6 A[EXC_TOP_SPLITTER, PHI: r0 r3 r4 r5 r9 r11 r31
      0x03d6: PHI (r0v47 long) = (r0v44 long), (r0v52 long) binds: [B:142:0x03d2, B:36:0x012c] A[DONT_GENERATE, DONT_INLINE]
      0x03d6: PHI (r3v40 np.w) = (r3v37 np.w), (r3v43 np.w) binds: [B:142:0x03d2, B:36:0x012c] A[DONT_GENERATE, DONT_INLINE]
      0x03d6: PHI (r4v24 ??) = (r4v35 ??), (r4v25 ??) binds: [B:142:0x03d2, B:36:0x012c] A[DONT_GENERATE, DONT_INLINE]
      0x03d6: PHI (r5v34 com.sec.spac.core.domain.model.PublicMetadata) = (r5v32 com.sec.spac.core.domain.model.PublicMetadata), (r5v37 com.sec.spac.core.domain.model.PublicMetadata) binds: [B:142:0x03d2, B:36:0x012c] A[DONT_GENERATE, DONT_INLINE]
      0x03d6: PHI (r9v20 long) = (r9v18 long), (r9v21 long) binds: [B:142:0x03d2, B:36:0x012c] A[DONT_GENERATE, DONT_INLINE]
      0x03d6: PHI (r11v11 byte[]) = (r11v10 byte[]), (r11v14 byte[]) binds: [B:142:0x03d2, B:36:0x012c] A[DONT_GENERATE, DONT_INLINE]
      0x03d6: PHI (r31v14 int) = (r31v12 int), (r31v15 int) binds: [B:142:0x03d2, B:36:0x012c] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x00d0 A[PHI: r0 r3 r5 r9 r11 r12 r31
      0x00d0: PHI (r0v69 kotlinx.coroutines.sync.Mutex) = (r0v66 kotlinx.coroutines.sync.Mutex), (r0v74 kotlinx.coroutines.sync.Mutex) binds: [B:162:0x0463, B:24:0x00b9] A[DONT_GENERATE, DONT_INLINE]
      0x00d0: PHI (r3v50 long) = (r3v48 long), (r3v51 long) binds: [B:162:0x0463, B:24:0x00b9] A[DONT_GENERATE, DONT_INLINE]
      0x00d0: PHI (r5v49 com.sec.spac.core.domain.model.PublicMetadata) = (r5v45 com.sec.spac.core.domain.model.PublicMetadata), (r5v52 com.sec.spac.core.domain.model.PublicMetadata) binds: [B:162:0x0463, B:24:0x00b9] A[DONT_GENERATE, DONT_INLINE]
      0x00d0: PHI (r9v28 long) = (r9v26 long), (r9v29 long) binds: [B:162:0x0463, B:24:0x00b9] A[DONT_GENERATE, DONT_INLINE]
      0x00d0: PHI (r11v26 byte[]) = (r11v23 byte[]), (r11v29 byte[]) binds: [B:162:0x0463, B:24:0x00b9] A[DONT_GENERATE, DONT_INLINE]
      0x00d0: PHI (r12v24 np.w) = (r12v22 np.w), (r12v26 np.w) binds: [B:162:0x0463, B:24:0x00b9] A[DONT_GENERATE, DONT_INLINE]
      0x00d0: PHI (r31v23 int) = (r31v21 int), (r31v24 int) binds: [B:162:0x0463, B:24:0x00b9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:56:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:57:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:62:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:66:0x020e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0219  */
    /* JADX WARN: Code duplicated, block: B:70:0x0221  */
    /* JADX WARN: Code duplicated, block: B:74:0x0241  */
    /* JADX WARN: Code duplicated, block: B:77:0x024e  */
    /* JADX WARN: Code duplicated, block: B:78:0x0255  */
    /* JADX WARN: Code duplicated, block: B:80:0x0259  */
    /* JADX WARN: Code duplicated, block: B:82:0x025f  */
    /* JADX WARN: Code duplicated, block: B:85:0x027b  */
    /* JADX WARN: Code duplicated, block: B:86:0x0280  */
    /* JADX WARN: Code duplicated, block: B:88:0x028a  */
    /* JADX WARN: Code duplicated, block: B:89:0x028f  */
    /* JADX WARN: Code duplicated, block: B:94:0x02aa A[ADDED_TO_REGION] */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x04a8, code lost:
    
        if (r1.m11677x(r6, r8) == r2) goto L196;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r1v35, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r4v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v38, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v41, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r5v50 */
    /* JADX WARN: Type inference failed for: r5v53, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v56 */
    /* JADX WARN: Type inference failed for: r5v58, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r5v70 */
    /* JADX WARN: Type inference failed for: r5v71 */
    /* JADX WARN: Type inference failed for: r5v72 */
    /* JADX WARN: Type inference failed for: r5v73 */
    /* JADX WARN: Type inference failed for: r5v74 */
    /* JADX WARN: Type inference failed for: r5v75 */
    /* JADX WARN: Type inference failed for: r5v76 */
    /* JADX WARN: Type inference failed for: r5v77 */
    /* JADX INFO: renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m16161q(AbstractC9529c abstractC9529c) throws Throwable {
        C7611n c7611n;
        ?? r5;
        ?? r1;
        ?? r11;
        LTTModel lTTModel;
        long epochSecond;
        Long ttlInSeconds;
        int i11;
        Object objM10192b;
        C7629w c7629w;
        int i12;
        LTTModel lTTModel2;
        TokenValidationPolicyModel tokenValidationPolicyModel;
        long validitySeconds;
        long j11;
        long j12;
        LTTModel lTTModel3;
        Long l11;
        C7629w c7629w2;
        TokenValidationPolicyModel tokenValidationPolicyModel2;
        long validitySeconds2;
        RenewalWindow renewalWindow;
        String jitterSeed;
        long j13;
        long j14;
        boolean z9;
        Mutex mutex;
        long j15;
        Continuation continuation;
        Mutex mutex2;
        Object objM11601G;
        Object obj;
        C7629w c7629w3;
        LTTModel lTTModel4;
        Long ttlInSeconds2;
        Object objM16149e;
        Object objM11601G2;
        long j16;
        LTTModel lTTModel5;
        String hex;
        int length;
        byte[] bArr;
        int i13;
        PublicMetadata publicMetadata;
        long id2;
        Object objMo14314a;
        Object objM11656K;
        C7629w c7629w4;
        ?? r12;
        long j17;
        byte[] bArr2;
        PublicMetadata publicMetadata2;
        OTTModel oTTModel;
        byte[] bArr3;
        OTTModel oTTModel2;
        C4208e c4208e;
        long id3;
        ?? r13;
        PublicMetadata publicMetadata3;
        byte[] bArr4;
        C7629w c7629w5;
        Mutex mutex3;
        Object objM11656K2;
        long j18;
        C7629w c7629w6;
        byte[] bArrM21878a;
        byte[] bArrM21878a2;
        PublicMetadata publicMetadata4;
        Object objM11652F;
        byte[] bArr5;
        PublicMetadata publicMetadata5;
        byte[] bArr6;
        byte[] bArr7;
        long j19;
        long j21;
        C7629w c7629w7;
        int iIntValue;
        int i14;
        int i15;
        Object objM16147c;
        C7629w c7629w8;
        byte[] bArr8;
        byte[] bArr9;
        int i16;
        PublicMetadata publicMetadata6;
        byte[] bArr10;
        PublicMetadata publicMetadata7;
        int i17;
        byte[] bArr11;
        byte[] bArr12;
        byte[] bArr13;
        PublicMetadata publicMetadata8;
        boolean z11;
        String strM17546g;
        C5518c c5518c;
        AtomicBoolean guard;
        C5778a c5778a;
        Continuation continuation2;
        int i18;
        C7629w c7629w9 = this;
        if (!(abstractC9529c instanceof C7611n) || (r5 = (i18 = (c7611n = (C7611n) abstractC9529c).f31896j2) & Integer.MIN_VALUE) == 0) {
            c7611n = new C7611n(c7629w9, abstractC9529c);
        } else {
            c7611n.f31896j2 = i18 - Integer.MIN_VALUE;
        }
        C7611n c7611n2 = c7611n;
        Object objM11601G3 = c7611n2.f31894h2;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        ?? r14 = c7611n2.f31896j2;
        int i19 = 4;
        int i21 = 2;
        String str = "AuthRepositoryImpl";
        try {
            try {
                try {
                    switch (r14) {
                        case 0:
                            AbstractC11267qe.m20542b(objM11601G3);
                            c7611n2.f31892e = c7629w9;
                            c7611n2.f31896j2 = 1;
                            objM11601G3 = c7629w9.f31986c.m11601G(c7611n2);
                            if (objM11601G3 != enumC9174a) {
                                lTTModel = (LTTModel) objM11601G3;
                                epochSecond = Instant.now().getEpochSecond();
                                if (lTTModel != null) {
                                    ttlInSeconds = lTTModel.getTtlInSeconds();
                                } else {
                                    ttlInSeconds = null;
                                }
                                if (ttlInSeconds != null || ttlInSeconds.longValue() > epochSecond) {
                                    i11 = 0;
                                } else {
                                    i11 = 1;
                                }
                                C3397t0 c3397t0 = c7629w9.f31989f;
                                c7611n2.f31892e = c7629w9;
                                c7611n2.f31893f = lTTModel;
                                c7611n2.f31897s = ttlInSeconds;
                                c7611n2.f31887Q = epochSecond;
                                c7611n2.f31890Y = i11;
                                c7611n2.f31896j2 = 2;
                                objM10192b = c3397t0.m10192b(ProactiveRenewalPolicy.TOKEN_FPT, c7611n2);
                                if (objM10192b != enumC9174a) {
                                    c7629w = c7629w9;
                                    i12 = i11;
                                    lTTModel2 = lTTModel;
                                    objM11601G3 = objM10192b;
                                    tokenValidationPolicyModel = (TokenValidationPolicyModel) objM11601G3;
                                    if (tokenValidationPolicyModel != null) {
                                        validitySeconds = tokenValidationPolicyModel.getValiditySeconds();
                                    } else {
                                        validitySeconds = 0;
                                    }
                                    C3397t0 c3397t1 = c7629w.f31989f;
                                    c7611n2.f31892e = c7629w;
                                    c7611n2.f31893f = lTTModel2;
                                    c7611n2.f31897s = ttlInSeconds;
                                    c7611n2.f31887Q = epochSecond;
                                    c7611n2.f31890Y = i12;
                                    c7611n2.f31889X = validitySeconds;
                                    c7611n2.f31896j2 = 3;
                                    objM11601G3 = c3397t1.m10192b(ProactiveRenewalPolicy.TOKEN_LTT, c7611n2);
                                    if (objM11601G3 != enumC9174a) {
                                        j11 = epochSecond;
                                        j12 = validitySeconds;
                                        lTTModel3 = lTTModel2;
                                        l11 = ttlInSeconds;
                                        c7629w2 = c7629w;
                                        tokenValidationPolicyModel2 = (TokenValidationPolicyModel) objM11601G3;
                                        ProactiveRenewalPolicy proactiveRenewalPolicy = ProactiveRenewalPolicy.INSTANCE;
                                        if (tokenValidationPolicyModel2 != null) {
                                            validitySeconds2 = tokenValidationPolicyModel2.getValiditySeconds();
                                        } else {
                                            validitySeconds2 = 0;
                                        }
                                        if (tokenValidationPolicyModel2 != null || (renewalWindow = tokenValidationPolicyModel2.getRenewalWindow()) == null) {
                                            RenewalWindow.INSTANCE.getClass();
                                            renewalWindow = RenewalWindow.DISABLED;
                                        }
                                        jitterSeed = c7629w2.m16151g();
                                        proactiveRenewalPolicy.getClass();
                                        AbstractC6405j.m14278f(renewalWindow, "renewalWindow");
                                        AbstractC6405j.m14278f(jitterSeed, "jitterSeed");
                                        if (l11 != null) {
                                            j13 = j12;
                                            j14 = j11;
                                        } else {
                                            if (l11.longValue() - j11 > 0) {
                                                j13 = j12;
                                                j14 = j11;
                                            } else {
                                                j13 = j12;
                                                j14 = j11;
                                                if (j14 >= ProactiveRenewalPolicy.m10262a(l11.longValue(), j12, j11, validitySeconds2, renewalWindow, jitterSeed, ProactiveRenewalPolicy.TOKEN_LTT)) {
                                                }
                                                if (lTTModel3 == null && i12 == 0) {
                                                    if (!z9) {
                                                        continuation = null;
                                                        AbstractC4012c.m11453e("AuthRepositoryImpl", "Found existing LTT.");
                                                    } else if (c7629w2.f31997n.get()) {
                                                        AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT refresh already in progress, skipping background refresh trigger");
                                                        continuation = null;
                                                    } else {
                                                        AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT past proactive renewal deadline (buffer=FPT lifetime " + j13 + "s). Triggering background refresh.");
                                                        continuation = null;
                                                        AbstractC0878d0.m2345C(c7629w2.f31995l, null, null, new C0637e1(c7629w2, continuation, i19), 3);
                                                    }
                                                    C4206c c4206c = c7629w2.f31986c;
                                                    c7611n2.f31892e = c7629w2;
                                                    c7611n2.f31893f = continuation;
                                                    c7611n2.f31897s = continuation;
                                                    c7611n2.f31887Q = j14;
                                                    c7611n2.f31896j2 = 7;
                                                    objM11601G2 = c4206c.m11601G(c7611n2);
                                                    if (objM11601G2 != enumC9174a) {
                                                        j16 = j14;
                                                        lTTModel5 = (LTTModel) objM11601G2;
                                                        if (lTTModel5 != null) {
                                                            AbstractC4012c.m11452d("AuthRepositoryImpl", "LTT not found even after successful authentication.", null);
                                                            throw new C8243b("LTT not found post-authentication", 0, 6);
                                                        }
                                                        hex = lTTModel5.getLtt();
                                                        AbstractC6405j.m14278f(hex, "hex");
                                                        if (hex.length() % 2 == 0) {
                                                            throw new IllegalStateException("Must have an even length");
                                                        }
                                                        length = hex.length() / 2;
                                                        bArr = new byte[length];
                                                        i13 = 0;
                                                        while (i13 < length) {
                                                            int i22 = i13 + 1;
                                                            bArr[i13] = (byte) Integer.parseInt(hex, i13 * 2, i22 * 2, 16);
                                                            i13 = i22;
                                                        }
                                                        publicMetadata = lTTModel5.getPublicMetadata();
                                                        id2 = lTTModel5.getId();
                                                        C7414b c7414b = c7629w2.f31992i;
                                                        c7611n2.f31892e = c7629w2;
                                                        c7611n2.f31893f = bArr;
                                                        c7611n2.f31897s = publicMetadata;
                                                        c7611n2.f31884H = c7414b;
                                                        c7611n2.f31887Q = j16;
                                                        c7611n2.f31889X = id2;
                                                        c7611n2.f31896j2 = 8;
                                                        objMo14314a = c7414b.mo14314a(c7611n2);
                                                        r11 = c7414b;
                                                        if (objMo14314a != enumC9174a) {
                                                            C4208e c4208e2 = c7629w2.f31987d;
                                                            c7611n2.f31892e = c7629w2;
                                                            c7611n2.f31893f = bArr;
                                                            c7611n2.f31897s = publicMetadata;
                                                            c7611n2.f31884H = r11;
                                                            c7611n2.f31887Q = j16;
                                                            c7611n2.f31889X = id2;
                                                            c7611n2.f31896j2 = 9;
                                                            objM11656K = c4208e2.m11656K(id2, c7611n2);
                                                            if (objM11656K != enumC9174a) {
                                                                c7629w4 = c7629w2;
                                                                PublicMetadata publicMetadata9 = publicMetadata;
                                                                r12 = r11;
                                                                j17 = id2;
                                                                objM11601G3 = objM11656K;
                                                                bArr2 = bArr;
                                                                publicMetadata2 = publicMetadata9;
                                                                oTTModel = (OTTModel) objM11601G3;
                                                                if (oTTModel != null) {
                                                                    c4208e = c7629w4.f31987d;
                                                                    id3 = oTTModel.getId();
                                                                    c7611n2.f31892e = c7629w4;
                                                                    c7611n2.f31893f = bArr2;
                                                                    c7611n2.f31897s = publicMetadata2;
                                                                    c7611n2.f31884H = r12;
                                                                    c7611n2.f31885L = oTTModel;
                                                                    c7611n2.f31887Q = j16;
                                                                    c7611n2.f31889X = j17;
                                                                    c7611n2.f31896j2 = 10;
                                                                    if (c4208e.m11677x(id3, c7611n2) != enumC9174a) {
                                                                        bArr3 = bArr2;
                                                                        oTTModel2 = oTTModel;
                                                                        r13 = r12;
                                                                    }
                                                                } else {
                                                                    bArr3 = bArr2;
                                                                    oTTModel2 = null;
                                                                    r13 = r12;
                                                                }
                                                                r13.mo14315d(null);
                                                                if (oTTModel2 == null) {
                                                                    AbstractC4012c.m11453e("AuthRepositoryImpl", "OTT entry not found. Reissuing OTTs.");
                                                                    c7611n2.f31892e = c7629w4;
                                                                    c7611n2.f31893f = bArr3;
                                                                    c7611n2.f31897s = publicMetadata2;
                                                                    c7611n2.f31884H = null;
                                                                    c7611n2.f31885L = null;
                                                                    c7611n2.f31887Q = j16;
                                                                    c7611n2.f31889X = j17;
                                                                    c7611n2.f31896j2 = 11;
                                                                    if (c7629w4.m16150f(true, true, c7611n2) != enumC9174a) {
                                                                        publicMetadata3 = publicMetadata2;
                                                                        bArr4 = bArr3;
                                                                        c7629w5 = c7629w4;
                                                                        mutex3 = c7629w5.f31992i;
                                                                        c7611n2.f31892e = c7629w5;
                                                                        c7611n2.f31893f = bArr4;
                                                                        c7611n2.f31897s = publicMetadata3;
                                                                        c7611n2.f31884H = mutex3;
                                                                        c7611n2.f31887Q = j16;
                                                                        c7611n2.f31889X = j17;
                                                                        c7611n2.f31896j2 = 12;
                                                                        if (mutex3.mo14314a(c7611n2) != enumC9174a) {
                                                                            r1 = mutex3;
                                                                            C4208e c4208e3 = c7629w5.f31987d;
                                                                            c7611n2.f31892e = c7629w5;
                                                                            c7611n2.f31893f = bArr4;
                                                                            c7611n2.f31897s = publicMetadata3;
                                                                            c7611n2.f31884H = r1;
                                                                            c7611n2.f31887Q = j16;
                                                                            c7611n2.f31889X = j17;
                                                                            c7611n2.f31896j2 = 13;
                                                                            objM11656K2 = c4208e3.m11656K(j17, c7611n2);
                                                                            if (objM11656K2 != enumC9174a) {
                                                                                c7629w4 = c7629w5;
                                                                                bArr3 = bArr4;
                                                                                publicMetadata2 = publicMetadata3;
                                                                                r5 = r1;
                                                                                objM11601G3 = objM11656K2;
                                                                                oTTModel2 = (OTTModel) objM11601G3;
                                                                                if (oTTModel2 != null) {
                                                                                    C4208e c4208e4 = c7629w4.f31987d;
                                                                                    long id4 = oTTModel2.getId();
                                                                                    c7611n2.f31892e = c7629w4;
                                                                                    c7611n2.f31893f = bArr3;
                                                                                    c7611n2.f31897s = publicMetadata2;
                                                                                    c7611n2.f31884H = r5;
                                                                                    c7611n2.f31885L = oTTModel2;
                                                                                    c7611n2.f31887Q = j16;
                                                                                    c7611n2.f31889X = j17;
                                                                                    c7611n2.f31896j2 = 14;
                                                                                    r5 = r5;
                                                                                    break;
                                                                                }
                                                                                throw new C8249h("OTT entry not found after issuance", 800300, null, 4);
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    str = "AuthRepositoryImpl";
                                                                    j18 = j16;
                                                                    c7629w6 = c7629w4;
                                                                    bArrM21878a = AbstractC12345cd.m21878a(oTTModel2.getOtt());
                                                                    bArrM21878a2 = AbstractC12345cd.m21878a(oTTModel2.getOttSalt());
                                                                    publicMetadata4 = oTTModel2.getPublicMetadata();
                                                                    C4208e c4208e5 = c7629w6.f31987d;
                                                                    c7611n2.f31892e = c7629w6;
                                                                    c7611n2.f31893f = bArr3;
                                                                    c7611n2.f31897s = publicMetadata2;
                                                                    c7611n2.f31884H = bArrM21878a;
                                                                    c7611n2.f31885L = bArrM21878a2;
                                                                    c7611n2.f31886M = publicMetadata4;
                                                                    c7611n2.f31887Q = j18;
                                                                    c7611n2.f31889X = j17;
                                                                    c7611n2.f31896j2 = 15;
                                                                    objM11652F = c4208e5.m11652F(j17, c7611n2);
                                                                    if (objM11652F != enumC9174a) {
                                                                        byte[] bArr14 = bArr3;
                                                                        bArr5 = bArrM21878a;
                                                                        objM11601G3 = objM11652F;
                                                                        publicMetadata5 = publicMetadata2;
                                                                        bArr6 = bArr14;
                                                                        bArr7 = bArrM21878a2;
                                                                        j19 = j18;
                                                                        j21 = j17;
                                                                        c7629w7 = c7629w6;
                                                                        iIntValue = ((Number) objM11601G3).intValue();
                                                                        C12069i c12069i = AbstractC12075o.f45965a;
                                                                        if (iIntValue < 3) {
                                                                            i14 = 1;
                                                                        } else {
                                                                            i14 = 0;
                                                                        }
                                                                        if (i14 == 0) {
                                                                            c7611n2.f31892e = c7629w7;
                                                                            c7611n2.f31893f = bArr6;
                                                                            c7611n2.f31897s = publicMetadata5;
                                                                            c7611n2.f31884H = bArr5;
                                                                            c7611n2.f31885L = bArr7;
                                                                            c7611n2.f31886M = publicMetadata4;
                                                                            c7611n2.f31890Y = iIntValue;
                                                                            c7611n2.f31891Z = 3;
                                                                            c7611n2.f31888V1 = i14;
                                                                            c7611n2.f31896j2 = 16;
                                                                            objM16147c = c7629w7.m16147c(j21, j19, c7611n2);
                                                                            if (objM16147c != enumC9174a) {
                                                                                c7629w8 = c7629w7;
                                                                                bArr8 = bArr5;
                                                                                bArr9 = bArr7;
                                                                                i15 = 3;
                                                                                i16 = iIntValue;
                                                                                objM11601G3 = objM16147c;
                                                                                publicMetadata6 = publicMetadata5;
                                                                                bArr10 = bArr6;
                                                                                publicMetadata7 = publicMetadata4;
                                                                                i17 = i14;
                                                                                if (((Boolean) objM11601G3).booleanValue()) {
                                                                                    byte[] bArr15 = bArr8;
                                                                                    bArr13 = bArr9;
                                                                                    bArr12 = bArr15;
                                                                                    i14 = i17;
                                                                                    publicMetadata8 = publicMetadata7;
                                                                                    bArr11 = bArr10;
                                                                                    z11 = true;
                                                                                } else {
                                                                                    i14 = i17;
                                                                                    iIntValue = i16;
                                                                                    publicMetadata4 = publicMetadata7;
                                                                                    c7629w7 = c7629w8;
                                                                                    publicMetadata5 = publicMetadata6;
                                                                                    bArr6 = bArr10;
                                                                                    bArr7 = bArr9;
                                                                                    bArr5 = bArr8;
                                                                                }
                                                                                if (i14 == 0) {
                                                                                    if (i14 != 0) {
                                                                                        strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                                    } else {
                                                                                        strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                                    }
                                                                                    AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                                    c5518c = c7629w8.f31995l;
                                                                                    guard = c7629w8.f31996m;
                                                                                    continuation2 = null;
                                                                                    c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                                    AbstractC6405j.m14278f(c5518c, "<this>");
                                                                                    AbstractC6405j.m14278f(guard, "guard");
                                                                                    if (guard.compareAndSet(false, true)) {
                                                                                        AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                                    }
                                                                                } else {
                                                                                    if (i14 != 0) {
                                                                                        strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                                    } else {
                                                                                        strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                                    }
                                                                                    AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                                    c5518c = c7629w8.f31995l;
                                                                                    guard = c7629w8.f31996m;
                                                                                    continuation2 = null;
                                                                                    c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                                    AbstractC6405j.m14278f(c5518c, "<this>");
                                                                                    AbstractC6405j.m14278f(guard, "guard");
                                                                                    if (guard.compareAndSet(false, true)) {
                                                                                        AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                                    }
                                                                                }
                                                                                AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                                                                return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                                                            }
                                                                        } else {
                                                                            i15 = 3;
                                                                        }
                                                                        c7629w8 = c7629w7;
                                                                        bArr11 = bArr6;
                                                                        bArr12 = bArr5;
                                                                        bArr13 = bArr7;
                                                                        i16 = iIntValue;
                                                                        publicMetadata6 = publicMetadata5;
                                                                        publicMetadata8 = publicMetadata4;
                                                                        z11 = false;
                                                                        if (i14 == 0) {
                                                                            if (i14 != 0) {
                                                                                strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                            } else {
                                                                                strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                            }
                                                                            AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                            c5518c = c7629w8.f31995l;
                                                                            guard = c7629w8.f31996m;
                                                                            continuation2 = null;
                                                                            c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                            AbstractC6405j.m14278f(c5518c, "<this>");
                                                                            AbstractC6405j.m14278f(guard, "guard");
                                                                            if (guard.compareAndSet(false, true)) {
                                                                                AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                            }
                                                                        } else {
                                                                            if (i14 != 0) {
                                                                                strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                            } else {
                                                                                strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                            }
                                                                            AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                            c5518c = c7629w8.f31995l;
                                                                            guard = c7629w8.f31996m;
                                                                            continuation2 = null;
                                                                            c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                            AbstractC6405j.m14278f(c5518c, "<this>");
                                                                            AbstractC6405j.m14278f(guard, "guard");
                                                                            if (guard.compareAndSet(false, true)) {
                                                                                AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                            }
                                                                        }
                                                                        AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                                                        return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    mutex = c7629w2.f31994k;
                                                    c7611n2.f31892e = c7629w2;
                                                    c7611n2.f31893f = mutex;
                                                    c7611n2.f31897s = null;
                                                    c7611n2.f31887Q = j14;
                                                    c7611n2.f31896j2 = 4;
                                                    if (mutex.mo14314a(c7611n2) != enumC9174a) {
                                                        j15 = j14;
                                                        mutex2 = mutex;
                                                        try {
                                                            C4206c c4206c2 = c7629w2.f31986c;
                                                            c7611n2.f31892e = c7629w2;
                                                            c7611n2.f31893f = mutex2;
                                                            c7611n2.f31887Q = j15;
                                                            c7611n2.f31896j2 = 5;
                                                            objM11601G = c4206c2.m11601G(c7611n2);
                                                            if (objM11601G != enumC9174a) {
                                                                C7629w c7629w10 = c7629w2;
                                                                obj = objM11601G;
                                                                c7629w3 = c7629w10;
                                                                lTTModel4 = (LTTModel) obj;
                                                                if (lTTModel4 != null) {
                                                                    ttlInSeconds2 = lTTModel4.getTtlInSeconds();
                                                                } else {
                                                                    ttlInSeconds2 = null;
                                                                }
                                                                if (lTTModel4 != null || (ttlInSeconds2 != null && ttlInSeconds2.longValue() <= j15)) {
                                                                    AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT not found or expired. Replacing LTT/FPT/OTT chain.");
                                                                    c7611n2.f31892e = c7629w3;
                                                                    c7611n2.f31893f = mutex2;
                                                                    c7611n2.f31887Q = j15;
                                                                    c7611n2.f31896j2 = 6;
                                                                    c7629w3.getClass();
                                                                    AbstractC4012c.m11453e("AuthRepositoryImpl", "Authenticating LTT clearExisting: true");
                                                                    objM16149e = c7629w3.m16149e(true, c7611n2);
                                                                    if (objM16149e == enumC9174a) {
                                                                        if (!((Boolean) objM16149e).booleanValue()) {
                                                                            throw new C8245d("LTT authentication failed.", 800101, 0);
                                                                        }
                                                                        AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT authentication successful. Proceeding to OTT issuance.");
                                                                        c7629w2 = c7629w3;
                                                                        long j22 = j15;
                                                                        continuation = null;
                                                                        mutex2.mo14315d(null);
                                                                        j14 = j22;
                                                                        C4206c c4206c3 = c7629w2.f31986c;
                                                                        c7611n2.f31892e = c7629w2;
                                                                        c7611n2.f31893f = continuation;
                                                                        c7611n2.f31897s = continuation;
                                                                        c7611n2.f31887Q = j14;
                                                                        c7611n2.f31896j2 = 7;
                                                                        objM11601G2 = c4206c3.m11601G(c7611n2);
                                                                        if (objM11601G2 != enumC9174a) {
                                                                            j16 = j14;
                                                                            lTTModel5 = (LTTModel) objM11601G2;
                                                                            if (lTTModel5 != null) {
                                                                                AbstractC4012c.m11452d("AuthRepositoryImpl", "LTT not found even after successful authentication.", null);
                                                                                throw new C8243b("LTT not found post-authentication", 0, 6);
                                                                            }
                                                                            hex = lTTModel5.getLtt();
                                                                            AbstractC6405j.m14278f(hex, "hex");
                                                                            if (hex.length() % 2 == 0) {
                                                                                throw new IllegalStateException("Must have an even length");
                                                                            }
                                                                            length = hex.length() / 2;
                                                                            bArr = new byte[length];
                                                                            i13 = 0;
                                                                            while (i13 < length) {
                                                                                int i23 = i13 + 1;
                                                                                bArr[i13] = (byte) Integer.parseInt(hex, i13 * 2, i23 * 2, 16);
                                                                                i13 = i23;
                                                                            }
                                                                            publicMetadata = lTTModel5.getPublicMetadata();
                                                                            id2 = lTTModel5.getId();
                                                                            C7414b c7414b2 = c7629w2.f31992i;
                                                                            c7611n2.f31892e = c7629w2;
                                                                            c7611n2.f31893f = bArr;
                                                                            c7611n2.f31897s = publicMetadata;
                                                                            c7611n2.f31884H = c7414b2;
                                                                            c7611n2.f31887Q = j16;
                                                                            c7611n2.f31889X = id2;
                                                                            c7611n2.f31896j2 = 8;
                                                                            objMo14314a = c7414b2.mo14314a(c7611n2);
                                                                            r11 = c7414b2;
                                                                            if (objMo14314a != enumC9174a) {
                                                                                try {
                                                                                    C4208e c4208e6 = c7629w2.f31987d;
                                                                                    c7611n2.f31892e = c7629w2;
                                                                                    c7611n2.f31893f = bArr;
                                                                                    c7611n2.f31897s = publicMetadata;
                                                                                    c7611n2.f31884H = r11;
                                                                                    c7611n2.f31887Q = j16;
                                                                                    c7611n2.f31889X = id2;
                                                                                    c7611n2.f31896j2 = 9;
                                                                                    objM11656K = c4208e6.m11656K(id2, c7611n2);
                                                                                    if (objM11656K != enumC9174a) {
                                                                                        c7629w4 = c7629w2;
                                                                                        PublicMetadata publicMetadata10 = publicMetadata;
                                                                                        r12 = r11;
                                                                                        j17 = id2;
                                                                                        objM11601G3 = objM11656K;
                                                                                        bArr2 = bArr;
                                                                                        publicMetadata2 = publicMetadata10;
                                                                                        oTTModel = (OTTModel) objM11601G3;
                                                                                        if (oTTModel != null) {
                                                                                            c4208e = c7629w4.f31987d;
                                                                                            id3 = oTTModel.getId();
                                                                                            c7611n2.f31892e = c7629w4;
                                                                                            c7611n2.f31893f = bArr2;
                                                                                            c7611n2.f31897s = publicMetadata2;
                                                                                            c7611n2.f31884H = r12;
                                                                                            c7611n2.f31885L = oTTModel;
                                                                                            c7611n2.f31887Q = j16;
                                                                                            c7611n2.f31889X = j17;
                                                                                            c7611n2.f31896j2 = 10;
                                                                                            if (c4208e.m11677x(id3, c7611n2) != enumC9174a) {
                                                                                                bArr3 = bArr2;
                                                                                                oTTModel2 = oTTModel;
                                                                                                r13 = r12;
                                                                                            }
                                                                                        } else {
                                                                                            bArr3 = bArr2;
                                                                                            oTTModel2 = null;
                                                                                            r13 = r12;
                                                                                        }
                                                                                        r13.mo14315d(null);
                                                                                        if (oTTModel2 == null) {
                                                                                            AbstractC4012c.m11453e("AuthRepositoryImpl", "OTT entry not found. Reissuing OTTs.");
                                                                                            c7611n2.f31892e = c7629w4;
                                                                                            c7611n2.f31893f = bArr3;
                                                                                            c7611n2.f31897s = publicMetadata2;
                                                                                            c7611n2.f31884H = null;
                                                                                            c7611n2.f31885L = null;
                                                                                            c7611n2.f31887Q = j16;
                                                                                            c7611n2.f31889X = j17;
                                                                                            c7611n2.f31896j2 = 11;
                                                                                            if (c7629w4.m16150f(true, true, c7611n2) != enumC9174a) {
                                                                                                publicMetadata3 = publicMetadata2;
                                                                                                bArr4 = bArr3;
                                                                                                c7629w5 = c7629w4;
                                                                                                mutex3 = c7629w5.f31992i;
                                                                                                c7611n2.f31892e = c7629w5;
                                                                                                c7611n2.f31893f = bArr4;
                                                                                                c7611n2.f31897s = publicMetadata3;
                                                                                                c7611n2.f31884H = mutex3;
                                                                                                c7611n2.f31887Q = j16;
                                                                                                c7611n2.f31889X = j17;
                                                                                                c7611n2.f31896j2 = 12;
                                                                                                if (mutex3.mo14314a(c7611n2) != enumC9174a) {
                                                                                                    r1 = mutex3;
                                                                                                    try {
                                                                                                        C4208e c4208e7 = c7629w5.f31987d;
                                                                                                        c7611n2.f31892e = c7629w5;
                                                                                                        c7611n2.f31893f = bArr4;
                                                                                                        c7611n2.f31897s = publicMetadata3;
                                                                                                        c7611n2.f31884H = r1;
                                                                                                        c7611n2.f31887Q = j16;
                                                                                                        c7611n2.f31889X = j17;
                                                                                                        c7611n2.f31896j2 = 13;
                                                                                                        objM11656K2 = c4208e7.m11656K(j17, c7611n2);
                                                                                                        if (objM11656K2 != enumC9174a) {
                                                                                                            c7629w4 = c7629w5;
                                                                                                            bArr3 = bArr4;
                                                                                                            publicMetadata2 = publicMetadata3;
                                                                                                            r5 = r1;
                                                                                                            objM11601G3 = objM11656K2;
                                                                                                            oTTModel2 = (OTTModel) objM11601G3;
                                                                                                            if (oTTModel2 != null) {
                                                                                                                C4208e c4208e8 = c7629w4.f31987d;
                                                                                                                long id5 = oTTModel2.getId();
                                                                                                                c7611n2.f31892e = c7629w4;
                                                                                                                c7611n2.f31893f = bArr3;
                                                                                                                c7611n2.f31897s = publicMetadata2;
                                                                                                                c7611n2.f31884H = r5;
                                                                                                                c7611n2.f31885L = oTTModel2;
                                                                                                                c7611n2.f31887Q = j16;
                                                                                                                c7611n2.f31889X = j17;
                                                                                                                c7611n2.f31896j2 = 14;
                                                                                                                r5 = r5;
                                                                                                                break;
                                                                                                            }
                                                                                                            throw new C8249h("OTT entry not found after issuance", 800300, null, 4);
                                                                                                        }
                                                                                                    } catch (Throwable th2) {
                                                                                                        th = th2;
                                                                                                        r1.mo14315d(null);
                                                                                                        throw th;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            str = "AuthRepositoryImpl";
                                                                                            j18 = j16;
                                                                                            c7629w6 = c7629w4;
                                                                                            bArrM21878a = AbstractC12345cd.m21878a(oTTModel2.getOtt());
                                                                                            bArrM21878a2 = AbstractC12345cd.m21878a(oTTModel2.getOttSalt());
                                                                                            publicMetadata4 = oTTModel2.getPublicMetadata();
                                                                                            C4208e c4208e9 = c7629w6.f31987d;
                                                                                            c7611n2.f31892e = c7629w6;
                                                                                            c7611n2.f31893f = bArr3;
                                                                                            c7611n2.f31897s = publicMetadata2;
                                                                                            c7611n2.f31884H = bArrM21878a;
                                                                                            c7611n2.f31885L = bArrM21878a2;
                                                                                            c7611n2.f31886M = publicMetadata4;
                                                                                            c7611n2.f31887Q = j18;
                                                                                            c7611n2.f31889X = j17;
                                                                                            c7611n2.f31896j2 = 15;
                                                                                            objM11652F = c4208e9.m11652F(j17, c7611n2);
                                                                                            if (objM11652F != enumC9174a) {
                                                                                                byte[] bArr16 = bArr3;
                                                                                                bArr5 = bArrM21878a;
                                                                                                objM11601G3 = objM11652F;
                                                                                                publicMetadata5 = publicMetadata2;
                                                                                                bArr6 = bArr16;
                                                                                                bArr7 = bArrM21878a2;
                                                                                                j19 = j18;
                                                                                                j21 = j17;
                                                                                                c7629w7 = c7629w6;
                                                                                                iIntValue = ((Number) objM11601G3).intValue();
                                                                                                C12069i c12069i2 = AbstractC12075o.f45965a;
                                                                                                if (iIntValue < 3) {
                                                                                                    i14 = 1;
                                                                                                } else {
                                                                                                    i14 = 0;
                                                                                                }
                                                                                                if (i14 == 0) {
                                                                                                    c7611n2.f31892e = c7629w7;
                                                                                                    c7611n2.f31893f = bArr6;
                                                                                                    c7611n2.f31897s = publicMetadata5;
                                                                                                    c7611n2.f31884H = bArr5;
                                                                                                    c7611n2.f31885L = bArr7;
                                                                                                    c7611n2.f31886M = publicMetadata4;
                                                                                                    c7611n2.f31890Y = iIntValue;
                                                                                                    c7611n2.f31891Z = 3;
                                                                                                    c7611n2.f31888V1 = i14;
                                                                                                    c7611n2.f31896j2 = 16;
                                                                                                    objM16147c = c7629w7.m16147c(j21, j19, c7611n2);
                                                                                                    if (objM16147c != enumC9174a) {
                                                                                                        c7629w8 = c7629w7;
                                                                                                        bArr8 = bArr5;
                                                                                                        bArr9 = bArr7;
                                                                                                        i15 = 3;
                                                                                                        i16 = iIntValue;
                                                                                                        objM11601G3 = objM16147c;
                                                                                                        publicMetadata6 = publicMetadata5;
                                                                                                        bArr10 = bArr6;
                                                                                                        publicMetadata7 = publicMetadata4;
                                                                                                        i17 = i14;
                                                                                                        if (((Boolean) objM11601G3).booleanValue()) {
                                                                                                            byte[] bArr17 = bArr8;
                                                                                                            bArr13 = bArr9;
                                                                                                            bArr12 = bArr17;
                                                                                                            i14 = i17;
                                                                                                            publicMetadata8 = publicMetadata7;
                                                                                                            bArr11 = bArr10;
                                                                                                            z11 = true;
                                                                                                        } else {
                                                                                                            i14 = i17;
                                                                                                            iIntValue = i16;
                                                                                                            publicMetadata4 = publicMetadata7;
                                                                                                            c7629w7 = c7629w8;
                                                                                                            publicMetadata5 = publicMetadata6;
                                                                                                            bArr6 = bArr10;
                                                                                                            bArr7 = bArr9;
                                                                                                            bArr5 = bArr8;
                                                                                                        }
                                                                                                        if (i14 == 0 || z11) {
                                                                                                            if (i14 != 0) {
                                                                                                                strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                                                            } else {
                                                                                                                strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                                                            }
                                                                                                            AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                                                            c5518c = c7629w8.f31995l;
                                                                                                            guard = c7629w8.f31996m;
                                                                                                            continuation2 = null;
                                                                                                            c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                                                            AbstractC6405j.m14278f(c5518c, "<this>");
                                                                                                            AbstractC6405j.m14278f(guard, "guard");
                                                                                                            if (guard.compareAndSet(false, true)) {
                                                                                                                AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                                                            }
                                                                                                        }
                                                                                                        AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                                                                                        return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                                                                                    }
                                                                                                } else {
                                                                                                    i15 = 3;
                                                                                                }
                                                                                                c7629w8 = c7629w7;
                                                                                                bArr11 = bArr6;
                                                                                                bArr12 = bArr5;
                                                                                                bArr13 = bArr7;
                                                                                                i16 = iIntValue;
                                                                                                publicMetadata6 = publicMetadata5;
                                                                                                publicMetadata8 = publicMetadata4;
                                                                                                z11 = false;
                                                                                                if (i14 == 0) {
                                                                                                    if (i14 != 0) {
                                                                                                        strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                                                    } else {
                                                                                                        strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                                                    }
                                                                                                    AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                                                    c5518c = c7629w8.f31995l;
                                                                                                    guard = c7629w8.f31996m;
                                                                                                    continuation2 = null;
                                                                                                    c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                                                    AbstractC6405j.m14278f(c5518c, "<this>");
                                                                                                    AbstractC6405j.m14278f(guard, "guard");
                                                                                                    if (guard.compareAndSet(false, true)) {
                                                                                                        AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                                                    }
                                                                                                } else {
                                                                                                    if (i14 != 0) {
                                                                                                        strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                                                    } else {
                                                                                                        strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                                                    }
                                                                                                    AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                                                    c5518c = c7629w8.f31995l;
                                                                                                    guard = c7629w8.f31996m;
                                                                                                    continuation2 = null;
                                                                                                    c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                                                    AbstractC6405j.m14278f(c5518c, "<this>");
                                                                                                    AbstractC6405j.m14278f(guard, "guard");
                                                                                                    if (guard.compareAndSet(false, true)) {
                                                                                                        AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                                                    }
                                                                                                }
                                                                                                AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                                                                                return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } catch (Throwable th3) {
                                                                                    th = th3;
                                                                                    r11.mo14315d(null);
                                                                                    throw th;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    c7629w2 = c7629w3;
                                                                    long j23 = j15;
                                                                    continuation = null;
                                                                    mutex2.mo14315d(null);
                                                                    j14 = j23;
                                                                    C4206c c4206c4 = c7629w2.f31986c;
                                                                    c7611n2.f31892e = c7629w2;
                                                                    c7611n2.f31893f = continuation;
                                                                    c7611n2.f31897s = continuation;
                                                                    c7611n2.f31887Q = j14;
                                                                    c7611n2.f31896j2 = 7;
                                                                    objM11601G2 = c4206c4.m11601G(c7611n2);
                                                                    if (objM11601G2 != enumC9174a) {
                                                                        j16 = j14;
                                                                        lTTModel5 = (LTTModel) objM11601G2;
                                                                        if (lTTModel5 != null) {
                                                                            AbstractC4012c.m11452d("AuthRepositoryImpl", "LTT not found even after successful authentication.", null);
                                                                            throw new C8243b("LTT not found post-authentication", 0, 6);
                                                                        }
                                                                        hex = lTTModel5.getLtt();
                                                                        AbstractC6405j.m14278f(hex, "hex");
                                                                        if (hex.length() % 2 == 0) {
                                                                            throw new IllegalStateException("Must have an even length");
                                                                        }
                                                                        length = hex.length() / 2;
                                                                        bArr = new byte[length];
                                                                        i13 = 0;
                                                                        while (i13 < length) {
                                                                            int i24 = i13 + 1;
                                                                            bArr[i13] = (byte) Integer.parseInt(hex, i13 * 2, i24 * 2, 16);
                                                                            i13 = i24;
                                                                        }
                                                                        publicMetadata = lTTModel5.getPublicMetadata();
                                                                        id2 = lTTModel5.getId();
                                                                        C7414b c7414b3 = c7629w2.f31992i;
                                                                        c7611n2.f31892e = c7629w2;
                                                                        c7611n2.f31893f = bArr;
                                                                        c7611n2.f31897s = publicMetadata;
                                                                        c7611n2.f31884H = c7414b3;
                                                                        c7611n2.f31887Q = j16;
                                                                        c7611n2.f31889X = id2;
                                                                        c7611n2.f31896j2 = 8;
                                                                        objMo14314a = c7414b3.mo14314a(c7611n2);
                                                                        r11 = c7414b3;
                                                                        if (objMo14314a != enumC9174a) {
                                                                            C4208e c4208e10 = c7629w2.f31987d;
                                                                            c7611n2.f31892e = c7629w2;
                                                                            c7611n2.f31893f = bArr;
                                                                            c7611n2.f31897s = publicMetadata;
                                                                            c7611n2.f31884H = r11;
                                                                            c7611n2.f31887Q = j16;
                                                                            c7611n2.f31889X = id2;
                                                                            c7611n2.f31896j2 = 9;
                                                                            objM11656K = c4208e10.m11656K(id2, c7611n2);
                                                                            if (objM11656K != enumC9174a) {
                                                                                c7629w4 = c7629w2;
                                                                                PublicMetadata publicMetadata11 = publicMetadata;
                                                                                r12 = r11;
                                                                                j17 = id2;
                                                                                objM11601G3 = objM11656K;
                                                                                bArr2 = bArr;
                                                                                publicMetadata2 = publicMetadata11;
                                                                                oTTModel = (OTTModel) objM11601G3;
                                                                                if (oTTModel != null) {
                                                                                    c4208e = c7629w4.f31987d;
                                                                                    id3 = oTTModel.getId();
                                                                                    c7611n2.f31892e = c7629w4;
                                                                                    c7611n2.f31893f = bArr2;
                                                                                    c7611n2.f31897s = publicMetadata2;
                                                                                    c7611n2.f31884H = r12;
                                                                                    c7611n2.f31885L = oTTModel;
                                                                                    c7611n2.f31887Q = j16;
                                                                                    c7611n2.f31889X = j17;
                                                                                    c7611n2.f31896j2 = 10;
                                                                                    if (c4208e.m11677x(id3, c7611n2) != enumC9174a) {
                                                                                        bArr3 = bArr2;
                                                                                        oTTModel2 = oTTModel;
                                                                                        r13 = r12;
                                                                                    }
                                                                                } else {
                                                                                    bArr3 = bArr2;
                                                                                    oTTModel2 = null;
                                                                                    r13 = r12;
                                                                                }
                                                                                r13.mo14315d(null);
                                                                                if (oTTModel2 == null) {
                                                                                    AbstractC4012c.m11453e("AuthRepositoryImpl", "OTT entry not found. Reissuing OTTs.");
                                                                                    c7611n2.f31892e = c7629w4;
                                                                                    c7611n2.f31893f = bArr3;
                                                                                    c7611n2.f31897s = publicMetadata2;
                                                                                    c7611n2.f31884H = null;
                                                                                    c7611n2.f31885L = null;
                                                                                    c7611n2.f31887Q = j16;
                                                                                    c7611n2.f31889X = j17;
                                                                                    c7611n2.f31896j2 = 11;
                                                                                    if (c7629w4.m16150f(true, true, c7611n2) != enumC9174a) {
                                                                                        publicMetadata3 = publicMetadata2;
                                                                                        bArr4 = bArr3;
                                                                                        c7629w5 = c7629w4;
                                                                                        mutex3 = c7629w5.f31992i;
                                                                                        c7611n2.f31892e = c7629w5;
                                                                                        c7611n2.f31893f = bArr4;
                                                                                        c7611n2.f31897s = publicMetadata3;
                                                                                        c7611n2.f31884H = mutex3;
                                                                                        c7611n2.f31887Q = j16;
                                                                                        c7611n2.f31889X = j17;
                                                                                        c7611n2.f31896j2 = 12;
                                                                                        if (mutex3.mo14314a(c7611n2) != enumC9174a) {
                                                                                            r1 = mutex3;
                                                                                            C4208e c4208e11 = c7629w5.f31987d;
                                                                                            c7611n2.f31892e = c7629w5;
                                                                                            c7611n2.f31893f = bArr4;
                                                                                            c7611n2.f31897s = publicMetadata3;
                                                                                            c7611n2.f31884H = r1;
                                                                                            c7611n2.f31887Q = j16;
                                                                                            c7611n2.f31889X = j17;
                                                                                            c7611n2.f31896j2 = 13;
                                                                                            objM11656K2 = c4208e11.m11656K(j17, c7611n2);
                                                                                            if (objM11656K2 != enumC9174a) {
                                                                                                c7629w4 = c7629w5;
                                                                                                bArr3 = bArr4;
                                                                                                publicMetadata2 = publicMetadata3;
                                                                                                r5 = r1;
                                                                                                objM11601G3 = objM11656K2;
                                                                                                oTTModel2 = (OTTModel) objM11601G3;
                                                                                                if (oTTModel2 != null) {
                                                                                                    C4208e c4208e12 = c7629w4.f31987d;
                                                                                                    long id6 = oTTModel2.getId();
                                                                                                    c7611n2.f31892e = c7629w4;
                                                                                                    c7611n2.f31893f = bArr3;
                                                                                                    c7611n2.f31897s = publicMetadata2;
                                                                                                    c7611n2.f31884H = r5;
                                                                                                    c7611n2.f31885L = oTTModel2;
                                                                                                    c7611n2.f31887Q = j16;
                                                                                                    c7611n2.f31889X = j17;
                                                                                                    c7611n2.f31896j2 = 14;
                                                                                                    r5 = r5;
                                                                                                    break;
                                                                                                }
                                                                                                throw new C8249h("OTT entry not found after issuance", 800300, null, 4);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    str = "AuthRepositoryImpl";
                                                                                    j18 = j16;
                                                                                    c7629w6 = c7629w4;
                                                                                    bArrM21878a = AbstractC12345cd.m21878a(oTTModel2.getOtt());
                                                                                    bArrM21878a2 = AbstractC12345cd.m21878a(oTTModel2.getOttSalt());
                                                                                    publicMetadata4 = oTTModel2.getPublicMetadata();
                                                                                    C4208e c4208e13 = c7629w6.f31987d;
                                                                                    c7611n2.f31892e = c7629w6;
                                                                                    c7611n2.f31893f = bArr3;
                                                                                    c7611n2.f31897s = publicMetadata2;
                                                                                    c7611n2.f31884H = bArrM21878a;
                                                                                    c7611n2.f31885L = bArrM21878a2;
                                                                                    c7611n2.f31886M = publicMetadata4;
                                                                                    c7611n2.f31887Q = j18;
                                                                                    c7611n2.f31889X = j17;
                                                                                    c7611n2.f31896j2 = 15;
                                                                                    objM11652F = c4208e13.m11652F(j17, c7611n2);
                                                                                    if (objM11652F != enumC9174a) {
                                                                                        byte[] bArr18 = bArr3;
                                                                                        bArr5 = bArrM21878a;
                                                                                        objM11601G3 = objM11652F;
                                                                                        publicMetadata5 = publicMetadata2;
                                                                                        bArr6 = bArr18;
                                                                                        bArr7 = bArrM21878a2;
                                                                                        j19 = j18;
                                                                                        j21 = j17;
                                                                                        c7629w7 = c7629w6;
                                                                                        iIntValue = ((Number) objM11601G3).intValue();
                                                                                        C12069i c12069i3 = AbstractC12075o.f45965a;
                                                                                        if (iIntValue < 3) {
                                                                                            i14 = 1;
                                                                                        } else {
                                                                                            i14 = 0;
                                                                                        }
                                                                                        if (i14 == 0) {
                                                                                            c7611n2.f31892e = c7629w7;
                                                                                            c7611n2.f31893f = bArr6;
                                                                                            c7611n2.f31897s = publicMetadata5;
                                                                                            c7611n2.f31884H = bArr5;
                                                                                            c7611n2.f31885L = bArr7;
                                                                                            c7611n2.f31886M = publicMetadata4;
                                                                                            c7611n2.f31890Y = iIntValue;
                                                                                            c7611n2.f31891Z = 3;
                                                                                            c7611n2.f31888V1 = i14;
                                                                                            c7611n2.f31896j2 = 16;
                                                                                            objM16147c = c7629w7.m16147c(j21, j19, c7611n2);
                                                                                            if (objM16147c != enumC9174a) {
                                                                                                c7629w8 = c7629w7;
                                                                                                bArr8 = bArr5;
                                                                                                bArr9 = bArr7;
                                                                                                i15 = 3;
                                                                                                i16 = iIntValue;
                                                                                                objM11601G3 = objM16147c;
                                                                                                publicMetadata6 = publicMetadata5;
                                                                                                bArr10 = bArr6;
                                                                                                publicMetadata7 = publicMetadata4;
                                                                                                i17 = i14;
                                                                                                if (((Boolean) objM11601G3).booleanValue()) {
                                                                                                    byte[] bArr19 = bArr8;
                                                                                                    bArr13 = bArr9;
                                                                                                    bArr12 = bArr19;
                                                                                                    i14 = i17;
                                                                                                    publicMetadata8 = publicMetadata7;
                                                                                                    bArr11 = bArr10;
                                                                                                    z11 = true;
                                                                                                } else {
                                                                                                    i14 = i17;
                                                                                                    iIntValue = i16;
                                                                                                    publicMetadata4 = publicMetadata7;
                                                                                                    c7629w7 = c7629w8;
                                                                                                    publicMetadata5 = publicMetadata6;
                                                                                                    bArr6 = bArr10;
                                                                                                    bArr7 = bArr9;
                                                                                                    bArr5 = bArr8;
                                                                                                }
                                                                                                if (i14 == 0) {
                                                                                                    if (i14 != 0) {
                                                                                                        strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                                                    } else {
                                                                                                        strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                                                    }
                                                                                                    AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                                                    c5518c = c7629w8.f31995l;
                                                                                                    guard = c7629w8.f31996m;
                                                                                                    continuation2 = null;
                                                                                                    c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                                                    AbstractC6405j.m14278f(c5518c, "<this>");
                                                                                                    AbstractC6405j.m14278f(guard, "guard");
                                                                                                    if (guard.compareAndSet(false, true)) {
                                                                                                        AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                                                    }
                                                                                                } else {
                                                                                                    if (i14 != 0) {
                                                                                                        strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                                                    } else {
                                                                                                        strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                                                    }
                                                                                                    AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                                                    c5518c = c7629w8.f31995l;
                                                                                                    guard = c7629w8.f31996m;
                                                                                                    continuation2 = null;
                                                                                                    c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                                                    AbstractC6405j.m14278f(c5518c, "<this>");
                                                                                                    AbstractC6405j.m14278f(guard, "guard");
                                                                                                    if (guard.compareAndSet(false, true)) {
                                                                                                        AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                                                    }
                                                                                                }
                                                                                                AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                                                                                return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                                                                            }
                                                                                        } else {
                                                                                            i15 = 3;
                                                                                        }
                                                                                        c7629w8 = c7629w7;
                                                                                        bArr11 = bArr6;
                                                                                        bArr12 = bArr5;
                                                                                        bArr13 = bArr7;
                                                                                        i16 = iIntValue;
                                                                                        publicMetadata6 = publicMetadata5;
                                                                                        publicMetadata8 = publicMetadata4;
                                                                                        z11 = false;
                                                                                        if (i14 == 0) {
                                                                                            if (i14 != 0) {
                                                                                                strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                                            } else {
                                                                                                strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                                            }
                                                                                            AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                                            c5518c = c7629w8.f31995l;
                                                                                            guard = c7629w8.f31996m;
                                                                                            continuation2 = null;
                                                                                            c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                                            AbstractC6405j.m14278f(c5518c, "<this>");
                                                                                            AbstractC6405j.m14278f(guard, "guard");
                                                                                            if (guard.compareAndSet(false, true)) {
                                                                                                AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                                            }
                                                                                        } else {
                                                                                            if (i14 != 0) {
                                                                                                strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                                            } else {
                                                                                                strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                                            }
                                                                                            AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                                            c5518c = c7629w8.f31995l;
                                                                                            guard = c7629w8.f31996m;
                                                                                            continuation2 = null;
                                                                                            c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                                            AbstractC6405j.m14278f(c5518c, "<this>");
                                                                                            AbstractC6405j.m14278f(guard, "guard");
                                                                                            if (guard.compareAndSet(false, true)) {
                                                                                                AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                                            }
                                                                                        }
                                                                                        AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                                                                        return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            r14 = mutex2;
                                                            r14.mo14315d(null);
                                                            throw th;
                                                        }
                                                    }
                                                }
                                            }
                                            z9 = true;
                                            if (lTTModel3 == null) {
                                            }
                                            mutex = c7629w2.f31994k;
                                            c7611n2.f31892e = c7629w2;
                                            c7611n2.f31893f = mutex;
                                            c7611n2.f31897s = null;
                                            c7611n2.f31887Q = j14;
                                            c7611n2.f31896j2 = 4;
                                            if (mutex.mo14314a(c7611n2) != enumC9174a) {
                                                j15 = j14;
                                                mutex2 = mutex;
                                                C4206c c4206c5 = c7629w2.f31986c;
                                                c7611n2.f31892e = c7629w2;
                                                c7611n2.f31893f = mutex2;
                                                c7611n2.f31887Q = j15;
                                                c7611n2.f31896j2 = 5;
                                                objM11601G = c4206c5.m11601G(c7611n2);
                                                if (objM11601G != enumC9174a) {
                                                    C7629w c7629w11 = c7629w2;
                                                    obj = objM11601G;
                                                    c7629w3 = c7629w11;
                                                    lTTModel4 = (LTTModel) obj;
                                                    if (lTTModel4 != null) {
                                                        ttlInSeconds2 = lTTModel4.getTtlInSeconds();
                                                    } else {
                                                        ttlInSeconds2 = null;
                                                    }
                                                    if (lTTModel4 != null) {
                                                    }
                                                    AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT not found or expired. Replacing LTT/FPT/OTT chain.");
                                                    c7611n2.f31892e = c7629w3;
                                                    c7611n2.f31893f = mutex2;
                                                    c7611n2.f31887Q = j15;
                                                    c7611n2.f31896j2 = 6;
                                                    c7629w3.getClass();
                                                    AbstractC4012c.m11453e("AuthRepositoryImpl", "Authenticating LTT clearExisting: true");
                                                    objM16149e = c7629w3.m16149e(true, c7611n2);
                                                    if (objM16149e == enumC9174a) {
                                                        if (!((Boolean) objM16149e).booleanValue()) {
                                                            throw new C8245d("LTT authentication failed.", 800101, 0);
                                                        }
                                                        AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT authentication successful. Proceeding to OTT issuance.");
                                                        c7629w2 = c7629w3;
                                                        long j24 = j15;
                                                        continuation = null;
                                                        mutex2.mo14315d(null);
                                                        j14 = j24;
                                                        C4206c c4206c6 = c7629w2.f31986c;
                                                        c7611n2.f31892e = c7629w2;
                                                        c7611n2.f31893f = continuation;
                                                        c7611n2.f31897s = continuation;
                                                        c7611n2.f31887Q = j14;
                                                        c7611n2.f31896j2 = 7;
                                                        objM11601G2 = c4206c6.m11601G(c7611n2);
                                                        if (objM11601G2 != enumC9174a) {
                                                            j16 = j14;
                                                            lTTModel5 = (LTTModel) objM11601G2;
                                                            if (lTTModel5 != null) {
                                                                AbstractC4012c.m11452d("AuthRepositoryImpl", "LTT not found even after successful authentication.", null);
                                                                throw new C8243b("LTT not found post-authentication", 0, 6);
                                                            }
                                                            hex = lTTModel5.getLtt();
                                                            AbstractC6405j.m14278f(hex, "hex");
                                                            if (hex.length() % 2 == 0) {
                                                                throw new IllegalStateException("Must have an even length");
                                                            }
                                                            length = hex.length() / 2;
                                                            bArr = new byte[length];
                                                            i13 = 0;
                                                            while (i13 < length) {
                                                                int i25 = i13 + 1;
                                                                bArr[i13] = (byte) Integer.parseInt(hex, i13 * 2, i25 * 2, 16);
                                                                i13 = i25;
                                                            }
                                                            publicMetadata = lTTModel5.getPublicMetadata();
                                                            id2 = lTTModel5.getId();
                                                            C7414b c7414b4 = c7629w2.f31992i;
                                                            c7611n2.f31892e = c7629w2;
                                                            c7611n2.f31893f = bArr;
                                                            c7611n2.f31897s = publicMetadata;
                                                            c7611n2.f31884H = c7414b4;
                                                            c7611n2.f31887Q = j16;
                                                            c7611n2.f31889X = id2;
                                                            c7611n2.f31896j2 = 8;
                                                            objMo14314a = c7414b4.mo14314a(c7611n2);
                                                            r11 = c7414b4;
                                                            if (objMo14314a != enumC9174a) {
                                                                C4208e c4208e14 = c7629w2.f31987d;
                                                                c7611n2.f31892e = c7629w2;
                                                                c7611n2.f31893f = bArr;
                                                                c7611n2.f31897s = publicMetadata;
                                                                c7611n2.f31884H = r11;
                                                                c7611n2.f31887Q = j16;
                                                                c7611n2.f31889X = id2;
                                                                c7611n2.f31896j2 = 9;
                                                                objM11656K = c4208e14.m11656K(id2, c7611n2);
                                                                if (objM11656K != enumC9174a) {
                                                                    c7629w4 = c7629w2;
                                                                    PublicMetadata publicMetadata12 = publicMetadata;
                                                                    r12 = r11;
                                                                    j17 = id2;
                                                                    objM11601G3 = objM11656K;
                                                                    bArr2 = bArr;
                                                                    publicMetadata2 = publicMetadata12;
                                                                    oTTModel = (OTTModel) objM11601G3;
                                                                    if (oTTModel != null) {
                                                                        c4208e = c7629w4.f31987d;
                                                                        id3 = oTTModel.getId();
                                                                        c7611n2.f31892e = c7629w4;
                                                                        c7611n2.f31893f = bArr2;
                                                                        c7611n2.f31897s = publicMetadata2;
                                                                        c7611n2.f31884H = r12;
                                                                        c7611n2.f31885L = oTTModel;
                                                                        c7611n2.f31887Q = j16;
                                                                        c7611n2.f31889X = j17;
                                                                        c7611n2.f31896j2 = 10;
                                                                        if (c4208e.m11677x(id3, c7611n2) != enumC9174a) {
                                                                            bArr3 = bArr2;
                                                                            oTTModel2 = oTTModel;
                                                                            r13 = r12;
                                                                        }
                                                                    } else {
                                                                        bArr3 = bArr2;
                                                                        oTTModel2 = null;
                                                                        r13 = r12;
                                                                    }
                                                                    r13.mo14315d(null);
                                                                    if (oTTModel2 == null) {
                                                                        AbstractC4012c.m11453e("AuthRepositoryImpl", "OTT entry not found. Reissuing OTTs.");
                                                                        c7611n2.f31892e = c7629w4;
                                                                        c7611n2.f31893f = bArr3;
                                                                        c7611n2.f31897s = publicMetadata2;
                                                                        c7611n2.f31884H = null;
                                                                        c7611n2.f31885L = null;
                                                                        c7611n2.f31887Q = j16;
                                                                        c7611n2.f31889X = j17;
                                                                        c7611n2.f31896j2 = 11;
                                                                        if (c7629w4.m16150f(true, true, c7611n2) != enumC9174a) {
                                                                            publicMetadata3 = publicMetadata2;
                                                                            bArr4 = bArr3;
                                                                            c7629w5 = c7629w4;
                                                                            mutex3 = c7629w5.f31992i;
                                                                            c7611n2.f31892e = c7629w5;
                                                                            c7611n2.f31893f = bArr4;
                                                                            c7611n2.f31897s = publicMetadata3;
                                                                            c7611n2.f31884H = mutex3;
                                                                            c7611n2.f31887Q = j16;
                                                                            c7611n2.f31889X = j17;
                                                                            c7611n2.f31896j2 = 12;
                                                                            if (mutex3.mo14314a(c7611n2) != enumC9174a) {
                                                                                r1 = mutex3;
                                                                                C4208e c4208e15 = c7629w5.f31987d;
                                                                                c7611n2.f31892e = c7629w5;
                                                                                c7611n2.f31893f = bArr4;
                                                                                c7611n2.f31897s = publicMetadata3;
                                                                                c7611n2.f31884H = r1;
                                                                                c7611n2.f31887Q = j16;
                                                                                c7611n2.f31889X = j17;
                                                                                c7611n2.f31896j2 = 13;
                                                                                objM11656K2 = c4208e15.m11656K(j17, c7611n2);
                                                                                if (objM11656K2 != enumC9174a) {
                                                                                    c7629w4 = c7629w5;
                                                                                    bArr3 = bArr4;
                                                                                    publicMetadata2 = publicMetadata3;
                                                                                    r5 = r1;
                                                                                    objM11601G3 = objM11656K2;
                                                                                    oTTModel2 = (OTTModel) objM11601G3;
                                                                                    if (oTTModel2 != null) {
                                                                                        C4208e c4208e16 = c7629w4.f31987d;
                                                                                        long id7 = oTTModel2.getId();
                                                                                        c7611n2.f31892e = c7629w4;
                                                                                        c7611n2.f31893f = bArr3;
                                                                                        c7611n2.f31897s = publicMetadata2;
                                                                                        c7611n2.f31884H = r5;
                                                                                        c7611n2.f31885L = oTTModel2;
                                                                                        c7611n2.f31887Q = j16;
                                                                                        c7611n2.f31889X = j17;
                                                                                        c7611n2.f31896j2 = 14;
                                                                                        r5 = r5;
                                                                                        break;
                                                                                    }
                                                                                    throw new C8249h("OTT entry not found after issuance", 800300, null, 4);
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        str = "AuthRepositoryImpl";
                                                                        j18 = j16;
                                                                        c7629w6 = c7629w4;
                                                                        bArrM21878a = AbstractC12345cd.m21878a(oTTModel2.getOtt());
                                                                        bArrM21878a2 = AbstractC12345cd.m21878a(oTTModel2.getOttSalt());
                                                                        publicMetadata4 = oTTModel2.getPublicMetadata();
                                                                        C4208e c4208e17 = c7629w6.f31987d;
                                                                        c7611n2.f31892e = c7629w6;
                                                                        c7611n2.f31893f = bArr3;
                                                                        c7611n2.f31897s = publicMetadata2;
                                                                        c7611n2.f31884H = bArrM21878a;
                                                                        c7611n2.f31885L = bArrM21878a2;
                                                                        c7611n2.f31886M = publicMetadata4;
                                                                        c7611n2.f31887Q = j18;
                                                                        c7611n2.f31889X = j17;
                                                                        c7611n2.f31896j2 = 15;
                                                                        objM11652F = c4208e17.m11652F(j17, c7611n2);
                                                                        if (objM11652F != enumC9174a) {
                                                                            byte[] bArr110 = bArr3;
                                                                            bArr5 = bArrM21878a;
                                                                            objM11601G3 = objM11652F;
                                                                            publicMetadata5 = publicMetadata2;
                                                                            bArr6 = bArr110;
                                                                            bArr7 = bArrM21878a2;
                                                                            j19 = j18;
                                                                            j21 = j17;
                                                                            c7629w7 = c7629w6;
                                                                            iIntValue = ((Number) objM11601G3).intValue();
                                                                            C12069i c12069i4 = AbstractC12075o.f45965a;
                                                                            if (iIntValue < 3) {
                                                                                i14 = 1;
                                                                            } else {
                                                                                i14 = 0;
                                                                            }
                                                                            if (i14 == 0) {
                                                                                c7611n2.f31892e = c7629w7;
                                                                                c7611n2.f31893f = bArr6;
                                                                                c7611n2.f31897s = publicMetadata5;
                                                                                c7611n2.f31884H = bArr5;
                                                                                c7611n2.f31885L = bArr7;
                                                                                c7611n2.f31886M = publicMetadata4;
                                                                                c7611n2.f31890Y = iIntValue;
                                                                                c7611n2.f31891Z = 3;
                                                                                c7611n2.f31888V1 = i14;
                                                                                c7611n2.f31896j2 = 16;
                                                                                objM16147c = c7629w7.m16147c(j21, j19, c7611n2);
                                                                                if (objM16147c != enumC9174a) {
                                                                                    c7629w8 = c7629w7;
                                                                                    bArr8 = bArr5;
                                                                                    bArr9 = bArr7;
                                                                                    i15 = 3;
                                                                                    i16 = iIntValue;
                                                                                    objM11601G3 = objM16147c;
                                                                                    publicMetadata6 = publicMetadata5;
                                                                                    bArr10 = bArr6;
                                                                                    publicMetadata7 = publicMetadata4;
                                                                                    i17 = i14;
                                                                                    if (((Boolean) objM11601G3).booleanValue()) {
                                                                                        byte[] bArr111 = bArr8;
                                                                                        bArr13 = bArr9;
                                                                                        bArr12 = bArr111;
                                                                                        i14 = i17;
                                                                                        publicMetadata8 = publicMetadata7;
                                                                                        bArr11 = bArr10;
                                                                                        z11 = true;
                                                                                    } else {
                                                                                        i14 = i17;
                                                                                        iIntValue = i16;
                                                                                        publicMetadata4 = publicMetadata7;
                                                                                        c7629w7 = c7629w8;
                                                                                        publicMetadata5 = publicMetadata6;
                                                                                        bArr6 = bArr10;
                                                                                        bArr7 = bArr9;
                                                                                        bArr5 = bArr8;
                                                                                    }
                                                                                    if (i14 == 0) {
                                                                                        if (i14 != 0) {
                                                                                            strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                                        } else {
                                                                                            strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                                        }
                                                                                        AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                                        c5518c = c7629w8.f31995l;
                                                                                        guard = c7629w8.f31996m;
                                                                                        continuation2 = null;
                                                                                        c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                                        AbstractC6405j.m14278f(c5518c, "<this>");
                                                                                        AbstractC6405j.m14278f(guard, "guard");
                                                                                        if (guard.compareAndSet(false, true)) {
                                                                                            AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                                        }
                                                                                    } else {
                                                                                        if (i14 != 0) {
                                                                                            strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                                        } else {
                                                                                            strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                                        }
                                                                                        AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                                        c5518c = c7629w8.f31995l;
                                                                                        guard = c7629w8.f31996m;
                                                                                        continuation2 = null;
                                                                                        c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                                        AbstractC6405j.m14278f(c5518c, "<this>");
                                                                                        AbstractC6405j.m14278f(guard, "guard");
                                                                                        if (guard.compareAndSet(false, true)) {
                                                                                            AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                                        }
                                                                                    }
                                                                                    AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                                                                    return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                                                                }
                                                                            } else {
                                                                                i15 = 3;
                                                                            }
                                                                            c7629w8 = c7629w7;
                                                                            bArr11 = bArr6;
                                                                            bArr12 = bArr5;
                                                                            bArr13 = bArr7;
                                                                            i16 = iIntValue;
                                                                            publicMetadata6 = publicMetadata5;
                                                                            publicMetadata8 = publicMetadata4;
                                                                            z11 = false;
                                                                            if (i14 == 0) {
                                                                                if (i14 != 0) {
                                                                                    strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                                } else {
                                                                                    strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                                }
                                                                                AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                                c5518c = c7629w8.f31995l;
                                                                                guard = c7629w8.f31996m;
                                                                                continuation2 = null;
                                                                                c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                                AbstractC6405j.m14278f(c5518c, "<this>");
                                                                                AbstractC6405j.m14278f(guard, "guard");
                                                                                if (guard.compareAndSet(false, true)) {
                                                                                    AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                                }
                                                                            } else {
                                                                                if (i14 != 0) {
                                                                                    strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                                } else {
                                                                                    strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                                }
                                                                                AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                                c5518c = c7629w8.f31995l;
                                                                                guard = c7629w8.f31996m;
                                                                                continuation2 = null;
                                                                                c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                                AbstractC6405j.m14278f(c5518c, "<this>");
                                                                                AbstractC6405j.m14278f(guard, "guard");
                                                                                if (guard.compareAndSet(false, true)) {
                                                                                    AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                                }
                                                                            }
                                                                            AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                                                            return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        z9 = false;
                                        if (lTTModel3 == null) {
                                        }
                                        mutex = c7629w2.f31994k;
                                        c7611n2.f31892e = c7629w2;
                                        c7611n2.f31893f = mutex;
                                        c7611n2.f31897s = null;
                                        c7611n2.f31887Q = j14;
                                        c7611n2.f31896j2 = 4;
                                        if (mutex.mo14314a(c7611n2) != enumC9174a) {
                                            j15 = j14;
                                            mutex2 = mutex;
                                            C4206c c4206c7 = c7629w2.f31986c;
                                            c7611n2.f31892e = c7629w2;
                                            c7611n2.f31893f = mutex2;
                                            c7611n2.f31887Q = j15;
                                            c7611n2.f31896j2 = 5;
                                            objM11601G = c4206c7.m11601G(c7611n2);
                                            if (objM11601G != enumC9174a) {
                                                C7629w c7629w12 = c7629w2;
                                                obj = objM11601G;
                                                c7629w3 = c7629w12;
                                                lTTModel4 = (LTTModel) obj;
                                                if (lTTModel4 != null) {
                                                    ttlInSeconds2 = lTTModel4.getTtlInSeconds();
                                                } else {
                                                    ttlInSeconds2 = null;
                                                }
                                                if (lTTModel4 != null) {
                                                }
                                                AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT not found or expired. Replacing LTT/FPT/OTT chain.");
                                                c7611n2.f31892e = c7629w3;
                                                c7611n2.f31893f = mutex2;
                                                c7611n2.f31887Q = j15;
                                                c7611n2.f31896j2 = 6;
                                                c7629w3.getClass();
                                                AbstractC4012c.m11453e("AuthRepositoryImpl", "Authenticating LTT clearExisting: true");
                                                objM16149e = c7629w3.m16149e(true, c7611n2);
                                                if (objM16149e == enumC9174a) {
                                                    if (!((Boolean) objM16149e).booleanValue()) {
                                                        throw new C8245d("LTT authentication failed.", 800101, 0);
                                                    }
                                                    AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT authentication successful. Proceeding to OTT issuance.");
                                                    c7629w2 = c7629w3;
                                                    long j25 = j15;
                                                    continuation = null;
                                                    mutex2.mo14315d(null);
                                                    j14 = j25;
                                                    C4206c c4206c8 = c7629w2.f31986c;
                                                    c7611n2.f31892e = c7629w2;
                                                    c7611n2.f31893f = continuation;
                                                    c7611n2.f31897s = continuation;
                                                    c7611n2.f31887Q = j14;
                                                    c7611n2.f31896j2 = 7;
                                                    objM11601G2 = c4206c8.m11601G(c7611n2);
                                                    if (objM11601G2 != enumC9174a) {
                                                        j16 = j14;
                                                        lTTModel5 = (LTTModel) objM11601G2;
                                                        if (lTTModel5 != null) {
                                                            AbstractC4012c.m11452d("AuthRepositoryImpl", "LTT not found even after successful authentication.", null);
                                                            throw new C8243b("LTT not found post-authentication", 0, 6);
                                                        }
                                                        hex = lTTModel5.getLtt();
                                                        AbstractC6405j.m14278f(hex, "hex");
                                                        if (hex.length() % 2 == 0) {
                                                            throw new IllegalStateException("Must have an even length");
                                                        }
                                                        length = hex.length() / 2;
                                                        bArr = new byte[length];
                                                        i13 = 0;
                                                        while (i13 < length) {
                                                            int i26 = i13 + 1;
                                                            bArr[i13] = (byte) Integer.parseInt(hex, i13 * 2, i26 * 2, 16);
                                                            i13 = i26;
                                                        }
                                                        publicMetadata = lTTModel5.getPublicMetadata();
                                                        id2 = lTTModel5.getId();
                                                        C7414b c7414b5 = c7629w2.f31992i;
                                                        c7611n2.f31892e = c7629w2;
                                                        c7611n2.f31893f = bArr;
                                                        c7611n2.f31897s = publicMetadata;
                                                        c7611n2.f31884H = c7414b5;
                                                        c7611n2.f31887Q = j16;
                                                        c7611n2.f31889X = id2;
                                                        c7611n2.f31896j2 = 8;
                                                        objMo14314a = c7414b5.mo14314a(c7611n2);
                                                        r11 = c7414b5;
                                                        if (objMo14314a != enumC9174a) {
                                                            C4208e c4208e18 = c7629w2.f31987d;
                                                            c7611n2.f31892e = c7629w2;
                                                            c7611n2.f31893f = bArr;
                                                            c7611n2.f31897s = publicMetadata;
                                                            c7611n2.f31884H = r11;
                                                            c7611n2.f31887Q = j16;
                                                            c7611n2.f31889X = id2;
                                                            c7611n2.f31896j2 = 9;
                                                            objM11656K = c4208e18.m11656K(id2, c7611n2);
                                                            if (objM11656K != enumC9174a) {
                                                                c7629w4 = c7629w2;
                                                                PublicMetadata publicMetadata13 = publicMetadata;
                                                                r12 = r11;
                                                                j17 = id2;
                                                                objM11601G3 = objM11656K;
                                                                bArr2 = bArr;
                                                                publicMetadata2 = publicMetadata13;
                                                                oTTModel = (OTTModel) objM11601G3;
                                                                if (oTTModel != null) {
                                                                    c4208e = c7629w4.f31987d;
                                                                    id3 = oTTModel.getId();
                                                                    c7611n2.f31892e = c7629w4;
                                                                    c7611n2.f31893f = bArr2;
                                                                    c7611n2.f31897s = publicMetadata2;
                                                                    c7611n2.f31884H = r12;
                                                                    c7611n2.f31885L = oTTModel;
                                                                    c7611n2.f31887Q = j16;
                                                                    c7611n2.f31889X = j17;
                                                                    c7611n2.f31896j2 = 10;
                                                                    if (c4208e.m11677x(id3, c7611n2) != enumC9174a) {
                                                                        bArr3 = bArr2;
                                                                        oTTModel2 = oTTModel;
                                                                        r13 = r12;
                                                                    }
                                                                } else {
                                                                    bArr3 = bArr2;
                                                                    oTTModel2 = null;
                                                                    r13 = r12;
                                                                }
                                                                r13.mo14315d(null);
                                                                if (oTTModel2 == null) {
                                                                    AbstractC4012c.m11453e("AuthRepositoryImpl", "OTT entry not found. Reissuing OTTs.");
                                                                    c7611n2.f31892e = c7629w4;
                                                                    c7611n2.f31893f = bArr3;
                                                                    c7611n2.f31897s = publicMetadata2;
                                                                    c7611n2.f31884H = null;
                                                                    c7611n2.f31885L = null;
                                                                    c7611n2.f31887Q = j16;
                                                                    c7611n2.f31889X = j17;
                                                                    c7611n2.f31896j2 = 11;
                                                                    if (c7629w4.m16150f(true, true, c7611n2) != enumC9174a) {
                                                                        publicMetadata3 = publicMetadata2;
                                                                        bArr4 = bArr3;
                                                                        c7629w5 = c7629w4;
                                                                        mutex3 = c7629w5.f31992i;
                                                                        c7611n2.f31892e = c7629w5;
                                                                        c7611n2.f31893f = bArr4;
                                                                        c7611n2.f31897s = publicMetadata3;
                                                                        c7611n2.f31884H = mutex3;
                                                                        c7611n2.f31887Q = j16;
                                                                        c7611n2.f31889X = j17;
                                                                        c7611n2.f31896j2 = 12;
                                                                        if (mutex3.mo14314a(c7611n2) != enumC9174a) {
                                                                            r1 = mutex3;
                                                                            C4208e c4208e19 = c7629w5.f31987d;
                                                                            c7611n2.f31892e = c7629w5;
                                                                            c7611n2.f31893f = bArr4;
                                                                            c7611n2.f31897s = publicMetadata3;
                                                                            c7611n2.f31884H = r1;
                                                                            c7611n2.f31887Q = j16;
                                                                            c7611n2.f31889X = j17;
                                                                            c7611n2.f31896j2 = 13;
                                                                            objM11656K2 = c4208e19.m11656K(j17, c7611n2);
                                                                            if (objM11656K2 != enumC9174a) {
                                                                                c7629w4 = c7629w5;
                                                                                bArr3 = bArr4;
                                                                                publicMetadata2 = publicMetadata3;
                                                                                r5 = r1;
                                                                                objM11601G3 = objM11656K2;
                                                                                oTTModel2 = (OTTModel) objM11601G3;
                                                                                if (oTTModel2 != null) {
                                                                                    C4208e c4208e110 = c7629w4.f31987d;
                                                                                    long id8 = oTTModel2.getId();
                                                                                    c7611n2.f31892e = c7629w4;
                                                                                    c7611n2.f31893f = bArr3;
                                                                                    c7611n2.f31897s = publicMetadata2;
                                                                                    c7611n2.f31884H = r5;
                                                                                    c7611n2.f31885L = oTTModel2;
                                                                                    c7611n2.f31887Q = j16;
                                                                                    c7611n2.f31889X = j17;
                                                                                    c7611n2.f31896j2 = 14;
                                                                                    r5 = r5;
                                                                                    break;
                                                                                }
                                                                                throw new C8249h("OTT entry not found after issuance", 800300, null, 4);
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    str = "AuthRepositoryImpl";
                                                                    j18 = j16;
                                                                    c7629w6 = c7629w4;
                                                                    bArrM21878a = AbstractC12345cd.m21878a(oTTModel2.getOtt());
                                                                    bArrM21878a2 = AbstractC12345cd.m21878a(oTTModel2.getOttSalt());
                                                                    publicMetadata4 = oTTModel2.getPublicMetadata();
                                                                    C4208e c4208e111 = c7629w6.f31987d;
                                                                    c7611n2.f31892e = c7629w6;
                                                                    c7611n2.f31893f = bArr3;
                                                                    c7611n2.f31897s = publicMetadata2;
                                                                    c7611n2.f31884H = bArrM21878a;
                                                                    c7611n2.f31885L = bArrM21878a2;
                                                                    c7611n2.f31886M = publicMetadata4;
                                                                    c7611n2.f31887Q = j18;
                                                                    c7611n2.f31889X = j17;
                                                                    c7611n2.f31896j2 = 15;
                                                                    objM11652F = c4208e111.m11652F(j17, c7611n2);
                                                                    if (objM11652F != enumC9174a) {
                                                                        byte[] bArr112 = bArr3;
                                                                        bArr5 = bArrM21878a;
                                                                        objM11601G3 = objM11652F;
                                                                        publicMetadata5 = publicMetadata2;
                                                                        bArr6 = bArr112;
                                                                        bArr7 = bArrM21878a2;
                                                                        j19 = j18;
                                                                        j21 = j17;
                                                                        c7629w7 = c7629w6;
                                                                        iIntValue = ((Number) objM11601G3).intValue();
                                                                        C12069i c12069i5 = AbstractC12075o.f45965a;
                                                                        if (iIntValue < 3) {
                                                                            i14 = 1;
                                                                        } else {
                                                                            i14 = 0;
                                                                        }
                                                                        if (i14 == 0) {
                                                                            c7611n2.f31892e = c7629w7;
                                                                            c7611n2.f31893f = bArr6;
                                                                            c7611n2.f31897s = publicMetadata5;
                                                                            c7611n2.f31884H = bArr5;
                                                                            c7611n2.f31885L = bArr7;
                                                                            c7611n2.f31886M = publicMetadata4;
                                                                            c7611n2.f31890Y = iIntValue;
                                                                            c7611n2.f31891Z = 3;
                                                                            c7611n2.f31888V1 = i14;
                                                                            c7611n2.f31896j2 = 16;
                                                                            objM16147c = c7629w7.m16147c(j21, j19, c7611n2);
                                                                            if (objM16147c != enumC9174a) {
                                                                                c7629w8 = c7629w7;
                                                                                bArr8 = bArr5;
                                                                                bArr9 = bArr7;
                                                                                i15 = 3;
                                                                                i16 = iIntValue;
                                                                                objM11601G3 = objM16147c;
                                                                                publicMetadata6 = publicMetadata5;
                                                                                bArr10 = bArr6;
                                                                                publicMetadata7 = publicMetadata4;
                                                                                i17 = i14;
                                                                                if (((Boolean) objM11601G3).booleanValue()) {
                                                                                    byte[] bArr113 = bArr8;
                                                                                    bArr13 = bArr9;
                                                                                    bArr12 = bArr113;
                                                                                    i14 = i17;
                                                                                    publicMetadata8 = publicMetadata7;
                                                                                    bArr11 = bArr10;
                                                                                    z11 = true;
                                                                                } else {
                                                                                    i14 = i17;
                                                                                    iIntValue = i16;
                                                                                    publicMetadata4 = publicMetadata7;
                                                                                    c7629w7 = c7629w8;
                                                                                    publicMetadata5 = publicMetadata6;
                                                                                    bArr6 = bArr10;
                                                                                    bArr7 = bArr9;
                                                                                    bArr5 = bArr8;
                                                                                }
                                                                                if (i14 == 0) {
                                                                                    if (i14 != 0) {
                                                                                        strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                                    } else {
                                                                                        strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                                    }
                                                                                    AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                                    c5518c = c7629w8.f31995l;
                                                                                    guard = c7629w8.f31996m;
                                                                                    continuation2 = null;
                                                                                    c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                                    AbstractC6405j.m14278f(c5518c, "<this>");
                                                                                    AbstractC6405j.m14278f(guard, "guard");
                                                                                    if (guard.compareAndSet(false, true)) {
                                                                                        AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                                    }
                                                                                } else {
                                                                                    if (i14 != 0) {
                                                                                        strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                                    } else {
                                                                                        strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                                    }
                                                                                    AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                                    c5518c = c7629w8.f31995l;
                                                                                    guard = c7629w8.f31996m;
                                                                                    continuation2 = null;
                                                                                    c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                                    AbstractC6405j.m14278f(c5518c, "<this>");
                                                                                    AbstractC6405j.m14278f(guard, "guard");
                                                                                    if (guard.compareAndSet(false, true)) {
                                                                                        AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                                    }
                                                                                }
                                                                                AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                                                                return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                                                            }
                                                                        } else {
                                                                            i15 = 3;
                                                                        }
                                                                        c7629w8 = c7629w7;
                                                                        bArr11 = bArr6;
                                                                        bArr12 = bArr5;
                                                                        bArr13 = bArr7;
                                                                        i16 = iIntValue;
                                                                        publicMetadata6 = publicMetadata5;
                                                                        publicMetadata8 = publicMetadata4;
                                                                        z11 = false;
                                                                        if (i14 == 0) {
                                                                            if (i14 != 0) {
                                                                                strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                            } else {
                                                                                strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                            }
                                                                            AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                            c5518c = c7629w8.f31995l;
                                                                            guard = c7629w8.f31996m;
                                                                            continuation2 = null;
                                                                            c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                            AbstractC6405j.m14278f(c5518c, "<this>");
                                                                            AbstractC6405j.m14278f(guard, "guard");
                                                                            if (guard.compareAndSet(false, true)) {
                                                                                AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                            }
                                                                        } else {
                                                                            if (i14 != 0) {
                                                                                strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                            } else {
                                                                                strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                            }
                                                                            AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                            c5518c = c7629w8.f31995l;
                                                                            guard = c7629w8.f31996m;
                                                                            continuation2 = null;
                                                                            c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                            AbstractC6405j.m14278f(c5518c, "<this>");
                                                                            AbstractC6405j.m14278f(guard, "guard");
                                                                            if (guard.compareAndSet(false, true)) {
                                                                                AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                            }
                                                                        }
                                                                        AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                                                        return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            return enumC9174a;
                        case 1:
                            c7629w9 = c7611n2.f31892e;
                            AbstractC11267qe.m20542b(objM11601G3);
                            lTTModel = (LTTModel) objM11601G3;
                            epochSecond = Instant.now().getEpochSecond();
                            if (lTTModel != null) {
                                ttlInSeconds = lTTModel.getTtlInSeconds();
                            } else {
                                ttlInSeconds = null;
                            }
                            if (ttlInSeconds != null) {
                                i11 = 0;
                            } else {
                                i11 = 0;
                            }
                            C3397t0 c3397t2 = c7629w9.f31989f;
                            c7611n2.f31892e = c7629w9;
                            c7611n2.f31893f = lTTModel;
                            c7611n2.f31897s = ttlInSeconds;
                            c7611n2.f31887Q = epochSecond;
                            c7611n2.f31890Y = i11;
                            c7611n2.f31896j2 = 2;
                            objM10192b = c3397t2.m10192b(ProactiveRenewalPolicy.TOKEN_FPT, c7611n2);
                            if (objM10192b != enumC9174a) {
                                c7629w = c7629w9;
                                i12 = i11;
                                lTTModel2 = lTTModel;
                                objM11601G3 = objM10192b;
                                tokenValidationPolicyModel = (TokenValidationPolicyModel) objM11601G3;
                                if (tokenValidationPolicyModel != null) {
                                    validitySeconds = tokenValidationPolicyModel.getValiditySeconds();
                                } else {
                                    validitySeconds = 0;
                                }
                                C3397t0 c3397t3 = c7629w.f31989f;
                                c7611n2.f31892e = c7629w;
                                c7611n2.f31893f = lTTModel2;
                                c7611n2.f31897s = ttlInSeconds;
                                c7611n2.f31887Q = epochSecond;
                                c7611n2.f31890Y = i12;
                                c7611n2.f31889X = validitySeconds;
                                c7611n2.f31896j2 = 3;
                                objM11601G3 = c3397t3.m10192b(ProactiveRenewalPolicy.TOKEN_LTT, c7611n2);
                                if (objM11601G3 != enumC9174a) {
                                    j11 = epochSecond;
                                    j12 = validitySeconds;
                                    lTTModel3 = lTTModel2;
                                    l11 = ttlInSeconds;
                                    c7629w2 = c7629w;
                                    tokenValidationPolicyModel2 = (TokenValidationPolicyModel) objM11601G3;
                                    ProactiveRenewalPolicy proactiveRenewalPolicy2 = ProactiveRenewalPolicy.INSTANCE;
                                    if (tokenValidationPolicyModel2 != null) {
                                        validitySeconds2 = tokenValidationPolicyModel2.getValiditySeconds();
                                    } else {
                                        validitySeconds2 = 0;
                                    }
                                    if (tokenValidationPolicyModel2 != null) {
                                        RenewalWindow.INSTANCE.getClass();
                                        renewalWindow = RenewalWindow.DISABLED;
                                    } else {
                                        RenewalWindow.INSTANCE.getClass();
                                        renewalWindow = RenewalWindow.DISABLED;
                                    }
                                    jitterSeed = c7629w2.m16151g();
                                    proactiveRenewalPolicy2.getClass();
                                    AbstractC6405j.m14278f(renewalWindow, "renewalWindow");
                                    AbstractC6405j.m14278f(jitterSeed, "jitterSeed");
                                    if (l11 != null) {
                                        j13 = j12;
                                        j14 = j11;
                                    } else {
                                        if (l11.longValue() - j11 > 0) {
                                            j13 = j12;
                                            j14 = j11;
                                        } else {
                                            j13 = j12;
                                            j14 = j11;
                                            if (j14 >= ProactiveRenewalPolicy.m10262a(l11.longValue(), j12, j11, validitySeconds2, renewalWindow, jitterSeed, ProactiveRenewalPolicy.TOKEN_LTT)) {
                                            }
                                            if (lTTModel3 == null) {
                                            }
                                            mutex = c7629w2.f31994k;
                                            c7611n2.f31892e = c7629w2;
                                            c7611n2.f31893f = mutex;
                                            c7611n2.f31897s = null;
                                            c7611n2.f31887Q = j14;
                                            c7611n2.f31896j2 = 4;
                                            if (mutex.mo14314a(c7611n2) != enumC9174a) {
                                                j15 = j14;
                                                mutex2 = mutex;
                                                C4206c c4206c9 = c7629w2.f31986c;
                                                c7611n2.f31892e = c7629w2;
                                                c7611n2.f31893f = mutex2;
                                                c7611n2.f31887Q = j15;
                                                c7611n2.f31896j2 = 5;
                                                objM11601G = c4206c9.m11601G(c7611n2);
                                                if (objM11601G != enumC9174a) {
                                                    C7629w c7629w13 = c7629w2;
                                                    obj = objM11601G;
                                                    c7629w3 = c7629w13;
                                                    lTTModel4 = (LTTModel) obj;
                                                    if (lTTModel4 != null) {
                                                        ttlInSeconds2 = lTTModel4.getTtlInSeconds();
                                                    } else {
                                                        ttlInSeconds2 = null;
                                                    }
                                                    if (lTTModel4 != null) {
                                                    }
                                                    AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT not found or expired. Replacing LTT/FPT/OTT chain.");
                                                    c7611n2.f31892e = c7629w3;
                                                    c7611n2.f31893f = mutex2;
                                                    c7611n2.f31887Q = j15;
                                                    c7611n2.f31896j2 = 6;
                                                    c7629w3.getClass();
                                                    AbstractC4012c.m11453e("AuthRepositoryImpl", "Authenticating LTT clearExisting: true");
                                                    objM16149e = c7629w3.m16149e(true, c7611n2);
                                                    if (objM16149e == enumC9174a) {
                                                        if (!((Boolean) objM16149e).booleanValue()) {
                                                            throw new C8245d("LTT authentication failed.", 800101, 0);
                                                        }
                                                        AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT authentication successful. Proceeding to OTT issuance.");
                                                        c7629w2 = c7629w3;
                                                        long j26 = j15;
                                                        continuation = null;
                                                        mutex2.mo14315d(null);
                                                        j14 = j26;
                                                        C4206c c4206c10 = c7629w2.f31986c;
                                                        c7611n2.f31892e = c7629w2;
                                                        c7611n2.f31893f = continuation;
                                                        c7611n2.f31897s = continuation;
                                                        c7611n2.f31887Q = j14;
                                                        c7611n2.f31896j2 = 7;
                                                        objM11601G2 = c4206c10.m11601G(c7611n2);
                                                        if (objM11601G2 != enumC9174a) {
                                                            j16 = j14;
                                                            lTTModel5 = (LTTModel) objM11601G2;
                                                            if (lTTModel5 != null) {
                                                                AbstractC4012c.m11452d("AuthRepositoryImpl", "LTT not found even after successful authentication.", null);
                                                                throw new C8243b("LTT not found post-authentication", 0, 6);
                                                            }
                                                            hex = lTTModel5.getLtt();
                                                            AbstractC6405j.m14278f(hex, "hex");
                                                            if (hex.length() % 2 == 0) {
                                                                throw new IllegalStateException("Must have an even length");
                                                            }
                                                            length = hex.length() / 2;
                                                            bArr = new byte[length];
                                                            i13 = 0;
                                                            while (i13 < length) {
                                                                int i27 = i13 + 1;
                                                                bArr[i13] = (byte) Integer.parseInt(hex, i13 * 2, i27 * 2, 16);
                                                                i13 = i27;
                                                            }
                                                            publicMetadata = lTTModel5.getPublicMetadata();
                                                            id2 = lTTModel5.getId();
                                                            C7414b c7414b6 = c7629w2.f31992i;
                                                            c7611n2.f31892e = c7629w2;
                                                            c7611n2.f31893f = bArr;
                                                            c7611n2.f31897s = publicMetadata;
                                                            c7611n2.f31884H = c7414b6;
                                                            c7611n2.f31887Q = j16;
                                                            c7611n2.f31889X = id2;
                                                            c7611n2.f31896j2 = 8;
                                                            objMo14314a = c7414b6.mo14314a(c7611n2);
                                                            r11 = c7414b6;
                                                            if (objMo14314a != enumC9174a) {
                                                                C4208e c4208e112 = c7629w2.f31987d;
                                                                c7611n2.f31892e = c7629w2;
                                                                c7611n2.f31893f = bArr;
                                                                c7611n2.f31897s = publicMetadata;
                                                                c7611n2.f31884H = r11;
                                                                c7611n2.f31887Q = j16;
                                                                c7611n2.f31889X = id2;
                                                                c7611n2.f31896j2 = 9;
                                                                objM11656K = c4208e112.m11656K(id2, c7611n2);
                                                                if (objM11656K != enumC9174a) {
                                                                    c7629w4 = c7629w2;
                                                                    PublicMetadata publicMetadata14 = publicMetadata;
                                                                    r12 = r11;
                                                                    j17 = id2;
                                                                    objM11601G3 = objM11656K;
                                                                    bArr2 = bArr;
                                                                    publicMetadata2 = publicMetadata14;
                                                                    oTTModel = (OTTModel) objM11601G3;
                                                                    if (oTTModel != null) {
                                                                        c4208e = c7629w4.f31987d;
                                                                        id3 = oTTModel.getId();
                                                                        c7611n2.f31892e = c7629w4;
                                                                        c7611n2.f31893f = bArr2;
                                                                        c7611n2.f31897s = publicMetadata2;
                                                                        c7611n2.f31884H = r12;
                                                                        c7611n2.f31885L = oTTModel;
                                                                        c7611n2.f31887Q = j16;
                                                                        c7611n2.f31889X = j17;
                                                                        c7611n2.f31896j2 = 10;
                                                                        if (c4208e.m11677x(id3, c7611n2) != enumC9174a) {
                                                                            bArr3 = bArr2;
                                                                            oTTModel2 = oTTModel;
                                                                            r13 = r12;
                                                                        }
                                                                    } else {
                                                                        bArr3 = bArr2;
                                                                        oTTModel2 = null;
                                                                        r13 = r12;
                                                                    }
                                                                    r13.mo14315d(null);
                                                                    if (oTTModel2 == null) {
                                                                        AbstractC4012c.m11453e("AuthRepositoryImpl", "OTT entry not found. Reissuing OTTs.");
                                                                        c7611n2.f31892e = c7629w4;
                                                                        c7611n2.f31893f = bArr3;
                                                                        c7611n2.f31897s = publicMetadata2;
                                                                        c7611n2.f31884H = null;
                                                                        c7611n2.f31885L = null;
                                                                        c7611n2.f31887Q = j16;
                                                                        c7611n2.f31889X = j17;
                                                                        c7611n2.f31896j2 = 11;
                                                                        if (c7629w4.m16150f(true, true, c7611n2) != enumC9174a) {
                                                                            publicMetadata3 = publicMetadata2;
                                                                            bArr4 = bArr3;
                                                                            c7629w5 = c7629w4;
                                                                            mutex3 = c7629w5.f31992i;
                                                                            c7611n2.f31892e = c7629w5;
                                                                            c7611n2.f31893f = bArr4;
                                                                            c7611n2.f31897s = publicMetadata3;
                                                                            c7611n2.f31884H = mutex3;
                                                                            c7611n2.f31887Q = j16;
                                                                            c7611n2.f31889X = j17;
                                                                            c7611n2.f31896j2 = 12;
                                                                            if (mutex3.mo14314a(c7611n2) != enumC9174a) {
                                                                                r1 = mutex3;
                                                                                C4208e c4208e113 = c7629w5.f31987d;
                                                                                c7611n2.f31892e = c7629w5;
                                                                                c7611n2.f31893f = bArr4;
                                                                                c7611n2.f31897s = publicMetadata3;
                                                                                c7611n2.f31884H = r1;
                                                                                c7611n2.f31887Q = j16;
                                                                                c7611n2.f31889X = j17;
                                                                                c7611n2.f31896j2 = 13;
                                                                                objM11656K2 = c4208e113.m11656K(j17, c7611n2);
                                                                                if (objM11656K2 != enumC9174a) {
                                                                                    c7629w4 = c7629w5;
                                                                                    bArr3 = bArr4;
                                                                                    publicMetadata2 = publicMetadata3;
                                                                                    r5 = r1;
                                                                                    objM11601G3 = objM11656K2;
                                                                                    oTTModel2 = (OTTModel) objM11601G3;
                                                                                    if (oTTModel2 != null) {
                                                                                        C4208e c4208e114 = c7629w4.f31987d;
                                                                                        long id9 = oTTModel2.getId();
                                                                                        c7611n2.f31892e = c7629w4;
                                                                                        c7611n2.f31893f = bArr3;
                                                                                        c7611n2.f31897s = publicMetadata2;
                                                                                        c7611n2.f31884H = r5;
                                                                                        c7611n2.f31885L = oTTModel2;
                                                                                        c7611n2.f31887Q = j16;
                                                                                        c7611n2.f31889X = j17;
                                                                                        c7611n2.f31896j2 = 14;
                                                                                        r5 = r5;
                                                                                        break;
                                                                                    }
                                                                                    throw new C8249h("OTT entry not found after issuance", 800300, null, 4);
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        str = "AuthRepositoryImpl";
                                                                        j18 = j16;
                                                                        c7629w6 = c7629w4;
                                                                        bArrM21878a = AbstractC12345cd.m21878a(oTTModel2.getOtt());
                                                                        bArrM21878a2 = AbstractC12345cd.m21878a(oTTModel2.getOttSalt());
                                                                        publicMetadata4 = oTTModel2.getPublicMetadata();
                                                                        C4208e c4208e115 = c7629w6.f31987d;
                                                                        c7611n2.f31892e = c7629w6;
                                                                        c7611n2.f31893f = bArr3;
                                                                        c7611n2.f31897s = publicMetadata2;
                                                                        c7611n2.f31884H = bArrM21878a;
                                                                        c7611n2.f31885L = bArrM21878a2;
                                                                        c7611n2.f31886M = publicMetadata4;
                                                                        c7611n2.f31887Q = j18;
                                                                        c7611n2.f31889X = j17;
                                                                        c7611n2.f31896j2 = 15;
                                                                        objM11652F = c4208e115.m11652F(j17, c7611n2);
                                                                        if (objM11652F != enumC9174a) {
                                                                            byte[] bArr114 = bArr3;
                                                                            bArr5 = bArrM21878a;
                                                                            objM11601G3 = objM11652F;
                                                                            publicMetadata5 = publicMetadata2;
                                                                            bArr6 = bArr114;
                                                                            bArr7 = bArrM21878a2;
                                                                            j19 = j18;
                                                                            j21 = j17;
                                                                            c7629w7 = c7629w6;
                                                                            iIntValue = ((Number) objM11601G3).intValue();
                                                                            C12069i c12069i6 = AbstractC12075o.f45965a;
                                                                            if (iIntValue < 3) {
                                                                                i14 = 1;
                                                                            } else {
                                                                                i14 = 0;
                                                                            }
                                                                            if (i14 == 0) {
                                                                                c7611n2.f31892e = c7629w7;
                                                                                c7611n2.f31893f = bArr6;
                                                                                c7611n2.f31897s = publicMetadata5;
                                                                                c7611n2.f31884H = bArr5;
                                                                                c7611n2.f31885L = bArr7;
                                                                                c7611n2.f31886M = publicMetadata4;
                                                                                c7611n2.f31890Y = iIntValue;
                                                                                c7611n2.f31891Z = 3;
                                                                                c7611n2.f31888V1 = i14;
                                                                                c7611n2.f31896j2 = 16;
                                                                                objM16147c = c7629w7.m16147c(j21, j19, c7611n2);
                                                                                if (objM16147c != enumC9174a) {
                                                                                    c7629w8 = c7629w7;
                                                                                    bArr8 = bArr5;
                                                                                    bArr9 = bArr7;
                                                                                    i15 = 3;
                                                                                    i16 = iIntValue;
                                                                                    objM11601G3 = objM16147c;
                                                                                    publicMetadata6 = publicMetadata5;
                                                                                    bArr10 = bArr6;
                                                                                    publicMetadata7 = publicMetadata4;
                                                                                    i17 = i14;
                                                                                    if (((Boolean) objM11601G3).booleanValue()) {
                                                                                        byte[] bArr115 = bArr8;
                                                                                        bArr13 = bArr9;
                                                                                        bArr12 = bArr115;
                                                                                        i14 = i17;
                                                                                        publicMetadata8 = publicMetadata7;
                                                                                        bArr11 = bArr10;
                                                                                        z11 = true;
                                                                                    } else {
                                                                                        i14 = i17;
                                                                                        iIntValue = i16;
                                                                                        publicMetadata4 = publicMetadata7;
                                                                                        c7629w7 = c7629w8;
                                                                                        publicMetadata5 = publicMetadata6;
                                                                                        bArr6 = bArr10;
                                                                                        bArr7 = bArr9;
                                                                                        bArr5 = bArr8;
                                                                                    }
                                                                                    if (i14 == 0) {
                                                                                        if (i14 != 0) {
                                                                                            strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                                        } else {
                                                                                            strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                                        }
                                                                                        AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                                        c5518c = c7629w8.f31995l;
                                                                                        guard = c7629w8.f31996m;
                                                                                        continuation2 = null;
                                                                                        c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                                        AbstractC6405j.m14278f(c5518c, "<this>");
                                                                                        AbstractC6405j.m14278f(guard, "guard");
                                                                                        if (guard.compareAndSet(false, true)) {
                                                                                            AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                                        }
                                                                                    } else {
                                                                                        if (i14 != 0) {
                                                                                            strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                                        } else {
                                                                                            strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                                        }
                                                                                        AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                                        c5518c = c7629w8.f31995l;
                                                                                        guard = c7629w8.f31996m;
                                                                                        continuation2 = null;
                                                                                        c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                                        AbstractC6405j.m14278f(c5518c, "<this>");
                                                                                        AbstractC6405j.m14278f(guard, "guard");
                                                                                        if (guard.compareAndSet(false, true)) {
                                                                                            AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                                        }
                                                                                    }
                                                                                    AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                                                                    return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                                                                }
                                                                            } else {
                                                                                i15 = 3;
                                                                            }
                                                                            c7629w8 = c7629w7;
                                                                            bArr11 = bArr6;
                                                                            bArr12 = bArr5;
                                                                            bArr13 = bArr7;
                                                                            i16 = iIntValue;
                                                                            publicMetadata6 = publicMetadata5;
                                                                            publicMetadata8 = publicMetadata4;
                                                                            z11 = false;
                                                                            if (i14 == 0) {
                                                                                if (i14 != 0) {
                                                                                    strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                                } else {
                                                                                    strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                                }
                                                                                AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                                c5518c = c7629w8.f31995l;
                                                                                guard = c7629w8.f31996m;
                                                                                continuation2 = null;
                                                                                c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                                AbstractC6405j.m14278f(c5518c, "<this>");
                                                                                AbstractC6405j.m14278f(guard, "guard");
                                                                                if (guard.compareAndSet(false, true)) {
                                                                                    AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                                }
                                                                            } else {
                                                                                if (i14 != 0) {
                                                                                    strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                                } else {
                                                                                    strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                                }
                                                                                AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                                c5518c = c7629w8.f31995l;
                                                                                guard = c7629w8.f31996m;
                                                                                continuation2 = null;
                                                                                c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                                AbstractC6405j.m14278f(c5518c, "<this>");
                                                                                AbstractC6405j.m14278f(guard, "guard");
                                                                                if (guard.compareAndSet(false, true)) {
                                                                                    AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                                }
                                                                            }
                                                                            AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                                                            return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        z9 = true;
                                        if (lTTModel3 == null) {
                                        }
                                        mutex = c7629w2.f31994k;
                                        c7611n2.f31892e = c7629w2;
                                        c7611n2.f31893f = mutex;
                                        c7611n2.f31897s = null;
                                        c7611n2.f31887Q = j14;
                                        c7611n2.f31896j2 = 4;
                                        if (mutex.mo14314a(c7611n2) != enumC9174a) {
                                            j15 = j14;
                                            mutex2 = mutex;
                                            C4206c c4206c11 = c7629w2.f31986c;
                                            c7611n2.f31892e = c7629w2;
                                            c7611n2.f31893f = mutex2;
                                            c7611n2.f31887Q = j15;
                                            c7611n2.f31896j2 = 5;
                                            objM11601G = c4206c11.m11601G(c7611n2);
                                            if (objM11601G != enumC9174a) {
                                                C7629w c7629w14 = c7629w2;
                                                obj = objM11601G;
                                                c7629w3 = c7629w14;
                                                lTTModel4 = (LTTModel) obj;
                                                if (lTTModel4 != null) {
                                                    ttlInSeconds2 = lTTModel4.getTtlInSeconds();
                                                } else {
                                                    ttlInSeconds2 = null;
                                                }
                                                if (lTTModel4 != null) {
                                                }
                                                AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT not found or expired. Replacing LTT/FPT/OTT chain.");
                                                c7611n2.f31892e = c7629w3;
                                                c7611n2.f31893f = mutex2;
                                                c7611n2.f31887Q = j15;
                                                c7611n2.f31896j2 = 6;
                                                c7629w3.getClass();
                                                AbstractC4012c.m11453e("AuthRepositoryImpl", "Authenticating LTT clearExisting: true");
                                                objM16149e = c7629w3.m16149e(true, c7611n2);
                                                if (objM16149e == enumC9174a) {
                                                    if (!((Boolean) objM16149e).booleanValue()) {
                                                        throw new C8245d("LTT authentication failed.", 800101, 0);
                                                    }
                                                    AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT authentication successful. Proceeding to OTT issuance.");
                                                    c7629w2 = c7629w3;
                                                    long j27 = j15;
                                                    continuation = null;
                                                    mutex2.mo14315d(null);
                                                    j14 = j27;
                                                    C4206c c4206c12 = c7629w2.f31986c;
                                                    c7611n2.f31892e = c7629w2;
                                                    c7611n2.f31893f = continuation;
                                                    c7611n2.f31897s = continuation;
                                                    c7611n2.f31887Q = j14;
                                                    c7611n2.f31896j2 = 7;
                                                    objM11601G2 = c4206c12.m11601G(c7611n2);
                                                    if (objM11601G2 != enumC9174a) {
                                                        j16 = j14;
                                                        lTTModel5 = (LTTModel) objM11601G2;
                                                        if (lTTModel5 != null) {
                                                            AbstractC4012c.m11452d("AuthRepositoryImpl", "LTT not found even after successful authentication.", null);
                                                            throw new C8243b("LTT not found post-authentication", 0, 6);
                                                        }
                                                        hex = lTTModel5.getLtt();
                                                        AbstractC6405j.m14278f(hex, "hex");
                                                        if (hex.length() % 2 == 0) {
                                                            throw new IllegalStateException("Must have an even length");
                                                        }
                                                        length = hex.length() / 2;
                                                        bArr = new byte[length];
                                                        i13 = 0;
                                                        while (i13 < length) {
                                                            int i28 = i13 + 1;
                                                            bArr[i13] = (byte) Integer.parseInt(hex, i13 * 2, i28 * 2, 16);
                                                            i13 = i28;
                                                        }
                                                        publicMetadata = lTTModel5.getPublicMetadata();
                                                        id2 = lTTModel5.getId();
                                                        C7414b c7414b7 = c7629w2.f31992i;
                                                        c7611n2.f31892e = c7629w2;
                                                        c7611n2.f31893f = bArr;
                                                        c7611n2.f31897s = publicMetadata;
                                                        c7611n2.f31884H = c7414b7;
                                                        c7611n2.f31887Q = j16;
                                                        c7611n2.f31889X = id2;
                                                        c7611n2.f31896j2 = 8;
                                                        objMo14314a = c7414b7.mo14314a(c7611n2);
                                                        r11 = c7414b7;
                                                        if (objMo14314a != enumC9174a) {
                                                            C4208e c4208e116 = c7629w2.f31987d;
                                                            c7611n2.f31892e = c7629w2;
                                                            c7611n2.f31893f = bArr;
                                                            c7611n2.f31897s = publicMetadata;
                                                            c7611n2.f31884H = r11;
                                                            c7611n2.f31887Q = j16;
                                                            c7611n2.f31889X = id2;
                                                            c7611n2.f31896j2 = 9;
                                                            objM11656K = c4208e116.m11656K(id2, c7611n2);
                                                            if (objM11656K != enumC9174a) {
                                                                c7629w4 = c7629w2;
                                                                PublicMetadata publicMetadata15 = publicMetadata;
                                                                r12 = r11;
                                                                j17 = id2;
                                                                objM11601G3 = objM11656K;
                                                                bArr2 = bArr;
                                                                publicMetadata2 = publicMetadata15;
                                                                oTTModel = (OTTModel) objM11601G3;
                                                                if (oTTModel != null) {
                                                                    c4208e = c7629w4.f31987d;
                                                                    id3 = oTTModel.getId();
                                                                    c7611n2.f31892e = c7629w4;
                                                                    c7611n2.f31893f = bArr2;
                                                                    c7611n2.f31897s = publicMetadata2;
                                                                    c7611n2.f31884H = r12;
                                                                    c7611n2.f31885L = oTTModel;
                                                                    c7611n2.f31887Q = j16;
                                                                    c7611n2.f31889X = j17;
                                                                    c7611n2.f31896j2 = 10;
                                                                    if (c4208e.m11677x(id3, c7611n2) != enumC9174a) {
                                                                        bArr3 = bArr2;
                                                                        oTTModel2 = oTTModel;
                                                                        r13 = r12;
                                                                    }
                                                                } else {
                                                                    bArr3 = bArr2;
                                                                    oTTModel2 = null;
                                                                    r13 = r12;
                                                                }
                                                                r13.mo14315d(null);
                                                                if (oTTModel2 == null) {
                                                                    AbstractC4012c.m11453e("AuthRepositoryImpl", "OTT entry not found. Reissuing OTTs.");
                                                                    c7611n2.f31892e = c7629w4;
                                                                    c7611n2.f31893f = bArr3;
                                                                    c7611n2.f31897s = publicMetadata2;
                                                                    c7611n2.f31884H = null;
                                                                    c7611n2.f31885L = null;
                                                                    c7611n2.f31887Q = j16;
                                                                    c7611n2.f31889X = j17;
                                                                    c7611n2.f31896j2 = 11;
                                                                    if (c7629w4.m16150f(true, true, c7611n2) != enumC9174a) {
                                                                        publicMetadata3 = publicMetadata2;
                                                                        bArr4 = bArr3;
                                                                        c7629w5 = c7629w4;
                                                                        mutex3 = c7629w5.f31992i;
                                                                        c7611n2.f31892e = c7629w5;
                                                                        c7611n2.f31893f = bArr4;
                                                                        c7611n2.f31897s = publicMetadata3;
                                                                        c7611n2.f31884H = mutex3;
                                                                        c7611n2.f31887Q = j16;
                                                                        c7611n2.f31889X = j17;
                                                                        c7611n2.f31896j2 = 12;
                                                                        if (mutex3.mo14314a(c7611n2) != enumC9174a) {
                                                                            r1 = mutex3;
                                                                            C4208e c4208e117 = c7629w5.f31987d;
                                                                            c7611n2.f31892e = c7629w5;
                                                                            c7611n2.f31893f = bArr4;
                                                                            c7611n2.f31897s = publicMetadata3;
                                                                            c7611n2.f31884H = r1;
                                                                            c7611n2.f31887Q = j16;
                                                                            c7611n2.f31889X = j17;
                                                                            c7611n2.f31896j2 = 13;
                                                                            objM11656K2 = c4208e117.m11656K(j17, c7611n2);
                                                                            if (objM11656K2 != enumC9174a) {
                                                                                c7629w4 = c7629w5;
                                                                                bArr3 = bArr4;
                                                                                publicMetadata2 = publicMetadata3;
                                                                                r5 = r1;
                                                                                objM11601G3 = objM11656K2;
                                                                                oTTModel2 = (OTTModel) objM11601G3;
                                                                                if (oTTModel2 != null) {
                                                                                    C4208e c4208e118 = c7629w4.f31987d;
                                                                                    long id10 = oTTModel2.getId();
                                                                                    c7611n2.f31892e = c7629w4;
                                                                                    c7611n2.f31893f = bArr3;
                                                                                    c7611n2.f31897s = publicMetadata2;
                                                                                    c7611n2.f31884H = r5;
                                                                                    c7611n2.f31885L = oTTModel2;
                                                                                    c7611n2.f31887Q = j16;
                                                                                    c7611n2.f31889X = j17;
                                                                                    c7611n2.f31896j2 = 14;
                                                                                    r5 = r5;
                                                                                    break;
                                                                                }
                                                                                throw new C8249h("OTT entry not found after issuance", 800300, null, 4);
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    str = "AuthRepositoryImpl";
                                                                    j18 = j16;
                                                                    c7629w6 = c7629w4;
                                                                    bArrM21878a = AbstractC12345cd.m21878a(oTTModel2.getOtt());
                                                                    bArrM21878a2 = AbstractC12345cd.m21878a(oTTModel2.getOttSalt());
                                                                    publicMetadata4 = oTTModel2.getPublicMetadata();
                                                                    C4208e c4208e119 = c7629w6.f31987d;
                                                                    c7611n2.f31892e = c7629w6;
                                                                    c7611n2.f31893f = bArr3;
                                                                    c7611n2.f31897s = publicMetadata2;
                                                                    c7611n2.f31884H = bArrM21878a;
                                                                    c7611n2.f31885L = bArrM21878a2;
                                                                    c7611n2.f31886M = publicMetadata4;
                                                                    c7611n2.f31887Q = j18;
                                                                    c7611n2.f31889X = j17;
                                                                    c7611n2.f31896j2 = 15;
                                                                    objM11652F = c4208e119.m11652F(j17, c7611n2);
                                                                    if (objM11652F != enumC9174a) {
                                                                        byte[] bArr116 = bArr3;
                                                                        bArr5 = bArrM21878a;
                                                                        objM11601G3 = objM11652F;
                                                                        publicMetadata5 = publicMetadata2;
                                                                        bArr6 = bArr116;
                                                                        bArr7 = bArrM21878a2;
                                                                        j19 = j18;
                                                                        j21 = j17;
                                                                        c7629w7 = c7629w6;
                                                                        iIntValue = ((Number) objM11601G3).intValue();
                                                                        C12069i c12069i7 = AbstractC12075o.f45965a;
                                                                        if (iIntValue < 3) {
                                                                            i14 = 1;
                                                                        } else {
                                                                            i14 = 0;
                                                                        }
                                                                        if (i14 == 0) {
                                                                            c7611n2.f31892e = c7629w7;
                                                                            c7611n2.f31893f = bArr6;
                                                                            c7611n2.f31897s = publicMetadata5;
                                                                            c7611n2.f31884H = bArr5;
                                                                            c7611n2.f31885L = bArr7;
                                                                            c7611n2.f31886M = publicMetadata4;
                                                                            c7611n2.f31890Y = iIntValue;
                                                                            c7611n2.f31891Z = 3;
                                                                            c7611n2.f31888V1 = i14;
                                                                            c7611n2.f31896j2 = 16;
                                                                            objM16147c = c7629w7.m16147c(j21, j19, c7611n2);
                                                                            if (objM16147c != enumC9174a) {
                                                                                c7629w8 = c7629w7;
                                                                                bArr8 = bArr5;
                                                                                bArr9 = bArr7;
                                                                                i15 = 3;
                                                                                i16 = iIntValue;
                                                                                objM11601G3 = objM16147c;
                                                                                publicMetadata6 = publicMetadata5;
                                                                                bArr10 = bArr6;
                                                                                publicMetadata7 = publicMetadata4;
                                                                                i17 = i14;
                                                                                if (((Boolean) objM11601G3).booleanValue()) {
                                                                                    byte[] bArr117 = bArr8;
                                                                                    bArr13 = bArr9;
                                                                                    bArr12 = bArr117;
                                                                                    i14 = i17;
                                                                                    publicMetadata8 = publicMetadata7;
                                                                                    bArr11 = bArr10;
                                                                                    z11 = true;
                                                                                } else {
                                                                                    i14 = i17;
                                                                                    iIntValue = i16;
                                                                                    publicMetadata4 = publicMetadata7;
                                                                                    c7629w7 = c7629w8;
                                                                                    publicMetadata5 = publicMetadata6;
                                                                                    bArr6 = bArr10;
                                                                                    bArr7 = bArr9;
                                                                                    bArr5 = bArr8;
                                                                                }
                                                                                if (i14 == 0) {
                                                                                    if (i14 != 0) {
                                                                                        strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                                    } else {
                                                                                        strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                                    }
                                                                                    AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                                    c5518c = c7629w8.f31995l;
                                                                                    guard = c7629w8.f31996m;
                                                                                    continuation2 = null;
                                                                                    c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                                    AbstractC6405j.m14278f(c5518c, "<this>");
                                                                                    AbstractC6405j.m14278f(guard, "guard");
                                                                                    if (guard.compareAndSet(false, true)) {
                                                                                        AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                                    }
                                                                                } else {
                                                                                    if (i14 != 0) {
                                                                                        strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                                    } else {
                                                                                        strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                                    }
                                                                                    AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                                    c5518c = c7629w8.f31995l;
                                                                                    guard = c7629w8.f31996m;
                                                                                    continuation2 = null;
                                                                                    c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                                    AbstractC6405j.m14278f(c5518c, "<this>");
                                                                                    AbstractC6405j.m14278f(guard, "guard");
                                                                                    if (guard.compareAndSet(false, true)) {
                                                                                        AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                                    }
                                                                                }
                                                                                AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                                                                return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                                                            }
                                                                        } else {
                                                                            i15 = 3;
                                                                        }
                                                                        c7629w8 = c7629w7;
                                                                        bArr11 = bArr6;
                                                                        bArr12 = bArr5;
                                                                        bArr13 = bArr7;
                                                                        i16 = iIntValue;
                                                                        publicMetadata6 = publicMetadata5;
                                                                        publicMetadata8 = publicMetadata4;
                                                                        z11 = false;
                                                                        if (i14 == 0) {
                                                                            if (i14 != 0) {
                                                                                strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                            } else {
                                                                                strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                            }
                                                                            AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                            c5518c = c7629w8.f31995l;
                                                                            guard = c7629w8.f31996m;
                                                                            continuation2 = null;
                                                                            c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                            AbstractC6405j.m14278f(c5518c, "<this>");
                                                                            AbstractC6405j.m14278f(guard, "guard");
                                                                            if (guard.compareAndSet(false, true)) {
                                                                                AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                            }
                                                                        } else {
                                                                            if (i14 != 0) {
                                                                                strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                            } else {
                                                                                strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                            }
                                                                            AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                            c5518c = c7629w8.f31995l;
                                                                            guard = c7629w8.f31996m;
                                                                            continuation2 = null;
                                                                            c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                            AbstractC6405j.m14278f(c5518c, "<this>");
                                                                            AbstractC6405j.m14278f(guard, "guard");
                                                                            if (guard.compareAndSet(false, true)) {
                                                                                AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                            }
                                                                        }
                                                                        AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                                                        return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    z9 = false;
                                    if (lTTModel3 == null) {
                                    }
                                    mutex = c7629w2.f31994k;
                                    c7611n2.f31892e = c7629w2;
                                    c7611n2.f31893f = mutex;
                                    c7611n2.f31897s = null;
                                    c7611n2.f31887Q = j14;
                                    c7611n2.f31896j2 = 4;
                                    if (mutex.mo14314a(c7611n2) != enumC9174a) {
                                        j15 = j14;
                                        mutex2 = mutex;
                                        C4206c c4206c13 = c7629w2.f31986c;
                                        c7611n2.f31892e = c7629w2;
                                        c7611n2.f31893f = mutex2;
                                        c7611n2.f31887Q = j15;
                                        c7611n2.f31896j2 = 5;
                                        objM11601G = c4206c13.m11601G(c7611n2);
                                        if (objM11601G != enumC9174a) {
                                            C7629w c7629w15 = c7629w2;
                                            obj = objM11601G;
                                            c7629w3 = c7629w15;
                                            lTTModel4 = (LTTModel) obj;
                                            if (lTTModel4 != null) {
                                                ttlInSeconds2 = lTTModel4.getTtlInSeconds();
                                            } else {
                                                ttlInSeconds2 = null;
                                            }
                                            if (lTTModel4 != null) {
                                            }
                                            AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT not found or expired. Replacing LTT/FPT/OTT chain.");
                                            c7611n2.f31892e = c7629w3;
                                            c7611n2.f31893f = mutex2;
                                            c7611n2.f31887Q = j15;
                                            c7611n2.f31896j2 = 6;
                                            c7629w3.getClass();
                                            AbstractC4012c.m11453e("AuthRepositoryImpl", "Authenticating LTT clearExisting: true");
                                            objM16149e = c7629w3.m16149e(true, c7611n2);
                                            if (objM16149e == enumC9174a) {
                                                if (!((Boolean) objM16149e).booleanValue()) {
                                                    throw new C8245d("LTT authentication failed.", 800101, 0);
                                                }
                                                AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT authentication successful. Proceeding to OTT issuance.");
                                                c7629w2 = c7629w3;
                                                long j28 = j15;
                                                continuation = null;
                                                mutex2.mo14315d(null);
                                                j14 = j28;
                                                C4206c c4206c14 = c7629w2.f31986c;
                                                c7611n2.f31892e = c7629w2;
                                                c7611n2.f31893f = continuation;
                                                c7611n2.f31897s = continuation;
                                                c7611n2.f31887Q = j14;
                                                c7611n2.f31896j2 = 7;
                                                objM11601G2 = c4206c14.m11601G(c7611n2);
                                                if (objM11601G2 != enumC9174a) {
                                                    j16 = j14;
                                                    lTTModel5 = (LTTModel) objM11601G2;
                                                    if (lTTModel5 != null) {
                                                        AbstractC4012c.m11452d("AuthRepositoryImpl", "LTT not found even after successful authentication.", null);
                                                        throw new C8243b("LTT not found post-authentication", 0, 6);
                                                    }
                                                    hex = lTTModel5.getLtt();
                                                    AbstractC6405j.m14278f(hex, "hex");
                                                    if (hex.length() % 2 == 0) {
                                                        throw new IllegalStateException("Must have an even length");
                                                    }
                                                    length = hex.length() / 2;
                                                    bArr = new byte[length];
                                                    i13 = 0;
                                                    while (i13 < length) {
                                                        int i29 = i13 + 1;
                                                        bArr[i13] = (byte) Integer.parseInt(hex, i13 * 2, i29 * 2, 16);
                                                        i13 = i29;
                                                    }
                                                    publicMetadata = lTTModel5.getPublicMetadata();
                                                    id2 = lTTModel5.getId();
                                                    C7414b c7414b8 = c7629w2.f31992i;
                                                    c7611n2.f31892e = c7629w2;
                                                    c7611n2.f31893f = bArr;
                                                    c7611n2.f31897s = publicMetadata;
                                                    c7611n2.f31884H = c7414b8;
                                                    c7611n2.f31887Q = j16;
                                                    c7611n2.f31889X = id2;
                                                    c7611n2.f31896j2 = 8;
                                                    objMo14314a = c7414b8.mo14314a(c7611n2);
                                                    r11 = c7414b8;
                                                    if (objMo14314a != enumC9174a) {
                                                        C4208e c4208e1110 = c7629w2.f31987d;
                                                        c7611n2.f31892e = c7629w2;
                                                        c7611n2.f31893f = bArr;
                                                        c7611n2.f31897s = publicMetadata;
                                                        c7611n2.f31884H = r11;
                                                        c7611n2.f31887Q = j16;
                                                        c7611n2.f31889X = id2;
                                                        c7611n2.f31896j2 = 9;
                                                        objM11656K = c4208e1110.m11656K(id2, c7611n2);
                                                        if (objM11656K != enumC9174a) {
                                                            c7629w4 = c7629w2;
                                                            PublicMetadata publicMetadata16 = publicMetadata;
                                                            r12 = r11;
                                                            j17 = id2;
                                                            objM11601G3 = objM11656K;
                                                            bArr2 = bArr;
                                                            publicMetadata2 = publicMetadata16;
                                                            oTTModel = (OTTModel) objM11601G3;
                                                            if (oTTModel != null) {
                                                                c4208e = c7629w4.f31987d;
                                                                id3 = oTTModel.getId();
                                                                c7611n2.f31892e = c7629w4;
                                                                c7611n2.f31893f = bArr2;
                                                                c7611n2.f31897s = publicMetadata2;
                                                                c7611n2.f31884H = r12;
                                                                c7611n2.f31885L = oTTModel;
                                                                c7611n2.f31887Q = j16;
                                                                c7611n2.f31889X = j17;
                                                                c7611n2.f31896j2 = 10;
                                                                if (c4208e.m11677x(id3, c7611n2) != enumC9174a) {
                                                                    bArr3 = bArr2;
                                                                    oTTModel2 = oTTModel;
                                                                    r13 = r12;
                                                                }
                                                            } else {
                                                                bArr3 = bArr2;
                                                                oTTModel2 = null;
                                                                r13 = r12;
                                                            }
                                                            r13.mo14315d(null);
                                                            if (oTTModel2 == null) {
                                                                AbstractC4012c.m11453e("AuthRepositoryImpl", "OTT entry not found. Reissuing OTTs.");
                                                                c7611n2.f31892e = c7629w4;
                                                                c7611n2.f31893f = bArr3;
                                                                c7611n2.f31897s = publicMetadata2;
                                                                c7611n2.f31884H = null;
                                                                c7611n2.f31885L = null;
                                                                c7611n2.f31887Q = j16;
                                                                c7611n2.f31889X = j17;
                                                                c7611n2.f31896j2 = 11;
                                                                if (c7629w4.m16150f(true, true, c7611n2) != enumC9174a) {
                                                                    publicMetadata3 = publicMetadata2;
                                                                    bArr4 = bArr3;
                                                                    c7629w5 = c7629w4;
                                                                    mutex3 = c7629w5.f31992i;
                                                                    c7611n2.f31892e = c7629w5;
                                                                    c7611n2.f31893f = bArr4;
                                                                    c7611n2.f31897s = publicMetadata3;
                                                                    c7611n2.f31884H = mutex3;
                                                                    c7611n2.f31887Q = j16;
                                                                    c7611n2.f31889X = j17;
                                                                    c7611n2.f31896j2 = 12;
                                                                    if (mutex3.mo14314a(c7611n2) != enumC9174a) {
                                                                        r1 = mutex3;
                                                                        C4208e c4208e1111 = c7629w5.f31987d;
                                                                        c7611n2.f31892e = c7629w5;
                                                                        c7611n2.f31893f = bArr4;
                                                                        c7611n2.f31897s = publicMetadata3;
                                                                        c7611n2.f31884H = r1;
                                                                        c7611n2.f31887Q = j16;
                                                                        c7611n2.f31889X = j17;
                                                                        c7611n2.f31896j2 = 13;
                                                                        objM11656K2 = c4208e1111.m11656K(j17, c7611n2);
                                                                        if (objM11656K2 != enumC9174a) {
                                                                            c7629w4 = c7629w5;
                                                                            bArr3 = bArr4;
                                                                            publicMetadata2 = publicMetadata3;
                                                                            r5 = r1;
                                                                            objM11601G3 = objM11656K2;
                                                                            oTTModel2 = (OTTModel) objM11601G3;
                                                                            if (oTTModel2 != null) {
                                                                                C4208e c4208e1112 = c7629w4.f31987d;
                                                                                long id11 = oTTModel2.getId();
                                                                                c7611n2.f31892e = c7629w4;
                                                                                c7611n2.f31893f = bArr3;
                                                                                c7611n2.f31897s = publicMetadata2;
                                                                                c7611n2.f31884H = r5;
                                                                                c7611n2.f31885L = oTTModel2;
                                                                                c7611n2.f31887Q = j16;
                                                                                c7611n2.f31889X = j17;
                                                                                c7611n2.f31896j2 = 14;
                                                                                r5 = r5;
                                                                                break;
                                                                            }
                                                                            throw new C8249h("OTT entry not found after issuance", 800300, null, 4);
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                str = "AuthRepositoryImpl";
                                                                j18 = j16;
                                                                c7629w6 = c7629w4;
                                                                bArrM21878a = AbstractC12345cd.m21878a(oTTModel2.getOtt());
                                                                bArrM21878a2 = AbstractC12345cd.m21878a(oTTModel2.getOttSalt());
                                                                publicMetadata4 = oTTModel2.getPublicMetadata();
                                                                C4208e c4208e1113 = c7629w6.f31987d;
                                                                c7611n2.f31892e = c7629w6;
                                                                c7611n2.f31893f = bArr3;
                                                                c7611n2.f31897s = publicMetadata2;
                                                                c7611n2.f31884H = bArrM21878a;
                                                                c7611n2.f31885L = bArrM21878a2;
                                                                c7611n2.f31886M = publicMetadata4;
                                                                c7611n2.f31887Q = j18;
                                                                c7611n2.f31889X = j17;
                                                                c7611n2.f31896j2 = 15;
                                                                objM11652F = c4208e1113.m11652F(j17, c7611n2);
                                                                if (objM11652F != enumC9174a) {
                                                                    byte[] bArr118 = bArr3;
                                                                    bArr5 = bArrM21878a;
                                                                    objM11601G3 = objM11652F;
                                                                    publicMetadata5 = publicMetadata2;
                                                                    bArr6 = bArr118;
                                                                    bArr7 = bArrM21878a2;
                                                                    j19 = j18;
                                                                    j21 = j17;
                                                                    c7629w7 = c7629w6;
                                                                    iIntValue = ((Number) objM11601G3).intValue();
                                                                    C12069i c12069i8 = AbstractC12075o.f45965a;
                                                                    if (iIntValue < 3) {
                                                                        i14 = 1;
                                                                    } else {
                                                                        i14 = 0;
                                                                    }
                                                                    if (i14 == 0) {
                                                                        c7611n2.f31892e = c7629w7;
                                                                        c7611n2.f31893f = bArr6;
                                                                        c7611n2.f31897s = publicMetadata5;
                                                                        c7611n2.f31884H = bArr5;
                                                                        c7611n2.f31885L = bArr7;
                                                                        c7611n2.f31886M = publicMetadata4;
                                                                        c7611n2.f31890Y = iIntValue;
                                                                        c7611n2.f31891Z = 3;
                                                                        c7611n2.f31888V1 = i14;
                                                                        c7611n2.f31896j2 = 16;
                                                                        objM16147c = c7629w7.m16147c(j21, j19, c7611n2);
                                                                        if (objM16147c != enumC9174a) {
                                                                            c7629w8 = c7629w7;
                                                                            bArr8 = bArr5;
                                                                            bArr9 = bArr7;
                                                                            i15 = 3;
                                                                            i16 = iIntValue;
                                                                            objM11601G3 = objM16147c;
                                                                            publicMetadata6 = publicMetadata5;
                                                                            bArr10 = bArr6;
                                                                            publicMetadata7 = publicMetadata4;
                                                                            i17 = i14;
                                                                            if (((Boolean) objM11601G3).booleanValue()) {
                                                                                byte[] bArr119 = bArr8;
                                                                                bArr13 = bArr9;
                                                                                bArr12 = bArr119;
                                                                                i14 = i17;
                                                                                publicMetadata8 = publicMetadata7;
                                                                                bArr11 = bArr10;
                                                                                z11 = true;
                                                                            } else {
                                                                                i14 = i17;
                                                                                iIntValue = i16;
                                                                                publicMetadata4 = publicMetadata7;
                                                                                c7629w7 = c7629w8;
                                                                                publicMetadata5 = publicMetadata6;
                                                                                bArr6 = bArr10;
                                                                                bArr7 = bArr9;
                                                                                bArr5 = bArr8;
                                                                            }
                                                                            if (i14 == 0) {
                                                                                if (i14 != 0) {
                                                                                    strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                                } else {
                                                                                    strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                                }
                                                                                AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                                c5518c = c7629w8.f31995l;
                                                                                guard = c7629w8.f31996m;
                                                                                continuation2 = null;
                                                                                c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                                AbstractC6405j.m14278f(c5518c, "<this>");
                                                                                AbstractC6405j.m14278f(guard, "guard");
                                                                                if (guard.compareAndSet(false, true)) {
                                                                                    AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                                }
                                                                            } else {
                                                                                if (i14 != 0) {
                                                                                    strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                                } else {
                                                                                    strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                                }
                                                                                AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                                c5518c = c7629w8.f31995l;
                                                                                guard = c7629w8.f31996m;
                                                                                continuation2 = null;
                                                                                c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                                AbstractC6405j.m14278f(c5518c, "<this>");
                                                                                AbstractC6405j.m14278f(guard, "guard");
                                                                                if (guard.compareAndSet(false, true)) {
                                                                                    AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                                }
                                                                            }
                                                                            AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                                                            return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                                                        }
                                                                    } else {
                                                                        i15 = 3;
                                                                    }
                                                                    c7629w8 = c7629w7;
                                                                    bArr11 = bArr6;
                                                                    bArr12 = bArr5;
                                                                    bArr13 = bArr7;
                                                                    i16 = iIntValue;
                                                                    publicMetadata6 = publicMetadata5;
                                                                    publicMetadata8 = publicMetadata4;
                                                                    z11 = false;
                                                                    if (i14 == 0) {
                                                                        if (i14 != 0) {
                                                                            strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                        } else {
                                                                            strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                        }
                                                                        AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                        c5518c = c7629w8.f31995l;
                                                                        guard = c7629w8.f31996m;
                                                                        continuation2 = null;
                                                                        c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                        AbstractC6405j.m14278f(c5518c, "<this>");
                                                                        AbstractC6405j.m14278f(guard, "guard");
                                                                        if (guard.compareAndSet(false, true)) {
                                                                            AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                        }
                                                                    } else {
                                                                        if (i14 != 0) {
                                                                            strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                        } else {
                                                                            strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                        }
                                                                        AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                        c5518c = c7629w8.f31995l;
                                                                        guard = c7629w8.f31996m;
                                                                        continuation2 = null;
                                                                        c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                        AbstractC6405j.m14278f(c5518c, "<this>");
                                                                        AbstractC6405j.m14278f(guard, "guard");
                                                                        if (guard.compareAndSet(false, true)) {
                                                                            AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                        }
                                                                    }
                                                                    AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                                                    return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            return enumC9174a;
                        case 2:
                            i12 = c7611n2.f31890Y;
                            epochSecond = c7611n2.f31887Q;
                            ttlInSeconds = (Long) c7611n2.f31897s;
                            lTTModel2 = (LTTModel) c7611n2.f31893f;
                            c7629w = c7611n2.f31892e;
                            AbstractC11267qe.m20542b(objM11601G3);
                            tokenValidationPolicyModel = (TokenValidationPolicyModel) objM11601G3;
                            if (tokenValidationPolicyModel != null) {
                                validitySeconds = tokenValidationPolicyModel.getValiditySeconds();
                            } else {
                                validitySeconds = 0;
                            }
                            C3397t0 c3397t4 = c7629w.f31989f;
                            c7611n2.f31892e = c7629w;
                            c7611n2.f31893f = lTTModel2;
                            c7611n2.f31897s = ttlInSeconds;
                            c7611n2.f31887Q = epochSecond;
                            c7611n2.f31890Y = i12;
                            c7611n2.f31889X = validitySeconds;
                            c7611n2.f31896j2 = 3;
                            objM11601G3 = c3397t4.m10192b(ProactiveRenewalPolicy.TOKEN_LTT, c7611n2);
                            if (objM11601G3 != enumC9174a) {
                                j11 = epochSecond;
                                j12 = validitySeconds;
                                lTTModel3 = lTTModel2;
                                l11 = ttlInSeconds;
                                c7629w2 = c7629w;
                                tokenValidationPolicyModel2 = (TokenValidationPolicyModel) objM11601G3;
                                ProactiveRenewalPolicy proactiveRenewalPolicy3 = ProactiveRenewalPolicy.INSTANCE;
                                if (tokenValidationPolicyModel2 != null) {
                                    validitySeconds2 = tokenValidationPolicyModel2.getValiditySeconds();
                                } else {
                                    validitySeconds2 = 0;
                                }
                                if (tokenValidationPolicyModel2 != null) {
                                    RenewalWindow.INSTANCE.getClass();
                                    renewalWindow = RenewalWindow.DISABLED;
                                } else {
                                    RenewalWindow.INSTANCE.getClass();
                                    renewalWindow = RenewalWindow.DISABLED;
                                }
                                jitterSeed = c7629w2.m16151g();
                                proactiveRenewalPolicy3.getClass();
                                AbstractC6405j.m14278f(renewalWindow, "renewalWindow");
                                AbstractC6405j.m14278f(jitterSeed, "jitterSeed");
                                if (l11 != null) {
                                    j13 = j12;
                                    j14 = j11;
                                } else {
                                    if (l11.longValue() - j11 > 0) {
                                        j13 = j12;
                                        j14 = j11;
                                    } else {
                                        j13 = j12;
                                        j14 = j11;
                                        if (j14 >= ProactiveRenewalPolicy.m10262a(l11.longValue(), j12, j11, validitySeconds2, renewalWindow, jitterSeed, ProactiveRenewalPolicy.TOKEN_LTT)) {
                                        }
                                        if (lTTModel3 == null) {
                                        }
                                        mutex = c7629w2.f31994k;
                                        c7611n2.f31892e = c7629w2;
                                        c7611n2.f31893f = mutex;
                                        c7611n2.f31897s = null;
                                        c7611n2.f31887Q = j14;
                                        c7611n2.f31896j2 = 4;
                                        if (mutex.mo14314a(c7611n2) != enumC9174a) {
                                            j15 = j14;
                                            mutex2 = mutex;
                                            C4206c c4206c15 = c7629w2.f31986c;
                                            c7611n2.f31892e = c7629w2;
                                            c7611n2.f31893f = mutex2;
                                            c7611n2.f31887Q = j15;
                                            c7611n2.f31896j2 = 5;
                                            objM11601G = c4206c15.m11601G(c7611n2);
                                            if (objM11601G != enumC9174a) {
                                                C7629w c7629w16 = c7629w2;
                                                obj = objM11601G;
                                                c7629w3 = c7629w16;
                                                lTTModel4 = (LTTModel) obj;
                                                if (lTTModel4 != null) {
                                                    ttlInSeconds2 = lTTModel4.getTtlInSeconds();
                                                } else {
                                                    ttlInSeconds2 = null;
                                                }
                                                if (lTTModel4 != null) {
                                                }
                                                AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT not found or expired. Replacing LTT/FPT/OTT chain.");
                                                c7611n2.f31892e = c7629w3;
                                                c7611n2.f31893f = mutex2;
                                                c7611n2.f31887Q = j15;
                                                c7611n2.f31896j2 = 6;
                                                c7629w3.getClass();
                                                AbstractC4012c.m11453e("AuthRepositoryImpl", "Authenticating LTT clearExisting: true");
                                                objM16149e = c7629w3.m16149e(true, c7611n2);
                                                if (objM16149e == enumC9174a) {
                                                    if (!((Boolean) objM16149e).booleanValue()) {
                                                        throw new C8245d("LTT authentication failed.", 800101, 0);
                                                    }
                                                    AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT authentication successful. Proceeding to OTT issuance.");
                                                    c7629w2 = c7629w3;
                                                    long j29 = j15;
                                                    continuation = null;
                                                    mutex2.mo14315d(null);
                                                    j14 = j29;
                                                    C4206c c4206c16 = c7629w2.f31986c;
                                                    c7611n2.f31892e = c7629w2;
                                                    c7611n2.f31893f = continuation;
                                                    c7611n2.f31897s = continuation;
                                                    c7611n2.f31887Q = j14;
                                                    c7611n2.f31896j2 = 7;
                                                    objM11601G2 = c4206c16.m11601G(c7611n2);
                                                    if (objM11601G2 != enumC9174a) {
                                                        j16 = j14;
                                                        lTTModel5 = (LTTModel) objM11601G2;
                                                        if (lTTModel5 != null) {
                                                            AbstractC4012c.m11452d("AuthRepositoryImpl", "LTT not found even after successful authentication.", null);
                                                            throw new C8243b("LTT not found post-authentication", 0, 6);
                                                        }
                                                        hex = lTTModel5.getLtt();
                                                        AbstractC6405j.m14278f(hex, "hex");
                                                        if (hex.length() % 2 == 0) {
                                                            throw new IllegalStateException("Must have an even length");
                                                        }
                                                        length = hex.length() / 2;
                                                        bArr = new byte[length];
                                                        i13 = 0;
                                                        while (i13 < length) {
                                                            int i210 = i13 + 1;
                                                            bArr[i13] = (byte) Integer.parseInt(hex, i13 * 2, i210 * 2, 16);
                                                            i13 = i210;
                                                        }
                                                        publicMetadata = lTTModel5.getPublicMetadata();
                                                        id2 = lTTModel5.getId();
                                                        C7414b c7414b9 = c7629w2.f31992i;
                                                        c7611n2.f31892e = c7629w2;
                                                        c7611n2.f31893f = bArr;
                                                        c7611n2.f31897s = publicMetadata;
                                                        c7611n2.f31884H = c7414b9;
                                                        c7611n2.f31887Q = j16;
                                                        c7611n2.f31889X = id2;
                                                        c7611n2.f31896j2 = 8;
                                                        objMo14314a = c7414b9.mo14314a(c7611n2);
                                                        r11 = c7414b9;
                                                        if (objMo14314a != enumC9174a) {
                                                            C4208e c4208e1114 = c7629w2.f31987d;
                                                            c7611n2.f31892e = c7629w2;
                                                            c7611n2.f31893f = bArr;
                                                            c7611n2.f31897s = publicMetadata;
                                                            c7611n2.f31884H = r11;
                                                            c7611n2.f31887Q = j16;
                                                            c7611n2.f31889X = id2;
                                                            c7611n2.f31896j2 = 9;
                                                            objM11656K = c4208e1114.m11656K(id2, c7611n2);
                                                            if (objM11656K != enumC9174a) {
                                                                c7629w4 = c7629w2;
                                                                PublicMetadata publicMetadata17 = publicMetadata;
                                                                r12 = r11;
                                                                j17 = id2;
                                                                objM11601G3 = objM11656K;
                                                                bArr2 = bArr;
                                                                publicMetadata2 = publicMetadata17;
                                                                oTTModel = (OTTModel) objM11601G3;
                                                                if (oTTModel != null) {
                                                                    c4208e = c7629w4.f31987d;
                                                                    id3 = oTTModel.getId();
                                                                    c7611n2.f31892e = c7629w4;
                                                                    c7611n2.f31893f = bArr2;
                                                                    c7611n2.f31897s = publicMetadata2;
                                                                    c7611n2.f31884H = r12;
                                                                    c7611n2.f31885L = oTTModel;
                                                                    c7611n2.f31887Q = j16;
                                                                    c7611n2.f31889X = j17;
                                                                    c7611n2.f31896j2 = 10;
                                                                    if (c4208e.m11677x(id3, c7611n2) != enumC9174a) {
                                                                        bArr3 = bArr2;
                                                                        oTTModel2 = oTTModel;
                                                                        r13 = r12;
                                                                    }
                                                                } else {
                                                                    bArr3 = bArr2;
                                                                    oTTModel2 = null;
                                                                    r13 = r12;
                                                                }
                                                                r13.mo14315d(null);
                                                                if (oTTModel2 == null) {
                                                                    AbstractC4012c.m11453e("AuthRepositoryImpl", "OTT entry not found. Reissuing OTTs.");
                                                                    c7611n2.f31892e = c7629w4;
                                                                    c7611n2.f31893f = bArr3;
                                                                    c7611n2.f31897s = publicMetadata2;
                                                                    c7611n2.f31884H = null;
                                                                    c7611n2.f31885L = null;
                                                                    c7611n2.f31887Q = j16;
                                                                    c7611n2.f31889X = j17;
                                                                    c7611n2.f31896j2 = 11;
                                                                    if (c7629w4.m16150f(true, true, c7611n2) != enumC9174a) {
                                                                        publicMetadata3 = publicMetadata2;
                                                                        bArr4 = bArr3;
                                                                        c7629w5 = c7629w4;
                                                                        mutex3 = c7629w5.f31992i;
                                                                        c7611n2.f31892e = c7629w5;
                                                                        c7611n2.f31893f = bArr4;
                                                                        c7611n2.f31897s = publicMetadata3;
                                                                        c7611n2.f31884H = mutex3;
                                                                        c7611n2.f31887Q = j16;
                                                                        c7611n2.f31889X = j17;
                                                                        c7611n2.f31896j2 = 12;
                                                                        if (mutex3.mo14314a(c7611n2) != enumC9174a) {
                                                                            r1 = mutex3;
                                                                            C4208e c4208e1115 = c7629w5.f31987d;
                                                                            c7611n2.f31892e = c7629w5;
                                                                            c7611n2.f31893f = bArr4;
                                                                            c7611n2.f31897s = publicMetadata3;
                                                                            c7611n2.f31884H = r1;
                                                                            c7611n2.f31887Q = j16;
                                                                            c7611n2.f31889X = j17;
                                                                            c7611n2.f31896j2 = 13;
                                                                            objM11656K2 = c4208e1115.m11656K(j17, c7611n2);
                                                                            if (objM11656K2 != enumC9174a) {
                                                                                c7629w4 = c7629w5;
                                                                                bArr3 = bArr4;
                                                                                publicMetadata2 = publicMetadata3;
                                                                                r5 = r1;
                                                                                objM11601G3 = objM11656K2;
                                                                                oTTModel2 = (OTTModel) objM11601G3;
                                                                                if (oTTModel2 != null) {
                                                                                    C4208e c4208e1116 = c7629w4.f31987d;
                                                                                    long id12 = oTTModel2.getId();
                                                                                    c7611n2.f31892e = c7629w4;
                                                                                    c7611n2.f31893f = bArr3;
                                                                                    c7611n2.f31897s = publicMetadata2;
                                                                                    c7611n2.f31884H = r5;
                                                                                    c7611n2.f31885L = oTTModel2;
                                                                                    c7611n2.f31887Q = j16;
                                                                                    c7611n2.f31889X = j17;
                                                                                    c7611n2.f31896j2 = 14;
                                                                                    r5 = r5;
                                                                                    break;
                                                                                }
                                                                                throw new C8249h("OTT entry not found after issuance", 800300, null, 4);
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    str = "AuthRepositoryImpl";
                                                                    j18 = j16;
                                                                    c7629w6 = c7629w4;
                                                                    bArrM21878a = AbstractC12345cd.m21878a(oTTModel2.getOtt());
                                                                    bArrM21878a2 = AbstractC12345cd.m21878a(oTTModel2.getOttSalt());
                                                                    publicMetadata4 = oTTModel2.getPublicMetadata();
                                                                    C4208e c4208e1117 = c7629w6.f31987d;
                                                                    c7611n2.f31892e = c7629w6;
                                                                    c7611n2.f31893f = bArr3;
                                                                    c7611n2.f31897s = publicMetadata2;
                                                                    c7611n2.f31884H = bArrM21878a;
                                                                    c7611n2.f31885L = bArrM21878a2;
                                                                    c7611n2.f31886M = publicMetadata4;
                                                                    c7611n2.f31887Q = j18;
                                                                    c7611n2.f31889X = j17;
                                                                    c7611n2.f31896j2 = 15;
                                                                    objM11652F = c4208e1117.m11652F(j17, c7611n2);
                                                                    if (objM11652F != enumC9174a) {
                                                                        byte[] bArr1110 = bArr3;
                                                                        bArr5 = bArrM21878a;
                                                                        objM11601G3 = objM11652F;
                                                                        publicMetadata5 = publicMetadata2;
                                                                        bArr6 = bArr1110;
                                                                        bArr7 = bArrM21878a2;
                                                                        j19 = j18;
                                                                        j21 = j17;
                                                                        c7629w7 = c7629w6;
                                                                        iIntValue = ((Number) objM11601G3).intValue();
                                                                        C12069i c12069i9 = AbstractC12075o.f45965a;
                                                                        if (iIntValue < 3) {
                                                                            i14 = 1;
                                                                        } else {
                                                                            i14 = 0;
                                                                        }
                                                                        if (i14 == 0) {
                                                                            c7611n2.f31892e = c7629w7;
                                                                            c7611n2.f31893f = bArr6;
                                                                            c7611n2.f31897s = publicMetadata5;
                                                                            c7611n2.f31884H = bArr5;
                                                                            c7611n2.f31885L = bArr7;
                                                                            c7611n2.f31886M = publicMetadata4;
                                                                            c7611n2.f31890Y = iIntValue;
                                                                            c7611n2.f31891Z = 3;
                                                                            c7611n2.f31888V1 = i14;
                                                                            c7611n2.f31896j2 = 16;
                                                                            objM16147c = c7629w7.m16147c(j21, j19, c7611n2);
                                                                            if (objM16147c != enumC9174a) {
                                                                                c7629w8 = c7629w7;
                                                                                bArr8 = bArr5;
                                                                                bArr9 = bArr7;
                                                                                i15 = 3;
                                                                                i16 = iIntValue;
                                                                                objM11601G3 = objM16147c;
                                                                                publicMetadata6 = publicMetadata5;
                                                                                bArr10 = bArr6;
                                                                                publicMetadata7 = publicMetadata4;
                                                                                i17 = i14;
                                                                                if (((Boolean) objM11601G3).booleanValue()) {
                                                                                    byte[] bArr1111 = bArr8;
                                                                                    bArr13 = bArr9;
                                                                                    bArr12 = bArr1111;
                                                                                    i14 = i17;
                                                                                    publicMetadata8 = publicMetadata7;
                                                                                    bArr11 = bArr10;
                                                                                    z11 = true;
                                                                                } else {
                                                                                    i14 = i17;
                                                                                    iIntValue = i16;
                                                                                    publicMetadata4 = publicMetadata7;
                                                                                    c7629w7 = c7629w8;
                                                                                    publicMetadata5 = publicMetadata6;
                                                                                    bArr6 = bArr10;
                                                                                    bArr7 = bArr9;
                                                                                    bArr5 = bArr8;
                                                                                }
                                                                                if (i14 == 0) {
                                                                                    if (i14 != 0) {
                                                                                        strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                                    } else {
                                                                                        strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                                    }
                                                                                    AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                                    c5518c = c7629w8.f31995l;
                                                                                    guard = c7629w8.f31996m;
                                                                                    continuation2 = null;
                                                                                    c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                                    AbstractC6405j.m14278f(c5518c, "<this>");
                                                                                    AbstractC6405j.m14278f(guard, "guard");
                                                                                    if (guard.compareAndSet(false, true)) {
                                                                                        AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                                    }
                                                                                } else {
                                                                                    if (i14 != 0) {
                                                                                        strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                                    } else {
                                                                                        strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                                    }
                                                                                    AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                                    c5518c = c7629w8.f31995l;
                                                                                    guard = c7629w8.f31996m;
                                                                                    continuation2 = null;
                                                                                    c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                                    AbstractC6405j.m14278f(c5518c, "<this>");
                                                                                    AbstractC6405j.m14278f(guard, "guard");
                                                                                    if (guard.compareAndSet(false, true)) {
                                                                                        AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                                    }
                                                                                }
                                                                                AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                                                                return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                                                            }
                                                                        } else {
                                                                            i15 = 3;
                                                                        }
                                                                        c7629w8 = c7629w7;
                                                                        bArr11 = bArr6;
                                                                        bArr12 = bArr5;
                                                                        bArr13 = bArr7;
                                                                        i16 = iIntValue;
                                                                        publicMetadata6 = publicMetadata5;
                                                                        publicMetadata8 = publicMetadata4;
                                                                        z11 = false;
                                                                        if (i14 == 0) {
                                                                            if (i14 != 0) {
                                                                                strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                            } else {
                                                                                strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                            }
                                                                            AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                            c5518c = c7629w8.f31995l;
                                                                            guard = c7629w8.f31996m;
                                                                            continuation2 = null;
                                                                            c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                            AbstractC6405j.m14278f(c5518c, "<this>");
                                                                            AbstractC6405j.m14278f(guard, "guard");
                                                                            if (guard.compareAndSet(false, true)) {
                                                                                AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                            }
                                                                        } else {
                                                                            if (i14 != 0) {
                                                                                strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                            } else {
                                                                                strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                            }
                                                                            AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                            c5518c = c7629w8.f31995l;
                                                                            guard = c7629w8.f31996m;
                                                                            continuation2 = null;
                                                                            c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                            AbstractC6405j.m14278f(c5518c, "<this>");
                                                                            AbstractC6405j.m14278f(guard, "guard");
                                                                            if (guard.compareAndSet(false, true)) {
                                                                                AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                            }
                                                                        }
                                                                        AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                                                        return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    z9 = true;
                                    if (lTTModel3 == null) {
                                    }
                                    mutex = c7629w2.f31994k;
                                    c7611n2.f31892e = c7629w2;
                                    c7611n2.f31893f = mutex;
                                    c7611n2.f31897s = null;
                                    c7611n2.f31887Q = j14;
                                    c7611n2.f31896j2 = 4;
                                    if (mutex.mo14314a(c7611n2) != enumC9174a) {
                                        j15 = j14;
                                        mutex2 = mutex;
                                        C4206c c4206c17 = c7629w2.f31986c;
                                        c7611n2.f31892e = c7629w2;
                                        c7611n2.f31893f = mutex2;
                                        c7611n2.f31887Q = j15;
                                        c7611n2.f31896j2 = 5;
                                        objM11601G = c4206c17.m11601G(c7611n2);
                                        if (objM11601G != enumC9174a) {
                                            C7629w c7629w17 = c7629w2;
                                            obj = objM11601G;
                                            c7629w3 = c7629w17;
                                            lTTModel4 = (LTTModel) obj;
                                            if (lTTModel4 != null) {
                                                ttlInSeconds2 = lTTModel4.getTtlInSeconds();
                                            } else {
                                                ttlInSeconds2 = null;
                                            }
                                            if (lTTModel4 != null) {
                                            }
                                            AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT not found or expired. Replacing LTT/FPT/OTT chain.");
                                            c7611n2.f31892e = c7629w3;
                                            c7611n2.f31893f = mutex2;
                                            c7611n2.f31887Q = j15;
                                            c7611n2.f31896j2 = 6;
                                            c7629w3.getClass();
                                            AbstractC4012c.m11453e("AuthRepositoryImpl", "Authenticating LTT clearExisting: true");
                                            objM16149e = c7629w3.m16149e(true, c7611n2);
                                            if (objM16149e == enumC9174a) {
                                                if (!((Boolean) objM16149e).booleanValue()) {
                                                    throw new C8245d("LTT authentication failed.", 800101, 0);
                                                }
                                                AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT authentication successful. Proceeding to OTT issuance.");
                                                c7629w2 = c7629w3;
                                                long j210 = j15;
                                                continuation = null;
                                                mutex2.mo14315d(null);
                                                j14 = j210;
                                                C4206c c4206c18 = c7629w2.f31986c;
                                                c7611n2.f31892e = c7629w2;
                                                c7611n2.f31893f = continuation;
                                                c7611n2.f31897s = continuation;
                                                c7611n2.f31887Q = j14;
                                                c7611n2.f31896j2 = 7;
                                                objM11601G2 = c4206c18.m11601G(c7611n2);
                                                if (objM11601G2 != enumC9174a) {
                                                    j16 = j14;
                                                    lTTModel5 = (LTTModel) objM11601G2;
                                                    if (lTTModel5 != null) {
                                                        AbstractC4012c.m11452d("AuthRepositoryImpl", "LTT not found even after successful authentication.", null);
                                                        throw new C8243b("LTT not found post-authentication", 0, 6);
                                                    }
                                                    hex = lTTModel5.getLtt();
                                                    AbstractC6405j.m14278f(hex, "hex");
                                                    if (hex.length() % 2 == 0) {
                                                        throw new IllegalStateException("Must have an even length");
                                                    }
                                                    length = hex.length() / 2;
                                                    bArr = new byte[length];
                                                    i13 = 0;
                                                    while (i13 < length) {
                                                        int i211 = i13 + 1;
                                                        bArr[i13] = (byte) Integer.parseInt(hex, i13 * 2, i211 * 2, 16);
                                                        i13 = i211;
                                                    }
                                                    publicMetadata = lTTModel5.getPublicMetadata();
                                                    id2 = lTTModel5.getId();
                                                    C7414b c7414b10 = c7629w2.f31992i;
                                                    c7611n2.f31892e = c7629w2;
                                                    c7611n2.f31893f = bArr;
                                                    c7611n2.f31897s = publicMetadata;
                                                    c7611n2.f31884H = c7414b10;
                                                    c7611n2.f31887Q = j16;
                                                    c7611n2.f31889X = id2;
                                                    c7611n2.f31896j2 = 8;
                                                    objMo14314a = c7414b10.mo14314a(c7611n2);
                                                    r11 = c7414b10;
                                                    if (objMo14314a != enumC9174a) {
                                                        C4208e c4208e1118 = c7629w2.f31987d;
                                                        c7611n2.f31892e = c7629w2;
                                                        c7611n2.f31893f = bArr;
                                                        c7611n2.f31897s = publicMetadata;
                                                        c7611n2.f31884H = r11;
                                                        c7611n2.f31887Q = j16;
                                                        c7611n2.f31889X = id2;
                                                        c7611n2.f31896j2 = 9;
                                                        objM11656K = c4208e1118.m11656K(id2, c7611n2);
                                                        if (objM11656K != enumC9174a) {
                                                            c7629w4 = c7629w2;
                                                            PublicMetadata publicMetadata18 = publicMetadata;
                                                            r12 = r11;
                                                            j17 = id2;
                                                            objM11601G3 = objM11656K;
                                                            bArr2 = bArr;
                                                            publicMetadata2 = publicMetadata18;
                                                            oTTModel = (OTTModel) objM11601G3;
                                                            if (oTTModel != null) {
                                                                c4208e = c7629w4.f31987d;
                                                                id3 = oTTModel.getId();
                                                                c7611n2.f31892e = c7629w4;
                                                                c7611n2.f31893f = bArr2;
                                                                c7611n2.f31897s = publicMetadata2;
                                                                c7611n2.f31884H = r12;
                                                                c7611n2.f31885L = oTTModel;
                                                                c7611n2.f31887Q = j16;
                                                                c7611n2.f31889X = j17;
                                                                c7611n2.f31896j2 = 10;
                                                                if (c4208e.m11677x(id3, c7611n2) != enumC9174a) {
                                                                    bArr3 = bArr2;
                                                                    oTTModel2 = oTTModel;
                                                                    r13 = r12;
                                                                }
                                                            } else {
                                                                bArr3 = bArr2;
                                                                oTTModel2 = null;
                                                                r13 = r12;
                                                            }
                                                            r13.mo14315d(null);
                                                            if (oTTModel2 == null) {
                                                                AbstractC4012c.m11453e("AuthRepositoryImpl", "OTT entry not found. Reissuing OTTs.");
                                                                c7611n2.f31892e = c7629w4;
                                                                c7611n2.f31893f = bArr3;
                                                                c7611n2.f31897s = publicMetadata2;
                                                                c7611n2.f31884H = null;
                                                                c7611n2.f31885L = null;
                                                                c7611n2.f31887Q = j16;
                                                                c7611n2.f31889X = j17;
                                                                c7611n2.f31896j2 = 11;
                                                                if (c7629w4.m16150f(true, true, c7611n2) != enumC9174a) {
                                                                    publicMetadata3 = publicMetadata2;
                                                                    bArr4 = bArr3;
                                                                    c7629w5 = c7629w4;
                                                                    mutex3 = c7629w5.f31992i;
                                                                    c7611n2.f31892e = c7629w5;
                                                                    c7611n2.f31893f = bArr4;
                                                                    c7611n2.f31897s = publicMetadata3;
                                                                    c7611n2.f31884H = mutex3;
                                                                    c7611n2.f31887Q = j16;
                                                                    c7611n2.f31889X = j17;
                                                                    c7611n2.f31896j2 = 12;
                                                                    if (mutex3.mo14314a(c7611n2) != enumC9174a) {
                                                                        r1 = mutex3;
                                                                        C4208e c4208e1119 = c7629w5.f31987d;
                                                                        c7611n2.f31892e = c7629w5;
                                                                        c7611n2.f31893f = bArr4;
                                                                        c7611n2.f31897s = publicMetadata3;
                                                                        c7611n2.f31884H = r1;
                                                                        c7611n2.f31887Q = j16;
                                                                        c7611n2.f31889X = j17;
                                                                        c7611n2.f31896j2 = 13;
                                                                        objM11656K2 = c4208e1119.m11656K(j17, c7611n2);
                                                                        if (objM11656K2 != enumC9174a) {
                                                                            c7629w4 = c7629w5;
                                                                            bArr3 = bArr4;
                                                                            publicMetadata2 = publicMetadata3;
                                                                            r5 = r1;
                                                                            objM11601G3 = objM11656K2;
                                                                            oTTModel2 = (OTTModel) objM11601G3;
                                                                            if (oTTModel2 != null) {
                                                                                C4208e c4208e11110 = c7629w4.f31987d;
                                                                                long id13 = oTTModel2.getId();
                                                                                c7611n2.f31892e = c7629w4;
                                                                                c7611n2.f31893f = bArr3;
                                                                                c7611n2.f31897s = publicMetadata2;
                                                                                c7611n2.f31884H = r5;
                                                                                c7611n2.f31885L = oTTModel2;
                                                                                c7611n2.f31887Q = j16;
                                                                                c7611n2.f31889X = j17;
                                                                                c7611n2.f31896j2 = 14;
                                                                                r5 = r5;
                                                                                break;
                                                                            }
                                                                            throw new C8249h("OTT entry not found after issuance", 800300, null, 4);
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                str = "AuthRepositoryImpl";
                                                                j18 = j16;
                                                                c7629w6 = c7629w4;
                                                                bArrM21878a = AbstractC12345cd.m21878a(oTTModel2.getOtt());
                                                                bArrM21878a2 = AbstractC12345cd.m21878a(oTTModel2.getOttSalt());
                                                                publicMetadata4 = oTTModel2.getPublicMetadata();
                                                                C4208e c4208e11111 = c7629w6.f31987d;
                                                                c7611n2.f31892e = c7629w6;
                                                                c7611n2.f31893f = bArr3;
                                                                c7611n2.f31897s = publicMetadata2;
                                                                c7611n2.f31884H = bArrM21878a;
                                                                c7611n2.f31885L = bArrM21878a2;
                                                                c7611n2.f31886M = publicMetadata4;
                                                                c7611n2.f31887Q = j18;
                                                                c7611n2.f31889X = j17;
                                                                c7611n2.f31896j2 = 15;
                                                                objM11652F = c4208e11111.m11652F(j17, c7611n2);
                                                                if (objM11652F != enumC9174a) {
                                                                    byte[] bArr1112 = bArr3;
                                                                    bArr5 = bArrM21878a;
                                                                    objM11601G3 = objM11652F;
                                                                    publicMetadata5 = publicMetadata2;
                                                                    bArr6 = bArr1112;
                                                                    bArr7 = bArrM21878a2;
                                                                    j19 = j18;
                                                                    j21 = j17;
                                                                    c7629w7 = c7629w6;
                                                                    iIntValue = ((Number) objM11601G3).intValue();
                                                                    C12069i c12069i10 = AbstractC12075o.f45965a;
                                                                    if (iIntValue < 3) {
                                                                        i14 = 1;
                                                                    } else {
                                                                        i14 = 0;
                                                                    }
                                                                    if (i14 == 0) {
                                                                        c7611n2.f31892e = c7629w7;
                                                                        c7611n2.f31893f = bArr6;
                                                                        c7611n2.f31897s = publicMetadata5;
                                                                        c7611n2.f31884H = bArr5;
                                                                        c7611n2.f31885L = bArr7;
                                                                        c7611n2.f31886M = publicMetadata4;
                                                                        c7611n2.f31890Y = iIntValue;
                                                                        c7611n2.f31891Z = 3;
                                                                        c7611n2.f31888V1 = i14;
                                                                        c7611n2.f31896j2 = 16;
                                                                        objM16147c = c7629w7.m16147c(j21, j19, c7611n2);
                                                                        if (objM16147c != enumC9174a) {
                                                                            c7629w8 = c7629w7;
                                                                            bArr8 = bArr5;
                                                                            bArr9 = bArr7;
                                                                            i15 = 3;
                                                                            i16 = iIntValue;
                                                                            objM11601G3 = objM16147c;
                                                                            publicMetadata6 = publicMetadata5;
                                                                            bArr10 = bArr6;
                                                                            publicMetadata7 = publicMetadata4;
                                                                            i17 = i14;
                                                                            if (((Boolean) objM11601G3).booleanValue()) {
                                                                                byte[] bArr1113 = bArr8;
                                                                                bArr13 = bArr9;
                                                                                bArr12 = bArr1113;
                                                                                i14 = i17;
                                                                                publicMetadata8 = publicMetadata7;
                                                                                bArr11 = bArr10;
                                                                                z11 = true;
                                                                            } else {
                                                                                i14 = i17;
                                                                                iIntValue = i16;
                                                                                publicMetadata4 = publicMetadata7;
                                                                                c7629w7 = c7629w8;
                                                                                publicMetadata5 = publicMetadata6;
                                                                                bArr6 = bArr10;
                                                                                bArr7 = bArr9;
                                                                                bArr5 = bArr8;
                                                                            }
                                                                            if (i14 == 0) {
                                                                                if (i14 != 0) {
                                                                                    strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                                } else {
                                                                                    strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                                }
                                                                                AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                                c5518c = c7629w8.f31995l;
                                                                                guard = c7629w8.f31996m;
                                                                                continuation2 = null;
                                                                                c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                                AbstractC6405j.m14278f(c5518c, "<this>");
                                                                                AbstractC6405j.m14278f(guard, "guard");
                                                                                if (guard.compareAndSet(false, true)) {
                                                                                    AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                                }
                                                                            } else {
                                                                                if (i14 != 0) {
                                                                                    strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                                } else {
                                                                                    strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                                }
                                                                                AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                                c5518c = c7629w8.f31995l;
                                                                                guard = c7629w8.f31996m;
                                                                                continuation2 = null;
                                                                                c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                                AbstractC6405j.m14278f(c5518c, "<this>");
                                                                                AbstractC6405j.m14278f(guard, "guard");
                                                                                if (guard.compareAndSet(false, true)) {
                                                                                    AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                                }
                                                                            }
                                                                            AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                                                            return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                                                        }
                                                                    } else {
                                                                        i15 = 3;
                                                                    }
                                                                    c7629w8 = c7629w7;
                                                                    bArr11 = bArr6;
                                                                    bArr12 = bArr5;
                                                                    bArr13 = bArr7;
                                                                    i16 = iIntValue;
                                                                    publicMetadata6 = publicMetadata5;
                                                                    publicMetadata8 = publicMetadata4;
                                                                    z11 = false;
                                                                    if (i14 == 0) {
                                                                        if (i14 != 0) {
                                                                            strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                        } else {
                                                                            strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                        }
                                                                        AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                        c5518c = c7629w8.f31995l;
                                                                        guard = c7629w8.f31996m;
                                                                        continuation2 = null;
                                                                        c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                        AbstractC6405j.m14278f(c5518c, "<this>");
                                                                        AbstractC6405j.m14278f(guard, "guard");
                                                                        if (guard.compareAndSet(false, true)) {
                                                                            AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                        }
                                                                    } else {
                                                                        if (i14 != 0) {
                                                                            strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                        } else {
                                                                            strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                        }
                                                                        AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                        c5518c = c7629w8.f31995l;
                                                                        guard = c7629w8.f31996m;
                                                                        continuation2 = null;
                                                                        c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                        AbstractC6405j.m14278f(c5518c, "<this>");
                                                                        AbstractC6405j.m14278f(guard, "guard");
                                                                        if (guard.compareAndSet(false, true)) {
                                                                            AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                        }
                                                                    }
                                                                    AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                                                    return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                z9 = false;
                                if (lTTModel3 == null) {
                                }
                                mutex = c7629w2.f31994k;
                                c7611n2.f31892e = c7629w2;
                                c7611n2.f31893f = mutex;
                                c7611n2.f31897s = null;
                                c7611n2.f31887Q = j14;
                                c7611n2.f31896j2 = 4;
                                if (mutex.mo14314a(c7611n2) != enumC9174a) {
                                    j15 = j14;
                                    mutex2 = mutex;
                                    C4206c c4206c19 = c7629w2.f31986c;
                                    c7611n2.f31892e = c7629w2;
                                    c7611n2.f31893f = mutex2;
                                    c7611n2.f31887Q = j15;
                                    c7611n2.f31896j2 = 5;
                                    objM11601G = c4206c19.m11601G(c7611n2);
                                    if (objM11601G != enumC9174a) {
                                        C7629w c7629w18 = c7629w2;
                                        obj = objM11601G;
                                        c7629w3 = c7629w18;
                                        lTTModel4 = (LTTModel) obj;
                                        if (lTTModel4 != null) {
                                            ttlInSeconds2 = lTTModel4.getTtlInSeconds();
                                        } else {
                                            ttlInSeconds2 = null;
                                        }
                                        if (lTTModel4 != null) {
                                        }
                                        AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT not found or expired. Replacing LTT/FPT/OTT chain.");
                                        c7611n2.f31892e = c7629w3;
                                        c7611n2.f31893f = mutex2;
                                        c7611n2.f31887Q = j15;
                                        c7611n2.f31896j2 = 6;
                                        c7629w3.getClass();
                                        AbstractC4012c.m11453e("AuthRepositoryImpl", "Authenticating LTT clearExisting: true");
                                        objM16149e = c7629w3.m16149e(true, c7611n2);
                                        if (objM16149e == enumC9174a) {
                                            if (!((Boolean) objM16149e).booleanValue()) {
                                                throw new C8245d("LTT authentication failed.", 800101, 0);
                                            }
                                            AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT authentication successful. Proceeding to OTT issuance.");
                                            c7629w2 = c7629w3;
                                            long j211 = j15;
                                            continuation = null;
                                            mutex2.mo14315d(null);
                                            j14 = j211;
                                            C4206c c4206c110 = c7629w2.f31986c;
                                            c7611n2.f31892e = c7629w2;
                                            c7611n2.f31893f = continuation;
                                            c7611n2.f31897s = continuation;
                                            c7611n2.f31887Q = j14;
                                            c7611n2.f31896j2 = 7;
                                            objM11601G2 = c4206c110.m11601G(c7611n2);
                                            if (objM11601G2 != enumC9174a) {
                                                j16 = j14;
                                                lTTModel5 = (LTTModel) objM11601G2;
                                                if (lTTModel5 != null) {
                                                    AbstractC4012c.m11452d("AuthRepositoryImpl", "LTT not found even after successful authentication.", null);
                                                    throw new C8243b("LTT not found post-authentication", 0, 6);
                                                }
                                                hex = lTTModel5.getLtt();
                                                AbstractC6405j.m14278f(hex, "hex");
                                                if (hex.length() % 2 == 0) {
                                                    throw new IllegalStateException("Must have an even length");
                                                }
                                                length = hex.length() / 2;
                                                bArr = new byte[length];
                                                i13 = 0;
                                                while (i13 < length) {
                                                    int i212 = i13 + 1;
                                                    bArr[i13] = (byte) Integer.parseInt(hex, i13 * 2, i212 * 2, 16);
                                                    i13 = i212;
                                                }
                                                publicMetadata = lTTModel5.getPublicMetadata();
                                                id2 = lTTModel5.getId();
                                                C7414b c7414b11 = c7629w2.f31992i;
                                                c7611n2.f31892e = c7629w2;
                                                c7611n2.f31893f = bArr;
                                                c7611n2.f31897s = publicMetadata;
                                                c7611n2.f31884H = c7414b11;
                                                c7611n2.f31887Q = j16;
                                                c7611n2.f31889X = id2;
                                                c7611n2.f31896j2 = 8;
                                                objMo14314a = c7414b11.mo14314a(c7611n2);
                                                r11 = c7414b11;
                                                if (objMo14314a != enumC9174a) {
                                                    C4208e c4208e11112 = c7629w2.f31987d;
                                                    c7611n2.f31892e = c7629w2;
                                                    c7611n2.f31893f = bArr;
                                                    c7611n2.f31897s = publicMetadata;
                                                    c7611n2.f31884H = r11;
                                                    c7611n2.f31887Q = j16;
                                                    c7611n2.f31889X = id2;
                                                    c7611n2.f31896j2 = 9;
                                                    objM11656K = c4208e11112.m11656K(id2, c7611n2);
                                                    if (objM11656K != enumC9174a) {
                                                        c7629w4 = c7629w2;
                                                        PublicMetadata publicMetadata19 = publicMetadata;
                                                        r12 = r11;
                                                        j17 = id2;
                                                        objM11601G3 = objM11656K;
                                                        bArr2 = bArr;
                                                        publicMetadata2 = publicMetadata19;
                                                        oTTModel = (OTTModel) objM11601G3;
                                                        if (oTTModel != null) {
                                                            c4208e = c7629w4.f31987d;
                                                            id3 = oTTModel.getId();
                                                            c7611n2.f31892e = c7629w4;
                                                            c7611n2.f31893f = bArr2;
                                                            c7611n2.f31897s = publicMetadata2;
                                                            c7611n2.f31884H = r12;
                                                            c7611n2.f31885L = oTTModel;
                                                            c7611n2.f31887Q = j16;
                                                            c7611n2.f31889X = j17;
                                                            c7611n2.f31896j2 = 10;
                                                            if (c4208e.m11677x(id3, c7611n2) != enumC9174a) {
                                                                bArr3 = bArr2;
                                                                oTTModel2 = oTTModel;
                                                                r13 = r12;
                                                            }
                                                        } else {
                                                            bArr3 = bArr2;
                                                            oTTModel2 = null;
                                                            r13 = r12;
                                                        }
                                                        r13.mo14315d(null);
                                                        if (oTTModel2 == null) {
                                                            AbstractC4012c.m11453e("AuthRepositoryImpl", "OTT entry not found. Reissuing OTTs.");
                                                            c7611n2.f31892e = c7629w4;
                                                            c7611n2.f31893f = bArr3;
                                                            c7611n2.f31897s = publicMetadata2;
                                                            c7611n2.f31884H = null;
                                                            c7611n2.f31885L = null;
                                                            c7611n2.f31887Q = j16;
                                                            c7611n2.f31889X = j17;
                                                            c7611n2.f31896j2 = 11;
                                                            if (c7629w4.m16150f(true, true, c7611n2) != enumC9174a) {
                                                                publicMetadata3 = publicMetadata2;
                                                                bArr4 = bArr3;
                                                                c7629w5 = c7629w4;
                                                                mutex3 = c7629w5.f31992i;
                                                                c7611n2.f31892e = c7629w5;
                                                                c7611n2.f31893f = bArr4;
                                                                c7611n2.f31897s = publicMetadata3;
                                                                c7611n2.f31884H = mutex3;
                                                                c7611n2.f31887Q = j16;
                                                                c7611n2.f31889X = j17;
                                                                c7611n2.f31896j2 = 12;
                                                                if (mutex3.mo14314a(c7611n2) != enumC9174a) {
                                                                    r1 = mutex3;
                                                                    C4208e c4208e11113 = c7629w5.f31987d;
                                                                    c7611n2.f31892e = c7629w5;
                                                                    c7611n2.f31893f = bArr4;
                                                                    c7611n2.f31897s = publicMetadata3;
                                                                    c7611n2.f31884H = r1;
                                                                    c7611n2.f31887Q = j16;
                                                                    c7611n2.f31889X = j17;
                                                                    c7611n2.f31896j2 = 13;
                                                                    objM11656K2 = c4208e11113.m11656K(j17, c7611n2);
                                                                    if (objM11656K2 != enumC9174a) {
                                                                        c7629w4 = c7629w5;
                                                                        bArr3 = bArr4;
                                                                        publicMetadata2 = publicMetadata3;
                                                                        r5 = r1;
                                                                        objM11601G3 = objM11656K2;
                                                                        oTTModel2 = (OTTModel) objM11601G3;
                                                                        if (oTTModel2 != null) {
                                                                            C4208e c4208e11114 = c7629w4.f31987d;
                                                                            long id14 = oTTModel2.getId();
                                                                            c7611n2.f31892e = c7629w4;
                                                                            c7611n2.f31893f = bArr3;
                                                                            c7611n2.f31897s = publicMetadata2;
                                                                            c7611n2.f31884H = r5;
                                                                            c7611n2.f31885L = oTTModel2;
                                                                            c7611n2.f31887Q = j16;
                                                                            c7611n2.f31889X = j17;
                                                                            c7611n2.f31896j2 = 14;
                                                                            r5 = r5;
                                                                            break;
                                                                        }
                                                                        throw new C8249h("OTT entry not found after issuance", 800300, null, 4);
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            str = "AuthRepositoryImpl";
                                                            j18 = j16;
                                                            c7629w6 = c7629w4;
                                                            bArrM21878a = AbstractC12345cd.m21878a(oTTModel2.getOtt());
                                                            bArrM21878a2 = AbstractC12345cd.m21878a(oTTModel2.getOttSalt());
                                                            publicMetadata4 = oTTModel2.getPublicMetadata();
                                                            C4208e c4208e11115 = c7629w6.f31987d;
                                                            c7611n2.f31892e = c7629w6;
                                                            c7611n2.f31893f = bArr3;
                                                            c7611n2.f31897s = publicMetadata2;
                                                            c7611n2.f31884H = bArrM21878a;
                                                            c7611n2.f31885L = bArrM21878a2;
                                                            c7611n2.f31886M = publicMetadata4;
                                                            c7611n2.f31887Q = j18;
                                                            c7611n2.f31889X = j17;
                                                            c7611n2.f31896j2 = 15;
                                                            objM11652F = c4208e11115.m11652F(j17, c7611n2);
                                                            if (objM11652F != enumC9174a) {
                                                                byte[] bArr1114 = bArr3;
                                                                bArr5 = bArrM21878a;
                                                                objM11601G3 = objM11652F;
                                                                publicMetadata5 = publicMetadata2;
                                                                bArr6 = bArr1114;
                                                                bArr7 = bArrM21878a2;
                                                                j19 = j18;
                                                                j21 = j17;
                                                                c7629w7 = c7629w6;
                                                                iIntValue = ((Number) objM11601G3).intValue();
                                                                C12069i c12069i11 = AbstractC12075o.f45965a;
                                                                if (iIntValue < 3) {
                                                                    i14 = 1;
                                                                } else {
                                                                    i14 = 0;
                                                                }
                                                                if (i14 == 0) {
                                                                    c7611n2.f31892e = c7629w7;
                                                                    c7611n2.f31893f = bArr6;
                                                                    c7611n2.f31897s = publicMetadata5;
                                                                    c7611n2.f31884H = bArr5;
                                                                    c7611n2.f31885L = bArr7;
                                                                    c7611n2.f31886M = publicMetadata4;
                                                                    c7611n2.f31890Y = iIntValue;
                                                                    c7611n2.f31891Z = 3;
                                                                    c7611n2.f31888V1 = i14;
                                                                    c7611n2.f31896j2 = 16;
                                                                    objM16147c = c7629w7.m16147c(j21, j19, c7611n2);
                                                                    if (objM16147c != enumC9174a) {
                                                                        c7629w8 = c7629w7;
                                                                        bArr8 = bArr5;
                                                                        bArr9 = bArr7;
                                                                        i15 = 3;
                                                                        i16 = iIntValue;
                                                                        objM11601G3 = objM16147c;
                                                                        publicMetadata6 = publicMetadata5;
                                                                        bArr10 = bArr6;
                                                                        publicMetadata7 = publicMetadata4;
                                                                        i17 = i14;
                                                                        if (((Boolean) objM11601G3).booleanValue()) {
                                                                            byte[] bArr1115 = bArr8;
                                                                            bArr13 = bArr9;
                                                                            bArr12 = bArr1115;
                                                                            i14 = i17;
                                                                            publicMetadata8 = publicMetadata7;
                                                                            bArr11 = bArr10;
                                                                            z11 = true;
                                                                        } else {
                                                                            i14 = i17;
                                                                            iIntValue = i16;
                                                                            publicMetadata4 = publicMetadata7;
                                                                            c7629w7 = c7629w8;
                                                                            publicMetadata5 = publicMetadata6;
                                                                            bArr6 = bArr10;
                                                                            bArr7 = bArr9;
                                                                            bArr5 = bArr8;
                                                                        }
                                                                        if (i14 == 0) {
                                                                            if (i14 != 0) {
                                                                                strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                            } else {
                                                                                strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                            }
                                                                            AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                            c5518c = c7629w8.f31995l;
                                                                            guard = c7629w8.f31996m;
                                                                            continuation2 = null;
                                                                            c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                            AbstractC6405j.m14278f(c5518c, "<this>");
                                                                            AbstractC6405j.m14278f(guard, "guard");
                                                                            if (guard.compareAndSet(false, true)) {
                                                                                AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                            }
                                                                        } else {
                                                                            if (i14 != 0) {
                                                                                strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                            } else {
                                                                                strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                            }
                                                                            AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                            c5518c = c7629w8.f31995l;
                                                                            guard = c7629w8.f31996m;
                                                                            continuation2 = null;
                                                                            c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                            AbstractC6405j.m14278f(c5518c, "<this>");
                                                                            AbstractC6405j.m14278f(guard, "guard");
                                                                            if (guard.compareAndSet(false, true)) {
                                                                                AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                            }
                                                                        }
                                                                        AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                                                        return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                                                    }
                                                                } else {
                                                                    i15 = 3;
                                                                }
                                                                c7629w8 = c7629w7;
                                                                bArr11 = bArr6;
                                                                bArr12 = bArr5;
                                                                bArr13 = bArr7;
                                                                i16 = iIntValue;
                                                                publicMetadata6 = publicMetadata5;
                                                                publicMetadata8 = publicMetadata4;
                                                                z11 = false;
                                                                if (i14 == 0) {
                                                                    if (i14 != 0) {
                                                                        strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                    } else {
                                                                        strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                    }
                                                                    AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                    c5518c = c7629w8.f31995l;
                                                                    guard = c7629w8.f31996m;
                                                                    continuation2 = null;
                                                                    c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                    AbstractC6405j.m14278f(c5518c, "<this>");
                                                                    AbstractC6405j.m14278f(guard, "guard");
                                                                    if (guard.compareAndSet(false, true)) {
                                                                        AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                    }
                                                                } else {
                                                                    if (i14 != 0) {
                                                                        strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                    } else {
                                                                        strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                    }
                                                                    AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                    c5518c = c7629w8.f31995l;
                                                                    guard = c7629w8.f31996m;
                                                                    continuation2 = null;
                                                                    c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                    AbstractC6405j.m14278f(c5518c, "<this>");
                                                                    AbstractC6405j.m14278f(guard, "guard");
                                                                    if (guard.compareAndSet(false, true)) {
                                                                        AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                    }
                                                                }
                                                                AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                                                return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            return enumC9174a;
                        case 3:
                            long j31 = c7611n2.f31889X;
                            i12 = c7611n2.f31890Y;
                            long j32 = c7611n2.f31887Q;
                            Long l12 = (Long) c7611n2.f31897s;
                            LTTModel lTTModel6 = (LTTModel) c7611n2.f31893f;
                            C7629w c7629w19 = c7611n2.f31892e;
                            AbstractC11267qe.m20542b(objM11601G3);
                            j12 = j31;
                            j11 = j32;
                            lTTModel3 = lTTModel6;
                            l11 = l12;
                            c7629w2 = c7629w19;
                            tokenValidationPolicyModel2 = (TokenValidationPolicyModel) objM11601G3;
                            ProactiveRenewalPolicy proactiveRenewalPolicy4 = ProactiveRenewalPolicy.INSTANCE;
                            if (tokenValidationPolicyModel2 != null) {
                                validitySeconds2 = tokenValidationPolicyModel2.getValiditySeconds();
                            } else {
                                validitySeconds2 = 0;
                            }
                            if (tokenValidationPolicyModel2 != null) {
                                RenewalWindow.INSTANCE.getClass();
                                renewalWindow = RenewalWindow.DISABLED;
                            } else {
                                RenewalWindow.INSTANCE.getClass();
                                renewalWindow = RenewalWindow.DISABLED;
                            }
                            jitterSeed = c7629w2.m16151g();
                            proactiveRenewalPolicy4.getClass();
                            AbstractC6405j.m14278f(renewalWindow, "renewalWindow");
                            AbstractC6405j.m14278f(jitterSeed, "jitterSeed");
                            if (l11 != null) {
                                if (l11.longValue() - j11 > 0) {
                                    j13 = j12;
                                    j14 = j11;
                                    if (j14 >= ProactiveRenewalPolicy.m10262a(l11.longValue(), j12, j11, validitySeconds2, renewalWindow, jitterSeed, ProactiveRenewalPolicy.TOKEN_LTT)) {
                                    }
                                    if (lTTModel3 == null) {
                                    }
                                    mutex = c7629w2.f31994k;
                                    c7611n2.f31892e = c7629w2;
                                    c7611n2.f31893f = mutex;
                                    c7611n2.f31897s = null;
                                    c7611n2.f31887Q = j14;
                                    c7611n2.f31896j2 = 4;
                                    if (mutex.mo14314a(c7611n2) != enumC9174a) {
                                        j15 = j14;
                                        mutex2 = mutex;
                                        C4206c c4206c111 = c7629w2.f31986c;
                                        c7611n2.f31892e = c7629w2;
                                        c7611n2.f31893f = mutex2;
                                        c7611n2.f31887Q = j15;
                                        c7611n2.f31896j2 = 5;
                                        objM11601G = c4206c111.m11601G(c7611n2);
                                        if (objM11601G != enumC9174a) {
                                            C7629w c7629w110 = c7629w2;
                                            obj = objM11601G;
                                            c7629w3 = c7629w110;
                                            lTTModel4 = (LTTModel) obj;
                                            if (lTTModel4 != null) {
                                                ttlInSeconds2 = lTTModel4.getTtlInSeconds();
                                            } else {
                                                ttlInSeconds2 = null;
                                            }
                                            if (lTTModel4 != null) {
                                            }
                                            AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT not found or expired. Replacing LTT/FPT/OTT chain.");
                                            c7611n2.f31892e = c7629w3;
                                            c7611n2.f31893f = mutex2;
                                            c7611n2.f31887Q = j15;
                                            c7611n2.f31896j2 = 6;
                                            c7629w3.getClass();
                                            AbstractC4012c.m11453e("AuthRepositoryImpl", "Authenticating LTT clearExisting: true");
                                            objM16149e = c7629w3.m16149e(true, c7611n2);
                                            if (objM16149e == enumC9174a) {
                                                if (!((Boolean) objM16149e).booleanValue()) {
                                                    throw new C8245d("LTT authentication failed.", 800101, 0);
                                                }
                                                AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT authentication successful. Proceeding to OTT issuance.");
                                                c7629w2 = c7629w3;
                                                long j212 = j15;
                                                continuation = null;
                                                mutex2.mo14315d(null);
                                                j14 = j212;
                                                C4206c c4206c112 = c7629w2.f31986c;
                                                c7611n2.f31892e = c7629w2;
                                                c7611n2.f31893f = continuation;
                                                c7611n2.f31897s = continuation;
                                                c7611n2.f31887Q = j14;
                                                c7611n2.f31896j2 = 7;
                                                objM11601G2 = c4206c112.m11601G(c7611n2);
                                                if (objM11601G2 != enumC9174a) {
                                                    j16 = j14;
                                                    lTTModel5 = (LTTModel) objM11601G2;
                                                    if (lTTModel5 != null) {
                                                        AbstractC4012c.m11452d("AuthRepositoryImpl", "LTT not found even after successful authentication.", null);
                                                        throw new C8243b("LTT not found post-authentication", 0, 6);
                                                    }
                                                    hex = lTTModel5.getLtt();
                                                    AbstractC6405j.m14278f(hex, "hex");
                                                    if (hex.length() % 2 == 0) {
                                                        throw new IllegalStateException("Must have an even length");
                                                    }
                                                    length = hex.length() / 2;
                                                    bArr = new byte[length];
                                                    i13 = 0;
                                                    while (i13 < length) {
                                                        int i213 = i13 + 1;
                                                        bArr[i13] = (byte) Integer.parseInt(hex, i13 * 2, i213 * 2, 16);
                                                        i13 = i213;
                                                    }
                                                    publicMetadata = lTTModel5.getPublicMetadata();
                                                    id2 = lTTModel5.getId();
                                                    C7414b c7414b12 = c7629w2.f31992i;
                                                    c7611n2.f31892e = c7629w2;
                                                    c7611n2.f31893f = bArr;
                                                    c7611n2.f31897s = publicMetadata;
                                                    c7611n2.f31884H = c7414b12;
                                                    c7611n2.f31887Q = j16;
                                                    c7611n2.f31889X = id2;
                                                    c7611n2.f31896j2 = 8;
                                                    objMo14314a = c7414b12.mo14314a(c7611n2);
                                                    r11 = c7414b12;
                                                    if (objMo14314a != enumC9174a) {
                                                        C4208e c4208e11116 = c7629w2.f31987d;
                                                        c7611n2.f31892e = c7629w2;
                                                        c7611n2.f31893f = bArr;
                                                        c7611n2.f31897s = publicMetadata;
                                                        c7611n2.f31884H = r11;
                                                        c7611n2.f31887Q = j16;
                                                        c7611n2.f31889X = id2;
                                                        c7611n2.f31896j2 = 9;
                                                        objM11656K = c4208e11116.m11656K(id2, c7611n2);
                                                        if (objM11656K != enumC9174a) {
                                                            c7629w4 = c7629w2;
                                                            PublicMetadata publicMetadata110 = publicMetadata;
                                                            r12 = r11;
                                                            j17 = id2;
                                                            objM11601G3 = objM11656K;
                                                            bArr2 = bArr;
                                                            publicMetadata2 = publicMetadata110;
                                                            oTTModel = (OTTModel) objM11601G3;
                                                            if (oTTModel != null) {
                                                                c4208e = c7629w4.f31987d;
                                                                id3 = oTTModel.getId();
                                                                c7611n2.f31892e = c7629w4;
                                                                c7611n2.f31893f = bArr2;
                                                                c7611n2.f31897s = publicMetadata2;
                                                                c7611n2.f31884H = r12;
                                                                c7611n2.f31885L = oTTModel;
                                                                c7611n2.f31887Q = j16;
                                                                c7611n2.f31889X = j17;
                                                                c7611n2.f31896j2 = 10;
                                                                if (c4208e.m11677x(id3, c7611n2) != enumC9174a) {
                                                                    bArr3 = bArr2;
                                                                    oTTModel2 = oTTModel;
                                                                    r13 = r12;
                                                                }
                                                            } else {
                                                                bArr3 = bArr2;
                                                                oTTModel2 = null;
                                                                r13 = r12;
                                                            }
                                                            r13.mo14315d(null);
                                                            if (oTTModel2 == null) {
                                                                AbstractC4012c.m11453e("AuthRepositoryImpl", "OTT entry not found. Reissuing OTTs.");
                                                                c7611n2.f31892e = c7629w4;
                                                                c7611n2.f31893f = bArr3;
                                                                c7611n2.f31897s = publicMetadata2;
                                                                c7611n2.f31884H = null;
                                                                c7611n2.f31885L = null;
                                                                c7611n2.f31887Q = j16;
                                                                c7611n2.f31889X = j17;
                                                                c7611n2.f31896j2 = 11;
                                                                if (c7629w4.m16150f(true, true, c7611n2) != enumC9174a) {
                                                                    publicMetadata3 = publicMetadata2;
                                                                    bArr4 = bArr3;
                                                                    c7629w5 = c7629w4;
                                                                    mutex3 = c7629w5.f31992i;
                                                                    c7611n2.f31892e = c7629w5;
                                                                    c7611n2.f31893f = bArr4;
                                                                    c7611n2.f31897s = publicMetadata3;
                                                                    c7611n2.f31884H = mutex3;
                                                                    c7611n2.f31887Q = j16;
                                                                    c7611n2.f31889X = j17;
                                                                    c7611n2.f31896j2 = 12;
                                                                    if (mutex3.mo14314a(c7611n2) != enumC9174a) {
                                                                        r1 = mutex3;
                                                                        C4208e c4208e11117 = c7629w5.f31987d;
                                                                        c7611n2.f31892e = c7629w5;
                                                                        c7611n2.f31893f = bArr4;
                                                                        c7611n2.f31897s = publicMetadata3;
                                                                        c7611n2.f31884H = r1;
                                                                        c7611n2.f31887Q = j16;
                                                                        c7611n2.f31889X = j17;
                                                                        c7611n2.f31896j2 = 13;
                                                                        objM11656K2 = c4208e11117.m11656K(j17, c7611n2);
                                                                        if (objM11656K2 != enumC9174a) {
                                                                            c7629w4 = c7629w5;
                                                                            bArr3 = bArr4;
                                                                            publicMetadata2 = publicMetadata3;
                                                                            r5 = r1;
                                                                            objM11601G3 = objM11656K2;
                                                                            oTTModel2 = (OTTModel) objM11601G3;
                                                                            if (oTTModel2 != null) {
                                                                                C4208e c4208e11118 = c7629w4.f31987d;
                                                                                long id15 = oTTModel2.getId();
                                                                                c7611n2.f31892e = c7629w4;
                                                                                c7611n2.f31893f = bArr3;
                                                                                c7611n2.f31897s = publicMetadata2;
                                                                                c7611n2.f31884H = r5;
                                                                                c7611n2.f31885L = oTTModel2;
                                                                                c7611n2.f31887Q = j16;
                                                                                c7611n2.f31889X = j17;
                                                                                c7611n2.f31896j2 = 14;
                                                                                r5 = r5;
                                                                                break;
                                                                            }
                                                                            throw new C8249h("OTT entry not found after issuance", 800300, null, 4);
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                str = "AuthRepositoryImpl";
                                                                j18 = j16;
                                                                c7629w6 = c7629w4;
                                                                bArrM21878a = AbstractC12345cd.m21878a(oTTModel2.getOtt());
                                                                bArrM21878a2 = AbstractC12345cd.m21878a(oTTModel2.getOttSalt());
                                                                publicMetadata4 = oTTModel2.getPublicMetadata();
                                                                C4208e c4208e11119 = c7629w6.f31987d;
                                                                c7611n2.f31892e = c7629w6;
                                                                c7611n2.f31893f = bArr3;
                                                                c7611n2.f31897s = publicMetadata2;
                                                                c7611n2.f31884H = bArrM21878a;
                                                                c7611n2.f31885L = bArrM21878a2;
                                                                c7611n2.f31886M = publicMetadata4;
                                                                c7611n2.f31887Q = j18;
                                                                c7611n2.f31889X = j17;
                                                                c7611n2.f31896j2 = 15;
                                                                objM11652F = c4208e11119.m11652F(j17, c7611n2);
                                                                if (objM11652F != enumC9174a) {
                                                                    byte[] bArr1116 = bArr3;
                                                                    bArr5 = bArrM21878a;
                                                                    objM11601G3 = objM11652F;
                                                                    publicMetadata5 = publicMetadata2;
                                                                    bArr6 = bArr1116;
                                                                    bArr7 = bArrM21878a2;
                                                                    j19 = j18;
                                                                    j21 = j17;
                                                                    c7629w7 = c7629w6;
                                                                    iIntValue = ((Number) objM11601G3).intValue();
                                                                    C12069i c12069i12 = AbstractC12075o.f45965a;
                                                                    if (iIntValue < 3) {
                                                                        i14 = 1;
                                                                    } else {
                                                                        i14 = 0;
                                                                    }
                                                                    if (i14 == 0) {
                                                                        c7611n2.f31892e = c7629w7;
                                                                        c7611n2.f31893f = bArr6;
                                                                        c7611n2.f31897s = publicMetadata5;
                                                                        c7611n2.f31884H = bArr5;
                                                                        c7611n2.f31885L = bArr7;
                                                                        c7611n2.f31886M = publicMetadata4;
                                                                        c7611n2.f31890Y = iIntValue;
                                                                        c7611n2.f31891Z = 3;
                                                                        c7611n2.f31888V1 = i14;
                                                                        c7611n2.f31896j2 = 16;
                                                                        objM16147c = c7629w7.m16147c(j21, j19, c7611n2);
                                                                        if (objM16147c != enumC9174a) {
                                                                            c7629w8 = c7629w7;
                                                                            bArr8 = bArr5;
                                                                            bArr9 = bArr7;
                                                                            i15 = 3;
                                                                            i16 = iIntValue;
                                                                            objM11601G3 = objM16147c;
                                                                            publicMetadata6 = publicMetadata5;
                                                                            bArr10 = bArr6;
                                                                            publicMetadata7 = publicMetadata4;
                                                                            i17 = i14;
                                                                            if (((Boolean) objM11601G3).booleanValue()) {
                                                                                byte[] bArr1117 = bArr8;
                                                                                bArr13 = bArr9;
                                                                                bArr12 = bArr1117;
                                                                                i14 = i17;
                                                                                publicMetadata8 = publicMetadata7;
                                                                                bArr11 = bArr10;
                                                                                z11 = true;
                                                                            } else {
                                                                                i14 = i17;
                                                                                iIntValue = i16;
                                                                                publicMetadata4 = publicMetadata7;
                                                                                c7629w7 = c7629w8;
                                                                                publicMetadata5 = publicMetadata6;
                                                                                bArr6 = bArr10;
                                                                                bArr7 = bArr9;
                                                                                bArr5 = bArr8;
                                                                            }
                                                                            if (i14 == 0) {
                                                                                if (i14 != 0) {
                                                                                    strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                                } else {
                                                                                    strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                                }
                                                                                AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                                c5518c = c7629w8.f31995l;
                                                                                guard = c7629w8.f31996m;
                                                                                continuation2 = null;
                                                                                c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                                AbstractC6405j.m14278f(c5518c, "<this>");
                                                                                AbstractC6405j.m14278f(guard, "guard");
                                                                                if (guard.compareAndSet(false, true)) {
                                                                                    AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                                }
                                                                            } else {
                                                                                if (i14 != 0) {
                                                                                    strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                                } else {
                                                                                    strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                                }
                                                                                AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                                c5518c = c7629w8.f31995l;
                                                                                guard = c7629w8.f31996m;
                                                                                continuation2 = null;
                                                                                c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                                AbstractC6405j.m14278f(c5518c, "<this>");
                                                                                AbstractC6405j.m14278f(guard, "guard");
                                                                                if (guard.compareAndSet(false, true)) {
                                                                                    AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                                }
                                                                            }
                                                                            AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                                                            return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                                                        }
                                                                    } else {
                                                                        i15 = 3;
                                                                    }
                                                                    c7629w8 = c7629w7;
                                                                    bArr11 = bArr6;
                                                                    bArr12 = bArr5;
                                                                    bArr13 = bArr7;
                                                                    i16 = iIntValue;
                                                                    publicMetadata6 = publicMetadata5;
                                                                    publicMetadata8 = publicMetadata4;
                                                                    z11 = false;
                                                                    if (i14 == 0) {
                                                                        if (i14 != 0) {
                                                                            strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                        } else {
                                                                            strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                        }
                                                                        AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                        c5518c = c7629w8.f31995l;
                                                                        guard = c7629w8.f31996m;
                                                                        continuation2 = null;
                                                                        c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                        AbstractC6405j.m14278f(c5518c, "<this>");
                                                                        AbstractC6405j.m14278f(guard, "guard");
                                                                        if (guard.compareAndSet(false, true)) {
                                                                            AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                        }
                                                                    } else {
                                                                        if (i14 != 0) {
                                                                            strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                        } else {
                                                                            strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                        }
                                                                        AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                        c5518c = c7629w8.f31995l;
                                                                        guard = c7629w8.f31996m;
                                                                        continuation2 = null;
                                                                        c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                        AbstractC6405j.m14278f(c5518c, "<this>");
                                                                        AbstractC6405j.m14278f(guard, "guard");
                                                                        if (guard.compareAndSet(false, true)) {
                                                                            AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                        }
                                                                    }
                                                                    AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                                                    return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    return enumC9174a;
                                }
                                j13 = j12;
                                j14 = j11;
                                z9 = true;
                                if (lTTModel3 == null) {
                                }
                                mutex = c7629w2.f31994k;
                                c7611n2.f31892e = c7629w2;
                                c7611n2.f31893f = mutex;
                                c7611n2.f31897s = null;
                                c7611n2.f31887Q = j14;
                                c7611n2.f31896j2 = 4;
                                if (mutex.mo14314a(c7611n2) != enumC9174a) {
                                    j15 = j14;
                                    mutex2 = mutex;
                                    C4206c c4206c113 = c7629w2.f31986c;
                                    c7611n2.f31892e = c7629w2;
                                    c7611n2.f31893f = mutex2;
                                    c7611n2.f31887Q = j15;
                                    c7611n2.f31896j2 = 5;
                                    objM11601G = c4206c113.m11601G(c7611n2);
                                    if (objM11601G != enumC9174a) {
                                        C7629w c7629w111 = c7629w2;
                                        obj = objM11601G;
                                        c7629w3 = c7629w111;
                                        lTTModel4 = (LTTModel) obj;
                                        if (lTTModel4 != null) {
                                            ttlInSeconds2 = lTTModel4.getTtlInSeconds();
                                        } else {
                                            ttlInSeconds2 = null;
                                        }
                                        if (lTTModel4 != null) {
                                        }
                                        AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT not found or expired. Replacing LTT/FPT/OTT chain.");
                                        c7611n2.f31892e = c7629w3;
                                        c7611n2.f31893f = mutex2;
                                        c7611n2.f31887Q = j15;
                                        c7611n2.f31896j2 = 6;
                                        c7629w3.getClass();
                                        AbstractC4012c.m11453e("AuthRepositoryImpl", "Authenticating LTT clearExisting: true");
                                        objM16149e = c7629w3.m16149e(true, c7611n2);
                                        if (objM16149e == enumC9174a) {
                                            if (!((Boolean) objM16149e).booleanValue()) {
                                                throw new C8245d("LTT authentication failed.", 800101, 0);
                                            }
                                            AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT authentication successful. Proceeding to OTT issuance.");
                                            c7629w2 = c7629w3;
                                            long j213 = j15;
                                            continuation = null;
                                            mutex2.mo14315d(null);
                                            j14 = j213;
                                            C4206c c4206c114 = c7629w2.f31986c;
                                            c7611n2.f31892e = c7629w2;
                                            c7611n2.f31893f = continuation;
                                            c7611n2.f31897s = continuation;
                                            c7611n2.f31887Q = j14;
                                            c7611n2.f31896j2 = 7;
                                            objM11601G2 = c4206c114.m11601G(c7611n2);
                                            if (objM11601G2 != enumC9174a) {
                                                j16 = j14;
                                                lTTModel5 = (LTTModel) objM11601G2;
                                                if (lTTModel5 != null) {
                                                    AbstractC4012c.m11452d("AuthRepositoryImpl", "LTT not found even after successful authentication.", null);
                                                    throw new C8243b("LTT not found post-authentication", 0, 6);
                                                }
                                                hex = lTTModel5.getLtt();
                                                AbstractC6405j.m14278f(hex, "hex");
                                                if (hex.length() % 2 == 0) {
                                                    throw new IllegalStateException("Must have an even length");
                                                }
                                                length = hex.length() / 2;
                                                bArr = new byte[length];
                                                i13 = 0;
                                                while (i13 < length) {
                                                    int i214 = i13 + 1;
                                                    bArr[i13] = (byte) Integer.parseInt(hex, i13 * 2, i214 * 2, 16);
                                                    i13 = i214;
                                                }
                                                publicMetadata = lTTModel5.getPublicMetadata();
                                                id2 = lTTModel5.getId();
                                                C7414b c7414b13 = c7629w2.f31992i;
                                                c7611n2.f31892e = c7629w2;
                                                c7611n2.f31893f = bArr;
                                                c7611n2.f31897s = publicMetadata;
                                                c7611n2.f31884H = c7414b13;
                                                c7611n2.f31887Q = j16;
                                                c7611n2.f31889X = id2;
                                                c7611n2.f31896j2 = 8;
                                                objMo14314a = c7414b13.mo14314a(c7611n2);
                                                r11 = c7414b13;
                                                if (objMo14314a != enumC9174a) {
                                                    C4208e c4208e111110 = c7629w2.f31987d;
                                                    c7611n2.f31892e = c7629w2;
                                                    c7611n2.f31893f = bArr;
                                                    c7611n2.f31897s = publicMetadata;
                                                    c7611n2.f31884H = r11;
                                                    c7611n2.f31887Q = j16;
                                                    c7611n2.f31889X = id2;
                                                    c7611n2.f31896j2 = 9;
                                                    objM11656K = c4208e111110.m11656K(id2, c7611n2);
                                                    if (objM11656K != enumC9174a) {
                                                        c7629w4 = c7629w2;
                                                        PublicMetadata publicMetadata111 = publicMetadata;
                                                        r12 = r11;
                                                        j17 = id2;
                                                        objM11601G3 = objM11656K;
                                                        bArr2 = bArr;
                                                        publicMetadata2 = publicMetadata111;
                                                        oTTModel = (OTTModel) objM11601G3;
                                                        if (oTTModel != null) {
                                                            c4208e = c7629w4.f31987d;
                                                            id3 = oTTModel.getId();
                                                            c7611n2.f31892e = c7629w4;
                                                            c7611n2.f31893f = bArr2;
                                                            c7611n2.f31897s = publicMetadata2;
                                                            c7611n2.f31884H = r12;
                                                            c7611n2.f31885L = oTTModel;
                                                            c7611n2.f31887Q = j16;
                                                            c7611n2.f31889X = j17;
                                                            c7611n2.f31896j2 = 10;
                                                            if (c4208e.m11677x(id3, c7611n2) != enumC9174a) {
                                                                bArr3 = bArr2;
                                                                oTTModel2 = oTTModel;
                                                                r13 = r12;
                                                            }
                                                        } else {
                                                            bArr3 = bArr2;
                                                            oTTModel2 = null;
                                                            r13 = r12;
                                                        }
                                                        r13.mo14315d(null);
                                                        if (oTTModel2 == null) {
                                                            AbstractC4012c.m11453e("AuthRepositoryImpl", "OTT entry not found. Reissuing OTTs.");
                                                            c7611n2.f31892e = c7629w4;
                                                            c7611n2.f31893f = bArr3;
                                                            c7611n2.f31897s = publicMetadata2;
                                                            c7611n2.f31884H = null;
                                                            c7611n2.f31885L = null;
                                                            c7611n2.f31887Q = j16;
                                                            c7611n2.f31889X = j17;
                                                            c7611n2.f31896j2 = 11;
                                                            if (c7629w4.m16150f(true, true, c7611n2) != enumC9174a) {
                                                                publicMetadata3 = publicMetadata2;
                                                                bArr4 = bArr3;
                                                                c7629w5 = c7629w4;
                                                                mutex3 = c7629w5.f31992i;
                                                                c7611n2.f31892e = c7629w5;
                                                                c7611n2.f31893f = bArr4;
                                                                c7611n2.f31897s = publicMetadata3;
                                                                c7611n2.f31884H = mutex3;
                                                                c7611n2.f31887Q = j16;
                                                                c7611n2.f31889X = j17;
                                                                c7611n2.f31896j2 = 12;
                                                                if (mutex3.mo14314a(c7611n2) != enumC9174a) {
                                                                    r1 = mutex3;
                                                                    C4208e c4208e111111 = c7629w5.f31987d;
                                                                    c7611n2.f31892e = c7629w5;
                                                                    c7611n2.f31893f = bArr4;
                                                                    c7611n2.f31897s = publicMetadata3;
                                                                    c7611n2.f31884H = r1;
                                                                    c7611n2.f31887Q = j16;
                                                                    c7611n2.f31889X = j17;
                                                                    c7611n2.f31896j2 = 13;
                                                                    objM11656K2 = c4208e111111.m11656K(j17, c7611n2);
                                                                    if (objM11656K2 != enumC9174a) {
                                                                        c7629w4 = c7629w5;
                                                                        bArr3 = bArr4;
                                                                        publicMetadata2 = publicMetadata3;
                                                                        r5 = r1;
                                                                        objM11601G3 = objM11656K2;
                                                                        oTTModel2 = (OTTModel) objM11601G3;
                                                                        if (oTTModel2 != null) {
                                                                            C4208e c4208e111112 = c7629w4.f31987d;
                                                                            long id16 = oTTModel2.getId();
                                                                            c7611n2.f31892e = c7629w4;
                                                                            c7611n2.f31893f = bArr3;
                                                                            c7611n2.f31897s = publicMetadata2;
                                                                            c7611n2.f31884H = r5;
                                                                            c7611n2.f31885L = oTTModel2;
                                                                            c7611n2.f31887Q = j16;
                                                                            c7611n2.f31889X = j17;
                                                                            c7611n2.f31896j2 = 14;
                                                                            r5 = r5;
                                                                            break;
                                                                        }
                                                                        throw new C8249h("OTT entry not found after issuance", 800300, null, 4);
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            str = "AuthRepositoryImpl";
                                                            j18 = j16;
                                                            c7629w6 = c7629w4;
                                                            bArrM21878a = AbstractC12345cd.m21878a(oTTModel2.getOtt());
                                                            bArrM21878a2 = AbstractC12345cd.m21878a(oTTModel2.getOttSalt());
                                                            publicMetadata4 = oTTModel2.getPublicMetadata();
                                                            C4208e c4208e111113 = c7629w6.f31987d;
                                                            c7611n2.f31892e = c7629w6;
                                                            c7611n2.f31893f = bArr3;
                                                            c7611n2.f31897s = publicMetadata2;
                                                            c7611n2.f31884H = bArrM21878a;
                                                            c7611n2.f31885L = bArrM21878a2;
                                                            c7611n2.f31886M = publicMetadata4;
                                                            c7611n2.f31887Q = j18;
                                                            c7611n2.f31889X = j17;
                                                            c7611n2.f31896j2 = 15;
                                                            objM11652F = c4208e111113.m11652F(j17, c7611n2);
                                                            if (objM11652F != enumC9174a) {
                                                                byte[] bArr1118 = bArr3;
                                                                bArr5 = bArrM21878a;
                                                                objM11601G3 = objM11652F;
                                                                publicMetadata5 = publicMetadata2;
                                                                bArr6 = bArr1118;
                                                                bArr7 = bArrM21878a2;
                                                                j19 = j18;
                                                                j21 = j17;
                                                                c7629w7 = c7629w6;
                                                                iIntValue = ((Number) objM11601G3).intValue();
                                                                C12069i c12069i13 = AbstractC12075o.f45965a;
                                                                if (iIntValue < 3) {
                                                                    i14 = 1;
                                                                } else {
                                                                    i14 = 0;
                                                                }
                                                                if (i14 == 0) {
                                                                    c7611n2.f31892e = c7629w7;
                                                                    c7611n2.f31893f = bArr6;
                                                                    c7611n2.f31897s = publicMetadata5;
                                                                    c7611n2.f31884H = bArr5;
                                                                    c7611n2.f31885L = bArr7;
                                                                    c7611n2.f31886M = publicMetadata4;
                                                                    c7611n2.f31890Y = iIntValue;
                                                                    c7611n2.f31891Z = 3;
                                                                    c7611n2.f31888V1 = i14;
                                                                    c7611n2.f31896j2 = 16;
                                                                    objM16147c = c7629w7.m16147c(j21, j19, c7611n2);
                                                                    if (objM16147c != enumC9174a) {
                                                                        c7629w8 = c7629w7;
                                                                        bArr8 = bArr5;
                                                                        bArr9 = bArr7;
                                                                        i15 = 3;
                                                                        i16 = iIntValue;
                                                                        objM11601G3 = objM16147c;
                                                                        publicMetadata6 = publicMetadata5;
                                                                        bArr10 = bArr6;
                                                                        publicMetadata7 = publicMetadata4;
                                                                        i17 = i14;
                                                                        if (((Boolean) objM11601G3).booleanValue()) {
                                                                            byte[] bArr1119 = bArr8;
                                                                            bArr13 = bArr9;
                                                                            bArr12 = bArr1119;
                                                                            i14 = i17;
                                                                            publicMetadata8 = publicMetadata7;
                                                                            bArr11 = bArr10;
                                                                            z11 = true;
                                                                        } else {
                                                                            i14 = i17;
                                                                            iIntValue = i16;
                                                                            publicMetadata4 = publicMetadata7;
                                                                            c7629w7 = c7629w8;
                                                                            publicMetadata5 = publicMetadata6;
                                                                            bArr6 = bArr10;
                                                                            bArr7 = bArr9;
                                                                            bArr5 = bArr8;
                                                                        }
                                                                        if (i14 == 0) {
                                                                            if (i14 != 0) {
                                                                                strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                            } else {
                                                                                strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                            }
                                                                            AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                            c5518c = c7629w8.f31995l;
                                                                            guard = c7629w8.f31996m;
                                                                            continuation2 = null;
                                                                            c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                            AbstractC6405j.m14278f(c5518c, "<this>");
                                                                            AbstractC6405j.m14278f(guard, "guard");
                                                                            if (guard.compareAndSet(false, true)) {
                                                                                AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                            }
                                                                        } else {
                                                                            if (i14 != 0) {
                                                                                strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                            } else {
                                                                                strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                            }
                                                                            AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                            c5518c = c7629w8.f31995l;
                                                                            guard = c7629w8.f31996m;
                                                                            continuation2 = null;
                                                                            c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                            AbstractC6405j.m14278f(c5518c, "<this>");
                                                                            AbstractC6405j.m14278f(guard, "guard");
                                                                            if (guard.compareAndSet(false, true)) {
                                                                                AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                            }
                                                                        }
                                                                        AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                                                        return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                                                    }
                                                                } else {
                                                                    i15 = 3;
                                                                }
                                                                c7629w8 = c7629w7;
                                                                bArr11 = bArr6;
                                                                bArr12 = bArr5;
                                                                bArr13 = bArr7;
                                                                i16 = iIntValue;
                                                                publicMetadata6 = publicMetadata5;
                                                                publicMetadata8 = publicMetadata4;
                                                                z11 = false;
                                                                if (i14 == 0) {
                                                                    if (i14 != 0) {
                                                                        strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                    } else {
                                                                        strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                    }
                                                                    AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                    c5518c = c7629w8.f31995l;
                                                                    guard = c7629w8.f31996m;
                                                                    continuation2 = null;
                                                                    c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                    AbstractC6405j.m14278f(c5518c, "<this>");
                                                                    AbstractC6405j.m14278f(guard, "guard");
                                                                    if (guard.compareAndSet(false, true)) {
                                                                        AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                    }
                                                                } else {
                                                                    if (i14 != 0) {
                                                                        strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                    } else {
                                                                        strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                    }
                                                                    AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                    c5518c = c7629w8.f31995l;
                                                                    guard = c7629w8.f31996m;
                                                                    continuation2 = null;
                                                                    c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                    AbstractC6405j.m14278f(c5518c, "<this>");
                                                                    AbstractC6405j.m14278f(guard, "guard");
                                                                    if (guard.compareAndSet(false, true)) {
                                                                        AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                    }
                                                                }
                                                                AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                                                return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                return enumC9174a;
                            }
                            j13 = j12;
                            j14 = j11;
                            z9 = false;
                            if (lTTModel3 == null) {
                            }
                            mutex = c7629w2.f31994k;
                            c7611n2.f31892e = c7629w2;
                            c7611n2.f31893f = mutex;
                            c7611n2.f31897s = null;
                            c7611n2.f31887Q = j14;
                            c7611n2.f31896j2 = 4;
                            if (mutex.mo14314a(c7611n2) != enumC9174a) {
                                j15 = j14;
                                mutex2 = mutex;
                                C4206c c4206c115 = c7629w2.f31986c;
                                c7611n2.f31892e = c7629w2;
                                c7611n2.f31893f = mutex2;
                                c7611n2.f31887Q = j15;
                                c7611n2.f31896j2 = 5;
                                objM11601G = c4206c115.m11601G(c7611n2);
                                if (objM11601G != enumC9174a) {
                                    C7629w c7629w112 = c7629w2;
                                    obj = objM11601G;
                                    c7629w3 = c7629w112;
                                    lTTModel4 = (LTTModel) obj;
                                    if (lTTModel4 != null) {
                                        ttlInSeconds2 = lTTModel4.getTtlInSeconds();
                                    } else {
                                        ttlInSeconds2 = null;
                                    }
                                    if (lTTModel4 != null) {
                                    }
                                    AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT not found or expired. Replacing LTT/FPT/OTT chain.");
                                    c7611n2.f31892e = c7629w3;
                                    c7611n2.f31893f = mutex2;
                                    c7611n2.f31887Q = j15;
                                    c7611n2.f31896j2 = 6;
                                    c7629w3.getClass();
                                    AbstractC4012c.m11453e("AuthRepositoryImpl", "Authenticating LTT clearExisting: true");
                                    objM16149e = c7629w3.m16149e(true, c7611n2);
                                    if (objM16149e == enumC9174a) {
                                        if (!((Boolean) objM16149e).booleanValue()) {
                                            throw new C8245d("LTT authentication failed.", 800101, 0);
                                        }
                                        AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT authentication successful. Proceeding to OTT issuance.");
                                        c7629w2 = c7629w3;
                                        long j214 = j15;
                                        continuation = null;
                                        mutex2.mo14315d(null);
                                        j14 = j214;
                                        C4206c c4206c116 = c7629w2.f31986c;
                                        c7611n2.f31892e = c7629w2;
                                        c7611n2.f31893f = continuation;
                                        c7611n2.f31897s = continuation;
                                        c7611n2.f31887Q = j14;
                                        c7611n2.f31896j2 = 7;
                                        objM11601G2 = c4206c116.m11601G(c7611n2);
                                        if (objM11601G2 != enumC9174a) {
                                            j16 = j14;
                                            lTTModel5 = (LTTModel) objM11601G2;
                                            if (lTTModel5 != null) {
                                                AbstractC4012c.m11452d("AuthRepositoryImpl", "LTT not found even after successful authentication.", null);
                                                throw new C8243b("LTT not found post-authentication", 0, 6);
                                            }
                                            hex = lTTModel5.getLtt();
                                            AbstractC6405j.m14278f(hex, "hex");
                                            if (hex.length() % 2 == 0) {
                                                throw new IllegalStateException("Must have an even length");
                                            }
                                            length = hex.length() / 2;
                                            bArr = new byte[length];
                                            i13 = 0;
                                            while (i13 < length) {
                                                int i215 = i13 + 1;
                                                bArr[i13] = (byte) Integer.parseInt(hex, i13 * 2, i215 * 2, 16);
                                                i13 = i215;
                                            }
                                            publicMetadata = lTTModel5.getPublicMetadata();
                                            id2 = lTTModel5.getId();
                                            C7414b c7414b14 = c7629w2.f31992i;
                                            c7611n2.f31892e = c7629w2;
                                            c7611n2.f31893f = bArr;
                                            c7611n2.f31897s = publicMetadata;
                                            c7611n2.f31884H = c7414b14;
                                            c7611n2.f31887Q = j16;
                                            c7611n2.f31889X = id2;
                                            c7611n2.f31896j2 = 8;
                                            objMo14314a = c7414b14.mo14314a(c7611n2);
                                            r11 = c7414b14;
                                            if (objMo14314a != enumC9174a) {
                                                C4208e c4208e111114 = c7629w2.f31987d;
                                                c7611n2.f31892e = c7629w2;
                                                c7611n2.f31893f = bArr;
                                                c7611n2.f31897s = publicMetadata;
                                                c7611n2.f31884H = r11;
                                                c7611n2.f31887Q = j16;
                                                c7611n2.f31889X = id2;
                                                c7611n2.f31896j2 = 9;
                                                objM11656K = c4208e111114.m11656K(id2, c7611n2);
                                                if (objM11656K != enumC9174a) {
                                                    c7629w4 = c7629w2;
                                                    PublicMetadata publicMetadata112 = publicMetadata;
                                                    r12 = r11;
                                                    j17 = id2;
                                                    objM11601G3 = objM11656K;
                                                    bArr2 = bArr;
                                                    publicMetadata2 = publicMetadata112;
                                                    oTTModel = (OTTModel) objM11601G3;
                                                    if (oTTModel != null) {
                                                        c4208e = c7629w4.f31987d;
                                                        id3 = oTTModel.getId();
                                                        c7611n2.f31892e = c7629w4;
                                                        c7611n2.f31893f = bArr2;
                                                        c7611n2.f31897s = publicMetadata2;
                                                        c7611n2.f31884H = r12;
                                                        c7611n2.f31885L = oTTModel;
                                                        c7611n2.f31887Q = j16;
                                                        c7611n2.f31889X = j17;
                                                        c7611n2.f31896j2 = 10;
                                                        if (c4208e.m11677x(id3, c7611n2) != enumC9174a) {
                                                            bArr3 = bArr2;
                                                            oTTModel2 = oTTModel;
                                                            r13 = r12;
                                                        }
                                                    } else {
                                                        bArr3 = bArr2;
                                                        oTTModel2 = null;
                                                        r13 = r12;
                                                    }
                                                    r13.mo14315d(null);
                                                    if (oTTModel2 == null) {
                                                        AbstractC4012c.m11453e("AuthRepositoryImpl", "OTT entry not found. Reissuing OTTs.");
                                                        c7611n2.f31892e = c7629w4;
                                                        c7611n2.f31893f = bArr3;
                                                        c7611n2.f31897s = publicMetadata2;
                                                        c7611n2.f31884H = null;
                                                        c7611n2.f31885L = null;
                                                        c7611n2.f31887Q = j16;
                                                        c7611n2.f31889X = j17;
                                                        c7611n2.f31896j2 = 11;
                                                        if (c7629w4.m16150f(true, true, c7611n2) != enumC9174a) {
                                                            publicMetadata3 = publicMetadata2;
                                                            bArr4 = bArr3;
                                                            c7629w5 = c7629w4;
                                                            mutex3 = c7629w5.f31992i;
                                                            c7611n2.f31892e = c7629w5;
                                                            c7611n2.f31893f = bArr4;
                                                            c7611n2.f31897s = publicMetadata3;
                                                            c7611n2.f31884H = mutex3;
                                                            c7611n2.f31887Q = j16;
                                                            c7611n2.f31889X = j17;
                                                            c7611n2.f31896j2 = 12;
                                                            if (mutex3.mo14314a(c7611n2) != enumC9174a) {
                                                                r1 = mutex3;
                                                                C4208e c4208e111115 = c7629w5.f31987d;
                                                                c7611n2.f31892e = c7629w5;
                                                                c7611n2.f31893f = bArr4;
                                                                c7611n2.f31897s = publicMetadata3;
                                                                c7611n2.f31884H = r1;
                                                                c7611n2.f31887Q = j16;
                                                                c7611n2.f31889X = j17;
                                                                c7611n2.f31896j2 = 13;
                                                                objM11656K2 = c4208e111115.m11656K(j17, c7611n2);
                                                                if (objM11656K2 != enumC9174a) {
                                                                    c7629w4 = c7629w5;
                                                                    bArr3 = bArr4;
                                                                    publicMetadata2 = publicMetadata3;
                                                                    r5 = r1;
                                                                    objM11601G3 = objM11656K2;
                                                                    oTTModel2 = (OTTModel) objM11601G3;
                                                                    if (oTTModel2 != null) {
                                                                        C4208e c4208e111116 = c7629w4.f31987d;
                                                                        long id17 = oTTModel2.getId();
                                                                        c7611n2.f31892e = c7629w4;
                                                                        c7611n2.f31893f = bArr3;
                                                                        c7611n2.f31897s = publicMetadata2;
                                                                        c7611n2.f31884H = r5;
                                                                        c7611n2.f31885L = oTTModel2;
                                                                        c7611n2.f31887Q = j16;
                                                                        c7611n2.f31889X = j17;
                                                                        c7611n2.f31896j2 = 14;
                                                                        r5 = r5;
                                                                        break;
                                                                    }
                                                                    throw new C8249h("OTT entry not found after issuance", 800300, null, 4);
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        str = "AuthRepositoryImpl";
                                                        j18 = j16;
                                                        c7629w6 = c7629w4;
                                                        bArrM21878a = AbstractC12345cd.m21878a(oTTModel2.getOtt());
                                                        bArrM21878a2 = AbstractC12345cd.m21878a(oTTModel2.getOttSalt());
                                                        publicMetadata4 = oTTModel2.getPublicMetadata();
                                                        C4208e c4208e111117 = c7629w6.f31987d;
                                                        c7611n2.f31892e = c7629w6;
                                                        c7611n2.f31893f = bArr3;
                                                        c7611n2.f31897s = publicMetadata2;
                                                        c7611n2.f31884H = bArrM21878a;
                                                        c7611n2.f31885L = bArrM21878a2;
                                                        c7611n2.f31886M = publicMetadata4;
                                                        c7611n2.f31887Q = j18;
                                                        c7611n2.f31889X = j17;
                                                        c7611n2.f31896j2 = 15;
                                                        objM11652F = c4208e111117.m11652F(j17, c7611n2);
                                                        if (objM11652F != enumC9174a) {
                                                            byte[] bArr11110 = bArr3;
                                                            bArr5 = bArrM21878a;
                                                            objM11601G3 = objM11652F;
                                                            publicMetadata5 = publicMetadata2;
                                                            bArr6 = bArr11110;
                                                            bArr7 = bArrM21878a2;
                                                            j19 = j18;
                                                            j21 = j17;
                                                            c7629w7 = c7629w6;
                                                            iIntValue = ((Number) objM11601G3).intValue();
                                                            C12069i c12069i14 = AbstractC12075o.f45965a;
                                                            if (iIntValue < 3) {
                                                                i14 = 1;
                                                            } else {
                                                                i14 = 0;
                                                            }
                                                            if (i14 == 0) {
                                                                c7611n2.f31892e = c7629w7;
                                                                c7611n2.f31893f = bArr6;
                                                                c7611n2.f31897s = publicMetadata5;
                                                                c7611n2.f31884H = bArr5;
                                                                c7611n2.f31885L = bArr7;
                                                                c7611n2.f31886M = publicMetadata4;
                                                                c7611n2.f31890Y = iIntValue;
                                                                c7611n2.f31891Z = 3;
                                                                c7611n2.f31888V1 = i14;
                                                                c7611n2.f31896j2 = 16;
                                                                objM16147c = c7629w7.m16147c(j21, j19, c7611n2);
                                                                if (objM16147c != enumC9174a) {
                                                                    c7629w8 = c7629w7;
                                                                    bArr8 = bArr5;
                                                                    bArr9 = bArr7;
                                                                    i15 = 3;
                                                                    i16 = iIntValue;
                                                                    objM11601G3 = objM16147c;
                                                                    publicMetadata6 = publicMetadata5;
                                                                    bArr10 = bArr6;
                                                                    publicMetadata7 = publicMetadata4;
                                                                    i17 = i14;
                                                                    if (((Boolean) objM11601G3).booleanValue()) {
                                                                        byte[] bArr11111 = bArr8;
                                                                        bArr13 = bArr9;
                                                                        bArr12 = bArr11111;
                                                                        i14 = i17;
                                                                        publicMetadata8 = publicMetadata7;
                                                                        bArr11 = bArr10;
                                                                        z11 = true;
                                                                    } else {
                                                                        i14 = i17;
                                                                        iIntValue = i16;
                                                                        publicMetadata4 = publicMetadata7;
                                                                        c7629w7 = c7629w8;
                                                                        publicMetadata5 = publicMetadata6;
                                                                        bArr6 = bArr10;
                                                                        bArr7 = bArr9;
                                                                        bArr5 = bArr8;
                                                                    }
                                                                    if (i14 == 0) {
                                                                        if (i14 != 0) {
                                                                            strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                        } else {
                                                                            strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                        }
                                                                        AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                        c5518c = c7629w8.f31995l;
                                                                        guard = c7629w8.f31996m;
                                                                        continuation2 = null;
                                                                        c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                        AbstractC6405j.m14278f(c5518c, "<this>");
                                                                        AbstractC6405j.m14278f(guard, "guard");
                                                                        if (guard.compareAndSet(false, true)) {
                                                                            AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                        }
                                                                    } else {
                                                                        if (i14 != 0) {
                                                                            strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                        } else {
                                                                            strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                        }
                                                                        AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                        c5518c = c7629w8.f31995l;
                                                                        guard = c7629w8.f31996m;
                                                                        continuation2 = null;
                                                                        c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                        AbstractC6405j.m14278f(c5518c, "<this>");
                                                                        AbstractC6405j.m14278f(guard, "guard");
                                                                        if (guard.compareAndSet(false, true)) {
                                                                            AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                        }
                                                                    }
                                                                    AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                                                    return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                                                }
                                                            } else {
                                                                i15 = 3;
                                                            }
                                                            c7629w8 = c7629w7;
                                                            bArr11 = bArr6;
                                                            bArr12 = bArr5;
                                                            bArr13 = bArr7;
                                                            i16 = iIntValue;
                                                            publicMetadata6 = publicMetadata5;
                                                            publicMetadata8 = publicMetadata4;
                                                            z11 = false;
                                                            if (i14 == 0) {
                                                                if (i14 != 0) {
                                                                    strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                } else {
                                                                    strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                }
                                                                AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                c5518c = c7629w8.f31995l;
                                                                guard = c7629w8.f31996m;
                                                                continuation2 = null;
                                                                c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                AbstractC6405j.m14278f(c5518c, "<this>");
                                                                AbstractC6405j.m14278f(guard, "guard");
                                                                if (guard.compareAndSet(false, true)) {
                                                                    AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                }
                                                            } else {
                                                                if (i14 != 0) {
                                                                    strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                } else {
                                                                    strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                }
                                                                AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                c5518c = c7629w8.f31995l;
                                                                guard = c7629w8.f31996m;
                                                                continuation2 = null;
                                                                c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                AbstractC6405j.m14278f(c5518c, "<this>");
                                                                AbstractC6405j.m14278f(guard, "guard");
                                                                if (guard.compareAndSet(false, true)) {
                                                                    AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                }
                                                            }
                                                            AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                                            return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            return enumC9174a;
                        case 4:
                            j15 = c7611n2.f31887Q;
                            mutex = (Mutex) c7611n2.f31893f;
                            c7629w2 = c7611n2.f31892e;
                            AbstractC11267qe.m20542b(objM11601G3);
                            i21 = 2;
                            mutex2 = mutex;
                            C4206c c4206c117 = c7629w2.f31986c;
                            c7611n2.f31892e = c7629w2;
                            c7611n2.f31893f = mutex2;
                            c7611n2.f31887Q = j15;
                            c7611n2.f31896j2 = 5;
                            objM11601G = c4206c117.m11601G(c7611n2);
                            if (objM11601G != enumC9174a) {
                                C7629w c7629w113 = c7629w2;
                                obj = objM11601G;
                                c7629w3 = c7629w113;
                                lTTModel4 = (LTTModel) obj;
                                if (lTTModel4 != null) {
                                    ttlInSeconds2 = lTTModel4.getTtlInSeconds();
                                } else {
                                    ttlInSeconds2 = null;
                                }
                                if (lTTModel4 != null) {
                                }
                                AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT not found or expired. Replacing LTT/FPT/OTT chain.");
                                c7611n2.f31892e = c7629w3;
                                c7611n2.f31893f = mutex2;
                                c7611n2.f31887Q = j15;
                                c7611n2.f31896j2 = 6;
                                c7629w3.getClass();
                                AbstractC4012c.m11453e("AuthRepositoryImpl", "Authenticating LTT clearExisting: true");
                                objM16149e = c7629w3.m16149e(true, c7611n2);
                                if (objM16149e == enumC9174a) {
                                    if (!((Boolean) objM16149e).booleanValue()) {
                                        throw new C8245d("LTT authentication failed.", 800101, 0);
                                    }
                                    AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT authentication successful. Proceeding to OTT issuance.");
                                    c7629w2 = c7629w3;
                                    long j215 = j15;
                                    continuation = null;
                                    mutex2.mo14315d(null);
                                    j14 = j215;
                                    C4206c c4206c118 = c7629w2.f31986c;
                                    c7611n2.f31892e = c7629w2;
                                    c7611n2.f31893f = continuation;
                                    c7611n2.f31897s = continuation;
                                    c7611n2.f31887Q = j14;
                                    c7611n2.f31896j2 = 7;
                                    objM11601G2 = c4206c118.m11601G(c7611n2);
                                    if (objM11601G2 != enumC9174a) {
                                        j16 = j14;
                                        lTTModel5 = (LTTModel) objM11601G2;
                                        if (lTTModel5 != null) {
                                            AbstractC4012c.m11452d("AuthRepositoryImpl", "LTT not found even after successful authentication.", null);
                                            throw new C8243b("LTT not found post-authentication", 0, 6);
                                        }
                                        hex = lTTModel5.getLtt();
                                        AbstractC6405j.m14278f(hex, "hex");
                                        if (hex.length() % 2 == 0) {
                                            throw new IllegalStateException("Must have an even length");
                                        }
                                        length = hex.length() / 2;
                                        bArr = new byte[length];
                                        i13 = 0;
                                        while (i13 < length) {
                                            int i216 = i13 + 1;
                                            bArr[i13] = (byte) Integer.parseInt(hex, i13 * 2, i216 * 2, 16);
                                            i13 = i216;
                                        }
                                        publicMetadata = lTTModel5.getPublicMetadata();
                                        id2 = lTTModel5.getId();
                                        C7414b c7414b15 = c7629w2.f31992i;
                                        c7611n2.f31892e = c7629w2;
                                        c7611n2.f31893f = bArr;
                                        c7611n2.f31897s = publicMetadata;
                                        c7611n2.f31884H = c7414b15;
                                        c7611n2.f31887Q = j16;
                                        c7611n2.f31889X = id2;
                                        c7611n2.f31896j2 = 8;
                                        objMo14314a = c7414b15.mo14314a(c7611n2);
                                        r11 = c7414b15;
                                        if (objMo14314a != enumC9174a) {
                                            C4208e c4208e111118 = c7629w2.f31987d;
                                            c7611n2.f31892e = c7629w2;
                                            c7611n2.f31893f = bArr;
                                            c7611n2.f31897s = publicMetadata;
                                            c7611n2.f31884H = r11;
                                            c7611n2.f31887Q = j16;
                                            c7611n2.f31889X = id2;
                                            c7611n2.f31896j2 = 9;
                                            objM11656K = c4208e111118.m11656K(id2, c7611n2);
                                            if (objM11656K != enumC9174a) {
                                                c7629w4 = c7629w2;
                                                PublicMetadata publicMetadata113 = publicMetadata;
                                                r12 = r11;
                                                j17 = id2;
                                                objM11601G3 = objM11656K;
                                                bArr2 = bArr;
                                                publicMetadata2 = publicMetadata113;
                                                oTTModel = (OTTModel) objM11601G3;
                                                if (oTTModel != null) {
                                                    c4208e = c7629w4.f31987d;
                                                    id3 = oTTModel.getId();
                                                    c7611n2.f31892e = c7629w4;
                                                    c7611n2.f31893f = bArr2;
                                                    c7611n2.f31897s = publicMetadata2;
                                                    c7611n2.f31884H = r12;
                                                    c7611n2.f31885L = oTTModel;
                                                    c7611n2.f31887Q = j16;
                                                    c7611n2.f31889X = j17;
                                                    c7611n2.f31896j2 = 10;
                                                    if (c4208e.m11677x(id3, c7611n2) != enumC9174a) {
                                                        bArr3 = bArr2;
                                                        oTTModel2 = oTTModel;
                                                        r13 = r12;
                                                    }
                                                } else {
                                                    bArr3 = bArr2;
                                                    oTTModel2 = null;
                                                    r13 = r12;
                                                }
                                                r13.mo14315d(null);
                                                if (oTTModel2 == null) {
                                                    AbstractC4012c.m11453e("AuthRepositoryImpl", "OTT entry not found. Reissuing OTTs.");
                                                    c7611n2.f31892e = c7629w4;
                                                    c7611n2.f31893f = bArr3;
                                                    c7611n2.f31897s = publicMetadata2;
                                                    c7611n2.f31884H = null;
                                                    c7611n2.f31885L = null;
                                                    c7611n2.f31887Q = j16;
                                                    c7611n2.f31889X = j17;
                                                    c7611n2.f31896j2 = 11;
                                                    if (c7629w4.m16150f(true, true, c7611n2) != enumC9174a) {
                                                        publicMetadata3 = publicMetadata2;
                                                        bArr4 = bArr3;
                                                        c7629w5 = c7629w4;
                                                        mutex3 = c7629w5.f31992i;
                                                        c7611n2.f31892e = c7629w5;
                                                        c7611n2.f31893f = bArr4;
                                                        c7611n2.f31897s = publicMetadata3;
                                                        c7611n2.f31884H = mutex3;
                                                        c7611n2.f31887Q = j16;
                                                        c7611n2.f31889X = j17;
                                                        c7611n2.f31896j2 = 12;
                                                        if (mutex3.mo14314a(c7611n2) != enumC9174a) {
                                                            r1 = mutex3;
                                                            C4208e c4208e111119 = c7629w5.f31987d;
                                                            c7611n2.f31892e = c7629w5;
                                                            c7611n2.f31893f = bArr4;
                                                            c7611n2.f31897s = publicMetadata3;
                                                            c7611n2.f31884H = r1;
                                                            c7611n2.f31887Q = j16;
                                                            c7611n2.f31889X = j17;
                                                            c7611n2.f31896j2 = 13;
                                                            objM11656K2 = c4208e111119.m11656K(j17, c7611n2);
                                                            if (objM11656K2 != enumC9174a) {
                                                                c7629w4 = c7629w5;
                                                                bArr3 = bArr4;
                                                                publicMetadata2 = publicMetadata3;
                                                                r5 = r1;
                                                                objM11601G3 = objM11656K2;
                                                                oTTModel2 = (OTTModel) objM11601G3;
                                                                if (oTTModel2 != null) {
                                                                    C4208e c4208e1111110 = c7629w4.f31987d;
                                                                    long id18 = oTTModel2.getId();
                                                                    c7611n2.f31892e = c7629w4;
                                                                    c7611n2.f31893f = bArr3;
                                                                    c7611n2.f31897s = publicMetadata2;
                                                                    c7611n2.f31884H = r5;
                                                                    c7611n2.f31885L = oTTModel2;
                                                                    c7611n2.f31887Q = j16;
                                                                    c7611n2.f31889X = j17;
                                                                    c7611n2.f31896j2 = 14;
                                                                    r5 = r5;
                                                                    break;
                                                                }
                                                                throw new C8249h("OTT entry not found after issuance", 800300, null, 4);
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    str = "AuthRepositoryImpl";
                                                    j18 = j16;
                                                    c7629w6 = c7629w4;
                                                    bArrM21878a = AbstractC12345cd.m21878a(oTTModel2.getOtt());
                                                    bArrM21878a2 = AbstractC12345cd.m21878a(oTTModel2.getOttSalt());
                                                    publicMetadata4 = oTTModel2.getPublicMetadata();
                                                    C4208e c4208e1111111 = c7629w6.f31987d;
                                                    c7611n2.f31892e = c7629w6;
                                                    c7611n2.f31893f = bArr3;
                                                    c7611n2.f31897s = publicMetadata2;
                                                    c7611n2.f31884H = bArrM21878a;
                                                    c7611n2.f31885L = bArrM21878a2;
                                                    c7611n2.f31886M = publicMetadata4;
                                                    c7611n2.f31887Q = j18;
                                                    c7611n2.f31889X = j17;
                                                    c7611n2.f31896j2 = 15;
                                                    objM11652F = c4208e1111111.m11652F(j17, c7611n2);
                                                    if (objM11652F != enumC9174a) {
                                                        byte[] bArr11112 = bArr3;
                                                        bArr5 = bArrM21878a;
                                                        objM11601G3 = objM11652F;
                                                        publicMetadata5 = publicMetadata2;
                                                        bArr6 = bArr11112;
                                                        bArr7 = bArrM21878a2;
                                                        j19 = j18;
                                                        j21 = j17;
                                                        c7629w7 = c7629w6;
                                                        iIntValue = ((Number) objM11601G3).intValue();
                                                        C12069i c12069i15 = AbstractC12075o.f45965a;
                                                        if (iIntValue < 3) {
                                                            i14 = 1;
                                                        } else {
                                                            i14 = 0;
                                                        }
                                                        if (i14 == 0) {
                                                            c7611n2.f31892e = c7629w7;
                                                            c7611n2.f31893f = bArr6;
                                                            c7611n2.f31897s = publicMetadata5;
                                                            c7611n2.f31884H = bArr5;
                                                            c7611n2.f31885L = bArr7;
                                                            c7611n2.f31886M = publicMetadata4;
                                                            c7611n2.f31890Y = iIntValue;
                                                            c7611n2.f31891Z = 3;
                                                            c7611n2.f31888V1 = i14;
                                                            c7611n2.f31896j2 = 16;
                                                            objM16147c = c7629w7.m16147c(j21, j19, c7611n2);
                                                            if (objM16147c != enumC9174a) {
                                                                c7629w8 = c7629w7;
                                                                bArr8 = bArr5;
                                                                bArr9 = bArr7;
                                                                i15 = 3;
                                                                i16 = iIntValue;
                                                                objM11601G3 = objM16147c;
                                                                publicMetadata6 = publicMetadata5;
                                                                bArr10 = bArr6;
                                                                publicMetadata7 = publicMetadata4;
                                                                i17 = i14;
                                                                if (((Boolean) objM11601G3).booleanValue()) {
                                                                    byte[] bArr11113 = bArr8;
                                                                    bArr13 = bArr9;
                                                                    bArr12 = bArr11113;
                                                                    i14 = i17;
                                                                    publicMetadata8 = publicMetadata7;
                                                                    bArr11 = bArr10;
                                                                    z11 = true;
                                                                } else {
                                                                    i14 = i17;
                                                                    iIntValue = i16;
                                                                    publicMetadata4 = publicMetadata7;
                                                                    c7629w7 = c7629w8;
                                                                    publicMetadata5 = publicMetadata6;
                                                                    bArr6 = bArr10;
                                                                    bArr7 = bArr9;
                                                                    bArr5 = bArr8;
                                                                }
                                                                if (i14 == 0) {
                                                                    if (i14 != 0) {
                                                                        strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                    } else {
                                                                        strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                    }
                                                                    AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                    c5518c = c7629w8.f31995l;
                                                                    guard = c7629w8.f31996m;
                                                                    continuation2 = null;
                                                                    c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                    AbstractC6405j.m14278f(c5518c, "<this>");
                                                                    AbstractC6405j.m14278f(guard, "guard");
                                                                    if (guard.compareAndSet(false, true)) {
                                                                        AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                    }
                                                                } else {
                                                                    if (i14 != 0) {
                                                                        strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                    } else {
                                                                        strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                    }
                                                                    AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                    c5518c = c7629w8.f31995l;
                                                                    guard = c7629w8.f31996m;
                                                                    continuation2 = null;
                                                                    c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                    AbstractC6405j.m14278f(c5518c, "<this>");
                                                                    AbstractC6405j.m14278f(guard, "guard");
                                                                    if (guard.compareAndSet(false, true)) {
                                                                        AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                    }
                                                                }
                                                                AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                                                return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                                            }
                                                        } else {
                                                            i15 = 3;
                                                        }
                                                        c7629w8 = c7629w7;
                                                        bArr11 = bArr6;
                                                        bArr12 = bArr5;
                                                        bArr13 = bArr7;
                                                        i16 = iIntValue;
                                                        publicMetadata6 = publicMetadata5;
                                                        publicMetadata8 = publicMetadata4;
                                                        z11 = false;
                                                        if (i14 == 0) {
                                                            if (i14 != 0) {
                                                                strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                            } else {
                                                                strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                            }
                                                            AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                            c5518c = c7629w8.f31995l;
                                                            guard = c7629w8.f31996m;
                                                            continuation2 = null;
                                                            c5778a = new C5778a(c7629w8, continuation2, i21);
                                                            AbstractC6405j.m14278f(c5518c, "<this>");
                                                            AbstractC6405j.m14278f(guard, "guard");
                                                            if (guard.compareAndSet(false, true)) {
                                                                AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                            }
                                                        } else {
                                                            if (i14 != 0) {
                                                                strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                            } else {
                                                                strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                            }
                                                            AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                            c5518c = c7629w8.f31995l;
                                                            guard = c7629w8.f31996m;
                                                            continuation2 = null;
                                                            c5778a = new C5778a(c7629w8, continuation2, i21);
                                                            AbstractC6405j.m14278f(c5518c, "<this>");
                                                            AbstractC6405j.m14278f(guard, "guard");
                                                            if (guard.compareAndSet(false, true)) {
                                                                AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                            }
                                                        }
                                                        AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                                        return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            return enumC9174a;
                        case 5:
                            j15 = c7611n2.f31887Q;
                            Mutex mutex4 = (Mutex) c7611n2.f31893f;
                            c7629w3 = c7611n2.f31892e;
                            AbstractC11267qe.m20542b(objM11601G3);
                            mutex2 = mutex4;
                            i21 = 2;
                            obj = objM11601G3;
                            lTTModel4 = (LTTModel) obj;
                            if (lTTModel4 != null) {
                                ttlInSeconds2 = lTTModel4.getTtlInSeconds();
                            } else {
                                ttlInSeconds2 = null;
                            }
                            if (lTTModel4 != null) {
                            }
                            AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT not found or expired. Replacing LTT/FPT/OTT chain.");
                            c7611n2.f31892e = c7629w3;
                            c7611n2.f31893f = mutex2;
                            c7611n2.f31887Q = j15;
                            c7611n2.f31896j2 = 6;
                            c7629w3.getClass();
                            AbstractC4012c.m11453e("AuthRepositoryImpl", "Authenticating LTT clearExisting: true");
                            objM16149e = c7629w3.m16149e(true, c7611n2);
                            if (objM16149e == enumC9174a) {
                                if (!((Boolean) objM16149e).booleanValue()) {
                                    throw new C8245d("LTT authentication failed.", 800101, 0);
                                }
                                AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT authentication successful. Proceeding to OTT issuance.");
                                c7629w2 = c7629w3;
                                long j216 = j15;
                                continuation = null;
                                mutex2.mo14315d(null);
                                j14 = j216;
                                C4206c c4206c119 = c7629w2.f31986c;
                                c7611n2.f31892e = c7629w2;
                                c7611n2.f31893f = continuation;
                                c7611n2.f31897s = continuation;
                                c7611n2.f31887Q = j14;
                                c7611n2.f31896j2 = 7;
                                objM11601G2 = c4206c119.m11601G(c7611n2);
                                if (objM11601G2 != enumC9174a) {
                                    j16 = j14;
                                    lTTModel5 = (LTTModel) objM11601G2;
                                    if (lTTModel5 != null) {
                                        AbstractC4012c.m11452d("AuthRepositoryImpl", "LTT not found even after successful authentication.", null);
                                        throw new C8243b("LTT not found post-authentication", 0, 6);
                                    }
                                    hex = lTTModel5.getLtt();
                                    AbstractC6405j.m14278f(hex, "hex");
                                    if (hex.length() % 2 == 0) {
                                        throw new IllegalStateException("Must have an even length");
                                    }
                                    length = hex.length() / 2;
                                    bArr = new byte[length];
                                    i13 = 0;
                                    while (i13 < length) {
                                        int i217 = i13 + 1;
                                        bArr[i13] = (byte) Integer.parseInt(hex, i13 * 2, i217 * 2, 16);
                                        i13 = i217;
                                    }
                                    publicMetadata = lTTModel5.getPublicMetadata();
                                    id2 = lTTModel5.getId();
                                    C7414b c7414b16 = c7629w2.f31992i;
                                    c7611n2.f31892e = c7629w2;
                                    c7611n2.f31893f = bArr;
                                    c7611n2.f31897s = publicMetadata;
                                    c7611n2.f31884H = c7414b16;
                                    c7611n2.f31887Q = j16;
                                    c7611n2.f31889X = id2;
                                    c7611n2.f31896j2 = 8;
                                    objMo14314a = c7414b16.mo14314a(c7611n2);
                                    r11 = c7414b16;
                                    if (objMo14314a != enumC9174a) {
                                        C4208e c4208e1111112 = c7629w2.f31987d;
                                        c7611n2.f31892e = c7629w2;
                                        c7611n2.f31893f = bArr;
                                        c7611n2.f31897s = publicMetadata;
                                        c7611n2.f31884H = r11;
                                        c7611n2.f31887Q = j16;
                                        c7611n2.f31889X = id2;
                                        c7611n2.f31896j2 = 9;
                                        objM11656K = c4208e1111112.m11656K(id2, c7611n2);
                                        if (objM11656K != enumC9174a) {
                                            c7629w4 = c7629w2;
                                            PublicMetadata publicMetadata114 = publicMetadata;
                                            r12 = r11;
                                            j17 = id2;
                                            objM11601G3 = objM11656K;
                                            bArr2 = bArr;
                                            publicMetadata2 = publicMetadata114;
                                            oTTModel = (OTTModel) objM11601G3;
                                            if (oTTModel != null) {
                                                c4208e = c7629w4.f31987d;
                                                id3 = oTTModel.getId();
                                                c7611n2.f31892e = c7629w4;
                                                c7611n2.f31893f = bArr2;
                                                c7611n2.f31897s = publicMetadata2;
                                                c7611n2.f31884H = r12;
                                                c7611n2.f31885L = oTTModel;
                                                c7611n2.f31887Q = j16;
                                                c7611n2.f31889X = j17;
                                                c7611n2.f31896j2 = 10;
                                                if (c4208e.m11677x(id3, c7611n2) != enumC9174a) {
                                                    bArr3 = bArr2;
                                                    oTTModel2 = oTTModel;
                                                    r13 = r12;
                                                }
                                            } else {
                                                bArr3 = bArr2;
                                                oTTModel2 = null;
                                                r13 = r12;
                                            }
                                            r13.mo14315d(null);
                                            if (oTTModel2 == null) {
                                                AbstractC4012c.m11453e("AuthRepositoryImpl", "OTT entry not found. Reissuing OTTs.");
                                                c7611n2.f31892e = c7629w4;
                                                c7611n2.f31893f = bArr3;
                                                c7611n2.f31897s = publicMetadata2;
                                                c7611n2.f31884H = null;
                                                c7611n2.f31885L = null;
                                                c7611n2.f31887Q = j16;
                                                c7611n2.f31889X = j17;
                                                c7611n2.f31896j2 = 11;
                                                if (c7629w4.m16150f(true, true, c7611n2) != enumC9174a) {
                                                    publicMetadata3 = publicMetadata2;
                                                    bArr4 = bArr3;
                                                    c7629w5 = c7629w4;
                                                    mutex3 = c7629w5.f31992i;
                                                    c7611n2.f31892e = c7629w5;
                                                    c7611n2.f31893f = bArr4;
                                                    c7611n2.f31897s = publicMetadata3;
                                                    c7611n2.f31884H = mutex3;
                                                    c7611n2.f31887Q = j16;
                                                    c7611n2.f31889X = j17;
                                                    c7611n2.f31896j2 = 12;
                                                    if (mutex3.mo14314a(c7611n2) != enumC9174a) {
                                                        r1 = mutex3;
                                                        C4208e c4208e1111113 = c7629w5.f31987d;
                                                        c7611n2.f31892e = c7629w5;
                                                        c7611n2.f31893f = bArr4;
                                                        c7611n2.f31897s = publicMetadata3;
                                                        c7611n2.f31884H = r1;
                                                        c7611n2.f31887Q = j16;
                                                        c7611n2.f31889X = j17;
                                                        c7611n2.f31896j2 = 13;
                                                        objM11656K2 = c4208e1111113.m11656K(j17, c7611n2);
                                                        if (objM11656K2 != enumC9174a) {
                                                            c7629w4 = c7629w5;
                                                            bArr3 = bArr4;
                                                            publicMetadata2 = publicMetadata3;
                                                            r5 = r1;
                                                            objM11601G3 = objM11656K2;
                                                            oTTModel2 = (OTTModel) objM11601G3;
                                                            if (oTTModel2 != null) {
                                                                C4208e c4208e1111114 = c7629w4.f31987d;
                                                                long id19 = oTTModel2.getId();
                                                                c7611n2.f31892e = c7629w4;
                                                                c7611n2.f31893f = bArr3;
                                                                c7611n2.f31897s = publicMetadata2;
                                                                c7611n2.f31884H = r5;
                                                                c7611n2.f31885L = oTTModel2;
                                                                c7611n2.f31887Q = j16;
                                                                c7611n2.f31889X = j17;
                                                                c7611n2.f31896j2 = 14;
                                                                r5 = r5;
                                                                break;
                                                            }
                                                            throw new C8249h("OTT entry not found after issuance", 800300, null, 4);
                                                        }
                                                    }
                                                }
                                            } else {
                                                str = "AuthRepositoryImpl";
                                                j18 = j16;
                                                c7629w6 = c7629w4;
                                                bArrM21878a = AbstractC12345cd.m21878a(oTTModel2.getOtt());
                                                bArrM21878a2 = AbstractC12345cd.m21878a(oTTModel2.getOttSalt());
                                                publicMetadata4 = oTTModel2.getPublicMetadata();
                                                C4208e c4208e1111115 = c7629w6.f31987d;
                                                c7611n2.f31892e = c7629w6;
                                                c7611n2.f31893f = bArr3;
                                                c7611n2.f31897s = publicMetadata2;
                                                c7611n2.f31884H = bArrM21878a;
                                                c7611n2.f31885L = bArrM21878a2;
                                                c7611n2.f31886M = publicMetadata4;
                                                c7611n2.f31887Q = j18;
                                                c7611n2.f31889X = j17;
                                                c7611n2.f31896j2 = 15;
                                                objM11652F = c4208e1111115.m11652F(j17, c7611n2);
                                                if (objM11652F != enumC9174a) {
                                                    byte[] bArr11114 = bArr3;
                                                    bArr5 = bArrM21878a;
                                                    objM11601G3 = objM11652F;
                                                    publicMetadata5 = publicMetadata2;
                                                    bArr6 = bArr11114;
                                                    bArr7 = bArrM21878a2;
                                                    j19 = j18;
                                                    j21 = j17;
                                                    c7629w7 = c7629w6;
                                                    iIntValue = ((Number) objM11601G3).intValue();
                                                    C12069i c12069i16 = AbstractC12075o.f45965a;
                                                    if (iIntValue < 3) {
                                                        i14 = 1;
                                                    } else {
                                                        i14 = 0;
                                                    }
                                                    if (i14 == 0) {
                                                        c7611n2.f31892e = c7629w7;
                                                        c7611n2.f31893f = bArr6;
                                                        c7611n2.f31897s = publicMetadata5;
                                                        c7611n2.f31884H = bArr5;
                                                        c7611n2.f31885L = bArr7;
                                                        c7611n2.f31886M = publicMetadata4;
                                                        c7611n2.f31890Y = iIntValue;
                                                        c7611n2.f31891Z = 3;
                                                        c7611n2.f31888V1 = i14;
                                                        c7611n2.f31896j2 = 16;
                                                        objM16147c = c7629w7.m16147c(j21, j19, c7611n2);
                                                        if (objM16147c != enumC9174a) {
                                                            c7629w8 = c7629w7;
                                                            bArr8 = bArr5;
                                                            bArr9 = bArr7;
                                                            i15 = 3;
                                                            i16 = iIntValue;
                                                            objM11601G3 = objM16147c;
                                                            publicMetadata6 = publicMetadata5;
                                                            bArr10 = bArr6;
                                                            publicMetadata7 = publicMetadata4;
                                                            i17 = i14;
                                                            if (((Boolean) objM11601G3).booleanValue()) {
                                                                byte[] bArr11115 = bArr8;
                                                                bArr13 = bArr9;
                                                                bArr12 = bArr11115;
                                                                i14 = i17;
                                                                publicMetadata8 = publicMetadata7;
                                                                bArr11 = bArr10;
                                                                z11 = true;
                                                            } else {
                                                                i14 = i17;
                                                                iIntValue = i16;
                                                                publicMetadata4 = publicMetadata7;
                                                                c7629w7 = c7629w8;
                                                                publicMetadata5 = publicMetadata6;
                                                                bArr6 = bArr10;
                                                                bArr7 = bArr9;
                                                                bArr5 = bArr8;
                                                            }
                                                            if (i14 == 0) {
                                                                if (i14 != 0) {
                                                                    strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                } else {
                                                                    strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                }
                                                                AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                c5518c = c7629w8.f31995l;
                                                                guard = c7629w8.f31996m;
                                                                continuation2 = null;
                                                                c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                AbstractC6405j.m14278f(c5518c, "<this>");
                                                                AbstractC6405j.m14278f(guard, "guard");
                                                                if (guard.compareAndSet(false, true)) {
                                                                    AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                }
                                                            } else {
                                                                if (i14 != 0) {
                                                                    strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                                } else {
                                                                    strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                                }
                                                                AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                                c5518c = c7629w8.f31995l;
                                                                guard = c7629w8.f31996m;
                                                                continuation2 = null;
                                                                c5778a = new C5778a(c7629w8, continuation2, i21);
                                                                AbstractC6405j.m14278f(c5518c, "<this>");
                                                                AbstractC6405j.m14278f(guard, "guard");
                                                                if (guard.compareAndSet(false, true)) {
                                                                    AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                                }
                                                            }
                                                            AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                                            return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                                        }
                                                    } else {
                                                        i15 = 3;
                                                    }
                                                    c7629w8 = c7629w7;
                                                    bArr11 = bArr6;
                                                    bArr12 = bArr5;
                                                    bArr13 = bArr7;
                                                    i16 = iIntValue;
                                                    publicMetadata6 = publicMetadata5;
                                                    publicMetadata8 = publicMetadata4;
                                                    z11 = false;
                                                    if (i14 == 0) {
                                                        if (i14 != 0) {
                                                            strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                        } else {
                                                            strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                        }
                                                        AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                        c5518c = c7629w8.f31995l;
                                                        guard = c7629w8.f31996m;
                                                        continuation2 = null;
                                                        c5778a = new C5778a(c7629w8, continuation2, i21);
                                                        AbstractC6405j.m14278f(c5518c, "<this>");
                                                        AbstractC6405j.m14278f(guard, "guard");
                                                        if (guard.compareAndSet(false, true)) {
                                                            AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                        }
                                                    } else {
                                                        if (i14 != 0) {
                                                            strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                        } else {
                                                            strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                        }
                                                        AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                        c5518c = c7629w8.f31995l;
                                                        guard = c7629w8.f31996m;
                                                        continuation2 = null;
                                                        c5778a = new C5778a(c7629w8, continuation2, i21);
                                                        AbstractC6405j.m14278f(c5518c, "<this>");
                                                        AbstractC6405j.m14278f(guard, "guard");
                                                        if (guard.compareAndSet(false, true)) {
                                                            AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                        }
                                                    }
                                                    AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                                    return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            return enumC9174a;
                        case 6:
                            j15 = c7611n2.f31887Q;
                            Mutex mutex5 = (Mutex) c7611n2.f31893f;
                            c7629w3 = c7611n2.f31892e;
                            AbstractC11267qe.m20542b(objM11601G3);
                            mutex2 = mutex5;
                            i21 = 2;
                            objM16149e = objM11601G3;
                            if (!((Boolean) objM16149e).booleanValue()) {
                                throw new C8245d("LTT authentication failed.", 800101, 0);
                            }
                            AbstractC4012c.m11453e("AuthRepositoryImpl", "LTT authentication successful. Proceeding to OTT issuance.");
                            c7629w2 = c7629w3;
                            long j217 = j15;
                            continuation = null;
                            mutex2.mo14315d(null);
                            j14 = j217;
                            C4206c c4206c1110 = c7629w2.f31986c;
                            c7611n2.f31892e = c7629w2;
                            c7611n2.f31893f = continuation;
                            c7611n2.f31897s = continuation;
                            c7611n2.f31887Q = j14;
                            c7611n2.f31896j2 = 7;
                            objM11601G2 = c4206c1110.m11601G(c7611n2);
                            if (objM11601G2 != enumC9174a) {
                                j16 = j14;
                                lTTModel5 = (LTTModel) objM11601G2;
                                if (lTTModel5 != null) {
                                    AbstractC4012c.m11452d("AuthRepositoryImpl", "LTT not found even after successful authentication.", null);
                                    throw new C8243b("LTT not found post-authentication", 0, 6);
                                }
                                hex = lTTModel5.getLtt();
                                AbstractC6405j.m14278f(hex, "hex");
                                if (hex.length() % 2 == 0) {
                                    throw new IllegalStateException("Must have an even length");
                                }
                                length = hex.length() / 2;
                                bArr = new byte[length];
                                i13 = 0;
                                while (i13 < length) {
                                    int i218 = i13 + 1;
                                    bArr[i13] = (byte) Integer.parseInt(hex, i13 * 2, i218 * 2, 16);
                                    i13 = i218;
                                }
                                publicMetadata = lTTModel5.getPublicMetadata();
                                id2 = lTTModel5.getId();
                                C7414b c7414b17 = c7629w2.f31992i;
                                c7611n2.f31892e = c7629w2;
                                c7611n2.f31893f = bArr;
                                c7611n2.f31897s = publicMetadata;
                                c7611n2.f31884H = c7414b17;
                                c7611n2.f31887Q = j16;
                                c7611n2.f31889X = id2;
                                c7611n2.f31896j2 = 8;
                                objMo14314a = c7414b17.mo14314a(c7611n2);
                                r11 = c7414b17;
                                if (objMo14314a != enumC9174a) {
                                    C4208e c4208e1111116 = c7629w2.f31987d;
                                    c7611n2.f31892e = c7629w2;
                                    c7611n2.f31893f = bArr;
                                    c7611n2.f31897s = publicMetadata;
                                    c7611n2.f31884H = r11;
                                    c7611n2.f31887Q = j16;
                                    c7611n2.f31889X = id2;
                                    c7611n2.f31896j2 = 9;
                                    objM11656K = c4208e1111116.m11656K(id2, c7611n2);
                                    if (objM11656K != enumC9174a) {
                                        c7629w4 = c7629w2;
                                        PublicMetadata publicMetadata115 = publicMetadata;
                                        r12 = r11;
                                        j17 = id2;
                                        objM11601G3 = objM11656K;
                                        bArr2 = bArr;
                                        publicMetadata2 = publicMetadata115;
                                        oTTModel = (OTTModel) objM11601G3;
                                        if (oTTModel != null) {
                                            c4208e = c7629w4.f31987d;
                                            id3 = oTTModel.getId();
                                            c7611n2.f31892e = c7629w4;
                                            c7611n2.f31893f = bArr2;
                                            c7611n2.f31897s = publicMetadata2;
                                            c7611n2.f31884H = r12;
                                            c7611n2.f31885L = oTTModel;
                                            c7611n2.f31887Q = j16;
                                            c7611n2.f31889X = j17;
                                            c7611n2.f31896j2 = 10;
                                            if (c4208e.m11677x(id3, c7611n2) != enumC9174a) {
                                                bArr3 = bArr2;
                                                oTTModel2 = oTTModel;
                                                r13 = r12;
                                            }
                                        } else {
                                            bArr3 = bArr2;
                                            oTTModel2 = null;
                                            r13 = r12;
                                        }
                                        r13.mo14315d(null);
                                        if (oTTModel2 == null) {
                                            AbstractC4012c.m11453e("AuthRepositoryImpl", "OTT entry not found. Reissuing OTTs.");
                                            c7611n2.f31892e = c7629w4;
                                            c7611n2.f31893f = bArr3;
                                            c7611n2.f31897s = publicMetadata2;
                                            c7611n2.f31884H = null;
                                            c7611n2.f31885L = null;
                                            c7611n2.f31887Q = j16;
                                            c7611n2.f31889X = j17;
                                            c7611n2.f31896j2 = 11;
                                            if (c7629w4.m16150f(true, true, c7611n2) != enumC9174a) {
                                                publicMetadata3 = publicMetadata2;
                                                bArr4 = bArr3;
                                                c7629w5 = c7629w4;
                                                mutex3 = c7629w5.f31992i;
                                                c7611n2.f31892e = c7629w5;
                                                c7611n2.f31893f = bArr4;
                                                c7611n2.f31897s = publicMetadata3;
                                                c7611n2.f31884H = mutex3;
                                                c7611n2.f31887Q = j16;
                                                c7611n2.f31889X = j17;
                                                c7611n2.f31896j2 = 12;
                                                if (mutex3.mo14314a(c7611n2) != enumC9174a) {
                                                    r1 = mutex3;
                                                    C4208e c4208e1111117 = c7629w5.f31987d;
                                                    c7611n2.f31892e = c7629w5;
                                                    c7611n2.f31893f = bArr4;
                                                    c7611n2.f31897s = publicMetadata3;
                                                    c7611n2.f31884H = r1;
                                                    c7611n2.f31887Q = j16;
                                                    c7611n2.f31889X = j17;
                                                    c7611n2.f31896j2 = 13;
                                                    objM11656K2 = c4208e1111117.m11656K(j17, c7611n2);
                                                    if (objM11656K2 != enumC9174a) {
                                                        c7629w4 = c7629w5;
                                                        bArr3 = bArr4;
                                                        publicMetadata2 = publicMetadata3;
                                                        r5 = r1;
                                                        objM11601G3 = objM11656K2;
                                                        oTTModel2 = (OTTModel) objM11601G3;
                                                        if (oTTModel2 != null) {
                                                            C4208e c4208e1111118 = c7629w4.f31987d;
                                                            long id110 = oTTModel2.getId();
                                                            c7611n2.f31892e = c7629w4;
                                                            c7611n2.f31893f = bArr3;
                                                            c7611n2.f31897s = publicMetadata2;
                                                            c7611n2.f31884H = r5;
                                                            c7611n2.f31885L = oTTModel2;
                                                            c7611n2.f31887Q = j16;
                                                            c7611n2.f31889X = j17;
                                                            c7611n2.f31896j2 = 14;
                                                            r5 = r5;
                                                            break;
                                                        }
                                                        throw new C8249h("OTT entry not found after issuance", 800300, null, 4);
                                                    }
                                                }
                                            }
                                        } else {
                                            str = "AuthRepositoryImpl";
                                            j18 = j16;
                                            c7629w6 = c7629w4;
                                            bArrM21878a = AbstractC12345cd.m21878a(oTTModel2.getOtt());
                                            bArrM21878a2 = AbstractC12345cd.m21878a(oTTModel2.getOttSalt());
                                            publicMetadata4 = oTTModel2.getPublicMetadata();
                                            C4208e c4208e1111119 = c7629w6.f31987d;
                                            c7611n2.f31892e = c7629w6;
                                            c7611n2.f31893f = bArr3;
                                            c7611n2.f31897s = publicMetadata2;
                                            c7611n2.f31884H = bArrM21878a;
                                            c7611n2.f31885L = bArrM21878a2;
                                            c7611n2.f31886M = publicMetadata4;
                                            c7611n2.f31887Q = j18;
                                            c7611n2.f31889X = j17;
                                            c7611n2.f31896j2 = 15;
                                            objM11652F = c4208e1111119.m11652F(j17, c7611n2);
                                            if (objM11652F != enumC9174a) {
                                                byte[] bArr11116 = bArr3;
                                                bArr5 = bArrM21878a;
                                                objM11601G3 = objM11652F;
                                                publicMetadata5 = publicMetadata2;
                                                bArr6 = bArr11116;
                                                bArr7 = bArrM21878a2;
                                                j19 = j18;
                                                j21 = j17;
                                                c7629w7 = c7629w6;
                                                iIntValue = ((Number) objM11601G3).intValue();
                                                C12069i c12069i17 = AbstractC12075o.f45965a;
                                                if (iIntValue < 3) {
                                                    i14 = 1;
                                                } else {
                                                    i14 = 0;
                                                }
                                                if (i14 == 0) {
                                                    c7611n2.f31892e = c7629w7;
                                                    c7611n2.f31893f = bArr6;
                                                    c7611n2.f31897s = publicMetadata5;
                                                    c7611n2.f31884H = bArr5;
                                                    c7611n2.f31885L = bArr7;
                                                    c7611n2.f31886M = publicMetadata4;
                                                    c7611n2.f31890Y = iIntValue;
                                                    c7611n2.f31891Z = 3;
                                                    c7611n2.f31888V1 = i14;
                                                    c7611n2.f31896j2 = 16;
                                                    objM16147c = c7629w7.m16147c(j21, j19, c7611n2);
                                                    if (objM16147c != enumC9174a) {
                                                        c7629w8 = c7629w7;
                                                        bArr8 = bArr5;
                                                        bArr9 = bArr7;
                                                        i15 = 3;
                                                        i16 = iIntValue;
                                                        objM11601G3 = objM16147c;
                                                        publicMetadata6 = publicMetadata5;
                                                        bArr10 = bArr6;
                                                        publicMetadata7 = publicMetadata4;
                                                        i17 = i14;
                                                        if (((Boolean) objM11601G3).booleanValue()) {
                                                            byte[] bArr11117 = bArr8;
                                                            bArr13 = bArr9;
                                                            bArr12 = bArr11117;
                                                            i14 = i17;
                                                            publicMetadata8 = publicMetadata7;
                                                            bArr11 = bArr10;
                                                            z11 = true;
                                                        } else {
                                                            i14 = i17;
                                                            iIntValue = i16;
                                                            publicMetadata4 = publicMetadata7;
                                                            c7629w7 = c7629w8;
                                                            publicMetadata5 = publicMetadata6;
                                                            bArr6 = bArr10;
                                                            bArr7 = bArr9;
                                                            bArr5 = bArr8;
                                                        }
                                                        if (i14 == 0) {
                                                            if (i14 != 0) {
                                                                strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                            } else {
                                                                strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                            }
                                                            AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                            c5518c = c7629w8.f31995l;
                                                            guard = c7629w8.f31996m;
                                                            continuation2 = null;
                                                            c5778a = new C5778a(c7629w8, continuation2, i21);
                                                            AbstractC6405j.m14278f(c5518c, "<this>");
                                                            AbstractC6405j.m14278f(guard, "guard");
                                                            if (guard.compareAndSet(false, true)) {
                                                                AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                            }
                                                        } else {
                                                            if (i14 != 0) {
                                                                strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                            } else {
                                                                strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                            }
                                                            AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                            c5518c = c7629w8.f31995l;
                                                            guard = c7629w8.f31996m;
                                                            continuation2 = null;
                                                            c5778a = new C5778a(c7629w8, continuation2, i21);
                                                            AbstractC6405j.m14278f(c5518c, "<this>");
                                                            AbstractC6405j.m14278f(guard, "guard");
                                                            if (guard.compareAndSet(false, true)) {
                                                                AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                            }
                                                        }
                                                        AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                                        return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                                    }
                                                } else {
                                                    i15 = 3;
                                                }
                                                c7629w8 = c7629w7;
                                                bArr11 = bArr6;
                                                bArr12 = bArr5;
                                                bArr13 = bArr7;
                                                i16 = iIntValue;
                                                publicMetadata6 = publicMetadata5;
                                                publicMetadata8 = publicMetadata4;
                                                z11 = false;
                                                if (i14 == 0) {
                                                    if (i14 != 0) {
                                                        strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                    } else {
                                                        strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                    }
                                                    AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                    c5518c = c7629w8.f31995l;
                                                    guard = c7629w8.f31996m;
                                                    continuation2 = null;
                                                    c5778a = new C5778a(c7629w8, continuation2, i21);
                                                    AbstractC6405j.m14278f(c5518c, "<this>");
                                                    AbstractC6405j.m14278f(guard, "guard");
                                                    if (guard.compareAndSet(false, true)) {
                                                        AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                    }
                                                } else {
                                                    if (i14 != 0) {
                                                        strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                    } else {
                                                        strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                    }
                                                    AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                    c5518c = c7629w8.f31995l;
                                                    guard = c7629w8.f31996m;
                                                    continuation2 = null;
                                                    c5778a = new C5778a(c7629w8, continuation2, i21);
                                                    AbstractC6405j.m14278f(c5518c, "<this>");
                                                    AbstractC6405j.m14278f(guard, "guard");
                                                    if (guard.compareAndSet(false, true)) {
                                                        AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                    }
                                                }
                                                AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                                return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                            }
                                        }
                                    }
                                }
                            }
                            return enumC9174a;
                        case 7:
                            j16 = c7611n2.f31887Q;
                            C7629w c7629w20 = c7611n2.f31892e;
                            AbstractC11267qe.m20542b(objM11601G3);
                            c7629w2 = c7629w20;
                            objM11601G2 = objM11601G3;
                            i21 = 2;
                            lTTModel5 = (LTTModel) objM11601G2;
                            if (lTTModel5 != null) {
                                AbstractC4012c.m11452d("AuthRepositoryImpl", "LTT not found even after successful authentication.", null);
                                throw new C8243b("LTT not found post-authentication", 0, 6);
                            }
                            hex = lTTModel5.getLtt();
                            AbstractC6405j.m14278f(hex, "hex");
                            if (hex.length() % 2 == 0) {
                                throw new IllegalStateException("Must have an even length");
                            }
                            length = hex.length() / 2;
                            bArr = new byte[length];
                            i13 = 0;
                            while (i13 < length) {
                                int i219 = i13 + 1;
                                bArr[i13] = (byte) Integer.parseInt(hex, i13 * 2, i219 * 2, 16);
                                i13 = i219;
                            }
                            publicMetadata = lTTModel5.getPublicMetadata();
                            id2 = lTTModel5.getId();
                            C7414b c7414b18 = c7629w2.f31992i;
                            c7611n2.f31892e = c7629w2;
                            c7611n2.f31893f = bArr;
                            c7611n2.f31897s = publicMetadata;
                            c7611n2.f31884H = c7414b18;
                            c7611n2.f31887Q = j16;
                            c7611n2.f31889X = id2;
                            c7611n2.f31896j2 = 8;
                            objMo14314a = c7414b18.mo14314a(c7611n2);
                            r11 = c7414b18;
                            if (objMo14314a != enumC9174a) {
                                C4208e c4208e11111110 = c7629w2.f31987d;
                                c7611n2.f31892e = c7629w2;
                                c7611n2.f31893f = bArr;
                                c7611n2.f31897s = publicMetadata;
                                c7611n2.f31884H = r11;
                                c7611n2.f31887Q = j16;
                                c7611n2.f31889X = id2;
                                c7611n2.f31896j2 = 9;
                                objM11656K = c4208e11111110.m11656K(id2, c7611n2);
                                if (objM11656K != enumC9174a) {
                                    c7629w4 = c7629w2;
                                    PublicMetadata publicMetadata116 = publicMetadata;
                                    r12 = r11;
                                    j17 = id2;
                                    objM11601G3 = objM11656K;
                                    bArr2 = bArr;
                                    publicMetadata2 = publicMetadata116;
                                    oTTModel = (OTTModel) objM11601G3;
                                    if (oTTModel != null) {
                                        c4208e = c7629w4.f31987d;
                                        id3 = oTTModel.getId();
                                        c7611n2.f31892e = c7629w4;
                                        c7611n2.f31893f = bArr2;
                                        c7611n2.f31897s = publicMetadata2;
                                        c7611n2.f31884H = r12;
                                        c7611n2.f31885L = oTTModel;
                                        c7611n2.f31887Q = j16;
                                        c7611n2.f31889X = j17;
                                        c7611n2.f31896j2 = 10;
                                        if (c4208e.m11677x(id3, c7611n2) != enumC9174a) {
                                            bArr3 = bArr2;
                                            oTTModel2 = oTTModel;
                                            r13 = r12;
                                        }
                                    } else {
                                        bArr3 = bArr2;
                                        oTTModel2 = null;
                                        r13 = r12;
                                    }
                                    r13.mo14315d(null);
                                    if (oTTModel2 == null) {
                                        AbstractC4012c.m11453e("AuthRepositoryImpl", "OTT entry not found. Reissuing OTTs.");
                                        c7611n2.f31892e = c7629w4;
                                        c7611n2.f31893f = bArr3;
                                        c7611n2.f31897s = publicMetadata2;
                                        c7611n2.f31884H = null;
                                        c7611n2.f31885L = null;
                                        c7611n2.f31887Q = j16;
                                        c7611n2.f31889X = j17;
                                        c7611n2.f31896j2 = 11;
                                        if (c7629w4.m16150f(true, true, c7611n2) != enumC9174a) {
                                            publicMetadata3 = publicMetadata2;
                                            bArr4 = bArr3;
                                            c7629w5 = c7629w4;
                                            mutex3 = c7629w5.f31992i;
                                            c7611n2.f31892e = c7629w5;
                                            c7611n2.f31893f = bArr4;
                                            c7611n2.f31897s = publicMetadata3;
                                            c7611n2.f31884H = mutex3;
                                            c7611n2.f31887Q = j16;
                                            c7611n2.f31889X = j17;
                                            c7611n2.f31896j2 = 12;
                                            if (mutex3.mo14314a(c7611n2) != enumC9174a) {
                                                r1 = mutex3;
                                                C4208e c4208e11111111 = c7629w5.f31987d;
                                                c7611n2.f31892e = c7629w5;
                                                c7611n2.f31893f = bArr4;
                                                c7611n2.f31897s = publicMetadata3;
                                                c7611n2.f31884H = r1;
                                                c7611n2.f31887Q = j16;
                                                c7611n2.f31889X = j17;
                                                c7611n2.f31896j2 = 13;
                                                objM11656K2 = c4208e11111111.m11656K(j17, c7611n2);
                                                if (objM11656K2 != enumC9174a) {
                                                    c7629w4 = c7629w5;
                                                    bArr3 = bArr4;
                                                    publicMetadata2 = publicMetadata3;
                                                    r5 = r1;
                                                    objM11601G3 = objM11656K2;
                                                    oTTModel2 = (OTTModel) objM11601G3;
                                                    if (oTTModel2 != null) {
                                                        C4208e c4208e11111112 = c7629w4.f31987d;
                                                        long id111 = oTTModel2.getId();
                                                        c7611n2.f31892e = c7629w4;
                                                        c7611n2.f31893f = bArr3;
                                                        c7611n2.f31897s = publicMetadata2;
                                                        c7611n2.f31884H = r5;
                                                        c7611n2.f31885L = oTTModel2;
                                                        c7611n2.f31887Q = j16;
                                                        c7611n2.f31889X = j17;
                                                        c7611n2.f31896j2 = 14;
                                                        r5 = r5;
                                                        break;
                                                    }
                                                    throw new C8249h("OTT entry not found after issuance", 800300, null, 4);
                                                }
                                            }
                                        }
                                    } else {
                                        str = "AuthRepositoryImpl";
                                        j18 = j16;
                                        c7629w6 = c7629w4;
                                        bArrM21878a = AbstractC12345cd.m21878a(oTTModel2.getOtt());
                                        bArrM21878a2 = AbstractC12345cd.m21878a(oTTModel2.getOttSalt());
                                        publicMetadata4 = oTTModel2.getPublicMetadata();
                                        C4208e c4208e11111113 = c7629w6.f31987d;
                                        c7611n2.f31892e = c7629w6;
                                        c7611n2.f31893f = bArr3;
                                        c7611n2.f31897s = publicMetadata2;
                                        c7611n2.f31884H = bArrM21878a;
                                        c7611n2.f31885L = bArrM21878a2;
                                        c7611n2.f31886M = publicMetadata4;
                                        c7611n2.f31887Q = j18;
                                        c7611n2.f31889X = j17;
                                        c7611n2.f31896j2 = 15;
                                        objM11652F = c4208e11111113.m11652F(j17, c7611n2);
                                        if (objM11652F != enumC9174a) {
                                            byte[] bArr11118 = bArr3;
                                            bArr5 = bArrM21878a;
                                            objM11601G3 = objM11652F;
                                            publicMetadata5 = publicMetadata2;
                                            bArr6 = bArr11118;
                                            bArr7 = bArrM21878a2;
                                            j19 = j18;
                                            j21 = j17;
                                            c7629w7 = c7629w6;
                                            iIntValue = ((Number) objM11601G3).intValue();
                                            C12069i c12069i18 = AbstractC12075o.f45965a;
                                            if (iIntValue < 3) {
                                                i14 = 1;
                                            } else {
                                                i14 = 0;
                                            }
                                            if (i14 == 0) {
                                                c7611n2.f31892e = c7629w7;
                                                c7611n2.f31893f = bArr6;
                                                c7611n2.f31897s = publicMetadata5;
                                                c7611n2.f31884H = bArr5;
                                                c7611n2.f31885L = bArr7;
                                                c7611n2.f31886M = publicMetadata4;
                                                c7611n2.f31890Y = iIntValue;
                                                c7611n2.f31891Z = 3;
                                                c7611n2.f31888V1 = i14;
                                                c7611n2.f31896j2 = 16;
                                                objM16147c = c7629w7.m16147c(j21, j19, c7611n2);
                                                if (objM16147c != enumC9174a) {
                                                    c7629w8 = c7629w7;
                                                    bArr8 = bArr5;
                                                    bArr9 = bArr7;
                                                    i15 = 3;
                                                    i16 = iIntValue;
                                                    objM11601G3 = objM16147c;
                                                    publicMetadata6 = publicMetadata5;
                                                    bArr10 = bArr6;
                                                    publicMetadata7 = publicMetadata4;
                                                    i17 = i14;
                                                    if (((Boolean) objM11601G3).booleanValue()) {
                                                        byte[] bArr11119 = bArr8;
                                                        bArr13 = bArr9;
                                                        bArr12 = bArr11119;
                                                        i14 = i17;
                                                        publicMetadata8 = publicMetadata7;
                                                        bArr11 = bArr10;
                                                        z11 = true;
                                                    } else {
                                                        i14 = i17;
                                                        iIntValue = i16;
                                                        publicMetadata4 = publicMetadata7;
                                                        c7629w7 = c7629w8;
                                                        publicMetadata5 = publicMetadata6;
                                                        bArr6 = bArr10;
                                                        bArr7 = bArr9;
                                                        bArr5 = bArr8;
                                                    }
                                                    if (i14 == 0) {
                                                        if (i14 != 0) {
                                                            strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                        } else {
                                                            strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                        }
                                                        AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                        c5518c = c7629w8.f31995l;
                                                        guard = c7629w8.f31996m;
                                                        continuation2 = null;
                                                        c5778a = new C5778a(c7629w8, continuation2, i21);
                                                        AbstractC6405j.m14278f(c5518c, "<this>");
                                                        AbstractC6405j.m14278f(guard, "guard");
                                                        if (guard.compareAndSet(false, true)) {
                                                            AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                        }
                                                    } else {
                                                        if (i14 != 0) {
                                                            strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                        } else {
                                                            strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                        }
                                                        AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                        c5518c = c7629w8.f31995l;
                                                        guard = c7629w8.f31996m;
                                                        continuation2 = null;
                                                        c5778a = new C5778a(c7629w8, continuation2, i21);
                                                        AbstractC6405j.m14278f(c5518c, "<this>");
                                                        AbstractC6405j.m14278f(guard, "guard");
                                                        if (guard.compareAndSet(false, true)) {
                                                            AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                        }
                                                    }
                                                    AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                                    return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                                }
                                            } else {
                                                i15 = 3;
                                            }
                                            c7629w8 = c7629w7;
                                            bArr11 = bArr6;
                                            bArr12 = bArr5;
                                            bArr13 = bArr7;
                                            i16 = iIntValue;
                                            publicMetadata6 = publicMetadata5;
                                            publicMetadata8 = publicMetadata4;
                                            z11 = false;
                                            if (i14 == 0) {
                                                if (i14 != 0) {
                                                    strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                } else {
                                                    strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                }
                                                AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                c5518c = c7629w8.f31995l;
                                                guard = c7629w8.f31996m;
                                                continuation2 = null;
                                                c5778a = new C5778a(c7629w8, continuation2, i21);
                                                AbstractC6405j.m14278f(c5518c, "<this>");
                                                AbstractC6405j.m14278f(guard, "guard");
                                                if (guard.compareAndSet(false, true)) {
                                                    AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                }
                                            } else {
                                                if (i14 != 0) {
                                                    strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                } else {
                                                    strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                }
                                                AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                c5518c = c7629w8.f31995l;
                                                guard = c7629w8.f31996m;
                                                continuation2 = null;
                                                c5778a = new C5778a(c7629w8, continuation2, i21);
                                                AbstractC6405j.m14278f(c5518c, "<this>");
                                                AbstractC6405j.m14278f(guard, "guard");
                                                if (guard.compareAndSet(false, true)) {
                                                    AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                }
                                            }
                                            AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                            return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                        }
                                    }
                                }
                            }
                            return enumC9174a;
                        case 8:
                            long j33 = c7611n2.f31889X;
                            j16 = c7611n2.f31887Q;
                            Mutex mutex6 = (Mutex) c7611n2.f31884H;
                            publicMetadata = (PublicMetadata) c7611n2.f31897s;
                            bArr = (byte[]) c7611n2.f31893f;
                            C7629w c7629w21 = c7611n2.f31892e;
                            AbstractC11267qe.m20542b(objM11601G3);
                            r11 = mutex6;
                            id2 = j33;
                            c7629w2 = c7629w21;
                            i21 = 2;
                            C4208e c4208e11111114 = c7629w2.f31987d;
                            c7611n2.f31892e = c7629w2;
                            c7611n2.f31893f = bArr;
                            c7611n2.f31897s = publicMetadata;
                            c7611n2.f31884H = r11;
                            c7611n2.f31887Q = j16;
                            c7611n2.f31889X = id2;
                            c7611n2.f31896j2 = 9;
                            objM11656K = c4208e11111114.m11656K(id2, c7611n2);
                            if (objM11656K != enumC9174a) {
                                c7629w4 = c7629w2;
                                PublicMetadata publicMetadata117 = publicMetadata;
                                r12 = r11;
                                j17 = id2;
                                objM11601G3 = objM11656K;
                                bArr2 = bArr;
                                publicMetadata2 = publicMetadata117;
                                oTTModel = (OTTModel) objM11601G3;
                                if (oTTModel != null) {
                                    c4208e = c7629w4.f31987d;
                                    id3 = oTTModel.getId();
                                    c7611n2.f31892e = c7629w4;
                                    c7611n2.f31893f = bArr2;
                                    c7611n2.f31897s = publicMetadata2;
                                    c7611n2.f31884H = r12;
                                    c7611n2.f31885L = oTTModel;
                                    c7611n2.f31887Q = j16;
                                    c7611n2.f31889X = j17;
                                    c7611n2.f31896j2 = 10;
                                    if (c4208e.m11677x(id3, c7611n2) != enumC9174a) {
                                        bArr3 = bArr2;
                                        oTTModel2 = oTTModel;
                                        r13 = r12;
                                    }
                                } else {
                                    bArr3 = bArr2;
                                    oTTModel2 = null;
                                    r13 = r12;
                                }
                                r13.mo14315d(null);
                                if (oTTModel2 == null) {
                                    AbstractC4012c.m11453e("AuthRepositoryImpl", "OTT entry not found. Reissuing OTTs.");
                                    c7611n2.f31892e = c7629w4;
                                    c7611n2.f31893f = bArr3;
                                    c7611n2.f31897s = publicMetadata2;
                                    c7611n2.f31884H = null;
                                    c7611n2.f31885L = null;
                                    c7611n2.f31887Q = j16;
                                    c7611n2.f31889X = j17;
                                    c7611n2.f31896j2 = 11;
                                    if (c7629w4.m16150f(true, true, c7611n2) != enumC9174a) {
                                        publicMetadata3 = publicMetadata2;
                                        bArr4 = bArr3;
                                        c7629w5 = c7629w4;
                                        mutex3 = c7629w5.f31992i;
                                        c7611n2.f31892e = c7629w5;
                                        c7611n2.f31893f = bArr4;
                                        c7611n2.f31897s = publicMetadata3;
                                        c7611n2.f31884H = mutex3;
                                        c7611n2.f31887Q = j16;
                                        c7611n2.f31889X = j17;
                                        c7611n2.f31896j2 = 12;
                                        if (mutex3.mo14314a(c7611n2) != enumC9174a) {
                                            r1 = mutex3;
                                            C4208e c4208e11111115 = c7629w5.f31987d;
                                            c7611n2.f31892e = c7629w5;
                                            c7611n2.f31893f = bArr4;
                                            c7611n2.f31897s = publicMetadata3;
                                            c7611n2.f31884H = r1;
                                            c7611n2.f31887Q = j16;
                                            c7611n2.f31889X = j17;
                                            c7611n2.f31896j2 = 13;
                                            objM11656K2 = c4208e11111115.m11656K(j17, c7611n2);
                                            if (objM11656K2 != enumC9174a) {
                                                c7629w4 = c7629w5;
                                                bArr3 = bArr4;
                                                publicMetadata2 = publicMetadata3;
                                                r5 = r1;
                                                objM11601G3 = objM11656K2;
                                                oTTModel2 = (OTTModel) objM11601G3;
                                                if (oTTModel2 != null) {
                                                    C4208e c4208e11111116 = c7629w4.f31987d;
                                                    long id112 = oTTModel2.getId();
                                                    c7611n2.f31892e = c7629w4;
                                                    c7611n2.f31893f = bArr3;
                                                    c7611n2.f31897s = publicMetadata2;
                                                    c7611n2.f31884H = r5;
                                                    c7611n2.f31885L = oTTModel2;
                                                    c7611n2.f31887Q = j16;
                                                    c7611n2.f31889X = j17;
                                                    c7611n2.f31896j2 = 14;
                                                    r5 = r5;
                                                    break;
                                                }
                                                throw new C8249h("OTT entry not found after issuance", 800300, null, 4);
                                            }
                                        }
                                    }
                                } else {
                                    str = "AuthRepositoryImpl";
                                    j18 = j16;
                                    c7629w6 = c7629w4;
                                    bArrM21878a = AbstractC12345cd.m21878a(oTTModel2.getOtt());
                                    bArrM21878a2 = AbstractC12345cd.m21878a(oTTModel2.getOttSalt());
                                    publicMetadata4 = oTTModel2.getPublicMetadata();
                                    C4208e c4208e11111117 = c7629w6.f31987d;
                                    c7611n2.f31892e = c7629w6;
                                    c7611n2.f31893f = bArr3;
                                    c7611n2.f31897s = publicMetadata2;
                                    c7611n2.f31884H = bArrM21878a;
                                    c7611n2.f31885L = bArrM21878a2;
                                    c7611n2.f31886M = publicMetadata4;
                                    c7611n2.f31887Q = j18;
                                    c7611n2.f31889X = j17;
                                    c7611n2.f31896j2 = 15;
                                    objM11652F = c4208e11111117.m11652F(j17, c7611n2);
                                    if (objM11652F != enumC9174a) {
                                        byte[] bArr111110 = bArr3;
                                        bArr5 = bArrM21878a;
                                        objM11601G3 = objM11652F;
                                        publicMetadata5 = publicMetadata2;
                                        bArr6 = bArr111110;
                                        bArr7 = bArrM21878a2;
                                        j19 = j18;
                                        j21 = j17;
                                        c7629w7 = c7629w6;
                                        iIntValue = ((Number) objM11601G3).intValue();
                                        C12069i c12069i19 = AbstractC12075o.f45965a;
                                        if (iIntValue < 3) {
                                            i14 = 1;
                                        } else {
                                            i14 = 0;
                                        }
                                        if (i14 == 0) {
                                            c7611n2.f31892e = c7629w7;
                                            c7611n2.f31893f = bArr6;
                                            c7611n2.f31897s = publicMetadata5;
                                            c7611n2.f31884H = bArr5;
                                            c7611n2.f31885L = bArr7;
                                            c7611n2.f31886M = publicMetadata4;
                                            c7611n2.f31890Y = iIntValue;
                                            c7611n2.f31891Z = 3;
                                            c7611n2.f31888V1 = i14;
                                            c7611n2.f31896j2 = 16;
                                            objM16147c = c7629w7.m16147c(j21, j19, c7611n2);
                                            if (objM16147c != enumC9174a) {
                                                c7629w8 = c7629w7;
                                                bArr8 = bArr5;
                                                bArr9 = bArr7;
                                                i15 = 3;
                                                i16 = iIntValue;
                                                objM11601G3 = objM16147c;
                                                publicMetadata6 = publicMetadata5;
                                                bArr10 = bArr6;
                                                publicMetadata7 = publicMetadata4;
                                                i17 = i14;
                                                if (((Boolean) objM11601G3).booleanValue()) {
                                                    byte[] bArr111111 = bArr8;
                                                    bArr13 = bArr9;
                                                    bArr12 = bArr111111;
                                                    i14 = i17;
                                                    publicMetadata8 = publicMetadata7;
                                                    bArr11 = bArr10;
                                                    z11 = true;
                                                } else {
                                                    i14 = i17;
                                                    iIntValue = i16;
                                                    publicMetadata4 = publicMetadata7;
                                                    c7629w7 = c7629w8;
                                                    publicMetadata5 = publicMetadata6;
                                                    bArr6 = bArr10;
                                                    bArr7 = bArr9;
                                                    bArr5 = bArr8;
                                                }
                                                if (i14 == 0) {
                                                    if (i14 != 0) {
                                                        strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                    } else {
                                                        strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                    }
                                                    AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                    c5518c = c7629w8.f31995l;
                                                    guard = c7629w8.f31996m;
                                                    continuation2 = null;
                                                    c5778a = new C5778a(c7629w8, continuation2, i21);
                                                    AbstractC6405j.m14278f(c5518c, "<this>");
                                                    AbstractC6405j.m14278f(guard, "guard");
                                                    if (guard.compareAndSet(false, true)) {
                                                        AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                    }
                                                } else {
                                                    if (i14 != 0) {
                                                        strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                    } else {
                                                        strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                    }
                                                    AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                    c5518c = c7629w8.f31995l;
                                                    guard = c7629w8.f31996m;
                                                    continuation2 = null;
                                                    c5778a = new C5778a(c7629w8, continuation2, i21);
                                                    AbstractC6405j.m14278f(c5518c, "<this>");
                                                    AbstractC6405j.m14278f(guard, "guard");
                                                    if (guard.compareAndSet(false, true)) {
                                                        AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                    }
                                                }
                                                AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                                return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                            }
                                        } else {
                                            i15 = 3;
                                        }
                                        c7629w8 = c7629w7;
                                        bArr11 = bArr6;
                                        bArr12 = bArr5;
                                        bArr13 = bArr7;
                                        i16 = iIntValue;
                                        publicMetadata6 = publicMetadata5;
                                        publicMetadata8 = publicMetadata4;
                                        z11 = false;
                                        if (i14 == 0) {
                                            if (i14 != 0) {
                                                strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                            } else {
                                                strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                            }
                                            AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                            c5518c = c7629w8.f31995l;
                                            guard = c7629w8.f31996m;
                                            continuation2 = null;
                                            c5778a = new C5778a(c7629w8, continuation2, i21);
                                            AbstractC6405j.m14278f(c5518c, "<this>");
                                            AbstractC6405j.m14278f(guard, "guard");
                                            if (guard.compareAndSet(false, true)) {
                                                AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                            }
                                        } else {
                                            if (i14 != 0) {
                                                strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                            } else {
                                                strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                            }
                                            AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                            c5518c = c7629w8.f31995l;
                                            guard = c7629w8.f31996m;
                                            continuation2 = null;
                                            c5778a = new C5778a(c7629w8, continuation2, i21);
                                            AbstractC6405j.m14278f(c5518c, "<this>");
                                            AbstractC6405j.m14278f(guard, "guard");
                                            if (guard.compareAndSet(false, true)) {
                                                AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                            }
                                        }
                                        AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                        return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                    }
                                }
                            }
                            return enumC9174a;
                        case 9:
                            j17 = c7611n2.f31889X;
                            j16 = c7611n2.f31887Q;
                            Mutex mutex7 = (Mutex) c7611n2.f31884H;
                            PublicMetadata publicMetadata20 = (PublicMetadata) c7611n2.f31897s;
                            byte[] bArr20 = (byte[]) c7611n2.f31893f;
                            C7629w c7629w22 = c7611n2.f31892e;
                            AbstractC11267qe.m20542b(objM11601G3);
                            publicMetadata2 = publicMetadata20;
                            bArr2 = bArr20;
                            c7629w4 = c7629w22;
                            i21 = 2;
                            r12 = mutex7;
                            oTTModel = (OTTModel) objM11601G3;
                            if (oTTModel != null) {
                                c4208e = c7629w4.f31987d;
                                id3 = oTTModel.getId();
                                c7611n2.f31892e = c7629w4;
                                c7611n2.f31893f = bArr2;
                                c7611n2.f31897s = publicMetadata2;
                                c7611n2.f31884H = r12;
                                c7611n2.f31885L = oTTModel;
                                c7611n2.f31887Q = j16;
                                c7611n2.f31889X = j17;
                                c7611n2.f31896j2 = 10;
                                if (c4208e.m11677x(id3, c7611n2) != enumC9174a) {
                                    bArr3 = bArr2;
                                    oTTModel2 = oTTModel;
                                    r13 = r12;
                                }
                                return enumC9174a;
                            }
                            bArr3 = bArr2;
                            oTTModel2 = null;
                            r13 = r12;
                            r13.mo14315d(null);
                            if (oTTModel2 == null) {
                                AbstractC4012c.m11453e("AuthRepositoryImpl", "OTT entry not found. Reissuing OTTs.");
                                c7611n2.f31892e = c7629w4;
                                c7611n2.f31893f = bArr3;
                                c7611n2.f31897s = publicMetadata2;
                                c7611n2.f31884H = null;
                                c7611n2.f31885L = null;
                                c7611n2.f31887Q = j16;
                                c7611n2.f31889X = j17;
                                c7611n2.f31896j2 = 11;
                                if (c7629w4.m16150f(true, true, c7611n2) != enumC9174a) {
                                    publicMetadata3 = publicMetadata2;
                                    bArr4 = bArr3;
                                    c7629w5 = c7629w4;
                                    mutex3 = c7629w5.f31992i;
                                    c7611n2.f31892e = c7629w5;
                                    c7611n2.f31893f = bArr4;
                                    c7611n2.f31897s = publicMetadata3;
                                    c7611n2.f31884H = mutex3;
                                    c7611n2.f31887Q = j16;
                                    c7611n2.f31889X = j17;
                                    c7611n2.f31896j2 = 12;
                                    if (mutex3.mo14314a(c7611n2) != enumC9174a) {
                                        r1 = mutex3;
                                        C4208e c4208e11111118 = c7629w5.f31987d;
                                        c7611n2.f31892e = c7629w5;
                                        c7611n2.f31893f = bArr4;
                                        c7611n2.f31897s = publicMetadata3;
                                        c7611n2.f31884H = r1;
                                        c7611n2.f31887Q = j16;
                                        c7611n2.f31889X = j17;
                                        c7611n2.f31896j2 = 13;
                                        objM11656K2 = c4208e11111118.m11656K(j17, c7611n2);
                                        if (objM11656K2 != enumC9174a) {
                                            c7629w4 = c7629w5;
                                            bArr3 = bArr4;
                                            publicMetadata2 = publicMetadata3;
                                            r5 = r1;
                                            objM11601G3 = objM11656K2;
                                            oTTModel2 = (OTTModel) objM11601G3;
                                            if (oTTModel2 != null) {
                                                C4208e c4208e11111119 = c7629w4.f31987d;
                                                long id113 = oTTModel2.getId();
                                                c7611n2.f31892e = c7629w4;
                                                c7611n2.f31893f = bArr3;
                                                c7611n2.f31897s = publicMetadata2;
                                                c7611n2.f31884H = r5;
                                                c7611n2.f31885L = oTTModel2;
                                                c7611n2.f31887Q = j16;
                                                c7611n2.f31889X = j17;
                                                c7611n2.f31896j2 = 14;
                                                r5 = r5;
                                                break;
                                            }
                                            throw new C8249h("OTT entry not found after issuance", 800300, null, 4);
                                        }
                                    }
                                }
                            } else {
                                str = "AuthRepositoryImpl";
                                j18 = j16;
                                c7629w6 = c7629w4;
                                bArrM21878a = AbstractC12345cd.m21878a(oTTModel2.getOtt());
                                bArrM21878a2 = AbstractC12345cd.m21878a(oTTModel2.getOttSalt());
                                publicMetadata4 = oTTModel2.getPublicMetadata();
                                C4208e c4208e111111110 = c7629w6.f31987d;
                                c7611n2.f31892e = c7629w6;
                                c7611n2.f31893f = bArr3;
                                c7611n2.f31897s = publicMetadata2;
                                c7611n2.f31884H = bArrM21878a;
                                c7611n2.f31885L = bArrM21878a2;
                                c7611n2.f31886M = publicMetadata4;
                                c7611n2.f31887Q = j18;
                                c7611n2.f31889X = j17;
                                c7611n2.f31896j2 = 15;
                                objM11652F = c4208e111111110.m11652F(j17, c7611n2);
                                if (objM11652F != enumC9174a) {
                                    byte[] bArr111112 = bArr3;
                                    bArr5 = bArrM21878a;
                                    objM11601G3 = objM11652F;
                                    publicMetadata5 = publicMetadata2;
                                    bArr6 = bArr111112;
                                    bArr7 = bArrM21878a2;
                                    j19 = j18;
                                    j21 = j17;
                                    c7629w7 = c7629w6;
                                    iIntValue = ((Number) objM11601G3).intValue();
                                    C12069i c12069i110 = AbstractC12075o.f45965a;
                                    if (iIntValue < 3) {
                                        i14 = 1;
                                    } else {
                                        i14 = 0;
                                    }
                                    if (i14 == 0) {
                                        c7611n2.f31892e = c7629w7;
                                        c7611n2.f31893f = bArr6;
                                        c7611n2.f31897s = publicMetadata5;
                                        c7611n2.f31884H = bArr5;
                                        c7611n2.f31885L = bArr7;
                                        c7611n2.f31886M = publicMetadata4;
                                        c7611n2.f31890Y = iIntValue;
                                        c7611n2.f31891Z = 3;
                                        c7611n2.f31888V1 = i14;
                                        c7611n2.f31896j2 = 16;
                                        objM16147c = c7629w7.m16147c(j21, j19, c7611n2);
                                        if (objM16147c != enumC9174a) {
                                            c7629w8 = c7629w7;
                                            bArr8 = bArr5;
                                            bArr9 = bArr7;
                                            i15 = 3;
                                            i16 = iIntValue;
                                            objM11601G3 = objM16147c;
                                            publicMetadata6 = publicMetadata5;
                                            bArr10 = bArr6;
                                            publicMetadata7 = publicMetadata4;
                                            i17 = i14;
                                            if (((Boolean) objM11601G3).booleanValue()) {
                                                byte[] bArr111113 = bArr8;
                                                bArr13 = bArr9;
                                                bArr12 = bArr111113;
                                                i14 = i17;
                                                publicMetadata8 = publicMetadata7;
                                                bArr11 = bArr10;
                                                z11 = true;
                                            } else {
                                                i14 = i17;
                                                iIntValue = i16;
                                                publicMetadata4 = publicMetadata7;
                                                c7629w7 = c7629w8;
                                                publicMetadata5 = publicMetadata6;
                                                bArr6 = bArr10;
                                                bArr7 = bArr9;
                                                bArr5 = bArr8;
                                            }
                                            if (i14 == 0) {
                                                if (i14 != 0) {
                                                    strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                } else {
                                                    strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                }
                                                AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                c5518c = c7629w8.f31995l;
                                                guard = c7629w8.f31996m;
                                                continuation2 = null;
                                                c5778a = new C5778a(c7629w8, continuation2, i21);
                                                AbstractC6405j.m14278f(c5518c, "<this>");
                                                AbstractC6405j.m14278f(guard, "guard");
                                                if (guard.compareAndSet(false, true)) {
                                                    AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                }
                                            } else {
                                                if (i14 != 0) {
                                                    strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                } else {
                                                    strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                }
                                                AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                c5518c = c7629w8.f31995l;
                                                guard = c7629w8.f31996m;
                                                continuation2 = null;
                                                c5778a = new C5778a(c7629w8, continuation2, i21);
                                                AbstractC6405j.m14278f(c5518c, "<this>");
                                                AbstractC6405j.m14278f(guard, "guard");
                                                if (guard.compareAndSet(false, true)) {
                                                    AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                }
                                            }
                                            AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                            return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                        }
                                    } else {
                                        i15 = 3;
                                    }
                                    c7629w8 = c7629w7;
                                    bArr11 = bArr6;
                                    bArr12 = bArr5;
                                    bArr13 = bArr7;
                                    i16 = iIntValue;
                                    publicMetadata6 = publicMetadata5;
                                    publicMetadata8 = publicMetadata4;
                                    z11 = false;
                                    if (i14 == 0) {
                                        if (i14 != 0) {
                                            strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                        } else {
                                            strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                        }
                                        AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                        c5518c = c7629w8.f31995l;
                                        guard = c7629w8.f31996m;
                                        continuation2 = null;
                                        c5778a = new C5778a(c7629w8, continuation2, i21);
                                        AbstractC6405j.m14278f(c5518c, "<this>");
                                        AbstractC6405j.m14278f(guard, "guard");
                                        if (guard.compareAndSet(false, true)) {
                                            AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                        }
                                    } else {
                                        if (i14 != 0) {
                                            strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                        } else {
                                            strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                        }
                                        AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                        c5518c = c7629w8.f31995l;
                                        guard = c7629w8.f31996m;
                                        continuation2 = null;
                                        c5778a = new C5778a(c7629w8, continuation2, i21);
                                        AbstractC6405j.m14278f(c5518c, "<this>");
                                        AbstractC6405j.m14278f(guard, "guard");
                                        if (guard.compareAndSet(false, true)) {
                                            AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                        }
                                    }
                                    AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                    return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                }
                            }
                            return enumC9174a;
                        case 10:
                            j17 = c7611n2.f31889X;
                            j16 = c7611n2.f31887Q;
                            oTTModel2 = (OTTModel) c7611n2.f31885L;
                            Mutex mutex8 = (Mutex) c7611n2.f31884H;
                            publicMetadata2 = (PublicMetadata) c7611n2.f31897s;
                            bArr3 = (byte[]) c7611n2.f31893f;
                            c7629w4 = c7611n2.f31892e;
                            AbstractC11267qe.m20542b(objM11601G3);
                            i21 = 2;
                            r13 = mutex8;
                            r13.mo14315d(null);
                            if (oTTModel2 == null) {
                                AbstractC4012c.m11453e("AuthRepositoryImpl", "OTT entry not found. Reissuing OTTs.");
                                c7611n2.f31892e = c7629w4;
                                c7611n2.f31893f = bArr3;
                                c7611n2.f31897s = publicMetadata2;
                                c7611n2.f31884H = null;
                                c7611n2.f31885L = null;
                                c7611n2.f31887Q = j16;
                                c7611n2.f31889X = j17;
                                c7611n2.f31896j2 = 11;
                                if (c7629w4.m16150f(true, true, c7611n2) != enumC9174a) {
                                    publicMetadata3 = publicMetadata2;
                                    bArr4 = bArr3;
                                    c7629w5 = c7629w4;
                                    mutex3 = c7629w5.f31992i;
                                    c7611n2.f31892e = c7629w5;
                                    c7611n2.f31893f = bArr4;
                                    c7611n2.f31897s = publicMetadata3;
                                    c7611n2.f31884H = mutex3;
                                    c7611n2.f31887Q = j16;
                                    c7611n2.f31889X = j17;
                                    c7611n2.f31896j2 = 12;
                                    if (mutex3.mo14314a(c7611n2) != enumC9174a) {
                                        r1 = mutex3;
                                        C4208e c4208e111111111 = c7629w5.f31987d;
                                        c7611n2.f31892e = c7629w5;
                                        c7611n2.f31893f = bArr4;
                                        c7611n2.f31897s = publicMetadata3;
                                        c7611n2.f31884H = r1;
                                        c7611n2.f31887Q = j16;
                                        c7611n2.f31889X = j17;
                                        c7611n2.f31896j2 = 13;
                                        objM11656K2 = c4208e111111111.m11656K(j17, c7611n2);
                                        if (objM11656K2 != enumC9174a) {
                                            c7629w4 = c7629w5;
                                            bArr3 = bArr4;
                                            publicMetadata2 = publicMetadata3;
                                            r5 = r1;
                                            objM11601G3 = objM11656K2;
                                            oTTModel2 = (OTTModel) objM11601G3;
                                            if (oTTModel2 != null) {
                                                C4208e c4208e111111112 = c7629w4.f31987d;
                                                long id114 = oTTModel2.getId();
                                                c7611n2.f31892e = c7629w4;
                                                c7611n2.f31893f = bArr3;
                                                c7611n2.f31897s = publicMetadata2;
                                                c7611n2.f31884H = r5;
                                                c7611n2.f31885L = oTTModel2;
                                                c7611n2.f31887Q = j16;
                                                c7611n2.f31889X = j17;
                                                c7611n2.f31896j2 = 14;
                                                r5 = r5;
                                                break;
                                            }
                                            throw new C8249h("OTT entry not found after issuance", 800300, null, 4);
                                        }
                                    }
                                }
                            } else {
                                str = "AuthRepositoryImpl";
                                j18 = j16;
                                c7629w6 = c7629w4;
                                bArrM21878a = AbstractC12345cd.m21878a(oTTModel2.getOtt());
                                bArrM21878a2 = AbstractC12345cd.m21878a(oTTModel2.getOttSalt());
                                publicMetadata4 = oTTModel2.getPublicMetadata();
                                C4208e c4208e111111113 = c7629w6.f31987d;
                                c7611n2.f31892e = c7629w6;
                                c7611n2.f31893f = bArr3;
                                c7611n2.f31897s = publicMetadata2;
                                c7611n2.f31884H = bArrM21878a;
                                c7611n2.f31885L = bArrM21878a2;
                                c7611n2.f31886M = publicMetadata4;
                                c7611n2.f31887Q = j18;
                                c7611n2.f31889X = j17;
                                c7611n2.f31896j2 = 15;
                                objM11652F = c4208e111111113.m11652F(j17, c7611n2);
                                if (objM11652F != enumC9174a) {
                                    byte[] bArr111114 = bArr3;
                                    bArr5 = bArrM21878a;
                                    objM11601G3 = objM11652F;
                                    publicMetadata5 = publicMetadata2;
                                    bArr6 = bArr111114;
                                    bArr7 = bArrM21878a2;
                                    j19 = j18;
                                    j21 = j17;
                                    c7629w7 = c7629w6;
                                    iIntValue = ((Number) objM11601G3).intValue();
                                    C12069i c12069i111 = AbstractC12075o.f45965a;
                                    if (iIntValue < 3) {
                                        i14 = 1;
                                    } else {
                                        i14 = 0;
                                    }
                                    if (i14 == 0) {
                                        c7611n2.f31892e = c7629w7;
                                        c7611n2.f31893f = bArr6;
                                        c7611n2.f31897s = publicMetadata5;
                                        c7611n2.f31884H = bArr5;
                                        c7611n2.f31885L = bArr7;
                                        c7611n2.f31886M = publicMetadata4;
                                        c7611n2.f31890Y = iIntValue;
                                        c7611n2.f31891Z = 3;
                                        c7611n2.f31888V1 = i14;
                                        c7611n2.f31896j2 = 16;
                                        objM16147c = c7629w7.m16147c(j21, j19, c7611n2);
                                        if (objM16147c != enumC9174a) {
                                            c7629w8 = c7629w7;
                                            bArr8 = bArr5;
                                            bArr9 = bArr7;
                                            i15 = 3;
                                            i16 = iIntValue;
                                            objM11601G3 = objM16147c;
                                            publicMetadata6 = publicMetadata5;
                                            bArr10 = bArr6;
                                            publicMetadata7 = publicMetadata4;
                                            i17 = i14;
                                            if (((Boolean) objM11601G3).booleanValue()) {
                                                byte[] bArr111115 = bArr8;
                                                bArr13 = bArr9;
                                                bArr12 = bArr111115;
                                                i14 = i17;
                                                publicMetadata8 = publicMetadata7;
                                                bArr11 = bArr10;
                                                z11 = true;
                                            } else {
                                                i14 = i17;
                                                iIntValue = i16;
                                                publicMetadata4 = publicMetadata7;
                                                c7629w7 = c7629w8;
                                                publicMetadata5 = publicMetadata6;
                                                bArr6 = bArr10;
                                                bArr7 = bArr9;
                                                bArr5 = bArr8;
                                            }
                                            if (i14 == 0) {
                                                if (i14 != 0) {
                                                    strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                } else {
                                                    strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                }
                                                AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                c5518c = c7629w8.f31995l;
                                                guard = c7629w8.f31996m;
                                                continuation2 = null;
                                                c5778a = new C5778a(c7629w8, continuation2, i21);
                                                AbstractC6405j.m14278f(c5518c, "<this>");
                                                AbstractC6405j.m14278f(guard, "guard");
                                                if (guard.compareAndSet(false, true)) {
                                                    AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                }
                                            } else {
                                                if (i14 != 0) {
                                                    strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                } else {
                                                    strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                }
                                                AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                c5518c = c7629w8.f31995l;
                                                guard = c7629w8.f31996m;
                                                continuation2 = null;
                                                c5778a = new C5778a(c7629w8, continuation2, i21);
                                                AbstractC6405j.m14278f(c5518c, "<this>");
                                                AbstractC6405j.m14278f(guard, "guard");
                                                if (guard.compareAndSet(false, true)) {
                                                    AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                }
                                            }
                                            AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                            return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                        }
                                    } else {
                                        i15 = 3;
                                    }
                                    c7629w8 = c7629w7;
                                    bArr11 = bArr6;
                                    bArr12 = bArr5;
                                    bArr13 = bArr7;
                                    i16 = iIntValue;
                                    publicMetadata6 = publicMetadata5;
                                    publicMetadata8 = publicMetadata4;
                                    z11 = false;
                                    if (i14 == 0) {
                                        if (i14 != 0) {
                                            strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                        } else {
                                            strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                        }
                                        AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                        c5518c = c7629w8.f31995l;
                                        guard = c7629w8.f31996m;
                                        continuation2 = null;
                                        c5778a = new C5778a(c7629w8, continuation2, i21);
                                        AbstractC6405j.m14278f(c5518c, "<this>");
                                        AbstractC6405j.m14278f(guard, "guard");
                                        if (guard.compareAndSet(false, true)) {
                                            AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                        }
                                    } else {
                                        if (i14 != 0) {
                                            strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                        } else {
                                            strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                        }
                                        AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                        c5518c = c7629w8.f31995l;
                                        guard = c7629w8.f31996m;
                                        continuation2 = null;
                                        c5778a = new C5778a(c7629w8, continuation2, i21);
                                        AbstractC6405j.m14278f(c5518c, "<this>");
                                        AbstractC6405j.m14278f(guard, "guard");
                                        if (guard.compareAndSet(false, true)) {
                                            AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                        }
                                    }
                                    AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                    return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                }
                            }
                            return enumC9174a;
                        case 11:
                            j17 = c7611n2.f31889X;
                            j16 = c7611n2.f31887Q;
                            PublicMetadata publicMetadata21 = (PublicMetadata) c7611n2.f31897s;
                            byte[] bArr21 = (byte[]) c7611n2.f31893f;
                            C7629w c7629w23 = c7611n2.f31892e;
                            AbstractC11267qe.m20542b(objM11601G3);
                            c7629w5 = c7629w23;
                            i21 = 2;
                            bArr4 = bArr21;
                            publicMetadata3 = publicMetadata21;
                            mutex3 = c7629w5.f31992i;
                            c7611n2.f31892e = c7629w5;
                            c7611n2.f31893f = bArr4;
                            c7611n2.f31897s = publicMetadata3;
                            c7611n2.f31884H = mutex3;
                            c7611n2.f31887Q = j16;
                            c7611n2.f31889X = j17;
                            c7611n2.f31896j2 = 12;
                            if (mutex3.mo14314a(c7611n2) != enumC9174a) {
                                r1 = mutex3;
                                C4208e c4208e111111114 = c7629w5.f31987d;
                                c7611n2.f31892e = c7629w5;
                                c7611n2.f31893f = bArr4;
                                c7611n2.f31897s = publicMetadata3;
                                c7611n2.f31884H = r1;
                                c7611n2.f31887Q = j16;
                                c7611n2.f31889X = j17;
                                c7611n2.f31896j2 = 13;
                                objM11656K2 = c4208e111111114.m11656K(j17, c7611n2);
                                if (objM11656K2 != enumC9174a) {
                                    c7629w4 = c7629w5;
                                    bArr3 = bArr4;
                                    publicMetadata2 = publicMetadata3;
                                    r5 = r1;
                                    objM11601G3 = objM11656K2;
                                    oTTModel2 = (OTTModel) objM11601G3;
                                    if (oTTModel2 != null) {
                                        C4208e c4208e111111115 = c7629w4.f31987d;
                                        long id115 = oTTModel2.getId();
                                        c7611n2.f31892e = c7629w4;
                                        c7611n2.f31893f = bArr3;
                                        c7611n2.f31897s = publicMetadata2;
                                        c7611n2.f31884H = r5;
                                        c7611n2.f31885L = oTTModel2;
                                        c7611n2.f31887Q = j16;
                                        c7611n2.f31889X = j17;
                                        c7611n2.f31896j2 = 14;
                                        r5 = r5;
                                        break;
                                    }
                                    throw new C8249h("OTT entry not found after issuance", 800300, null, 4);
                                }
                            }
                            return enumC9174a;
                        case 12:
                            j17 = c7611n2.f31889X;
                            j16 = c7611n2.f31887Q;
                            mutex3 = (Mutex) c7611n2.f31884H;
                            publicMetadata3 = (PublicMetadata) c7611n2.f31897s;
                            bArr4 = (byte[]) c7611n2.f31893f;
                            c7629w5 = c7611n2.f31892e;
                            AbstractC11267qe.m20542b(objM11601G3);
                            i21 = 2;
                            r1 = mutex3;
                            C4208e c4208e111111116 = c7629w5.f31987d;
                            c7611n2.f31892e = c7629w5;
                            c7611n2.f31893f = bArr4;
                            c7611n2.f31897s = publicMetadata3;
                            c7611n2.f31884H = r1;
                            c7611n2.f31887Q = j16;
                            c7611n2.f31889X = j17;
                            c7611n2.f31896j2 = 13;
                            objM11656K2 = c4208e111111116.m11656K(j17, c7611n2);
                            if (objM11656K2 != enumC9174a) {
                                c7629w4 = c7629w5;
                                bArr3 = bArr4;
                                publicMetadata2 = publicMetadata3;
                                r5 = r1;
                                objM11601G3 = objM11656K2;
                                oTTModel2 = (OTTModel) objM11601G3;
                                if (oTTModel2 != null) {
                                    C4208e c4208e111111117 = c7629w4.f31987d;
                                    long id116 = oTTModel2.getId();
                                    c7611n2.f31892e = c7629w4;
                                    c7611n2.f31893f = bArr3;
                                    c7611n2.f31897s = publicMetadata2;
                                    c7611n2.f31884H = r5;
                                    c7611n2.f31885L = oTTModel2;
                                    c7611n2.f31887Q = j16;
                                    c7611n2.f31889X = j17;
                                    c7611n2.f31896j2 = 14;
                                    r5 = r5;
                                    break;
                                }
                                throw new C8249h("OTT entry not found after issuance", 800300, null, 4);
                            }
                            return enumC9174a;
                        case 13:
                            j17 = c7611n2.f31889X;
                            j16 = c7611n2.f31887Q;
                            Mutex mutex9 = (Mutex) c7611n2.f31884H;
                            PublicMetadata publicMetadata22 = (PublicMetadata) c7611n2.f31897s;
                            byte[] bArr22 = (byte[]) c7611n2.f31893f;
                            C7629w c7629w24 = c7611n2.f31892e;
                            AbstractC11267qe.m20542b(objM11601G3);
                            c7629w4 = c7629w24;
                            i21 = 2;
                            bArr3 = bArr22;
                            publicMetadata2 = publicMetadata22;
                            r5 = mutex9;
                            oTTModel2 = (OTTModel) objM11601G3;
                            if (oTTModel2 != null) {
                                C4208e c4208e111111118 = c7629w4.f31987d;
                                long id117 = oTTModel2.getId();
                                c7611n2.f31892e = c7629w4;
                                c7611n2.f31893f = bArr3;
                                c7611n2.f31897s = publicMetadata2;
                                c7611n2.f31884H = r5;
                                c7611n2.f31885L = oTTModel2;
                                c7611n2.f31887Q = j16;
                                c7611n2.f31889X = j17;
                                c7611n2.f31896j2 = 14;
                                r5 = r5;
                                break;
                            }
                            throw new C8249h("OTT entry not found after issuance", 800300, null, 4);
                        case 14:
                            j17 = c7611n2.f31889X;
                            j16 = c7611n2.f31887Q;
                            oTTModel2 = (OTTModel) c7611n2.f31885L;
                            Mutex mutex10 = (Mutex) c7611n2.f31884H;
                            publicMetadata2 = (PublicMetadata) c7611n2.f31897s;
                            bArr3 = (byte[]) c7611n2.f31893f;
                            c7629w4 = c7611n2.f31892e;
                            AbstractC11267qe.m20542b(objM11601G3);
                            i21 = 2;
                            r5 = mutex10;
                            if (oTTModel2 != null) {
                                r5.mo14315d(null);
                                j18 = j16;
                                c7629w6 = c7629w4;
                                bArrM21878a = AbstractC12345cd.m21878a(oTTModel2.getOtt());
                                bArrM21878a2 = AbstractC12345cd.m21878a(oTTModel2.getOttSalt());
                                publicMetadata4 = oTTModel2.getPublicMetadata();
                                C4208e c4208e111111119 = c7629w6.f31987d;
                                c7611n2.f31892e = c7629w6;
                                c7611n2.f31893f = bArr3;
                                c7611n2.f31897s = publicMetadata2;
                                c7611n2.f31884H = bArrM21878a;
                                c7611n2.f31885L = bArrM21878a2;
                                c7611n2.f31886M = publicMetadata4;
                                c7611n2.f31887Q = j18;
                                c7611n2.f31889X = j17;
                                c7611n2.f31896j2 = 15;
                                objM11652F = c4208e111111119.m11652F(j17, c7611n2);
                                if (objM11652F != enumC9174a) {
                                    byte[] bArr111116 = bArr3;
                                    bArr5 = bArrM21878a;
                                    objM11601G3 = objM11652F;
                                    publicMetadata5 = publicMetadata2;
                                    bArr6 = bArr111116;
                                    bArr7 = bArrM21878a2;
                                    j19 = j18;
                                    j21 = j17;
                                    c7629w7 = c7629w6;
                                    iIntValue = ((Number) objM11601G3).intValue();
                                    C12069i c12069i112 = AbstractC12075o.f45965a;
                                    if (iIntValue < 3) {
                                        i14 = 1;
                                    } else {
                                        i14 = 0;
                                    }
                                    if (i14 == 0) {
                                        c7611n2.f31892e = c7629w7;
                                        c7611n2.f31893f = bArr6;
                                        c7611n2.f31897s = publicMetadata5;
                                        c7611n2.f31884H = bArr5;
                                        c7611n2.f31885L = bArr7;
                                        c7611n2.f31886M = publicMetadata4;
                                        c7611n2.f31890Y = iIntValue;
                                        c7611n2.f31891Z = 3;
                                        c7611n2.f31888V1 = i14;
                                        c7611n2.f31896j2 = 16;
                                        objM16147c = c7629w7.m16147c(j21, j19, c7611n2);
                                        if (objM16147c != enumC9174a) {
                                            c7629w8 = c7629w7;
                                            bArr8 = bArr5;
                                            bArr9 = bArr7;
                                            i15 = 3;
                                            i16 = iIntValue;
                                            objM11601G3 = objM16147c;
                                            publicMetadata6 = publicMetadata5;
                                            bArr10 = bArr6;
                                            publicMetadata7 = publicMetadata4;
                                            i17 = i14;
                                            if (((Boolean) objM11601G3).booleanValue()) {
                                                byte[] bArr111117 = bArr8;
                                                bArr13 = bArr9;
                                                bArr12 = bArr111117;
                                                i14 = i17;
                                                publicMetadata8 = publicMetadata7;
                                                bArr11 = bArr10;
                                                z11 = true;
                                            } else {
                                                i14 = i17;
                                                iIntValue = i16;
                                                publicMetadata4 = publicMetadata7;
                                                c7629w7 = c7629w8;
                                                publicMetadata5 = publicMetadata6;
                                                bArr6 = bArr10;
                                                bArr7 = bArr9;
                                                bArr5 = bArr8;
                                            }
                                            if (i14 == 0) {
                                                if (i14 != 0) {
                                                    strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                } else {
                                                    strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                }
                                                AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                c5518c = c7629w8.f31995l;
                                                guard = c7629w8.f31996m;
                                                continuation2 = null;
                                                c5778a = new C5778a(c7629w8, continuation2, i21);
                                                AbstractC6405j.m14278f(c5518c, "<this>");
                                                AbstractC6405j.m14278f(guard, "guard");
                                                if (guard.compareAndSet(false, true)) {
                                                    AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                }
                                            } else {
                                                if (i14 != 0) {
                                                    strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                                } else {
                                                    strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                                }
                                                AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                                c5518c = c7629w8.f31995l;
                                                guard = c7629w8.f31996m;
                                                continuation2 = null;
                                                c5778a = new C5778a(c7629w8, continuation2, i21);
                                                AbstractC6405j.m14278f(c5518c, "<this>");
                                                AbstractC6405j.m14278f(guard, "guard");
                                                if (guard.compareAndSet(false, true)) {
                                                    AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                                }
                                            }
                                            AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                            return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                        }
                                    } else {
                                        i15 = 3;
                                    }
                                    c7629w8 = c7629w7;
                                    bArr11 = bArr6;
                                    bArr12 = bArr5;
                                    bArr13 = bArr7;
                                    i16 = iIntValue;
                                    publicMetadata6 = publicMetadata5;
                                    publicMetadata8 = publicMetadata4;
                                    z11 = false;
                                    if (i14 == 0) {
                                        if (i14 != 0) {
                                            strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                        } else {
                                            strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                        }
                                        AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                        c5518c = c7629w8.f31995l;
                                        guard = c7629w8.f31996m;
                                        continuation2 = null;
                                        c5778a = new C5778a(c7629w8, continuation2, i21);
                                        AbstractC6405j.m14278f(c5518c, "<this>");
                                        AbstractC6405j.m14278f(guard, "guard");
                                        if (guard.compareAndSet(false, true)) {
                                            AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                        }
                                    } else {
                                        if (i14 != 0) {
                                            strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                        } else {
                                            strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                        }
                                        AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                        c5518c = c7629w8.f31995l;
                                        guard = c7629w8.f31996m;
                                        continuation2 = null;
                                        c5778a = new C5778a(c7629w8, continuation2, i21);
                                        AbstractC6405j.m14278f(c5518c, "<this>");
                                        AbstractC6405j.m14278f(guard, "guard");
                                        if (guard.compareAndSet(false, true)) {
                                            AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                        }
                                    }
                                    AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                    return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                }
                                return enumC9174a;
                            }
                            throw new C8249h("OTT entry not found after issuance", 800300, null, 4);
                        case 15:
                            j17 = c7611n2.f31889X;
                            j18 = c7611n2.f31887Q;
                            publicMetadata4 = c7611n2.f31886M;
                            bArr7 = (byte[]) c7611n2.f31885L;
                            bArr5 = (byte[]) c7611n2.f31884H;
                            publicMetadata5 = (PublicMetadata) c7611n2.f31897s;
                            bArr6 = (byte[]) c7611n2.f31893f;
                            c7629w6 = c7611n2.f31892e;
                            AbstractC11267qe.m20542b(objM11601G3);
                            i21 = 2;
                            str = "AuthRepositoryImpl";
                            j19 = j18;
                            j21 = j17;
                            c7629w7 = c7629w6;
                            iIntValue = ((Number) objM11601G3).intValue();
                            C12069i c12069i113 = AbstractC12075o.f45965a;
                            if (iIntValue < 3) {
                                i14 = 1;
                            } else {
                                i14 = 0;
                            }
                            if (i14 == 0) {
                                c7611n2.f31892e = c7629w7;
                                c7611n2.f31893f = bArr6;
                                c7611n2.f31897s = publicMetadata5;
                                c7611n2.f31884H = bArr5;
                                c7611n2.f31885L = bArr7;
                                c7611n2.f31886M = publicMetadata4;
                                c7611n2.f31890Y = iIntValue;
                                c7611n2.f31891Z = 3;
                                c7611n2.f31888V1 = i14;
                                c7611n2.f31896j2 = 16;
                                objM16147c = c7629w7.m16147c(j21, j19, c7611n2);
                                if (objM16147c != enumC9174a) {
                                    c7629w8 = c7629w7;
                                    bArr8 = bArr5;
                                    bArr9 = bArr7;
                                    i15 = 3;
                                    i16 = iIntValue;
                                    objM11601G3 = objM16147c;
                                    publicMetadata6 = publicMetadata5;
                                    bArr10 = bArr6;
                                    publicMetadata7 = publicMetadata4;
                                    i17 = i14;
                                    if (((Boolean) objM11601G3).booleanValue()) {
                                        byte[] bArr111118 = bArr8;
                                        bArr13 = bArr9;
                                        bArr12 = bArr111118;
                                        i14 = i17;
                                        publicMetadata8 = publicMetadata7;
                                        bArr11 = bArr10;
                                        z11 = true;
                                    } else {
                                        i14 = i17;
                                        iIntValue = i16;
                                        publicMetadata4 = publicMetadata7;
                                        c7629w7 = c7629w8;
                                        publicMetadata5 = publicMetadata6;
                                        bArr6 = bArr10;
                                        bArr7 = bArr9;
                                        bArr5 = bArr8;
                                    }
                                    if (i14 == 0) {
                                        if (i14 != 0) {
                                            strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                        } else {
                                            strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                        }
                                        AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                        c5518c = c7629w8.f31995l;
                                        guard = c7629w8.f31996m;
                                        continuation2 = null;
                                        c5778a = new C5778a(c7629w8, continuation2, i21);
                                        AbstractC6405j.m14278f(c5518c, "<this>");
                                        AbstractC6405j.m14278f(guard, "guard");
                                        if (guard.compareAndSet(false, true)) {
                                            AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                        }
                                    } else {
                                        if (i14 != 0) {
                                            strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                        } else {
                                            strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                        }
                                        AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                        c5518c = c7629w8.f31995l;
                                        guard = c7629w8.f31996m;
                                        continuation2 = null;
                                        c5778a = new C5778a(c7629w8, continuation2, i21);
                                        AbstractC6405j.m14278f(c5518c, "<this>");
                                        AbstractC6405j.m14278f(guard, "guard");
                                        if (guard.compareAndSet(false, true)) {
                                            AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                        }
                                    }
                                    AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                                    return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                                }
                                return enumC9174a;
                            }
                            i15 = 3;
                            c7629w8 = c7629w7;
                            bArr11 = bArr6;
                            bArr12 = bArr5;
                            bArr13 = bArr7;
                            i16 = iIntValue;
                            publicMetadata6 = publicMetadata5;
                            publicMetadata8 = publicMetadata4;
                            z11 = false;
                            if (i14 == 0) {
                                if (i14 != 0) {
                                    strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                } else {
                                    strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                }
                                AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                c5518c = c7629w8.f31995l;
                                guard = c7629w8.f31996m;
                                continuation2 = null;
                                c5778a = new C5778a(c7629w8, continuation2, i21);
                                AbstractC6405j.m14278f(c5518c, "<this>");
                                AbstractC6405j.m14278f(guard, "guard");
                                if (guard.compareAndSet(false, true)) {
                                    AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                }
                            } else {
                                if (i14 != 0) {
                                    strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                } else {
                                    strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                }
                                AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                c5518c = c7629w8.f31995l;
                                guard = c7629w8.f31996m;
                                continuation2 = null;
                                c5778a = new C5778a(c7629w8, continuation2, i21);
                                AbstractC6405j.m14278f(c5518c, "<this>");
                                AbstractC6405j.m14278f(guard, "guard");
                                if (guard.compareAndSet(false, true)) {
                                    AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                }
                            }
                            AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                            return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                        case 16:
                            i17 = c7611n2.f31888V1;
                            i15 = c7611n2.f31891Z;
                            i16 = c7611n2.f31890Y;
                            publicMetadata7 = c7611n2.f31886M;
                            bArr9 = (byte[]) c7611n2.f31885L;
                            bArr8 = (byte[]) c7611n2.f31884H;
                            publicMetadata6 = (PublicMetadata) c7611n2.f31897s;
                            bArr10 = (byte[]) c7611n2.f31893f;
                            c7629w8 = c7611n2.f31892e;
                            AbstractC11267qe.m20542b(objM11601G3);
                            i21 = 2;
                            str = "AuthRepositoryImpl";
                            if (((Boolean) objM11601G3).booleanValue()) {
                                byte[] bArr111119 = bArr8;
                                bArr13 = bArr9;
                                bArr12 = bArr111119;
                                i14 = i17;
                                publicMetadata8 = publicMetadata7;
                                bArr11 = bArr10;
                                z11 = true;
                            } else {
                                i14 = i17;
                                iIntValue = i16;
                                publicMetadata4 = publicMetadata7;
                                c7629w7 = c7629w8;
                                publicMetadata5 = publicMetadata6;
                                bArr6 = bArr10;
                                bArr7 = bArr9;
                                bArr5 = bArr8;
                                c7629w8 = c7629w7;
                                bArr11 = bArr6;
                                bArr12 = bArr5;
                                bArr13 = bArr7;
                                i16 = iIntValue;
                                publicMetadata6 = publicMetadata5;
                                publicMetadata8 = publicMetadata4;
                                z11 = false;
                            }
                            if (i14 == 0) {
                                if (i14 != 0) {
                                    strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                } else {
                                    strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                }
                                AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                c5518c = c7629w8.f31995l;
                                guard = c7629w8.f31996m;
                                continuation2 = null;
                                c5778a = new C5778a(c7629w8, continuation2, i21);
                                AbstractC6405j.m14278f(c5518c, "<this>");
                                AbstractC6405j.m14278f(guard, "guard");
                                if (guard.compareAndSet(false, true)) {
                                    AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                }
                            } else {
                                if (i14 != 0) {
                                    strM17546g = AbstractC6317a.m14167k("pool below threshold (remaining=", ", threshold=", ")", i16, i15);
                                } else {
                                    strM17546g = AbstractC8471a.m17546g(i16, "renewal window reached (remaining=", ")");
                                }
                                AbstractC4012c.m11453e(str, "OTT replenishment needed: " + strM17546g + ". Launching background replenishment.");
                                c5518c = c7629w8.f31995l;
                                guard = c7629w8.f31996m;
                                continuation2 = null;
                                c5778a = new C5778a(c7629w8, continuation2, i21);
                                AbstractC6405j.m14278f(c5518c, "<this>");
                                AbstractC6405j.m14278f(guard, "guard");
                                if (guard.compareAndSet(false, true)) {
                                    AbstractC0878d0.m2345C(c5518c, null, null, new C6803g0(c5778a, guard, continuation2, 10), 3);
                                }
                            }
                            AbstractC4012c.m11453e(str, "Successfully retrieved LTT and OTT.");
                            return new AnonymousTokens(bArr12, bArr13, bArr11, publicMetadata6, publicMetadata8);
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (Throwable th5) {
                    th = th5;
                    r11 = r5;
                }
            } catch (Throwable th6) {
                th = th6;
                r1 = r5;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }
}
