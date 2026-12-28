package p299m1;

import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: renamed from: m1.h */
/* JADX INFO: loaded from: classes.dex */
public final class C7051h implements InterfaceC7042c0 {

    /* JADX INFO: renamed from: a */
    public final Path f30180a;

    /* JADX INFO: renamed from: b */
    public RectF f30181b;

    /* JADX INFO: renamed from: c */
    public float[] f30182c;

    public C7051h(Path path) {
        this.f30180a = path;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m15292c(InterfaceC7042c0 interfaceC7042c0, InterfaceC7042c0 interfaceC7042c1, int i11) {
        Path.Op op2;
        if (i11 == 0) {
            op2 = Path.Op.DIFFERENCE;
        } else if (i11 == 1) {
            op2 = Path.Op.INTERSECT;
        } else if (i11 == 4) {
            op2 = Path.Op.REVERSE_DIFFERENCE;
        } else {
            op2 = i11 == 2 ? Path.Op.UNION : Path.Op.XOR;
        }
        if (!(interfaceC7042c0 instanceof C7051h)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path path = ((C7051h) interfaceC7042c0).f30180a;
        if (interfaceC7042c1 instanceof C7051h) {
            return this.f30180a.op(path, ((C7051h) interfaceC7042c1).f30180a, op2);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    /* JADX INFO: renamed from: d */
    public final void m15293d() {
        this.f30180a.reset();
    }
}
