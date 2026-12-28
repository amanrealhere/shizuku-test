package cz;

import com.google.protobuf.EnumC1814f0;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import p004a3.AbstractC0073a;
import p200hv.C5477f;
import p227iz.C5906g;
import p227iz.C5909j;
import p227iz.C5918s;
import p227iz.InterfaceC5908i;
import p522w9.AbstractC11346v1;
import p535wy.AbstractC11571b;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: cz.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C3614w implements Closeable {

    /* JADX INFO: renamed from: d */
    public static final Logger f19542d;

    /* JADX INFO: renamed from: a */
    public final InterfaceC5908i f19543a;

    /* JADX INFO: renamed from: b */
    public final C3613v f19544b;

    /* JADX INFO: renamed from: c */
    public final C3593e f19545c;

    static {
        Logger logger = Logger.getLogger(AbstractC3599h.class.getName());
        AbstractC6405j.m14277e(logger, "getLogger(Http2::class.java.name)");
        f19542d = logger;
    }

    public C3614w(C5918s source) {
        AbstractC6405j.m14278f(source, "source");
        this.f19543a = source;
        C3613v c3613v = new C3613v(source);
        this.f19544b = c3613v;
        this.f19545c = new C3593e(c3613v);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m10852a(boolean z9, C3604m c3604m) throws IOException {
        EnumC3589c enumC3589c;
        int i11;
        EnumC3589c enumC3589c2;
        Object[] array;
        int i12 = 0;
        try {
            this.f19543a.mo13521Y(9L);
            int iM20840t = AbstractC11571b.m20840t(this.f19543a);
            if (iM20840t > 16384) {
                throw new IOException(AbstractC8471a.m17545f(iM20840t, "FRAME_SIZE_ERROR: "));
            }
            int i13 = this.f19543a.readByte() & 255;
            byte b9 = this.f19543a.readByte();
            int i14 = b9 & 255;
            int i15 = this.f19543a.readInt();
            int i16 = Integer.MAX_VALUE & i15;
            Logger logger = f19542d;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(AbstractC3599h.m10838a(i16, iM20840t, i13, i14, true));
            }
            if (z9 && i13 != 4) {
                StringBuilder sb2 = new StringBuilder("Expected a SETTINGS frame but was ");
                String[] strArr = AbstractC3599h.f19474b;
                sb2.append(i13 < strArr.length ? strArr[i13] : AbstractC11571b.m20829i("0x%02x", Integer.valueOf(i13)));
                throw new IOException(sb2.toString());
            }
            int i17 = 2;
            switch (i13) {
                case 0:
                    m10853d(c3604m, iM20840t, i14, i16);
                    return true;
                case 1:
                    m10855h(c3604m, iM20840t, i14, i16);
                    return true;
                case 2:
                    if (iM20840t != 5) {
                        throw new IOException(AbstractC8471a.m17546g(iM20840t, "TYPE_PRIORITY length: ", " != 5"));
                    }
                    if (i16 == 0) {
                        throw new IOException("TYPE_PRIORITY streamId == 0");
                    }
                    InterfaceC5908i interfaceC5908i = this.f19543a;
                    interfaceC5908i.readInt();
                    interfaceC5908i.readByte();
                    return true;
                case 3:
                    if (iM20840t != 4) {
                        throw new IOException(AbstractC8471a.m17546g(iM20840t, "TYPE_RST_STREAM length: ", " != 4"));
                    }
                    if (i16 == 0) {
                        throw new IOException("TYPE_RST_STREAM streamId == 0");
                    }
                    int i18 = this.f19543a.readInt();
                    EnumC3589c.Companion.getClass();
                    EnumC3589c[] enumC3589cArrValues = EnumC3589c.values();
                    int length = enumC3589cArrValues.length;
                    while (true) {
                        if (i12 < length) {
                            EnumC3589c enumC3589c3 = enumC3589cArrValues[i12];
                            if (enumC3589c3.m10821a() == i18) {
                                enumC3589c = enumC3589c3;
                            } else {
                                i12++;
                            }
                        } else {
                            enumC3589c = null;
                        }
                    }
                    if (enumC3589c == null) {
                        throw new IOException(AbstractC8471a.m17545f(i18, "TYPE_RST_STREAM unexpected error code: "));
                    }
                    C3610s c3610s = (C3610s) c3604m.f19486c;
                    if (i16 == 0 || (i15 & 1) != 0) {
                        C3586a0 c3586a0M10845h = c3610s.m10845h(i16);
                        if (c3586a0M10845h != null) {
                            c3586a0M10845h.m10812j(enumC3589c);
                        }
                        return true;
                    }
                    c3610s.f19504L.m22386c(new C3607p(c3610s.f19513c + '[' + i16 + "] onReset", c3610s, i16, enumC3589c), 0L);
                    return true;
                case 4:
                    InterfaceC5908i interfaceC5908i2 = this.f19543a;
                    if (i16 != 0) {
                        throw new IOException("TYPE_SETTINGS streamId != 0");
                    }
                    if ((b9 & 1) != 0) {
                        if (iM20840t != 0) {
                            throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
                        }
                        return true;
                    }
                    if (iM20840t % 6 != 0) {
                        throw new IOException(AbstractC8471a.m17545f(iM20840t, "TYPE_SETTINGS length % 6 != 0: "));
                    }
                    C3596f0 c3596f0 = new C3596f0();
                    C5477f c5477fM20599f = AbstractC11346v1.m20599f(AbstractC11346v1.m20600g(0, iM20840t), 6);
                    int i19 = c5477fM20599f.f25222a;
                    int i21 = c5477fM20599f.f25223b;
                    int i22 = c5477fM20599f.f25224c;
                    if ((i22 > 0 && i19 <= i21) || (i22 < 0 && i21 <= i19)) {
                        while (true) {
                            short s5 = interfaceC5908i2.readShort();
                            byte[] bArr = AbstractC11571b.f44690a;
                            int i23 = s5 & 65535;
                            i11 = interfaceC5908i2.readInt();
                            if (i23 != 2) {
                                if (i23 == 3) {
                                    i23 = 4;
                                } else if (i23 == 4) {
                                    if (i11 < 0) {
                                        throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                                    }
                                    i23 = 7;
                                } else if (i23 == 5 && (i11 < 16384 || i11 > 16777215)) {
                                }
                            } else if (i11 != 0 && i11 != 1) {
                                throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                            }
                            c3596f0.m10836c(i23, i11);
                            if (i19 != i21) {
                                i19 += i22;
                            }
                        }
                        throw new IOException(AbstractC8471a.m17545f(i11, "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: "));
                    }
                    C3610s c3610s2 = (C3610s) c3604m.f19486c;
                    c3610s2.f19503H.m22386c(new C3602k(i17, c3604m, c3596f0, AbstractC0073a.m167s(new StringBuilder(), c3610s2.f19513c, " applyAndAckSettings")), 0L);
                    return true;
                case 5:
                    m10856j(c3604m, iM20840t, i14, i16);
                    return true;
                case 6:
                    if (iM20840t != 8) {
                        throw new IOException(AbstractC8471a.m17545f(iM20840t, "TYPE_PING length != 8: "));
                    }
                    if (i16 != 0) {
                        throw new IOException("TYPE_PING streamId != 0");
                    }
                    int i24 = this.f19543a.readInt();
                    int i25 = this.f19543a.readInt();
                    if (((b9 & 1) != 0 ? 1 : 0) == 0) {
                        ((C3610s) c3604m.f19486c).f19503H.m22386c(new C3603l(AbstractC0073a.m167s(new StringBuilder(), ((C3610s) c3604m.f19486c).f19513c, " ping"), (C3610s) c3604m.f19486c, i24, i25), 0L);
                        return true;
                    }
                    C3610s c3610s3 = (C3610s) c3604m.f19486c;
                    synchronized (c3610s3) {
                        try {
                            if (i24 == 1) {
                                c3610s3.f19508X++;
                            } else if (i24 == 2) {
                                c3610s3.f19510Z++;
                            } else if (i24 == 3) {
                                c3610s3.notifyAll();
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    return true;
                case 7:
                    if (iM20840t < 8) {
                        throw new IOException(AbstractC8471a.m17545f(iM20840t, "TYPE_GOAWAY length < 8: "));
                    }
                    if (i16 != 0) {
                        throw new IOException("TYPE_GOAWAY streamId != 0");
                    }
                    int i26 = this.f19543a.readInt();
                    int i27 = this.f19543a.readInt();
                    int i28 = iM20840t - 8;
                    EnumC3589c.Companion.getClass();
                    EnumC3589c[] enumC3589cArrValues2 = EnumC3589c.values();
                    int length2 = enumC3589cArrValues2.length;
                    int i29 = 0;
                    while (true) {
                        if (i29 < length2) {
                            EnumC3589c enumC3589c4 = enumC3589cArrValues2[i29];
                            if (enumC3589c4.m10821a() == i27) {
                                enumC3589c2 = enumC3589c4;
                            } else {
                                i29++;
                            }
                        } else {
                            enumC3589c2 = null;
                        }
                    }
                    if (enumC3589c2 == null) {
                        throw new IOException(AbstractC8471a.m17545f(i27, "TYPE_GOAWAY unexpected error code: "));
                    }
                    C5909j debugData = C5909j.f26513d;
                    if (i28 > 0) {
                        debugData = this.f19543a.mo13534i(i28);
                    }
                    AbstractC6405j.m14278f(debugData, "debugData");
                    debugData.mo13546c();
                    C3610s c3610s4 = (C3610s) c3604m.f19486c;
                    synchronized (c3610s4) {
                        array = c3610s4.f19512b.values().toArray(new C3586a0[0]);
                        c3610s4.f19516f = true;
                    }
                    C3586a0[] c3586a0Arr = (C3586a0[]) array;
                    int length3 = c3586a0Arr.length;
                    while (i12 < length3) {
                        C3586a0 c3586a0 = c3586a0Arr[i12];
                        if (c3586a0.f19417a > i26 && c3586a0.m10809g()) {
                            c3586a0.m10812j(EnumC3589c.REFUSED_STREAM);
                            ((C3610s) c3604m.f19486c).m10845h(c3586a0.f19417a);
                        }
                        i12++;
                    }
                    return true;
                case 8:
                    if (iM20840t != 4) {
                        throw new IOException(AbstractC8471a.m17545f(iM20840t, "TYPE_WINDOW_UPDATE length !=4: "));
                    }
                    long j11 = 2147483647L & ((long) this.f19543a.readInt());
                    if (j11 == 0) {
                        throw new IOException("windowSizeIncrement was 0");
                    }
                    if (i16 == 0) {
                        C3610s c3610s5 = (C3610s) c3604m.f19486c;
                        synchronized (c3610s5) {
                            c3610s5.f19522m2 += j11;
                            c3610s5.notifyAll();
                        }
                        return true;
                    }
                    C3586a0 c3586a0M10844e = ((C3610s) c3604m.f19486c).m10844e(i16);
                    if (c3586a0M10844e != null) {
                        synchronized (c3586a0M10844e) {
                            c3586a0M10844e.f19422f += j11;
                            if (j11 > 0) {
                                c3586a0M10844e.notifyAll();
                            }
                            break;
                        }
                        return true;
                    }
                    return true;
                default:
                    this.f19543a.skip(iM20840t);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f19543a.close();
    }

    /* JADX INFO: renamed from: d */
    public final void m10853d(C3604m c3604m, int i11, int i12, int i13) throws IOException {
        int i14;
        boolean z9;
        boolean z11;
        long j11;
        boolean z12;
        if (i13 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
        }
        boolean z13 = (i12 & 1) != 0;
        if ((i12 & 32) != 0) {
            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
        }
        if ((i12 & 8) != 0) {
            byte b9 = this.f19543a.readByte();
            byte[] bArr = AbstractC11571b.f44690a;
            i14 = b9 & 255;
        } else {
            i14 = 0;
        }
        int iM10851a = AbstractC3612u.m10851a(i11, i12, i14);
        InterfaceC5908i source = this.f19543a;
        AbstractC6405j.m14278f(source, "source");
        C3610s c3610s = (C3610s) c3604m.f19486c;
        long j12 = 0;
        if (i13 == 0 || (i13 & 1) != 0) {
            C3586a0 c3586a0M10844e = c3610s.m10844e(i13);
            if (c3586a0M10844e == null) {
                ((C3610s) c3604m.f19486c).m10849s(i13, EnumC3589c.PROTOCOL_ERROR);
                long j13 = iM10851a;
                ((C3610s) c3604m.f19486c).m10847l(j13);
                source.skip(j13);
            } else {
                byte[] bArr2 = AbstractC11571b.f44690a;
                C3616y c3616y = c3586a0M10844e.f19425i;
                long j14 = iM10851a;
                c3616y.getClass();
                long j15 = j14;
                while (true) {
                    if (j15 <= j12) {
                        z9 = z13;
                        C3586a0 c3586a0 = c3616y.f19555f;
                        byte[] bArr3 = AbstractC11571b.f44690a;
                        c3586a0.f19418b.m10847l(j14);
                        break;
                    }
                    synchronized (c3616y.f19555f) {
                        z11 = c3616y.f19551b;
                        j11 = j12;
                        z9 = z13;
                        z12 = c3616y.f19553d.f26512b + j15 > c3616y.f19550a;
                    }
                    if (z12) {
                        source.skip(j15);
                        c3616y.f19555f.m10807e(EnumC3589c.FLOW_CONTROL_ERROR);
                        break;
                    }
                    if (z11) {
                        source.skip(j15);
                        break;
                    }
                    long jMo2962O = source.mo2962O(c3616y.f19552c, j15);
                    if (jMo2962O == -1) {
                        throw new EOFException();
                    }
                    j15 -= jMo2962O;
                    C3586a0 c3586a1 = c3616y.f19555f;
                    synchronized (c3586a1) {
                        try {
                            if (c3616y.f19554e) {
                                c3616y.f19552c.m13523a();
                            } else {
                                C5906g c5906g = c3616y.f19553d;
                                boolean z14 = c5906g.f26512b == j11;
                                c5906g.m13520X(c3616y.f19552c);
                                if (z14) {
                                    c3586a1.notifyAll();
                                }
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    j12 = j11;
                    z13 = z9;
                }
                if (z9) {
                    c3586a0M10844e.m10811i(AbstractC11571b.f44691b, true);
                }
            }
        } else {
            C5906g c5906g2 = new C5906g();
            long j16 = iM10851a;
            source.mo13521Y(j16);
            source.mo2962O(c5906g2, j16);
            c3610s.f19504L.m22386c(new C3605n(c3610s.f19513c + '[' + i13 + "] onData", c3610s, i13, c5906g2, iM10851a, z13), 0L);
        }
        this.f19543a.skip(i14);
    }

    /* JADX INFO: renamed from: e */
    public final List m10854e(int i11, int i12, int i13, int i14) throws IOException {
        C3613v c3613v = this.f19544b;
        c3613v.f19540e = i11;
        c3613v.f19537b = i11;
        c3613v.f19541f = i12;
        c3613v.f19538c = i13;
        c3613v.f19539d = i14;
        C3593e c3593e = this.f19545c;
        C5918s c5918s = c3593e.f19454c;
        ArrayList arrayList = c3593e.f19453b;
        while (!c5918s.mo13540n()) {
            byte b9 = c5918s.readByte();
            byte[] bArr = AbstractC11571b.f44690a;
            int i15 = b9 & 255;
            if (i15 == 128) {
                throw new IOException("index == 0");
            }
            if ((b9 & 128) == 128) {
                int iM10828e = c3593e.m10828e(i15, 127);
                int i16 = iM10828e - 1;
                if (i16 >= 0) {
                    C3591d[] c3591dArr = AbstractC3597g.f19470a;
                    if (i16 <= c3591dArr.length - 1) {
                        arrayList.add(c3591dArr[i16]);
                    }
                }
                int length = c3593e.f19456e + 1 + (i16 - AbstractC3597g.f19470a.length);
                if (length >= 0) {
                    C3591d[] c3591dArr2 = c3593e.f19455d;
                    if (length < c3591dArr2.length) {
                        C3591d c3591d = c3591dArr2[length];
                        AbstractC6405j.m14275c(c3591d);
                        arrayList.add(c3591d);
                    }
                }
                throw new IOException(AbstractC8471a.m17545f(iM10828e, "Header index too large "));
            }
            if (i15 == 64) {
                C3591d[] c3591dArr3 = AbstractC3597g.f19470a;
                C5909j c5909jM10827d = c3593e.m10827d();
                AbstractC3597g.m10837a(c5909jM10827d);
                c3593e.m10826c(new C3591d(c5909jM10827d, c3593e.m10827d()));
            } else if ((b9 & 64) == 64) {
                c3593e.m10826c(new C3591d(c3593e.m10825b(c3593e.m10828e(i15, 63) - 1), c3593e.m10827d()));
            } else if ((b9 & 32) == 32) {
                int iM10828e2 = c3593e.m10828e(i15, 31);
                c3593e.f19452a = iM10828e2;
                if (iM10828e2 < 0 || iM10828e2 > 4096) {
                    throw new IOException("Invalid dynamic table size update " + c3593e.f19452a);
                }
                int i17 = c3593e.f19458g;
                if (iM10828e2 < i17) {
                    if (iM10828e2 == 0) {
                        C3591d[] c3591dArr4 = c3593e.f19455d;
                        AbstractC7329l.m15700q(0, c3591dArr4.length, null, c3591dArr4);
                        c3593e.f19456e = c3593e.f19455d.length - 1;
                        c3593e.f19457f = 0;
                        c3593e.f19458g = 0;
                    } else {
                        c3593e.m10824a(i17 - iM10828e2);
                    }
                }
            } else if (i15 == 16 || i15 == 0) {
                C3591d[] c3591dArr5 = AbstractC3597g.f19470a;
                C5909j c5909jM10827d2 = c3593e.m10827d();
                AbstractC3597g.m10837a(c5909jM10827d2);
                arrayList.add(new C3591d(c5909jM10827d2, c3593e.m10827d()));
            } else {
                arrayList.add(new C3591d(c3593e.m10825b(c3593e.m10828e(i15, 15) - 1), c3593e.m10827d()));
            }
        }
        List listM15762v0 = AbstractC7332o.m15762v0(arrayList);
        arrayList.clear();
        return listM15762v0;
    }

    /* JADX INFO: renamed from: h */
    public final void m10855h(C3604m c3604m, int i11, int i12, int i13) throws IOException {
        if (i13 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
        }
        int i14 = 0;
        int i15 = 1;
        boolean z9 = (i12 & 1) != 0;
        if ((i12 & 8) != 0) {
            byte b9 = this.f19543a.readByte();
            byte[] bArr = AbstractC11571b.f44690a;
            i14 = b9 & 255;
        }
        if ((i12 & 32) != 0) {
            InterfaceC5908i interfaceC5908i = this.f19543a;
            interfaceC5908i.readInt();
            interfaceC5908i.readByte();
            byte[] bArr2 = AbstractC11571b.f44690a;
            i11 -= 5;
        }
        List listM10854e = m10854e(AbstractC3612u.m10851a(i11, i12, i14), i14, i12, i13);
        C3610s c3610s = (C3610s) c3604m.f19486c;
        if (i13 != 0 && (i13 & 1) == 0) {
            c3610s.f19504L.m22386c(new C3606o(c3610s.f19513c + '[' + i13 + "] onHeaders", c3610s, i13, listM10854e, z9), 0L);
            return;
        }
        synchronized (c3610s) {
            C3586a0 c3586a0M10844e = c3610s.m10844e(i13);
            if (c3586a0M10844e != null) {
                c3586a0M10844e.m10811i(AbstractC11571b.m20842v(listM10854e), z9);
                return;
            }
            if (c3610s.f19516f) {
                return;
            }
            if (i13 <= c3610s.f19514d) {
                return;
            }
            if (i13 % 2 == c3610s.f19515e % 2) {
                return;
            }
            C3586a0 c3586a0 = new C3586a0(i13, c3610s, false, z9, AbstractC11571b.m20842v(listM10854e));
            c3610s.f19514d = i13;
            c3610s.f19512b.put(Integer.valueOf(i13), c3586a0);
            c3610s.f19527s.m22393e().m22386c(new C3602k(i15, c3610s, c3586a0, c3610s.f19513c + '[' + i13 + "] onStream"), 0L);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m10856j(C3604m c3604m, int i11, int i12, int i13) throws IOException {
        int i14;
        if (i13 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
        }
        if ((i12 & 8) != 0) {
            byte b9 = this.f19543a.readByte();
            byte[] bArr = AbstractC11571b.f44690a;
            i14 = b9 & 255;
        } else {
            i14 = 0;
        }
        int i15 = this.f19543a.readInt() & EnumC1814f0.EDITION_MAX_VALUE;
        List listM10854e = m10854e(AbstractC3612u.m10851a(i11 - 4, i12, i14), i14, i12, i13);
        C3610s c3610s = (C3610s) c3604m.f19486c;
        synchronized (c3610s) {
            if (c3610s.f19526q2.contains(Integer.valueOf(i15))) {
                c3610s.m10849s(i15, EnumC3589c.PROTOCOL_ERROR);
                return;
            }
            c3610s.f19526q2.add(Integer.valueOf(i15));
            c3610s.f19504L.m22386c(new C3606o(c3610s.f19513c + '[' + i15 + "] onRequest", c3610s, i15, listM10854e, 1), 0L);
        }
    }
}
