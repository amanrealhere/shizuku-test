package p131ey;

import androidx.lifecycle.C0548l0;
import kotlin.coroutines.Continuation;
import p086d7.C3952j;

/* JADX INFO: renamed from: ey.j1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4389j1 implements InterfaceC4386i1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f21813a;

    @Override // p131ey.InterfaceC4386i1
    /* JADX INFO: renamed from: a */
    public final InterfaceC4387j mo11855a(InterfaceC4404o1 interfaceC4404o1) {
        switch (this.f21813a) {
            case 0:
                return new C3952j(2, EnumC4380g1.START);
            default:
                return new C3952j(new C0548l0(interfaceC4404o1, (Continuation) null, 16));
        }
    }

    public final String toString() {
        switch (this.f21813a) {
            case 0:
                return "SharingStarted.Eagerly";
            default:
                return "SharingStarted.Lazily";
        }
    }
}
