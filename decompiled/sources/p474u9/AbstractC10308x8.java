package p474u9;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.LinkedHashSet;
import p158fw.C4895a;
import p202hx.InterfaceC5504o;
import p225iw.C5877i;
import p432rv.InterfaceC9196f;
import p488uv.C10439i;
import p488uv.C10458r0;
import p489uw.C10473f;
import p565xw.C12148o;

/* JADX INFO: renamed from: u9.x8 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10308x8 {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m19565a(int i11) {
        String str = i11 != 18 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i11 != 18 ? 3 : 2];
        switch (i11) {
            case 1:
            case 7:
            case 13:
                objArr[0] = "membersFromSupertypes";
                break;
            case 2:
            case 8:
            case 14:
                objArr[0] = "membersFromCurrent";
                break;
            case 3:
            case 9:
            case 15:
                objArr[0] = "classDescriptor";
                break;
            case 4:
            case 10:
            case 16:
                objArr[0] = "errorReporter";
                break;
            case 5:
            case 11:
            case 17:
                objArr[0] = "overridingUtil";
                break;
            case 6:
            case 12:
            case 19:
            default:
                objArr[0] = "name";
                break;
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
                break;
            case 20:
                objArr[0] = "annotationClass";
                break;
        }
        if (i11 != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
        } else {
            objArr[1] = "resolveOverrides";
        }
        switch (i11) {
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "resolveOverridesForStaticMembers";
                break;
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                objArr[2] = "resolveOverrides";
                break;
            case 18:
                break;
            case 19:
            case 20:
                objArr[2] = "getAnnotationParameterByName";
                break;
            default:
                objArr[2] = "resolveOverridesForNonStaticMembers";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 == 18) {
            throw new IllegalStateException(str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static C10458r0 m19566b(C10473f c10473f, InterfaceC9196f interfaceC9196f) {
        if (c10473f == null) {
            m19565a(19);
            throw null;
        }
        if (interfaceC9196f == null) {
            m19565a(20);
            throw null;
        }
        Collection collectionMo13453v = interfaceC9196f.mo13453v();
        if (collectionMo13453v.size() != 1) {
            return null;
        }
        for (C10458r0 c10458r0 : ((C10439i) collectionMo13453v.iterator().next()).mo16231Q()) {
            if (c10458r0.getName().equals(c10473f)) {
                return c10458r0;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static LinkedHashSet m19567c(C10473f c10473f, Collection collection, Collection collection2, InterfaceC9196f interfaceC9196f, InterfaceC5504o interfaceC5504o, C12148o c12148o, boolean z9) {
        if (c10473f == null) {
            m19565a(12);
            throw null;
        }
        if (collection == null) {
            m19565a(13);
            throw null;
        }
        if (interfaceC9196f == null) {
            m19565a(15);
            throw null;
        }
        if (interfaceC5504o == null) {
            m19565a(16);
            throw null;
        }
        if (c12148o == null) {
            m19565a(17);
            throw null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        c12148o.m21612h(c10473f, collection, collection2, interfaceC9196f, new C4895a(interfaceC5504o, linkedHashSet, z9));
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: d */
    public static LinkedHashSet m19568d(C10473f c10473f, AbstractCollection abstractCollection, Collection collection, InterfaceC9196f interfaceC9196f, InterfaceC5504o interfaceC5504o, C12148o c12148o) {
        if (c10473f == null) {
            m19565a(0);
            throw null;
        }
        if (interfaceC9196f == null) {
            m19565a(3);
            throw null;
        }
        if (interfaceC5504o == null) {
            m19565a(4);
            throw null;
        }
        if (c12148o != null) {
            return m19567c(c10473f, abstractCollection, collection, interfaceC9196f, interfaceC5504o, c12148o, false);
        }
        m19565a(5);
        throw null;
    }

    /* JADX INFO: renamed from: e */
    public static LinkedHashSet m19569e(C10473f c10473f, Collection collection, AbstractCollection abstractCollection, C5877i c5877i, InterfaceC5504o interfaceC5504o, C12148o c12148o) {
        if (c10473f == null) {
            m19565a(6);
            throw null;
        }
        if (collection == null) {
            m19565a(7);
            throw null;
        }
        if (c5877i == null) {
            m19565a(9);
            throw null;
        }
        if (interfaceC5504o == null) {
            m19565a(10);
            throw null;
        }
        if (c12148o != null) {
            return m19567c(c10473f, collection, abstractCollection, c5877i, interfaceC5504o, c12148o, true);
        }
        m19565a(11);
        throw null;
    }
}
