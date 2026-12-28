package p513vy;

import java.io.EOFException;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC6405j;
import p227iz.C5906g;
import p227iz.C5909j;
import p227iz.InterfaceC5907h;

/* JADX INFO: renamed from: vy.y */
/* JADX INFO: loaded from: classes2.dex */
public final class C10886y extends AbstractC10860e0 {

    /* JADX INFO: renamed from: H */
    public static final byte[] f43348H;

    /* JADX INFO: renamed from: L */
    public static final byte[] f43349L;

    /* JADX INFO: renamed from: e */
    public static final C10884w f43350e;

    /* JADX INFO: renamed from: f */
    public static final C10884w f43351f;

    /* JADX INFO: renamed from: s */
    public static final byte[] f43352s;

    /* JADX INFO: renamed from: a */
    public final C5909j f43353a;

    /* JADX INFO: renamed from: b */
    public final List f43354b;

    /* JADX INFO: renamed from: c */
    public final C10884w f43355c;

    /* JADX INFO: renamed from: d */
    public long f43356d;

    static {
        Pattern pattern = C10884w.f43341d;
        f43350e = AbstractC10855c.m20240f("multipart/mixed");
        AbstractC10855c.m20240f("multipart/alternative");
        AbstractC10855c.m20240f("multipart/digest");
        AbstractC10855c.m20240f("multipart/parallel");
        f43351f = AbstractC10855c.m20240f("multipart/form-data");
        f43352s = new byte[]{58, 32};
        f43348H = new byte[]{13, 10};
        f43349L = new byte[]{45, 45};
    }

    public C10886y(C5909j boundaryByteString, C10884w type, List list) {
        AbstractC6405j.m14278f(boundaryByteString, "boundaryByteString");
        AbstractC6405j.m14278f(type, "type");
        this.f43353a = boundaryByteString;
        this.f43354b = list;
        Pattern pattern = C10884w.f43341d;
        this.f43355c = AbstractC10855c.m20240f(type + "; boundary=" + boundaryByteString.m13554l());
        this.f43356d = -1L;
    }

    @Override // p513vy.AbstractC10860e0
    /* JADX INFO: renamed from: a */
    public final long mo18140a() throws EOFException {
        long j11 = this.f43356d;
        if (j11 != -1) {
            return j11;
        }
        long jM20279h = m20279h(null, true);
        this.f43356d = jM20279h;
        return jM20279h;
    }

    @Override // p513vy.AbstractC10860e0
    /* JADX INFO: renamed from: d */
    public final C10884w mo13987d() {
        return this.f43355c;
    }

    @Override // p513vy.AbstractC10860e0
    /* JADX INFO: renamed from: e */
    public final void mo13988e(InterfaceC5907h interfaceC5907h) throws EOFException {
        m20279h(interfaceC5907h, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public final long m20279h(InterfaceC5907h interfaceC5907h, boolean z9) throws EOFException {
        C5906g c5906g;
        InterfaceC5907h c5906g2;
        if (z9) {
            c5906g2 = new C5906g();
            c5906g = c5906g2;
        } else {
            c5906g = 0;
            c5906g2 = interfaceC5907h;
        }
        List list = this.f43354b;
        int size = list.size();
        long j11 = 0;
        int i11 = 0;
        while (true) {
            C5909j c5909j = this.f43353a;
            byte[] bArr = f43349L;
            byte[] bArr2 = f43348H;
            if (i11 >= size) {
                AbstractC6405j.m14275c(c5906g2);
                c5906g2.write(bArr);
                c5906g2.mo13504A(c5909j);
                c5906g2.write(bArr);
                c5906g2.write(bArr2);
                if (!z9) {
                    return j11;
                }
                AbstractC6405j.m14275c(c5906g);
                long j12 = j11 + c5906g.f26512b;
                c5906g.m13523a();
                return j12;
            }
            C10885x c10885x = (C10885x) list.get(i11);
            C10880s c10880s = c10885x.f43346a;
            AbstractC10860e0 abstractC10860e0 = c10885x.f43347b;
            AbstractC6405j.m14275c(c5906g2);
            c5906g2.write(bArr);
            c5906g2.mo13504A(c5909j);
            c5906g2.write(bArr2);
            if (c10880s != null) {
                int size2 = c10880s.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    c5906g2.mo13505C(c10880s.m20261f(i12)).write(f43352s).mo13505C(c10880s.m20264k(i12)).write(bArr2);
                }
            }
            C10884w c10884wMo13987d = abstractC10860e0.mo13987d();
            if (c10884wMo13987d != null) {
                c5906g2.mo13505C("Content-Type: ").mo13505C(c10884wMo13987d.f43343a).write(bArr2);
            }
            long jMo18140a = abstractC10860e0.mo18140a();
            if (jMo18140a != -1) {
                c5906g2.mo13505C("Content-Length: ").mo13522Z(jMo18140a).write(bArr2);
            } else if (z9) {
                AbstractC6405j.m14275c(c5906g);
                c5906g.m13523a();
                return -1L;
            }
            c5906g2.write(bArr2);
            if (z9) {
                j11 += jMo18140a;
            } else {
                abstractC10860e0.mo13988e(c5906g2);
            }
            c5906g2.write(bArr2);
            i11++;
        }
    }
}
