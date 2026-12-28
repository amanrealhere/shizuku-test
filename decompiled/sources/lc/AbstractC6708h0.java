package lc;

import java.util.Collection;
import java.util.Iterator;
import p392qc.C8561b;

/* JADX INFO: renamed from: lc.h0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6708h0 extends AbstractC6698c0 {
    @Override // lc.AbstractC6698c0
    /* JADX INFO: renamed from: a */
    public final int mo14839a(AbstractC6717p abstractC6717p) {
        AbstractC6716o abstractC6716o = (AbstractC6716o) abstractC6717p;
        int iMo14823c = abstractC6716o.mo14823c() * abstractC6716o.m14857e();
        if (iMo14823c < 0) {
            throw new IllegalArgumentException("relative < 0");
        }
        int i11 = this.f29261d;
        if (i11 >= 0) {
            return i11 + iMo14823c;
        }
        throw new RuntimeException("fileOffset not yet set");
    }

    @Override // lc.AbstractC6698c0
    /* JADX INFO: renamed from: e */
    public final void mo14842e() {
        mo14832k();
        Iterator it = mo14831c().iterator();
        while (it.hasNext()) {
            ((AbstractC6717p) it.next()).mo14818a(this.f29259b);
        }
    }

    @Override // lc.AbstractC6698c0
    /* JADX INFO: renamed from: h */
    public final int mo14845h() {
        Collection collectionMo14831c = mo14831c();
        int size = collectionMo14831c.size();
        if (size == 0) {
            return 0;
        }
        return ((AbstractC6717p) collectionMo14831c.iterator().next()).mo14823c() * size;
    }

    @Override // lc.AbstractC6698c0
    /* JADX INFO: renamed from: j */
    public final void mo14847j(C8561b c8561b) {
        Iterator it = mo14831c().iterator();
        while (it.hasNext()) {
            ((AbstractC6717p) it.next()).mo14824d(this.f29259b, c8561b);
            c8561b.m17658a(this.f29260c);
        }
    }

    /* JADX INFO: renamed from: k */
    public abstract void mo14832k();
}
