package p225iw;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7315c0;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p106dy.C4075x;
import p489uw.C10473f;
import p534wx.AbstractC11564l;
import p534wx.C11557e;
import p534wx.C11558f;
import p564xv.C12104a0;
import p564xv.C12122o;
import p564xv.C12128u;
import p564xv.C12131x;

/* JADX INFO: renamed from: iw.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5863a implements InterfaceC5867c {

    /* JADX INFO: renamed from: a */
    public final C12122o f26366a;

    /* JADX INFO: renamed from: b */
    public final Function1 f26367b;

    /* JADX INFO: renamed from: c */
    public final C4075x f26368c;

    /* JADX INFO: renamed from: d */
    public final LinkedHashMap f26369d;

    /* JADX INFO: renamed from: e */
    public final LinkedHashMap f26370e;

    /* JADX INFO: renamed from: f */
    public final LinkedHashMap f26371f;

    public C5863a(C12122o jClass, Function1 function1) {
        AbstractC6405j.m14278f(jClass, "jClass");
        this.f26366a = jClass;
        this.f26367b = function1;
        C4075x c4075x = new C4075x(9, this);
        this.f26368c = c4075x;
        C11558f c11558fM20811d = AbstractC11564l.m20811d(AbstractC7332o.m15765x(jClass.m21551d()), c4075x);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C11557e c11557e = new C11557e(c11558fM20811d);
        while (c11557e.hasNext()) {
            Object next = c11557e.next();
            C10473f c10473fM21557c = ((C12131x) next).m21557c();
            Object arrayList = linkedHashMap.get(c10473fM21557c);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(c10473fM21557c, arrayList);
            }
            ((List) arrayList).add(next);
        }
        this.f26369d = linkedHashMap;
        C11558f c11558fM20811d2 = AbstractC11564l.m20811d(AbstractC7332o.m15765x(this.f26366a.m21549b()), this.f26367b);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        C11557e c11557e2 = new C11557e(c11558fM20811d2);
        while (c11557e2.hasNext()) {
            Object next2 = c11557e2.next();
            linkedHashMap2.put(((C12128u) next2).m21557c(), next2);
        }
        this.f26370e = linkedHashMap2;
        ArrayList arrayListM21553f = this.f26366a.m21553f();
        Function1 function2 = this.f26367b;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayListM21553f) {
            if (((Boolean) function2.invoke(obj)).booleanValue()) {
                arrayList2.add(obj);
            }
        }
        int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(arrayList2, 10));
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(iM15647a < 16 ? 16 : iM15647a);
        for (Object obj2 : arrayList2) {
            linkedHashMap3.put(((C12104a0) obj2).m21557c(), obj2);
        }
        this.f26371f = linkedHashMap3;
    }

    @Override // p225iw.InterfaceC5867c
    /* JADX INFO: renamed from: a */
    public final Set mo13407a() {
        C11558f c11558fM20811d = AbstractC11564l.m20811d(AbstractC7332o.m15765x(this.f26366a.m21551d()), this.f26368c);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        C11557e c11557e = new C11557e(c11558fM20811d);
        while (c11557e.hasNext()) {
            linkedHashSet.add(((C12131x) c11557e.next()).m21557c());
        }
        return linkedHashSet;
    }

    @Override // p225iw.InterfaceC5867c
    /* JADX INFO: renamed from: b */
    public final C12128u mo13408b(C10473f name) {
        AbstractC6405j.m14278f(name, "name");
        return (C12128u) this.f26370e.get(name);
    }

    @Override // p225iw.InterfaceC5867c
    /* JADX INFO: renamed from: c */
    public final C12104a0 mo13409c(C10473f name) {
        AbstractC6405j.m14278f(name, "name");
        return (C12104a0) this.f26371f.get(name);
    }

    @Override // p225iw.InterfaceC5867c
    /* JADX INFO: renamed from: d */
    public final Set mo13410d() {
        return this.f26371f.keySet();
    }

    @Override // p225iw.InterfaceC5867c
    /* JADX INFO: renamed from: e */
    public final Set mo13411e() {
        C11558f c11558fM20811d = AbstractC11564l.m20811d(AbstractC7332o.m15765x(this.f26366a.m21549b()), this.f26367b);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        C11557e c11557e = new C11557e(c11558fM20811d);
        while (c11557e.hasNext()) {
            linkedHashSet.add(((C12128u) c11557e.next()).m21557c());
        }
        return linkedHashSet;
    }

    @Override // p225iw.InterfaceC5867c
    /* JADX INFO: renamed from: f */
    public final Collection mo13412f(C10473f name) {
        AbstractC6405j.m14278f(name, "name");
        List list = (List) this.f26369d.get(name);
        return list != null ? list : C7339v.f30921a;
    }
}
