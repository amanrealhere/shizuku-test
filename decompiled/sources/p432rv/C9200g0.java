package p432rv;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p489uw.C10470c;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: rv.g0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9200g0 implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f38071a;

    /* JADX INFO: renamed from: b */
    public final C10470c f38072b;

    public /* synthetic */ C9200g0(C10470c c10470c, int i11) {
        this.f38071a = i11;
        this.f38072b = c10470c;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f38071a) {
            case 0:
                C10470c it = (C10470c) obj;
                AbstractC6405j.m14278f(it, "it");
                return Boolean.valueOf(!it.f41884a.m19765c() && it.m19761b().equals(this.f38072b));
            default:
                InterfaceC9542h it2 = (InterfaceC9542h) obj;
                AbstractC6405j.m14278f(it2, "it");
                return it2.mo13019u(this.f38072b);
        }
    }
}
