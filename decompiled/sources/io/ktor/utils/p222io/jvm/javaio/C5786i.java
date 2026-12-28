package io.ktor.utils.p222io.jvm.javaio;

import io.ktor.utils.p222io.C5743c0;
import io.ktor.utils.p222io.InterfaceC5753h0;
import java.io.InputStream;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.Job;
import p021ay.C0873b1;
import p021ay.InterfaceC0905m0;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11337ua;

/* JADX INFO: renamed from: io.ktor.utils.io.jvm.javaio.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C5786i extends InputStream {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5753h0 f26181a;

    /* JADX INFO: renamed from: b */
    public final C0873b1 f26182b;

    /* JADX INFO: renamed from: c */
    public final C5785h f26183c;

    /* JADX INFO: renamed from: d */
    public byte[] f26184d;

    public C5786i(Job job, InterfaceC5753h0 channel) {
        AbstractC6405j.m14278f(channel, "channel");
        this.f26181a = channel;
        this.f26182b = new C0873b1(job);
        this.f26183c = new C5785h(job, this);
    }

    @Override // java.io.InputStream
    public final int available() {
        return ((C5743c0) this.f26181a).m13336t();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            super.close();
            AbstractC11337ua.m20579a(this.f26181a);
            if (!this.f26182b.mo2411T()) {
                this.f26182b.mo2419e(null);
            }
            C5785h c5785h = this.f26183c;
            InterfaceC0905m0 interfaceC0905m0 = c5785h.f26165c;
            if (interfaceC0905m0 != null) {
                interfaceC0905m0.dispose();
            }
            c5785h.f26164b.resumeWith(AbstractC11267qe.m20541a(new CancellationException("Stream closed")));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // java.io.InputStream
    public final synchronized int read() {
        try {
            byte[] bArr = this.f26184d;
            if (bArr == null) {
                bArr = new byte[1];
                this.f26184d = bArr;
            }
            int iM13375c = this.f26183c.m13375c(0, 1, bArr);
            if (iM13375c == -1) {
                return -1;
            }
            if (iM13375c == 1) {
                return bArr[0] & 255;
            }
            throw new IllegalStateException(("Expected a single byte or EOF. Got " + iM13375c + " bytes.").toString());
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // java.io.InputStream
    public final synchronized int read(byte[] bArr, int i11, int i12) {
        C5785h c5785h;
        c5785h = this.f26183c;
        AbstractC6405j.m14275c(bArr);
        return c5785h.m13375c(i11, i12, bArr);
    }
}
