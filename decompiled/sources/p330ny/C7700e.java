package p330ny;

import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p434ry.C9325p1;
import p545x9.AbstractC11756i6;
import py.C8348a;
import py.C8356i;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: ny.e */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C7700e implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f32179a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7701f f32180b;

    public /* synthetic */ C7700e(C7701f c7701f, int i11) {
        this.f32179a = i11;
        this.f32180b = c7701f;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C8348a buildSerialDescriptor = (C8348a) obj;
        switch (this.f32179a) {
            case 0:
                AbstractC6405j.m14278f(buildSerialDescriptor, "$this$buildSerialDescriptor");
                C8348a.m17471a(buildSerialDescriptor, "type", C9325p1.f38325b);
                StringBuilder sb2 = new StringBuilder("kotlinx.serialization.Sealed<");
                C7701f c7701f = this.f32180b;
                sb2.append(c7701f.f32181a.mo14268k());
                sb2.append('>');
                C7700e c7700e = new C7700e(c7701f, 1);
                C8348a.m17471a(buildSerialDescriptor, "value", AbstractC11756i6.m21068b(sb2.toString(), C8356i.f35405b, new InterfaceC8354g[0], c7700e));
                List list = c7701f.f32182b;
                AbstractC6405j.m14278f(list, "<set-?>");
                buildSerialDescriptor.f35373b = list;
                break;
            default:
                AbstractC6405j.m14278f(buildSerialDescriptor, "$this$buildSerialDescriptor");
                for (Map.Entry entry : this.f32180b.f32185e.entrySet()) {
                    C8348a.m17471a(buildSerialDescriptor, (String) entry.getKey(), ((InterfaceC7696a) entry.getValue()).getDescriptor());
                }
                break;
        }
        return Unit.f28134a;
    }
}
