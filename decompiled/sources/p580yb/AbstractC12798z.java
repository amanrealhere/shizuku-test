package p580yb;

import ac.C0236v;
import androidx.fragment.app.C0468m0;
import com.google.common.util.concurrent.C1739n;
import com.google.common.util.concurrent.C1742q;
import com.google.common.util.concurrent.EnumC1736k;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.net.URI;
import java.time.Duration;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.ServiceLoader;
import java.util.concurrent.ExecutionException;
import p027b4.C0998f;
import p430rr.RunnableC9043k0;
import p457t9.CallableC9775p;
import p474u9.AbstractC10155j0;
import p523wb.AbstractC11434a;
import p547xb.InterfaceC12014b;
import p578y9.AbstractC12544nf;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: yb.z */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12798z extends AbstractC11434a {

    /* JADX INFO: renamed from: a */
    public final Duration f47362a;

    /* JADX INFO: renamed from: b */
    public final Duration f47363b;

    /* JADX INFO: renamed from: c */
    public final byte[] f47364c;

    /* JADX INFO: renamed from: d */
    public volatile C12796x f47365d;

    /* JADX INFO: renamed from: e */
    public transient RunnableC12797y f47366e;

    /* JADX INFO: renamed from: f */
    public static final Duration f47360f = Duration.ofMinutes(5);

    /* JADX INFO: renamed from: s */
    public static final Duration f47361s = Duration.ofMinutes(6);

    /* JADX INFO: renamed from: H */
    public static final C0236v f47359H = C0236v.f713s;

    public AbstractC12798z(C12761a c12761a) {
        Duration duration = f47361s;
        Duration duration2 = f47360f;
        this.f47364c = new byte[0];
        this.f47365d = null;
        if (c12761a != null) {
            this.f47365d = C12796x.m22293a(c12761a, f47359H);
        }
        AbstractC12580pf.m22112i(duration, "refreshMargin");
        this.f47363b = duration;
        AbstractC12580pf.m22108e(!duration.isNegative(), "refreshMargin can't be negative");
        AbstractC12580pf.m22112i(duration2, "expirationMargin");
        this.f47362a = duration2;
        AbstractC12580pf.m22108e(!duration2.isNegative(), "expirationMargin can't be negative");
    }

    /* JADX INFO: renamed from: e */
    public static Object m22294e(C12762a0 c12762a0) {
        Iterator it = ServiceLoader.load(InterfaceC12014b.class).iterator();
        return it.hasNext() ? it.next() : c12762a0;
    }

    /* JADX INFO: renamed from: i */
    public static Object m22295i(ListenableFuture listenableFuture) {
        try {
            return listenableFuture.get();
        } catch (InterruptedException e2) {
            Thread.currentThread().interrupt();
            throw new IOException("Interrupted while asynchronously refreshing the access token", e2);
        } catch (ExecutionException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new IOException("Unexpected error refreshing access token", cause);
        }
    }

    @Override // p523wb.AbstractC11434a
    /* JADX INFO: renamed from: a */
    public Map mo20693a(URI uri) {
        return ((C12796x) m22295i(m22296c(EnumC1736k.INSTANCE))).f47357b;
    }

    @Override // p523wb.AbstractC11434a
    /* JADX INFO: renamed from: b */
    public final void mo20694b() {
        C0998f c0998fM22298f = m22298f();
        RunnableC12797y runnableC12797y = (RunnableC12797y) c0998fM22298f.f4149c;
        EnumC1736k enumC1736k = EnumC1736k.INSTANCE;
        if (c0998fM22298f.f4148b) {
            enumC1736k.execute(runnableC12797y);
        }
        m22295i(runnableC12797y);
    }

    /* JADX INFO: renamed from: c */
    public final ListenableFuture m22296c(EnumC1736k enumC1736k) {
        C0998f c0998fM22298f;
        EnumC12795w enumC12795wM22299g = m22299g();
        EnumC12795w enumC12795w = EnumC12795w.FRESH;
        if (enumC12795wM22299g == enumC12795w) {
            return AbstractC10155j0.m19408b(this.f47365d);
        }
        synchronized (this.f47364c) {
            try {
                c0998fM22298f = m22299g() != enumC12795w ? m22298f() : null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (c0998fM22298f != null && c0998fM22298f.f4148b) {
            enumC1736k.execute((RunnableC12797y) c0998fM22298f.f4149c);
        }
        synchronized (this.f47364c) {
            try {
                if (m22299g() != EnumC12795w.EXPIRED) {
                    return AbstractC10155j0.m19408b(this.f47365d);
                }
                if (c0998fM22298f != null) {
                    return (RunnableC12797y) c0998fM22298f.f4149c;
                }
                IllegalStateException illegalStateException = new IllegalStateException("Credentials expired, but there is no task to refresh");
                C1739n c1739n = new C1739n();
                c1739n.setException(illegalStateException);
                return c1739n;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final C12761a m22297d() {
        C12796x c12796x = this.f47365d;
        if (c12796x != null) {
            return c12796x.f47356a;
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (obj instanceof AbstractC12798z) {
            return Objects.equals(this.f47365d, ((AbstractC12798z) obj).f47365d);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final C0998f m22298f() {
        synchronized (this.f47364c) {
            try {
                RunnableC12797y runnableC12797y = this.f47366e;
                if (runnableC12797y != null) {
                    return new C0998f((Object) runnableC12797y, false, 11);
                }
                C1742q c1742q = new C1742q(new CallableC9775p(6, this));
                RunnableC12797y runnableC12797y2 = new RunnableC12797y(c1742q, new RunnableC9043k0(25, this, c1742q));
                this.f47366e = runnableC12797y2;
                return new C0998f((Object) runnableC12797y2, true, 11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final EnumC12795w m22299g() {
        C12796x c12796x = this.f47365d;
        if (c12796x == null) {
            return EnumC12795w.EXPIRED;
        }
        Long l11 = c12796x.f47356a.f47198b;
        Date date = l11 == null ? null : new Date(l11.longValue());
        if (date == null) {
            return EnumC12795w.FRESH;
        }
        Duration durationOfMillis = Duration.ofMillis(date.getTime() - System.currentTimeMillis());
        if (durationOfMillis.compareTo(this.f47362a) <= 0) {
            return EnumC12795w.EXPIRED;
        }
        return durationOfMillis.compareTo(this.f47363b) <= 0 ? EnumC12795w.STALE : EnumC12795w.FRESH;
    }

    /* JADX INFO: renamed from: h */
    public abstract C12761a mo22275h();

    public int hashCode() {
        return Objects.hashCode(this.f47365d);
    }

    public String toString() {
        C0236v c0236v;
        C12761a c12761a;
        C12796x c12796x = this.f47365d;
        if (c12796x != null) {
            c0236v = c12796x.f47357b;
            c12761a = c12796x.f47356a;
        } else {
            c0236v = null;
            c12761a = null;
        }
        C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
        c0468m0M22073b.m1372j(c0236v, "requestMetadata");
        c0468m0M22073b.m1372j(c12761a, "temporaryAccess");
        return c0468m0M22073b.toString();
    }
}
