package p080d1;

import bv.InterfaceC1207c;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6404i;
import kotlin.jvm.internal.AbstractC6405j;
import p450t0.C9629d;
import p538x0.AbstractC11583b;
import p538x0.C11586e;
import p538x0.C11589h;

/* JADX INFO: renamed from: d1.t */
/* JADX INFO: loaded from: classes.dex */
public final class C3714t implements InterfaceC3720z, List, RandomAccess, InterfaceC1207c {

    /* JADX INFO: renamed from: a */
    public C3711q f19873a;

    public C3714t() {
        C11589h c11589h = C11589h.f44840b;
        C3711q c3711q = new C3711q(c11589h);
        if (AbstractC3709o.f19854a.m15563p() != null) {
            C3711q c3711q2 = new C3711q(c11589h);
            c3711q2.f19796a = 1;
            c3711q.f19797b = c3711q2;
        }
        this.f19873a = c3711q;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i11;
        AbstractC11583b abstractC11583b;
        boolean z9;
        AbstractC3702h abstractC3702hM10970k;
        do {
            Object obj2 = AbstractC3715u.f19874a;
            synchronized (obj2) {
                C3711q c3711q = this.f19873a;
                AbstractC6405j.m14276d(c3711q, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                C3711q c3711q2 = (C3711q) AbstractC3709o.m10968i(c3711q);
                i11 = c3711q2.f19866d;
                abstractC11583b = c3711q2.f19865c;
            }
            AbstractC6405j.m14275c(abstractC11583b);
            AbstractC11583b abstractC11583bMo20854h = abstractC11583b.mo20854h(obj);
            z9 = false;
            if (abstractC11583bMo20854h.equals(abstractC11583b)) {
                return false;
            }
            C3711q c3711q3 = this.f19873a;
            AbstractC6405j.m14276d(c3711q3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (AbstractC3709o.f19855b) {
                abstractC3702hM10970k = AbstractC3709o.m10970k();
                C3711q c3711q4 = (C3711q) AbstractC3709o.m10982w(c3711q3, this, abstractC3702hM10970k);
                synchronized (obj2) {
                    int i12 = c3711q4.f19866d;
                    if (i12 == i11) {
                        c3711q4.f19865c = abstractC11583bMo20854h;
                        c3711q4.f19867e++;
                        c3711q4.f19866d = i12 + 1;
                        z9 = true;
                    }
                }
            }
            AbstractC3709o.m10973n(abstractC3702hM10970k, this);
        } while (!z9);
        return true;
    }

    @Override // java.util.List
    public final boolean addAll(int i11, Collection collection) {
        return m10988l(new C3712r(i11, collection));
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        AbstractC3702h abstractC3702hM10970k;
        C3711q c3711q = this.f19873a;
        AbstractC6405j.m14276d(c3711q, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        synchronized (AbstractC3709o.f19855b) {
            abstractC3702hM10970k = AbstractC3709o.m10970k();
            C3711q c3711q2 = (C3711q) AbstractC3709o.m10982w(c3711q, this, abstractC3702hM10970k);
            synchronized (AbstractC3715u.f19874a) {
                c3711q2.f19865c = C11589h.f44840b;
                c3711q2.f19866d++;
                c3711q2.f19867e++;
            }
        }
        AbstractC3709o.m10973n(abstractC3702hM10970k, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return m10986j().f19865c.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return m10986j().f19865c.containsAll(collection);
    }

    @Override // p080d1.InterfaceC3720z
    /* JADX INFO: renamed from: e */
    public final AbstractC3692b0 mo10984e() {
        return this.f19873a;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        return m10986j().f19865c.get(i11);
    }

    @Override // p080d1.InterfaceC3720z
    /* JADX INFO: renamed from: h */
    public final void mo10985h(AbstractC3692b0 abstractC3692b0) {
        abstractC3692b0.f19797b = this.f19873a;
        this.f19873a = (C3711q) abstractC3692b0;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return m10986j().f19865c.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return m10986j().f19865c.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator();
    }

    /* JADX INFO: renamed from: j */
    public final C3711q m10986j() {
        C3711q c3711q = this.f19873a;
        AbstractC6405j.m14276d(c3711q, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return (C3711q) AbstractC3709o.m10979t(c3711q, this);
    }

    /* JADX INFO: renamed from: k */
    public final int m10987k() {
        C3711q c3711q = this.f19873a;
        AbstractC6405j.m14276d(c3711q, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return ((C3711q) AbstractC3709o.m10968i(c3711q)).f19867e;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m10988l(Function1 function1) {
        int i11;
        AbstractC11583b abstractC11583b;
        Object objInvoke;
        AbstractC3702h abstractC3702hM10970k;
        boolean z9;
        do {
            Object obj = AbstractC3715u.f19874a;
            synchronized (obj) {
                C3711q c3711q = this.f19873a;
                AbstractC6405j.m14276d(c3711q, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                C3711q c3711q2 = (C3711q) AbstractC3709o.m10968i(c3711q);
                i11 = c3711q2.f19866d;
                abstractC11583b = c3711q2.f19865c;
            }
            AbstractC6405j.m14275c(abstractC11583b);
            C11586e c11586eMo20856k = abstractC11583b.mo20856k();
            objInvoke = function1.invoke(c11586eMo20856k);
            AbstractC11583b abstractC11583bM20886h = c11586eMo20856k.m20886h();
            if (AbstractC6405j.m14274b(abstractC11583bM20886h, abstractC11583b)) {
                break;
            }
            C3711q c3711q3 = this.f19873a;
            AbstractC6405j.m14276d(c3711q3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (AbstractC3709o.f19855b) {
                abstractC3702hM10970k = AbstractC3709o.m10970k();
                C3711q c3711q4 = (C3711q) AbstractC3709o.m10982w(c3711q3, this, abstractC3702hM10970k);
                synchronized (obj) {
                    int i12 = c3711q4.f19866d;
                    if (i12 == i11) {
                        c3711q4.f19865c = abstractC11583bM20886h;
                        c3711q4.f19866d = i12 + 1;
                        z9 = true;
                        c3711q4.f19867e++;
                    } else {
                        z9 = false;
                    }
                }
            }
            AbstractC3709o.m10973n(abstractC3702hM10970k, this);
        } while (!z9);
        return ((Boolean) objInvoke).booleanValue();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return m10986j().f19865c.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new C3719y(this, 0);
    }

    @Override // java.util.List
    public final Object remove(int i11) {
        int i12;
        AbstractC11583b abstractC11583b;
        AbstractC3702h abstractC3702hM10970k;
        boolean z9;
        Object obj = get(i11);
        do {
            Object obj2 = AbstractC3715u.f19874a;
            synchronized (obj2) {
                C3711q c3711q = this.f19873a;
                AbstractC6405j.m14276d(c3711q, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                C3711q c3711q2 = (C3711q) AbstractC3709o.m10968i(c3711q);
                i12 = c3711q2.f19866d;
                abstractC11583b = c3711q2.f19865c;
            }
            AbstractC6405j.m14275c(abstractC11583b);
            AbstractC11583b abstractC11583bMo20858q = abstractC11583b.mo20858q(i11);
            if (abstractC11583bMo20858q.equals(abstractC11583b)) {
                break;
            }
            C3711q c3711q3 = this.f19873a;
            AbstractC6405j.m14276d(c3711q3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (AbstractC3709o.f19855b) {
                abstractC3702hM10970k = AbstractC3709o.m10970k();
                C3711q c3711q4 = (C3711q) AbstractC3709o.m10982w(c3711q3, this, abstractC3702hM10970k);
                synchronized (obj2) {
                    int i13 = c3711q4.f19866d;
                    if (i13 == i12) {
                        c3711q4.f19865c = abstractC11583bMo20858q;
                        z9 = true;
                        c3711q4.f19867e++;
                        c3711q4.f19866d = i13 + 1;
                    } else {
                        z9 = false;
                    }
                }
            }
            AbstractC3709o.m10973n(abstractC3702hM10970k, this);
        } while (!z9);
        return obj;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i11;
        AbstractC11583b abstractC11583b;
        boolean z9;
        AbstractC3702h abstractC3702hM10970k;
        do {
            Object obj = AbstractC3715u.f19874a;
            synchronized (obj) {
                C3711q c3711q = this.f19873a;
                AbstractC6405j.m14276d(c3711q, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                C3711q c3711q2 = (C3711q) AbstractC3709o.m10968i(c3711q);
                i11 = c3711q2.f19866d;
                abstractC11583b = c3711q2.f19865c;
            }
            AbstractC6405j.m14275c(abstractC11583b);
            AbstractC11583b abstractC11583bMo20857l = abstractC11583b.mo20857l(new C3713s(1, collection));
            z9 = false;
            if (AbstractC6405j.m14274b(abstractC11583bMo20857l, abstractC11583b)) {
                return false;
            }
            C3711q c3711q3 = this.f19873a;
            AbstractC6405j.m14276d(c3711q3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (AbstractC3709o.f19855b) {
                abstractC3702hM10970k = AbstractC3709o.m10970k();
                C3711q c3711q4 = (C3711q) AbstractC3709o.m10982w(c3711q3, this, abstractC3702hM10970k);
                synchronized (obj) {
                    int i12 = c3711q4.f19866d;
                    if (i12 == i11) {
                        c3711q4.f19865c = abstractC11583bMo20857l;
                        c3711q4.f19867e++;
                        c3711q4.f19866d = i12 + 1;
                        z9 = true;
                    }
                }
            }
            AbstractC3709o.m10973n(abstractC3702hM10970k, this);
        } while (!z9);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return m10988l(new C3713s(0, collection));
    }

    @Override // java.util.List
    public final Object set(int i11, Object obj) {
        int i12;
        AbstractC11583b abstractC11583b;
        AbstractC3702h abstractC3702hM10970k;
        boolean z9;
        Object obj2 = get(i11);
        do {
            Object obj3 = AbstractC3715u.f19874a;
            synchronized (obj3) {
                C3711q c3711q = this.f19873a;
                AbstractC6405j.m14276d(c3711q, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                C3711q c3711q2 = (C3711q) AbstractC3709o.m10968i(c3711q);
                i12 = c3711q2.f19866d;
                abstractC11583b = c3711q2.f19865c;
            }
            AbstractC6405j.m14275c(abstractC11583b);
            AbstractC11583b abstractC11583bMo20859r = abstractC11583b.mo20859r(i11, obj);
            if (abstractC11583bMo20859r.equals(abstractC11583b)) {
                break;
            }
            C3711q c3711q3 = this.f19873a;
            AbstractC6405j.m14276d(c3711q3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (AbstractC3709o.f19855b) {
                abstractC3702hM10970k = AbstractC3709o.m10970k();
                C3711q c3711q4 = (C3711q) AbstractC3709o.m10982w(c3711q3, this, abstractC3702hM10970k);
                synchronized (obj3) {
                    int i13 = c3711q4.f19866d;
                    if (i13 == i12) {
                        c3711q4.f19865c = abstractC11583bMo20859r;
                        c3711q4.f19866d = i13 + 1;
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                }
            }
            AbstractC3709o.m10973n(abstractC3702hM10970k, this);
        } while (!z9);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return m10986j().f19865c.mo13558e();
    }

    @Override // java.util.List
    public final List subList(int i11, int i12) {
        if (i11 >= 0 && i11 <= i12 && i12 <= size()) {
            return new C3696d0(this, i11, i12);
        }
        C9629d.m18756N("fromIndex or toIndex are out of bounds");
        throw null;
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return AbstractC6404i.m14271a(this);
    }

    public final String toString() {
        C3711q c3711q = this.f19873a;
        AbstractC6405j.m14276d(c3711q, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return "SnapshotStateList(value=" + ((C3711q) AbstractC3709o.m10968i(c3711q)).f19865c + ")@" + hashCode();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        int i11;
        AbstractC11583b abstractC11583b;
        boolean z9;
        AbstractC3702h abstractC3702hM10970k;
        do {
            Object obj = AbstractC3715u.f19874a;
            synchronized (obj) {
                C3711q c3711q = this.f19873a;
                AbstractC6405j.m14276d(c3711q, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                C3711q c3711q2 = (C3711q) AbstractC3709o.m10968i(c3711q);
                i11 = c3711q2.f19866d;
                abstractC11583b = c3711q2.f19865c;
            }
            AbstractC6405j.m14275c(abstractC11583b);
            AbstractC11583b abstractC11583bMo20855j = abstractC11583b.mo20855j(collection);
            z9 = false;
            if (AbstractC6405j.m14274b(abstractC11583bMo20855j, abstractC11583b)) {
                return false;
            }
            C3711q c3711q3 = this.f19873a;
            AbstractC6405j.m14276d(c3711q3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (AbstractC3709o.f19855b) {
                abstractC3702hM10970k = AbstractC3709o.m10970k();
                C3711q c3711q4 = (C3711q) AbstractC3709o.m10982w(c3711q3, this, abstractC3702hM10970k);
                synchronized (obj) {
                    int i12 = c3711q4.f19866d;
                    if (i12 == i11) {
                        c3711q4.f19865c = abstractC11583bMo20855j;
                        c3711q4.f19867e++;
                        c3711q4.f19866d = i12 + 1;
                        z9 = true;
                    }
                }
            }
            AbstractC3709o.m10973n(abstractC3702hM10970k, this);
        } while (!z9);
        return true;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i11) {
        return new C3719y(this, i11);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return AbstractC6404i.m14272b(this, objArr);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0054 */
    @Override // java.util.List
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void add(int i11, Object obj) {
        int i12;
        AbstractC11583b abstractC11583b;
        AbstractC3702h abstractC3702hM10970k;
        boolean z9;
        do {
            Object obj2 = AbstractC3715u.f19874a;
            synchronized (obj2) {
                C3711q c3711q = this.f19873a;
                AbstractC6405j.m14276d(c3711q, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                C3711q c3711q2 = (C3711q) AbstractC3709o.m10968i(c3711q);
                i12 = c3711q2.f19866d;
                abstractC11583b = c3711q2.f19865c;
            }
            AbstractC6405j.m14275c(abstractC11583b);
            AbstractC11583b abstractC11583bMo20853f = abstractC11583b.mo20853f(i11, obj);
            if (abstractC11583bMo20853f.equals(abstractC11583b)) {
                return;
            }
            C3711q c3711q3 = this.f19873a;
            AbstractC6405j.m14276d(c3711q3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (AbstractC3709o.f19855b) {
                abstractC3702hM10970k = AbstractC3709o.m10970k();
                C3711q c3711q4 = (C3711q) AbstractC3709o.m10982w(c3711q3, this, abstractC3702hM10970k);
                synchronized (obj2) {
                    try {
                        int i13 = c3711q4.f19866d;
                        if (i13 == i12) {
                            c3711q4.f19865c = abstractC11583bMo20853f;
                            z9 = true;
                            c3711q4.f19867e++;
                            c3711q4.f19866d = i13 + 1;
                        } else {
                            z9 = false;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            AbstractC3709o.m10973n(abstractC3702hM10970k, this);
        } while (!z9);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i11;
        AbstractC11583b abstractC11583b;
        boolean z9;
        AbstractC3702h abstractC3702hM10970k;
        do {
            Object obj2 = AbstractC3715u.f19874a;
            synchronized (obj2) {
                C3711q c3711q = this.f19873a;
                AbstractC6405j.m14276d(c3711q, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                C3711q c3711q2 = (C3711q) AbstractC3709o.m10968i(c3711q);
                i11 = c3711q2.f19866d;
                abstractC11583b = c3711q2.f19865c;
            }
            AbstractC6405j.m14275c(abstractC11583b);
            int iIndexOf = abstractC11583b.indexOf(obj);
            AbstractC11583b abstractC11583bMo20858q = iIndexOf != -1 ? abstractC11583b.mo20858q(iIndexOf) : abstractC11583b;
            z9 = false;
            if (abstractC11583bMo20858q.equals(abstractC11583b)) {
                return false;
            }
            C3711q c3711q3 = this.f19873a;
            AbstractC6405j.m14276d(c3711q3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (AbstractC3709o.f19855b) {
                abstractC3702hM10970k = AbstractC3709o.m10970k();
                C3711q c3711q4 = (C3711q) AbstractC3709o.m10982w(c3711q3, this, abstractC3702hM10970k);
                synchronized (obj2) {
                    int i12 = c3711q4.f19866d;
                    if (i12 == i11) {
                        c3711q4.f19865c = abstractC11583bMo20858q;
                        c3711q4.f19867e++;
                        c3711q4.f19866d = i12 + 1;
                        z9 = true;
                    }
                }
            }
            AbstractC3709o.m10973n(abstractC3702hM10970k, this);
        } while (!z9);
        return true;
    }
}
