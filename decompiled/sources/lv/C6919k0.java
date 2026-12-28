package lv;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import cz.C3604m;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6398c;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6410o;
import kotlin.jvm.internal.InterfaceC6401f;
import kotlin.reflect.KProperty;
import lu.EnumC6861j;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mv.AbstractC7363q;
import mv.AbstractC7369w;
import mv.C7354h;
import mv.C7355i;
import mv.C7366t;
import mv.C7368v;
import mv.InterfaceC7353g;
import p224iv.InterfaceC5840f;
import p295lx.AbstractC7022x;
import p432rv.AbstractC9217p;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9227u;
import p474u9.AbstractC10062a6;
import p488uv.AbstractC10447m;
import p488uv.C10439i;
import p488uv.C10458r0;
import p488uv.C10462u;
import p489uw.C10473f;
import p522w9.AbstractC11170lc;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11377we;
import p522w9.AbstractC11378wf;
import p522w9.AbstractC11395xe;
import p522w9.AbstractC11396xf;
import p565xw.AbstractC12138e;
import p565xw.AbstractC12142i;
import p578y9.AbstractC12577pc;

/* JADX INFO: renamed from: lv.k0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6919k0 extends AbstractC6949u implements InterfaceC6401f, InterfaceC5840f, InterfaceC6902g {

    /* JADX INFO: renamed from: Z */
    public static final /* synthetic */ KProperty[] f29932Z = {AbstractC6416u.f28156a.mo14292g(new C6410o(C6919k0.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;", 0))};

    /* JADX INFO: renamed from: H */
    public final AbstractC6911i0 f29933H;

    /* JADX INFO: renamed from: L */
    public final String f29934L;

    /* JADX INFO: renamed from: M */
    public final Object f29935M;

    /* JADX INFO: renamed from: Q */
    public final C6889c2 f29936Q;

    /* JADX INFO: renamed from: X */
    public final Object f29937X;

    /* JADX INFO: renamed from: Y */
    public final Object f29938Y;

    public C6919k0(AbstractC6911i0 abstractC6911i0, String str, String str2, InterfaceC9227u interfaceC9227u, Object obj) {
        this.f29933H = abstractC6911i0;
        this.f29934L = str2;
        this.f29935M = obj;
        this.f29936Q = AbstractC11377we.m20634a(interfaceC9227u, new C3604m(8, this, str, false));
        EnumC6861j enumC6861j = EnumC6861j.PUBLICATION;
        this.f29937X = AbstractC11248pe.m20528a(enumC6861j, new C6915j0(this, 0));
        this.f29938Y = AbstractC11248pe.m20528a(enumC6861j, new C6915j0(this, 1));
    }

    public final boolean equals(Object obj) {
        C6919k0 c6919k0M15086b = AbstractC6917j2.m15086b(obj);
        return c6919k0M15086b != null && AbstractC6405j.m14274b(this.f29933H, c6919k0M15086b.f29933H) && getName().equals(c6919k0M15086b.getName()) && AbstractC6405j.m14274b(this.f29934L, c6919k0M15086b.f29934L) && AbstractC6405j.m14274b(this.f29935M, c6919k0M15086b.f29935M);
    }

    @Override // p020av.InterfaceC0796l
    /* JADX INFO: renamed from: f */
    public final Object mo373f(Object obj, Object obj2, Object obj3, Object obj4) {
        return call(obj, obj2, obj3, obj4);
    }

    @Override // kotlin.jvm.internal.InterfaceC6401f
    public final int getArity() {
        return AbstractC11378wf.m20635a(mo15097m());
    }

    @Override // p224iv.InterfaceC5834c
    public final String getName() {
        String strM19776b = ((AbstractC10447m) mo15100q()).getName().m19776b();
        AbstractC6405j.m14277e(strM19776b, "asString(...)");
        return strM19776b;
    }

    public final int hashCode() {
        return this.f29934L.hashCode() + ((getName().hashCode() + (this.f29933H.hashCode() * 31)) * 31);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return call(new Object[0]);
    }

    @Override // p224iv.InterfaceC5840f
    public final boolean isExternal() {
        return mo15100q().isExternal();
    }

    @Override // p224iv.InterfaceC5840f
    public final boolean isInfix() {
        return mo15100q().isInfix();
    }

    @Override // p224iv.InterfaceC5840f
    public final boolean isInline() {
        return mo15100q().isInline();
    }

    @Override // p224iv.InterfaceC5840f
    public final boolean isOperator() {
        return mo15100q().isOperator();
    }

    @Override // p224iv.InterfaceC5834c
    public final boolean isSuspend() {
        return mo15100q().isSuspend();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // lv.AbstractC6949u
    /* JADX INFO: renamed from: m */
    public final InterfaceC7353g mo15097m() {
        return (InterfaceC7353g) this.f29937X.getValue();
    }

    @Override // lv.AbstractC6949u
    /* JADX INFO: renamed from: o */
    public final AbstractC6911i0 mo15098o() {
        return this.f29933H;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // lv.AbstractC6949u
    /* JADX INFO: renamed from: p */
    public final InterfaceC7353g mo15099p() {
        return (InterfaceC7353g) this.f29938Y.getValue();
    }

    @Override // lv.AbstractC6949u
    /* JADX INFO: renamed from: t */
    public final boolean mo15101t() {
        return this.f29935M != AbstractC6398c.NO_RECEIVER;
    }

    public final String toString() throws IOException {
        StringBuilder sb2 = new StringBuilder();
        AbstractC11395xe.m20662a(sb2, this);
        sb2.append("fun ");
        AbstractC11395xe.m20663b(sb2, this);
        sb2.append(AbstractC12577pc.m22093a(C10473f.m19773e(getName())));
        AbstractC7332o.m15726N(AbstractC11170lc.m20469a(this), sb2, ArcCommonLog.TAG_COMMA, "(", ")", C6886c.f29881X, 48);
        sb2.append(": ");
        sb2.append(AbstractC11395xe.m20665d(getReturnType()));
        return sb2.toString();
    }

    /* JADX INFO: renamed from: u */
    public final AbstractC7369w m15102u(Constructor constructor, InterfaceC9227u interfaceC9227u, boolean z9) {
        Object obj = this.f29935M;
        if (!z9) {
            C10439i c10439i = interfaceC9227u instanceof C10439i ? (C10439i) interfaceC9227u : null;
            if (c10439i != null) {
                C10439i c10439i2 = c10439i;
                if (!AbstractC9217p.m18469e(c10439i2.getVisibility())) {
                    InterfaceC9196f interfaceC9196fMo18464y = c10439i.mo18464y();
                    AbstractC6405j.m14277e(interfaceC9196fMo18464y, "getConstructedClass(...)");
                    if (!AbstractC12142i.m21589e(interfaceC9196fMo18464y) && !AbstractC12138e.m21581p(c10439i.mo18464y())) {
                        List listMo16231Q = c10439i2.mo16231Q();
                        AbstractC6405j.m14277e(listMo16231Q, "getValueParameters(...)");
                        if (!listMo16231Q.isEmpty()) {
                            Iterator it = listMo16231Q.iterator();
                            while (it.hasNext()) {
                                AbstractC7022x type = ((C10458r0) it.next()).getType();
                                AbstractC6405j.m14277e(type, "getType(...)");
                                if (AbstractC10062a6.m19323a(type)) {
                                    if (mo15101t()) {
                                        return new C7354h(constructor, AbstractC11396xf.m20667a(obj, mo15100q()), 0);
                                    }
                                    Class declaringClass = constructor.getDeclaringClass();
                                    AbstractC6405j.m14277e(declaringClass, "getDeclaringClass(...)");
                                    Type[] genericParameterTypes = constructor.getGenericParameterTypes();
                                    AbstractC6405j.m14277e(genericParameterTypes, "getGenericParameterTypes(...)");
                                    return new C7355i(constructor, declaringClass, null, (Type[]) (genericParameterTypes.length <= 1 ? new Type[0] : AbstractC7329l.m15698o(0, genericParameterTypes.length - 1, genericParameterTypes)), 0);
                                }
                            }
                        }
                    }
                }
            }
        }
        if (mo15101t()) {
            return new C7354h(constructor, AbstractC11396xf.m20667a(obj, mo15100q()), 1);
        }
        Class declaringClass2 = constructor.getDeclaringClass();
        AbstractC6405j.m14277e(declaringClass2, "getDeclaringClass(...)");
        Class declaringClass3 = constructor.getDeclaringClass();
        Class<?> declaringClass4 = declaringClass3.getDeclaringClass();
        Class<?> cls = (declaringClass4 == null || Modifier.isStatic(declaringClass3.getModifiers())) ? null : declaringClass4;
        Type[] genericParameterTypes2 = constructor.getGenericParameterTypes();
        AbstractC6405j.m14277e(genericParameterTypes2, "getGenericParameterTypes(...)");
        return new C7355i(constructor, declaringClass2, cls, genericParameterTypes2, 1);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0044  */
    /* JADX INFO: renamed from: v */
    public final AbstractC7363q m15103v(Method method, boolean z9) {
        if (!mo15101t()) {
            return new C7368v(6, 2, method, false);
        }
        C10462u c10462uMo16232X = mo15100q().mo16232X();
        Object objM20667a = this.f29935M;
        if (c10462uMo16232X != null) {
            AbstractC7022x type = c10462uMo16232X.getType();
            int i11 = AbstractC12142i.f46074a;
            InterfaceC9203i interfaceC9203iMo13435f = type.mo15168i0().mo13435f();
            if (interfaceC9203iMo13435f != null ? AbstractC12142i.m21586b(interfaceC9203iMo13435f) : false) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                AbstractC6405j.m14277e(parameterTypes, "getParameterTypes(...)");
                Class cls = (Class) AbstractC7329l.m15706w(parameterTypes);
                if (cls == null || !cls.isInterface()) {
                    objM20667a = AbstractC11396xf.m20667a(objM20667a, mo15100q());
                }
            } else {
                objM20667a = AbstractC11396xf.m20667a(objM20667a, mo15100q());
            }
        } else {
            objM20667a = AbstractC11396xf.m20667a(objM20667a, mo15100q());
        }
        return new C7366t(method, z9, objM20667a);
    }

    @Override // lv.AbstractC6949u
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public final InterfaceC9227u mo15100q() {
        KProperty kProperty = f29932Z[0];
        Object objInvoke = this.f29936Q.invoke();
        AbstractC6405j.m14277e(objInvoke, "getValue(...)");
        return (InterfaceC9227u) objInvoke;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return call(obj);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return call(obj, obj2);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return call(obj, obj2, obj3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C6919k0(AbstractC6911i0 abstractC6911i0, InterfaceC9227u descriptor) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        String strM19776b = ((AbstractC10447m) descriptor).getName().m19776b();
        AbstractC6405j.m14277e(strM19776b, "asString(...)");
        this(abstractC6911i0, strM19776b, AbstractC6909h2.m15074c(descriptor).mo15075a(), descriptor, AbstractC6398c.NO_RECEIVER);
    }
}
