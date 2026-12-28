package lv;

import a10.C0009b;
import aq.C0726b0;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6859h;
import mu.AbstractC7329l;
import mu.AbstractC7333p;
import mu.C7339v;
import mw.C7376d;
import mx.C7402j;
import mx.C7404l;
import mx.InterfaceC7403k;
import p010a9.C0178c;
import p016an.C0275a;
import p106dy.C4075x;
import p129ew.AbstractC4331r;
import p129ew.C4309b;
import p129ew.C4325l;
import p129ew.C4332s;
import p129ew.C4334u;
import p129ew.EnumC4310b0;
import p143f9.C4679l;
import p158fw.C4902h;
import p201hw.C5480a;
import p201hw.C5481b;
import p201hw.C5483d;
import p202hx.C5500k;
import p202hx.C5501l;
import p226ix.C5895a;
import p263kd.C6359a;
import p271kx.C6452l;
import p271kx.C6455o;
import p271kx.InterfaceC6454n;
import p295lx.C6998l;
import p328nw.C7667f;
import p328nw.C7668g;
import p358ov.AbstractC8039i;
import p358ov.C8043m;
import p358ov.C8045o;
import p359ow.C8055d;
import p378pv.C8273a;
import p403qr.C8642l;
import p406qv.C8711g;
import p406qv.C8715k;
import p406qv.C8720p;
import p406qv.C8722r;
import p406qv.EnumC8712h;
import p432rv.C9218p0;
import p455t6.C9752e;
import p488uv.C10445l;
import p488uv.C10467z;
import p489uw.C10473f;
import p499v8.C10725d;
import p504vm.C10762a;
import p532wv.C11526d;
import p532wv.C11527e;
import p564xv.AbstractC12109d;
import p622zv.C13186b;
import rw.C9243e;
import tv.C9888a;
import tv.InterfaceC9889b;
import tv.InterfaceC9891d;
import tw.C9900h;

/* JADX INFO: renamed from: lv.b2 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6885b2 {

    /* JADX INFO: renamed from: a */
    public static final ConcurrentHashMap f29875a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public static final C11527e m15057a(Class cls) {
        InterfaceC9889b interfaceC9889bM17868J;
        InterfaceC9891d interfaceC9891dM17868J;
        C5501l c5501l = C5501l.f25304e;
        AbstractC6405j.m14278f(cls, "<this>");
        ClassLoader classLoaderM21545d = AbstractC12109d.m21545d(cls);
        C6921k2 c6921k2 = new C6921k2(classLoaderM21545d);
        ConcurrentHashMap concurrentHashMap = f29875a;
        WeakReference weakReference = (WeakReference) concurrentHashMap.get(c6921k2);
        if (weakReference != null) {
            C11527e c11527e = (C11527e) weakReference.get();
            if (c11527e != null) {
                return c11527e;
            }
            concurrentHashMap.remove(c6921k2, weakReference);
        }
        C8055d c8055d = new C8055d(classLoaderM21545d);
        ClassLoader classLoader = Unit.class.getClassLoader();
        AbstractC6405j.m14277e(classLoader, "getClassLoader(...)");
        C8055d c8055d2 = new C8055d(classLoader);
        C9752e c9752e = new C9752e(classLoaderM21545d);
        String moduleName = "runtime module for " + classLoaderM21545d;
        C11526d c11526d = C11526d.f44559a;
        C11526d c11526d2 = C11526d.f44560b;
        AbstractC6405j.m14278f(moduleName, "moduleName");
        C6452l c6452l = new C6452l("DeserializationComponentsForJava.ModuleData");
        C8715k c8715k = new C8715k(c6452l, EnumC8712h.FROM_DEPENDENCIES);
        C10467z c10467z = new C10467z(C10473f.m19775g("<" + moduleName + '>'), c6452l, c8715k, 56);
        InterfaceC6454n interfaceC6454n = c6452l.f28238a;
        interfaceC6454n.lock();
        try {
            if (c8715k.f34016a == null) {
                c8715k.f34016a = c10467z;
                interfaceC6454n.unlock();
                c8715k.f36566f = new C8043m(c10467z, 1);
                C7667f c7667f = new C7667f();
                C0009b c0009b = new C0009b(17, false);
                C0726b0 c0726b0 = new C0726b0(c6452l, c10467z);
                C7668g c7668g = C7668g.f32123b;
                C6859h c6859h = new C6859h(1, 9, 0);
                C4332s c4332s = AbstractC4331r.f21630d;
                C6859h c6859h2 = c4332s.f21633b;
                EnumC4310b0 globalReportLevel = (c6859h2 == null || c6859h2.f29829d - c6859h.f29829d > 0) ? c4332s.f21632a : c4332s.f21634c;
                AbstractC6405j.m14278f(globalReportLevel, "globalReportLevel");
                C0275a c0275a = new C0275a(new C4334u(globalReportLevel, globalReportLevel == EnumC4310b0.WARN ? null : globalReportLevel), new C4075x(2, c6859h));
                C4902h c4902h = C4902h.f23348c;
                C4902h c4902h2 = C4902h.f23346a;
                C6359a c6359a = new C6359a(c6452l);
                C9218p0 c9218p0 = C9218p0.f38096c;
                C8045o c8045o = new C8045o(c10467z, c0726b0);
                C4309b c4309b = new C4309b(c0275a);
                C5481b c5481b = C5481b.f25254a;
                C7376d c7376d = new C7376d();
                InterfaceC7403k.f31033b.getClass();
                C7404l c7404l = C7402j.f31032b;
                C5483d c5483d = new C5483d(new C5480a(c6452l, c9752e, c8055d, c7667f, c4902h, c11526d, c4902h2, c6359a, c11526d2, c0009b, c7668g, c9218p0, C13186b.f48424a, c10467z, c8045o, c4309b, c7376d, C4325l.f21611a, c5481b, c7404l, c0275a, new C7668g()));
                C9243e metadataVersion = C9243e.f38160g;
                AbstractC6405j.m14278f(metadataVersion, "metadataVersion");
                C6455o c6455o = new C6455o(16, c8055d, c7667f);
                C10762a c10762a = new C10762a(c10467z, c0726b0, c6452l, c8055d);
                c10762a.f42939s = metadataVersion;
                List listM15779i = AbstractC7333p.m15779i(C6998l.f30083a);
                AbstractC8039i abstractC8039i = c10467z.f41875e;
                C8715k c8715k2 = abstractC8039i instanceof C8715k ? (C8715k) abstractC8039i : null;
                C7668g c7668g2 = C7668g.f32122a;
                if (c8715k2 == null || (interfaceC9889bM17868J = c8715k2.m17868J()) == null) {
                    interfaceC9889bM17868J = C9888a.f40551b;
                }
                if (c8715k2 == null || (interfaceC9891dM17868J = c8715k2.m17868J()) == null) {
                    interfaceC9891dM17868J = C9888a.f40553d;
                }
                ConcurrentHashMap concurrentHashMap2 = concurrentHashMap;
                C6921k2 c6921k3 = c6921k2;
                C5500k c5500k = new C5500k(c6452l, c10467z, c6455o, c10762a, c5483d, c11526d, c7668g2, C7339v.f30921a, c0726b0, interfaceC9889bM17868J, interfaceC9891dM17868J, C9900h.f40568a, c7404l, new C6359a(c6452l), listM15779i, c5501l);
                c7667f.f32121a = c5500k;
                c0009b.f33b = new C0009b(8, c5483d);
                C8720p additionalClassPartsProvider = c8715k.m17868J();
                C8720p platformDependentDeclarationFilter = c8715k.m17868J();
                C6359a c6359a2 = new C6359a(c6452l);
                AbstractC6405j.m14278f(additionalClassPartsProvider, "additionalClassPartsProvider");
                AbstractC6405j.m14278f(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
                C8722r c8722r = new C8722r(c6452l, c8055d2, c10467z);
                C8642l c8642l = new C8642l(16, c8722r);
                C5895a c5895a = C5895a.f26483m;
                c8722r.f36584c = new C5500k(c6452l, c10467z, c8642l, new C4679l(c10467z, c0726b0, c5895a), c8722r, AbstractC7333p.m15780j(new C8273a(c6452l, c10467z), new C8711g(c6452l, c10467z)), c0726b0, additionalClassPartsProvider, platformDependentDeclarationFilter, c5895a.f24240a, c7404l, c6359a2, SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN);
                c10467z.f41869H = new C0178c(AbstractC7329l.m15681O(new C10467z[]{c10467z}));
                c10467z.f41870L = new C10445l(AbstractC7333p.m15780j(c5483d, c8722r), "CompositeProvider@RuntimeModuleData for " + c10467z);
                C11527e c11527e2 = new C11527e(c5500k, new C10725d(c7667f, c8055d));
                while (true) {
                    C6921k2 c6921k4 = c6921k3;
                    ConcurrentHashMap concurrentHashMap3 = concurrentHashMap2;
                    WeakReference weakReference2 = (WeakReference) concurrentHashMap3.putIfAbsent(c6921k4, new WeakReference(c11527e2));
                    if (weakReference2 == null) {
                        return c11527e2;
                    }
                    C11527e c11527e3 = (C11527e) weakReference2.get();
                    if (c11527e3 != null) {
                        return c11527e3;
                    }
                    concurrentHashMap3.remove(c6921k4, weakReference2);
                    c6921k3 = c6921k4;
                    concurrentHashMap2 = concurrentHashMap3;
                }
            } else {
                try {
                    throw new AssertionError("Built-ins module is already set: " + c8715k.f34016a + " (attempting to reset to " + c10467z + ")");
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
        try {
            c6452l.f28239b.getClass();
            throw th;
        } catch (Throwable th4) {
            interfaceC6454n.unlock();
            throw th4;
        }
    }
}
