package p324nn;

import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.C2157e;
import com.samsung.android.lvmmanager.p065ai.direct.C2824b;
import com.samsung.android.p064ia.support.C2740a;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import java.util.HashMap;
import p348on.C7886d;
import tm.C9809a;

/* JADX INFO: renamed from: nn.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7563a {

    /* JADX INFO: renamed from: a */
    public static final HashMap f31662a;

    static {
        HashMap map = new HashMap();
        f31662a = map;
        map.put(C7886d.class, new C2824b(15));
    }

    /* JADX INFO: renamed from: a */
    public static C7569g m16099a(Throwable th2) {
        C9809a c9809a = new C9809a(28, false);
        c9809a.f40245b = new C7569g(0, "Not defined error. There is exception {" + th2 + ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT);
        int i11 = 13;
        f31662a.entrySet().stream().filter(new C2740a(i11, th2)).findFirst().ifPresent(new C2157e(i11, c9809a, th2));
        return (C7569g) c9809a.f40245b;
    }
}
