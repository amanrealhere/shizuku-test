package lv;

import java.lang.reflect.Constructor;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p522w9.AbstractC11305se;

/* JADX INFO: renamed from: lv.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C6914j extends AbstractC11305se {

    /* JADX INFO: renamed from: a */
    public final Constructor f29925a;

    public C6914j(Constructor constructor) {
        AbstractC6405j.m14278f(constructor, "constructor");
        this.f29925a = constructor;
    }

    @Override // p522w9.AbstractC11305se
    /* JADX INFO: renamed from: a */
    public final String mo15075a() {
        Class<?>[] parameterTypes = this.f29925a.getParameterTypes();
        AbstractC6405j.m14277e(parameterTypes, "getParameterTypes(...)");
        return AbstractC7329l.m15671E(parameterTypes, "", "<init>(", ")V", C6886c.f29876H, 24);
    }
}
