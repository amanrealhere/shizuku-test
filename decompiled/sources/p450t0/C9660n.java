package p450t0;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6419x;
import p024b1.C0972b;
import p024b1.C0975e;

/* JADX INFO: renamed from: t0.n */
/* JADX INFO: loaded from: classes.dex */
public final class C9660n extends AbstractC9669q {

    /* JADX INFO: renamed from: a */
    public final int f39869a;

    /* JADX INFO: renamed from: b */
    public final boolean f39870b;

    /* JADX INFO: renamed from: c */
    public final boolean f39871c;

    /* JADX INFO: renamed from: d */
    public HashSet f39872d;

    /* JADX INFO: renamed from: e */
    public final LinkedHashSet f39873e = new LinkedHashSet();

    /* JADX INFO: renamed from: f */
    public final C9619a1 f39874f = C9629d.m18748F(C0975e.f4108d, C9664o0.f39922d);

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C9663o f39875g;

    public C9660n(C9663o c9663o, int i11, boolean z9, boolean z11, C9664o0 c9664o0) {
        this.f39875g = c9663o;
        this.f39869a = i11;
        this.f39870b = z9;
        this.f39871c = z11;
    }

    @Override // p450t0.AbstractC9669q
    /* JADX INFO: renamed from: a */
    public final void mo18804a(C9675s c9675s, C0972b c0972b) {
        this.f39875g.f39895b.mo18804a(c9675s, c0972b);
    }

    @Override // p450t0.AbstractC9669q
    /* JADX INFO: renamed from: b */
    public final void mo18821b() {
        this.f39875g.f39919z--;
    }

    @Override // p450t0.AbstractC9669q
    /* JADX INFO: renamed from: c */
    public final boolean mo18805c() {
        return this.f39875g.f39895b.mo18805c();
    }

    @Override // p450t0.AbstractC9669q
    /* JADX INFO: renamed from: d */
    public final boolean mo18806d() {
        return this.f39870b;
    }

    @Override // p450t0.AbstractC9669q
    /* JADX INFO: renamed from: e */
    public final boolean mo18807e() {
        return this.f39871c;
    }

    @Override // p450t0.AbstractC9669q
    /* JADX INFO: renamed from: f */
    public final InterfaceC9631d1 mo18822f() {
        return (InterfaceC9631d1) this.f39874f.getValue();
    }

    @Override // p450t0.AbstractC9669q
    /* JADX INFO: renamed from: g */
    public final int mo18808g() {
        return this.f39869a;
    }

    @Override // p450t0.AbstractC9669q
    /* JADX INFO: renamed from: h */
    public final CoroutineContext mo18809h() {
        return this.f39875g.f39895b.mo18809h();
    }

    @Override // p450t0.AbstractC9669q
    /* JADX INFO: renamed from: i */
    public final void mo18810i(C9675s c9675s) {
        C9663o c9663o = this.f39875g;
        c9663o.f39895b.mo18810i(c9663o.f39900g);
        c9663o.f39895b.mo18810i(c9675s);
    }

    @Override // p450t0.AbstractC9669q
    /* JADX INFO: renamed from: j */
    public final void mo18811j(Set set) {
        HashSet hashSet = this.f39872d;
        if (hashSet == null) {
            hashSet = new HashSet();
            this.f39872d = hashSet;
        }
        hashSet.add(set);
    }

    @Override // p450t0.AbstractC9669q
    /* JADX INFO: renamed from: k */
    public final void mo18823k(C9663o c9663o) {
        this.f39873e.add(c9663o);
    }

    @Override // p450t0.AbstractC9669q
    /* JADX INFO: renamed from: l */
    public final void mo18812l(C9675s c9675s) {
        this.f39875g.f39895b.mo18812l(c9675s);
    }

    @Override // p450t0.AbstractC9669q
    /* JADX INFO: renamed from: m */
    public final void mo18824m() {
        this.f39875g.f39919z++;
    }

    @Override // p450t0.AbstractC9669q
    /* JADX INFO: renamed from: n */
    public final void mo18825n(C9663o c9663o) {
        HashSet<Set> hashSet = this.f39872d;
        if (hashSet != null) {
            for (Set set : hashSet) {
                AbstractC6405j.m14276d(c9663o, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl");
                set.remove(c9663o.f39896c);
            }
        }
        LinkedHashSet linkedHashSet = this.f39873e;
        AbstractC6419x.m14296a(linkedHashSet);
        linkedHashSet.remove(c9663o);
    }

    @Override // p450t0.AbstractC9669q
    /* JADX INFO: renamed from: o */
    public final void mo18813o(C9675s c9675s) {
        this.f39875g.f39895b.mo18813o(c9675s);
    }

    /* JADX INFO: renamed from: p */
    public final void m18826p() {
        LinkedHashSet<C9663o> linkedHashSet = this.f39873e;
        if (linkedHashSet.isEmpty()) {
            return;
        }
        HashSet hashSet = this.f39872d;
        if (hashSet != null) {
            for (C9663o c9663o : linkedHashSet) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ((Set) it.next()).remove(c9663o.f39896c);
                }
            }
        }
        linkedHashSet.clear();
    }
}
