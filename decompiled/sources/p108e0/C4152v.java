package p108e0;

import com.sec.spac.core.domain.model.PublicMetadata;
import com.sec.spac.core.domain.model.StagedFptCredentials;
import com.sec.spac.core.domain.model.TGSResponse;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import jo.C6173k;
import jo.C6175m;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C6414s;
import kotlinx.coroutines.CoroutineScope;
import p003a2.C0020d0;
import p008a7.C0138j0;
import p021ay.AbstractC0878d0;
import p077ct.C3542c;
import p079d0.C3662o0;
import p099dq.AbstractC4012c;
import p106dy.C4061j;
import p257k3.AbstractC6317a;
import p292lp.C6815m0;
import p403qr.C8677w1;
import p474u9.AbstractC10096d7;
import p517w1.C10918w;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: e0.v */
/* JADX INFO: loaded from: classes.dex */
public final class C4152v extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f21196H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ Object f21197L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ Object f21198M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ Serializable f21199Q;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ Object f21200X;

    /* JADX INFO: renamed from: Y */
    public final /* synthetic */ Object f21201Y;

    /* JADX INFO: renamed from: Z */
    public final /* synthetic */ Object f21202Z;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f21203e = 0;

    /* JADX INFO: renamed from: f */
    public Object f21204f;

    /* JADX INFO: renamed from: s */
    public int f21205s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4152v(AbstractC4097b0 abstractC4097b0, C10918w c10918w, C3662o0 c3662o0, C3542c c3542c, C4154w c4154w, C4154w c4154w2, C0020d0 c0020d0, Continuation continuation) {
        super(2, continuation);
        this.f21196H = abstractC4097b0;
        this.f21197L = c10918w;
        this.f21198M = c3662o0;
        this.f21199Q = c3542c;
        this.f21200X = c4154w;
        this.f21201Y = c4154w2;
        this.f21202Z = c0020d0;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f21203e) {
            case 0:
                C4152v c4152v = new C4152v((AbstractC4097b0) this.f21196H, (C10918w) this.f21197L, (C3662o0) this.f21198M, (C3542c) this.f21199Q, (C4154w) this.f21200X, (C4154w) this.f21201Y, (C0020d0) this.f21202Z, continuation);
                c4152v.f21204f = obj;
                return c4152v;
            default:
                C4152v c4152v2 = new C4152v((C6815m0) this.f21197L, (C0138j0) this.f21198M, (byte[]) this.f21199Q, (PublicMetadata) this.f21200X, (StagedFptCredentials) this.f21201Y, (PublicMetadata) this.f21202Z, continuation);
                c4152v2.f21196H = obj;
                return c4152v2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f21203e) {
            case 0:
                break;
        }
        return ((C4152v) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b7 A[Catch: Exception -> 0x003c, TryCatch #2 {Exception -> 0x003c, blocks: (B:9:0x0035, B:36:0x00b3, B:38:0x00b7, B:39:0x00c7, B:42:0x00d3, B:16:0x004f, B:26:0x0093, B:27:0x0095, B:30:0x009c, B:33:0x00a4, B:21:0x005f, B:22:0x0083), top: B:78:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00c7 A[Catch: Exception -> 0x003c, TryCatch #2 {Exception -> 0x003c, blocks: (B:9:0x0035, B:36:0x00b3, B:38:0x00b7, B:39:0x00c7, B:42:0x00d3, B:16:0x004f, B:26:0x0093, B:27:0x0095, B:30:0x009c, B:33:0x00a4, B:21:0x005f, B:22:0x0083), top: B:78:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00d3 A[Catch: Exception -> 0x003c, TRY_LEAVE, TryCatch #2 {Exception -> 0x003c, blocks: (B:9:0x0035, B:36:0x00b3, B:38:0x00b7, B:39:0x00c7, B:42:0x00d3, B:16:0x004f, B:26:0x0093, B:27:0x0095, B:30:0x009c, B:33:0x00a4, B:21:0x005f, B:22:0x0083), top: B:78:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x014c  */
    /* JADX WARN: Code duplicated, block: B:73:0x0159  */
    /* JADX WARN: Instruction removed from duplicated block: B:38:0x00b7, please report this as an issue */
    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineScope coroutineScope;
        C4061j c4061j;
        C6173k c6173kM14994q;
        CoroutineScope coroutineScope2;
        Object objM15003i;
        Object objM14992c;
        Pair pair;
        TGSResponse tGSResponseM14991a;
        int i11 = this.f21203e;
        Object obj2 = this.f21202Z;
        Object obj3 = this.f21199Q;
        Object obj4 = this.f21201Y;
        Object obj5 = this.f21197L;
        Object obj6 = this.f21200X;
        Object obj7 = this.f21198M;
        switch (i11) {
            case 0:
                AbstractC4097b0 abstractC4097b0 = (AbstractC4097b0) this.f21196H;
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f21205s;
                Unit unit = Unit.f28134a;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    coroutineScope = (CoroutineScope) this.f21204f;
                    try {
                        AbstractC11267qe.m20542b(obj);
                    } catch (CancellationException e2) {
                        e = e2;
                        c4061j = abstractC4097b0.f21009l2;
                        if (c4061j != null) {
                            c4061j.mo11473c(C4135o.f21142a);
                        }
                        if (!AbstractC0878d0.m2384z(coroutineScope)) {
                            throw e;
                        }
                    }
                    break;
                } else {
                    AbstractC11267qe.m20542b(obj);
                    CoroutineScope coroutineScope3 = (CoroutineScope) this.f21204f;
                    try {
                        C0020d0 c0020d0 = (C0020d0) obj2;
                        this.f21204f = coroutineScope3;
                        this.f21205s = 1;
                        float f11 = AbstractC4150u.f21192a;
                        Object objM19345b = AbstractC10096d7.m19345b((C10918w) obj5, new C4148t((C4154w) obj4, new C6414s(), abstractC4097b0.f21005h2, (C3662o0) obj7, c0020d0, (C4154w) obj6, (C3542c) obj3, null), this);
                        if (objM19345b != enumC9174a) {
                            objM19345b = unit;
                        }
                        if (objM19345b == enumC9174a) {
                            return enumC9174a;
                        }
                    } catch (CancellationException e11) {
                        e = e11;
                        coroutineScope = coroutineScope3;
                        c4061j = abstractC4097b0.f21009l2;
                        if (c4061j != null) {
                            c4061j.mo11473c(C4135o.f21142a);
                        }
                        if (!AbstractC0878d0.m2384z(coroutineScope)) {
                            throw e;
                        }
                    }
                }
                return unit;
            default:
                C0138j0 c0138j0 = (C0138j0) obj7;
                C6815m0 c6815m0 = (C6815m0) obj5;
                StagedFptCredentials stagedFptCredentials = (StagedFptCredentials) obj4;
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i13 = this.f21205s;
                try {
                    if (i13 == 0) {
                        AbstractC11267qe.m20542b(obj);
                        CoroutineScope coroutineScope4 = (CoroutineScope) this.f21196H;
                        c6173kM14994q = C6815m0.m14994q((C0138j0) obj7, (byte[]) obj3, (PublicMetadata) obj6, stagedFptCredentials.getFpt(), stagedFptCredentials.getMetadata(), stagedFptCredentials.getChallengeKeyId(), stagedFptCredentials.getFraudNonce(), (PublicMetadata) obj2);
                        try {
                            this.f21196H = coroutineScope4;
                            this.f21204f = c6173kM14994q;
                            this.f21205s = 1;
                            objM15003i = c6815m0.m15003i(c6173kM14994q, "TGS_ISSUE_OTTS_RPC_FIRST_MS", this);
                            if (objM15003i == enumC9174a2) {
                                return enumC9174a2;
                            }
                            coroutineScope2 = coroutineScope4;
                        } catch (C8677w1 e12) {
                            e = e12;
                            coroutineScope2 = coroutineScope4;
                            this.f21196H = coroutineScope2;
                            this.f21204f = e;
                            this.f21205s = 2;
                            objM14992c = C6815m0.m14992c(c6815m0, e, c6173kM14994q, (PublicMetadata) obj6, this);
                            if (objM14992c == enumC9174a2) {
                                return enumC9174a2;
                            }
                            pair = (Pair) objM14992c;
                            if (pair == null) {
                                AbstractC4012c.m11452d("TGSDataSource", "Staged OTT/FPT: no recoverable challenge in trailers: " + e, null);
                            } else {
                                tGSResponseM14991a = C6815m0.m14991a(c0138j0, (C6175m) pair.f28131a);
                                if (tGSResponseM14991a != null) {
                                    return new Pair(tGSResponseM14991a, pair.f28132b);
                                }
                            }
                        }
                    } else {
                        if (i13 != 1) {
                            if (i13 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            e = (C8677w1) this.f21204f;
                            AbstractC11267qe.m20542b(obj);
                            objM14992c = obj;
                            pair = (Pair) objM14992c;
                            if (pair == null) {
                                AbstractC4012c.m11452d("TGSDataSource", "Staged OTT/FPT: no recoverable challenge in trailers: " + e, null);
                            } else {
                                tGSResponseM14991a = C6815m0.m14991a(c0138j0, (C6175m) pair.f28131a);
                                if (tGSResponseM14991a != null) {
                                    return new Pair(tGSResponseM14991a, pair.f28132b);
                                }
                            }
                            return null;
                        }
                        c6173kM14994q = (C6173k) this.f21204f;
                        coroutineScope2 = (CoroutineScope) this.f21196H;
                        try {
                            AbstractC11267qe.m20542b(obj);
                            objM15003i = obj;
                        } catch (C8677w1 e13) {
                            e = e13;
                            this.f21196H = coroutineScope2;
                            this.f21204f = e;
                            this.f21205s = 2;
                            objM14992c = C6815m0.m14992c(c6815m0, e, c6173kM14994q, (PublicMetadata) obj6, this);
                            if (objM14992c == enumC9174a2) {
                                return enumC9174a2;
                            }
                            pair = (Pair) objM14992c;
                            if (pair == null) {
                                AbstractC4012c.m11452d("TGSDataSource", "Staged OTT/FPT: no recoverable challenge in trailers: " + e, null);
                            } else {
                                tGSResponseM14991a = C6815m0.m14991a(c0138j0, (C6175m) pair.f28131a);
                                if (tGSResponseM14991a != null) {
                                    return new Pair(tGSResponseM14991a, pair.f28132b);
                                }
                            }
                        }
                    }
                    TGSResponse tGSResponseM14991a2 = C6815m0.m14991a(c0138j0, (C6175m) objM15003i);
                    if (tGSResponseM14991a2 == null) {
                        return null;
                    }
                    return new Pair(tGSResponseM14991a2, stagedFptCredentials);
                } catch (Exception e14) {
                    AbstractC6317a.m14176t("Staged OTT/FPT issuance failed: ", e14.getMessage(), "TGSDataSource", e14);
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C4152v(C6815m0 c6815m0, C0138j0 c0138j0, byte[] bArr, PublicMetadata publicMetadata, StagedFptCredentials stagedFptCredentials, PublicMetadata publicMetadata2, Continuation continuation) {
        super(2, continuation);
        this.f21197L = c6815m0;
        this.f21198M = c0138j0;
        this.f21199Q = bArr;
        this.f21200X = publicMetadata;
        this.f21201Y = stagedFptCredentials;
        this.f21202Z = publicMetadata2;
    }
}
