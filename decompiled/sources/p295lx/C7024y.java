package p295lx;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mx.C7398f;
import p130ex.InterfaceC4354o;

/* JADX INFO: renamed from: lx.y */
/* JADX INFO: loaded from: classes2.dex */
public final class C7024y implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30120a = 1;

    /* JADX INFO: renamed from: b */
    public final InterfaceC7001m0 f30121b;

    /* JADX INFO: renamed from: c */
    public final List f30122c;

    public C7024y(InterfaceC4354o interfaceC4354o, List list, C6993i0 c6993i0, InterfaceC7001m0 interfaceC7001m0, boolean z9) {
        this.f30121b = interfaceC7001m0;
        this.f30122c = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C7398f refiner = (C7398f) obj;
        switch (this.f30120a) {
            case 0:
                AbstractC6405j.m14278f(refiner, "refiner");
                this.f30121b.mo13435f();
                break;
            default:
                AbstractC6405j.m14278f(refiner, "kotlinTypeRefiner");
                this.f30121b.mo13435f();
                break;
        }
        return null;
    }

    public C7024y(List list, C6993i0 c6993i0, InterfaceC7001m0 interfaceC7001m0, boolean z9) {
        this.f30121b = interfaceC7001m0;
        this.f30122c = list;
    }
}
