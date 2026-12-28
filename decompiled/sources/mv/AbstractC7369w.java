package mv;

import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7333p;
import p086d7.C3953k;
import p257k3.AbstractC6317a;
import p522w9.AbstractC11378wf;

/* JADX INFO: renamed from: mv.w */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7369w implements InterfaceC7353g {

    /* JADX INFO: renamed from: a */
    public final Member f30965a;

    /* JADX INFO: renamed from: b */
    public final Type f30966b;

    /* JADX INFO: renamed from: c */
    public final Class f30967c;

    /* JADX INFO: renamed from: d */
    public final List f30968d;

    public AbstractC7369w(Member member, Type type, Class cls, Type[] typeArr) {
        List listM15681O;
        this.f30965a = member;
        this.f30966b = type;
        this.f30967c = cls;
        if (cls != null) {
            C3953k c3953k = new C3953k(2);
            c3953k.m11379a(cls);
            c3953k.m11380b(typeArr);
            ArrayList arrayList = c3953k.f20573a;
            listM15681O = AbstractC7333p.m15780j(arrayList.toArray(new Type[arrayList.size()]));
        } else {
            listM15681O = AbstractC7329l.m15681O(typeArr);
        }
        this.f30968d = listM15681O;
    }

    @Override // mv.InterfaceC7353g
    /* JADX INFO: renamed from: a */
    public final List mo15791a() {
        return this.f30968d;
    }

    @Override // mv.InterfaceC7353g
    /* JADX INFO: renamed from: b */
    public final Member mo15792b() {
        return this.f30965a;
    }

    @Override // mv.InterfaceC7353g
    /* JADX INFO: renamed from: c */
    public final /* bridge */ boolean mo15793c() {
        return false;
    }

    /* JADX INFO: renamed from: d */
    public void mo15795d(Object[] args) {
        AbstractC6405j.m14278f(args, "args");
        if (AbstractC11378wf.m20635a(this) == args.length) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("Callable expects ");
        sb2.append(AbstractC11378wf.m20635a(this));
        sb2.append(" arguments, but ");
        throw new IllegalArgumentException(AbstractC6317a.m14169m(sb2, args.length, " were provided."));
    }

    /* JADX INFO: renamed from: e */
    public final void m15797e(Object obj) {
        if (obj == null || !this.f30965a.getDeclaringClass().isInstance(obj)) {
            throw new IllegalArgumentException("An object member requires the object instance passed as the first argument.");
        }
    }

    @Override // mv.InterfaceC7353g
    public final Type getReturnType() {
        return this.f30966b;
    }
}
