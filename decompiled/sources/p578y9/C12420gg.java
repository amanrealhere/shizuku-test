package p578y9;

import ac.C0222h;
import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: y9.gg */
/* JADX INFO: loaded from: classes.dex */
public final class C12420gg implements InterfaceC12402fg {

    /* JADX INFO: renamed from: a */
    public final ArrayList f46709a;

    public C12420gg(Context context, C12384eg c12384eg) {
        ArrayList arrayList = new ArrayList();
        this.f46709a = arrayList;
        c12384eg.getClass();
        arrayList.add(new C12509lg(context, c12384eg));
    }

    @Override // p578y9.InterfaceC12402fg
    /* JADX INFO: renamed from: a */
    public final void mo21918a(C0222h c0222h) {
        Iterator it = this.f46709a.iterator();
        while (it.hasNext()) {
            ((InterfaceC12402fg) it.next()).mo21918a(c0222h);
        }
    }
}
