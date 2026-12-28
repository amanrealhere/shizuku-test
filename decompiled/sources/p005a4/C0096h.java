package p005a4;

import java.util.ArrayList;
import p004a3.C0080h;
import p044c4.InterfaceC1530a;
import p600z.C12938f0;

/* JADX INFO: renamed from: a4.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0096h implements InterfaceC1530a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f258a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f259b;

    public /* synthetic */ C0096h(int i11, Object obj) {
        this.f258a = i11;
        this.f259b = obj;
    }

    @Override // p044c4.InterfaceC1530a
    public final void accept(Object obj) {
        switch (this.f258a) {
            case 0:
                C0097i c0097i = (C0097i) obj;
                if (c0097i == null) {
                    c0097i = new C0097i(-3);
                }
                ((C0080h) this.f259b).m260D(c0097i);
                return;
            default:
                C0097i c0097i2 = (C0097i) obj;
                synchronized (AbstractC0098j.f264c) {
                    try {
                        C12938f0 c12938f0 = AbstractC0098j.f265d;
                        ArrayList arrayList = (ArrayList) c12938f0.get((String) this.f259b);
                        if (arrayList == null) {
                            return;
                        }
                        c12938f0.remove((String) this.f259b);
                        for (int i11 = 0; i11 < arrayList.size(); i11++) {
                            ((InterfaceC1530a) arrayList.get(i11)).accept(c0097i2);
                        }
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
        }
    }
}
