package p608z8;

import android.util.SparseArray;
import java.util.HashMap;
import p319n8.EnumC7515c;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: z8.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC13069a {

    /* JADX INFO: renamed from: a */
    public static final SparseArray f48237a = new SparseArray();

    /* JADX INFO: renamed from: b */
    public static final HashMap f48238b;

    static {
        HashMap map = new HashMap();
        f48238b = map;
        map.put(EnumC7515c.DEFAULT, 0);
        map.put(EnumC7515c.VERY_LOW, 1);
        map.put(EnumC7515c.HIGHEST, 2);
        for (EnumC7515c enumC7515c : map.keySet()) {
            f48237a.append(((Integer) f48238b.get(enumC7515c)).intValue(), enumC7515c);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m22555a(EnumC7515c enumC7515c) {
        Integer num = (Integer) f48238b.get(enumC7515c);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + enumC7515c);
    }

    /* JADX INFO: renamed from: b */
    public static EnumC7515c m22556b(int i11) {
        EnumC7515c enumC7515c = (EnumC7515c) f48237a.get(i11);
        if (enumC7515c != null) {
            return enumC7515c;
        }
        throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "Unknown Priority for value "));
    }
}
