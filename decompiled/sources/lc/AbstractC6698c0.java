package lc;

import java.util.Collection;
import p392qc.C8561b;

/* JADX INFO: renamed from: lc.c0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6698c0 {

    /* JADX INFO: renamed from: a */
    public final String f29258a;

    /* JADX INFO: renamed from: b */
    public final C6703f f29259b;

    /* JADX INFO: renamed from: c */
    public final int f29260c;

    /* JADX INFO: renamed from: d */
    public int f29261d;

    /* JADX INFO: renamed from: e */
    public boolean f29262e;

    public AbstractC6698c0(String str, C6703f c6703f, int i11) {
        if (i11 <= 0 || ((i11 - 1) & i11) != 0) {
            throw new IllegalArgumentException("invalid alignment");
        }
        this.f29258a = str;
        this.f29259b = c6703f;
        this.f29260c = i11;
        this.f29261d = -1;
        this.f29262e = false;
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo14839a(AbstractC6717p abstractC6717p);

    /* JADX INFO: renamed from: b */
    public final int m14840b() {
        int i11 = this.f29261d;
        if (i11 >= 0) {
            return i11;
        }
        throw new RuntimeException("fileOffset not set");
    }

    /* JADX INFO: renamed from: c */
    public abstract Collection mo14831c();

    /* JADX INFO: renamed from: d */
    public final void m14841d() {
        m14844g();
        mo14842e();
        this.f29262e = true;
    }

    /* JADX INFO: renamed from: e */
    public abstract void mo14842e();

    /* JADX INFO: renamed from: f */
    public final void m14843f() {
        if (!this.f29262e) {
            throw new RuntimeException("not prepared");
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m14844g() {
        if (this.f29262e) {
            throw new RuntimeException("already prepared");
        }
    }

    /* JADX INFO: renamed from: h */
    public abstract int mo14845h();

    /* JADX INFO: renamed from: i */
    public final void m14846i(C8561b c8561b) {
        m14843f();
        c8561b.m17658a(this.f29260c);
        int i11 = c8561b.f36180c;
        int i12 = this.f29261d;
        if (i12 < 0) {
            this.f29261d = i11;
        } else if (i12 != i11) {
            throw new RuntimeException("alignment mismatch: for " + this + ", at " + i11 + ", but expected " + this.f29261d);
        }
        if (c8561b.m17661d()) {
            String str = this.f29258a;
            if (str != null) {
                c8561b.m17659b(0, "\n" + str + ":");
            } else if (i11 != 0) {
                c8561b.m17659b(0, "\n");
            }
        }
        mo14847j(c8561b);
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo14847j(C8561b c8561b);
}
