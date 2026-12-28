package np;

import com.sec.spac.core.data.local.p075db.model.FPTModel;
import com.sec.spac.core.data.local.p075db.model.LTTModel;
import com.sec.spac.core.data.local.p075db.model.OTTModel;
import com.sec.spac.core.domain.model.StagedFptCredentials;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.C0080h;
import p115e8.C4206c;
import p115e8.C4208e;
import p292lp.C6815m0;
import p376pp.C8243b;
import p522w9.AbstractC11267qe;
import p578y9.AbstractC12345cd;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: np.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C7600j extends AbstractC9534h implements Function1 {

    /* JADX INFO: renamed from: H */
    public int f31822H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C7629w f31823L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C7588f f31824M;

    /* JADX INFO: renamed from: e */
    public long f31825e;

    /* JADX INFO: renamed from: f */
    public C7629w f31826f;

    /* JADX INFO: renamed from: s */
    public Iterator f31827s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7600j(C7629w c7629w, C7588f c7588f, Continuation continuation) {
        super(1, continuation);
        this.f31823L = c7629w;
        this.f31824M = c7588f;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Continuation continuation) {
        return new C7600j(this.f31823L, this.f31824M, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C7600j) create((Continuation) obj)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0055  */
    /* JADX WARN: Code duplicated, block: B:22:0x0060  */
    /* JADX WARN: Code duplicated, block: B:30:0x0086  */
    /* JADX WARN: Code duplicated, block: B:35:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:38:0x011d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x011e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x011d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:28:0x0080->B:45:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0069, code lost:
    
        if (r3 == r4) goto L38;
     */
    @Override // su.AbstractC9527a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C4208e c4208e;
        Object objM11597C;
        long jLongValue;
        Iterator it;
        C7629w c7629w;
        StagedFptCredentials staged;
        long jM10764w;
        Object objM281p;
        C4208e c4208e2;
        OTTModel oTTModel;
        C7629w c7629w2 = this.f31823L;
        C0080h c0080h = c7629w2.f31988e;
        C4206c c4206c = c7629w2.f31986c;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f31822H;
        C7588f c7588f = this.f31824M;
        switch (i11) {
            case 0:
                AbstractC11267qe.m20542b(obj);
                this.f31822H = 1;
                if (c4206c.m11598D(this) != enumC9174a) {
                    c4208e = c7629w2.f31987d;
                    this.f31822H = 2;
                    if (c4208e.m11679z(this) != enumC9174a) {
                        this.f31822H = 3;
                        if (c0080h.m282q(this) != enumC9174a) {
                            LTTModel lTTModel = c7588f.f31756a;
                            this.f31822H = 4;
                            objM11597C = c4206c.m11597C(lTTModel, this);
                        }
                    }
                    break;
                }
                return enumC9174a;
            case 1:
                AbstractC11267qe.m20542b(obj);
                c4208e = c7629w2.f31987d;
                this.f31822H = 2;
                if (c4208e.m11679z(this) != enumC9174a) {
                    this.f31822H = 3;
                    if (c0080h.m282q(this) != enumC9174a) {
                        LTTModel lTTModel2 = c7588f.f31756a;
                        this.f31822H = 4;
                        objM11597C = c4206c.m11597C(lTTModel2, this);
                    }
                    break;
                }
                return enumC9174a;
            case 2:
                AbstractC11267qe.m20542b(obj);
                this.f31822H = 3;
                if (c0080h.m282q(this) != enumC9174a) {
                    LTTModel lTTModel3 = c7588f.f31756a;
                    this.f31822H = 4;
                    objM11597C = c4206c.m11597C(lTTModel3, this);
                    break;
                }
                return enumC9174a;
            case 3:
                AbstractC11267qe.m20542b(obj);
                LTTModel lTTModel4 = c7588f.f31756a;
                this.f31822H = 4;
                objM11597C = c4206c.m11597C(lTTModel4, this);
                break;
            case 4:
                AbstractC11267qe.m20542b(obj);
                objM11597C = obj;
                jLongValue = ((Number) objM11597C).longValue();
                if (jLongValue <= 0) {
                    throw new C8243b("LTT insert returned invalid id during staged commit", 0, 6);
                }
                it = c7588f.f31757b.iterator();
                c7629w = c7629w2;
                while (it.hasNext()) {
                    OTTModel oTTModel2 = (OTTModel) it.next();
                    c4208e2 = c7629w.f31987d;
                    oTTModel = new OTTModel(oTTModel2.getOtt(), oTTModel2.getOttSalt(), oTTModel2.getPublicMetadata(), oTTModel2.getTtlInSeconds(), new Long(jLongValue));
                    this.f31826f = c7629w;
                    this.f31827s = it;
                    this.f31825e = jLongValue;
                    this.f31822H = 5;
                    if (c4208e2.m11678y(oTTModel, this) == enumC9174a) {
                        return enumC9174a;
                    }
                }
                C6815m0 c6815m0 = c7629w2.f31985b;
                staged = c7588f.f31758c;
                Long l11 = new Long(jLongValue);
                c6815m0.getClass();
                AbstractC6405j.m14278f(staged, "staged");
                jM10764w = staged.getMetadata().getExpiresAtSeconds().m10764w();
                if (staged.getLttExpirySeconds() != null) {
                    jM10764w = Math.min(jM10764w, staged.getLttExpirySeconds().longValue());
                }
                FPTModel fPTModel = new FPTModel(AbstractC12345cd.m21879b(staged.getFpt()), staged.getMetadata(), Long.valueOf(jM10764w), AbstractC12345cd.m21879b(staged.getChallengeKeyId()), AbstractC12345cd.m21879b(staged.getFraudNonce()), l11);
                this.f31826f = null;
                this.f31827s = null;
                this.f31822H = 6;
                objM281p = c0080h.m281p(fPTModel, this);
                if (objM281p == enumC9174a) {
                    return enumC9174a;
                }
                return objM281p;
            case 5:
                jLongValue = this.f31825e;
                it = this.f31827s;
                c7629w = this.f31826f;
                AbstractC11267qe.m20542b(obj);
                while (it.hasNext()) {
                    OTTModel oTTModel3 = (OTTModel) it.next();
                    c4208e2 = c7629w.f31987d;
                    oTTModel = new OTTModel(oTTModel3.getOtt(), oTTModel3.getOttSalt(), oTTModel3.getPublicMetadata(), oTTModel3.getTtlInSeconds(), new Long(jLongValue));
                    this.f31826f = c7629w;
                    this.f31827s = it;
                    this.f31825e = jLongValue;
                    this.f31822H = 5;
                    if (c4208e2.m11678y(oTTModel, this) == enumC9174a) {
                        return enumC9174a;
                    }
                }
                C6815m0 c6815m1 = c7629w2.f31985b;
                staged = c7588f.f31758c;
                Long l12 = new Long(jLongValue);
                c6815m1.getClass();
                AbstractC6405j.m14278f(staged, "staged");
                jM10764w = staged.getMetadata().getExpiresAtSeconds().m10764w();
                if (staged.getLttExpirySeconds() != null) {
                    jM10764w = Math.min(jM10764w, staged.getLttExpirySeconds().longValue());
                }
                FPTModel fPTModel2 = new FPTModel(AbstractC12345cd.m21879b(staged.getFpt()), staged.getMetadata(), Long.valueOf(jM10764w), AbstractC12345cd.m21879b(staged.getChallengeKeyId()), AbstractC12345cd.m21879b(staged.getFraudNonce()), l12);
                this.f31826f = null;
                this.f31827s = null;
                this.f31822H = 6;
                objM281p = c0080h.m281p(fPTModel2, this);
                if (objM281p == enumC9174a) {
                    return enumC9174a;
                }
                return objM281p;
            case 6:
                AbstractC11267qe.m20542b(obj);
                return obj;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
