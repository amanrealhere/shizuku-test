package p463ty;

import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12172v;

/* JADX INFO: renamed from: ty.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9903b {

    /* JADX INFO: renamed from: a */
    public static final int f40574a;

    static {
        Object objM20541a;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            AbstractC6405j.m14277e(property, "getProperty(...)");
            objM20541a = AbstractC12172v.m21695p(property);
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        if (objM20541a instanceof C6864m) {
            objM20541a = null;
        }
        Integer num = (Integer) objM20541a;
        f40574a = num != null ? num.intValue() : 2097152;
    }
}
