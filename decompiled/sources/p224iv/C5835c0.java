package p224iv;

import com.samsung.android.ocr.AbstractC2834b;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KProperty;
import lu.C6862k;
import lv.C6889c2;
import lv.C6966z1;
import mu.AbstractC7333p;

/* JADX INFO: renamed from: iv.c0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C5835c0 implements TypeVariable, Type {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5858v f26355a;

    public C5835c0(InterfaceC5858v interfaceC5858v) {
        this.f26355a = interfaceC5858v;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof TypeVariable) || !getName().equals(((TypeVariable) obj).getName())) {
            return false;
        }
        getGenericDeclaration();
        throw null;
    }

    @Override // java.lang.reflect.TypeVariable
    public final Type[] getBounds() {
        C6889c2 c6889c2 = ((C6966z1) this.f26355a).f30045b;
        KProperty kProperty = C6966z1.f30043d[0];
        Object objInvoke = c6889c2.invoke();
        AbstractC6405j.m14277e(objInvoke, "getValue(...)");
        List list = (List) objInvoke;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC5841f0.m13399b((InterfaceC5857u) it.next(), true));
        }
        return (Type[]) arrayList.toArray(new Type[0]);
    }

    @Override // java.lang.reflect.TypeVariable
    public final GenericDeclaration getGenericDeclaration() {
        throw new C6862k(AbstractC2834b.m8492i("An operation is not implemented: ", "getGenericDeclaration() is not yet supported for type variables created from KType: " + this.f26355a));
    }

    @Override // java.lang.reflect.TypeVariable
    public final String getName() {
        return ((C6966z1) this.f26355a).m15115b();
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        return getName();
    }

    public final int hashCode() {
        getName();
        getGenericDeclaration();
        throw null;
    }

    public final String toString() {
        return getName();
    }
}
