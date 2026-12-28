package p434ry;

import java.util.Iterator;
import kotlin.jvm.internal.AbstractC6405j;
import p330ny.InterfaceC7696a;
import p409qy.InterfaceC8732b;
import p409qy.InterfaceC8733c;
import p409qy.InterfaceC8734d;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: ry.f1 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9295f1 extends AbstractC9329r {

    /* JADX INFO: renamed from: b */
    public final C9291e1 f38280b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC9295f1(InterfaceC7696a primitiveSerializer) {
        super(primitiveSerializer);
        AbstractC6405j.m14278f(primitiveSerializer, "primitiveSerializer");
        this.f38280b = new C9291e1(primitiveSerializer.getDescriptor());
    }

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: a */
    public final Object mo18498a() {
        return (AbstractC9287d1) mo18504g(mo18506j());
    }

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: b */
    public final int mo18499b(Object obj) {
        AbstractC9287d1 abstractC9287d1 = (AbstractC9287d1) obj;
        AbstractC6405j.m14278f(abstractC9287d1, "<this>");
        return abstractC9287d1.mo18510d();
    }

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: c */
    public final Iterator mo18500c(Object obj) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead");
    }

    @Override // p434ry.AbstractC9273a, p330ny.InterfaceC7696a
    public final Object deserialize(InterfaceC8733c interfaceC8733c) {
        return m18502e(interfaceC8733c);
    }

    @Override // p330ny.InterfaceC7696a
    public final InterfaceC8354g getDescriptor() {
        return this.f38280b;
    }

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: h */
    public final Object mo18505h(Object obj) {
        AbstractC9287d1 abstractC9287d1 = (AbstractC9287d1) obj;
        AbstractC6405j.m14278f(abstractC9287d1, "<this>");
        return abstractC9287d1.mo18508a();
    }

    @Override // p434ry.AbstractC9329r
    /* JADX INFO: renamed from: i */
    public final void mo18512i(int i11, Object obj, Object obj2) {
        AbstractC6405j.m14278f((AbstractC9287d1) obj, "<this>");
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead");
    }

    /* JADX INFO: renamed from: j */
    public abstract Object mo18506j();

    /* JADX INFO: renamed from: k */
    public abstract void mo18507k(InterfaceC8732b interfaceC8732b, Object obj, int i11);

    @Override // p434ry.AbstractC9329r, p330ny.InterfaceC7696a
    public final void serialize(InterfaceC8734d interfaceC8734d, Object obj) {
        int iMo18501d = mo18501d(obj);
        C9291e1 c9291e1 = this.f38280b;
        InterfaceC8732b interfaceC8732bMo17930j = interfaceC8734d.mo17930j(c9291e1, iMo18501d);
        mo18507k(interfaceC8732bMo17930j, obj, iMo18501d);
        interfaceC8732bMo17930j.mo17895c(c9291e1);
    }
}
