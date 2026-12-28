package p227iz;

import com.samsung.android.ocr.AbstractC2834b;
import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import kotlin.jvm.internal.AbstractC6405j;
import p566xx.AbstractC12165o;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: iz.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C5912m implements InterfaceC5924y {

    /* JADX INFO: renamed from: a */
    public byte f26519a;

    /* JADX INFO: renamed from: b */
    public final C5918s f26520b;

    /* JADX INFO: renamed from: c */
    public final Inflater f26521c;

    /* JADX INFO: renamed from: d */
    public final C5913n f26522d;

    /* JADX INFO: renamed from: e */
    public final CRC32 f26523e;

    public C5912m(InterfaceC5924y source) {
        AbstractC6405j.m14278f(source, "source");
        C5918s c5918s = new C5918s(source);
        this.f26520b = c5918s;
        Inflater inflater = new Inflater(true);
        this.f26521c = inflater;
        this.f26522d = new C5913n(c5918s, inflater);
        this.f26523e = new CRC32();
    }

    /* JADX INFO: renamed from: a */
    public static void m13556a(int i11, int i12, String str) throws IOException {
        if (i12 == i11) {
            return;
        }
        StringBuilder sbM8500q = AbstractC2834b.m8500q(str, ": actual 0x");
        sbM8500q.append(AbstractC12165o.m21653H(AbstractC5901b.m13500j(i12), 8, '0'));
        sbM8500q.append(" != expected 0x");
        sbM8500q.append(AbstractC12165o.m21653H(AbstractC5901b.m13500j(i11), 8, '0'));
        throw new IOException(sbM8500q.toString());
    }

    @Override // p227iz.InterfaceC5924y
    /* JADX INFO: renamed from: O */
    public final long mo2962O(C5906g sink, long j11) throws IOException {
        long j12;
        C5912m c5912m = this;
        AbstractC6405j.m14278f(sink, "sink");
        if (j11 < 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17547h(j11, "byteCount < 0: ").toString());
        }
        if (j11 == 0) {
            return 0L;
        }
        byte b9 = c5912m.f26519a;
        CRC32 crc32 = c5912m.f26523e;
        C5918s c5918s = c5912m.f26520b;
        if (b9 == 0) {
            c5918s.mo13521Y(10L);
            C5906g c5906g = c5918s.f26541b;
            byte bM13507F = c5906g.m13507F(3L);
            boolean z9 = ((bM13507F >> 1) & 1) == 1;
            if (z9) {
                c5912m.m13557d(c5906g, 0L, 10L);
            }
            m13556a(8075, c5918s.readShort(), "ID1ID2");
            c5918s.skip(8L);
            if (((bM13507F >> 2) & 1) == 1) {
                c5918s.mo13521Y(2L);
                if (z9) {
                    m13557d(c5906g, 0L, 2L);
                }
                short s5 = c5906g.readShort();
                long j13 = ((short) (((s5 & 255) << 8) | ((s5 & 65280) >>> 8))) & 65535;
                c5918s.mo13521Y(j13);
                if (z9) {
                    m13557d(c5906g, 0L, j13);
                }
                c5918s.skip(j13);
            }
            if (((bM13507F >> 3) & 1) == 1) {
                long jM13560a = c5918s.m13560a((byte) 0, 0L, Long.MAX_VALUE);
                if (jM13560a == -1) {
                    throw new EOFException();
                }
                if (z9) {
                    j12 = 2;
                    m13557d(c5906g, 0L, jM13560a + 1);
                } else {
                    j12 = 2;
                }
                c5918s.skip(jM13560a + 1);
            } else {
                j12 = 2;
            }
            if (((bM13507F >> 4) & 1) == 1) {
                j12 = j12;
                long jM13560a2 = c5918s.m13560a((byte) 0, 0L, Long.MAX_VALUE);
                if (jM13560a2 == -1) {
                    throw new EOFException();
                }
                if (z9) {
                    c5912m = this;
                    c5912m.m13557d(c5906g, 0L, jM13560a2 + 1);
                } else {
                    c5912m = this;
                }
                c5918s.skip(jM13560a2 + 1);
            } else {
                c5912m = this;
            }
            if (z9) {
                c5918s.mo13521Y(j12);
                short s6 = c5906g.readShort();
                m13556a((short) (((s6 & 255) << 8) | ((s6 & 65280) >>> 8)), (short) crc32.getValue(), "FHCRC");
                crc32.reset();
            }
            c5912m.f26519a = (byte) 1;
        }
        if (c5912m.f26519a == 1) {
            long j14 = sink.f26512b;
            long jMo2962O = c5912m.f26522d.mo2962O(sink, j11);
            if (jMo2962O != -1) {
                c5912m.m13557d(sink, j14, jMo2962O);
                return jMo2962O;
            }
            c5912m.f26519a = (byte) 2;
        }
        if (c5912m.f26519a == 2) {
            m13556a(c5918s.m13562e(), (int) crc32.getValue(), "CRC");
            m13556a(c5918s.m13562e(), (int) c5912m.f26521c.getBytesWritten(), "ISIZE");
            c5912m.f26519a = (byte) 3;
            if (!c5918s.mo13540n()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    @Override // p227iz.InterfaceC5924y
    /* JADX INFO: renamed from: c */
    public final C5900a0 mo2964c() {
        return this.f26520b.f26540a.mo2964c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f26522d.close();
    }

    /* JADX INFO: renamed from: d */
    public final void m13557d(C5906g c5906g, long j11, long j12) {
        C5919t c5919t = c5906g.f26511a;
        AbstractC6405j.m14275c(c5919t);
        while (true) {
            int i11 = c5919t.f26545c;
            int i12 = c5919t.f26544b;
            if (j11 < i11 - i12) {
                break;
            }
            j11 -= (long) (i11 - i12);
            c5919t = c5919t.f26548f;
            AbstractC6405j.m14275c(c5919t);
        }
        while (j12 > 0) {
            int i13 = (int) (((long) c5919t.f26544b) + j11);
            int iMin = (int) Math.min(c5919t.f26545c - i13, j12);
            this.f26523e.update(c5919t.f26543a, i13, iMin);
            j12 -= (long) iMin;
            c5919t = c5919t.f26548f;
            AbstractC6405j.m14275c(c5919t);
            j11 = 0;
        }
    }
}
