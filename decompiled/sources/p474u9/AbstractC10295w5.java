package p474u9;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import p077ct.InterfaceC3560u;

/* JADX INFO: renamed from: u9.w5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10295w5 {
    /* JADX INFO: renamed from: a */
    public static final void m19554a(InterfaceC3560u interfaceC3560u, InterfaceC3560u builder) {
        AbstractC6405j.m14278f(interfaceC3560u, "<this>");
        AbstractC6405j.m14278f(builder, "builder");
        for (Map.Entry entry : builder.entries()) {
            interfaceC3560u.mo2546I((String) entry.getKey(), (List) entry.getValue());
        }
    }
}
