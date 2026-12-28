package p389q8;

import java.util.HashMap;
import p005a4.RunnableC0104p;
import p306m8.C7238b;
import p319n8.C7513a;
import p319n8.C7514b;
import p319n8.EnumC7515c;
import p319n8.InterfaceC7516d;
import p473u8.C10052a;
import p473u8.InterfaceC10054c;
import p504vm.C10762a;

/* JADX INFO: renamed from: q8.h */
/* JADX INFO: loaded from: classes.dex */
public final class C8547h {

    /* JADX INFO: renamed from: a */
    public final C8541b f36140a;

    /* JADX INFO: renamed from: b */
    public final C7514b f36141b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC7516d f36142c;

    /* JADX INFO: renamed from: d */
    public final C8548i f36143d;

    public C8547h(C8541b c8541b, C7514b c7514b, InterfaceC7516d interfaceC7516d, C8548i c8548i) {
        this.f36140a = c8541b;
        this.f36141b = c7514b;
        this.f36142c = interfaceC7516d;
        this.f36143d = c8548i;
    }

    /* JADX INFO: renamed from: a */
    public final void m17637a(C7513a c7513a) {
        C8548i c8548i = this.f36143d;
        InterfaceC10054c interfaceC10054c = c8548i.f36147c;
        EnumC7515c enumC7515c = c7513a.f31381b;
        C7238b c7238bM17636a = C8541b.m17636a();
        C8541b c8541b = this.f36140a;
        String str = c8541b.f36128a;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        c7238bM17636a.f30697b = str;
        if (enumC7515c == null) {
            throw new NullPointerException("Null priority");
        }
        c7238bM17636a.f30699d = enumC7515c;
        c7238bM17636a.f30698c = c8541b.f36129b;
        C8541b c8541bM15557i = c7238bM17636a.m15557i();
        C10762a c10762a = new C10762a(6);
        c10762a.f42939s = new HashMap();
        c10762a.f42937e = Long.valueOf(c8548i.f36145a.mo12872a());
        c10762a.f42938f = Long.valueOf(c8548i.f36146b.mo12872a());
        c10762a.f42934b = "FIREBASE_ML_SDK";
        c10762a.f42936d = new C8544e(this.f36141b, (byte[]) this.f36142c.apply(c7513a.f31380a));
        c10762a.f42935c = null;
        C10052a c10052a = (C10052a) interfaceC10054c;
        c10052a.f41096b.execute(new RunnableC0104p(c10052a, c8541bM15557i, c10762a.m20103x(), 8));
    }
}
