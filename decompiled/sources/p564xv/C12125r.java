package p564xv;

import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC6405j;
import p294lw.InterfaceC6971e;

/* JADX INFO: renamed from: xv.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C12125r extends AbstractC12130w implements InterfaceC6971e {

    /* JADX INFO: renamed from: a */
    public final Constructor f46062a;

    public C12125r(Constructor member) {
        AbstractC6405j.m14278f(member, "member");
        this.f46062a = member;
    }

    @Override // p564xv.AbstractC12130w
    /* JADX INFO: renamed from: b */
    public final Member mo21539b() {
        return this.f46062a;
    }

    @Override // p294lw.InterfaceC6971e
    public final ArrayList getTypeParameters() {
        TypeVariable[] typeParameters = this.f46062a.getTypeParameters();
        AbstractC6405j.m14277e(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable typeVariable : typeParameters) {
            arrayList.add(new C12108c0(typeVariable));
        }
        return arrayList;
    }
}
