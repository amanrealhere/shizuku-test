package p624zy;

import java.io.IOException;
import java.net.ProtocolException;
import kotlin.jvm.internal.AbstractC6405j;
import p227iz.AbstractC5910k;
import p227iz.C5906g;
import p227iz.InterfaceC5924y;

/* JADX INFO: renamed from: zy.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C13218c extends AbstractC5910k {

    /* JADX INFO: renamed from: b */
    public final long f48451b;

    /* JADX INFO: renamed from: c */
    public long f48452c;

    /* JADX INFO: renamed from: d */
    public boolean f48453d;

    /* JADX INFO: renamed from: e */
    public boolean f48454e;

    /* JADX INFO: renamed from: f */
    public boolean f48455f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C13219d f48456s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13218c(C13219d c13219d, InterfaceC5924y delegate, long j11) {
        super(delegate);
        AbstractC6405j.m14278f(delegate, "delegate");
        this.f48456s = c13219d;
        this.f48451b = j11;
        this.f48453d = true;
        if (j11 == 0) {
            m22672a(null);
        }
    }

    @Override // p227iz.InterfaceC5924y
    /* JADX INFO: renamed from: O */
    public final long mo2962O(C5906g sink, long j11) throws IOException {
        AbstractC6405j.m14278f(sink, "sink");
        if (this.f48455f) {
            throw new IllegalStateException("closed");
        }
        try {
            long jMo2962O = this.f26517a.mo2962O(sink, j11);
            if (this.f48453d) {
                this.f48453d = false;
                this.f48456s.f48458b.getClass();
            }
            if (jMo2962O == -1) {
                m22672a(null);
                return -1L;
            }
            long j12 = this.f48452c + jMo2962O;
            long j13 = this.f48451b;
            if (j13 == -1 || j12 <= j13) {
                this.f48452c = j12;
                if (j12 == j13) {
                    m22672a(null);
                }
                return jMo2962O;
            }
            throw new ProtocolException("expected " + j13 + " bytes but received " + j12);
        } catch (IOException e2) {
            throw m22672a(e2);
        }
    }

    /* JADX INFO: renamed from: a */
    public final IOException m22672a(IOException iOException) {
        if (this.f48454e) {
            return iOException;
        }
        this.f48454e = true;
        C13219d c13219d = this.f48456s;
        if (iOException == null && this.f48453d) {
            this.f48453d = false;
            c13219d.f48458b.getClass();
        }
        return c13219d.m22673a(true, false, iOException);
    }

    @Override // p227iz.AbstractC5910k, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f48455f) {
            return;
        }
        this.f48455f = true;
        try {
            super.close();
            m22672a(null);
        } catch (IOException e2) {
            throw m22672a(e2);
        }
    }
}
