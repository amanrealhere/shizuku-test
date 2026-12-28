package p624zy;

import cz.C3585a;
import cz.C3598g0;
import cz.C3608q;
import cz.EnumC3589c;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import p005a4.C0099k;
import p359ow.C8055d;
import p513vy.AbstractC10876o;
import p513vy.C10851a;
import p513vy.C10868i0;
import p513vy.C10881t;
import p513vy.C10882u;
import p535wy.AbstractC11571b;
import p598yy.C12900b;
import r00.C8818a;

/* JADX INFO: renamed from: zy.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C13220e {

    /* JADX INFO: renamed from: a */
    public final C8818a f48464a;

    /* JADX INFO: renamed from: b */
    public final C10851a f48465b;

    /* JADX INFO: renamed from: c */
    public final C13224i f48466c;

    /* JADX INFO: renamed from: d */
    public final AbstractC10876o f48467d;

    /* JADX INFO: renamed from: e */
    public C0099k f48468e;

    /* JADX INFO: renamed from: f */
    public C10881t f48469f;

    /* JADX INFO: renamed from: g */
    public int f48470g;

    /* JADX INFO: renamed from: h */
    public int f48471h;

    /* JADX INFO: renamed from: i */
    public int f48472i;

    /* JADX INFO: renamed from: j */
    public C10868i0 f48473j;

    public C13220e(C8818a connectionPool, C10851a c10851a, C13224i c13224i, AbstractC10876o eventListener) {
        AbstractC6405j.m14278f(connectionPool, "connectionPool");
        AbstractC6405j.m14278f(eventListener, "eventListener");
        this.f48464a = connectionPool;
        this.f48465b = c10851a;
        this.f48466c = c13224i;
        this.f48467d = eventListener;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0270  */
    /* JADX WARN: Code duplicated, block: B:118:0x0289  */
    /* JADX WARN: Code duplicated, block: B:120:0x0295  */
    /* JADX WARN: Code duplicated, block: B:121:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:123:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:132:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:133:0x0305  */
    /* JADX WARN: Code duplicated, block: B:175:0x02d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x0306 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x037a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x0248 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x0372 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x036c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0062  */
    /* JADX WARN: Code duplicated, block: B:31:0x006f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    /* JADX WARN: Code duplicated, block: B:35:0x0078  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:68:0x0153  */
    /* JADX WARN: Type inference failed for: r5v16, types: [java.lang.Object, java.util.List] */
    /* JADX INFO: renamed from: a */
    public final C13226k m22678a(int i11, int i12, int i13, boolean z9, boolean z11) throws IOException {
        C10868i0 c10868i0;
        C0099k c0099k;
        C10881t c10881t;
        ArrayList arrayList;
        C0099k c0099k2;
        C10851a c10851a;
        Proxy proxy;
        String hostName;
        int port;
        List listM15779i;
        boolean zContains;
        C13226k c13226k;
        C8055d c8055d;
        Socket socketM22691n;
        while (!this.f48466c.f48493h2) {
            C13226k c13226k2 = this.f48466c.f48481M;
            if (c13226k2 != null) {
                synchronized (c13226k2) {
                    try {
                        socketM22691n = (c13226k2.f48506j || !m22679b(c13226k2.f48498b.f43281a.f43188h)) ? this.f48466c.m22691n() : null;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (this.f48466c.f48481M == null) {
                    if (socketM22691n != null) {
                        AbstractC11571b.m20825e(socketM22691n);
                    }
                    this.f48467d.mo13999a(this.f48466c, c13226k2);
                    this.f48470g = 0;
                    this.f48471h = 0;
                    this.f48472i = 0;
                    if (this.f48464a.m18063b(this.f48465b, this.f48466c, null, false)) {
                        c13226k2 = this.f48466c.f48481M;
                        AbstractC6405j.m14275c(c13226k2);
                        this.f48467d.getClass();
                    } else {
                        c10868i0 = this.f48473j;
                        try {
                            if (c10868i0 != null) {
                                this.f48473j = null;
                            } else {
                                c0099k = this.f48468e;
                                if (c0099k == null && c0099k.m326w()) {
                                    C0099k c0099k3 = this.f48468e;
                                    AbstractC6405j.m14275c(c0099k3);
                                    if (!c0099k3.m326w()) {
                                        throw new NoSuchElementException();
                                    }
                                    ArrayList arrayList2 = (ArrayList) c0099k3.f268c;
                                    int i14 = c0099k3.f267b;
                                    c0099k3.f267b = i14 + 1;
                                    c10868i0 = (C10868i0) arrayList2.get(i14);
                                } else {
                                    c10881t = this.f48469f;
                                    if (c10881t == null) {
                                        C10851a c10851a2 = this.f48465b;
                                        C13224i c13224i = this.f48466c;
                                        c10881t = new C10881t(c10851a2, c13224i.f48487a.f43219s2, c13224i, this.f48467d);
                                        this.f48469f = c10881t;
                                    }
                                    if (c10881t.m20268c()) {
                                        throw new NoSuchElementException();
                                    }
                                    arrayList = new ArrayList();
                                    while (c10881t.f43322b < ((List) c10881t.f43328h).size()) {
                                        c10851a = (C10851a) c10881t.f43324d;
                                        if (c10881t.f43322b < ((List) c10881t.f43328h).size()) {
                                            throw new SocketException("No route to " + c10851a.f43188h.f43334d + "; exhausted proxy configurations: " + ((List) c10881t.f43328h));
                                        }
                                        List list = (List) c10881t.f43328h;
                                        int i15 = c10881t.f43322b;
                                        c10881t.f43322b = i15 + 1;
                                        proxy = (Proxy) list.get(i15);
                                        AbstractC10876o abstractC10876o = (AbstractC10876o) c10881t.f43327g;
                                        ArrayList arrayList3 = new ArrayList();
                                        c10881t.f43329i = arrayList3;
                                        if (proxy.type() != Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
                                            C10882u c10882u = c10851a.f43188h;
                                            hostName = c10882u.f43334d;
                                            port = c10882u.f43335e;
                                        } else {
                                            SocketAddress socketAddressAddress = proxy.address();
                                            if (!(socketAddressAddress instanceof InetSocketAddress)) {
                                                throw new IllegalArgumentException(("Proxy.address() is not an InetSocketAddress: " + socketAddressAddress.getClass()).toString());
                                            }
                                            InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                                            InetAddress address = inetSocketAddress.getAddress();
                                            if (address == null) {
                                                hostName = inetSocketAddress.getHostName();
                                                AbstractC6405j.m14277e(hostName, "hostName");
                                            } else {
                                                hostName = address.getHostAddress();
                                                AbstractC6405j.m14277e(hostName, "address.hostAddress");
                                            }
                                            port = inetSocketAddress.getPort();
                                        }
                                        if (1 <= port || port >= 65536) {
                                            throw new SocketException("No route to " + hostName + ':' + port + "; port is out of range");
                                        }
                                        if (proxy.type() == Proxy.Type.SOCKS) {
                                            arrayList3.add(InetSocketAddress.createUnresolved(hostName, port));
                                        } else {
                                            byte[] bArr = AbstractC11571b.f44690a;
                                            AbstractC6405j.m14278f(hostName, "<this>");
                                            if (AbstractC11571b.f44695f.m21642d(hostName)) {
                                                listM15779i = AbstractC7333p.m15779i(InetAddress.getByName(hostName));
                                            } else {
                                                abstractC10876o.getClass();
                                                c10851a.f43181a.getClass();
                                                try {
                                                    InetAddress[] allByName = InetAddress.getAllByName(hostName);
                                                    AbstractC6405j.m14277e(allByName, "getAllByName(hostname)");
                                                    List listM15681O = AbstractC7329l.m15681O(allByName);
                                                    if (listM15681O.isEmpty()) {
                                                        throw new UnknownHostException(c10851a.f43181a + " returned no addresses for " + hostName);
                                                    }
                                                    listM15779i = listM15681O;
                                                } catch (NullPointerException e2) {
                                                    UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of ".concat(hostName));
                                                    unknownHostException.initCause(e2);
                                                    throw unknownHostException;
                                                }
                                            }
                                            Iterator it = listM15779i.iterator();
                                            while (it.hasNext()) {
                                                arrayList3.add(new InetSocketAddress((InetAddress) it.next(), port));
                                            }
                                        }
                                        Iterator it2 = c10881t.f43329i.iterator();
                                        while (it2.hasNext()) {
                                            C10868i0 c10868i1 = new C10868i0((C10851a) c10881t.f43324d, proxy, (InetSocketAddress) it2.next());
                                            C8055d c8055d2 = (C8055d) c10881t.f43325e;
                                            synchronized (c8055d2) {
                                                zContains = ((LinkedHashSet) c8055d2.f34114a).contains(c10868i1);
                                            }
                                            if (zContains) {
                                                c10881t.f43323c.add(c10868i1);
                                            } else {
                                                arrayList.add(c10868i1);
                                            }
                                        }
                                        if (!arrayList.isEmpty()) {
                                            break;
                                        }
                                    }
                                    if (arrayList.isEmpty()) {
                                        AbstractC7337t.m15788r(arrayList, c10881t.f43323c);
                                        c10881t.f43323c.clear();
                                    }
                                    c0099k2 = new C0099k(14, arrayList);
                                    this.f48468e = c0099k2;
                                    if (!this.f48466c.f48493h2) {
                                        throw new IOException("Canceled");
                                    }
                                    if (this.f48464a.m18063b(this.f48465b, this.f48466c, arrayList, false)) {
                                        c13226k2 = this.f48466c.f48481M;
                                        AbstractC6405j.m14275c(c13226k2);
                                        this.f48467d.getClass();
                                    } else {
                                        if (c0099k2.m326w()) {
                                            throw new NoSuchElementException();
                                        }
                                        int i16 = c0099k2.f267b;
                                        c0099k2.f267b = i16 + 1;
                                        c10868i0 = (C10868i0) arrayList.get(i16);
                                        c13226k = new C13226k(this.f48464a, c10868i0);
                                        this.f48466c.f48495j2 = c13226k;
                                        c13226k.m22693c(i11, i12, i13, z9, this.f48466c, this.f48467d);
                                        this.f48466c.f48495j2 = null;
                                        c8055d = this.f48466c.f48487a.f43219s2;
                                        synchronized (c8055d) {
                                            ((LinkedHashSet) c8055d.f34114a).remove(c10868i0);
                                        }
                                        if (this.f48464a.m18063b(this.f48465b, this.f48466c, arrayList, true)) {
                                            c13226k2 = this.f48466c.f48481M;
                                            AbstractC6405j.m14275c(c13226k2);
                                            this.f48473j = c10868i0;
                                            Socket socket = c13226k.f48500d;
                                            AbstractC6405j.m14275c(socket);
                                            AbstractC11571b.m20825e(socket);
                                            this.f48467d.getClass();
                                        } else {
                                            synchronized (c13226k) {
                                                C8818a c8818a = this.f48464a;
                                                c8818a.getClass();
                                                byte[] bArr2 = AbstractC11571b.f44690a;
                                                ((ConcurrentLinkedQueue) c8818a.f36771d).add(c13226k);
                                                ((C12900b) c8818a.f36769b).m22386c((C3608q) c8818a.f36770c, 0L);
                                                this.f48466c.m22682b(c13226k);
                                            }
                                            this.f48467d.getClass();
                                            c13226k2 = c13226k;
                                        }
                                    }
                                }
                            }
                            c13226k.m22693c(i11, i12, i13, z9, this.f48466c, this.f48467d);
                            this.f48466c.f48495j2 = null;
                            c8055d = this.f48466c.f48487a.f43219s2;
                            synchronized (c8055d) {
                                ((LinkedHashSet) c8055d.f34114a).remove(c10868i0);
                                if (this.f48464a.m18063b(this.f48465b, this.f48466c, arrayList, true)) {
                                    c13226k2 = this.f48466c.f48481M;
                                    AbstractC6405j.m14275c(c13226k2);
                                    this.f48473j = c10868i0;
                                    Socket socket2 = c13226k.f48500d;
                                    AbstractC6405j.m14275c(socket2);
                                    AbstractC11571b.m20825e(socket2);
                                    this.f48467d.getClass();
                                } else {
                                    synchronized (c13226k) {
                                        C8818a c8818a2 = this.f48464a;
                                        c8818a2.getClass();
                                        byte[] bArr3 = AbstractC11571b.f44690a;
                                        ((ConcurrentLinkedQueue) c8818a2.f36771d).add(c13226k);
                                        ((C12900b) c8818a2.f36769b).m22386c((C3608q) c8818a2.f36770c, 0L);
                                        this.f48466c.m22682b(c13226k);
                                        this.f48467d.getClass();
                                        c13226k2 = c13226k;
                                    }
                                }
                            }
                        } catch (Throwable th3) {
                            this.f48466c.f48495j2 = null;
                            throw th3;
                        }
                        arrayList = null;
                        c13226k = new C13226k(this.f48464a, c10868i0);
                        this.f48466c.f48495j2 = c13226k;
                    }
                } else if (socketM22691n != null) {
                    throw new IllegalStateException("Check failed.");
                }
            } else {
                this.f48470g = 0;
                this.f48471h = 0;
                this.f48472i = 0;
                if (this.f48464a.m18063b(this.f48465b, this.f48466c, null, false)) {
                    c13226k2 = this.f48466c.f48481M;
                    AbstractC6405j.m14275c(c13226k2);
                    this.f48467d.getClass();
                } else {
                    c10868i0 = this.f48473j;
                    if (c10868i0 != null) {
                        this.f48473j = null;
                    } else {
                        c0099k = this.f48468e;
                        if (c0099k == null) {
                        }
                        c10881t = this.f48469f;
                        if (c10881t == null) {
                            C10851a c10851a3 = this.f48465b;
                            C13224i c13224i2 = this.f48466c;
                            c10881t = new C10881t(c10851a3, c13224i2.f48487a.f43219s2, c13224i2, this.f48467d);
                            this.f48469f = c10881t;
                        }
                        if (c10881t.m20268c()) {
                            throw new NoSuchElementException();
                        }
                        arrayList = new ArrayList();
                        while (c10881t.f43322b < ((List) c10881t.f43328h).size()) {
                            c10851a = (C10851a) c10881t.f43324d;
                            if (c10881t.f43322b < ((List) c10881t.f43328h).size()) {
                                throw new SocketException("No route to " + c10851a.f43188h.f43334d + "; exhausted proxy configurations: " + ((List) c10881t.f43328h));
                            }
                            List list2 = (List) c10881t.f43328h;
                            int i17 = c10881t.f43322b;
                            c10881t.f43322b = i17 + 1;
                            proxy = (Proxy) list2.get(i17);
                            AbstractC10876o abstractC10876o2 = (AbstractC10876o) c10881t.f43327g;
                            ArrayList arrayList4 = new ArrayList();
                            c10881t.f43329i = arrayList4;
                            if (proxy.type() != Proxy.Type.DIRECT) {
                                C10882u c10882u2 = c10851a.f43188h;
                                hostName = c10882u2.f43334d;
                                port = c10882u2.f43335e;
                            } else {
                                C10882u c10882u3 = c10851a.f43188h;
                                hostName = c10882u3.f43334d;
                                port = c10882u3.f43335e;
                            }
                            if (1 <= port) {
                            }
                            throw new SocketException("No route to " + hostName + ':' + port + "; port is out of range");
                        }
                        if (arrayList.isEmpty()) {
                            AbstractC7337t.m15788r(arrayList, c10881t.f43323c);
                            c10881t.f43323c.clear();
                        }
                        c0099k2 = new C0099k(14, arrayList);
                        this.f48468e = c0099k2;
                        if (!this.f48466c.f48493h2) {
                            throw new IOException("Canceled");
                        }
                        if (this.f48464a.m18063b(this.f48465b, this.f48466c, arrayList, false)) {
                            c13226k2 = this.f48466c.f48481M;
                            AbstractC6405j.m14275c(c13226k2);
                            this.f48467d.getClass();
                        } else {
                            if (c0099k2.m326w()) {
                                throw new NoSuchElementException();
                            }
                            int i18 = c0099k2.f267b;
                            c0099k2.f267b = i18 + 1;
                            c10868i0 = (C10868i0) arrayList.get(i18);
                            c13226k = new C13226k(this.f48464a, c10868i0);
                            this.f48466c.f48495j2 = c13226k;
                            c13226k.m22693c(i11, i12, i13, z9, this.f48466c, this.f48467d);
                            this.f48466c.f48495j2 = null;
                            c8055d = this.f48466c.f48487a.f43219s2;
                            synchronized (c8055d) {
                                ((LinkedHashSet) c8055d.f34114a).remove(c10868i0);
                                if (this.f48464a.m18063b(this.f48465b, this.f48466c, arrayList, true)) {
                                    c13226k2 = this.f48466c.f48481M;
                                    AbstractC6405j.m14275c(c13226k2);
                                    this.f48473j = c10868i0;
                                    Socket socket3 = c13226k.f48500d;
                                    AbstractC6405j.m14275c(socket3);
                                    AbstractC11571b.m20825e(socket3);
                                    this.f48467d.getClass();
                                } else {
                                    synchronized (c13226k) {
                                        C8818a c8818a3 = this.f48464a;
                                        c8818a3.getClass();
                                        byte[] bArr4 = AbstractC11571b.f44690a;
                                        ((ConcurrentLinkedQueue) c8818a3.f36771d).add(c13226k);
                                        ((C12900b) c8818a3.f36769b).m22386c((C3608q) c8818a3.f36770c, 0L);
                                        this.f48466c.m22682b(c13226k);
                                        this.f48467d.getClass();
                                        c13226k2 = c13226k;
                                    }
                                }
                            }
                        }
                    }
                    arrayList = null;
                    c13226k = new C13226k(this.f48464a, c10868i0);
                    this.f48466c.f48495j2 = c13226k;
                    c13226k.m22693c(i11, i12, i13, z9, this.f48466c, this.f48467d);
                    this.f48466c.f48495j2 = null;
                    c8055d = this.f48466c.f48487a.f43219s2;
                    synchronized (c8055d) {
                        ((LinkedHashSet) c8055d.f34114a).remove(c10868i0);
                        if (this.f48464a.m18063b(this.f48465b, this.f48466c, arrayList, true)) {
                            c13226k2 = this.f48466c.f48481M;
                            AbstractC6405j.m14275c(c13226k2);
                            this.f48473j = c10868i0;
                            Socket socket4 = c13226k.f48500d;
                            AbstractC6405j.m14275c(socket4);
                            AbstractC11571b.m20825e(socket4);
                            this.f48467d.getClass();
                        } else {
                            synchronized (c13226k) {
                                C8818a c8818a4 = this.f48464a;
                                c8818a4.getClass();
                                byte[] bArr5 = AbstractC11571b.f44690a;
                                ((ConcurrentLinkedQueue) c8818a4.f36771d).add(c13226k);
                                ((C12900b) c8818a4.f36769b).m22386c((C3608q) c8818a4.f36770c, 0L);
                                this.f48466c.m22682b(c13226k);
                                this.f48467d.getClass();
                                c13226k2 = c13226k;
                            }
                        }
                    }
                }
            }
            if (c13226k2.m22698i(z11)) {
                return c13226k2;
            }
            c13226k2.m22700k();
            if (this.f48473j == null) {
                C0099k c0099k4 = this.f48468e;
                if (c0099k4 != null ? c0099k4.m326w() : true) {
                    continue;
                } else {
                    C10881t c10881t2 = this.f48469f;
                    if (!(c10881t2 != null ? c10881t2.m20268c() : true)) {
                        throw new IOException("exhausted all routes");
                    }
                }
            }
        }
        throw new IOException("Canceled");
    }

    /* JADX INFO: renamed from: b */
    public final boolean m22679b(C10882u url) {
        AbstractC6405j.m14278f(url, "url");
        C10882u c10882u = this.f48465b.f43188h;
        return url.f43335e == c10882u.f43335e && AbstractC6405j.m14274b(url.f43334d, c10882u.f43334d);
    }

    /* JADX INFO: renamed from: c */
    public final void m22680c(IOException e2) {
        AbstractC6405j.m14278f(e2, "e");
        this.f48473j = null;
        if ((e2 instanceof C3598g0) && ((C3598g0) e2).f19472a == EnumC3589c.REFUSED_STREAM) {
            this.f48470g++;
        } else if (e2 instanceof C3585a) {
            this.f48471h++;
        } else {
            this.f48472i++;
        }
    }
}
