package sr;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import java.io.Closeable;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import p042c2.C1474v;
import p227iz.C5906g;
import p227iz.C5909j;
import q00.C8473c;
import tr.C9884i;
import tr.EnumC9876a;

/* JADX INFO: renamed from: sr.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C9486d implements Closeable {

    /* JADX INFO: renamed from: d */
    public static final Logger f38956d = Logger.getLogger(C9498p.class.getName());

    /* JADX INFO: renamed from: a */
    public final C9498p f38957a;

    /* JADX INFO: renamed from: b */
    public final C9484b f38958b;

    /* JADX INFO: renamed from: c */
    public final C8473c f38959c;

    public C9486d(C9498p c9498p, C9484b c9484b) {
        Level level = Level.FINE;
        this.f38959c = new C8473c();
        this.f38957a = c9498p;
        this.f38958b = c9484b;
    }

    /* JADX INFO: renamed from: a */
    public final void m18630a(C1474v c1474v) {
        EnumC9499q enumC9499q = EnumC9499q.OUTBOUND;
        C8473c c8473c = this.f38959c;
        if (c8473c.m17579o()) {
            ((Logger) c8473c.f35952c).log((Level) c8473c.f35951b, enumC9499q + " SETTINGS: ack=true");
        }
        try {
            this.f38958b.m18622a(c1474v);
        } catch (IOException e2) {
            this.f38957a.m18653o(e2);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            this.f38958b.close();
        } catch (IOException e2) {
            f38956d.log(e2.getClass().equals(IOException.class) ? Level.FINE : Level.INFO, "Failed closing connection", (Throwable) e2);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m18631d(boolean z9, int i11, C5906g c5906g, int i12) {
        C8473c c8473c = this.f38959c;
        EnumC9499q enumC9499q = EnumC9499q.OUTBOUND;
        c5906g.getClass();
        c8473c.m17580p(enumC9499q, i11, c5906g, i12, z9);
        try {
            C9884i c9884i = this.f38958b.f38941a;
            synchronized (c9884i) {
                if (c9884i.f40543e) {
                    throw new IOException("closed");
                }
                c9884i.m19121a(i11, i12, (byte) 0, z9 ? (byte) 1 : (byte) 0);
                if (i12 > 0) {
                    c9884i.f40539a.mo2966g(c5906g, i12);
                }
            }
        } catch (IOException e2) {
            this.f38957a.m18653o(e2);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m18632e(EnumC9876a enumC9876a, byte[] bArr) {
        C9484b c9484b = this.f38958b;
        this.f38959c.m17581q(EnumC9499q.OUTBOUND, 0, enumC9876a, C5909j.m13543g(bArr));
        try {
            c9484b.m18624e(enumC9876a, bArr);
            c9484b.flush();
        } catch (IOException e2) {
            this.f38957a.m18653o(e2);
        }
    }

    public final void flush() {
        try {
            this.f38958b.flush();
        } catch (IOException e2) {
            this.f38957a.m18653o(e2);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m18633h(int i11, int i12, boolean z9) {
        C8473c c8473c = this.f38959c;
        if (z9) {
            EnumC9499q enumC9499q = EnumC9499q.OUTBOUND;
            long j11 = (SeslTokenColorPrimitives.basic_token_gray_white & ((long) i12)) | (((long) i11) << 32);
            if (c8473c.m17579o()) {
                ((Logger) c8473c.f35952c).log((Level) c8473c.f35951b, enumC9499q + " PING: ack=true bytes=" + j11);
            }
        } else {
            c8473c.m17582r(EnumC9499q.OUTBOUND, (SeslTokenColorPrimitives.basic_token_gray_white & ((long) i12)) | (((long) i11) << 32));
        }
        try {
            this.f38958b.m18625h(i11, i12, z9);
        } catch (IOException e2) {
            this.f38957a.m18653o(e2);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m18634j(int i11, EnumC9876a enumC9876a) {
        this.f38959c.m17583t(EnumC9499q.OUTBOUND, i11, enumC9876a);
        try {
            this.f38958b.m18626j(i11, enumC9876a);
        } catch (IOException e2) {
            this.f38957a.m18653o(e2);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m18635l(int i11, long j11) {
        this.f38959c.m17585w(EnumC9499q.OUTBOUND, i11, j11);
        try {
            this.f38958b.m18628r(i11, j11);
        } catch (IOException e2) {
            this.f38957a.m18653o(e2);
        }
    }
}
