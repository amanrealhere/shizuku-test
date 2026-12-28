package p157fv;

import java.util.Random;

/* JADX INFO: renamed from: fv.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4891a extends AbstractC4894d {
    @Override // p157fv.AbstractC4894d
    /* JADX INFO: renamed from: a */
    public final int mo12347a(int i11) {
        return (mo12350f().nextInt() >>> (32 - i11)) & ((-i11) >> 31);
    }

    @Override // p157fv.AbstractC4894d
    /* JADX INFO: renamed from: b */
    public final int mo12348b() {
        return mo12350f().nextInt();
    }

    @Override // p157fv.AbstractC4894d
    /* JADX INFO: renamed from: d */
    public final long mo12349d() {
        return mo12350f().nextLong();
    }

    /* JADX INFO: renamed from: f */
    public abstract Random mo12350f();

    /* JADX INFO: renamed from: g */
    public final int m12351g(int i11) {
        return mo12350f().nextInt(i11);
    }
}
