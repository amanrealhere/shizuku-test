package androidx.datastore.preferences.protobuf;

import com.google.protobuf.C1871j9;
import com.sec.spac.shaded.google.protobuf.C3492q1;
import com.sec.spac.shaded.google.protobuf.C3496r1;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import p475ub.C10340b;
import p475ub.C10342c;
import p475ub.C10349j;
import p475ub.C10350k;
import p475ub.C10354o;
import p511vw.C10812a0;
import p600z.C12931c;
import p600z.C12935e;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i1 */
/* JADX INFO: loaded from: classes.dex */
public class C0367i1 extends AbstractSet {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1670a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Map f1671b;

    public /* synthetic */ C0367i1(int i11, Map map) {
        this.f1670a = i11;
        this.f1671b = map;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        switch (this.f1670a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                if (contains(entry)) {
                    return false;
                }
                ((C0358f1) this.f1671b).put((Comparable) entry.getKey(), entry.getValue());
                return true;
            case 1:
                Map.Entry entry2 = (Map.Entry) obj;
                if (contains(entry2)) {
                    return false;
                }
                ((C1871j9) this.f1671b).put((Comparable) entry2.getKey(), entry2.getValue());
                return true;
            case 5:
                Map.Entry entry3 = (Map.Entry) obj;
                if (contains(entry3)) {
                    return false;
                }
                ((C10812a0) this.f1671b).put((Comparable) entry3.getKey(), entry3.getValue());
                return true;
            default:
                return super.add(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        switch (this.f1670a) {
            case 0:
                ((C0358f1) this.f1671b).clear();
                break;
            case 1:
                ((C1871j9) this.f1671b).clear();
                break;
            case 2:
            case 3:
            default:
                super.clear();
                break;
            case 4:
                C10350k c10350k = (C10350k) this.f1671b;
                Iterator it = c10350k.f41507b.f41491c.iterator();
                while (it.hasNext()) {
                    c10350k.f41507b.m19606a((String) it.next()).m19623e(c10350k.f41506a, null);
                }
                break;
            case 5:
                ((C10812a0) this.f1671b).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        switch (this.f1670a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                Object obj2 = ((C0358f1) this.f1671b).get(entry.getKey());
                Object value = entry.getValue();
                return obj2 == value || (obj2 != null && obj2.equals(value));
            case 1:
                Map.Entry entry2 = (Map.Entry) obj;
                Object obj3 = ((C1871j9) this.f1671b).get(entry2.getKey());
                Object value2 = entry2.getValue();
                return obj3 == value2 || (obj3 != null && obj3.equals(value2));
            case 2:
                Map.Entry entry3 = (Map.Entry) obj;
                ((C3496r1) this.f1671b).get(entry3.getKey());
                return entry3.getValue() == null;
            case 3:
            case 4:
            default:
                return super.contains(obj);
            case 5:
                Map.Entry entry4 = (Map.Entry) obj;
                Object obj4 = ((C10812a0) this.f1671b).get(entry4.getKey());
                Object value3 = entry4.getValue();
                return obj4 == value3 || (obj4 != null && obj4.equals(value3));
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        switch (this.f1670a) {
            case 4:
                C10350k c10350k = (C10350k) this.f1671b;
                Iterator it = c10350k.f41507b.f41491c.iterator();
                while (it.hasNext()) {
                    if (C10354o.m19619a(c10350k.f41506a, c10350k.f41507b.m19606a((String) it.next()).f41522b) != null) {
                        return false;
                    }
                }
                return true;
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        switch (this.f1670a) {
            case 0:
                return new C0364h1((C0358f1) this.f1671b, 0);
            case 1:
                return new C0364h1((C1871j9) this.f1671b, 1);
            case 2:
                C3496r1 c3496r1 = (C3496r1) this.f1671b;
                c3496r1.m10729d();
                return new C3492q1(c3496r1);
            case 3:
                return new C10340b((C10342c) this.f1671b);
            case 4:
                return new C10349j((C10350k) this.f1671b);
            case 5:
                return new C0364h1((C10812a0) this.f1671b, 2);
            default:
                return new C12931c((C12935e) this.f1671b);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        switch (this.f1670a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                if (!contains(entry)) {
                    return false;
                }
                ((C0358f1) this.f1671b).remove(entry.getKey());
                return true;
            case 1:
                Map.Entry entry2 = (Map.Entry) obj;
                if (!contains(entry2)) {
                    return false;
                }
                ((C1871j9) this.f1671b).remove(entry2.getKey());
                return true;
            case 5:
                Map.Entry entry3 = (Map.Entry) obj;
                if (!contains(entry3)) {
                    return false;
                }
                ((C10812a0) this.f1671b).remove(entry3.getKey());
                return true;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f1670a) {
            case 0:
                return ((C0358f1) this.f1671b).size();
            case 1:
                return ((C1871j9) this.f1671b).size();
            case 2:
                C3496r1 c3496r1 = (C3496r1) this.f1671b;
                c3496r1.m10729d();
                return c3496r1.f19270b;
            case 3:
                return ((C10342c) this.f1671b).f41483a;
            case 4:
                C10350k c10350k = (C10350k) this.f1671b;
                Iterator it = c10350k.f41507b.f41491c.iterator();
                int i11 = 0;
                while (it.hasNext()) {
                    if (C10354o.m19619a(c10350k.f41506a, c10350k.f41507b.m19606a((String) it.next()).f41522b) != null) {
                        i11++;
                    }
                }
                return i11;
            case 5:
                return ((C10812a0) this.f1671b).size();
            default:
                return ((C12935e) this.f1671b).f47858c;
        }
    }
}
