package p430rr;

import com.google.common.util.concurrent.ThreadFactoryC1749x;
import com.samsung.android.ocr.AbstractC2834b;
import ec.C4223b;
import io.grpc.Metadata;
import java.io.Closeable;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Level;
import java.util.logging.Logger;
import p403qr.AbstractC8618d;
import p403qr.AbstractC8624f;
import p403qr.AbstractC8630h;
import p403qr.AbstractC8631h0;
import p403qr.C8610b;
import p403qr.C8612b1;
import p403qr.C8627g;
import p403qr.C8633i;
import p403qr.C8646m0;
import p403qr.C8668t1;
import p403qr.C8676w0;
import p403qr.EnumC8665s1;
import p578y9.AbstractC12580pf;
import p609zb.C13078e;

/* JADX INFO: renamed from: rr.h1 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9023h1 {

    /* JADX INFO: renamed from: a */
    public static final Logger f37425a = Logger.getLogger(AbstractC9023h1.class.getName());

    /* JADX INFO: renamed from: b */
    public static final Set f37426b = Collections.unmodifiableSet(EnumSet.of(EnumC8665s1.OK, EnumC8665s1.INVALID_ARGUMENT, EnumC8665s1.NOT_FOUND, EnumC8665s1.ALREADY_EXISTS, EnumC8665s1.FAILED_PRECONDITION, EnumC8665s1.ABORTED, EnumC8665s1.OUT_OF_RANGE, EnumC8665s1.DATA_LOSS));

    /* JADX INFO: renamed from: c */
    public static final C8676w0 f37427c;

    /* JADX INFO: renamed from: d */
    public static final C8676w0 f37428d;

    /* JADX INFO: renamed from: e */
    public static final C8612b1 f37429e;

    /* JADX INFO: renamed from: f */
    public static final C8676w0 f37430f;

    /* JADX INFO: renamed from: g */
    public static final C8612b1 f37431g;

    /* JADX INFO: renamed from: h */
    public static final C8676w0 f37432h;

    /* JADX INFO: renamed from: i */
    public static final C8676w0 f37433i;

    /* JADX INFO: renamed from: j */
    public static final C8676w0 f37434j;

    /* JADX INFO: renamed from: k */
    public static final C8676w0 f37435k;

    /* JADX INFO: renamed from: l */
    public static final long f37436l;

    /* JADX INFO: renamed from: m */
    public static final C8984b4 f37437m;

    /* JADX INFO: renamed from: n */
    public static final C4223b f37438n;

    /* JADX INFO: renamed from: o */
    public static final C9009f1 f37439o;

    /* JADX INFO: renamed from: p */
    public static final C9035j f37440p;

    /* JADX INFO: renamed from: q */
    public static final C9035j f37441q;

    /* JADX INFO: renamed from: r */
    public static final C9035j f37442r;

    static {
        Charset.forName("US-ASCII");
        f37427c = new C8676w0("grpc-timeout", new C9035j(11));
        C8633i c8633i = Metadata.f25846e;
        f37428d = new C8676w0("grpc-encoding", c8633i);
        f37429e = AbstractC8631h0.m17766a("grpc-accept-encoding", new C9035j(10));
        f37430f = new C8676w0("content-encoding", c8633i);
        f37431g = AbstractC8631h0.m17766a("accept-encoding", new C9035j(10));
        f37432h = new C8676w0("content-length", c8633i);
        f37433i = new C8676w0("content-type", c8633i);
        f37434j = new C8676w0("te", c8633i);
        f37435k = new C8676w0("user-agent", c8633i);
        C13078e.f48252c.getClass();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f37436l = timeUnit.toNanos(20L);
        TimeUnit.HOURS.toNanos(2L);
        timeUnit.toNanos(20L);
        TimeUnit.MINUTES.toNanos(5L);
        f37437m = new C8984b4();
        f37438n = new C4223b("io.grpc.internal.CALL_OPTIONS_RPC_OWNED_BY_BALANCER", 2);
        f37439o = new C9009f1();
        f37440p = new C9035j(7);
        f37441q = new C9035j(8);
        f37442r = new C9035j(9);
    }

    /* JADX INFO: renamed from: a */
    public static URI m18314a(String str) {
        String str2;
        AbstractC12580pf.m22112i(str, "authority");
        try {
            str2 = str;
            try {
                return new URI(null, str2, null, null, null);
            } catch (URISyntaxException e2) {
                e = e2;
                throw new IllegalArgumentException("Invalid authority: ".concat(str2), e);
            }
        } catch (URISyntaxException e11) {
            e = e11;
            str2 = str;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m18315b(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException e2) {
            f37425a.log(Level.WARNING, "exception caught in closeQuietly", (Throwable) e2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC8630h[] m18316c(C8610b c8610b, Metadata metadata, int i11, boolean z9, boolean z11) {
        List list = c8610b.f36308d;
        int size = list.size();
        AbstractC8630h[] abstractC8630hArr = new AbstractC8630h[size + 1];
        C8610b c8610b2 = C8610b.f36304h;
        C8627g c8627g = new C8627g(c8610b, i11, z9, z11);
        for (int i12 = 0; i12 < list.size(); i12++) {
            abstractC8630hArr[i12] = ((AbstractC8624f) list.get(i12)).mo17720a(c8627g, metadata);
        }
        abstractC8630hArr[size] = f37439o;
        return abstractC8630hArr;
    }

    /* JADX INFO: renamed from: d */
    public static ThreadFactoryC1749x m18317d(String str) {
        Boolean bool = Boolean.TRUE;
        String.format(Locale.ROOT, str, 0);
        return new ThreadFactoryC1749x(Executors.defaultThreadFactory(), str, new AtomicLong(0L), bool);
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceC9143z m18318e(C8646m0 c8646m0, boolean z9) {
        C9107t1 c9107t1;
        AbstractC8618d abstractC8618d = c8646m0.f36404a;
        C8668t1 c8668t1 = c8646m0.f36406c;
        if (abstractC8618d == null) {
            c9107t1 = null;
        } else {
            C9127w1 c9127w1 = (C9127w1) abstractC8618d.mo17712m();
            c9107t1 = c9127w1.f37918x;
            if (c9107t1 == null) {
                c9127w1.f37907m.execute(new RunnableC9086q1(c9127w1, 1));
                c9107t1 = null;
            }
        }
        if (c9107t1 != null) {
            AbstractC8624f abstractC8624f = c8646m0.f36405b;
            return abstractC8624f == null ? c9107t1 : new C9138y0(abstractC8624f, c9107t1);
        }
        if (!c8668t1.m17839f()) {
            if (c8646m0.f36407d) {
                return new C9138y0(m18320g(c8668t1), EnumC9131x.DROPPED);
            }
            if (!z9) {
                return new C9138y0(m18320g(c8668t1), EnumC9131x.PROCESSED);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0029  */
    /* JADX WARN: Code duplicated, block: B:25:0x0035  */
    /* JADX INFO: renamed from: f */
    public static C8668t1 m18319f(int i11) {
        EnumC8665s1 enumC8665s1;
        if ((i11 >= 100 && i11 < 200) || i11 == 400) {
            enumC8665s1 = EnumC8665s1.INTERNAL;
        } else if (i11 == 401) {
            enumC8665s1 = EnumC8665s1.UNAUTHENTICATED;
        } else if (i11 == 403) {
            enumC8665s1 = EnumC8665s1.PERMISSION_DENIED;
        } else if (i11 == 404) {
            enumC8665s1 = EnumC8665s1.UNIMPLEMENTED;
        } else if (i11 == 429) {
            enumC8665s1 = EnumC8665s1.UNAVAILABLE;
        } else if (i11 != 431) {
            switch (i11) {
                case 502:
                case 503:
                case 504:
                    enumC8665s1 = EnumC8665s1.UNAVAILABLE;
                    break;
                default:
                    enumC8665s1 = EnumC8665s1.UNKNOWN;
                    break;
            }
        } else {
            enumC8665s1 = EnumC8665s1.INTERNAL;
        }
        return enumC8665s1.m17831b().m17841h("HTTP status code " + i11);
    }

    /* JADX INFO: renamed from: g */
    public static C8668t1 m18320g(C8668t1 c8668t1) {
        AbstractC12580pf.m22107d(c8668t1 != null);
        if (!f37426b.contains(c8668t1.f36460a)) {
            return c8668t1;
        }
        return C8668t1.f36456l.m17841h("Inappropriate status code from control plane: " + c8668t1.f36460a + " " + c8668t1.f36461b).m17840g(c8668t1.f36462c);
    }

    /* JADX INFO: renamed from: h */
    public static C8668t1 m18321h(EnumC8665s1 enumC8665s1, String str, C8668t1 c8668t1) {
        String string;
        C8668t1 c8668t1M17831b = enumC8665s1.m17831b();
        StringBuilder sbM8500q = AbstractC2834b.m8500q(str, ": ");
        String str2 = c8668t1.f36461b;
        EnumC8665s1 enumC8665s2 = c8668t1.f36460a;
        if (str2 == null) {
            string = enumC8665s2.toString();
        } else {
            string = enumC8665s2 + ": " + c8668t1.f36461b;
        }
        sbM8500q.append(string);
        return c8668t1M17831b.m17841h(sbM8500q.toString()).m17840g(c8668t1.f36462c);
    }
}
