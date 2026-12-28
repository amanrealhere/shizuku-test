package p474u9;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import p077ct.InterfaceC3559t;

/* JADX INFO: renamed from: u9.v5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10285v5 {
    /* JADX INFO: renamed from: a */
    public static void m19547a(InterfaceC3559t interfaceC3559t, Function2 function2) {
        for (Map.Entry entry : interfaceC3559t.entries()) {
            function2.invoke((String) entry.getKey(), (List) entry.getValue());
        }
    }
}
