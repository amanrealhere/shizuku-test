package p461tq;

import androidx.room.C0656l;
import java.lang.reflect.Proxy;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p005a4.ExecutorC0103o;
import p127eq.AbstractC4292d;
import p20.C8114d;
import p302m4.C7151c;
import p447sq.C9481a;
import p504vm.C10762a;
import p513vy.C10852a0;
import p513vy.C10881t;
import p513vy.C10882u;
import p566xx.AbstractC12165o;
import p610zc.C13107k;
import r50.AbstractC8867i0;
import r50.C8850a;
import r50.C8852b;
import r50.C8881p0;
import s50.C9412a;
import t00.C9699a;

/* JADX INFO: renamed from: tq.l0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9847l0 {

    /* JADX INFO: renamed from: a */
    public C9819a1 f40377a;

    /* JADX INFO: renamed from: b */
    public C9852o f40378b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC9846l f40379c;

    /* JADX INFO: renamed from: d */
    public final C8114d f40380d;

    /* JADX INFO: renamed from: e */
    public final C7151c f40381e;

    /* JADX INFO: renamed from: f */
    public final C9699a f40382f = new C9699a((byte) 0, 1);

    public C9847l0(C9819a1 c9819a1, C7151c c7151c, C9848m c9848m, C9852o c9852o) {
        this.f40377a = c9819a1;
        this.f40378b = c9852o;
        C10852a0 client = (C10852a0) AbstractC4292d.f21551d.getValue();
        AbstractC6405j.m14278f(client, "client");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        C10881t c10881t = new C10881t();
        c10881t.m20269d(null, "https://tiled-log.invalid/");
        C10882u c10882uM20266a = c10881t.m20266a();
        ArrayList arrayList3 = c10882uM20266a.f43336f;
        if (!"".equals(arrayList3.get(arrayList3.size() - 1))) {
            throw new IllegalArgumentException("baseUrl must end in /: " + c10882uM20266a);
        }
        C13107k c13107k = AbstractC4292d.f21548a;
        if (c13107k == null) {
            throw new NullPointerException("gson == null");
        }
        arrayList.add(new C9412a(c13107k));
        ExecutorC0103o executorC0103o = AbstractC8867i0.f36958a;
        C8850a c8850a = AbstractC8867i0.f36960c;
        ArrayList arrayList4 = new ArrayList(arrayList2);
        List listMo18129a = c8850a.mo18129a(executorC0103o);
        arrayList4.addAll(listMo18129a);
        List listMo18130b = c8850a.mo18130b();
        ArrayList arrayList5 = new ArrayList(arrayList.size() + 1 + listMo18130b.size());
        arrayList5.add(new C8852b(0));
        arrayList5.addAll(arrayList);
        arrayList5.addAll(listMo18130b);
        List listUnmodifiableList = Collections.unmodifiableList(arrayList5);
        List listUnmodifiableList2 = Collections.unmodifiableList(arrayList4);
        listMo18129a.size();
        C10762a c10762a = new C10762a(client, c10882uM20266a, listUnmodifiableList, listUnmodifiableList2, executorC0103o);
        if (!InterfaceC9846l.class.isInterface()) {
            throw new IllegalArgumentException("API declarations must be interfaces.");
        }
        ArrayDeque arrayDeque = new ArrayDeque(1);
        arrayDeque.add(InterfaceC9846l.class);
        while (!arrayDeque.isEmpty()) {
            Class cls = (Class) arrayDeque.removeFirst();
            if (cls.getTypeParameters().length != 0) {
                StringBuilder sb2 = new StringBuilder("Type parameters are unsupported on ");
                sb2.append(cls.getName());
                if (cls != InterfaceC9846l.class) {
                    sb2.append(" which is an interface of ");
                    sb2.append(InterfaceC9846l.class.getName());
                }
                throw new IllegalArgumentException(sb2.toString());
            }
            Collections.addAll(arrayDeque, cls.getInterfaces());
        }
        this.f40379c = (InterfaceC9846l) Proxy.newProxyInstance(InterfaceC9846l.class.getClassLoader(), new Class[]{InterfaceC9846l.class}, new C8881p0(c10762a));
        this.f40380d = new C8114d(12, c9848m);
        this.f40381e = c7151c;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m19070a(String oldNoteUtf8, String newNoteUtf8, C9481a hasher) {
        AbstractC6405j.m14278f(oldNoteUtf8, "oldNoteUtf8");
        AbstractC6405j.m14278f(newNoteUtf8, "newNoteUtf8");
        AbstractC6405j.m14278f(hasher, "hasher");
        AbstractC9875z0.m19094m(oldNoteUtf8, newNoteUtf8, this.f40378b, m19074e(), new C0656l(1, this, C9847l0.class, "fetchBytes", "fetchBytes(Ljava/lang/String;)[B", 0, 18), hasher, this.f40377a.f40284c);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized byte[] m19071b(String url) throws Throwable {
        try {
            try {
                AbstractC6405j.m14278f(url, "url");
                return this.f40380d.m17197n(url, new C0656l(1, this, C9847l0.class, "fetchBytesFromNetwork", "fetchBytesFromNetwork(Ljava/lang/String;)[B", 0, 17));
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized String m19072c() {
        byte[] bArrM19071b;
        Charset UTF_8;
        bArrM19071b = m19071b(m19074e() + "/checkpoint");
        UTF_8 = StandardCharsets.UTF_8;
        AbstractC6405j.m14277e(UTF_8, "UTF_8");
        return new String(bArrM19071b, UTF_8);
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m19073d(String str) {
        AbstractC9875z0.m19092k(str, this.f40378b, this.f40377a.f40284c);
    }

    /* JADX INFO: renamed from: e */
    public final String m19074e() {
        return AbstractC12165o.m21670Y(this.f40377a.f40282a, '/');
    }
}
