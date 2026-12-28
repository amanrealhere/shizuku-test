package sv;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.C7338u;
import mw.C7375c;
import p432rv.C9200g0;
import p489uw.C10470c;
import p534wx.AbstractC11564l;
import p534wx.C11557e;
import p534wx.C11559g;
import p534wx.C11566n;
import p545x9.AbstractC11699d9;

/* JADX INFO: renamed from: sv.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C9543i implements InterfaceC9542h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f39177a;

    /* JADX INFO: renamed from: b */
    public final Object f39178b;

    public /* synthetic */ C9543i(int i11, List list) {
        this.f39177a = i11;
        this.f39178b = list;
    }

    @Override // sv.InterfaceC9542h
    public final boolean isEmpty() {
        switch (this.f39177a) {
            case 0:
                return ((List) this.f39178b).isEmpty();
            case 1:
                List list = (List) this.f39178b;
                if (list != null && list.isEmpty()) {
                    return true;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (!((InterfaceC9542h) it.next()).isEmpty()) {
                        return false;
                    }
                }
                return true;
            default:
                return false;
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f39177a) {
            case 0:
                return ((List) this.f39178b).iterator();
            case 1:
                return new C11557e(new C11559g(AbstractC7332o.m15765x((List) this.f39178b), C9545k.f39183a, C11566n.f44681a));
            default:
                return C7338u.f30920a;
        }
    }

    @Override // sv.InterfaceC9542h
    /* JADX INFO: renamed from: n */
    public final boolean mo13018n(C10470c fqName) {
        switch (this.f39177a) {
            case 0:
                return AbstractC11699d9.m20980b(this, fqName);
            case 1:
                AbstractC6405j.m14278f(fqName, "fqName");
                Iterator it = ((Iterable) AbstractC7332o.m15765x((List) this.f39178b).f20477b).iterator();
                while (it.hasNext()) {
                    if (((InterfaceC9542h) it.next()).mo13018n(fqName)) {
                        return true;
                    }
                }
                return false;
            default:
                return AbstractC11699d9.m20980b(this, fqName);
        }
    }

    public String toString() {
        switch (this.f39177a) {
            case 0:
                return ((List) this.f39178b).toString();
            default:
                return super.toString();
        }
    }

    @Override // sv.InterfaceC9542h
    /* JADX INFO: renamed from: u */
    public final InterfaceC9536b mo13019u(C10470c fqName) {
        switch (this.f39177a) {
            case 0:
                return AbstractC11699d9.m20979a(this, fqName);
            case 1:
                AbstractC6405j.m14278f(fqName, "fqName");
                return (InterfaceC9536b) AbstractC11564l.m20812e(AbstractC11564l.m20818k(AbstractC7332o.m15765x((List) this.f39178b), new C9200g0(fqName, 1)));
            default:
                AbstractC6405j.m14278f(fqName, "fqName");
                if (fqName.equals((C10470c) this.f39178b)) {
                    return C7375c.f30978a;
                }
                return null;
        }
    }

    public C9543i(InterfaceC9542h[] interfaceC9542hArr) {
        this.f39177a = 1;
        this.f39178b = AbstractC7329l.m15681O(interfaceC9542hArr);
    }

    public C9543i(C10470c fqNameToMatch) {
        this.f39177a = 2;
        AbstractC6405j.m14278f(fqNameToMatch, "fqNameToMatch");
        this.f39178b = fqNameToMatch;
    }
}
