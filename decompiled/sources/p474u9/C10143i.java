package p474u9;

import java.util.Map;
import p476uc.C10367b;
import p476uc.InterfaceC10369d;
import p476uc.InterfaceC10370e;

/* JADX INFO: renamed from: u9.i */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C10143i implements InterfaceC10369d {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ C10143i f41203b = new C10143i(0);

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ C10143i f41204c = new C10143i(1);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f41205a;

    public /* synthetic */ C10143i(int i11) {
        this.f41205a = i11;
    }

    @Override // p476uc.InterfaceC10366a
    /* JADX INFO: renamed from: a */
    public final void mo17302a(Object obj, Object obj2) {
        switch (this.f41205a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                InterfaceC10370e interfaceC10370e = (InterfaceC10370e) obj2;
                interfaceC10370e.mo19399a(C10154j.f41215g, entry.getKey());
                interfaceC10370e.mo19399a(C10154j.f41216h, entry.getValue());
                return;
            default:
                throw new C10367b("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
