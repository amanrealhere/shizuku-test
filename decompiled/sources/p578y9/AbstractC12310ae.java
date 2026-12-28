package p578y9;

import ac.C0230p;
import java.util.AbstractList;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: y9.ae */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12310ae {
    /* JADX INFO: renamed from: a */
    public static AbstractList m21842a(List list, InterfaceC12455ig interfaceC12455ig) {
        return list instanceof RandomAccess ? new C0230p(list, interfaceC12455ig) : new C12600r(list, interfaceC12455ig);
    }
}
