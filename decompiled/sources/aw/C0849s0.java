package aw;

import cw.C3573j;
import cw.InterfaceC3574k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p105dw.C4044d;
import p105dw.C4047g;

/* JADX INFO: renamed from: aw.s0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0849s0 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f3848a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f3849b;

    public C0849s0(int i11) {
        switch (i11) {
            case 2:
                this.f3848a = new ArrayList();
                this.f3849b = new ArrayList();
                break;
            default:
                this.f3848a = new ArrayList(0);
                this.f3849b = new ArrayList(0);
                break;
        }
    }

    public C0849s0(int i11, String name, EnumC0813d1 variance) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(variance, "variance");
        this.f3848a = new ArrayList(1);
        InterfaceC3574k.f19404a.getClass();
        List listM10787a = C3573j.m10787a();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listM10787a, 10));
        Iterator it = listM10787a.iterator();
        while (it.hasNext()) {
            ((C4044d) ((InterfaceC3574k) it.next())).getClass();
            arrayList.add(new C4047g());
        }
        this.f3849b = arrayList;
    }
}
