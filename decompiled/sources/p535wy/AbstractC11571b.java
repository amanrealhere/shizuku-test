package p535wy;

import az.C0953h;
import com.google.protobuf.EnumC1814f0;
import cz.C3591d;
import java.io.Closeable;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.AbstractC6405j;
import md.C7247b;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import okhttp3.Response;
import p004a3.AbstractC0073a;
import p083d4.C3905q0;
import p227iz.AbstractC5901b;
import p227iz.C5906g;
import p227iz.C5909j;
import p227iz.C5915p;
import p227iz.InterfaceC5908i;
import p227iz.InterfaceC5924y;
import p513vy.AbstractC10855c;
import p513vy.C10852a0;
import p513vy.C10880s;
import p513vy.C10882u;
import p566xx.AbstractC12151a;
import p566xx.AbstractC12165o;
import p566xx.C12163m;

/* JADX INFO: renamed from: wy.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC11571b {

    /* JADX INFO: renamed from: a */
    public static final byte[] f44690a;

    /* JADX INFO: renamed from: b */
    public static final C10880s f44691b = AbstractC10855c.m20241g(new String[0]);

    /* JADX INFO: renamed from: c */
    public static final C0953h f44692c;

    /* JADX INFO: renamed from: d */
    public static final C5915p f44693d;

    /* JADX INFO: renamed from: e */
    public static final TimeZone f44694e;

    /* JADX INFO: renamed from: f */
    public static final C12163m f44695f;

    /* JADX INFO: renamed from: g */
    public static final String f44696g;

    static {
        byte[] bArr = new byte[0];
        f44690a = bArr;
        C5906g c5906g = new C5906g();
        c5906g.m22734write(bArr);
        long j11 = 0;
        f44692c = new C0953h(null, j11, c5906g, 1);
        m20823c(j11, j11, j11);
        C5909j c5909j = C5909j.f26513d;
        f44693d = AbstractC5901b.m13496f(C7247b.m15585A("efbbbf"), C7247b.m15585A("feff"), C7247b.m15585A("fffe"), C7247b.m15585A("0000ffff"), C7247b.m15585A("ffff0000"));
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        AbstractC6405j.m14275c(timeZone);
        f44694e = timeZone;
        f44695f = new C12163m("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        f44696g = AbstractC12165o.m21656K(AbstractC12165o.m21655J(C10852a0.class.getName(), "okhttp3."), "Client");
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m20821a(C10882u c10882u, C10882u other) {
        AbstractC6405j.m14278f(c10882u, "<this>");
        AbstractC6405j.m14278f(other, "other");
        return AbstractC6405j.m14274b(c10882u.f43334d, other.f43334d) && c10882u.f43335e == other.f43335e && AbstractC6405j.m14274b(c10882u.f43331a, other.f43331a);
    }

    /* JADX INFO: renamed from: b */
    public static final int m20822b(long j11, TimeUnit timeUnit) {
        if (j11 < 0) {
            throw new IllegalStateException("timeout".concat(" < 0").toString());
        }
        if (timeUnit == null) {
            throw new IllegalStateException("unit == null");
        }
        long millis = timeUnit.toMillis(j11);
        if (millis > 2147483647L) {
            throw new IllegalArgumentException("timeout".concat(" too large.").toString());
        }
        if (millis != 0 || j11 <= 0) {
            return (int) millis;
        }
        throw new IllegalArgumentException("timeout".concat(" too small.").toString());
    }

    /* JADX INFO: renamed from: c */
    public static final void m20823c(long j11, long j12, long j13) {
        if ((j12 | j13) < 0 || j12 > j11 || j11 - j12 < j13) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m20824d(Closeable closeable) {
        AbstractC6405j.m14278f(closeable, "<this>");
        try {
            closeable.close();
        } catch (RuntimeException e2) {
            throw e2;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m20825e(Socket socket) {
        AbstractC6405j.m14278f(socket, "<this>");
        try {
            socket.close();
        } catch (AssertionError e2) {
            throw e2;
        } catch (RuntimeException e11) {
            if (!AbstractC6405j.m14274b(e11.getMessage(), "bio == null")) {
                throw e11;
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: f */
    public static final int m20826f(int i11, int i12, String str, String str2) {
        AbstractC6405j.m14278f(str, "<this>");
        while (i11 < i12) {
            if (AbstractC12165o.m21673t(str2, str.charAt(i11))) {
                return i11;
            }
            i11++;
        }
        return i12;
    }

    /* JADX INFO: renamed from: g */
    public static final int m20827g(String str, char c11, int i11, int i12) {
        AbstractC6405j.m14278f(str, "<this>");
        while (i11 < i12) {
            if (str.charAt(i11) == c11) {
                return i11;
            }
            i11++;
        }
        return i12;
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ int m20828h(String str, char c11, int i11, int i12, int i13) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = str.length();
        }
        return m20827g(str, c11, i11, i12);
    }

    /* JADX INFO: renamed from: i */
    public static final String m20829i(String format, Object... objArr) {
        AbstractC6405j.m14278f(format, "format");
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(locale, format, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    /* JADX INFO: renamed from: j */
    public static final boolean m20830j(String[] strArr, String[] strArr2, Comparator comparator) {
        AbstractC6405j.m14278f(strArr, "<this>");
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            for (String str : strArr) {
                C3905q0 c3905q0M14280h = AbstractC6405j.m14280h(strArr2);
                while (c3905q0M14280h.hasNext()) {
                    if (comparator.compare(str, (String) c3905q0M14280h.next()) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public static final long m20831k(Response response) {
        String strM20260e = response.f32780f.m20260e("Content-Length");
        if (strM20260e == null) {
            return -1L;
        }
        try {
            return Long.parseLong(strM20260e);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    /* JADX INFO: renamed from: l */
    public static final List m20832l(Object... elements) {
        AbstractC6405j.m14278f(elements, "elements");
        Object[] objArr = (Object[]) elements.clone();
        List listUnmodifiableList = Collections.unmodifiableList(AbstractC7333p.m15780j(Arrays.copyOf(objArr, objArr.length)));
        AbstractC6405j.m14277e(listUnmodifiableList, "unmodifiableList(listOf(*elements.clone()))");
        return listUnmodifiableList;
    }

    /* JADX INFO: renamed from: m */
    public static final int m20833m(String str) {
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (AbstractC6405j.m14279g(cCharAt, 31) <= 0 || AbstractC6405j.m14279g(cCharAt, 127) >= 0) {
                return i11;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: n */
    public static final int m20834n(int i11, int i12, String str) {
        AbstractC6405j.m14278f(str, "<this>");
        while (i11 < i12) {
            char cCharAt = str.charAt(i11);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i11;
            }
            i11++;
        }
        return i12;
    }

    /* JADX INFO: renamed from: o */
    public static final int m20835o(int i11, int i12, String str) {
        AbstractC6405j.m14278f(str, "<this>");
        int i13 = i12 - 1;
        if (i11 <= i13) {
            while (true) {
                char cCharAt = str.charAt(i13);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i13 + 1;
                }
                if (i13 != i11) {
                    i13--;
                }
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: p */
    public static final String[] m20836p(String[] strArr, String[] other, Comparator comparator) {
        AbstractC6405j.m14278f(other, "other");
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            for (String str2 : other) {
                if (comparator.compare(str, str2) == 0) {
                    arrayList.add(str);
                    break;
                }
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    /* JADX INFO: renamed from: q */
    public static final boolean m20837q(String name) {
        AbstractC6405j.m14278f(name, "name");
        return name.equalsIgnoreCase("Authorization") || name.equalsIgnoreCase("Cookie") || name.equalsIgnoreCase("Proxy-Authorization") || name.equalsIgnoreCase("Set-Cookie");
    }

    /* JADX INFO: renamed from: r */
    public static final int m20838r(char c11) {
        if ('0' <= c11 && c11 < ':') {
            return c11 - '0';
        }
        if ('a' <= c11 && c11 < 'g') {
            return c11 - 'W';
        }
        if ('A' > c11 || c11 >= 'G') {
            return -1;
        }
        return c11 - '7';
    }

    /* JADX INFO: renamed from: s */
    public static final Charset m20839s(InterfaceC5908i interfaceC5908i, Charset charset) {
        AbstractC6405j.m14278f(interfaceC5908i, "<this>");
        AbstractC6405j.m14278f(charset, "default");
        int iMo13526b0 = interfaceC5908i.mo13526b0(f44693d);
        if (iMo13526b0 == -1) {
            return charset;
        }
        if (iMo13526b0 == 0) {
            Charset UTF_8 = StandardCharsets.UTF_8;
            AbstractC6405j.m14277e(UTF_8, "UTF_8");
            return UTF_8;
        }
        if (iMo13526b0 == 1) {
            Charset UTF_16BE = StandardCharsets.UTF_16BE;
            AbstractC6405j.m14277e(UTF_16BE, "UTF_16BE");
            return UTF_16BE;
        }
        if (iMo13526b0 == 2) {
            Charset UTF_16LE = StandardCharsets.UTF_16LE;
            AbstractC6405j.m14277e(UTF_16LE, "UTF_16LE");
            return UTF_16LE;
        }
        if (iMo13526b0 == 3) {
            Charset charset2 = AbstractC12151a.f46090a;
            Charset charset3 = AbstractC12151a.f46092c;
            if (charset3 != null) {
                return charset3;
            }
            Charset charsetForName = Charset.forName("UTF-32BE");
            AbstractC6405j.m14277e(charsetForName, "forName(...)");
            AbstractC12151a.f46092c = charsetForName;
            return charsetForName;
        }
        if (iMo13526b0 != 4) {
            throw new AssertionError();
        }
        Charset charset4 = AbstractC12151a.f46090a;
        Charset charset5 = AbstractC12151a.f46091b;
        if (charset5 != null) {
            return charset5;
        }
        Charset charsetForName2 = Charset.forName("UTF-32LE");
        AbstractC6405j.m14277e(charsetForName2, "forName(...)");
        AbstractC12151a.f46091b = charsetForName2;
        return charsetForName2;
    }

    /* JADX INFO: renamed from: t */
    public static final int m20840t(InterfaceC5908i interfaceC5908i) {
        AbstractC6405j.m14278f(interfaceC5908i, "<this>");
        return (interfaceC5908i.readByte() & 255) | ((interfaceC5908i.readByte() & 255) << 16) | ((interfaceC5908i.readByte() & 255) << 8);
    }

    /* JADX INFO: renamed from: u */
    public static final boolean m20841u(InterfaceC5924y interfaceC5924y, int i11) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        AbstractC6405j.m14278f(timeUnit, "timeUnit");
        long jNanoTime = System.nanoTime();
        long jMo13486c = interfaceC5924y.mo2964c().mo13488e() ? interfaceC5924y.mo2964c().mo13486c() - jNanoTime : Long.MAX_VALUE;
        interfaceC5924y.mo2964c().mo13487d(Math.min(jMo13486c, timeUnit.toNanos(i11)) + jNanoTime);
        try {
            C5906g c5906g = new C5906g();
            while (interfaceC5924y.mo2962O(c5906g, 8192L) != -1) {
                c5906g.m13523a();
            }
            if (jMo13486c == Long.MAX_VALUE) {
                interfaceC5924y.mo2964c().mo13484a();
                return true;
            }
            interfaceC5924y.mo2964c().mo13487d(jNanoTime + jMo13486c);
            return true;
        } catch (InterruptedIOException unused) {
            if (jMo13486c == Long.MAX_VALUE) {
                interfaceC5924y.mo2964c().mo13484a();
                return false;
            }
            interfaceC5924y.mo2964c().mo13487d(jNanoTime + jMo13486c);
            return false;
        } catch (Throwable th2) {
            if (jMo13486c == Long.MAX_VALUE) {
                interfaceC5924y.mo2964c().mo13484a();
            } else {
                interfaceC5924y.mo2964c().mo13487d(jNanoTime + jMo13486c);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: v */
    public static final C10880s m20842v(List list) {
        ArrayList arrayList = new ArrayList(20);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C3591d c3591d = (C3591d) it.next();
            C5909j c5909j = c3591d.f19446a;
            C5909j c5909j2 = c3591d.f19447b;
            String strM13554l = c5909j.m13554l();
            String strM13554l2 = c5909j2.m13554l();
            arrayList.add(strM13554l);
            arrayList.add(AbstractC12165o.m21669X(strM13554l2).toString());
        }
        return new C10880s((String[]) arrayList.toArray(new String[0]));
    }

    /* JADX INFO: renamed from: w */
    public static final String m20843w(C10882u c10882u, boolean z9) {
        int i11;
        AbstractC6405j.m14278f(c10882u, "<this>");
        int i12 = c10882u.f43335e;
        String strM155g = c10882u.f43334d;
        if (AbstractC12165o.m21672s(strM155g, ":", false)) {
            strM155g = AbstractC0073a.m155g(']', "[", strM155g);
        }
        if (!z9) {
            String scheme = c10882u.f43331a;
            AbstractC6405j.m14278f(scheme, "scheme");
            if (scheme.equals("http")) {
                i11 = 80;
            } else {
                i11 = scheme.equals("https") ? 443 : -1;
            }
            if (i12 == i11) {
                return strM155g;
            }
        }
        return strM155g + ':' + i12;
    }

    /* JADX INFO: renamed from: x */
    public static final List m20844x(List list) {
        AbstractC6405j.m14278f(list, "<this>");
        List listUnmodifiableList = Collections.unmodifiableList(AbstractC7332o.m15766x0(list));
        AbstractC6405j.m14277e(listUnmodifiableList, "unmodifiableList(toMutableList())");
        return listUnmodifiableList;
    }

    /* JADX INFO: renamed from: y */
    public static final int m20845y(int i11, String str) {
        if (str == null) {
            return i11;
        }
        try {
            long j11 = Long.parseLong(str);
            if (j11 > 2147483647L) {
                return EnumC1814f0.EDITION_MAX_VALUE;
            }
            if (j11 < 0) {
                return 0;
            }
            return (int) j11;
        } catch (NumberFormatException unused) {
            return i11;
        }
    }

    /* JADX INFO: renamed from: z */
    public static final String m20846z(int i11, int i12, String str) {
        int iM20834n = m20834n(i11, i12, str);
        String strSubstring = str.substring(iM20834n, m20835o(iM20834n, i12, str));
        AbstractC6405j.m14277e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }
}
