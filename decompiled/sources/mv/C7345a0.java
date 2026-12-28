package mv;

import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;

/* JADX INFO: renamed from: mv.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7345a0 implements InterfaceC7353g {

    /* JADX INFO: renamed from: a */
    public static final C7345a0 f30926a = new C7345a0();

    @Override // mv.InterfaceC7353g
    /* JADX INFO: renamed from: a */
    public final List mo15791a() {
        return C7339v.f30921a;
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

    @Override // mv.InterfaceC7353g
    public final Object call(Object[] args) {
        AbstractC6405j.m14278f(args, "args");
        throw new UnsupportedOperationException("call/callBy are not supported for this declaration.");
    }

    @Override // mv.InterfaceC7353g
    public final Type getReturnType() {
        Class TYPE = Void.TYPE;
        AbstractC6405j.m14277e(TYPE, "TYPE");
        return TYPE;
    }
}
