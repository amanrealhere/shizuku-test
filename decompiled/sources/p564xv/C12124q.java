package p564xv;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import mu.C7339v;
import p294lw.InterfaceC6969c;
import p294lw.InterfaceC6970d;
import p489uw.C10470c;

/* JADX INFO: renamed from: xv.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C12124q extends AbstractC12106b0 implements InterfaceC6970d {

    /* JADX INFO: renamed from: a */
    public final Type f46060a;

    /* JADX INFO: renamed from: b */
    public final AbstractC12126s f46061b;

    public C12124q(Type reflectType) {
        AbstractC12126s c12122o;
        AbstractC6405j.m14278f(reflectType, "reflectType");
        this.f46060a = reflectType;
        if (reflectType instanceof Class) {
            c12122o = new C12122o((Class) reflectType);
        } else if (reflectType instanceof TypeVariable) {
            c12122o = new C12108c0((TypeVariable) reflectType);
        } else {
            if (!(reflectType instanceof ParameterizedType)) {
                throw new IllegalStateException("Not a classifier type (" + reflectType.getClass() + "): " + reflectType);
            }
            Type rawType = ((ParameterizedType) reflectType).getRawType();
            AbstractC6405j.m14276d(rawType, "null cannot be cast to non-null type java.lang.Class<*>");
            c12122o = new C12122o((Class) rawType);
        }
        this.f46061b = c12122o;
    }

    @Override // p564xv.AbstractC12106b0, p294lw.InterfaceC6968b
    /* JADX INFO: renamed from: a */
    public final C12111e mo15116a(C10470c fqName) {
        AbstractC6405j.m14278f(fqName, "fqName");
        return null;
    }

    @Override // p564xv.AbstractC12106b0
    /* JADX INFO: renamed from: b */
    public final Type mo21541b() {
        return this.f46060a;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0039  */
    /* JADX WARN: Code duplicated, block: B:21:0x005c  */
    /* JADX INFO: renamed from: c */
    public final ArrayList m21555c() {
        InterfaceC6969c c12116i;
        InterfaceC6969c c12133z;
        List<Type> listM21544c = AbstractC12109d.m21544c(this.f46060a);
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listM21544c, 10));
        for (Type type : listM21544c) {
            AbstractC6405j.m14278f(type, "type");
            boolean z9 = type instanceof Class;
            if (z9) {
                Class cls = (Class) type;
                if (cls.isPrimitive()) {
                    c12133z = new C12133z(cls);
                } else {
                    if (!(type instanceof GenericArrayType) || (z9 && ((Class) type).isArray())) {
                        c12116i = new C12116i(type);
                    } else {
                        c12116i = type instanceof WildcardType ? new C12112e0((WildcardType) type) : new C12124q(type);
                    }
                    c12133z = c12116i;
                }
            } else {
                if (type instanceof GenericArrayType) {
                    c12116i = new C12116i(type);
                } else {
                    c12116i = new C12116i(type);
                }
                c12133z = c12116i;
            }
            arrayList.add(c12133z);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m21556d() {
        Type type = this.f46060a;
        if (type instanceof Class) {
            TypeVariable[] typeParameters = ((Class) type).getTypeParameters();
            AbstractC6405j.m14277e(typeParameters, "getTypeParameters(...)");
            if (!(typeParameters.length == 0)) {
                return true;
            }
        }
        return false;
    }

    @Override // p294lw.InterfaceC6968b
    public final Collection getAnnotations() {
        return C7339v.f30921a;
    }
}
