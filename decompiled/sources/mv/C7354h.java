package mv;

import java.lang.reflect.Constructor;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p086d7.C3953k;

/* JADX INFO: renamed from: mv.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C7354h extends AbstractC7369w implements InterfaceC7352f {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f30951e;

    /* JADX INFO: renamed from: f */
    public final Object f30952f;

    /* JADX WARN: Illegal instructions before constructor call */
    public C7354h(Constructor constructor, Object obj, int i11) {
        this.f30951e = i11;
        switch (i11) {
            case 1:
                Class declaringClass = constructor.getDeclaringClass();
                AbstractC6405j.m14277e(declaringClass, "getDeclaringClass(...)");
                Type[] genericParameterTypes = constructor.getGenericParameterTypes();
                AbstractC6405j.m14277e(genericParameterTypes, "getGenericParameterTypes(...)");
                super(constructor, declaringClass, null, genericParameterTypes);
                this.f30952f = obj;
                break;
            default:
                Class declaringClass2 = constructor.getDeclaringClass();
                AbstractC6405j.m14277e(declaringClass2, "getDeclaringClass(...)");
                Type[] genericParameterTypes2 = constructor.getGenericParameterTypes();
                AbstractC6405j.m14277e(genericParameterTypes2, "getGenericParameterTypes(...)");
                super(constructor, declaringClass2, null, (Type[]) (genericParameterTypes2.length <= 2 ? new Type[0] : AbstractC7329l.m15698o(1, genericParameterTypes2.length - 1, genericParameterTypes2)));
                this.f30952f = obj;
                break;
        }
    }

    @Override // mv.InterfaceC7353g
    public final Object call(Object[] args) {
        switch (this.f30951e) {
            case 0:
                AbstractC6405j.m14278f(args, "args");
                mo15795d(args);
                Constructor constructor = (Constructor) this.f30965a;
                C3953k c3953k = new C3953k(3);
                c3953k.m11379a(this.f30952f);
                c3953k.m11380b(args);
                c3953k.m11379a(null);
                ArrayList arrayList = c3953k.f20573a;
                return constructor.newInstance(arrayList.toArray(new Object[arrayList.size()]));
            default:
                AbstractC6405j.m14278f(args, "args");
                mo15795d(args);
                Constructor constructor2 = (Constructor) this.f30965a;
                C3953k c3953k2 = new C3953k(2);
                c3953k2.m11379a(this.f30952f);
                c3953k2.m11380b(args);
                ArrayList arrayList2 = c3953k2.f20573a;
                return constructor2.newInstance(arrayList2.toArray(new Object[arrayList2.size()]));
        }
    }
}
