package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.lifecycle.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0520b {

    /* JADX INFO: renamed from: a */
    public final HashMap f2119a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final HashMap f2120b;

    public C0520b(HashMap map) {
        this.f2120b = map;
        for (Map.Entry entry : map.entrySet()) {
            EnumC0553o enumC0553o = (EnumC0553o) entry.getValue();
            List arrayList = (List) this.f2119a.get(enumC0553o);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f2119a.put(enumC0553o, arrayList);
            }
            arrayList.add((C0523c) entry.getKey());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m1486a(List list, LifecycleOwner lifecycleOwner, EnumC0553o enumC0553o, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                C0523c c0523c = (C0523c) list.get(size);
                Method method = c0523c.f2123b;
                try {
                    int i11 = c0523c.f2122a;
                    if (i11 == 0) {
                        method.invoke(obj, null);
                    } else if (i11 == 1) {
                        method.invoke(obj, lifecycleOwner);
                    } else if (i11 == 2) {
                        method.invoke(obj, lifecycleOwner, enumC0553o);
                    }
                } catch (IllegalAccessException e2) {
                    throw new RuntimeException(e2);
                } catch (InvocationTargetException e11) {
                    throw new RuntimeException("Failed to call observer method", e11.getCause());
                }
            }
        }
    }
}
