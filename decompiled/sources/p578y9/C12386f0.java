package p578y9;

import java.util.Map;
import p476uc.C10367b;
import p476uc.InterfaceC10369d;
import p476uc.InterfaceC10370e;

/* JADX INFO: renamed from: y9.f0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C12386f0 implements InterfaceC10369d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f46670a;

    @Override // p476uc.InterfaceC10366a
    /* JADX INFO: renamed from: a */
    public final void mo17302a(Object obj, Object obj2) {
        switch (this.f46670a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                InterfaceC10370e interfaceC10370e = (InterfaceC10370e) obj2;
                interfaceC10370e.mo19399a(C12404g0.f46683g, entry.getKey());
                interfaceC10370e.mo19399a(C12404g0.f46684h, entry.getValue());
                return;
            default:
                throw new C10367b("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
