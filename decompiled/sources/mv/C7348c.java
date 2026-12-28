package mv;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.reflect.KClass;
import mu.AbstractC7313b0;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p257k3.AbstractC6317a;
import p522w9.AbstractC11360vf;
import p522w9.AbstractC11378wf;
import p564xv.AbstractC12109d;
import p578y9.AbstractC12670uf;

/* JADX INFO: renamed from: mv.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C7348c implements InterfaceC7353g {

    /* JADX INFO: renamed from: a */
    public final Class f30932a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f30933b;

    /* JADX INFO: renamed from: c */
    public final EnumC7344a f30934c;

    /* JADX INFO: renamed from: d */
    public final List f30935d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f30936e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f30937f;

    /* JADX INFO: renamed from: g */
    public final ArrayList f30938g;

    public C7348c(Class jClass, ArrayList arrayList, EnumC7344a callMode, EnumC7346b origin, List methods) {
        AbstractC6405j.m14278f(jClass, "jClass");
        AbstractC6405j.m14278f(callMode, "callMode");
        AbstractC6405j.m14278f(origin, "origin");
        AbstractC6405j.m14278f(methods, "methods");
        this.f30932a = jClass;
        this.f30933b = arrayList;
        this.f30934c = callMode;
        this.f30935d = methods;
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(methods, 10));
        Iterator it = methods.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Method) it.next()).getGenericReturnType());
        }
        this.f30936e = arrayList2;
        List list = this.f30935d;
        ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Class<?> returnType = ((Method) it2.next()).getReturnType();
            AbstractC6405j.m14275c(returnType);
            List list2 = AbstractC12109d.f46037a;
            Class<?> cls = (Class) AbstractC12109d.f46039c.get(returnType);
            if (cls != null) {
                returnType = cls;
            }
            arrayList3.add(returnType);
        }
        this.f30937f = arrayList3;
        List list3 = this.f30935d;
        ArrayList arrayList4 = new ArrayList(AbstractC7333p.m15774d(list3, 10));
        Iterator it3 = list3.iterator();
        while (it3.hasNext()) {
            arrayList4.add(((Method) it3.next()).getDefaultValue());
        }
        this.f30938g = arrayList4;
        if (this.f30934c == EnumC7344a.POSITIONAL_CALL && origin == EnumC7346b.JAVA && !AbstractC7332o.m15740b0(this.f30933b, "value").isEmpty()) {
            throw new UnsupportedOperationException("Positional call of a Java annotation constructor is allowed only if there are no parameters or one parameter named \"value\". This restriction exists because Java annotations (in contrast to Kotlin)do not impose any order on their arguments. Use KCallable#callBy instead.");
        }
    }

    @Override // mv.InterfaceC7353g
    /* JADX INFO: renamed from: a */
    public final List mo15791a() {
        return this.f30936e;
    }

    @Override // mv.InterfaceC7353g
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ Member mo15792b() {
        return null;
    }

    @Override // mv.InterfaceC7353g
    /* JADX INFO: renamed from: c */
    public final /* bridge */ boolean mo15793c() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003d  */
    @Override // mv.InterfaceC7353g
    public final Object call(Object[] args) {
        String strMo14266i;
        AbstractC6405j.m14278f(args, "args");
        if (AbstractC11378wf.m20635a(this) != args.length) {
            StringBuilder sb2 = new StringBuilder("Callable expects ");
            sb2.append(AbstractC11378wf.m20635a(this));
            sb2.append(" arguments, but ");
            throw new IllegalArgumentException(AbstractC6317a.m14169m(sb2, args.length, " were provided."));
        }
        ArrayList arrayList = new ArrayList(args.length);
        int length = args.length;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            ArrayList arrayList2 = this.f30933b;
            if (i11 >= length) {
                return AbstractC11360vf.m20608a(this.f30932a, AbstractC7313b0.m15645l(AbstractC7332o.m15715C0(arrayList2, arrayList)), this.f30935d);
            }
            Object array = args[i11];
            int i13 = i12 + 1;
            ArrayList arrayList3 = this.f30937f;
            if (array == null && this.f30934c == EnumC7344a.CALL_BY_NAME) {
                array = this.f30938g.get(i12);
            } else {
                Class cls = (Class) arrayList3.get(i12);
                if (array instanceof Class) {
                    array = null;
                } else {
                    if (array instanceof KClass) {
                        array = AbstractC12670uf.m22192b((KClass) array);
                    } else if (array instanceof Object[]) {
                        Object[] objArr = (Object[]) array;
                        if (objArr instanceof Class[]) {
                            array = null;
                        } else if (objArr instanceof KClass[]) {
                            KClass[] kClassArr = (KClass[]) array;
                            ArrayList arrayList4 = new ArrayList(kClassArr.length);
                            for (KClass kClass : kClassArr) {
                                arrayList4.add(AbstractC12670uf.m22192b(kClass));
                            }
                            array = arrayList4.toArray(new Class[0]);
                        } else {
                            array = objArr;
                        }
                    }
                    if (!cls.isInstance(array)) {
                        array = null;
                    }
                }
            }
            if (array == null) {
                String str = (String) arrayList2.get(i12);
                Class cls2 = (Class) arrayList3.get(i12);
                KClass kClassMo14287b = AbstractC6405j.m14274b(cls2, Class.class) ? AbstractC6416u.f28156a.mo14287b(KClass.class) : (cls2.isArray() && AbstractC6405j.m14274b(cls2.getComponentType(), Class.class)) ? AbstractC6416u.f28156a.mo14287b(KClass[].class) : AbstractC12670uf.m22195e(cls2);
                if (AbstractC6405j.m14274b(kClassMo14287b.mo14266i(), AbstractC6416u.f28156a.mo14287b(Object[].class).mo14266i())) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(kClassMo14287b.mo14266i());
                    sb3.append('<');
                    Class<?> componentType = AbstractC12670uf.m22192b(kClassMo14287b).getComponentType();
                    AbstractC6405j.m14277e(componentType, "getComponentType(...)");
                    sb3.append(AbstractC12670uf.m22195e(componentType).mo14266i());
                    sb3.append('>');
                    strMo14266i = sb3.toString();
                } else {
                    strMo14266i = kClassMo14287b.mo14266i();
                }
                throw new IllegalArgumentException("Argument #" + i12 + ' ' + str + " is not of the required type " + strMo14266i);
            }
            arrayList.add(array);
            i11++;
            i12 = i13;
        }
    }

    @Override // mv.InterfaceC7353g
    public final Type getReturnType() {
        return this.f30932a;
    }

    public /* synthetic */ C7348c(Class cls, ArrayList arrayList, EnumC7344a enumC7344a, EnumC7346b enumC7346b) {
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(cls.getDeclaredMethod((String) it.next(), null));
        }
        this(cls, arrayList, enumC7344a, enumC7346b, arrayList2);
    }
}
