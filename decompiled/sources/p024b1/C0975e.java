package p024b1;

import p450t0.AbstractC9635e1;
import p450t0.InterfaceC9628c2;
import p450t0.InterfaceC9631d1;
import p570y0.C12190c;
import p570y0.C12198k;

/* JADX INFO: renamed from: b1.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0975e extends C12190c implements InterfaceC9631d1 {

    /* JADX INFO: renamed from: d */
    public static final C0975e f4108d = new C0975e(C12198k.f46177e, 0);

    @Override // p570y0.C12190c, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof AbstractC9635e1) {
            return super.containsKey((AbstractC9635e1) obj);
        }
        return false;
    }

    @Override // mu.AbstractC7320f, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof InterfaceC9628c2) {
            return super.containsValue((InterfaceC9628c2) obj);
        }
        return false;
    }

    @Override // p570y0.C12190c, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof AbstractC9635e1) {
            return (InterfaceC9628c2) super.get((AbstractC9635e1) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof AbstractC9635e1) ? obj2 : (InterfaceC9628c2) super.getOrDefault((AbstractC9635e1) obj, (InterfaceC9628c2) obj2);
    }
}
