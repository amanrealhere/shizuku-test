package p003a2;

import p274l1.C6521f;

/* JADX INFO: renamed from: a2.o0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0047o0 implements InterfaceC0033h1 {

    /* JADX INFO: renamed from: b */
    public static final C0047o0 f92b = new C0047o0(0);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f93a;

    public /* synthetic */ C0047o0(int i11) {
        this.f93a = i11;
    }

    /* JADX INFO: renamed from: a */
    public long m112a(long j11, long j12) {
        switch (this.f93a) {
            case 1:
                float fMax = Math.max(C6521f.m14539d(j12) / C6521f.m14539d(j11), C6521f.m14537b(j12) / C6521f.m14537b(j11));
                return AbstractC0015b1.m57a(fMax, fMax);
            case 2:
                float fMin = Math.min(C6521f.m14539d(j12) / C6521f.m14539d(j11), C6521f.m14537b(j12) / C6521f.m14537b(j11));
                return AbstractC0015b1.m57a(fMin, fMin);
            default:
                if (C6521f.m14539d(j11) <= C6521f.m14539d(j12) && C6521f.m14537b(j11) <= C6521f.m14537b(j12)) {
                    return AbstractC0015b1.m57a(1.0f, 1.0f);
                }
                float fMin2 = Math.min(C6521f.m14539d(j12) / C6521f.m14539d(j11), C6521f.m14537b(j12) / C6521f.m14537b(j11));
                return AbstractC0015b1.m57a(fMin2, fMin2);
        }
    }

    @Override // p003a2.InterfaceC0033h1
    /* JADX INFO: renamed from: l */
    public boolean mo95l(Object obj, Object obj2) {
        return false;
    }

    @Override // p003a2.InterfaceC0033h1
    /* JADX INFO: renamed from: p */
    public void mo96p(C0030g1 c0030g1) {
        c0030g1.clear();
    }

    public String toString() {
        switch (this.f93a) {
            case 4:
                return "ReusedSlotId";
            default:
                return super.toString();
        }
    }
}
