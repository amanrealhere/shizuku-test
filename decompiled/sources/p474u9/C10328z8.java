package p474u9;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import t00.C9699a;

/* JADX INFO: renamed from: u9.z8 */
/* JADX INFO: loaded from: classes.dex */
public final class C10328z8 implements InterfaceC10065a9 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f41433a;

    public C10328z8(Context context, C10318y8 c10318y8) {
        ArrayList arrayList = new ArrayList();
        this.f41433a = arrayList;
        c10318y8.getClass();
        arrayList.add(new C10098d9(context, c10318y8));
    }

    @Override // p474u9.InterfaceC10065a9
    /* JADX INFO: renamed from: a */
    public final void mo19326a(C9699a c9699a) {
        Iterator it = this.f41433a.iterator();
        while (it.hasNext()) {
            ((InterfaceC10065a9) it.next()).mo19326a(c9699a);
        }
    }
}
