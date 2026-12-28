package p224iv;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import androidx.fragment.app.C0436e0;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KClass;
import lv.AbstractC6878a;
import lv.C6889c2;
import lv.C6960x1;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p534wx.AbstractC11564l;
import p534wx.InterfaceC11562j;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12670uf;

/* JADX INFO: renamed from: iv.f0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5841f0 {
    /* JADX INFO: renamed from: a */
    public static final String m13398a(Type type) {
        if (!(type instanceof Class)) {
            return type.toString();
        }
        Class cls = (Class) type;
        if (!cls.isArray()) {
            return cls.getName();
        }
        InterfaceC11562j interfaceC11562jM20814g = AbstractC11564l.m20814g(type, C5839e0.f26357a);
        StringBuilder sb2 = new StringBuilder();
        Iterator it = interfaceC11562jM20814g.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        sb2.append(((Class) next).getName());
        sb2.append(AbstractC12172v.m21690k(AbstractC11564l.m20809b(interfaceC11562jM20814g), "[]"));
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public static final Type m13399b(InterfaceC5857u interfaceC5857u, boolean z9) {
        InterfaceC5836d interfaceC5836dMo13406e = interfaceC5857u.mo13406e();
        if (interfaceC5836dMo13406e instanceof InterfaceC5858v) {
            return new C5835c0((InterfaceC5858v) interfaceC5836dMo13406e);
        }
        if (!(interfaceC5836dMo13406e instanceof KClass)) {
            throw new UnsupportedOperationException("Unsupported type classifier: " + interfaceC5857u);
        }
        KClass kClass = (KClass) interfaceC5836dMo13406e;
        Class clsM22193c = z9 ? AbstractC12670uf.m22193c(kClass) : AbstractC12670uf.m22192b(kClass);
        List listMo13405d = interfaceC5857u.mo13405d();
        if (listMo13405d.isEmpty()) {
            return clsM22193c;
        }
        if (!clsM22193c.isArray()) {
            return m13400c(clsM22193c, listMo13405d);
        }
        if (clsM22193c.getComponentType().isPrimitive()) {
            return clsM22193c;
        }
        C5860x c5860x = (C5860x) AbstractC7332o.m15751m0(listMo13405d);
        if (c5860x == null) {
            throw new IllegalArgumentException("kotlin.Array must have exactly one type argument: " + interfaceC5857u);
        }
        EnumC5861y enumC5861y = c5860x.f26363a;
        InterfaceC5857u interfaceC5857u2 = c5860x.f26364b;
        int i11 = enumC5861y == null ? -1 : AbstractC5837d0.f26356a[enumC5861y.ordinal()];
        if (i11 == -1 || i11 == 1) {
            return clsM22193c;
        }
        if (i11 != 2 && i11 != 3) {
            throw new C0436e0(7);
        }
        AbstractC6405j.m14275c(interfaceC5857u2);
        Type typeM13399b = m13399b(interfaceC5857u2, false);
        return typeM13399b instanceof Class ? clsM22193c : new C5830a(typeM13399b);
    }

    /* JADX INFO: renamed from: c */
    public static final C5833b0 m13400c(Class cls, List list) {
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(m13402e((C5860x) it.next()));
            }
            return new C5833b0(cls, null, arrayList);
        }
        if (Modifier.isStatic(cls.getModifiers())) {
            ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(m13402e((C5860x) it2.next()));
            }
            return new C5833b0(cls, declaringClass, arrayList2);
        }
        int length = cls.getTypeParameters().length;
        C5833b0 c5833b0M13400c = m13400c(declaringClass, list.subList(length, list.size()));
        List listSubList = list.subList(0, length);
        ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(listSubList, 10));
        Iterator it3 = listSubList.iterator();
        while (it3.hasNext()) {
            arrayList3.add(m13402e((C5860x) it3.next()));
        }
        return new C5833b0(cls, c5833b0M13400c, arrayList3);
    }

    /* JADX INFO: renamed from: d */
    public static final Type m13401d(InterfaceC5857u interfaceC5857u) {
        AbstractC6405j.m14278f(interfaceC5857u, "<this>");
        if (interfaceC5857u instanceof AbstractC6878a) {
            C6889c2 c6889c2 = ((C6960x1) ((AbstractC6878a) interfaceC5857u)).f30031c;
            Type type = c6889c2 != null ? (Type) c6889c2.invoke() : null;
            if (type != null) {
                return type;
            }
        }
        return m13399b(interfaceC5857u, false);
    }

    /* JADX INFO: renamed from: e */
    public static final Type m13402e(C5860x c5860x) {
        EnumC5861y enumC5861y = c5860x.f26363a;
        if (enumC5861y == null) {
            return C5843g0.f26358c;
        }
        InterfaceC5857u interfaceC5857u = c5860x.f26364b;
        AbstractC6405j.m14275c(interfaceC5857u);
        int i11 = AbstractC5837d0.f26356a[enumC5861y.ordinal()];
        if (i11 == 1) {
            return new C5843g0(null, m13399b(interfaceC5857u, true));
        }
        if (i11 == 2) {
            return m13399b(interfaceC5857u, true);
        }
        if (i11 == 3) {
            return new C5843g0(m13399b(interfaceC5857u, true), null);
        }
        throw new C0436e0(7);
    }

    /* JADX INFO: renamed from: f */
    public static int m13403f(Context context, int i11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i11});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }
}
