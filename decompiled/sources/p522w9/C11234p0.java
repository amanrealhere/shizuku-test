package p522w9;

import java.util.Map;
import p476uc.C10367b;
import p476uc.InterfaceC10369d;
import p476uc.InterfaceC10370e;

/* JADX INFO: renamed from: w9.p0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C11234p0 implements InterfaceC10369d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f44088a;

    @Override // p476uc.InterfaceC10366a
    /* JADX INFO: renamed from: a */
    public final void mo17302a(Object obj, Object obj2) {
        switch (this.f44088a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                InterfaceC10370e interfaceC10370e = (InterfaceC10370e) obj2;
                interfaceC10370e.mo19399a(C11253q0.f44104g, entry.getKey());
                interfaceC10370e.mo19399a(C11253q0.f44105h, entry.getValue());
                return;
            default:
                throw new C10367b("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
