package p543x7;

import java.util.List;
import p048c8.C1592p;
import p048c8.C1593q;
import p087d8.AbstractC3957c;
import p498v7.C10718w;
import p576y7.AbstractC12280e;
import p576y7.InterfaceC12276a;

/* JADX INFO: renamed from: x7.s */
/* JADX INFO: loaded from: classes.dex */
public final class C11646s implements InterfaceC12276a, InterfaceC11630c {

    /* JADX INFO: renamed from: a */
    public final C10718w f45143a;

    /* JADX INFO: renamed from: b */
    public final AbstractC12280e f45144b;

    /* JADX INFO: renamed from: c */
    public C1593q f45145c;

    public C11646s(C10718w c10718w, AbstractC3957c abstractC3957c, C1592p c1592p) {
        this.f45143a = c10718w;
        AbstractC12280e abstractC12280eMo2684u0 = c1592p.f6500a.mo2684u0();
        this.f45144b = abstractC12280eMo2684u0;
        abstractC3957c.m11385d(abstractC12280eMo2684u0);
        abstractC12280eMo2684u0.m21809a(this);
    }

    /* JADX INFO: renamed from: d */
    public static int m20940d(int i11, int i12) {
        int i13 = i11 / i12;
        if ((i11 ^ i12) < 0 && i13 * i12 != i11) {
            i13--;
        }
        return i11 - (i13 * i12);
    }

    @Override // p576y7.InterfaceC12276a
    /* JADX INFO: renamed from: a */
    public final void mo11382a() {
        this.f45143a.invalidateSelf();
    }

    @Override // p543x7.InterfaceC11630c
    /* JADX INFO: renamed from: b */
    public final void mo11383b(List list, List list2) {
    }
}
