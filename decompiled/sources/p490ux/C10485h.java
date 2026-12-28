package p490ux;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6419x;
import mu.AbstractC7315c0;
import mu.AbstractC7324h;
import mu.AbstractC7329l;

/* JADX INFO: renamed from: ux.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C10485h extends AbstractC7324h {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f41940c = 0;

    /* JADX INFO: renamed from: a */
    public Object f41941a;

    /* JADX INFO: renamed from: b */
    public int f41942b;

    public C10485h(int i11) {
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        Object obj2;
        int i11 = this.f41942b;
        if (i11 == 0) {
            this.f41941a = obj;
        } else if (i11 == 1) {
            if (AbstractC6405j.m14274b(this.f41941a, obj)) {
                return false;
            }
            this.f41941a = new Object[]{this.f41941a, obj};
        } else if (i11 < 5) {
            Object obj3 = this.f41941a;
            AbstractC6405j.m14276d(obj3, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            Object[] objArr = (Object[]) obj3;
            if (AbstractC7329l.m15689f(obj, objArr)) {
                return false;
            }
            int i12 = this.f41942b;
            if (i12 == 4) {
                Object[] elements = Arrays.copyOf(objArr, objArr.length);
                AbstractC6405j.m14278f(elements, "elements");
                LinkedHashSet linkedHashSet = new LinkedHashSet(AbstractC7315c0.m15647a(elements.length));
                AbstractC7329l.m15679M(elements, linkedHashSet);
                linkedHashSet.add(obj);
                obj2 = linkedHashSet;
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(objArr, i12 + 1);
                AbstractC6405j.m14277e(objArrCopyOf, "copyOf(...)");
                objArrCopyOf[objArrCopyOf.length - 1] = obj;
                obj2 = objArrCopyOf;
            }
            this.f41941a = obj2;
        } else {
            Object obj4 = this.f41941a;
            AbstractC6405j.m14276d(obj4, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
            if (!AbstractC6419x.m14299d(obj4).add(obj)) {
                return false;
            }
        }
        this.f41942b++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f41941a = null;
        this.f41942b = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (mo15652e() == 0) {
            return false;
        }
        if (mo15652e() == 1) {
            return AbstractC6405j.m14274b(this.f41941a, obj);
        }
        if (mo15652e() < 5) {
            Object obj2 = this.f41941a;
            AbstractC6405j.m14276d(obj2, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return AbstractC7329l.m15689f(obj, (Object[]) obj2);
        }
        Object obj3 = this.f41941a;
        AbstractC6405j.m14276d(obj3, "null cannot be cast to non-null type kotlin.collections.Set<T of org.jetbrains.kotlin.utils.SmartSet>");
        return ((Set) obj3).contains(obj);
    }

    @Override // mu.AbstractC7324h
    /* JADX INFO: renamed from: e */
    public final int mo15652e() {
        return this.f41942b;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i11 = this.f41942b;
        if (i11 == 0) {
            return Collections.EMPTY_SET.iterator();
        }
        if (i11 == 1) {
            return new C10484g(0, this.f41941a);
        }
        if (i11 < 5) {
            Object obj = this.f41941a;
            AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return new C10483f((Object[]) obj);
        }
        Object obj2 = this.f41941a;
        AbstractC6405j.m14276d(obj2, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
        return AbstractC6419x.m14299d(obj2).iterator();
    }
}
