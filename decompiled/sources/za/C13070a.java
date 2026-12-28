package za;

import androidx.core.widget.InterfaceC0326m;
import androidx.core.widget.NestedScrollView;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import p546xa.C12004u;

/* JADX INFO: renamed from: za.a */
/* JADX INFO: loaded from: classes.dex */
public final class C13070a implements InterfaceC0326m {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C13071b f48239a;

    public C13070a(C13071b c13071b) {
        this.f48239a = c13071b;
    }

    @Override // androidx.core.widget.InterfaceC0326m
    /* JADX INFO: renamed from: a */
    public final void mo881a(NestedScrollView nestedScrollView, int i11, int i12, int i13, int i14) {
        C13071b c13071b = this.f48239a;
        if (c13071b.f48242c) {
            return;
        }
        int i15 = i12 - i14;
        Iterator it = c13071b.f48241b.iterator();
        while (it.hasNext()) {
            C12004u c12004u = (C12004u) ((WeakReference) it.next()).get();
            if (c12004u == null) {
                it.remove();
            } else {
                c12004u.m21418c(i15);
            }
        }
    }
}
