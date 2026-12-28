package bz;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.AbstractC6405j;
import p227iz.C5906g;
import p535wy.AbstractC11571b;
import p624zy.C13226k;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: bz.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C1231e extends AbstractC1228b {

    /* JADX INFO: renamed from: d */
    public long f5155d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C1234h f5156e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1231e(C1234h c1234h, long j11) {
        super(c1234h);
        this.f5156e = c1234h;
        this.f5155d = j11;
        if (j11 == 0) {
            m2963a();
        }
    }

    @Override // bz.AbstractC1228b, p227iz.InterfaceC5924y
    /* JADX INFO: renamed from: O */
    public final long mo2962O(C5906g sink, long j11) throws IOException {
        AbstractC6405j.m14278f(sink, "sink");
        if (j11 < 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17547h(j11, "byteCount < 0: ").toString());
        }
        if (this.f5146b) {
            throw new IllegalStateException("closed");
        }
        long j12 = this.f5155d;
        if (j12 == 0) {
            return -1L;
        }
        long jMo2962O = super.mo2962O(sink, Math.min(j12, j11));
        if (jMo2962O == -1) {
            ((C13226k) this.f5156e.f5164d).m22700k();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            m2963a();
            throw protocolException;
        }
        long j13 = this.f5155d - jMo2962O;
        this.f5155d = j13;
        if (j13 == 0) {
            m2963a();
        }
        return jMo2962O;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean zM20841u;
        if (this.f5146b) {
            return;
        }
        if (this.f5155d != 0) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            byte[] bArr = AbstractC11571b.f44690a;
            AbstractC6405j.m14278f(timeUnit, "timeUnit");
            try {
                zM20841u = AbstractC11571b.m20841u(this, 100);
            } catch (IOException unused) {
                zM20841u = false;
            }
            if (!zM20841u) {
                ((C13226k) this.f5156e.f5164d).m22700k();
                m2963a();
            }
        }
        this.f5146b = true;
    }
}
