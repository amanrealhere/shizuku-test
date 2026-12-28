package p474u9;

import java.util.Collection;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p038bx.AbstractC1226e;
import p129ew.AbstractC4317f;
import p358ov.AbstractC8039i;
import p432rv.InterfaceC9190d;

/* JADX INFO: renamed from: u9.v7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10287v7 {
    /* JADX INFO: renamed from: a */
    public static boolean m19550a(InterfaceC9190d callableMemberDescriptor) {
        AbstractC6405j.m14278f(callableMemberDescriptor, "callableMemberDescriptor");
        if (!AbstractC4317f.f21596d.contains(callableMemberDescriptor.getName())) {
            return false;
        }
        if (AbstractC7332o.m15710A(AbstractC4317f.f21595c, AbstractC1226e.m2942c(callableMemberDescriptor)) && callableMemberDescriptor.mo16231Q().isEmpty()) {
            return true;
        }
        if (!AbstractC8039i.m17081z(callableMemberDescriptor)) {
            return false;
        }
        Collection collectionMo16242k = callableMemberDescriptor.mo16242k();
        AbstractC6405j.m14277e(collectionMo16242k, "getOverriddenDescriptors(...)");
        Collection<InterfaceC9190d> collection = collectionMo16242k;
        if (collection.isEmpty()) {
            return false;
        }
        for (InterfaceC9190d interfaceC9190d : collection) {
            AbstractC6405j.m14275c(interfaceC9190d);
            if (m19550a(interfaceC9190d)) {
                return true;
            }
        }
        return false;
    }
}
