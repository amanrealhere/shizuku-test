package p153fq;

import io.grpc.ClientInterceptor;
import io.grpc.Metadata;
import java.util.BitSet;
import kotlin.jvm.internal.AbstractC6405j;
import p325nq.C7637a;
import p403qr.AbstractC8608a1;
import p403qr.AbstractC8618d;
import p403qr.AbstractC8681y;
import p403qr.C8633i;
import p403qr.C8676w0;
import p559xq.C12064d;
import p559xq.C12077q;
import p566xx.AbstractC12165o;

/* JADX INFO: renamed from: fq.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C4835d extends AbstractC8681y {

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f23186k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ ClientInterceptor f23187l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4835d(ClientInterceptor clientInterceptor, AbstractC8618d abstractC8618d, int i11) {
        super(abstractC8618d);
        this.f23186k = i11;
        this.f23187l = clientInterceptor;
    }

    @Override // p403qr.AbstractC8684z, p403qr.AbstractC8618d
    /* JADX INFO: renamed from: K */
    public final void mo12322K(AbstractC8618d abstractC8618d, Metadata headers) {
        int i11 = this.f23186k;
        ClientInterceptor clientInterceptor = this.f23187l;
        switch (i11) {
            case 0:
                AbstractC6405j.m14278f(headers, "headers");
                C4836e c4836e = (C4836e) clientInterceptor;
                String str = c4836e.f23188a;
                C8633i c8633i = Metadata.f25846e;
                BitSet bitSet = AbstractC8608a1.f36298d;
                headers.m13231h(new C8676w0("x-fastly-backend", c8633i), str);
                C12077q c12077q = c4836e.f23189b;
                String strM10396e = c12077q.f45976b.m10396e("ohttp_relay_kid", null);
                String strM10396e2 = c12077q.f45976b.m10396e("ohttp_relay_secret", null);
                if (strM10396e != null && !AbstractC12165o.m21648C(strM10396e) && strM10396e2 != null && !AbstractC12165o.m21648C(strM10396e2)) {
                    String value = C7637a.m16162a(strM10396e, strM10396e2);
                    AbstractC6405j.m14278f(value, "value");
                    headers.m13231h(new C8676w0("OHTTP-Relay-Authentication", c8633i), value);
                }
                super.mo12322K(abstractC8618d, headers);
                break;
            default:
                headers.m13229f((Metadata) ((C12064d) clientInterceptor).f45916b);
                super.mo12322K(abstractC8618d, headers);
                break;
        }
    }
}
