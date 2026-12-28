package p522w9;

import java.io.File;
import java.io.IOException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p233j4.C6042b;
import p233j4.C6055f0;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: w9.tb */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11320tb {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m20568a(File file, Function1 function1, AbstractC9529c abstractC9529c) throws IOException {
        C6055f0 c6055f0;
        if (abstractC9529c instanceof C6055f0) {
            c6055f0 = (C6055f0) abstractC9529c;
            int i11 = c6055f0.f27028s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6055f0.f27028s = i11 - Integer.MIN_VALUE;
            } else {
                c6055f0 = new C6055f0(abstractC9529c);
            }
        } else {
            c6055f0 = new C6055f0(abstractC9529c);
        }
        Object obj = c6055f0.f27027f;
        Object obj2 = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6055f0.f27028s;
        try {
            if (i12 != 0) {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                File file2 = c6055f0.f27026e;
                AbstractC11267qe.m20542b(obj);
                return obj;
            }
            AbstractC11267qe.m20542b(obj);
            c6055f0.f27026e = file;
            c6055f0.f27028s = 1;
            Object objInvoke = function1.invoke(c6055f0);
            return objInvoke == obj2 ? obj2 : objInvoke;
        } catch (IOException e2) {
            if (e2 instanceof C6042b) {
                throw e2;
            }
            AbstractC6405j.m14278f(file, "file");
            if (!file.exists()) {
                throw AbstractC11302sb.m20560b(file, e2);
            }
            if (file.isFile()) {
                if (file.canRead()) {
                    if (file.canWrite()) {
                        throw AbstractC11302sb.m20560b(file, e2);
                    }
                    throw AbstractC11302sb.m20560b(file, e2);
                }
                if (file.canWrite()) {
                    throw AbstractC11302sb.m20560b(file, e2);
                }
                throw AbstractC11302sb.m20560b(file, e2);
            }
            if (file.canRead()) {
                if (file.canWrite()) {
                    throw AbstractC11302sb.m20560b(file, e2);
                }
                throw AbstractC11302sb.m20560b(file, e2);
            }
            if (file.canWrite()) {
                throw AbstractC11302sb.m20560b(file, e2);
            }
            throw AbstractC11302sb.m20560b(file, e2);
        }
    }
}
