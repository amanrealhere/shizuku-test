package p206i0;

import androidx.compose.foundation.lazy.layout.C0291a;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC6405j;
import p042c2.C1439j0;
import p042c2.InterfaceC1453o;
import p135f1.AbstractC4518k;

/* JADX INFO: renamed from: i0.n */
/* JADX INFO: loaded from: classes.dex */
public final class C5570n extends AbstractC4518k implements InterfaceC1453o {

    /* JADX INFO: renamed from: Z */
    public C0291a f25496Z;

    @Override // p042c2.InterfaceC1453o
    /* JADX INFO: renamed from: a */
    public final void mo3088a(C1439j0 c1439j0) {
        ArrayList arrayList = this.f25496Z.f1308h;
        if (arrayList.size() <= 0) {
            c1439j0.m3203a();
        } else {
            AbstractC2834b.m8509z(arrayList.get(0));
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5570n) && AbstractC6405j.m14274b(this.f25496Z, ((C5570n) obj).f25496Z);
    }

    public final int hashCode() {
        return this.f25496Z.hashCode();
    }

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: n0 */
    public final void mo3097n0() {
        this.f25496Z.getClass();
    }

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: o0 */
    public final void mo3098o0() {
        this.f25496Z.m768c();
    }

    public final String toString() {
        return "DisplayingDisappearingItemsNode(animator=" + this.f25496Z + ')';
    }
}
