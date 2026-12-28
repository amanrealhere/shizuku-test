package androidx.room;

import android.util.Log;
import java.util.LinkedHashMap;
import java.util.TreeMap;
import kotlin.jvm.internal.AbstractC6405j;
import p007a6.AbstractC0118a;

/* JADX INFO: renamed from: androidx.room.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0645h0 {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f3181a;

    public C0645h0(int i11) {
        switch (i11) {
            case 1:
                this.f3181a = new LinkedHashMap();
                break;
            default:
                this.f3181a = new LinkedHashMap();
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m2073a(AbstractC0118a migration) {
        AbstractC6405j.m14278f(migration, "migration");
        int i11 = migration.f305a;
        int i12 = migration.f306b;
        Integer numValueOf = Integer.valueOf(i11);
        LinkedHashMap linkedHashMap = this.f3181a;
        Object treeMap = linkedHashMap.get(numValueOf);
        if (treeMap == null) {
            treeMap = new TreeMap();
            linkedHashMap.put(numValueOf, treeMap);
        }
        TreeMap treeMap2 = (TreeMap) treeMap;
        if (treeMap2.containsKey(Integer.valueOf(i12))) {
            Log.w("ROOM", "Overriding migration " + treeMap2.get(Integer.valueOf(i12)) + " with " + migration);
        }
        treeMap2.put(Integer.valueOf(i12), migration);
    }
}
