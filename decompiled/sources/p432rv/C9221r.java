package p432rv;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p488uv.AbstractC10426b0;
import p489uw.C10469b;

/* JADX INFO: renamed from: rv.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C9221r implements Function1 {

    /* JADX INFO: renamed from: b */
    public static final C9221r f38099b = new C9221r(0);

    /* JADX INFO: renamed from: c */
    public static final C9221r f38100c = new C9221r(1);

    /* JADX INFO: renamed from: d */
    public static final C9221r f38101d = new C9221r(2);

    /* JADX INFO: renamed from: e */
    public static final C9221r f38102e = new C9221r(3);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f38103a;

    public /* synthetic */ C9221r(int i11) {
        this.f38103a = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f38103a) {
            case 0:
                AbstractC6405j.m14278f((C10469b) obj, "it");
                return 0;
            case 1:
                InterfaceC9197f0 it = (InterfaceC9197f0) obj;
                AbstractC6405j.m14278f(it, "it");
                return ((AbstractC10426b0) it).f41696f;
            case 2:
                InterfaceC9209l it2 = (InterfaceC9209l) obj;
                AbstractC6405j.m14278f(it2, "it");
                return Boolean.valueOf(!(it2 instanceof InterfaceC9207k));
            default:
                InterfaceC9209l it3 = (InterfaceC9209l) obj;
                AbstractC6405j.m14278f(it3, "it");
                List typeParameters = ((InterfaceC9184b) it3).getTypeParameters();
                AbstractC6405j.m14277e(typeParameters, "getTypeParameters(...)");
                return AbstractC7332o.m15765x(typeParameters);
        }
    }
}
