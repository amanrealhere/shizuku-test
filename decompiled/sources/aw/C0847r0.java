package aw;

import cw.C3573j;
import cw.InterfaceC3574k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import mu.AbstractC7333p;
import p105dw.C4042b;
import p105dw.C4044d;

/* JADX INFO: renamed from: aw.r0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0847r0 {

    /* JADX INFO: renamed from: a */
    public final int f3841a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f3842b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final ArrayList f3843c = new ArrayList(0);

    /* JADX INFO: renamed from: d */
    public final ArrayList f3844d = new ArrayList(0);

    /* JADX INFO: renamed from: e */
    public final ArrayList f3845e;

    public C0847r0(int i11) {
        this.f3841a = i11;
        InterfaceC3574k.f19404a.getClass();
        List listM10787a = C3573j.m10787a();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listM10787a, 10));
        Iterator it = listM10787a.iterator();
        while (it.hasNext()) {
            ((C4044d) ((InterfaceC3574k) it.next())).getClass();
            arrayList.add(new C4042b());
        }
        this.f3845e = arrayList;
    }
}
