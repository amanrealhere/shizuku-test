package ac;

import java.io.Serializable;

/* JADX INFO: renamed from: ac.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0216b extends AbstractC0215a {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f662d = 0;

    /* JADX INFO: renamed from: e */
    public final Serializable f663e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0216b(int i11, Iterable[] iterableArr) {
        super(i11, 0);
        this.f663e = iterableArr;
    }

    @Override // ac.AbstractC0215a
    /* JADX INFO: renamed from: b */
    public final Object mo505b(int i11) {
        switch (this.f662d) {
            case 0:
                return ((Iterable[]) this.f663e)[i11].iterator();
            default:
                return ((AbstractC0220f) this.f663e).get(i11);
        }
    }

    public C0216b(AbstractC0220f abstractC0220f, int i11) {
        super(abstractC0220f.size(), i11);
        this.f663e = abstractC0220f;
    }
}
