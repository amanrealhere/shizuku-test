package lv;

import java.lang.reflect.Field;
import kotlin.jvm.internal.AbstractC6405j;
import p129ew.AbstractC4335v;
import p522w9.AbstractC11323te;
import p564xv.AbstractC12109d;

/* JADX INFO: renamed from: lv.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C6928n extends AbstractC11323te {

    /* JADX INFO: renamed from: a */
    public final Field f29951a;

    public C6928n(Field field) {
        AbstractC6405j.m14278f(field, "field");
        this.f29951a = field;
    }

    @Override // p522w9.AbstractC11323te
    /* JADX INFO: renamed from: a */
    public final String mo15106a() {
        StringBuilder sb2 = new StringBuilder();
        Field field = this.f29951a;
        String name = field.getName();
        AbstractC6405j.m14277e(name, "getName(...)");
        sb2.append(AbstractC4335v.m11791a(name));
        sb2.append("()");
        Class<?> type = field.getType();
        AbstractC6405j.m14277e(type, "getType(...)");
        sb2.append(AbstractC12109d.m21543b(type));
        return sb2.toString();
    }
}
