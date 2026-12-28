package p259k9;

import a10.C0009b;
import android.os.Looper;
import androidx.fragment.app.C0468m0;
import ca.AbstractC1611i;
import ca.C1610h;
import ca.C1612j;
import ca.C1615m;
import ca.ExecutorC1614l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import p004a3.C0080h;
import p010a9.C0179d;
import p011aa.C0186b;
import p042c2.C1422d1;
import p088d9.C3973c;
import p115e8.C4208e;
import p116e9.AbstractC4214f;
import p116e9.InterfaceC4218j;
import p143f9.C4671d;
import p143f9.C4674g;
import p143f9.C4675h;
import p143f9.C4678k;
import p143f9.C4679l;
import p143f9.C4689v;
import p143f9.C4690w;
import p143f9.C4693z;
import p172g9.AbstractC5116s;
import p238j9.C6118b;
import p238j9.C6120d;
import p238j9.InterfaceC6117a;
import p321nd.C7539a;
import p403qr.C8642l;
import p419r9.AbstractC8927d;
import p419r9.HandlerC8928e;
import tm.C9809a;

/* JADX INFO: renamed from: k9.j */
/* JADX INFO: loaded from: classes.dex */
public final class C6337j extends AbstractC4214f {

    /* JADX INFO: renamed from: j */
    public static final C0080h f27963j = new C0080h("ModuleInstall.API", new C0186b(3), new C7539a(4));

    /* JADX INFO: renamed from: d */
    public final C1615m m14188d(InterfaceC4218j... interfaceC4218jArr) {
        AbstractC5116s.m12591a("Please provide at least one OptionalModuleApi.", interfaceC4218jArr.length > 0);
        for (InterfaceC4218j interfaceC4218j : interfaceC4218jArr) {
            AbstractC5116s.m12596f(interfaceC4218j, "Requested API must not be null.");
        }
        C6328a c6328aM14185a = C6328a.m14185a(Arrays.asList(interfaceC4218jArr), false);
        if (c6328aM14185a.f27950a.isEmpty()) {
            C6118b c6118b = new C6118b(0, true);
            C1615m c1615m = new C1615m();
            c1615m.m3463h(c6118b);
            return c1615m;
        }
        C4678k c4678k = new C4678k(0);
        c4678k.f22892b = new C3973c[]{AbstractC8927d.f37131c};
        c4678k.f22894d = 27301;
        c4678k.f22893c = false;
        c4678k.f22895e = new C8642l(this, c6328aM14185a);
        return m11682c(0, c4678k.m12126a());
    }

    /* JADX INFO: renamed from: e */
    public final C1615m m14189e(C4679l c4679l) {
        C3973c c3973c = AbstractC8927d.f37131c;
        C6328a c6328aM14185a = C6328a.m14185a((ArrayList) c4679l.f22897b, true);
        InterfaceC6117a interfaceC6117a = (InterfaceC6117a) c4679l.f22898c;
        if (c6328aM14185a.f27950a.isEmpty()) {
            C6120d c6120d = new C6120d(0, false);
            C1615m c1615m = new C1615m();
            c1615m.m3463h(c6120d);
            return c1615m;
        }
        if (interfaceC6117a == null) {
            C4678k c4678k = new C4678k(0);
            c4678k.f22892b = new C3973c[]{c3973c};
            c4678k.f22893c = true;
            c4678k.f22894d = 27304;
            c4678k.f22895e = new C9809a(this, c6328aM14185a);
            return m11682c(0, c4678k.m12126a());
        }
        String simpleName = InterfaceC6117a.class.getSimpleName();
        Looper looper = this.f21335f;
        AbstractC5116s.m12596f(looper, "Looper must not be null");
        C4675h c4675h = new C4675h(looper, interfaceC6117a, simpleName);
        BinderC6330c binderC6330c = new BinderC6330c(c4675h);
        AtomicReference atomicReference = new AtomicReference();
        C0179d c0179d = new C0179d(this, atomicReference, interfaceC6117a, c6328aM14185a, binderC6330c, 9);
        C4208e c4208e = new C4208e(this, binderC6330c);
        C1422d1 c1422d1 = new C1422d1();
        c1422d1.f5705e = c4675h;
        c1422d1.f5706f = new C3973c[]{c3973c};
        c1422d1.f5702b = true;
        c1422d1.f5703c = c0179d;
        c1422d1.f5704d = c4208e;
        c1422d1.f5701a = 27305;
        AbstractC5116s.m12591a("Must set holder", ((C4675h) c1422d1.f5705e) != null);
        C4674g c4674g = (C4674g) ((C4675h) c1422d1.f5705e).f22890c;
        AbstractC5116s.m12596f(c4674g, "Key must not be null");
        C4675h c4675h2 = (C4675h) c1422d1.f5705e;
        C3973c[] c3973cArr = (C3973c[]) c1422d1.f5706f;
        boolean z9 = c1422d1.f5702b;
        int i11 = c1422d1.f5701a;
        C0468m0 c0468m0 = new C0468m0(c1422d1, c4675h2, c3973cArr, z9, i11);
        C4208e c4208e2 = new C4208e(10, c1422d1, c4674g);
        AbstractC5116s.m12596f((C4674g) c4675h2.f22890c, "Listener has already been released.");
        C4671d c4671d = this.f21338i;
        c4671d.getClass();
        C1610h c1610h = new C1610h();
        c4671d.m12122e(c1610h, i11, this);
        C4689v c4689v = new C4689v(new C4693z(new C4690w(c0468m0, c4208e2), c1610h), c4671d.f22880i.get(), this);
        HandlerC8928e handlerC8928e = c4671d.f22884m;
        handlerC8928e.sendMessage(handlerC8928e.obtainMessage(8, c4689v));
        C1615m c1615m2 = c1610h.f6535a;
        C0009b c0009b = new C0009b(21, atomicReference);
        c1615m2.getClass();
        ExecutorC1614l executorC1614l = AbstractC1611i.f6536a;
        C1615m c1615m3 = new C1615m();
        c1615m2.f6546b.m13933m(new C1612j(executorC1614l, c0009b, c1615m3));
        c1615m2.m3467l();
        return c1615m3;
    }
}
