package p522w9;

import p324nn.AbstractC7563a;
import p324nn.C7568f;
import p324nn.C7569g;
import p324nn.InterfaceC7564b;
import p324nn.InterfaceC7565c;

/* JADX INFO: renamed from: w9.hg */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11099hg {
    /* JADX INFO: renamed from: a */
    public static C7568f m20404a(InterfaceC7565c interfaceC7565c, Object obj, boolean z9) {
        try {
            return new C7568f(interfaceC7565c.get());
        } catch (Throwable th2) {
            if (!z9) {
                th2.printStackTrace();
            }
            return new C7568f(obj, AbstractC7563a.m16099a(th2));
        }
    }

    /* JADX INFO: renamed from: b */
    public static C7569g m20405b(InterfaceC7564b interfaceC7564b, boolean z9) {
        try {
            interfaceC7564b.run();
            return new C7569g();
        } catch (Throwable th2) {
            if (!z9) {
                th2.printStackTrace();
            }
            return AbstractC7563a.m16099a(th2);
        }
    }
}
