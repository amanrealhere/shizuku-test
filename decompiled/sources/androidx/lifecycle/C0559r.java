package androidx.lifecycle;

import androidx.room.C0637e1;
import co.AbstractC1708a;
import co.C1711d;
import co.C1713f;
import com.sec.spac.shaded.google.protobuf.C3512w;
import fr.AbstractC4840c;
import fr.C4839b;
import io.grpc.ManagedChannel;
import io.ktor.utils.p222io.C5743c0;
import io.ktor.utils.p222io.InterfaceC5753h0;
import java.io.IOException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import jo.AbstractC6179q;
import jo.C6168f;
import jo.C6170h;
import jo.C6178p;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import okhttp3.Response;
import p004a3.AbstractC0073a;
import p010a9.C0179d;
import p021ay.AbstractC0878d0;
import p021ay.C0919r;
import p021ay.C0932v0;
import p084d5.C3929c;
import p099dq.AbstractC4012c;
import p115e8.C4208e;
import p125eo.AbstractC4283f;
import p125eo.C4280c;
import p125eo.C4282e;
import p233j4.AbstractC6047c1;
import p233j4.C6048d;
import p305m7.C7224m;
import p316n5.C7480a;
import p376pp.C8243b;
import p376pp.C8245d;
import p403qr.AbstractC8618d;
import p403qr.C8610b;
import p403qr.C8660r;
import p403qr.EnumC8623e1;
import p405qu.C8699c;
import p405qu.InterfaceC8700d;
import p405qu.InterfaceC8701e;
import p513vy.AbstractC10866h0;
import p513vy.C10852a0;
import p522w9.AbstractC11267qe;
import p559xq.C12067g;
import p560xr.AbstractC12084g;
import p560xr.EnumC12082e;
import p578y9.AbstractC12417gd;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: androidx.lifecycle.r */
/* JADX INFO: loaded from: classes.dex */
public final class C0559r extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f2193e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f2194f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f2195s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0559r(Object obj, Continuation continuation, int i11) {
        super(2, continuation);
        this.f2193e = i11;
        this.f2195s = obj;
    }

    /* JADX WARN: Type inference failed for: r2v16, types: [kotlin.jvm.functions.Function2, su.h] */
    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f2193e) {
            case 0:
                C0559r c0559r = new C0559r((C0561s) this.f2195s, continuation, 0);
                c0559r.f2194f = obj;
                return c0559r;
            case 1:
                C0559r c0559r2 = new C0559r((InterfaceC5753h0) this.f2195s, continuation, 1);
                c0559r2.f2194f = obj;
                return c0559r2;
            case 2:
                C0559r c0559r3 = new C0559r((AbstractC6047c1) this.f2195s, continuation, 2);
                c0559r3.f2194f = obj;
                return c0559r3;
            case 3:
                C0559r c0559r4 = new C0559r((C4280c) this.f2195s, continuation, 3);
                c0559r4.f2194f = obj;
                return c0559r4;
            case 4:
                C0559r c0559r5 = new C0559r((C1711d) this.f2195s, continuation, 4);
                c0559r5.f2194f = obj;
                return c0559r5;
            case 5:
                C0559r c0559r6 = new C0559r((C6168f) this.f2195s, continuation, 5);
                c0559r6.f2194f = obj;
                return c0559r6;
            case 6:
                return new C0559r((String) this.f2194f, (C4208e) this.f2195s, continuation);
            default:
                C0559r c0559r7 = new C0559r((AbstractC9534h) this.f2195s, continuation);
                c0559r7.f2194f = obj;
                return c0559r7;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f2193e) {
            case 0:
                C0559r c0559r = (C0559r) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit = Unit.f28134a;
                c0559r.invokeSuspend(unit);
                return unit;
            case 1:
                return ((C0559r) create(obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 2:
                return ((C0559r) create((AbstractC6047c1) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 3:
                return ((C0559r) create((String) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 4:
                return ((C0559r) create((String) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 5:
                return ((C0559r) create((String) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 6:
                return ((C0559r) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            default:
                return ((C0559r) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
        }
    }

    /* JADX WARN: Type inference failed for: r7v43, types: [kotlin.jvm.functions.Function2, su.h] */
    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        boolean z9 = true;
        Continuation continuation = null;
        switch (this.f2193e) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.f2194f;
                C0561s c0561s = (C0561s) this.f2195s;
                AbstractC0557q abstractC0557q = c0561s.f2197a;
                if (((C0573y) abstractC0557q).f2218d.compareTo(EnumC0555p.INITIALIZED) >= 0) {
                    abstractC0557q.mo1512a(c0561s);
                } else {
                    AbstractC0878d0.m2367i(coroutineScope.mo1514d(), null);
                }
                return Unit.f28134a;
            case 1:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                if (this.f2194f == null && !((C5743c0) ((InterfaceC5753h0) this.f2195s)).m13339v()) {
                    z9 = false;
                }
                return Boolean.valueOf(z9);
            case 2:
                EnumC9174a enumC9174a3 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                AbstractC6047c1 abstractC6047c1 = (AbstractC6047c1) this.f2194f;
                return Boolean.valueOf((abstractC6047c1 instanceof C6048d) && ((C6048d) abstractC6047c1).f27003a <= ((C6048d) ((AbstractC6047c1) this.f2195s)).f27003a);
            case 3:
                EnumC9174a enumC9174a4 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                String endpoint = (String) this.f2194f;
                C12067g c12067g = C12067g.f45921a;
                AbstractC6405j.m14278f(endpoint, "endpoint");
                ManagedChannel managedChannelM21498k = c12067g.m21498k(C12067g.f45936p, endpoint);
                if (managedChannelM21498k != null) {
                    return (C4282e) AbstractC12084g.m21520b(managedChannelM21498k, AbstractC4283f.m11750a(), C8610b.f36304h.m17687e(AbstractC12084g.f45995c, EnumC12082e.BLOCKING).m17686d(C8660r.m17824a(10000L, TimeUnit.MILLISECONDS)), (C4280c) this.f2195s);
                }
                throw new C8243b("Identity service channel not initialized", 0, 6);
            case 4:
                EnumC9174a enumC9174a5 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                String endpoint2 = (String) this.f2194f;
                C12067g c12067g2 = C12067g.f45921a;
                AbstractC6405j.m14278f(endpoint2, "endpoint");
                ManagedChannel managedChannelM21498k2 = c12067g2.m21498k(C12067g.f45940t, endpoint2);
                if (managedChannelM21498k2 == null) {
                    throw new C8243b("Fraud detector service channel not initialized", 0, 6);
                }
                C1713f c1713f = (C1713f) AbstractC12084g.m21520b(managedChannelM21498k2, AbstractC1708a.m3539c(), C8610b.f36304h.m17687e(AbstractC12084g.f45995c, EnumC12082e.BLOCKING).m17686d(C8660r.m17824a(10000L, TimeUnit.MILLISECONDS)), (C1711d) this.f2195s);
                if (c1713f != null) {
                    return c1713f;
                }
                throw new C8245d("FDS response is null during FPT creation", 800004, 0);
            case 5:
                EnumC9174a enumC9174a6 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                C6178p c6178pM21501r = C12067g.f45921a.m21501r((String) this.f2194f);
                C6168f c6168f = (C6168f) this.f2195s;
                AbstractC8618d abstractC8618d = (AbstractC8618d) c6178pM21501r.f19914b;
                C7480a c7480aM11360b = AbstractC6179q.f27496b;
                if (c7480aM11360b == null) {
                    synchronized (AbstractC6179q.class) {
                        try {
                            c7480aM11360b = AbstractC6179q.f27496b;
                            if (c7480aM11360b == null) {
                                C3929c c3929cM16005b = C7480a.m16005b();
                                c3929cM16005b.f20522d = EnumC8623e1.UNARY;
                                c3929cM16005b.f20523e = C7480a.m16004a("spac.token.v1.api.TokenService", "IssueFraudChallenge");
                                c3929cM16005b.f20519a = true;
                                C6168f c6168fM13961u = C6168f.m13961u();
                                C3512w c3512w = AbstractC4840c.f23198a;
                                c3929cM16005b.f20520b = new C4839b(c6168fM13961u);
                                c3929cM16005b.f20521c = new C4839b(C6170h.m13963t());
                                c7480aM11360b = c3929cM16005b.m11360b();
                                AbstractC6179q.f27496b = c7480aM11360b;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                }
                return ((C6170h) AbstractC12084g.m21520b(abstractC8618d, c7480aM11360b, (C8610b) c6178pM21501r.f19915c, c6168f)).m13964s();
            case 6:
                String str = (String) this.f2194f;
                EnumC9174a enumC9174a7 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                try {
                    C0179d c0179d = new C0179d(14);
                    c0179d.m425P(str);
                    c0179d.m413D("GET", null);
                    Response responseM22686f = ((C10852a0) ((C4208e) this.f2195s).f21324b).m20227b(c0179d.m434g()).m22686f();
                    try {
                        if (responseM22686f.m16616d()) {
                            AbstractC10866h0 abstractC10866h0 = responseM22686f.f32781s;
                            byte[] bArrM20247a = abstractC10866h0 != null ? abstractC10866h0.m20247a() : null;
                            responseM22686f.close();
                            return bArrM20247a;
                        }
                        AbstractC4012c.m11454f("TufRemoteDataSource", "Download failed for " + str + ": HTTP " + responseM22686f.f32778d, null);
                        responseM22686f.close();
                        return null;
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            AbstractC12417gd.m21935a(responseM22686f, th3);
                            throw th4;
                        }
                    }
                } catch (IOException e2) {
                    AbstractC4012c.m11452d("TufRemoteDataSource", AbstractC0073a.m162n("Network error downloading ", str, ": ", e2.getMessage()), null);
                    return null;
                } catch (CancellationException e11) {
                    throw e11;
                }
            default:
                EnumC9174a enumC9174a8 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                InterfaceC8701e interfaceC8701eMo2090U = ((CoroutineScope) this.f2194f).mo1514d().mo2090U(C8699c.f36529a);
                AbstractC6405j.m14275c(interfaceC8701eMo2090U);
                InterfaceC8700d interfaceC8700d = (InterfaceC8700d) interfaceC8701eMo2090U;
                C0919r c0919rM2360b = AbstractC0878d0.m2360b();
                AbstractC0878d0.m2344B(C0932v0.f3988a, interfaceC8700d, CoroutineStart.UNDISPATCHED, new C7224m(c0919rM2360b, (Function2) this.f2195s, (Continuation) null));
                while (!c0919rM2360b.mo2411T()) {
                    try {
                        return AbstractC0878d0.m2349G(interfaceC8700d, new C0637e1(c0919rM2360b, continuation, 15));
                    } catch (InterruptedException unused) {
                    }
                }
                return c0919rM2360b.m2408N();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0559r(String str, C4208e c4208e, Continuation continuation) {
        super(2, continuation);
        this.f2193e = 6;
        this.f2194f = str;
        this.f2195s = c4208e;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0559r(Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.f2193e = 7;
        this.f2195s = (AbstractC9534h) function2;
    }
}
