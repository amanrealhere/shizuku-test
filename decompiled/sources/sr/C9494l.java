package sr;

import io.grpc.Metadata;
import p227iz.C5906g;
import p316n5.C7480a;
import p321nd.C7539a;
import p359ow.C8055d;
import p403qr.C8606a;
import p403qr.C8610b;
import p403qr.C8626f1;
import p430rr.AbstractC8986c;
import p430rr.C9062m5;
import p430rr.C9097r5;

/* JADX INFO: renamed from: sr.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C9494l extends AbstractC8986c {

    /* JADX INFO: renamed from: q */
    public static final C5906g f39015q = new C5906g();

    /* JADX INFO: renamed from: i */
    public final C7480a f39016i;

    /* JADX INFO: renamed from: j */
    public final String f39017j;

    /* JADX INFO: renamed from: k */
    public final C9062m5 f39018k;

    /* JADX INFO: renamed from: l */
    public final String f39019l;

    /* JADX INFO: renamed from: m */
    public final C9493k f39020m;

    /* JADX INFO: renamed from: n */
    public final C8055d f39021n;

    /* JADX INFO: renamed from: o */
    public final C8606a f39022o;

    /* JADX INFO: renamed from: p */
    public boolean f39023p;

    public C9494l(C7480a c7480a, Metadata metadata, C9486d c9486d, C9498p c9498p, C8626f1 c8626f1, Object obj, int i11, int i12, String str, String str2, C9062m5 c9062m5, C9097r5 c9097r5, C8610b c8610b) {
        super(new C7539a(17), c9062m5, c9097r5, metadata, c8610b, false);
        this.f39021n = new C8055d(this);
        this.f39023p = false;
        this.f39018k = c9062m5;
        this.f39016i = c7480a;
        this.f39019l = str;
        this.f39017j = str2;
        this.f39022o = c9498p.f39074w;
        String str3 = c7480a.f31295b;
        this.f39020m = new C9493k(this, i11, c9062m5, obj, c9486d, c8626f1, c9498p, i12, c8610b);
    }
}
