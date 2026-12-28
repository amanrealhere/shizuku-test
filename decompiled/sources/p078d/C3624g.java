package p078d;

import kotlin.Unit;
import p133f.AbstractC4446c;
import p133f.C4451h;

/* JADX INFO: renamed from: d.g */
/* JADX INFO: loaded from: classes.dex */
public final class C3624g extends AbstractC4446c {

    /* JADX INFO: renamed from: a */
    public final C3618a f19571a;

    public C3624g(C3618a c3618a) {
        this.f19571a = c3618a;
    }

    @Override // p133f.AbstractC4446c
    /* JADX INFO: renamed from: a */
    public final void mo1469a(Object obj) throws Exception {
        Unit unit;
        C4451h c4451h = this.f19571a.f19557a;
        if (c4451h != null) {
            c4451h.mo1469a(obj);
            unit = Unit.f28134a;
        } else {
            unit = null;
        }
        if (unit == null) {
            throw new IllegalStateException("Launcher has not been initialized");
        }
    }
}
