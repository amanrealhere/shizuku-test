package p511vw;

import java.io.Serializable;
import java.util.Collections;

/* JADX INFO: renamed from: vw.p */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10839p extends AbstractC10811a implements Serializable {
    /* JADX INFO: renamed from: g */
    public static C10838o m20220g(AbstractC10811a abstractC10811a, AbstractC10811a abstractC10811a2, int i11, EnumC10834l0 enumC10834l0, Class cls) {
        return new C10838o(abstractC10811a, Collections.EMPTY_LIST, abstractC10811a2, new C10837n(i11, enumC10834l0, true), cls);
    }

    /* JADX INFO: renamed from: h */
    public static C10838o m20221h(AbstractC10811a abstractC10811a, Object obj, AbstractC10811a abstractC10811a2, int i11, EnumC10834l0 enumC10834l0, Class cls) {
        return new C10838o(abstractC10811a, obj, abstractC10811a2, new C10837n(i11, enumC10834l0, false), cls);
    }
}
