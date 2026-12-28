package io.ktor.utils.p222io;

import java.lang.reflect.Constructor;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import lu.C6864m;
import p522w9.AbstractC11267qe;

/* JADX INFO: renamed from: io.ktor.utils.io.o0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C5801o0 extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f26234b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Constructor f26235c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5801o0(Constructor constructor, int i11) {
        super(1);
        this.f26234b = i11;
        this.f26235c = constructor;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object objM20541a;
        Object objM20541a2;
        Object objM20541a3;
        Object objM20541a4;
        switch (this.f26234b) {
            case 0:
                Throwable e2 = (Throwable) obj;
                AbstractC6405j.m14278f(e2, "e");
                try {
                    Object objNewInstance = this.f26235c.newInstance(e2.getMessage(), e2);
                    AbstractC6405j.m14276d(objNewInstance, "null cannot be cast to non-null type kotlin.Throwable");
                    objM20541a = (Throwable) objNewInstance;
                    break;
                } catch (Throwable th2) {
                    objM20541a = AbstractC11267qe.m20541a(th2);
                }
                if (objM20541a instanceof C6864m) {
                    objM20541a = null;
                }
                return (Throwable) objM20541a;
            case 1:
                Throwable e11 = (Throwable) obj;
                AbstractC6405j.m14278f(e11, "e");
                try {
                    Object objNewInstance2 = this.f26235c.newInstance(e11);
                    AbstractC6405j.m14276d(objNewInstance2, "null cannot be cast to non-null type kotlin.Throwable");
                    objM20541a2 = (Throwable) objNewInstance2;
                    break;
                } catch (Throwable th3) {
                    objM20541a2 = AbstractC11267qe.m20541a(th3);
                }
                if (objM20541a2 instanceof C6864m) {
                    objM20541a2 = null;
                }
                return (Throwable) objM20541a2;
            case 2:
                Throwable e12 = (Throwable) obj;
                AbstractC6405j.m14278f(e12, "e");
                try {
                    Object objNewInstance3 = this.f26235c.newInstance(e12.getMessage());
                    AbstractC6405j.m14276d(objNewInstance3, "null cannot be cast to non-null type kotlin.Throwable");
                    Throwable th4 = (Throwable) objNewInstance3;
                    th4.initCause(e12);
                    objM20541a3 = th4;
                    break;
                } catch (Throwable th5) {
                    objM20541a3 = AbstractC11267qe.m20541a(th5);
                }
                boolean z9 = objM20541a3 instanceof C6864m;
                Object obj2 = objM20541a3;
                if (z9) {
                    obj2 = null;
                }
                return (Throwable) obj2;
            default:
                Throwable e13 = (Throwable) obj;
                AbstractC6405j.m14278f(e13, "e");
                try {
                    Object objNewInstance4 = this.f26235c.newInstance(null);
                    AbstractC6405j.m14276d(objNewInstance4, "null cannot be cast to non-null type kotlin.Throwable");
                    Throwable th6 = (Throwable) objNewInstance4;
                    th6.initCause(e13);
                    objM20541a4 = th6;
                    break;
                } catch (Throwable th7) {
                    objM20541a4 = AbstractC11267qe.m20541a(th7);
                }
                return (Throwable) (objM20541a4 instanceof C6864m ? null : objM20541a4);
        }
    }
}
