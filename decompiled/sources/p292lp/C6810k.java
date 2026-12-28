package p292lp;

import com.sec.spac.core.domain.model.PolicyFetchResult;
import com.sec.spac.core.domain.model.tuf.TufConfigurationFetchResult;
import io.C5690c;
import io.C5692e;
import java.io.IOException;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6395a;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p099dq.AbstractC4012c;
import p257k3.AbstractC6317a;
import p403qr.C8668t1;
import p403qr.C8677w1;
import p403qr.EnumC8665s1;
import p522w9.AbstractC11000cc;
import p522w9.AbstractC11392xb;
import p559xq.C12067g;

/* JADX INFO: renamed from: lp.k */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6810k extends AbstractC6395a implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ int f29646H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6810k(int i11, Object obj, Class cls, String str, String str2, int i12, int i13) {
        super(i11, i12, cls, obj, str, str2);
        this.f29646H = i13;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object unknownFailure;
        Object unknownFailure2;
        switch (this.f29646H) {
            case 0:
                String str = (String) obj;
                ((C6814m) this.f28136a).getClass();
                try {
                    C5692e c5692eM2820A = C12067g.f45921a.m21500q(str).m2820A((C5690c) C5690c.m13206t().m10466a());
                    AbstractC6405j.m14275c(c5692eM2820A);
                    return new PolicyFetchResult.Success(AbstractC11392xb.m20654a(c5692eM2820A), c5692eM2820A);
                } catch (CancellationException e2) {
                    throw e2;
                } catch (C8677w1 e11) {
                    StringBuilder sb2 = new StringBuilder("FetchPolicy: ");
                    C8668t1 c8668t1 = e11.f36480a;
                    sb2.append(c8668t1);
                    AbstractC4012c.m11452d("PolicyDataSource", sb2.toString(), null);
                    PolicyFetchResult.CancellationFailure.INSTANCE.getClass();
                    if (c8668t1.f36460a == EnumC8665s1.CANCELLED) {
                        unknownFailure = new PolicyFetchResult.CancellationFailure(e11);
                    } else {
                        PolicyFetchResult.NetworkFailure.INSTANCE.getClass();
                        unknownFailure = AbstractC7333p.m15780j(EnumC8665s1.UNAVAILABLE, EnumC8665s1.DEADLINE_EXCEEDED, EnumC8665s1.ABORTED, EnumC8665s1.RESOURCE_EXHAUSTED).contains(c8668t1.f36460a) ? new PolicyFetchResult.NetworkFailure(e11) : new PolicyFetchResult.ParseFailure(e11);
                    }
                    return unknownFailure;
                } catch (Exception e12) {
                    AbstractC6317a.m14177u("FetchPolicy: Unknown error - ", e12.getMessage(), "PolicyDataSource", null);
                    if (e12 instanceof IOException) {
                        return new PolicyFetchResult.NetworkFailure(new C8677w1(C8668t1.f36457m.m17840g(e12).m17841h(e12.getMessage()), null));
                    }
                    unknownFailure = new PolicyFetchResult.UnknownFailure(e12);
                    return unknownFailure;
                }
            default:
                String str2 = (String) obj;
                ((C6819o0) this.f28136a).getClass();
                try {
                    C5692e c5692eM2820A2 = C12067g.f45921a.m21500q(str2).m2820A((C5690c) C5690c.m13206t().m10466a());
                    AbstractC6405j.m14275c(c5692eM2820A2);
                    return new TufConfigurationFetchResult.Success(AbstractC11000cc.m20351a(c5692eM2820A2));
                } catch (IOException e13) {
                    AbstractC4012c.m11452d("TufPolicyDataSource", "TufPolicyDataSource network error: " + e13.getMessage(), null);
                    unknownFailure2 = new TufConfigurationFetchResult.NetworkFailure(e13);
                    return unknownFailure2;
                } catch (CancellationException e14) {
                    throw e14;
                } catch (C8677w1 e15) {
                    StringBuilder sb3 = new StringBuilder("TufPolicyDataSource gRPC error: ");
                    C8668t1 c8668t2 = e15.f36480a;
                    sb3.append(c8668t2);
                    AbstractC4012c.m11452d("TufPolicyDataSource", sb3.toString(), null);
                    PolicyFetchResult.NetworkFailure.INSTANCE.getClass();
                    unknownFailure2 = AbstractC7333p.m15780j(EnumC8665s1.UNAVAILABLE, EnumC8665s1.DEADLINE_EXCEEDED, EnumC8665s1.ABORTED, EnumC8665s1.RESOURCE_EXHAUSTED).contains(c8668t2.f36460a) ? new TufConfigurationFetchResult.NetworkFailure(e15) : new TufConfigurationFetchResult.UnknownFailure(e15);
                    return unknownFailure2;
                } catch (Exception e16) {
                    AbstractC4012c.m11452d("TufPolicyDataSource", "TufPolicyDataSource error: " + e16.getMessage(), null);
                    unknownFailure2 = new TufConfigurationFetchResult.UnknownFailure(e16);
                    return unknownFailure2;
                }
        }
    }
}
