package p605z5;

import kotlin.jvm.internal.AbstractC6405j;
import p113e6.InterfaceC4197a;
import p474u9.AbstractC10184l7;
import p578y9.AbstractC12686vd;

/* JADX INFO: renamed from: z5.u */
/* JADX INFO: loaded from: classes.dex */
public final class C13018u implements InterfaceC4197a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4197a f48136a;

    /* JADX INFO: renamed from: b */
    public final long f48137b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C12998b0 f48138c;

    public C13018u(C12998b0 c12998b0, InterfaceC4197a delegate) {
        AbstractC6405j.m14278f(delegate, "delegate");
        this.f48138c = c12998b0;
        this.f48136a = delegate;
        this.f48137b = AbstractC12686vd.m22201a();
    }

    @Override // p113e6.InterfaceC4197a
    /* JADX INFO: renamed from: H */
    public final String mo2055H(int i11) {
        if (this.f48138c.f48060e) {
            AbstractC10184l7.m19464b(21, "Statement is recycled");
            throw null;
        }
        if (this.f48137b == AbstractC12686vd.m22201a()) {
            return this.f48136a.mo2055H(i11);
        }
        AbstractC10184l7.m19464b(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // p113e6.InterfaceC4197a
    public final void bindBlob(int i11, byte[] value) {
        AbstractC6405j.m14278f(value, "value");
        if (this.f48138c.f48060e) {
            AbstractC10184l7.m19464b(21, "Statement is recycled");
            throw null;
        }
        if (this.f48137b == AbstractC12686vd.m22201a()) {
            this.f48136a.bindBlob(i11, value);
        } else {
            AbstractC10184l7.m19464b(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // p113e6.InterfaceC4197a
    public final void bindDouble(int i11, double d11) {
        if (this.f48138c.f48060e) {
            AbstractC10184l7.m19464b(21, "Statement is recycled");
            throw null;
        }
        if (this.f48137b == AbstractC12686vd.m22201a()) {
            this.f48136a.bindDouble(i11, d11);
        } else {
            AbstractC10184l7.m19464b(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // p113e6.InterfaceC4197a
    public final void bindLong(int i11, long j11) {
        if (this.f48138c.f48060e) {
            AbstractC10184l7.m19464b(21, "Statement is recycled");
            throw null;
        }
        if (this.f48137b == AbstractC12686vd.m22201a()) {
            this.f48136a.bindLong(i11, j11);
        } else {
            AbstractC10184l7.m19464b(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // p113e6.InterfaceC4197a
    public final void bindNull(int i11) {
        if (this.f48138c.f48060e) {
            AbstractC10184l7.m19464b(21, "Statement is recycled");
            throw null;
        }
        if (this.f48137b == AbstractC12686vd.m22201a()) {
            this.f48136a.bindNull(i11);
        } else {
            AbstractC10184l7.m19464b(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // p113e6.InterfaceC4197a
    public final void clearBindings() {
        if (this.f48138c.f48060e) {
            AbstractC10184l7.m19464b(21, "Statement is recycled");
            throw null;
        }
        if (this.f48137b == AbstractC12686vd.m22201a()) {
            this.f48136a.clearBindings();
        } else {
            AbstractC10184l7.m19464b(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        if (this.f48138c.f48060e) {
            AbstractC10184l7.m19464b(21, "Statement is recycled");
            throw null;
        }
        if (this.f48137b == AbstractC12686vd.m22201a()) {
            this.f48136a.close();
        } else {
            AbstractC10184l7.m19464b(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // p113e6.InterfaceC4197a
    public final byte[] getBlob(int i11) {
        if (this.f48138c.f48060e) {
            AbstractC10184l7.m19464b(21, "Statement is recycled");
            throw null;
        }
        if (this.f48137b == AbstractC12686vd.m22201a()) {
            return this.f48136a.getBlob(i11);
        }
        AbstractC10184l7.m19464b(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // p113e6.InterfaceC4197a
    public final int getColumnCount() {
        if (this.f48138c.f48060e) {
            AbstractC10184l7.m19464b(21, "Statement is recycled");
            throw null;
        }
        if (this.f48137b == AbstractC12686vd.m22201a()) {
            return this.f48136a.getColumnCount();
        }
        AbstractC10184l7.m19464b(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // p113e6.InterfaceC4197a
    public final String getColumnName(int i11) {
        if (this.f48138c.f48060e) {
            AbstractC10184l7.m19464b(21, "Statement is recycled");
            throw null;
        }
        if (this.f48137b == AbstractC12686vd.m22201a()) {
            return this.f48136a.getColumnName(i11);
        }
        AbstractC10184l7.m19464b(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // p113e6.InterfaceC4197a
    public final long getLong(int i11) {
        if (this.f48138c.f48060e) {
            AbstractC10184l7.m19464b(21, "Statement is recycled");
            throw null;
        }
        if (this.f48137b == AbstractC12686vd.m22201a()) {
            return this.f48136a.getLong(i11);
        }
        AbstractC10184l7.m19464b(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // p113e6.InterfaceC4197a
    public final boolean isNull(int i11) {
        if (this.f48138c.f48060e) {
            AbstractC10184l7.m19464b(21, "Statement is recycled");
            throw null;
        }
        if (this.f48137b == AbstractC12686vd.m22201a()) {
            return this.f48136a.isNull(i11);
        }
        AbstractC10184l7.m19464b(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // p113e6.InterfaceC4197a
    public final void reset() {
        if (this.f48138c.f48060e) {
            AbstractC10184l7.m19464b(21, "Statement is recycled");
            throw null;
        }
        if (this.f48137b == AbstractC12686vd.m22201a()) {
            this.f48136a.reset();
        } else {
            AbstractC10184l7.m19464b(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // p113e6.InterfaceC4197a
    public final boolean step() {
        if (this.f48138c.f48060e) {
            AbstractC10184l7.m19464b(21, "Statement is recycled");
            throw null;
        }
        if (this.f48137b == AbstractC12686vd.m22201a()) {
            return this.f48136a.step();
        }
        AbstractC10184l7.m19464b(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // p113e6.InterfaceC4197a
    /* JADX INFO: renamed from: u */
    public final void mo2056u(int i11, String value) {
        AbstractC6405j.m14278f(value, "value");
        if (this.f48138c.f48060e) {
            AbstractC10184l7.m19464b(21, "Statement is recycled");
            throw null;
        }
        if (this.f48137b == AbstractC12686vd.m22201a()) {
            this.f48136a.mo2056u(i11, value);
        } else {
            AbstractC10184l7.m19464b(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }
}
