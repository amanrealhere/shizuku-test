package p624zy;

import java.io.IOException;
import java.net.ProtocolException;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p227iz.C5900a0;
import p227iz.C5906g;
import p227iz.InterfaceC5922w;

/* JADX INFO: renamed from: zy.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C13217b implements InterfaceC5922w {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5922w f48445a;

    /* JADX INFO: renamed from: b */
    public final long f48446b;

    /* JADX INFO: renamed from: c */
    public boolean f48447c;

    /* JADX INFO: renamed from: d */
    public long f48448d;

    /* JADX INFO: renamed from: e */
    public boolean f48449e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C13219d f48450f;

    public C13217b(C13219d c13219d, InterfaceC5922w delegate, long j11) {
        AbstractC6405j.m14278f(delegate, "delegate");
        this.f48450f = c13219d;
        this.f48445a = delegate;
        this.f48446b = j11;
    }

    /* JADX INFO: renamed from: a */
    public final void m22669a() {
        this.f48445a.close();
    }

    @Override // p227iz.InterfaceC5922w
    /* JADX INFO: renamed from: c */
    public final C5900a0 mo2965c() {
        return this.f48445a.mo2965c();
    }

    @Override // p227iz.InterfaceC5922w, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f48449e) {
            return;
        }
        this.f48449e = true;
        long j11 = this.f48446b;
        if (j11 != -1 && this.f48448d != j11) {
            throw new ProtocolException("unexpected end of stream");
        }
        try {
            m22669a();
            m22670d(null);
        } catch (IOException e2) {
            throw m22670d(e2);
        }
    }

    /* JADX INFO: renamed from: d */
    public final IOException m22670d(IOException iOException) {
        if (this.f48447c) {
            return iOException;
        }
        this.f48447c = true;
        return this.f48450f.m22673a(false, true, iOException);
    }

    /* JADX INFO: renamed from: e */
    public final void m22671e() {
        this.f48445a.flush();
    }

    @Override // p227iz.InterfaceC5922w, java.io.Flushable
    public final void flush() throws IOException {
        try {
            m22671e();
        } catch (IOException e2) {
            throw m22670d(e2);
        }
    }

    @Override // p227iz.InterfaceC5922w
    /* JADX INFO: renamed from: g */
    public final void mo2966g(C5906g source, long j11) throws IOException {
        AbstractC6405j.m14278f(source, "source");
        if (this.f48449e) {
            throw new IllegalStateException("closed");
        }
        long j12 = this.f48446b;
        if (j12 != -1 && this.f48448d + j11 > j12) {
            StringBuilder sbM169u = AbstractC0073a.m169u(j12, "expected ", " bytes but received ");
            sbM169u.append(this.f48448d + j11);
            throw new ProtocolException(sbM169u.toString());
        }
        try {
            this.f48445a.mo2966g(source, j11);
            this.f48448d += j11;
        } catch (IOException e2) {
            throw m22670d(e2);
        }
    }

    public final String toString() {
        return C13217b.class.getSimpleName() + '(' + this.f48445a + ')';
    }
}
