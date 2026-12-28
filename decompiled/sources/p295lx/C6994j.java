package p295lx;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p271kx.InterfaceC6456p;
import p432rv.C9218p0;
import p432rv.InterfaceC9196f;
import p488uv.AbstractC10466y;
import p565xw.AbstractC12138e;

/* JADX INFO: renamed from: lx.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C6994j extends AbstractC6976b {

    /* JADX INFO: renamed from: c */
    public final AbstractC10466y f30076c;

    /* JADX INFO: renamed from: d */
    public final List f30077d;

    /* JADX INFO: renamed from: e */
    public final Collection f30078e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6994j(AbstractC10466y abstractC10466y, List list, Collection collection, InterfaceC6456p interfaceC6456p) {
        super(interfaceC6456p);
        if (list == null) {
            m15201l(1);
            throw null;
        }
        if (collection == null) {
            m15201l(2);
            throw null;
        }
        if (interfaceC6456p == null) {
            m15201l(3);
            throw null;
        }
        this.f30076c = abstractC10466y;
        this.f30077d = Collections.unmodifiableList(new ArrayList(list));
        this.f30078e = Collections.unmodifiableCollection(collection);
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m15201l(int i11) {
        String str = (i11 == 4 || i11 == 5 || i11 == 6 || i11 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 4 || i11 == 5 || i11 == 6 || i11 == 7) ? 2 : 3];
        switch (i11) {
            case 1:
                objArr[0] = "parameters";
                break;
            case 2:
                objArr[0] = "supertypes";
                break;
            case 3:
                objArr[0] = "storageManager";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
                break;
            default:
                objArr[0] = "classDescriptor";
                break;
        }
        if (i11 == 4) {
            objArr[1] = "getParameters";
        } else if (i11 == 5) {
            objArr[1] = "getDeclarationDescriptor";
        } else if (i11 == 6) {
            objArr[1] = "computeSupertypes";
        } else if (i11 != 7) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
        } else {
            objArr[1] = "getSupertypeLoopChecker";
        }
        if (i11 != 4 && i11 != 5 && i11 != 6 && i11 != 7) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i11 != 4 && i11 != 5 && i11 != 6 && i11 != 7) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p295lx.AbstractC6988g
    /* JADX INFO: renamed from: b */
    public final Collection mo13433b() {
        Collection collection = this.f30078e;
        if (collection != null) {
            return collection;
        }
        m15201l(6);
        throw null;
    }

    @Override // p295lx.AbstractC6988g
    /* JADX INFO: renamed from: d */
    public final C9218p0 mo13434d() {
        return C9218p0.f38096c;
    }

    @Override // p295lx.InterfaceC7001m0
    public final List getParameters() {
        List list = this.f30077d;
        if (list != null) {
            return list;
        }
        m15201l(4);
        throw null;
    }

    @Override // p295lx.InterfaceC7001m0
    /* JADX INFO: renamed from: h */
    public final boolean mo13436h() {
        return true;
    }

    @Override // p295lx.AbstractC6976b
    /* JADX INFO: renamed from: m */
    public final InterfaceC9196f mo13435f() {
        AbstractC10466y abstractC10466y = this.f30076c;
        if (abstractC10466y != null) {
            return abstractC10466y;
        }
        m15201l(5);
        throw null;
    }

    public final String toString() {
        return AbstractC12138e.m21572g(this.f30076c).f41887a;
    }
}
