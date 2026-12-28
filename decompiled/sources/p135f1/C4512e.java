package p135f1;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6406k;

/* JADX INFO: renamed from: f1.e */
/* JADX INFO: loaded from: classes.dex */
public final class C4512e extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: b */
    public static final C4512e f22162b = new C4512e(2);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        InterfaceC4517j interfaceC4517j = (InterfaceC4517j) obj2;
        if (str.length() == 0) {
            return interfaceC4517j.toString();
        }
        return str + ArcCommonLog.TAG_COMMA + interfaceC4517j;
    }
}
