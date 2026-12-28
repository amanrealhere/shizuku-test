package lv;

import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mv.C7347b0;
import mv.C7349c0;
import mv.InterfaceC7353g;
import p021ay.C0875c0;
import p200hv.C5479h;
import p432rv.EnumC9187c;
import p432rv.InterfaceC9190d;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9208k0;
import p432rv.InterfaceC9209l;
import p488uv.C10462u;
import p489uw.C10470c;

/* JADX INFO: renamed from: lv.y0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6962y0 implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30037a;

    /* JADX INFO: renamed from: b */
    public final C6880a1 f30038b;

    public /* synthetic */ C6962y0(C6880a1 c6880a1, int i11) {
        this.f30037a = i11;
        this.f30038b = c6880a1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        C6965z0 c6965z0;
        List listM15752n0;
        C10462u c10462uMo18460D0;
        int i11 = this.f30037a;
        C6880a1 c6880a1 = this.f30038b;
        switch (i11) {
            case 0:
                return AbstractC6917j2.m15088d(c6880a1.m15053f());
            default:
                InterfaceC9208k0 interfaceC9208k0M15053f = c6880a1.m15053f();
                int i12 = c6880a1.f29868b;
                AbstractC6949u abstractC6949u = c6880a1.f29867a;
                if (interfaceC9208k0M15053f instanceof C10462u) {
                    InterfaceC9190d interfaceC9190dMo15100q = abstractC6949u.mo15100q();
                    C10470c c10470c = AbstractC6917j2.f29930a;
                    if (interfaceC9190dMo15100q.mo16232X() != null) {
                        InterfaceC9209l interfaceC9209lMo14041j = interfaceC9190dMo15100q.mo14041j();
                        AbstractC6405j.m14276d(interfaceC9209lMo14041j, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                        c10462uMo18460D0 = ((InterfaceC9196f) interfaceC9209lMo14041j).mo18460D0();
                    } else {
                        c10462uMo18460D0 = null;
                    }
                    if (AbstractC6405j.m14274b(c10462uMo18460D0, interfaceC9208k0M15053f) && abstractC6949u.mo15100q().mo16238f() == EnumC9187c.FAKE_OVERRIDE) {
                        InterfaceC9209l interfaceC9209lMo14041j2 = abstractC6949u.mo15100q().mo14041j();
                        AbstractC6405j.m14276d(interfaceC9209lMo14041j2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                        Class clsM15094j = AbstractC6917j2.m15094j((InterfaceC9196f) interfaceC9209lMo14041j2);
                        if (clsM15094j != null) {
                            return clsM15094j;
                        }
                        throw new C0875c0("Cannot determine receiver Java type of inherited declaration: " + interfaceC9208k0M15053f);
                    }
                }
                InterfaceC7353g interfaceC7353gMo15097m = abstractC6949u.mo15097m();
                if (interfaceC7353gMo15097m instanceof C7349c0) {
                    if (abstractC6949u.mo15101t()) {
                        C7349c0 c7349c0 = (C7349c0) interfaceC7353gMo15097m;
                        C5479h c5479hM15794d = c7349c0.m15794d(i12 + 1);
                        int i13 = c7349c0.m15794d(0).f25223b + 1;
                        listM15752n0 = AbstractC7332o.m15752n0(c7349c0.f30940b.mo15791a(), new C5479h(c5479hM15794d.f25222a - i13, c5479hM15794d.f25223b - i13, 1));
                    } else {
                        C7349c0 c7349c1 = (C7349c0) interfaceC7353gMo15097m;
                        listM15752n0 = AbstractC7332o.m15752n0(c7349c1.f30940b.mo15791a(), c7349c1.m15794d(i12));
                    }
                    Type[] typeArr = (Type[]) listM15752n0.toArray(new Type[0]);
                    Type[] typeArr2 = (Type[]) Arrays.copyOf(typeArr, typeArr.length);
                    int length = typeArr2.length;
                    if (length == 0) {
                        throw new C0875c0("Expected at least 1 type for compound type");
                    }
                    if (length == 1) {
                        return (Type) AbstractC7329l.m15674H(typeArr2);
                    }
                    c6965z0 = new C6965z0(typeArr2);
                } else {
                    if (!(interfaceC7353gMo15097m instanceof C7347b0)) {
                        return (Type) interfaceC7353gMo15097m.mo15791a().get(i12);
                    }
                    Class[] clsArr = (Class[]) ((Collection) ((C7347b0) interfaceC7353gMo15097m).f30930d.get(i12)).toArray(new Class[0]);
                    Type[] typeArr3 = (Type[]) Arrays.copyOf(clsArr, clsArr.length);
                    int length2 = typeArr3.length;
                    if (length2 == 0) {
                        throw new C0875c0("Expected at least 1 type for compound type");
                    }
                    if (length2 == 1) {
                        return (Type) AbstractC7329l.m15674H(typeArr3);
                    }
                    c6965z0 = new C6965z0(typeArr3);
                }
                return c6965z0;
        }
    }
}
