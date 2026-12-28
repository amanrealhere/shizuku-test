package p081d2;

import java.util.List;
import p208i2.C5612i;
import p208i2.C5616m;
import p600z.AbstractC12944k;
import p600z.C12949p;
import p600z.C12950q;

/* JADX INFO: renamed from: d2.t1 */
/* JADX INFO: loaded from: classes.dex */
public final class C3800t1 {

    /* JADX INFO: renamed from: a */
    public final C5612i f20279a;

    /* JADX INFO: renamed from: b */
    public final C12950q f20280b;

    public C3800t1(C5616m c5616m, C12949p c12949p) {
        this.f20279a = c5616m.f25625d;
        int[] iArr = AbstractC12944k.f47866a;
        this.f20280b = new C12950q();
        List listM13124h = C5616m.m13124h(c5616m, 4);
        int size = listM13124h.size();
        for (int i11 = 0; i11 < size; i11++) {
            C5616m c5616m2 = (C5616m) listM13124h.get(i11);
            if (c12949p.m22451b(c5616m2.f25628g)) {
                this.f20280b.m22457a(c5616m2.f25628g);
            }
        }
    }
}
