package jo;

import androidx.room.C0683w0;
import java.util.Map;
import java.util.TreeMap;
import kotlin.jvm.internal.AbstractC6405j;
import p316n5.C7480a;

/* JADX INFO: renamed from: jo.q */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6179q {

    /* JADX INFO: renamed from: a */
    public static volatile C7480a f27495a;

    /* JADX INFO: renamed from: b */
    public static volatile C7480a f27496b;

    /* JADX INFO: renamed from: a */
    public static C0683w0 m13983a(int i11, String query) {
        AbstractC6405j.m14278f(query, "query");
        TreeMap treeMap = C0683w0.f3309L;
        synchronized (treeMap) {
            Map.Entry entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i11));
            if (entryCeilingEntry == null) {
                C0683w0 c0683w0 = new C0683w0(i11);
                c0683w0.f3312b = query;
                c0683w0.f3310H = i11;
                return c0683w0;
            }
            treeMap.remove(entryCeilingEntry.getKey());
            C0683w0 c0683w1 = (C0683w0) entryCeilingEntry.getValue();
            c0683w1.getClass();
            c0683w1.f3312b = query;
            c0683w1.f3310H = i11;
            return c0683w1;
        }
    }
}
