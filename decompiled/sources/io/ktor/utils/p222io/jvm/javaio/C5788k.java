package io.ktor.utils.p222io.jvm.javaio;

import io.ktor.utils.p222io.InterfaceC5793k0;
import java.io.IOException;
import java.io.OutputStream;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.InterfaceC0905m0;
import p522w9.AbstractC11267qe;

/* JADX INFO: renamed from: io.ktor.utils.io.jvm.javaio.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C5788k extends OutputStream {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5793k0 f26189a;

    /* JADX INFO: renamed from: b */
    public final C5785h f26190b;

    /* JADX INFO: renamed from: c */
    public byte[] f26191c;

    public C5788k(InterfaceC5793k0 channel) {
        AbstractC6405j.m14278f(channel, "channel");
        this.f26189a = channel;
        this.f26190b = new C5785h(this);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            this.f26190b.m13376d(AbstractC5782e.f26170b);
            C5785h c5785h = this.f26190b;
            InterfaceC0905m0 interfaceC0905m0 = c5785h.f26165c;
            if (interfaceC0905m0 != null) {
                interfaceC0905m0.dispose();
            }
            c5785h.f26164b.resumeWith(AbstractC11267qe.m20541a(new CancellationException("Stream closed")));
        } catch (Throwable th2) {
            throw new IOException(th2);
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final synchronized void flush() {
        this.f26190b.m13376d(AbstractC5782e.f26171c);
    }

    @Override // java.io.OutputStream
    public final synchronized void write(int i11) {
        try {
            byte[] bArr = this.f26191c;
            if (bArr == null) {
                bArr = new byte[1];
                this.f26191c = bArr;
            }
            bArr[0] = (byte) i11;
            this.f26190b.m13375c(0, 1, bArr);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // java.io.OutputStream
    public final synchronized void write(byte[] bArr, int i11, int i12) {
        C5785h c5785h = this.f26190b;
        AbstractC6405j.m14275c(bArr);
        c5785h.m13375c(i11, i12, bArr);
    }
}
