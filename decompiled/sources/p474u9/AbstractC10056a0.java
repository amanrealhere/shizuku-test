package p474u9;

import androidx.room.C0645h0;
import androidx.room.DatabaseConfiguration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;

/* JADX INFO: renamed from: u9.a0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10056a0 {
    /* JADX WARN: Code duplicated, block: B:17:0x0022  */
    /* JADX WARN: Code duplicated, block: B:19:0x002e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0030  */
    /* JADX WARN: Code duplicated, block: B:21:0x003a  */
    /* JADX WARN: Code duplicated, block: B:24:0x0047  */
    /* JADX WARN: Code duplicated, block: B:27:0x0053  */
    /* JADX WARN: Code duplicated, block: B:30:0x0065  */
    /* JADX WARN: Code duplicated, block: B:45:0x0090 A[EDGE_INSN: B:45:0x0090->B:41:0x0090 BREAK  A[LOOP:0: B:11:0x0018->B:49:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x008d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0078 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0071 A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final List m19321a(C0645h0 c0645h0, int i11, int i12) {
        TreeMap treeMap;
        Pair pair;
        Iterator it;
        boolean z9;
        int iIntValue;
        TreeMap treeMap2;
        AbstractC6405j.m14278f(c0645h0, "<this>");
        LinkedHashMap linkedHashMap = c0645h0.f3181a;
        if (i11 == i12) {
            return C7339v.f30921a;
        }
        boolean z11 = i12 > i11;
        ArrayList arrayList = new ArrayList();
        do {
            if (!z11) {
                if (i11 <= i12) {
                    return arrayList;
                }
                if (z11) {
                    treeMap2 = (TreeMap) linkedHashMap.get(Integer.valueOf(i11));
                    if (treeMap2 == null) {
                        pair = null;
                    } else {
                        pair = new Pair(treeMap2, treeMap2.descendingKeySet());
                    }
                } else {
                    treeMap = (TreeMap) linkedHashMap.get(Integer.valueOf(i11));
                    if (treeMap == null) {
                        pair = null;
                    } else {
                        pair = new Pair(treeMap, treeMap.keySet());
                    }
                }
                if (pair == null) {
                    Map map = (Map) pair.f28131a;
                    it = ((Iterable) pair.f28132b).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            z9 = false;
                            break;
                            break;
                        }
                        iIntValue = ((Number) it.next()).intValue();
                        if (!z11) {
                            if (i11 + 1 <= iIntValue) {
                                continue;
                            }
                        } else if (i12 <= iIntValue) {
                            continue;
                        }
                    }
                } else {
                    break;
                    break;
                }
            } else {
                if (i11 >= i12) {
                    return arrayList;
                }
                if (z11) {
                    treeMap2 = (TreeMap) linkedHashMap.get(Integer.valueOf(i11));
                    if (treeMap2 == null) {
                        pair = null;
                    } else {
                        pair = new Pair(treeMap2, treeMap2.descendingKeySet());
                    }
                } else {
                    treeMap = (TreeMap) linkedHashMap.get(Integer.valueOf(i11));
                    if (treeMap == null) {
                        pair = null;
                    } else {
                        pair = new Pair(treeMap, treeMap.keySet());
                    }
                }
                if (pair == null) {
                    Map map2 = (Map) pair.f28131a;
                    it = ((Iterable) pair.f28132b).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            z9 = false;
                            break;
                        }
                        iIntValue = ((Number) it.next()).intValue();
                        if (!z11) {
                            if (i12 <= iIntValue && iIntValue < i11) {
                                Object obj = map2.get(Integer.valueOf(iIntValue));
                                AbstractC6405j.m14275c(obj);
                                arrayList.add(obj);
                                z9 = true;
                                i11 = iIntValue;
                                break;
                                break;
                            }
                        } else if (i11 + 1 <= iIntValue && iIntValue <= i12) {
                            Object obj2 = map2.get(Integer.valueOf(iIntValue));
                            AbstractC6405j.m14275c(obj2);
                            arrayList.add(obj2);
                            z9 = true;
                            i11 = iIntValue;
                            break;
                        }
                    }
                } else {
                    break;
                }
            }
        } while (z9);
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m19322b(DatabaseConfiguration databaseConfiguration, int i11, int i12) {
        AbstractC6405j.m14278f(databaseConfiguration, "<this>");
        if (i11 > i12 && databaseConfiguration.f3090l) {
            return false;
        }
        Set set = databaseConfiguration.f3091m;
        return databaseConfiguration.f3089k && (set == null || !set.contains(Integer.valueOf(i11)));
    }
}
