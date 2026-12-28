package c10;

import h00.AbstractC5254o;
import h00.InterfaceC5238g;
import java.security.SecureRandom;

/* JADX INFO: renamed from: c10.f1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1347f1 implements InterfaceC5238g {

    /* JADX INFO: renamed from: a */
    public final SecureRandom f5521a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC5238g f5522b;

    public C1347f1(InterfaceC5238g interfaceC5238g, SecureRandom secureRandom) {
        if (secureRandom == null) {
            secureRandom = AbstractC5254o.m12722b();
        } else {
            ThreadLocal threadLocal = AbstractC5254o.f24432a;
        }
        this.f5521a = secureRandom;
        this.f5522b = interfaceC5238g;
    }
}
