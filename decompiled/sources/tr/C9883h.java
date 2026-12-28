package tr;

import android.content.Context;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import io.grpc.Metadata;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import p004a3.AbstractC0073a;
import p016an.C0275a;
import p021ay.AbstractC0878d0;
import p042c2.C1474v;
import p203hy.C5518c;
import p227iz.C5906g;
import p227iz.C5909j;
import p227iz.C5918s;
import p403qr.C8606a;
import p403qr.C8626f1;
import p403qr.C8668t1;
import p403qr.EnumC8614c;
import p403qr.EnumC8665s1;
import p430rr.C8982b2;
import p430rr.C9065n1;
import p430rr.C9127w1;
import p430rr.EnumC9016g1;
import p430rr.EnumC9131x;
import p430rr.RunnableC9058m1;
import p430rr.RunnableC9114u1;
import p509vt.AbstractC10805b;
import p509vt.C10806c;
import p522w9.AbstractC11267qe;
import p609zb.C13083j;
import p618zq.C13171b;
import q00.AbstractC8471a;
import q00.C8473c;
import sr.C9493k;
import sr.C9494l;
import sr.C9498p;
import sr.C9508z;
import sr.EnumC9499q;
import sr.RunnableC9496n;

/* JADX INFO: renamed from: tr.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C9883h implements Closeable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40535a = 1;

    /* JADX INFO: renamed from: b */
    public final Object f40536b;

    /* JADX INFO: renamed from: c */
    public final Object f40537c;

    /* JADX INFO: renamed from: d */
    public final Object f40538d;

    public C9883h(Context context, C13171b c13171b, C5518c c5518c, List list) {
        this.f40536b = c13171b;
        this.f40537c = c5518c;
        this.f40538d = list;
    }

    /* JADX INFO: renamed from: a */
    public boolean m19114a(RunnableC9496n runnableC9496n) throws IOException {
        boolean z9;
        C9065n1 c9065n1;
        EnumC9876a enumC9876a;
        C9508z c9508z;
        int i11 = 0;
        try {
            ((C5918s) this.f40536b).mo13521Y(9L);
            int iM19123a = C9885j.m19123a((C5918s) this.f40536b);
            if (iM19123a < 0 || iM19123a > 16384) {
                C9885j.m19125c("FRAME_SIZE_ERROR: %s", Integer.valueOf(iM19123a));
                throw null;
            }
            byte b9 = (byte) (((C5918s) this.f40536b).readByte() & 255);
            byte b11 = (byte) (((C5918s) this.f40536b).readByte() & 255);
            int i12 = ((C5918s) this.f40536b).readInt() & EnumC1814f0.EDITION_MAX_VALUE;
            Logger logger = C9885j.f40544a;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(AbstractC9882g.m19113a(true, i12, iM19123a, b9, b11));
            }
            switch (b9) {
                case 0:
                    m19115d(runnableC9496n, iM19123a, b11, i12);
                    return true;
                case 1:
                    m19117h(runnableC9496n, iM19123a, b11, i12);
                    return true;
                case 2:
                    if (iM19123a != 5) {
                        C9885j.m19125c("TYPE_PRIORITY length: %d != 5", Integer.valueOf(iM19123a));
                        throw null;
                    }
                    if (i12 == 0) {
                        C9885j.m19125c("TYPE_PRIORITY streamId == 0", new Object[0]);
                        throw null;
                    }
                    C5918s c5918s = (C5918s) this.f40536b;
                    c5918s.readInt();
                    c5918s.readByte();
                    return true;
                case 3:
                    m19119l(runnableC9496n, iM19123a, i12);
                    return true;
                case 4:
                    m19120r(runnableC9496n, iM19123a, b11, i12);
                    return true;
                case 5:
                    m19118j(runnableC9496n, iM19123a, b11, i12);
                    return true;
                case 6:
                    z9 = true;
                    if (iM19123a != 8) {
                        C9885j.m19125c("TYPE_PING length != 8: %s", Integer.valueOf(iM19123a));
                        throw null;
                    }
                    if (i12 != 0) {
                        C9885j.m19125c("TYPE_PING streamId != 0", new Object[0]);
                        throw null;
                    }
                    int i13 = ((C5918s) this.f40536b).readInt();
                    int i14 = ((C5918s) this.f40536b).readInt();
                    i11 = (b11 & 1) != 0 ? 1 : 0;
                    long j11 = (((long) i13) << 32) | (((long) i14) & SeslTokenColorPrimitives.basic_token_gray_white);
                    runnableC9496n.f39024a.m17582r(EnumC9499q.INBOUND, j11);
                    if (i11 != 0) {
                        synchronized (runnableC9496n.f39027d.f39064m) {
                            try {
                                C9498p c9498p = runnableC9496n.f39027d;
                                c9065n1 = c9498p.f39077z;
                                if (c9065n1 != null) {
                                    long j12 = c9065n1.f37618a;
                                    if (j12 == j11) {
                                        c9498p.f39077z = null;
                                    } else {
                                        Logger logger2 = C9498p.f39030V;
                                        Level level = Level.WARNING;
                                        Locale locale = Locale.US;
                                        logger2.log(level, "Received unexpected ping ack. Expecting " + j12 + ", got " + j11);
                                    }
                                } else {
                                    C9498p.f39030V.warning("Received unexpected ping ack. No ping outstanding");
                                }
                                c9065n1 = null;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                            break;
                        }
                        if (c9065n1 != null) {
                            synchronized (c9065n1) {
                                try {
                                    if (!c9065n1.f37621d) {
                                        c9065n1.f37621d = true;
                                        C13083j c13083j = c9065n1.f37619b;
                                        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                                        long jM22559a = c13083j.m22559a();
                                        c9065n1.f37623f = jM22559a;
                                        LinkedHashMap linkedHashMap = c9065n1.f37620c;
                                        c9065n1.f37620c = null;
                                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                                            try {
                                                ((Executor) entry.getValue()).execute(new RunnableC9058m1((C8982b2) entry.getKey(), jM22559a));
                                            } catch (Throwable th3) {
                                                C9065n1.f37617g.log(Level.SEVERE, "Failed to execute PingCallback", th3);
                                            }
                                        }
                                    }
                                } catch (Throwable th4) {
                                    throw th4;
                                }
                            }
                        }
                        break;
                    } else {
                        synchronized (runnableC9496n.f39027d.f39064m) {
                            runnableC9496n.f39027d.f39062k.m18633h(i13, i14, true);
                            break;
                        }
                    }
                    return z9;
                case 7:
                    C5918s c5918s2 = (C5918s) this.f40536b;
                    if (iM19123a < 8) {
                        C9885j.m19125c("TYPE_GOAWAY length < 8: %s", Integer.valueOf(iM19123a));
                        throw null;
                    }
                    if (i12 != 0) {
                        C9885j.m19125c("TYPE_GOAWAY streamId != 0", new Object[0]);
                        throw null;
                    }
                    int i15 = c5918s2.readInt();
                    int i16 = c5918s2.readInt();
                    int i17 = iM19123a - 8;
                    EnumC9876a[] enumC9876aArrValues = EnumC9876a.values();
                    int length = enumC9876aArrValues.length;
                    while (true) {
                        if (i11 < length) {
                            enumC9876a = enumC9876aArrValues[i11];
                            if (enumC9876a.httpCode != i16) {
                                i11++;
                            }
                        } else {
                            enumC9876a = null;
                        }
                    }
                    if (enumC9876a == null) {
                        C9885j.m19125c("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(i16));
                        throw null;
                    }
                    C5909j c5909jMo13534i = C5909j.f26513d;
                    if (i17 > 0) {
                        c5909jMo13534i = c5918s2.mo13534i(i17);
                    }
                    C9498p c9498p2 = runnableC9496n.f39027d;
                    runnableC9496n.f39024a.m17581q(EnumC9499q.INBOUND, i15, enumC9876a, c5909jMo13534i);
                    if (enumC9876a == EnumC9876a.ENHANCE_YOUR_CALM) {
                        String strM13554l = c5909jMo13534i.m13554l();
                        C9498p.f39030V.log(Level.WARNING, runnableC9496n + ": Received GOAWAY with ENHANCE_YOUR_CALM. Debug data: " + strM13554l);
                        if ("too_many_pings".equals(strM13554l)) {
                            c9498p2.f39045N.run();
                        }
                    }
                    C8668t1 c8668t1M17838b = EnumC9016g1.m18313b(enumC9876a.httpCode).m17838b("Received Goaway");
                    if (c5909jMo13534i.mo13546c() > 0) {
                        c8668t1M17838b = c8668t1M17838b.m17838b(c5909jMo13534i.m13554l());
                    }
                    Map map = C9498p.f39029U;
                    c9498p2.m18656s(i15, null, c8668t1M17838b);
                    return true;
                case 8:
                    if (iM19123a != 4) {
                        C9885j.m19125c("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(iM19123a));
                        throw null;
                    }
                    long j13 = ((long) ((C5918s) this.f40536b).readInt()) & 2147483647L;
                    if (j13 == 0) {
                        C9885j.m19125c("windowSizeIncrement was 0", new Object[0]);
                        throw null;
                    }
                    runnableC9496n.f39024a.m17585w(EnumC9499q.INBOUND, i12, j13);
                    if (j13 == 0) {
                        if (i12 == 0) {
                            C9498p.m18642f(runnableC9496n.f39027d, EnumC9876a.PROTOCOL_ERROR, "Received 0 flow control window increment.");
                            return true;
                        }
                        runnableC9496n.f39027d.m18647i(i12, C8668t1.f36456l.m17841h("Received 0 flow control window increment."), EnumC9131x.PROCESSED, false, EnumC9876a.PROTOCOL_ERROR, null);
                        return true;
                    }
                    z9 = true;
                    synchronized (runnableC9496n.f39027d.f39064m) {
                        try {
                            if (i12 == 0) {
                                runnableC9496n.f39027d.f39063l.m17726A(null, (int) j13);
                                return true;
                            }
                            C9494l c9494l = (C9494l) runnableC9496n.f39027d.f39067p.get(Integer.valueOf(i12));
                            if (c9494l != null) {
                                C8626f1 c8626f1 = runnableC9496n.f39027d.f39063l;
                                C9493k c9493k = c9494l.f39020m;
                                synchronized (c9493k.f39012x) {
                                    c9508z = c9493k.f39008K;
                                    break;
                                }
                                c8626f1.m17726A(c9508z, (int) j13);
                            } else if (!runnableC9496n.f39027d.m18651m(i12)) {
                                i11 = 1;
                            }
                            if (i11 != 0) {
                                C9498p.m18642f(runnableC9496n.f39027d, EnumC9876a.PROTOCOL_ERROR, "Received window_update for unknown stream: " + i12);
                                return true;
                            }
                            return z9;
                        } catch (Throwable th5) {
                            throw th5;
                        }
                    }
                default:
                    ((C5918s) this.f40536b).skip(iM19123a);
                    return true;
            }
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.f40535a) {
            case 0:
                ((C5918s) this.f40536b).close();
                break;
            default:
                AbstractC0878d0.m2368j((C5518c) this.f40537c, null);
                Iterator it = ((List) this.f40538d).iterator();
                while (it.hasNext()) {
                    try {
                        ((Closeable) it.next()).close();
                    } catch (Throwable th2) {
                        AbstractC11267qe.m20541a(th2);
                    }
                }
                break;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m19115d(RunnableC9496n runnableC9496n, int i11, byte b9, int i12) throws IOException {
        C9494l c9494l;
        boolean z9 = (b9 & 1) != 0;
        if ((b9 & 32) != 0) {
            C9885j.m19125c("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
            throw null;
        }
        short s5 = (b9 & 8) != 0 ? (short) (((C5918s) this.f40536b).readByte() & 255) : (short) 0;
        int iM19124b = C9885j.m19124b(i11, b9, s5);
        C5918s c5918s = (C5918s) this.f40536b;
        runnableC9496n.f39024a.m17580p(EnumC9499q.INBOUND, i12, c5918s.f26541b, iM19124b, z9);
        C9498p c9498p = runnableC9496n.f39027d;
        synchronized (c9498p.f39064m) {
            c9494l = (C9494l) c9498p.f39067p.get(Integer.valueOf(i12));
        }
        if (c9494l == null) {
            if (runnableC9496n.f39027d.m18651m(i12)) {
                synchronized (runnableC9496n.f39027d.f39064m) {
                    runnableC9496n.f39027d.f39062k.m18634j(i12, EnumC9876a.STREAM_CLOSED);
                }
                c5918s.skip(iM19124b);
            } else {
                C9498p.m18642f(runnableC9496n.f39027d, EnumC9876a.PROTOCOL_ERROR, "Received data for unknown stream: " + i12);
            }
            ((C5918s) this.f40536b).skip(s5);
        }
        long j11 = iM19124b;
        c5918s.mo13521Y(j11);
        C5906g c5906g = new C5906g();
        c5906g.mo2966g(c5918s.f26541b, j11);
        C10806c c10806c = c9494l.f39020m.f39007J;
        AbstractC10805b.f43109a.getClass();
        synchronized (runnableC9496n.f39027d.f39064m) {
            c9494l.f39020m.m18640o(i11 - iM19124b, c5906g, z9);
        }
        C9498p c9498p2 = runnableC9496n.f39027d;
        int i13 = c9498p2.f39072u + i11;
        c9498p2.f39072u = i13;
        if (i13 >= c9498p2.f39059h * 0.5f) {
            synchronized (c9498p2.f39064m) {
                C9498p c9498p3 = runnableC9496n.f39027d;
                c9498p3.f39062k.m18635l(0, c9498p3.f39072u);
            }
            runnableC9496n.f39027d.f39072u = 0;
        }
        ((C5918s) this.f40536b).skip(s5);
    }

    /* JADX INFO: renamed from: e */
    public ArrayList m19116e(int i11, short s5, byte b9, int i12) throws IOException {
        C9881f c9881f = (C9881f) this.f40537c;
        c9881f.f40530e = i11;
        c9881f.f40527b = i11;
        c9881f.f40531f = s5;
        c9881f.f40528c = b9;
        c9881f.f40529d = i12;
        C9878c c9878c = (C9878c) this.f40538d;
        C5918s c5918s = c9878c.f40511b;
        ArrayList arrayList = c9878c.f40510a;
        while (!c5918s.mo13540n()) {
            byte b11 = c5918s.readByte();
            int i13 = b11 & 255;
            if (i13 == 128) {
                throw new IOException("index == 0");
            }
            if ((b11 & 128) == 128) {
                int iM19108e = c9878c.m19108e(i13, 127);
                int i14 = iM19108e - 1;
                if (i14 >= 0) {
                    C9877b[] c9877bArr = AbstractC9880e.f40524b;
                    if (i14 <= c9877bArr.length - 1) {
                        arrayList.add(c9877bArr[i14]);
                    }
                }
                int length = c9878c.f40515f + 1 + (i14 - AbstractC9880e.f40524b.length);
                if (length >= 0) {
                    C9877b[] c9877bArr2 = c9878c.f40514e;
                    if (length <= c9877bArr2.length - 1) {
                        arrayList.add(c9877bArr2[length]);
                    }
                }
                throw new IOException(AbstractC8471a.m17545f(iM19108e, "Header index too large "));
            }
            if (i13 == 64) {
                C5909j c5909jM19107d = c9878c.m19107d();
                AbstractC9880e.m19112a(c5909jM19107d);
                c9878c.m19106c(new C9877b(c5909jM19107d, c9878c.m19107d()));
            } else if ((b11 & 64) == 64) {
                c9878c.m19106c(new C9877b(c9878c.m19105b(c9878c.m19108e(i13, 63) - 1), c9878c.m19107d()));
            } else if ((b11 & 32) == 32) {
                int iM19108e2 = c9878c.m19108e(i13, 31);
                c9878c.f40513d = iM19108e2;
                if (iM19108e2 < 0 || iM19108e2 > c9878c.f40512c) {
                    throw new IOException("Invalid dynamic table size update " + c9878c.f40513d);
                }
                int i15 = c9878c.f40517h;
                if (iM19108e2 < i15) {
                    if (iM19108e2 == 0) {
                        Arrays.fill(c9878c.f40514e, (Object) null);
                        c9878c.f40515f = c9878c.f40514e.length - 1;
                        c9878c.f40516g = 0;
                        c9878c.f40517h = 0;
                    } else {
                        c9878c.m19104a(i15 - iM19108e2);
                    }
                }
            } else if (i13 == 16 || i13 == 0) {
                C5909j c5909jM19107d2 = c9878c.m19107d();
                AbstractC9880e.m19112a(c5909jM19107d2);
                arrayList.add(new C9877b(c5909jM19107d2, c9878c.m19107d()));
            } else {
                arrayList.add(new C9877b(c9878c.m19105b(c9878c.m19108e(i13, 15) - 1), c9878c.m19107d()));
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        return arrayList2;
    }

    /* JADX INFO: renamed from: h */
    public void m19117h(RunnableC9496n runnableC9496n, int i11, byte b9, int i12) throws IOException {
        C8668t1 c8668t1M17841h = null;
        boolean z9 = false;
        if (i12 == 0) {
            C9885j.m19125c("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
            throw null;
        }
        boolean z11 = (b9 & 1) != 0;
        short s5 = (b9 & 8) != 0 ? (short) (((C5918s) this.f40536b).readByte() & 255) : (short) 0;
        if ((b9 & 32) != 0) {
            C5918s c5918s = (C5918s) this.f40536b;
            c5918s.readInt();
            c5918s.readByte();
            i11 -= 5;
        }
        ArrayList arrayListM19116e = m19116e(C9885j.m19124b(i11, b9, s5), s5, b9, i12);
        C8473c c8473c = runnableC9496n.f39024a;
        EnumC9499q enumC9499q = EnumC9499q.INBOUND;
        if (c8473c.m17579o()) {
            ((Logger) c8473c.f35952c).log((Level) c8473c.f35951b, enumC9499q + " HEADERS: streamId=" + i12 + " headers=" + arrayListM19116e + " endStream=" + z11);
        }
        if (runnableC9496n.f39027d.f39046O != Integer.MAX_VALUE) {
            long jMo13546c = 0;
            for (int i13 = 0; i13 < arrayListM19116e.size(); i13++) {
                C9877b c9877b = (C9877b) arrayListM19116e.get(i13);
                jMo13546c += (long) (c9877b.f40508b.mo13546c() + c9877b.f40507a.mo13546c() + 32);
            }
            int iMin = (int) Math.min(jMo13546c, 2147483647L);
            int i14 = runnableC9496n.f39027d.f39046O;
            if (iMin > i14) {
                C8668t1 c8668t1 = C8668t1.f36454j;
                Locale locale = Locale.US;
                StringBuilder sbM171w = AbstractC0073a.m171w("Response ", i14, z11 ? "trailer" : "header", " metadata larger than ", ": ");
                sbM171w.append(iMin);
                c8668t1M17841h = c8668t1.m17841h(sbM171w.toString());
            }
        }
        synchronized (runnableC9496n.f39027d.f39064m) {
            try {
                C9494l c9494l = (C9494l) runnableC9496n.f39027d.f39067p.get(Integer.valueOf(i12));
                if (c9494l == null) {
                    if (runnableC9496n.f39027d.m18651m(i12)) {
                        runnableC9496n.f39027d.f39062k.m18634j(i12, EnumC9876a.STREAM_CLOSED);
                    } else {
                        z9 = true;
                    }
                } else if (c8668t1M17841h == null) {
                    C10806c c10806c = c9494l.f39020m.f39007J;
                    AbstractC10805b.f43109a.getClass();
                    c9494l.f39020m.m18641p(arrayListM19116e, z11);
                } else {
                    if (!z11) {
                        runnableC9496n.f39027d.f39062k.m18634j(i12, EnumC9876a.CANCEL);
                    }
                    c9494l.f39020m.m18263h(c8668t1M17841h, false, new Metadata());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z9) {
            C9498p.m18642f(runnableC9496n.f39027d, EnumC9876a.PROTOCOL_ERROR, "Received header for unknown stream: " + i12);
        }
    }

    /* JADX INFO: renamed from: j */
    public void m19118j(RunnableC9496n runnableC9496n, int i11, byte b9, int i12) throws IOException {
        if (i12 == 0) {
            C9885j.m19125c("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
            throw null;
        }
        short s5 = (b9 & 8) != 0 ? (short) (((C5918s) this.f40536b).readByte() & 255) : (short) 0;
        int i13 = ((C5918s) this.f40536b).readInt() & EnumC1814f0.EDITION_MAX_VALUE;
        ArrayList arrayListM19116e = m19116e(C9885j.m19124b(i11 - 4, b9, s5), s5, b9, i12);
        C8473c c8473c = runnableC9496n.f39024a;
        EnumC9499q enumC9499q = EnumC9499q.INBOUND;
        if (c8473c.m17579o()) {
            ((Logger) c8473c.f35952c).log((Level) c8473c.f35951b, enumC9499q + " PUSH_PROMISE: streamId=" + i12 + " promisedStreamId=" + i13 + " headers=" + arrayListM19116e);
        }
        synchronized (runnableC9496n.f39027d.f39064m) {
            runnableC9496n.f39027d.f39062k.m18634j(i12, EnumC9876a.PROTOCOL_ERROR);
        }
    }

    /* JADX INFO: renamed from: l */
    public void m19119l(RunnableC9496n runnableC9496n, int i11, int i12) throws IOException {
        EnumC9876a enumC9876a;
        if (i11 != 4) {
            C9885j.m19125c("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i11));
            throw null;
        }
        if (i12 == 0) {
            C9885j.m19125c("TYPE_RST_STREAM streamId == 0", new Object[0]);
            throw null;
        }
        int i13 = ((C5918s) this.f40536b).readInt();
        EnumC9876a[] enumC9876aArrValues = EnumC9876a.values();
        int length = enumC9876aArrValues.length;
        int i14 = 0;
        while (true) {
            if (i14 >= length) {
                enumC9876a = null;
                break;
            }
            enumC9876a = enumC9876aArrValues[i14];
            if (enumC9876a.httpCode == i13) {
                break;
            } else {
                i14++;
            }
        }
        if (enumC9876a == null) {
            C9885j.m19125c("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(i13));
            throw null;
        }
        runnableC9496n.f39024a.m17583t(EnumC9499q.INBOUND, i12, enumC9876a);
        C8668t1 c8668t1M17838b = C9498p.m18645w(enumC9876a).m17838b("Rst Stream");
        EnumC8665s1 enumC8665s1 = c8668t1M17838b.f36460a;
        boolean z9 = enumC8665s1 == EnumC8665s1.CANCELLED || enumC8665s1 == EnumC8665s1.DEADLINE_EXCEEDED;
        synchronized (runnableC9496n.f39027d.f39064m) {
            try {
                C9494l c9494l = (C9494l) runnableC9496n.f39027d.f39067p.get(Integer.valueOf(i12));
                if (c9494l != null) {
                    C10806c c10806c = c9494l.f39020m.f39007J;
                    AbstractC10805b.f43109a.getClass();
                    runnableC9496n.f39027d.m18647i(i12, c8668t1M17838b, enumC9876a == EnumC9876a.REFUSED_STREAM ? EnumC9131x.REFUSED : EnumC9131x.PROCESSED, z9, null, null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public void m19120r(RunnableC9496n runnableC9496n, int i11, byte b9, int i12) throws IOException {
        boolean z9;
        if (i12 != 0) {
            C9885j.m19125c("TYPE_SETTINGS streamId != 0", new Object[0]);
            throw null;
        }
        if ((b9 & 1) != 0) {
            if (i11 == 0) {
                return;
            }
            C9885j.m19125c("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
            throw null;
        }
        if (i11 % 6 != 0) {
            C9885j.m19125c("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i11));
            throw null;
        }
        C1474v c1474v = new C1474v(2, false);
        int i13 = 0;
        while (true) {
            short s5 = 4;
            if (i13 >= i11) {
                runnableC9496n.f39024a.m17584v(EnumC9499q.INBOUND, c1474v);
                synchronized (runnableC9496n.f39027d.f39064m) {
                    try {
                        if (c1474v.m3305a(4)) {
                            runnableC9496n.f39027d.f39038G = c1474v.f5947a[4];
                        }
                        if (c1474v.m3305a(7)) {
                            int i14 = c1474v.f5947a[7];
                            C8626f1 c8626f1 = runnableC9496n.f39027d.f39063l;
                            if (i14 < 0) {
                                c8626f1.getClass();
                                throw new IllegalArgumentException(AbstractC8471a.m17545f(i14, "Invalid initial window size: "));
                            }
                            int i15 = i14 - c8626f1.f36353a;
                            c8626f1.f36353a = i14;
                            z9 = false;
                            for (C9508z c9508z : ((C9498p) c8626f1.f36354b).m18648j()) {
                                c9508z.m18667a(i15);
                            }
                            if (i15 > 0) {
                                z9 = true;
                            }
                        } else {
                            z9 = false;
                        }
                        if (runnableC9496n.f39026c) {
                            C9498p c9498p = runnableC9496n.f39027d;
                            C0275a c0275a = c9498p.f39061j;
                            C8606a c8606a = c9498p.f39074w;
                            Iterator it = ((C9127w1) c0275a.f813d).f37906l.iterator();
                            if (it.hasNext()) {
                                it.next().getClass();
                                throw new ClassCastException();
                            }
                            c9498p.f39074w = c8606a;
                            C0275a c0275a2 = runnableC9496n.f39027d.f39061j;
                            C9127w1 c9127w1 = (C9127w1) c0275a2.f813d;
                            c9127w1.f37904j.mo17717u(EnumC8614c.INFO, "READY");
                            c9127w1.f37907m.execute(new RunnableC9114u1(c0275a2, 0));
                            runnableC9496n.f39026c = false;
                        }
                        runnableC9496n.f39027d.f39062k.m18630a(c1474v);
                        if (z9) {
                            runnableC9496n.f39027d.f39063l.m17727B();
                        }
                        runnableC9496n.f39027d.m18657t();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                int i16 = c1474v.f5948b;
                if (((i16 & 2) != 0 ? c1474v.f5947a[1] : -1) >= 0) {
                    C9878c c9878c = (C9878c) this.f40538d;
                    int i17 = (i16 & 2) != 0 ? c1474v.f5947a[1] : -1;
                    c9878c.f40512c = i17;
                    c9878c.f40513d = i17;
                    int i18 = c9878c.f40517h;
                    if (i17 < i18) {
                        if (i17 != 0) {
                            c9878c.m19104a(i18 - i17);
                            return;
                        }
                        Arrays.fill(c9878c.f40514e, (Object) null);
                        c9878c.f40515f = c9878c.f40514e.length - 1;
                        c9878c.f40516g = 0;
                        c9878c.f40517h = 0;
                        return;
                    }
                    return;
                }
                return;
            }
            short s6 = ((C5918s) this.f40536b).readShort();
            int i19 = ((C5918s) this.f40536b).readInt();
            switch (s6) {
                case 1:
                case 6:
                    s5 = s6;
                    break;
                case 2:
                    if (i19 != 0 && i19 != 1) {
                        C9885j.m19125c("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                        throw null;
                    }
                    s5 = s6;
                    break;
                    break;
                case 3:
                    break;
                case 4:
                    if (i19 < 0) {
                        C9885j.m19125c("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                        throw null;
                    }
                    s5 = 7;
                    break;
                    break;
                case 5:
                    if (i19 < 16384 || i19 > 16777215) {
                        C9885j.m19125c("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(i19));
                        throw null;
                    }
                    s5 = s6;
                    break;
                    break;
                default:
                    continue;
                    i13 += 6;
                    break;
            }
            c1474v.m3311g(s5, i19);
            i13 += 6;
        }
    }

    public C9883h(C5918s c5918s) {
        this.f40536b = c5918s;
        C9881f c9881f = new C9881f(c5918s);
        this.f40537c = c9881f;
        this.f40538d = new C9878c(c9881f);
    }
}
