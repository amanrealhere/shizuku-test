package p474u9;

import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p113e6.InterfaceC4197a;

/* JADX INFO: renamed from: u9.d0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10089d0 {
    /* JADX INFO: renamed from: a */
    public static final int m19339a(InterfaceC4197a interfaceC4197a, String str) {
        AbstractC6405j.m14278f(interfaceC4197a, "<this>");
        int iM19340b = m19340b(interfaceC4197a, str);
        if (iM19340b >= 0) {
            return iM19340b;
        }
        int iM19340b2 = m19340b(interfaceC4197a, "`" + str + '`');
        if (iM19340b2 >= 0) {
            return iM19340b2;
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public static final int m19340b(InterfaceC4197a interfaceC4197a, String name) {
        AbstractC6405j.m14278f(interfaceC4197a, "<this>");
        AbstractC6405j.m14278f(name, "name");
        int columnCount = interfaceC4197a.getColumnCount();
        for (int i11 = 0; i11 < columnCount; i11++) {
            if (name.equals(interfaceC4197a.getColumnName(i11))) {
                return i11;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    public static final int m19341c(InterfaceC4197a stmt, String str) {
        AbstractC6405j.m14278f(stmt, "stmt");
        return m19339a(stmt, str);
    }

    /* JADX INFO: renamed from: d */
    public static final int m19342d(InterfaceC4197a stmt, String str) {
        AbstractC6405j.m14278f(stmt, "stmt");
        int iM19339a = m19339a(stmt, str);
        if (iM19339a >= 0) {
            return iM19339a;
        }
        int columnCount = stmt.getColumnCount();
        ArrayList arrayList = new ArrayList(columnCount);
        for (int i11 = 0; i11 < columnCount; i11++) {
            arrayList.add(stmt.getColumnName(i11));
        }
        throw new IllegalArgumentException("Column '" + str + "' does not exist. Available columns: [" + AbstractC7332o.m15727O(arrayList, null, null, null, null, 63) + ']');
    }
}
