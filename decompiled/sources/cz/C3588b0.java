package cz;

import com.google.protobuf.EnumC1814f0;
import com.samsung.android.sdk.cover.ScoverState;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p004a3.AbstractC0073a;
import p227iz.C5906g;
import p227iz.C5917r;
import p227iz.InterfaceC5907h;
import p535wy.AbstractC11571b;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: cz.b0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3588b0 implements Closeable {

    /* JADX INFO: renamed from: f */
    public static final Logger f19431f = Logger.getLogger(AbstractC3599h.class.getName());

    /* JADX INFO: renamed from: a */
    public final InterfaceC5907h f19432a;

    /* JADX INFO: renamed from: b */
    public final C5906g f19433b;

    /* JADX INFO: renamed from: c */
    public int f19434c;

    /* JADX INFO: renamed from: d */
    public boolean f19435d;

    /* JADX INFO: renamed from: e */
    public final C3595f f19436e;

    public C3588b0(C5917r sink) {
        AbstractC6405j.m14278f(sink, "sink");
        this.f19432a = sink;
        C5906g c5906g = new C5906g();
        this.f19433b = c5906g;
        this.f19434c = 16384;
        this.f19436e = new C3595f(c5906g);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m10813a(C3596f0 peerSettings) {
        try {
            AbstractC6405j.m14278f(peerSettings, "peerSettings");
            if (this.f19435d) {
                throw new IOException("closed");
            }
            int i11 = this.f19434c;
            int i12 = peerSettings.f19468a;
            if ((i12 & 32) != 0) {
                i11 = peerSettings.f19469b[5];
            }
            this.f19434c = i11;
            if (((i12 & 2) != 0 ? peerSettings.f19469b[1] : -1) != -1) {
                C3595f c3595f = this.f19436e;
                int i13 = (i12 & 2) != 0 ? peerSettings.f19469b[1] : -1;
                c3595f.getClass();
                int iMin = Math.min(i13, 16384);
                int i14 = c3595f.f19463d;
                if (i14 != iMin) {
                    if (iMin < i14) {
                        c3595f.f19461b = Math.min(c3595f.f19461b, iMin);
                    }
                    c3595f.f19462c = true;
                    c3595f.f19463d = iMin;
                    int i15 = c3595f.f19467h;
                    if (iMin < i15) {
                        if (iMin == 0) {
                            C3591d[] c3591dArr = c3595f.f19464e;
                            AbstractC7329l.m15700q(0, c3591dArr.length, null, c3591dArr);
                            c3595f.f19465f = c3595f.f19464e.length - 1;
                            c3595f.f19466g = 0;
                            c3595f.f19467h = 0;
                        } else {
                            c3595f.m10829a(i15 - iMin);
                        }
                    }
                }
            }
            m10815e(0, 0, 4, 1);
            this.f19432a.flush();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.f19435d = true;
        this.f19432a.close();
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m10814d(boolean z9, int i11, C5906g c5906g, int i12) {
        if (this.f19435d) {
            throw new IOException("closed");
        }
        m10815e(i11, i12, 0, z9 ? 1 : 0);
        if (i12 > 0) {
            InterfaceC5907h interfaceC5907h = this.f19432a;
            AbstractC6405j.m14275c(c5906g);
            interfaceC5907h.mo2966g(c5906g, i12);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m10815e(int i11, int i12, int i13, int i14) {
        Level level = Level.FINE;
        Logger logger = f19431f;
        if (logger.isLoggable(level)) {
            logger.fine(AbstractC3599h.m10838a(i11, i12, i13, i14, false));
        }
        if (i12 > this.f19434c) {
            throw new IllegalArgumentException(AbstractC0073a.m156h(this.f19434c, i12, ": ", new StringBuilder("FRAME_SIZE_ERROR length > ")).toString());
        }
        if ((Integer.MIN_VALUE & i11) != 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "reserved bit set: ").toString());
        }
        byte[] bArr = AbstractC11571b.f44690a;
        InterfaceC5907h interfaceC5907h = this.f19432a;
        AbstractC6405j.m14278f(interfaceC5907h, "<this>");
        interfaceC5907h.writeByte((i12 >>> 16) & ScoverState.TYPE_NFC_SMART_COVER);
        interfaceC5907h.writeByte((i12 >>> 8) & ScoverState.TYPE_NFC_SMART_COVER);
        interfaceC5907h.writeByte(i12 & ScoverState.TYPE_NFC_SMART_COVER);
        interfaceC5907h.writeByte(i13 & ScoverState.TYPE_NFC_SMART_COVER);
        interfaceC5907h.writeByte(i14 & ScoverState.TYPE_NFC_SMART_COVER);
        interfaceC5907h.writeInt(i11 & EnumC1814f0.EDITION_MAX_VALUE);
    }

    public final synchronized void flush() {
        if (this.f19435d) {
            throw new IOException("closed");
        }
        this.f19432a.flush();
    }

    /* JADX INFO: renamed from: h */
    public final synchronized void m10816h(int i11, EnumC3589c errorCode, byte[] bArr) {
        AbstractC6405j.m14278f(errorCode, "errorCode");
        if (this.f19435d) {
            throw new IOException("closed");
        }
        if (errorCode.m10821a() == -1) {
            throw new IllegalArgumentException("errorCode.httpCode == -1");
        }
        m10815e(0, bArr.length + 8, 7, 0);
        this.f19432a.writeInt(i11);
        this.f19432a.writeInt(errorCode.m10821a());
        if (bArr.length != 0) {
            this.f19432a.write(bArr);
        }
        this.f19432a.flush();
    }

    /* JADX INFO: renamed from: j */
    public final synchronized void m10817j(boolean z9, int i11, ArrayList arrayList) {
        if (this.f19435d) {
            throw new IOException("closed");
        }
        this.f19436e.m10832d(arrayList);
        long j11 = this.f19433b.f26512b;
        long jMin = Math.min(this.f19434c, j11);
        int i12 = j11 == jMin ? 4 : 0;
        if (z9) {
            i12 |= 1;
        }
        m10815e(i11, (int) jMin, 1, i12);
        this.f19432a.mo2966g(this.f19433b, jMin);
        if (j11 > jMin) {
            long j12 = j11 - jMin;
            while (j12 > 0) {
                long jMin2 = Math.min(this.f19434c, j12);
                j12 -= jMin2;
                m10815e(i11, (int) jMin2, 9, j12 == 0 ? 4 : 0);
                this.f19432a.mo2966g(this.f19433b, jMin2);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final synchronized void m10818l(int i11, int i12, boolean z9) {
        if (this.f19435d) {
            throw new IOException("closed");
        }
        m10815e(0, 8, 6, z9 ? 1 : 0);
        this.f19432a.writeInt(i11);
        this.f19432a.writeInt(i12);
        this.f19432a.flush();
    }

    /* JADX INFO: renamed from: r */
    public final synchronized void m10819r(int i11, EnumC3589c errorCode) {
        AbstractC6405j.m14278f(errorCode, "errorCode");
        if (this.f19435d) {
            throw new IOException("closed");
        }
        if (errorCode.m10821a() == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        m10815e(i11, 4, 3, 0);
        this.f19432a.writeInt(errorCode.m10821a());
        this.f19432a.flush();
    }

    /* JADX INFO: renamed from: s */
    public final synchronized void m10820s(int i11, long j11) {
        if (this.f19435d) {
            throw new IOException("closed");
        }
        if (j11 == 0 || j11 > 2147483647L) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j11).toString());
        }
        m10815e(i11, 4, 8, 0);
        this.f19432a.writeInt((int) j11);
        this.f19432a.flush();
    }
}
