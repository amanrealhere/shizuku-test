package lc;

/* JADX INFO: renamed from: lc.o */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6716o extends AbstractC6717p {

    /* JADX INFO: renamed from: a */
    public int f29299a = -1;

    /* JADX INFO: renamed from: e */
    public final int m14857e() {
        int i11 = this.f29299a;
        if (i11 >= 0) {
            return i11;
        }
        throw new RuntimeException("index not yet set");
    }

    /* JADX INFO: renamed from: f */
    public final String m14858f() {
        return "[" + Integer.toHexString(this.f29299a) + ']';
    }

    /* JADX INFO: renamed from: g */
    public final void m14859g(int i11) {
        if (this.f29299a != -1) {
            throw new RuntimeException("index already set");
        }
        this.f29299a = i11;
    }
}
