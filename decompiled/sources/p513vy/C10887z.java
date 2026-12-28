package p513vy;

import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.AbstractC6405j;
import p204hz.C5541c;
import p234j5.C6099a;
import p359ow.C8055d;
import p522w9.AbstractC10952a2;
import p535wy.AbstractC11571b;

/* JADX INFO: renamed from: vy.z */
/* JADX INFO: loaded from: classes2.dex */
public final class C10887z {

    /* JADX INFO: renamed from: A */
    public C8055d f43357A;

    /* JADX INFO: renamed from: a */
    public C10874m f43358a = new C10874m();

    /* JADX INFO: renamed from: b */
    public C10869j f43359b = new C10869j(5, TimeUnit.MINUTES);

    /* JADX INFO: renamed from: c */
    public final ArrayList f43360c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public final ArrayList f43361d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public C6099a f43362e = new C6099a(29, AbstractC10876o.f43310a);

    /* JADX INFO: renamed from: f */
    public boolean f43363f = true;

    /* JADX INFO: renamed from: g */
    public C10853b f43364g;

    /* JADX INFO: renamed from: h */
    public boolean f43365h;

    /* JADX INFO: renamed from: i */
    public boolean f43366i;

    /* JADX INFO: renamed from: j */
    public C10853b f43367j;

    /* JADX INFO: renamed from: k */
    public C10853b f43368k;

    /* JADX INFO: renamed from: l */
    public ProxySelector f43369l;

    /* JADX INFO: renamed from: m */
    public C10853b f43370m;

    /* JADX INFO: renamed from: n */
    public SocketFactory f43371n;

    /* JADX INFO: renamed from: o */
    public SSLSocketFactory f43372o;

    /* JADX INFO: renamed from: p */
    public X509TrustManager f43373p;

    /* JADX INFO: renamed from: q */
    public List f43374q;

    /* JADX INFO: renamed from: r */
    public List f43375r;

    /* JADX INFO: renamed from: s */
    public C5541c f43376s;

    /* JADX INFO: renamed from: t */
    public C10863g f43377t;

    /* JADX INFO: renamed from: u */
    public AbstractC10952a2 f43378u;

    /* JADX INFO: renamed from: v */
    public int f43379v;

    /* JADX INFO: renamed from: w */
    public int f43380w;

    /* JADX INFO: renamed from: x */
    public int f43381x;

    /* JADX INFO: renamed from: y */
    public int f43382y;

    /* JADX INFO: renamed from: z */
    public long f43383z;

    public C10887z() {
        C10853b c10853b = C10853b.f43220a;
        this.f43364g = c10853b;
        this.f43365h = true;
        this.f43366i = true;
        this.f43367j = C10853b.f43221b;
        this.f43368k = C10853b.f43222c;
        this.f43370m = c10853b;
        SocketFactory socketFactory = SocketFactory.getDefault();
        AbstractC6405j.m14277e(socketFactory, "getDefault()");
        this.f43371n = socketFactory;
        this.f43374q = C10852a0.f43192u2;
        this.f43375r = C10852a0.f43191t2;
        this.f43376s = C5541c.f25411a;
        this.f43377t = C10863g.f43253c;
        this.f43380w = 10000;
        this.f43381x = 10000;
        this.f43382y = 10000;
        this.f43383z = 1024L;
    }

    /* JADX INFO: renamed from: a */
    public final void m20280a(long j11, TimeUnit unit) {
        AbstractC6405j.m14278f(unit, "unit");
        this.f43380w = AbstractC11571b.m20822b(j11, unit);
    }

    /* JADX INFO: renamed from: b */
    public final void m20281b(long j11, TimeUnit unit) {
        AbstractC6405j.m14278f(unit, "unit");
        this.f43381x = AbstractC11571b.m20822b(j11, unit);
    }

    /* JADX INFO: renamed from: c */
    public final void m20282c(long j11, TimeUnit unit) {
        AbstractC6405j.m14278f(unit, "unit");
        this.f43382y = AbstractC11571b.m20822b(j11, unit);
    }
}
