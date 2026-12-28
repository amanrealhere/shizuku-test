package p522w9;

import ac.C0222h;
import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: w9.sg */
/* JADX INFO: loaded from: classes.dex */
public final class C11307sg implements InterfaceC11288rg {

    /* JADX INFO: renamed from: a */
    public final ArrayList f44168a;

    public C11307sg(Context context, C11269qg c11269qg) {
        ArrayList arrayList = new ArrayList();
        this.f44168a = arrayList;
        c11269qg.getClass();
        arrayList.add(new C11415yg(context, c11269qg));
    }

    @Override // p522w9.InterfaceC11288rg
    /* JADX INFO: renamed from: a */
    public final void mo20552a(C0222h c0222h) {
        Iterator it = this.f44168a.iterator();
        while (it.hasNext()) {
            ((InterfaceC11288rg) it.next()).mo20552a(c0222h);
        }
    }
}
