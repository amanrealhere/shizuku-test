package p406qv;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p226ix.C5897c;
import p432rv.EnumC9187c;
import p432rv.InterfaceC9182a0;
import p432rv.InterfaceC9190d;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9209l;
import p488uv.C10464w;
import p522w9.AbstractC11190md;
import p565xw.AbstractC12138e;

/* JADX INFO: renamed from: qv.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C8710f implements Function1 {

    /* JADX INFO: renamed from: b */
    public static final C8710f f36553b = new C8710f();

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36554a = 0;

    public /* synthetic */ C8710f() {
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z9 = false;
        switch (this.f36554a) {
            case 0:
                InterfaceC9182a0 module = (InterfaceC9182a0) obj;
                C8709e c8709e = C8711g.f36555d;
                AbstractC6405j.m14278f(module, "module");
                List list = (List) AbstractC11190md.m20489a(((C10464w) module.mo16221E(C8711g.f36557f)).f41861f, C10464w.f41857L[0]);
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (obj2 instanceof C5897c) {
                        arrayList.add(obj2);
                    }
                }
                return (C5897c) AbstractC7332o.m15720H(arrayList);
            default:
                InterfaceC9190d interfaceC9190d = (InterfaceC9190d) obj;
                if (interfaceC9190d.mo16238f() == EnumC9187c.DECLARATION) {
                    InterfaceC9209l interfaceC9209lMo14041j = interfaceC9190d.mo14041j();
                    AbstractC6405j.m14276d(interfaceC9209lMo14041j, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    String str = C8708d.f36538a;
                    if (C8708d.f36547j.containsKey(AbstractC12138e.m21572g((InterfaceC9196f) interfaceC9209lMo14041j))) {
                        z9 = true;
                    }
                }
                return Boolean.valueOf(z9);
        }
    }

    public C8710f(C8720p c8720p) {
    }
}
