package p502vd;

import android.util.Log;
import ca.InterfaceC1606d;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import p009a8.C0175j;
import sc.C9450q;
import sc.InterfaceC9435b;

/* JADX INFO: renamed from: vd.d */
/* JADX INFO: loaded from: classes.dex */
public final class C10753d implements InterfaceC1606d, InterfaceC9435b {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C10753d f42902a = new C10753d();

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ C10753d f42903b = new C10753d();

    @Override // ca.InterfaceC1606d
    /* JADX INFO: renamed from: p */
    public void mo2961p(Exception exc) {
        C0175j c0175j = AbstractC10751b.f42897e;
        if (Log.isLoggable(c0175j.f505b, 6)) {
            Log.e("MobileVisionBase", c0175j.m408a("Error preloading model resource"), exc);
        }
    }

    @Override // sc.InterfaceC9435b
    /* JADX INFO: renamed from: w */
    public Object mo11427w(C9450q c9450q) {
        Set setMo18603c = c9450q.mo18603c(AbstractC10752c.class);
        C10753d c10753d = new C10753d();
        new HashMap();
        new HashMap();
        Iterator it = setMo18603c.iterator();
        if (it.hasNext()) {
            throw AbstractC2834b.m8490g(it);
        }
        return c10753d;
    }
}
