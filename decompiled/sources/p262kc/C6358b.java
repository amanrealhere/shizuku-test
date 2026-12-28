package p262kc;

import p240jc.AbstractC6130g;
import p240jc.AbstractC6134k;
import p240jc.C6145v;
import p392qc.C8561b;
import p522w9.AbstractC11374wb;

/* JADX INFO: renamed from: kc.b */
/* JADX INFO: loaded from: classes.dex */
public final class C6358b extends AbstractC11374wb {

    /* JADX INFO: renamed from: a */
    public static final C6358b f28061a = new C6358b();

    @Override // p522w9.AbstractC11374wb
    /* JADX INFO: renamed from: d */
    public final int mo14215d() {
        return 3;
    }

    @Override // p522w9.AbstractC11374wb
    /* JADX INFO: renamed from: i */
    public final String mo14217i(AbstractC6134k abstractC6134k) {
        return AbstractC11374wb.m20618c(abstractC6134k);
    }

    @Override // p522w9.AbstractC11374wb
    /* JADX INFO: renamed from: j */
    public final String mo14218j(AbstractC6134k abstractC6134k) {
        return AbstractC11374wb.m20617a(abstractC6134k);
    }

    @Override // p522w9.AbstractC11374wb
    /* JADX INFO: renamed from: k */
    public final boolean mo14219k(AbstractC6130g abstractC6130g) {
        return (abstractC6130g instanceof C6145v) && abstractC6130g.f27252d.f36185b.length == 0;
    }

    @Override // p522w9.AbstractC11374wb
    /* JADX INFO: renamed from: v */
    public final void mo14220v(C8561b c8561b, AbstractC6134k abstractC6134k) {
        int iM13921l = ((C6145v) abstractC6134k).m13921l();
        c8561b.m17667k(AbstractC11374wb.m20626p(abstractC6134k, 0));
        c8561b.m17667k((short) iM13921l);
        c8561b.m17667k((short) (iM13921l >> 16));
    }
}
