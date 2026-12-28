package p342oc;

import p392qc.InterfaceC8568i;

/* JADX INFO: renamed from: oc.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7853a implements InterfaceC8568i, Comparable {
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(AbstractC7853a abstractC7853a) {
        Class<?> cls = getClass();
        Class<?> cls2 = abstractC7853a.getClass();
        return cls != cls2 ? cls.getName().compareTo(cls2.getName()) : mo16605d(abstractC7853a);
    }

    /* JADX INFO: renamed from: d */
    public abstract int mo16605d(AbstractC7853a abstractC7853a);

    /* JADX INFO: renamed from: e */
    public abstract String mo16606e();
}
