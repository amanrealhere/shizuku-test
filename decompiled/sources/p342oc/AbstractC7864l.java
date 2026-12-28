package p342oc;

/* JADX INFO: renamed from: oc.l */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7864l extends AbstractC7866n {

    /* JADX INFO: renamed from: a */
    public final int f32734a;

    public AbstractC7864l(int i11) {
        this.f32734a = i11;
    }

    @Override // p342oc.AbstractC7853a
    /* JADX INFO: renamed from: d */
    public final int mo16605d(AbstractC7853a abstractC7853a) {
        int i11 = ((AbstractC7864l) abstractC7853a).f32734a;
        int i12 = this.f32734a;
        if (i12 < i11) {
            return -1;
        }
        return i12 > i11 ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f32734a == ((AbstractC7864l) obj).f32734a;
    }

    @Override // p342oc.AbstractC7866n
    /* JADX INFO: renamed from: f */
    public final boolean mo16609f() {
        return true;
    }

    @Override // p342oc.AbstractC7866n
    /* JADX INFO: renamed from: g */
    public final int mo16610g() {
        return this.f32734a;
    }

    @Override // p342oc.AbstractC7866n
    /* JADX INFO: renamed from: h */
    public final long mo16611h() {
        return this.f32734a;
    }

    public final int hashCode() {
        return this.f32734a;
    }
}
