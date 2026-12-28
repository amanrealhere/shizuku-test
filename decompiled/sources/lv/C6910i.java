package lv;

import java.lang.reflect.Method;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import p522w9.AbstractC11305se;

/* JADX INFO: renamed from: lv.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C6910i extends AbstractC11305se {

    /* JADX INFO: renamed from: a */
    public final List f29921a;

    public C6910i(Class jClass) {
        AbstractC6405j.m14278f(jClass, "jClass");
        Method[] declaredMethods = jClass.getDeclaredMethods();
        AbstractC6405j.m14277e(declaredMethods, "getDeclaredMethods(...)");
        this.f29921a = AbstractC7329l.m15677K(declaredMethods, new C6906h(0));
    }

    @Override // p522w9.AbstractC11305se
    /* JADX INFO: renamed from: a */
    public final String mo15075a() {
        return AbstractC7332o.m15727O(this.f29921a, "", "<init>(", ")V", C6886c.f29889s, 24);
    }
}
