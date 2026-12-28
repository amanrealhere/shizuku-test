package p367p5;

import androidx.recyclerview.widget.AbstractC0609n0;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: p5.p0 */
/* JADX INFO: loaded from: classes.dex */
public final class C8154p0 extends AbstractC8132e0 {

    /* JADX INFO: renamed from: a */
    public boolean f34478a = false;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC0609n0 f34479b;

    public C8154p0(AbstractC0609n0 abstractC0609n0) {
        this.f34479b = abstractC0609n0;
    }

    @Override // p367p5.AbstractC8132e0
    /* JADX INFO: renamed from: a */
    public final void mo17261a(int i11) {
        if (i11 == 0 && this.f34478a) {
            this.f34478a = false;
            this.f34479b.m2015c();
        }
    }

    @Override // p367p5.AbstractC8132e0
    /* JADX INFO: renamed from: b */
    public final void mo17262b(RecyclerView recyclerView, int i11, int i12) {
        if (i11 == 0 && i12 == 0) {
            return;
        }
        this.f34478a = true;
    }
}
