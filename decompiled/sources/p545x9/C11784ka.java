package p545x9;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import t00.C9699a;

/* JADX INFO: renamed from: x9.ka */
/* JADX INFO: loaded from: classes.dex */
public final class C11784ka implements InterfaceC11772ja {

    /* JADX INFO: renamed from: a */
    public final ArrayList f45352a;

    public C11784ka(Context context, C11760ia c11760ia) {
        ArrayList arrayList = new ArrayList();
        this.f45352a = arrayList;
        c11760ia.getClass();
        arrayList.add(new C11808ma(context, c11760ia));
    }

    @Override // p545x9.InterfaceC11772ja
    /* JADX INFO: renamed from: a */
    public final void mo21083a(C9699a c9699a) {
        Iterator it = this.f45352a.iterator();
        while (it.hasNext()) {
            ((InterfaceC11772ja) it.next()).mo21083a(c9699a);
        }
    }
}
