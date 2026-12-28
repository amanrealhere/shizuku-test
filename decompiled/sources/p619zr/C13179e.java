package p619zr;

import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import p077ct.AbstractC3558s;
import p077ct.C3540a;
import p080d1.C3689a;
import p154fs.InterfaceC4875u;
import p334o2.C7774e;

/* JADX INFO: renamed from: zr.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C13179e {

    /* JADX INFO: renamed from: g */
    public boolean f48417g;

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f48411a = new LinkedHashMap();

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f48412b = new LinkedHashMap();

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap f48413c = new LinkedHashMap();

    /* JADX INFO: renamed from: d */
    public final C13175a f48414d = C13175a.f48392d;

    /* JADX INFO: renamed from: e */
    public boolean f48415e = true;

    /* JADX INFO: renamed from: f */
    public boolean f48416f = true;

    /* JADX INFO: renamed from: h */
    public final boolean f48418h = AbstractC3558s.f19391c;

    /* JADX INFO: renamed from: a */
    public final void m22664a(InterfaceC4875u interfaceC4875u, Function1 function1) {
        C3540a key = interfaceC4875u.getKey();
        LinkedHashMap linkedHashMap = this.f48412b;
        linkedHashMap.put(interfaceC4875u.getKey(), new C3689a(3, (Function1) linkedHashMap.get(key), function1));
        C3540a key2 = interfaceC4875u.getKey();
        LinkedHashMap linkedHashMap2 = this.f48411a;
        if (linkedHashMap2.containsKey(key2)) {
            return;
        }
        linkedHashMap2.put(interfaceC4875u.getKey(), new C7774e(11, interfaceC4875u));
    }
}
