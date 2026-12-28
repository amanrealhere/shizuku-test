package p041c1;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6406k;
import mu.AbstractC7313b0;
import mu.AbstractC7333p;
import p180h0.C5222v;
import p450t0.C9691x0;

/* JADX INFO: renamed from: c1.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1319d extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: c */
    public static final C1319d f5440c;

    /* JADX INFO: renamed from: d */
    public static final C1319d f5441d;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f5442b;

    static {
        int i11 = 2;
        f5440c = new C1319d(i11, 0);
        f5441d = new C1319d(i11, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1319d(int i11, int i12) {
        super(i11);
        this.f5442b = i12;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC1325j interfaceC1325j;
        switch (this.f5442b) {
            case 0:
                C1323h c1323h = (C1323h) obj2;
                LinkedHashMap linkedHashMapM15646m = AbstractC7313b0.m15646m(c1323h.f5453a);
                for (C1321f c1321f : c1323h.f5454b.values()) {
                    Object obj3 = c1321f.f5446a;
                    if (c1321f.f5447b) {
                        Map mapM3042d = c1321f.f5448c.m3042d();
                        if (mapM3042d.isEmpty()) {
                            linkedHashMapM15646m.remove(obj3);
                        } else {
                            linkedHashMapM15646m.put(obj3, mapM3042d);
                        }
                    }
                }
                if (linkedHashMapM15646m.isEmpty()) {
                    return null;
                }
                return linkedHashMapM15646m;
            case 1:
                return obj2;
            default:
                C1317b c1317b = (C1317b) obj;
                C5222v c5222v = (C5222v) obj2;
                List listM15780j = AbstractC7333p.m15780j(Integer.valueOf(((C9691x0) c5222v.f24399d.f23660d).m18965d()), Integer.valueOf(((C9691x0) c5222v.f24399d.f23658b).m18965d()));
                int size = listM15780j.size();
                for (int i11 = 0; i11 < size; i11++) {
                    Object obj4 = listM15780j.get(i11);
                    if (obj4 != null && (interfaceC1325j = c1317b.f5434b) != null && !interfaceC1325j.mo3040b(obj4)) {
                        throw new IllegalArgumentException("item can't be saved");
                    }
                }
                if (listM15780j.isEmpty()) {
                    return null;
                }
                return new ArrayList(listM15780j);
        }
    }
}
