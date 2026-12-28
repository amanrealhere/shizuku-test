package p545x9;

import java.util.Set;
import p581yc.InterfaceC12799a;

/* JADX INFO: renamed from: x9.v8 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11914v8 {
    /* JADX INFO: renamed from: a */
    public Object mo18602a(Class cls) {
        InterfaceC12799a interfaceC12799aMo18596b = mo18596b(cls);
        if (interfaceC12799aMo18596b == null) {
            return null;
        }
        return interfaceC12799aMo18596b.get();
    }

    /* JADX INFO: renamed from: b */
    public abstract InterfaceC12799a mo18596b(Class cls);

    /* JADX INFO: renamed from: c */
    public Set mo18603c(Class cls) {
        return (Set) mo18597d(cls).get();
    }

    /* JADX INFO: renamed from: d */
    public abstract InterfaceC12799a mo18597d(Class cls);
}
