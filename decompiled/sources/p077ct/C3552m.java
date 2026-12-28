package p077ct;

import android.view.View;
import android.view.ViewGroup;
import bv.InterfaceC1205a;
import java.util.ArrayList;
import java.util.Iterator;
import mu.AbstractC7332o;
import mu.AbstractC7337t;
import p083d4.C3905q0;
import p534wx.C11569q;

/* JADX INFO: renamed from: ct.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C3552m implements Iterator, InterfaceC1205a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19366a;

    /* JADX INFO: renamed from: b */
    public Iterator f19367b;

    /* JADX INFO: renamed from: c */
    public final Object f19368c;

    public C3552m(C3553n c3553n) {
        this.f19366a = 0;
        this.f19368c = c3553n;
        this.f19367b = c3553n.f19369a.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f19366a) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.f19367b.hasNext();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.k] */
    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f19366a) {
            case 0:
                return ((C3553n) this.f19368c).f19370b.invoke(this.f19367b.next());
            case 1:
                Object next = this.f19367b.next();
                ArrayList arrayList = (ArrayList) this.f19368c;
                View view = (View) next;
                ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                C3905q0 c3905q0 = viewGroup != null ? new C3905q0(0, viewGroup) : null;
                if (c3905q0 == null || !c3905q0.hasNext()) {
                    while (!this.f19367b.hasNext() && !arrayList.isEmpty()) {
                        this.f19367b = (Iterator) AbstractC7332o.m15729Q(arrayList);
                        AbstractC7337t.m15790t(arrayList);
                    }
                } else {
                    arrayList.add(this.f19367b);
                    this.f19367b = c3905q0;
                }
                return next;
            default:
                return ((C11569q) this.f19368c).f44687b.invoke(this.f19367b.next());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f19366a) {
            case 0:
                this.f19367b.remove();
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C3552m(C3905q0 c3905q0) {
        this.f19366a = 1;
        this.f19368c = new ArrayList();
        this.f19367b = c3905q0;
    }

    public C3552m(C11569q c11569q) {
        this.f19366a = 2;
        this.f19368c = c11569q;
        this.f19367b = c11569q.f44686a.iterator();
    }
}
