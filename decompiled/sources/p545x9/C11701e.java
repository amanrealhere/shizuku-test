package p545x9;

import java.util.Map;
import p476uc.C10367b;
import p476uc.InterfaceC10369d;
import p476uc.InterfaceC10370e;

/* JADX INFO: renamed from: x9.e */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C11701e implements InterfaceC10369d {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ C11701e f45195b = new C11701e(0);

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ C11701e f45196c = new C11701e(1);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45197a;

    public /* synthetic */ C11701e(int i11) {
        this.f45197a = i11;
    }

    @Override // p476uc.InterfaceC10366a
    /* JADX INFO: renamed from: a */
    public final void mo17302a(Object obj, Object obj2) {
        switch (this.f45197a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                InterfaceC10370e interfaceC10370e = (InterfaceC10370e) obj2;
                interfaceC10370e.mo19399a(C11713f.f45211g, entry.getKey());
                interfaceC10370e.mo19399a(C11713f.f45212h, entry.getValue());
                return;
            default:
                throw new C10367b("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
