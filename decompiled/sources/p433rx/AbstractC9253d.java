package p433rx;

import bv.InterfaceC1205a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import mu.AbstractC7333p;
import p295lx.C6993i0;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: rx.d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9253d implements Iterable, InterfaceC1205a {

    /* JADX INFO: renamed from: a */
    public AbstractC9250a f38177a;

    /* JADX INFO: renamed from: e */
    public static String m18494e(AbstractC9250a abstractC9250a, int i11, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Race condition happened, the size of ArrayMap is " + i11 + " but it isn't an `" + str + '`');
        sb2.append('\n');
        StringBuilder sb3 = new StringBuilder("Type: ");
        sb3.append(abstractC9250a.getClass());
        sb2.append(sb3.toString());
        sb2.append('\n');
        StringBuilder sb4 = new StringBuilder();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) C6993i0.f30074b.f28242b;
        sb4.append("[\n");
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(abstractC9250a, 10));
        int i12 = 0;
        for (Object obj : abstractC9250a) {
            int i13 = i12 + 1;
            Object obj2 = null;
            if (i12 < 0) {
                AbstractC7333p.m15785o();
                throw null;
            }
            for (Object obj3 : concurrentHashMap.entrySet()) {
                if (((Number) ((Map.Entry) obj3).getValue()).intValue() == i12) {
                    obj2 = obj3;
                    break;
                }
            }
            sb4.append("  " + ((Map.Entry) obj2) + '[' + i12 + "]: " + obj);
            sb4.append('\n');
            arrayList.add(sb4);
            i12 = i13;
        }
        sb2.append("Content: " + AbstractC8471a.m17550k(sb4, "]", '\n'));
        sb2.append('\n');
        return sb2.toString();
    }

    public final boolean isEmpty() {
        return this.f38177a.mo18492e() == 0;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f38177a.iterator();
    }
}
