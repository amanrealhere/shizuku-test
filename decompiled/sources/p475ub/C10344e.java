package p475ub;

import java.util.Comparator;
import java.util.Objects;

/* JADX INFO: renamed from: ub.e */
/* JADX INFO: loaded from: classes.dex */
public final class C10344e implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        if (Objects.equals(str, str2)) {
            return 0;
        }
        if (str == null) {
            return -1;
        }
        if (str2 == null) {
            return 1;
        }
        return str.compareTo(str2);
    }
}
