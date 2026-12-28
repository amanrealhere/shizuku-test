package st;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import p545x9.AbstractC11687c9;
import p545x9.AbstractC11936x6;

/* JADX INFO: renamed from: st.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C9526a extends AbstractC11687c9 {

    /* JADX INFO: renamed from: a */
    public final HashSet f39163a = new HashSet();

    static {
        Map map = Collections.EMPTY_MAP;
        AbstractC11936x6.m21322a(map, "numbersOfLatencySampledSpans");
        Map mapUnmodifiableMap = Collections.unmodifiableMap(new HashMap(map));
        Map mapUnmodifiableMap2 = Collections.unmodifiableMap(new HashMap(map));
        if (mapUnmodifiableMap == null) {
            throw new NullPointerException("Null numbersOfLatencySampledSpans");
        }
        if (mapUnmodifiableMap2 == null) {
            throw new NullPointerException("Null numbersOfErrorSampledSpans");
        }
    }
}
