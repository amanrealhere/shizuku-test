package p403qr;

import gt.C5165g;
import io.grpc.ClientInterceptor;
import io.grpc.Metadata;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.concurrent.ScheduledExecutorService;
import p081d2.C3735d0;
import p306m8.C7238b;
import p316n5.C7480a;
import p578y9.AbstractC12580pf;
import p609zb.InterfaceC13084k;
import q00.C8473c;

/* JADX INFO: renamed from: qr.d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8618d {

    /* JADX INFO: renamed from: a */
    public static final C5165g f36335a;

    /* JADX INFO: renamed from: b */
    public static final C5165g f36336b;

    /* JADX INFO: renamed from: c */
    public static final C5165g f36337c;

    /* JADX INFO: renamed from: d */
    public static final C5165g f36338d;

    /* JADX INFO: renamed from: e */
    public static final C8473c f36339e;

    /* JADX INFO: renamed from: f */
    public static final C8473c f36340f;

    /* JADX INFO: renamed from: g */
    public static final C5165g f36341g;

    /* JADX INFO: renamed from: h */
    public static final C5165g f36342h;

    /* JADX INFO: renamed from: i */
    public static final C5165g f36343i;

    static {
        int i11 = 2;
        f36335a = new C5165g("io.grpc.Grpc.TRANSPORT_ATTR_REMOTE_ADDR", i11);
        f36336b = new C5165g("io.grpc.Grpc.TRANSPORT_ATTR_LOCAL_ADDR", i11);
        f36337c = new C5165g("io.grpc.Grpc.TRANSPORT_ATTR_SSL_SESSION", i11);
        f36338d = new C5165g("internal:health-checking-config", i11);
        int i12 = 10;
        f36339e = new C8473c(i12, "internal:health-check-consumer-listener", null);
        f36340f = new C8473c(i12, "internal:disable-subchannel-reconnect", Boolean.FALSE);
        int i13 = 2;
        f36341g = new C5165g("internal:has-health-check-producer-listener", i13);
        f36342h = new C5165g("io.grpc.IS_PETIOLE_POLICY", i13);
        f36343i = new C5165g("io.grpc.NameResolver.ATTR_BACKEND_SERVICE", i13);
    }

    /* JADX INFO: renamed from: s */
    public static AbstractC8618d m17696s(AbstractC8618d abstractC8618d, List list) {
        AbstractC12580pf.m22112i(abstractC8618d, "channel");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            abstractC8618d = new C8621e(abstractC8618d, (ClientInterceptor) it.next());
        }
        return abstractC8618d;
    }

    /* JADX INFO: renamed from: t */
    public static List m17697t(Class cls, Iterator it, InterfaceC13084k interfaceC13084k, InterfaceC8662r1 interfaceC8662r1) {
        if (!(it instanceof ListIterator)) {
            try {
                Class.forName("android.app.Application", false, cls.getClassLoader());
                Iterable<Class> iterable = (Iterable) interfaceC13084k.get();
                ArrayList arrayList = new ArrayList();
                for (Class cls2 : iterable) {
                    Object objNewInstance = null;
                    try {
                        objNewInstance = cls2.asSubclass(cls).getConstructor(null).newInstance(null);
                    } catch (ClassCastException unused) {
                    } catch (Throwable th2) {
                        throw new ServiceConfigurationError(String.format("Provider %s could not be instantiated %s", cls2.getName(), th2), th2);
                    }
                    if (objNewInstance != null) {
                        arrayList.add(objNewInstance);
                    }
                }
                it = arrayList.iterator();
            } catch (Exception unused2) {
                if (!it.hasNext()) {
                    it = ServiceLoader.load(cls).iterator();
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        while (it.hasNext()) {
            Object next = it.next();
            if (interfaceC8662r1.mo17769d(next)) {
                arrayList2.add(next);
            }
        }
        Collections.sort(arrayList2, Collections.reverseOrder(new C3735d0(3, interfaceC8662r1)));
        return Collections.unmodifiableList(arrayList2);
    }

    /* JADX INFO: renamed from: A */
    public abstract void mo12318A(Object obj);

    /* JADX INFO: renamed from: B */
    public void mo12319B() {
    }

    /* JADX INFO: renamed from: C */
    public abstract C8668t1 mo17698C(C8638j1 c8638j1);

    /* JADX INFO: renamed from: D */
    public abstract void mo17699D();

    /* JADX INFO: renamed from: E */
    public abstract void mo17700E();

    /* JADX INFO: renamed from: F */
    public abstract void mo12612F(int i11);

    /* JADX INFO: renamed from: G */
    public void mo17701G() {
    }

    /* JADX INFO: renamed from: H */
    public abstract void mo12613H(Object obj);

    /* JADX INFO: renamed from: I */
    public abstract void mo17702I();

    /* JADX INFO: renamed from: J */
    public abstract void mo17703J(AbstractC8618d abstractC8618d);

    /* JADX INFO: renamed from: K */
    public abstract void mo12322K(AbstractC8618d abstractC8618d, Metadata metadata);

    /* JADX INFO: renamed from: L */
    public abstract void mo17704L(InterfaceC8655p0 interfaceC8655p0);

    /* JADX INFO: renamed from: M */
    public abstract void mo17705M(List list);

    /* JADX INFO: renamed from: N */
    public abstract void mo17706N(EnumC8645m enumC8645m, AbstractC8652o0 abstractC8652o0);

    /* JADX INFO: renamed from: f */
    public abstract C8668t1 mo17707f(C8649n0 c8649n0);

    /* JADX INFO: renamed from: g */
    public abstract String mo15617g();

    public abstract C8606a getAttributes();

    /* JADX INFO: renamed from: h */
    public abstract void mo12614h(String str, Throwable th2);

    /* JADX INFO: renamed from: i */
    public abstract AbstractC8618d mo17708i(C7238b c7238b);

    /* JADX WARN: Code duplicated, block: B:7:0x000f  */
    /* JADX INFO: renamed from: j */
    public C8672v m17709j() {
        boolean z9;
        List listMo17710k = mo17710k();
        if (listMo17710k != null) {
            z9 = listMo17710k.size() == 1;
        }
        AbstractC12580pf.m22116m("%s does not have exactly one group", listMo17710k, z9);
        return (C8672v) listMo17710k.get(0);
    }

    /* JADX INFO: renamed from: k */
    public abstract List mo17710k();

    /* JADX INFO: renamed from: l */
    public abstract AbstractC8618d mo17711l();

    /* JADX INFO: renamed from: m */
    public abstract Object mo17712m();

    /* JADX INFO: renamed from: n */
    public abstract ScheduledExecutorService mo17713n();

    /* JADX INFO: renamed from: o */
    public abstract String mo17714o();

    /* JADX INFO: renamed from: p */
    public abstract ExecutorC8686z1 mo17715p();

    /* JADX INFO: renamed from: q */
    public abstract void mo12615q();

    /* JADX INFO: renamed from: r */
    public abstract void mo17716r(C8668t1 c8668t1);

    /* JADX INFO: renamed from: u */
    public abstract void mo17717u(EnumC8614c enumC8614c, String str);

    /* JADX INFO: renamed from: v */
    public abstract void mo17718v(EnumC8614c enumC8614c, String str, Object... objArr);

    /* JADX INFO: renamed from: w */
    public abstract AbstractC8618d mo15618w(C7480a c7480a, C8610b c8610b);

    /* JADX INFO: renamed from: x */
    public abstract AbstractC8618d mo13235x(AbstractC8618d abstractC8618d);

    /* JADX INFO: renamed from: y */
    public abstract void mo12320y(C8668t1 c8668t1, Metadata metadata);

    /* JADX INFO: renamed from: z */
    public abstract void mo12321z(Metadata metadata);
}
