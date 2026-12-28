package mu;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.AbstractC6405j;
import p566xx.C12161k;

/* JADX INFO: renamed from: mu.g0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7323g0 extends AbstractC7318e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30909a = 0;

    /* JADX INFO: renamed from: b */
    public final Object f30910b;

    public C7323g0(List delegate) {
        AbstractC6405j.m14278f(delegate, "delegate");
        this.f30910b = delegate;
    }

    @Override // mu.AbstractC7310a, java.util.Collection, java.util.List
    public /* bridge */ boolean contains(Object obj) {
        switch (this.f30909a) {
            case 1:
                if (obj instanceof String) {
                    return super.contains((String) obj);
                }
                return false;
            default:
                return super.contains(obj);
        }
    }

    @Override // mu.AbstractC7310a
    /* JADX INFO: renamed from: e */
    public final int mo13558e() {
        switch (this.f30909a) {
            case 0:
                return ((List) this.f30910b).size();
            default:
                return ((C12161k) this.f30910b).f46116a.groupCount() + 1;
        }
    }

    @Override // java.util.List
    public final Object get(int i11) {
        switch (this.f30909a) {
            case 0:
                return ((List) this.f30910b).get(AbstractC7332o.m15759u(i11, this));
            default:
                String strGroup = ((C12161k) this.f30910b).f46116a.group(i11);
                return strGroup == null ? "" : strGroup;
        }
    }

    @Override // mu.AbstractC7318e, java.util.List
    public /* bridge */ int indexOf(Object obj) {
        switch (this.f30909a) {
            case 1:
                if (obj instanceof String) {
                    return super.indexOf((String) obj);
                }
                return -1;
            default:
                return super.indexOf(obj);
        }
    }

    @Override // mu.AbstractC7318e, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        switch (this.f30909a) {
            case 0:
                return new C7321f0(this, 0);
            default:
                return super.iterator();
        }
    }

    @Override // mu.AbstractC7318e, java.util.List
    public /* bridge */ int lastIndexOf(Object obj) {
        switch (this.f30909a) {
            case 1:
                if (obj instanceof String) {
                    return super.lastIndexOf((String) obj);
                }
                return -1;
            default:
                return super.lastIndexOf(obj);
        }
    }

    @Override // mu.AbstractC7318e, java.util.List
    public ListIterator listIterator() {
        switch (this.f30909a) {
            case 0:
                return new C7321f0(this, 0);
            default:
                return super.listIterator();
        }
    }

    @Override // mu.AbstractC7318e, java.util.List
    public ListIterator listIterator(int i11) {
        switch (this.f30909a) {
            case 0:
                return new C7321f0(this, i11);
            default:
                return super.listIterator(i11);
        }
    }

    public C7323g0(C12161k c12161k) {
        this.f30910b = c12161k;
    }
}
