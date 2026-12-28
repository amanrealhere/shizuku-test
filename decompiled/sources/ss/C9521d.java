package ss;

import java.util.ArrayList;
import java.util.List;
import mu.AbstractC7337t;

/* JADX INFO: renamed from: ss.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C9521d extends AbstractC9520c implements InterfaceC9519b {

    /* JADX INFO: renamed from: a */
    public final ArrayList f39158a;

    public C9521d(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof C9521d) {
                AbstractC7337t.m15788r(arrayList, ((InterfaceC9519b) obj).mo18689a());
            } else {
                arrayList.add(obj);
            }
        }
        this.f39158a = arrayList;
    }

    @Override // ss.InterfaceC9519b
    /* JADX INFO: renamed from: a */
    public final List mo18689a() {
        return this.f39158a;
    }
}
