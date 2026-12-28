package p327nv;

import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p129ew.AbstractC4336w;
import p489uw.C10469b;
import p489uw.C10470c;

/* JADX INFO: renamed from: nv.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7661a {

    /* JADX INFO: renamed from: a */
    public static final LinkedHashSet f32107a;

    /* JADX INFO: renamed from: b */
    public static final C10469b f32108b;

    static {
        List<C10470c> listM15780j = AbstractC7333p.m15780j(AbstractC4336w.f21642a, AbstractC4336w.f21649h, AbstractC4336w.f21650i, AbstractC4336w.f21644c, AbstractC4336w.f21645d, AbstractC4336w.f21647f);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (C10470c topLevelFqName : listM15780j) {
            AbstractC6405j.m14278f(topLevelFqName, "topLevelFqName");
            linkedHashSet.add(new C10469b(topLevelFqName.m19761b(), topLevelFqName.f41884a.m19768g()));
        }
        f32107a = linkedHashSet;
        C10470c REPEATABLE_ANNOTATION = AbstractC4336w.f21648g;
        AbstractC6405j.m14277e(REPEATABLE_ANNOTATION, "REPEATABLE_ANNOTATION");
        f32108b = new C10469b(REPEATABLE_ANNOTATION.m19761b(), REPEATABLE_ANNOTATION.f41884a.m19768g());
    }
}
