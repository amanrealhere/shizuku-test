package sr;

import java.io.Closeable;
import java.io.IOException;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;
import p042c2.C1474v;
import tr.C9884i;
import tr.C9885j;
import tr.EnumC9876a;

/* JADX INFO: renamed from: sr.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C9484b implements Closeable {

    /* JADX INFO: renamed from: a */
    public final C9884i f38941a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9485c f38942b;

    public C9484b(C9485c c9485c, C9884i c9884i) {
        this.f38942b = c9485c;
        this.f38941a = c9884i;
    }

    /* JADX INFO: renamed from: a */
    public final void m18622a(C1474v c1474v) {
        this.f38942b.f38947X++;
        C9884i c9884i = this.f38941a;
        synchronized (c9884i) {
            if (c9884i.f40543e) {
                throw new IOException("closed");
            }
            int i11 = c9884i.f40542d;
            if ((c1474v.f5948b & 32) != 0) {
                i11 = c1474v.f5947a[5];
            }
            c9884i.f40542d = i11;
            c9884i.m19121a(0, 0, (byte) 4, (byte) 1);
            c9884i.f40539a.flush();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f38941a.close();
    }

    /* JADX INFO: renamed from: d */
    public final void m18623d() {
        C9884i c9884i = this.f38941a;
        synchronized (c9884i) {
            try {
                if (c9884i.f40543e) {
                    throw new IOException("closed");
                }
                Logger logger = C9885j.f40544a;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(">> CONNECTION " + C9885j.f40545b.mo13547d());
                }
                c9884i.f40539a.write(C9885j.f40545b.mo13553k());
                c9884i.f40539a.flush();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m18624e(EnumC9876a enumC9876a, byte[] bArr) {
        C9884i c9884i = this.f38941a;
        synchronized (c9884i) {
            try {
                if (c9884i.f40543e) {
                    throw new IOException("closed");
                }
                if (enumC9876a.httpCode == -1) {
                    Locale locale = Locale.US;
                    throw new IllegalArgumentException("errorCode.httpCode == -1");
                }
                c9884i.m19121a(0, bArr.length + 8, (byte) 7, (byte) 0);
                c9884i.f40539a.writeInt(0);
                c9884i.f40539a.writeInt(enumC9876a.httpCode);
                if (bArr.length > 0) {
                    c9884i.f40539a.write(bArr);
                }
                c9884i.f40539a.flush();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void flush() {
        C9884i c9884i = this.f38941a;
        synchronized (c9884i) {
            if (c9884i.f40543e) {
                throw new IOException("closed");
            }
            c9884i.f40539a.flush();
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m18625h(int i11, int i12, boolean z9) {
        if (z9) {
            this.f38942b.f38947X++;
        }
        C9884i c9884i = this.f38941a;
        synchronized (c9884i) {
            if (c9884i.f40543e) {
                throw new IOException("closed");
            }
            c9884i.m19121a(0, 8, (byte) 6, z9 ? (byte) 1 : (byte) 0);
            c9884i.f40539a.writeInt(i11);
            c9884i.f40539a.writeInt(i12);
            c9884i.f40539a.flush();
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m18626j(int i11, EnumC9876a enumC9876a) {
        this.f38942b.f38947X++;
        C9884i c9884i = this.f38941a;
        synchronized (c9884i) {
            if (c9884i.f40543e) {
                throw new IOException("closed");
            }
            if (enumC9876a.httpCode == -1) {
                throw new IllegalArgumentException();
            }
            c9884i.m19121a(i11, 4, (byte) 3, (byte) 0);
            c9884i.f40539a.writeInt(enumC9876a.httpCode);
            c9884i.f40539a.flush();
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m18627l(C1474v c1474v) {
        int i11;
        C9884i c9884i = this.f38941a;
        synchronized (c9884i) {
            try {
                if (c9884i.f40543e) {
                    throw new IOException("closed");
                }
                int i12 = 0;
                c9884i.m19121a(0, Integer.bitCount(c1474v.f5948b) * 6, (byte) 4, (byte) 0);
                while (i12 < 10) {
                    if (c1474v.m3305a(i12)) {
                        if (i12 == 4) {
                            i11 = 3;
                        } else {
                            i11 = i12 == 7 ? 4 : i12;
                        }
                        c9884i.f40539a.writeShort(i11);
                        c9884i.f40539a.writeInt(c1474v.f5947a[i12]);
                    }
                    i12++;
                }
                c9884i.f40539a.flush();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m18628r(int i11, long j11) {
        C9884i c9884i = this.f38941a;
        synchronized (c9884i) {
            if (c9884i.f40543e) {
                throw new IOException("closed");
            }
            if (j11 == 0 || j11 > 2147483647L) {
                Locale locale = Locale.US;
                throw new IllegalArgumentException("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j11);
            }
            c9884i.m19121a(i11, 4, (byte) 8, (byte) 0);
            c9884i.f40539a.writeInt((int) j11);
            c9884i.f40539a.flush();
        }
    }
}
