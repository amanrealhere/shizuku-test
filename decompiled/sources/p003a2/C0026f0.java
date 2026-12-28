package p003a2;

import p042c2.AbstractC1475v0;
import p081d2.C3790r;
import p494v2.EnumC10649j;

/* JADX INFO: renamed from: a2.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0026f0 extends AbstractC0053r0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f78b;

    /* JADX INFO: renamed from: c */
    public final Object f79c;

    public /* synthetic */ C0026f0(int i11, Object obj) {
        this.f78b = i11;
        this.f79c = obj;
    }

    @Override // p003a2.AbstractC0053r0
    /* JADX INFO: renamed from: b */
    public final EnumC10649j mo80b() {
        switch (this.f78b) {
            case 0:
                return ((AbstractC1475v0) this.f79c).getLayoutDirection();
            default:
                return ((C3790r) this.f79c).getLayoutDirection();
        }
    }

    @Override // p003a2.AbstractC0053r0
    /* JADX INFO: renamed from: c */
    public final int mo81c() {
        switch (this.f78b) {
            case 0:
                return ((AbstractC1475v0) this.f79c).m132W();
            default:
                return ((C3790r) this.f79c).getRoot().f5764q2.f5926r.f104a;
        }
    }
}
