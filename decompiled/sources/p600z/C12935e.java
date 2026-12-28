package p600z;

import androidx.datastore.preferences.protobuf.C0367i1;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import mu.AbstractC7329l;

/* JADX INFO: renamed from: z.e */
/* JADX INFO: loaded from: classes.dex */
public final class C12935e extends C12938f0 implements Map {

    /* JADX INFO: renamed from: d */
    public C0367i1 f47849d;

    /* JADX INFO: renamed from: e */
    public C12929b f47850e;

    /* JADX INFO: renamed from: f */
    public C12933d f47851f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12935e(C12938f0 c12938f0) {
        super(0);
        int i11 = c12938f0.f47858c;
        m22428b(this.f47858c + i11);
        if (this.f47858c != 0) {
            for (int i12 = 0; i12 < i11; i12++) {
                put(c12938f0.m22432f(i12), c12938f0.m22435i(i12));
            }
        } else if (i11 > 0) {
            AbstractC7329l.m15692i(0, 0, c12938f0.f47856a, this.f47856a, i11);
            AbstractC7329l.m15691h(0, 0, i11 << 1, c12938f0.f47857b, this.f47857b);
            this.f47858c = i11;
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        C0367i1 c0367i1 = this.f47849d;
        if (c0367i1 != null) {
            return c0367i1;
        }
        C0367i1 c0367i2 = new C0367i1(6, this);
        this.f47849d = c0367i2;
        return c0367i2;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m22423j(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m22424k(Collection collection) {
        int i11 = this.f47858c;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i11 != this.f47858c;
    }

    @Override // java.util.Map
    public final Set keySet() {
        C12929b c12929b = this.f47850e;
        if (c12929b != null) {
            return c12929b;
        }
        C12929b c12929b2 = new C12929b(this);
        this.f47850e = c12929b2;
        return c12929b2;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m22425l(Collection collection) {
        int i11 = this.f47858c;
        for (int i12 = i11 - 1; i12 >= 0; i12--) {
            if (!collection.contains(m22432f(i12))) {
                m22433g(i12);
            }
        }
        return i11 != this.f47858c;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        m22428b(map.size() + this.f47858c);
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        C12933d c12933d = this.f47851f;
        if (c12933d != null) {
            return c12933d;
        }
        C12933d c12933d2 = new C12933d(this);
        this.f47851f = c12933d2;
        return c12933d2;
    }
}
