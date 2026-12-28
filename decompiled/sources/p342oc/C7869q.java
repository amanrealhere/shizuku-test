package p342oc;

import p373pc.C8216a;
import p373pc.C8217b;
import p373pc.C8218c;

/* JADX INFO: renamed from: oc.q */
/* JADX INFO: loaded from: classes.dex */
public final class C7869q extends AbstractC7868p {

    /* JADX INFO: renamed from: c */
    public final C8216a f32739c;

    /* JADX INFO: renamed from: d */
    public C8216a f32740d;

    public C7869q(C7873u c7873u, C7870r c7870r) {
        super(c7873u, c7870r);
        this.f32739c = C8216a.m17313c(c7870r.f32742b.f32744a);
        this.f32740d = null;
    }

    @Override // p342oc.AbstractC7853a
    /* JADX INFO: renamed from: d */
    public final int mo16605d(AbstractC7853a abstractC7853a) {
        AbstractC7868p abstractC7868p = (AbstractC7868p) abstractC7853a;
        int iCompareTo = this.f32737a.compareTo(abstractC7868p.f32737a);
        if (iCompareTo == 0) {
            iCompareTo = this.f32738b.f32741a.compareTo(abstractC7868p.f32738b.f32741a);
        }
        return iCompareTo != 0 ? iCompareTo : this.f32739c.compareTo(((C7869q) abstractC7853a).f32739c);
    }

    @Override // p342oc.AbstractC7853a
    /* JADX INFO: renamed from: e */
    public final String mo16606e() {
        return "method";
    }

    /* JADX INFO: renamed from: f */
    public final int m16612f(boolean z9) {
        C8216a c8216a = this.f32739c;
        if (!z9) {
            if (this.f32740d == null) {
                C8218c c8218c = this.f32737a.f32748a;
                c8216a.getClass();
                String str = "(" + c8218c.f34720a + c8216a.f34646a.substring(1);
                Object[] objArr = c8216a.f34648c.f36185b;
                int length = objArr.length;
                C8217b c8217b = new C8217b(length + 1);
                c8217b.m17673e(0, c8218c);
                int i11 = 0;
                while (i11 < length) {
                    int i12 = i11 + 1;
                    c8217b.m17673e(i12, objArr[i11]);
                    i11 = i12;
                }
                c8217b.f36196a = false;
                this.f32740d = C8216a.m17314d(new C8216a(str, c8216a.f34647b, c8217b));
            }
            c8216a = this.f32740d;
        }
        C8217b c8217b2 = c8216a.f34648c;
        int length2 = c8217b2.f36185b.length;
        int iM17324e = 0;
        for (int i13 = 0; i13 < length2; i13++) {
            iM17324e += ((C8218c) c8217b2.m17672d(i13)).m17324e();
        }
        return iM17324e;
    }

    @Override // p373pc.InterfaceC8219d
    public final C8218c getType() {
        return this.f32739c.f34647b;
    }
}
