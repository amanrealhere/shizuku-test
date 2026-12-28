package p513vy;

import java.io.Closeable;
import java.io.IOException;
import java.nio.charset.Charset;
import p227iz.InterfaceC5908i;
import p535wy.AbstractC11571b;
import p566xx.AbstractC12151a;
import p578y9.AbstractC12417gd;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: vy.h0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10866h0 implements Closeable {

    /* JADX INFO: renamed from: a */
    public C10864g0 f43260a;

    /* JADX INFO: renamed from: a */
    public final byte[] m20247a() throws IOException {
        long jMo2498d = mo2498d();
        if (jMo2498d > 2147483647L) {
            throw new IOException(AbstractC8471a.m17547h(jMo2498d, "Cannot buffer entire body for content length: "));
        }
        InterfaceC5908i interfaceC5908iMo2500h = mo2500h();
        try {
            byte[] bArrMo13539m = interfaceC5908iMo2500h.mo13539m();
            interfaceC5908iMo2500h.close();
            int length = bArrMo13539m.length;
            if (jMo2498d == -1 || jMo2498d == length) {
                return bArrMo13539m;
            }
            throw new IOException("Content-Length (" + jMo2498d + ") and stream length (" + length + ") disagree");
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12417gd.m21935a(interfaceC5908iMo2500h, th2);
                throw th3;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        AbstractC11571b.m20824d(mo2500h());
    }

    /* JADX INFO: renamed from: d */
    public abstract long mo2498d();

    /* JADX INFO: renamed from: e */
    public abstract C10884w mo2499e();

    /* JADX INFO: renamed from: h */
    public abstract InterfaceC5908i mo2500h();

    /* JADX INFO: renamed from: j */
    public final String m20248j() throws IOException {
        Charset charsetM20278a;
        InterfaceC5908i interfaceC5908iMo2500h = mo2500h();
        try {
            C10884w c10884wMo2499e = mo2499e();
            if (c10884wMo2499e == null || (charsetM20278a = c10884wMo2499e.m20278a(AbstractC12151a.f46090a)) == null) {
                charsetM20278a = AbstractC12151a.f46090a;
            }
            String strMo13506E = interfaceC5908iMo2500h.mo13506E(AbstractC11571b.m20839s(interfaceC5908iMo2500h, charsetM20278a));
            interfaceC5908iMo2500h.close();
            return strMo13506E;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12417gd.m21935a(interfaceC5908iMo2500h, th2);
                throw th3;
            }
        }
    }
}
