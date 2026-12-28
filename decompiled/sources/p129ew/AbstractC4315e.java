package p129ew;

import kotlin.jvm.internal.AbstractC6405j;
import p038bx.AbstractC1226e;
import p432rv.InterfaceC9227u;
import p488uv.AbstractC10447m;
import p489uw.C10473f;

/* JADX INFO: renamed from: ew.e */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4315e extends AbstractC4320g0 {

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ int f21592l = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final InterfaceC9227u m11780a(InterfaceC9227u functionDescriptor) {
        AbstractC6405j.m14278f(functionDescriptor, "functionDescriptor");
        C10473f name = ((AbstractC10447m) functionDescriptor).getName();
        AbstractC6405j.m14277e(name, "getName(...)");
        if (m11781b(name)) {
            return (InterfaceC9227u) AbstractC1226e.m2941b(functionDescriptor, C4313d.f21585b);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m11781b(C10473f c10473f) {
        AbstractC6405j.m14278f(c10473f, "<this>");
        return AbstractC4320g0.f21601e.contains(c10473f);
    }
}
