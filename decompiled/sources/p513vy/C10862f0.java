package p513vy;

import okhttp3.Response;
import p031b8.C1080c;
import p504vm.C10762a;
import p624zy.C13219d;

/* JADX INFO: renamed from: vy.f0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C10862f0 {

    /* JADX INFO: renamed from: a */
    public C10762a f43240a;

    /* JADX INFO: renamed from: b */
    public EnumC10856c0 f43241b;

    /* JADX INFO: renamed from: d */
    public String f43243d;

    /* JADX INFO: renamed from: e */
    public C10879r f43244e;

    /* JADX INFO: renamed from: g */
    public AbstractC10866h0 f43246g;

    /* JADX INFO: renamed from: h */
    public Response f43247h;

    /* JADX INFO: renamed from: i */
    public Response f43248i;

    /* JADX INFO: renamed from: j */
    public Response f43249j;

    /* JADX INFO: renamed from: k */
    public long f43250k;

    /* JADX INFO: renamed from: l */
    public long f43251l;

    /* JADX INFO: renamed from: m */
    public C13219d f43252m;

    /* JADX INFO: renamed from: c */
    public int f43242c = -1;

    /* JADX INFO: renamed from: f */
    public C1080c f43245f = new C1080c(2);

    /* JADX INFO: renamed from: b */
    public static void m20245b(String str, Response response) {
        if (response != null) {
            if (response.f32781s != null) {
                throw new IllegalArgumentException(str.concat(".body != null").toString());
            }
            if (response.f32769H != null) {
                throw new IllegalArgumentException(str.concat(".networkResponse != null").toString());
            }
            if (response.f32770L != null) {
                throw new IllegalArgumentException(str.concat(".cacheResponse != null").toString());
            }
            if (response.f32771M != null) {
                throw new IllegalArgumentException(str.concat(".priorResponse != null").toString());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final Response m20246a() {
        int i11 = this.f43242c;
        if (i11 < 0) {
            throw new IllegalStateException(("code < 0: " + this.f43242c).toString());
        }
        C10762a c10762a = this.f43240a;
        if (c10762a == null) {
            throw new IllegalStateException("request == null");
        }
        EnumC10856c0 enumC10856c0 = this.f43241b;
        if (enumC10856c0 == null) {
            throw new IllegalStateException("protocol == null");
        }
        String str = this.f43243d;
        if (str != null) {
            return new Response(c10762a, enumC10856c0, str, i11, this.f43244e, this.f43245f.m2691e(), this.f43246g, this.f43247h, this.f43248i, this.f43249j, this.f43250k, this.f43251l, this.f43252m);
        }
        throw new IllegalStateException("message == null");
    }
}
