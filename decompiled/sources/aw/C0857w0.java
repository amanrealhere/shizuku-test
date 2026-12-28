package aw;

import cw.C3573j;
import cw.InterfaceC3574k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p105dw.C4043c;
import p105dw.C4044d;

/* JADX INFO: renamed from: aw.w0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0857w0 {

    /* JADX INFO: renamed from: a */
    public final int f3858a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f3859b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f3860c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f3861d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f3862e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f3863f;

    /* JADX INFO: renamed from: g */
    public final ArrayList f3864g;

    /* JADX INFO: renamed from: h */
    public final ArrayList f3865h;

    public C0857w0(int i11, String name) {
        AbstractC6405j.m14278f(name, "name");
        this.f3858a = i11;
        this.f3859b = new ArrayList(0);
        this.f3860c = new ArrayList(0);
        new ArrayList(0);
        this.f3861d = new ArrayList();
        this.f3862e = new ArrayList();
        this.f3863f = new ArrayList(0);
        this.f3864g = new ArrayList(0);
        InterfaceC3574k.f19404a.getClass();
        List listM10787a = C3573j.m10787a();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listM10787a, 10));
        Iterator it = listM10787a.iterator();
        while (it.hasNext()) {
            ((C4044d) ((InterfaceC3574k) it.next())).getClass();
            arrayList.add(new C4043c());
        }
        this.f3865h = arrayList;
    }
}
