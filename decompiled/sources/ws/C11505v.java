package ws;

import androidx.fragment.app.C0436e0;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import mu.AbstractC7329l;
import p561xs.AbstractC12090f;
import p561xs.C12085a;
import p561xs.C12089e;
import p578y9.AbstractC12380ec;

/* JADX INFO: renamed from: ws.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C11505v extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f44509b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C11478h0 f44510c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C11505v(C11478h0 c11478h0, int i11) {
        super(0);
        this.f44509b = i11;
        this.f44510c = c11478h0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f44509b) {
            case 0:
                C11478h0 c11478h0 = this.f44510c;
                C11500s0 c11500s0 = c11478h0.serverHello;
                if (c11500s0 == null) {
                    AbstractC6405j.m14283k("serverHello");
                    throw null;
                }
                C11467c suite = c11500s0.f44498c;
                byte[] keyMaterial = (byte[]) c11478h0.f44459e.getValue();
                AbstractC6405j.m14278f(suite, "suite");
                AbstractC6405j.m14278f(keyMaterial, "keyMaterial");
                int i11 = AbstractC12090f.f46013a[suite.f44419n.ordinal()];
                if (i11 == 1) {
                    return new C12089e(suite, keyMaterial);
                }
                if (i11 == 2) {
                    return new C12085a(suite, keyMaterial);
                }
                throw new C0436e0(7);
            default:
                C11478h0 c11478h1 = this.f44510c;
                C11500s0 c11500s1 = c11478h1.serverHello;
                if (c11500s1 == null) {
                    AbstractC6405j.m14283k("serverHello");
                    throw null;
                }
                C11467c c11467c = c11500s1.f44498c;
                SecretKeySpec secretKeySpec = c11478h1.masterSecret;
                if (secretKeySpec == null) {
                    AbstractC6405j.m14283k("masterSecret");
                    throw null;
                }
                C11500s0 c11500s2 = c11478h1.serverHello;
                if (c11500s2 == null) {
                    AbstractC6405j.m14283k("serverHello");
                    throw null;
                }
                byte[] bArrM15673G = AbstractC7329l.m15673G(c11500s2.f44496a, c11478h1.f44458d);
                int i12 = c11467c.f44420o;
                int i13 = c11467c.f44421p;
                int i14 = c11467c.f44412g * 2;
                return AbstractC12380ec.m21898a(secretKeySpec, AbstractC11475g.f44439b, bArrM15673G, i14 + (i12 * 2) + (i13 * 2));
        }
    }
}
