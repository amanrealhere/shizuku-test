package p434ry;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KClass;
import mu.AbstractC7329l;
import p330ny.InterfaceC7696a;
import p578y9.AbstractC12670uf;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: ry.i1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9304i1 extends AbstractC9329r {

    /* JADX INFO: renamed from: b */
    public final KClass f38293b;

    /* JADX INFO: renamed from: c */
    public final C9281c f38294c;

    public C9304i1(KClass kClass, InterfaceC7696a interfaceC7696a) {
        super(interfaceC7696a);
        this.f38293b = kClass;
        InterfaceC8354g elementDesc = interfaceC7696a.getDescriptor();
        AbstractC6405j.m14278f(elementDesc, "elementDesc");
        this.f38294c = new C9281c(elementDesc, 0);
    }

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: a */
    public final Object mo18498a() {
        return new ArrayList();
    }

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: b */
    public final int mo18499b(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        AbstractC6405j.m14278f(arrayList, "<this>");
        return arrayList.size();
    }

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: c */
    public final Iterator mo18500c(Object obj) {
        Object[] objArr = (Object[]) obj;
        AbstractC6405j.m14278f(objArr, "<this>");
        return AbstractC6405j.m14280h(objArr);
    }

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: d */
    public final int mo18501d(Object obj) {
        Object[] objArr = (Object[]) obj;
        AbstractC6405j.m14278f(objArr, "<this>");
        return objArr.length;
    }

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: g */
    public final Object mo18504g(Object obj) {
        AbstractC6405j.m14278f(null, "<this>");
        AbstractC7329l.m15686c(null);
        throw null;
    }

    @Override // p330ny.InterfaceC7696a
    public final InterfaceC8354g getDescriptor() {
        return this.f38294c;
    }

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: h */
    public final Object mo18505h(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        AbstractC6405j.m14278f(arrayList, "<this>");
        KClass eClass = this.f38293b;
        AbstractC6405j.m14278f(eClass, "eClass");
        Object objNewInstance = Array.newInstance((Class<?>) AbstractC12670uf.m22192b(eClass), arrayList.size());
        AbstractC6405j.m14276d(objNewInstance, "null cannot be cast to non-null type kotlin.Array<E of kotlinx.serialization.internal.PlatformKt.toNativeArrayImpl>");
        Object[] array = arrayList.toArray((Object[]) objNewInstance);
        AbstractC6405j.m14277e(array, "toArray(...)");
        return array;
    }

    @Override // p434ry.AbstractC9329r
    /* JADX INFO: renamed from: i */
    public final void mo18512i(int i11, Object obj, Object obj2) {
        ArrayList arrayList = (ArrayList) obj;
        AbstractC6405j.m14278f(arrayList, "<this>");
        arrayList.add(i11, obj2);
    }
}
