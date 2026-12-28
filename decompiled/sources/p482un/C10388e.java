package p482un;

import android.net.TrafficStats;
import android.text.TextUtils;
import bd.C1106b;
import com.samsung.android.lvmmanager.p065ai.direct.C2824b;
import g50.C5072b;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import p014aj.C0265c;
import p088d9.C3977g;
import p312n1.C7441d;
import p324nn.AbstractC7563a;
import p324nn.C7567e;
import p334o2.C7783n;
import p348on.C7886d;
import p556xn.AbstractC12036b;
import sn.AbstractC9469j;
import tn.AbstractC9815f;
import tn.C9811b;
import tn.C9814e;
import tn.InterfaceC9812c;
import tn.InterfaceC9813d;

/* JADX INFO: renamed from: un.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C10388e implements InterfaceC9813d {

    /* JADX INFO: renamed from: f */
    public static final C7783n f41609f = new C7783n(17);

    /* JADX INFO: renamed from: d */
    public final Predicate f41613d;

    /* JADX INFO: renamed from: a */
    public final C1106b f41610a = new C1106b("NetworkImpl");

    /* JADX INFO: renamed from: b */
    public final ConcurrentLinkedQueue f41611b = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: c */
    public final Object f41612c = new Object();

    /* JADX INFO: renamed from: e */
    public final C3977g f41614e = new C3977g(14);

    public C10388e(Predicate predicate) {
        if (predicate != null) {
            this.f41613d = predicate;
        } else {
            this.f41613d = new C0265c(13);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m19630b(Closeable closeable) {
        Objects.requireNonNull(closeable);
        try {
            closeable.close();
        } catch (Throwable th2) {
            AbstractC7563a.m16099a(th2);
        }
    }

    @Override // tn.InterfaceC9813d
    /* JADX INFO: renamed from: a */
    public final void mo19049a(C9811b c9811b, InterfaceC9812c interfaceC9812c) throws Throwable {
        this.f41610a.m2770e("GET");
        synchronized (this.f41612c) {
        }
        m19631c(c9811b, new C7441d(22), interfaceC9812c);
    }

    /* JADX WARN: Code duplicated, block: B:81:0x01a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x019e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.concurrent.ConcurrentLinkedQueue] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object, java.net.HttpURLConnection, java.net.URLConnection] */
    /* JADX INFO: renamed from: c */
    public final void m19631c(C9811b c9811b, InterfaceC10387d interfaceC10387d, InterfaceC9812c interfaceC9812c) throws Throwable {
        InputStream inputStream;
        ?? r1 = this.f41611b;
        C1106b c1106b = this.f41610a;
        if (!this.f41613d.test(c9811b.f40255a)) {
            throw new C7886d(80300002, "Network is not allowed.");
        }
        ?? r5 = 1;
        InputStream inputStream2 = null;
        try {
            try {
                TrafficStats.setThreadStatsTag(1);
                HttpURLConnection httpURLConnectionM19632d = m19632d(c9811b);
                try {
                    interfaceC10387d.mo15973a(httpURLConnectionM19632d);
                    int responseCode = httpURLConnectionM19632d.getResponseCode();
                    TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                    treeMap.putAll((Map) httpURLConnectionM19632d.getHeaderFields().entrySet().stream().filter(new C0265c(14)).collect(Collectors.toMap(new C2824b(28), new C2824b(29))));
                    treeMap.put("HTTP_STATUS", Arrays.asList(Integer.toString(responseCode)));
                    if (Arrays.stream(AbstractC9815f.f40268a).anyMatch(new C9814e(Integer.valueOf(responseCode), 0))) {
                        String headerField = httpURLConnectionM19632d.getHeaderField("Content-Encoding");
                        if (!TextUtils.isEmpty(headerField) && "gzip".equals(headerField.toLowerCase(Locale.getDefault()).trim())) {
                            c1106b.m2768c(new C7567e(4));
                            inputStream = new GZIPInputStream(httpURLConnectionM19632d.getInputStream());
                        } else if (TextUtils.isEmpty(headerField) || !"br".equals(headerField.toLowerCase(Locale.getDefault()).trim())) {
                            c1106b.m2768c(new C7567e(6));
                            inputStream = httpURLConnectionM19632d.getInputStream();
                        } else {
                            c1106b.m2768c(new C7567e(5));
                            inputStream = new C5072b(httpURLConnectionM19632d.getInputStream());
                        }
                        inputStream2 = inputStream;
                        interfaceC9812c.mo5192b(treeMap, inputStream2);
                    } else {
                        if (Arrays.stream(AbstractC9815f.f40269b).anyMatch(new C9814e(Integer.valueOf(responseCode), 1))) {
                            String headerField2 = httpURLConnectionM19632d.getHeaderField("Location");
                            c1106b.m2770e("[" + c9811b.f40258d + "][" + c9811b.hashCode() + "][redirected]");
                            c1106b.m2768c(new C10385b(c9811b, headerField2, 0));
                            c9811b.f40255a = headerField2;
                            m19631c(c9811b, interfaceC10387d, interfaceC9812c);
                        } else {
                            C3977g c3977g = this.f41614e;
                            InputStream errorStream = httpURLConnectionM19632d.getErrorStream();
                            c3977g.getClass();
                            C3977g.m11416j(c9811b, treeMap, errorStream);
                        }
                    }
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (IOException unused) {
                        }
                    }
                    try {
                        m19630b(httpURLConnectionM19632d.getInputStream());
                    } catch (Throwable th2) {
                        AbstractC7563a.m16099a(th2);
                    }
                    try {
                        m19630b(httpURLConnectionM19632d.getErrorStream());
                    } catch (Throwable th3) {
                        AbstractC7563a.m16099a(th3);
                    }
                    try {
                        m19630b(httpURLConnectionM19632d.getOutputStream());
                    } catch (Throwable th4) {
                        AbstractC7563a.m16099a(th4);
                    }
                    r1.remove(httpURLConnectionM19632d);
                    c1106b.m2770e("Connection is removed.");
                } catch (IOException e2) {
                    e = e2;
                    throw new C7886d(60000004, "IOException occurred during network use.", e);
                } catch (C7886d e11) {
                    throw e11;
                }
            } catch (Throwable th5) {
                th = th5;
                if (0 != 0) {
                    try {
                        inputStream2.close();
                    } catch (IOException unused2) {
                    }
                }
                if (r5 != 0) {
                    throw th;
                }
                try {
                    m19630b(r5.getInputStream());
                } catch (Throwable th6) {
                    AbstractC7563a.m16099a(th6);
                }
                try {
                    m19630b(r5.getErrorStream());
                } catch (Throwable th7) {
                    AbstractC7563a.m16099a(th7);
                }
                try {
                    m19630b(r5.getOutputStream());
                } catch (Throwable th8) {
                    AbstractC7563a.m16099a(th8);
                }
                r1.remove(r5);
                c1106b.m2770e("Connection is removed.");
                throw th;
            }
        } catch (IOException e12) {
            e = e12;
        } catch (C7886d e13) {
            throw e13;
        } catch (Throwable th9) {
            th = th9;
            r5 = 0;
            if (0 != 0) {
                inputStream2.close();
            }
            if (r5 != 0) {
                throw th;
            }
            m19630b(r5.getInputStream());
            m19630b(r5.getErrorStream());
            m19630b(r5.getOutputStream());
            r1.remove(r5);
            c1106b.m2770e("Connection is removed.");
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    public final HttpURLConnection m19632d(C9811b c9811b) throws C7886d {
        HashMap map = new HashMap();
        ArrayList arrayList = c9811b.f40261g;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            map.put((String) arrayList.get(i11), (String) c9811b.f40262h.get(i11));
        }
        C10386c c10386c = new C10386c(map, c9811b, 0);
        C1106b c1106b = this.f41610a;
        c1106b.m2768c(c10386c);
        String str = c9811b.f40258d;
        Integer numValueOf = Integer.valueOf(c9811b.hashCode());
        String str2 = c9811b.f40255a;
        AbstractC12036b.m21477d(str2);
        c1106b.m2770e(String.format("[%s][%s][%s][%s]", str, numValueOf, str2, AbstractC9469j.f38908a.f38924k2.get()));
        try {
            URL url = new URL(c9811b.f40255a);
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            if (url.getProtocol().equals("https")) {
                c1106b.m2770e("Create SSLContext.");
                SSLContext sSLContext = AbstractC10389f.f41615a;
                if (sSLContext != null) {
                    ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(sSLContext.getSocketFactory());
                }
            }
            this.f41611b.add(httpURLConnection);
            c1106b.m2770e("Connection is added.");
            httpURLConnection.setInstanceFollowRedirects(true);
            HttpURLConnection.setFollowRedirects(true);
            httpURLConnection.setReadTimeout(c9811b.f40256b);
            httpURLConnection.setConnectTimeout(c9811b.f40256b);
            for (Map.Entry entry : map.entrySet()) {
                httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            return httpURLConnection;
        } catch (IOException e2) {
            throw new C7886d(60000004, "IOException occurred during network use.", e2);
        }
    }

    @Override // tn.InterfaceC9813d
    /* JADX INFO: renamed from: g */
    public final void mo19050g(C9811b c9811b, InterfaceC9812c interfaceC9812c) throws Throwable {
        this.f41610a.m2770e("post");
        synchronized (this.f41612c) {
        }
        m19631c(c9811b, new C10384a(c9811b, interfaceC9812c), interfaceC9812c);
    }
}
