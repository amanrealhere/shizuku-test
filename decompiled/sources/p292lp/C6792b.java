package p292lp;

import bo.AbstractC1160i;
import bo.C1156g;
import bo.C1178u;
import bo.C1180w;
import com.sec.spac.core.infra.transparency.consistency.tlog.PendingCheckpointBinding;
import com.sec.spac.shaded.google.protobuf.C3512w;
import fr.AbstractC4840c;
import fr.C4839b;
import io.grpc.ManagedChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import jo.AbstractC6179q;
import jo.C6173k;
import jo.C6175m;
import jo.C6178p;
import jp.AbstractC6180a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.C7339v;
import p084d5.C3929c;
import p153fq.C4834c;
import p176go.C5146b;
import p302m4.C7149a;
import p302m4.C7154f;
import p316n5.C7480a;
import p376pp.C8243b;
import p403qr.AbstractC8618d;
import p403qr.C8610b;
import p403qr.C8660r;
import p403qr.EnumC8623e1;
import p461tq.C9868w;
import p522w9.AbstractC11267qe;
import p559xq.AbstractC12075o;
import p559xq.C12064d;
import p559xq.C12067g;
import p559xq.C12069i;
import p559xq.EnumC12062b;
import p560xr.AbstractC12084g;
import p560xr.EnumC12082e;
import p610zc.C13107k;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: lp.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C6792b extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ Object f29549H;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f29550e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f29551f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f29552s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6792b(Object obj, Object obj2, Continuation continuation, int i11) {
        super(2, continuation);
        this.f29550e = i11;
        this.f29549H = obj;
        this.f29552s = obj2;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f29550e) {
            case 0:
                C6792b c6792b = new C6792b((C1178u) this.f29549H, (String) this.f29552s, continuation, 0);
                c6792b.f29551f = obj;
                return c6792b;
            case 1:
                C6792b c6792b2 = new C6792b((C6173k) this.f29549H, (String) this.f29552s, continuation, 1);
                c6792b2.f29551f = obj;
                return c6792b2;
            default:
                C6792b c6792b3 = new C6792b((C7154f) this.f29549H, (PendingCheckpointBinding) this.f29552s, continuation, 2);
                c6792b3.f29551f = obj;
                return c6792b3;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f29550e) {
            case 0:
                return ((C6792b) create((String) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 1:
                return ((C6792b) create((String) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            default:
                C6792b c6792b = (C6792b) create((C7149a) obj, (Continuation) obj2);
                Unit unit = Unit.f28134a;
                c6792b.invokeSuspend(unit);
                return unit;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0027  */
    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        Collection collectionM19078b;
        switch (this.f29550e) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                String endpoint = (String) this.f29551f;
                C12067g c12067g = C12067g.f45921a;
                AbstractC6405j.m14278f(endpoint, "endpoint");
                C12069i c12069i = AbstractC12075o.f45965a;
                EnumC12062b.f45907b.getClass();
                String lowerCase = "http2".toLowerCase(Locale.ROOT);
                AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
                EnumC12062b enumC12062b = (!lowerCase.equals("grpc") && lowerCase.equals("http2")) ? EnumC12062b.HTTP2 : EnumC12062b.GRPC;
                ManagedChannel managedChannelM21496b = enumC12062b == EnumC12062b.GRPC ? c12067g.m21496b(C12067g.f45935o, endpoint, C12067g.f45941u) : C12067g.m21494p(endpoint);
                int i11 = 0;
                if (managedChannelM21496b == null) {
                    throw new C8243b("Gateway service channel not initialized", 0, 6);
                }
                C1156g c1156g = new C1156g(AbstractC8618d.m17696s(AbstractC8618d.m17696s(managedChannelM21496b, Arrays.asList(new C12064d(C12067g.m21484c()))), Arrays.asList(new C4834c())), C8610b.f36304h.m17687e(AbstractC12084g.f45995c, EnumC12082e.BLOCKING).m17686d(C8660r.m17824a(10000L, TimeUnit.MILLISECONDS)), i11);
                C1178u c1178u = (C1178u) this.f29549H;
                AbstractC8618d abstractC8618d = (AbstractC8618d) c1156g.f19914b;
                C7480a c7480a = AbstractC1160i.f5031b;
                if (c7480a == null) {
                    synchronized (AbstractC1160i.class) {
                        try {
                            c7480a = AbstractC1160i.f5031b;
                            if (c7480a == null) {
                                C3929c c3929cM16005b = C7480a.m16005b();
                                c3929cM16005b.f20522d = EnumC8623e1.UNARY;
                                c3929cM16005b.f20523e = C7480a.m16004a("spac.compute_gateway.v1.Gateway", "PrefetchAttestations");
                                c3929cM16005b.f20519a = true;
                                C1178u c1178uM2855u = C1178u.m2855u();
                                C3512w c3512w = AbstractC4840c.f23198a;
                                c3929cM16005b.f20520b = new C4839b(c1178uM2855u);
                                c3929cM16005b.f20521c = new C4839b(C1180w.m2857t());
                                C7480a c7480aM11360b = c3929cM16005b.m11360b();
                                AbstractC1160i.f5031b = c7480aM11360b;
                                c7480a = c7480aM11360b;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                }
                C1180w c1180w = (C1180w) AbstractC12084g.m21520b(abstractC8618d, c7480a, (C8610b) c1156g.f19915c, c1178u);
                C13107k c13107k = AbstractC6180a.f27497a;
                AbstractC6405j.m14275c(c1180w);
                String service = (String) this.f29552s;
                AbstractC6405j.m14278f(service, "service");
                ArrayList arrayList = new ArrayList();
                for (C5146b c5146b : c1180w.m2858s()) {
                    AbstractC6405j.m14275c(c5146b);
                    arrayList.add(AbstractC6180a.m13984a(c5146b, service));
                }
                return arrayList;
            case 1:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                C6178p c6178pM21501r = C12067g.f45921a.m21501r((String) this.f29551f);
                C6173k c6173k = (C6173k) this.f29549H;
                AbstractC8618d abstractC8618d2 = (AbstractC8618d) c6178pM21501r.f19914b;
                C7480a c7480a2 = AbstractC6179q.f27495a;
                if (c7480a2 == null) {
                    synchronized (AbstractC6179q.class) {
                        try {
                            c7480a2 = AbstractC6179q.f27495a;
                            if (c7480a2 == null) {
                                C3929c c3929cM16005b2 = C7480a.m16005b();
                                c3929cM16005b2.f20522d = EnumC8623e1.UNARY;
                                c3929cM16005b2.f20523e = C7480a.m16004a("spac.token.v1.api.TokenService", "IssueOtts");
                                c3929cM16005b2.f20519a = true;
                                C6173k c6173kM13965A = C6173k.m13965A();
                                C3512w c3512w2 = AbstractC4840c.f23198a;
                                c3929cM16005b2.f20520b = new C4839b(c6173kM13965A);
                                c3929cM16005b2.f20521c = new C4839b(C6175m.m13977s());
                                C7480a c7480aM11360b2 = c3929cM16005b2.m11360b();
                                AbstractC6179q.f27495a = c7480aM11360b2;
                                c7480a2 = c7480aM11360b2;
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                        break;
                    }
                }
                return (C6175m) AbstractC12084g.m21520b(abstractC8618d2, c7480a2, (C8610b) c6178pM21501r.f19915c, c6173k);
            default:
                PendingCheckpointBinding pendingCheckpointBinding = (PendingCheckpointBinding) this.f29552s;
                EnumC9174a enumC9174a3 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                C7149a c7149a = (C7149a) this.f29551f;
                C7154f c7154f = (C7154f) this.f29549H;
                String str = (String) c7149a.m15494c(c7154f);
                if (str != null) {
                    C9868w c9868w = C9868w.f40473a;
                    collectionM19078b = C9868w.m19078b(str);
                    if (collectionM19078b == null) {
                        collectionM19078b = C7339v.f30921a;
                    }
                } else {
                    collectionM19078b = C7339v.f30921a;
                }
                if (collectionM19078b.isEmpty()) {
                    c7149a.m15497f(c7154f, C9868w.f40474b.m22577j(AbstractC7332o.m15745g0(collectionM19078b, pendingCheckpointBinding)));
                } else {
                    Iterator it = collectionM19078b.iterator();
                    while (it.hasNext()) {
                        if (AbstractC6405j.m14274b(((PendingCheckpointBinding) it.next()).getCheckpointDigest(), pendingCheckpointBinding.getCheckpointDigest())) {
                        }
                    }
                    c7149a.m15497f(c7154f, C9868w.f40474b.m22577j(AbstractC7332o.m15745g0(collectionM19078b, pendingCheckpointBinding)));
                }
                return Unit.f28134a;
        }
    }
}
