package okhttp3.internal.publicsuffix;

import dz.C4090m;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p191hb.C5374f;
import p227iz.AbstractC5901b;
import p227iz.C5912m;
import p227iz.C5918s;
import p534wx.AbstractC11564l;
import p566xx.AbstractC12165o;
import p578y9.AbstractC12417gd;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lokhttp3/internal/publicsuffix/PublicSuffixDatabase;", "", "<init>", "()V", "hb/f", "okhttp"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
public final class PublicSuffixDatabase {

    /* JADX INFO: renamed from: e */
    public static final byte[] f32782e = {42};

    /* JADX INFO: renamed from: f */
    public static final List f32783f = AbstractC7333p.m15779i("*");

    /* JADX INFO: renamed from: g */
    public static final PublicSuffixDatabase f32784g = new PublicSuffixDatabase();

    /* JADX INFO: renamed from: a */
    public final AtomicBoolean f32785a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b */
    public final CountDownLatch f32786b = new CountDownLatch(1);

    /* JADX INFO: renamed from: c */
    public byte[] f32787c;

    /* JADX INFO: renamed from: d */
    public byte[] f32788d;

    /* JADX INFO: renamed from: c */
    public static List m16618c(String str) {
        List listM21660O = AbstractC12165o.m21660O(str, new char[]{'.'});
        return AbstractC6405j.m14274b(AbstractC7332o.m15729Q(listM21660O), "") ? AbstractC7332o.m15716D(listM21660O) : listM21660O;
    }

    /* JADX INFO: renamed from: a */
    public final String m16619a(String str) {
        String strM12870c;
        String strM12870c2;
        String strM12870c3;
        List listM21660O;
        int size;
        int size2;
        String unicodeDomain = IDN.toUnicode(str);
        AbstractC6405j.m14277e(unicodeDomain, "unicodeDomain");
        List listM16618c = m16618c(unicodeDomain);
        List listM21660O2 = C7339v.f30921a;
        if (this.f32785a.get() || !this.f32785a.compareAndSet(false, true)) {
            try {
                this.f32786b.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            boolean z9 = false;
            while (true) {
                try {
                    try {
                        m16620b();
                        break;
                    } catch (InterruptedIOException unused2) {
                        Thread.interrupted();
                        z9 = true;
                    } catch (IOException e2) {
                        C4090m c4090m = C4090m.f20986a;
                        C4090m.f20986a.getClass();
                        C4090m.m11530g(5, "Failed to read public suffix list", e2);
                        if (z9) {
                        }
                    }
                } catch (Throwable th2) {
                    if (z9) {
                        Thread.currentThread().interrupt();
                    }
                    throw th2;
                }
            }
            if (z9) {
                Thread.currentThread().interrupt();
            }
        }
        if (this.f32787c == null) {
            throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.");
        }
        int size3 = listM16618c.size();
        byte[][] bArr = new byte[size3][];
        for (int i11 = 0; i11 < size3; i11++) {
            String str2 = (String) listM16618c.get(i11);
            Charset charset = StandardCharsets.UTF_8;
            bArr[i11] = AbstractC8471a.m17564y(charset, "UTF_8", str2, charset, "this as java.lang.String).getBytes(charset)");
        }
        int i12 = 0;
        while (true) {
            if (i12 >= size3) {
                strM12870c = null;
                break;
            }
            byte[] bArr2 = this.f32787c;
            if (bArr2 == null) {
                AbstractC6405j.m14283k("publicSuffixListBytes");
                throw null;
            }
            strM12870c = C5374f.m12870c(bArr2, bArr, i12);
            if (strM12870c != null) {
                break;
            }
            i12++;
        }
        if (size3 <= 1) {
            strM12870c2 = null;
            break;
        }
        byte[][] bArr3 = (byte[][]) bArr.clone();
        int length = bArr3.length - 1;
        int i13 = 0;
        while (true) {
            if (i13 >= length) {
                strM12870c2 = null;
                break;
            }
            bArr3[i13] = f32782e;
            byte[] bArr4 = this.f32787c;
            if (bArr4 == null) {
                AbstractC6405j.m14283k("publicSuffixListBytes");
                throw null;
            }
            strM12870c2 = C5374f.m12870c(bArr4, bArr3, i13);
            if (strM12870c2 != null) {
                break;
            }
            i13++;
        }
        if (strM12870c2 == null) {
            strM12870c3 = null;
            break;
        }
        int i14 = size3 - 1;
        int i15 = 0;
        while (true) {
            if (i15 >= i14) {
                strM12870c3 = null;
                break;
            }
            byte[] bArr5 = this.f32788d;
            if (bArr5 == null) {
                AbstractC6405j.m14283k("publicSuffixExceptionListBytes");
                throw null;
            }
            strM12870c3 = C5374f.m12870c(bArr5, bArr, i15);
            if (strM12870c3 != null) {
                break;
            }
            i15++;
        }
        if (strM12870c3 != null) {
            listM21660O = AbstractC12165o.m21660O("!".concat(strM12870c3), new char[]{'.'});
        } else if (strM12870c == null && strM12870c2 == null) {
            listM21660O = f32783f;
        } else {
            List listM21660O3 = strM12870c != null ? AbstractC12165o.m21660O(strM12870c, new char[]{'.'}) : listM21660O2;
            if (strM12870c2 != null) {
                listM21660O2 = AbstractC12165o.m21660O(strM12870c2, new char[]{'.'});
            }
            listM21660O = listM21660O3.size() > listM21660O2.size() ? listM21660O3 : listM21660O2;
        }
        if (listM16618c.size() == listM21660O.size() && ((String) listM21660O.get(0)).charAt(0) != '!') {
            return null;
        }
        if (((String) listM21660O.get(0)).charAt(0) == '!') {
            size = listM16618c.size();
            size2 = listM21660O.size();
        } else {
            size = listM16618c.size();
            size2 = listM21660O.size() + 1;
        }
        return AbstractC11564l.m20816i(AbstractC11564l.m20810c(AbstractC7332o.m15765x(m16618c(str)), size - size2), ".");
    }

    /* JADX INFO: renamed from: b */
    public final void m16620b() {
        try {
            InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
            if (resourceAsStream != null) {
                C5918s c5918s = new C5918s(new C5912m(AbstractC5901b.m13498h(resourceAsStream)));
                try {
                    byte[] bArrMo13514N = c5918s.mo13514N(c5918s.readInt());
                    byte[] bArrMo13514N2 = c5918s.mo13514N(c5918s.readInt());
                    c5918s.close();
                    synchronized (this) {
                        this.f32787c = bArrMo13514N;
                        this.f32788d = bArrMo13514N2;
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        AbstractC12417gd.m21935a(c5918s, th2);
                        throw th3;
                    }
                }
            }
            this.f32786b.countDown();
        } catch (Throwable th4) {
            this.f32786b.countDown();
            throw th4;
        }
    }
}
