package p342oc;

/* JADX INFO: renamed from: oc.m */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7865m extends AbstractC7866n {

    /* JADX INFO: renamed from: a */
    public final long f32735a;

    public AbstractC7865m(long j11) {
        this.f32735a = j11;
    }

    @Override // p342oc.AbstractC7853a
    /* JADX INFO: renamed from: d */
    public final int mo16605d(AbstractC7853a abstractC7853a) {
        long j11 = ((AbstractC7865m) abstractC7853a).f32735a;
        long j12 = this.f32735a;
        if (j12 < j11) {
            return -1;
        }
        return j12 > j11 ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f32735a == ((AbstractC7865m) obj).f32735a;
    }

    @Override // p342oc.AbstractC7866n
    /* JADX INFO: renamed from: f */
    public final boolean mo16609f() {
        long j11 = this.f32735a;
        return ((long) ((int) j11)) == j11;
    }

    @Override // p342oc.AbstractC7866n
    /* JADX INFO: renamed from: g */
    public final int mo16610g() {
        return (int) this.f32735a;
    }

    @Override // p342oc.AbstractC7866n
    /* JADX INFO: renamed from: h */
    public final long mo16611h() {
        return this.f32735a;
    }

    public final int hashCode() {
        long j11 = this.f32735a;
        return ((int) j11) ^ ((int) (j11 >> 32));
    }
}
