package mu;

import java.util.List;
import java.util.RandomAccess;
import p257k3.AbstractC6317a;
import p522w9.AbstractC11287rf;

/* JADX INFO: renamed from: mu.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C7316d extends AbstractC7318e implements RandomAccess {

    /* JADX INFO: renamed from: a */
    public final AbstractC7318e f30901a;

    /* JADX INFO: renamed from: b */
    public final int f30902b;

    /* JADX INFO: renamed from: c */
    public final int f30903c;

    public C7316d(AbstractC7318e abstractC7318e, int i11, int i12) {
        this.f30901a = abstractC7318e;
        this.f30902b = i11;
        AbstractC11287rf.m20551b(i11, i12, abstractC7318e.mo13558e());
        this.f30903c = i12 - i11;
    }

    @Override // mu.AbstractC7310a
    /* JADX INFO: renamed from: e */
    public final int mo13558e() {
        return this.f30903c;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        int i12 = this.f30903c;
        if (i11 < 0 || i11 >= i12) {
            throw new IndexOutOfBoundsException(AbstractC6317a.m14163g(i11, i12, "index: ", ", size: "));
        }
        return this.f30901a.get(this.f30902b + i11);
    }

    @Override // mu.AbstractC7318e, java.util.List
    public final List subList(int i11, int i12) {
        AbstractC11287rf.m20551b(i11, i12, this.f30903c);
        int i13 = this.f30902b;
        return new C7316d(this.f30901a, i11 + i13, i13 + i12);
    }
}
