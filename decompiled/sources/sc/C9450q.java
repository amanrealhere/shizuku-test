package sc;

import androidx.fragment.app.C0436e0;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p004a3.AbstractC0073a;
import p545x9.AbstractC11914v8;
import p548xc.InterfaceC12015a;
import p581yc.InterfaceC12799a;

/* JADX INFO: renamed from: sc.q */
/* JADX INFO: loaded from: classes.dex */
public final class C9450q extends AbstractC11914v8 {

    /* JADX INFO: renamed from: a */
    public final Set f38866a;

    /* JADX INFO: renamed from: b */
    public final Set f38867b;

    /* JADX INFO: renamed from: c */
    public final Set f38868c;

    /* JADX INFO: renamed from: d */
    public final Set f38869d;

    /* JADX INFO: renamed from: e */
    public final AbstractC11914v8 f38870e;

    public C9450q(C9434a c9434a, AbstractC11914v8 abstractC11914v8) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        Set<C9441h> set = c9434a.f38834b;
        Set set2 = c9434a.f38837e;
        for (C9441h c9441h : set) {
            int i11 = c9441h.f38855c;
            int i12 = c9441h.f38854b;
            boolean z9 = i11 == 0;
            Class cls = c9441h.f38853a;
            if (z9) {
                if (i12 == 2) {
                    hashSet4.add(cls);
                } else {
                    hashSet.add(cls);
                }
            } else if (i11 == 2) {
                hashSet3.add(cls);
            } else if (i12 == 2) {
                hashSet5.add(cls);
            } else {
                hashSet2.add(cls);
            }
        }
        if (!set2.isEmpty()) {
            hashSet.add(InterfaceC12015a.class);
        }
        this.f38866a = Collections.unmodifiableSet(hashSet);
        this.f38867b = Collections.unmodifiableSet(hashSet2);
        Collections.unmodifiableSet(hashSet3);
        this.f38868c = Collections.unmodifiableSet(hashSet4);
        this.f38869d = Collections.unmodifiableSet(hashSet5);
        this.f38870e = abstractC11914v8;
    }

    @Override // p545x9.AbstractC11914v8
    /* JADX INFO: renamed from: a */
    public final Object mo18602a(Class cls) {
        if (!this.f38866a.contains(cls)) {
            throw new C0436e0(AbstractC0073a.m161m("Attempting to request an undeclared dependency ", cls, "."), 12);
        }
        Object objMo18602a = this.f38870e.mo18602a(cls);
        if (!cls.equals(InterfaceC12015a.class)) {
            return objMo18602a;
        }
        return new C9449p();
    }

    @Override // p545x9.AbstractC11914v8
    /* JADX INFO: renamed from: b */
    public final InterfaceC12799a mo18596b(Class cls) {
        if (this.f38867b.contains(cls)) {
            return this.f38870e.mo18596b(cls);
        }
        throw new C0436e0(AbstractC0073a.m161m("Attempting to request an undeclared dependency Provider<", cls, ">."), 12);
    }

    @Override // p545x9.AbstractC11914v8
    /* JADX INFO: renamed from: c */
    public final Set mo18603c(Class cls) {
        if (this.f38868c.contains(cls)) {
            return this.f38870e.mo18603c(cls);
        }
        throw new C0436e0(AbstractC0073a.m161m("Attempting to request an undeclared dependency Set<", cls, ">."), 12);
    }

    @Override // p545x9.AbstractC11914v8
    /* JADX INFO: renamed from: d */
    public final InterfaceC12799a mo18597d(Class cls) {
        if (this.f38869d.contains(cls)) {
            return this.f38870e.mo18597d(cls);
        }
        throw new C0436e0(AbstractC0073a.m161m("Attempting to request an undeclared dependency Provider<Set<", cls, ">>."), 12);
    }
}
