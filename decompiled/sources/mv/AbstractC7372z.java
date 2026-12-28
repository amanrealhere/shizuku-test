package mv;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p257k3.AbstractC6317a;
import p522w9.AbstractC11378wf;

/* JADX INFO: renamed from: mv.z */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7372z implements InterfaceC7353g {

    /* JADX INFO: renamed from: a */
    public final Method f30970a;

    /* JADX INFO: renamed from: b */
    public final List f30971b;

    /* JADX INFO: renamed from: c */
    public final Class f30972c;

    public AbstractC7372z(Method method, List list) {
        this.f30970a = method;
        this.f30971b = list;
        Class<?> returnType = method.getReturnType();
        AbstractC6405j.m14277e(returnType, "getReturnType(...)");
        this.f30972c = returnType;
    }

    @Override // mv.InterfaceC7353g
    /* JADX INFO: renamed from: a */
    public final List mo15791a() {
        return this.f30971b;
    }

    @Override // mv.InterfaceC7353g
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ Member mo15792b() {
        return null;
    }

    @Override // mv.InterfaceC7353g
    /* JADX INFO: renamed from: c */
    public final /* bridge */ boolean mo15793c() {
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final void m15798d(Object[] args) {
        AbstractC6405j.m14278f(args, "args");
        if (AbstractC11378wf.m20635a(this) == args.length) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("Callable expects ");
        sb2.append(AbstractC11378wf.m20635a(this));
        sb2.append(" arguments, but ");
        throw new IllegalArgumentException(AbstractC6317a.m14169m(sb2, args.length, " were provided."));
    }

    @Override // mv.InterfaceC7353g
    public final Type getReturnType() {
        return this.f30972c;
    }
}
