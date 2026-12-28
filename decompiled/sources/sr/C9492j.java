package sr;

import com.google.protobuf.EnumC1814f0;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.OCDHelperConstant;
import io.grpc.okhttp.internal.C5696b;
import io.grpc.okhttp.internal.C5697c;
import io.grpc.okhttp.internal.EnumC5695a;
import io.grpc.okhttp.internal.EnumC5707m;
import java.util.EnumSet;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocketFactory;
import md.C7247b;
import p20.C8114d;
import p334o2.C7783n;
import p403qr.AbstractC8678x;
import p403qr.EnumC8613b2;
import p430rr.AbstractC9023h1;
import p430rr.C9097r5;
import p430rr.C9128w2;
import r50.C8886s;

/* JADX INFO: renamed from: sr.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C9492j extends AbstractC8678x {

    /* JADX INFO: renamed from: v */
    public static final C5697c f38982v;

    /* JADX INFO: renamed from: w */
    public static final C5697c f38983w;

    /* JADX INFO: renamed from: x */
    public static final long f38984x;

    /* JADX INFO: renamed from: y */
    public static final C7783n f38985y;

    /* JADX INFO: renamed from: j */
    public final C9128w2 f38986j;

    /* JADX INFO: renamed from: k */
    public final C8114d f38987k = C9097r5.f37713c;

    /* JADX INFO: renamed from: l */
    public final C7783n f38988l = f38985y;

    /* JADX INFO: renamed from: m */
    public final C7783n f38989m = new C7783n(AbstractC9023h1.f37441q);

    /* JADX INFO: renamed from: n */
    public SSLSocketFactory f38990n;

    /* JADX INFO: renamed from: o */
    public final C5697c f38991o;

    /* JADX INFO: renamed from: p */
    public EnumC9490h f38992p;

    /* JADX INFO: renamed from: q */
    public long f38993q;

    /* JADX INFO: renamed from: r */
    public final long f38994r;

    /* JADX INFO: renamed from: s */
    public int f38995s;

    /* JADX INFO: renamed from: t */
    public final int f38996t;

    /* JADX INFO: renamed from: u */
    public final int f38997u;

    static {
        Logger.getLogger(C9492j.class.getName());
        C5697c c5697c = C5697c.f25856e;
        C5696b c5696b = new C5696b(c5697c);
        EnumC5695a enumC5695a = EnumC5695a.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256;
        EnumC5695a enumC5695a2 = EnumC5695a.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256;
        EnumC5695a enumC5695a3 = EnumC5695a.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384;
        EnumC5695a enumC5695a4 = EnumC5695a.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384;
        EnumC5695a enumC5695a5 = EnumC5695a.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256;
        EnumC5695a enumC5695a6 = EnumC5695a.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256;
        c5696b.m13237b(enumC5695a, enumC5695a2, enumC5695a3, enumC5695a4, enumC5695a5, enumC5695a6, EnumC5695a.TLS_AES_128_GCM_SHA256, EnumC5695a.TLS_AES_256_GCM_SHA384, EnumC5695a.TLS_CHACHA20_POLY1305_SHA256);
        EnumC5707m enumC5707m = EnumC5707m.TLS_1_3;
        EnumC5707m enumC5707m2 = EnumC5707m.TLS_1_2;
        c5696b.m13239d(enumC5707m, enumC5707m2);
        c5696b.m13238c();
        f38982v = new C5697c(c5696b);
        C5696b c5696b2 = new C5696b(c5697c);
        c5696b2.m13237b(enumC5695a, enumC5695a2, enumC5695a3, enumC5695a4, enumC5695a5, enumC5695a6);
        c5696b2.m13239d(enumC5707m2);
        c5696b2.m13238c();
        f38983w = new C5697c(c5696b2);
        f38984x = TimeUnit.DAYS.toNanos(1000L);
        f38985y = new C7783n(new C7247b(17));
        EnumSet.of(EnumC8613b2.MTLS, EnumC8613b2.CUSTOM_MANAGERS);
    }

    public C9492j(String str) {
        this.f38991o = C9502t.f39092c instanceof C9501s ? f38982v : f38983w;
        this.f38992p = EnumC9490h.TLS;
        this.f38993q = Long.MAX_VALUE;
        this.f38994r = AbstractC9023h1.f37436l;
        this.f38995s = 65535;
        this.f38996t = OCDHelperConstant.TEMP_TO_CHECK_OBJECT_CAPTURE;
        this.f38997u = EnumC1814f0.EDITION_MAX_VALUE;
        this.f38986j = new C9128w2(str, new C8886s(this), new C8114d(10, this));
    }
}
