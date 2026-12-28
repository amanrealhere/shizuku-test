package p488uv;

import java.lang.reflect.Field;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6398c;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.InterfaceC6399d;
import kotlin.reflect.KClass;
import mu.AbstractC7325h0;
import mu.AbstractC7333p;
import p295lx.AbstractC7007p0;
import p295lx.AbstractC7022x;
import p358ov.AbstractC8046p;
import p533ww.C11539k;
import p533ww.C11543o;
import p533ww.C11544p;
import p566xx.AbstractC12172v;

/* JADX INFO: renamed from: uv.p0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C10454p0 implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f41789a;

    /* JADX INFO: renamed from: b */
    public final Object f41790b;

    public /* synthetic */ C10454p0(int i11, Object obj) {
        this.f41789a = i11;
        this.f41790b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws IllegalAccessException {
        int i11 = this.f41789a;
        Object obj = this.f41790b;
        switch (i11) {
            case 0:
                return (List) ((C10456q0) obj).f41795Y.getValue();
            case 1:
                C11544p c11544p = ((C11539k) obj).f44598a;
                C11544p c11544p2 = new C11544p();
                Field[] declaredFields = C11544p.class.getDeclaredFields();
                AbstractC6405j.m14277e(declaredFields, "getDeclaredFields(...)");
                for (Field field : declaredFields) {
                    if ((field.getModifiers() & 8) == 0) {
                        field.setAccessible(true);
                        Object obj2 = field.get(c11544p);
                        C11543o c11543o = obj2 instanceof C11543o ? (C11543o) obj2 : null;
                        if (c11543o != null) {
                            String name = field.getName();
                            AbstractC6405j.m14277e(name, "getName(...)");
                            AbstractC12172v.m21694o(name, "is", false);
                            KClass kClassMo14287b = AbstractC6416u.f28156a.mo14287b(C11544p.class);
                            field.getName();
                            String name2 = field.getName();
                            AbstractC6405j.m14277e(name2, "getName(...)");
                            if (name2.length() > 0) {
                                Character.toUpperCase(name2.charAt(0));
                                AbstractC6405j.m14277e(name2.substring(1), "substring(...)");
                            }
                            Object obj3 = AbstractC6398c.NO_RECEIVER;
                            ((InterfaceC6399d) kClassMo14287b).mo14264f();
                            field.set(c11544p2, new C11543o(c11543o.f44600a, c11544p2));
                        }
                    }
                }
                C11539k c11539k = C11539k.f44595c;
                c11544p2.mo20781g(AbstractC7325h0.m15657e(c11544p2.mo20788l(), AbstractC7333p.m15780j(AbstractC8046p.f34077p, AbstractC8046p.f34078q)));
                c11544p2.f44627a = true;
                return new C11539k(c11544p2);
            default:
                AbstractC7022x abstractC7022xMo15190b = ((AbstractC7007p0) obj).mo15190b();
                AbstractC6405j.m14277e(abstractC7022xMo15190b, "getType(...)");
                return abstractC7022xMo15190b;
        }
    }
}
