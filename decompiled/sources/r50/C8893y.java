package r50;

import java.lang.reflect.Array;
import java.util.Iterator;

/* JADX INFO: renamed from: r50.y */
/* JADX INFO: loaded from: classes2.dex */
public final class C8893y extends AbstractC8887s0 {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f37057d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractC8887s0 f37058e;

    public /* synthetic */ C8893y(AbstractC8887s0 abstractC8887s0, int i11) {
        this.f37057d = i11;
        this.f37058e = abstractC8887s0;
    }

    @Override // r50.AbstractC8887s0
    /* JADX INFO: renamed from: a */
    public final void mo18134a(C8873l0 c8873l0, Object obj) {
        switch (this.f37057d) {
            case 0:
                Iterable iterable = (Iterable) obj;
                if (iterable != null) {
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        this.f37058e.mo18134a(c8873l0, it.next());
                    }
                    break;
                }
                break;
            default:
                if (obj != null) {
                    int length = Array.getLength(obj);
                    for (int i11 = 0; i11 < length; i11++) {
                        this.f37058e.mo18134a(c8873l0, Array.get(obj, i11));
                    }
                    break;
                }
                break;
        }
    }
}
