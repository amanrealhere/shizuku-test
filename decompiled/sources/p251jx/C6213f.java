package p251jx;

import java.util.Collection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import mx.C7398f;
import p130ex.C4345f;
import p130ex.C4351l;
import p130ex.InterfaceC4354o;
import p295lx.AbstractC6988g;
import p622zv.EnumC13187c;

/* JADX INFO: renamed from: jx.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C6213f implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f27570a;

    /* JADX INFO: renamed from: b */
    public final C6215h f27571b;

    public /* synthetic */ C6213f(C6215h c6215h, int i11) {
        this.f27570a = i11;
        this.f27571b = c6215h;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f27570a) {
            case 0:
                C4345f c4345f = C4345f.f21695m;
                InterfaceC4354o.f21721a.getClass();
                return this.f27571b.m14047i(c4345f, C4351l.f21714b, EnumC13187c.WHEN_GET_ALL_DESCRIPTORS);
            default:
                C6215h c6215h = this.f27571b;
                C7398f c7398f = c6215h.f27574g;
                C6216i classDescriptor = c6215h.f27577j;
                c7398f.getClass();
                AbstractC6405j.m14278f(classDescriptor, "classDescriptor");
                Collection collectionMo15193g = ((AbstractC6988g) classDescriptor.mo13451s()).mo15193g();
                AbstractC6405j.m14277e(collectionMo15193g, "getSupertypes(...)");
                return collectionMo15193g;
        }
    }
}
