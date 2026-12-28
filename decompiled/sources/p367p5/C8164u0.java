package p367p5;

import android.view.View;
import androidx.recyclerview.widget.AbstractC0589d0;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p001a0.AbstractC0001a;
import p001a0.C0002b;
import p088d9.C3977g;

/* JADX INFO: renamed from: p5.u0 */
/* JADX INFO: loaded from: classes.dex */
public class C8164u0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f34527a;

    /* JADX INFO: renamed from: b */
    public int f34528b;

    /* JADX INFO: renamed from: c */
    public int f34529c;

    /* JADX INFO: renamed from: d */
    public int f34530d;

    /* JADX INFO: renamed from: e */
    public int f34531e;

    /* JADX INFO: renamed from: f */
    public final Object f34532f;

    /* JADX INFO: renamed from: g */
    public final Object f34533g;

    public C8164u0(int i11) {
        this.f34527a = 1;
        this.f34528b = i11;
        if (i11 <= 0) {
            AbstractC0001a.m5c("maxSize <= 0");
            throw null;
        }
        this.f34532f = new C0002b(0);
        this.f34533g = new C3977g(1);
    }

    /* JADX INFO: renamed from: a */
    public void m17283a() {
        View view = (View) AbstractC2834b.m8491h(1, (ArrayList) this.f34532f);
        C8158r0 c8158r0 = (C8158r0) view.getLayoutParams();
        this.f34529c = ((StaggeredGridLayoutManager) this.f34533g).f2894r.mo12690g(view);
        c8158r0.getClass();
    }

    /* JADX INFO: renamed from: b */
    public void m17284b() {
        ((ArrayList) this.f34532f).clear();
        this.f34528b = Integer.MIN_VALUE;
        this.f34529c = Integer.MIN_VALUE;
        this.f34530d = 0;
    }

    /* JADX INFO: renamed from: c */
    public Object mo17285c(Object key) {
        AbstractC6405j.m14278f(key, "key");
        return null;
    }

    /* JADX INFO: renamed from: d */
    public void mo17286d(boolean z9, Object key, Object oldValue, Object obj) {
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(oldValue, "oldValue");
    }

    /* JADX INFO: renamed from: e */
    public int m17287e() {
        ArrayList arrayList = (ArrayList) this.f34532f;
        return ((StaggeredGridLayoutManager) this.f34533g).f2899w ? m17289g(arrayList.size() - 1, -1, false, true) : m17289g(0, arrayList.size(), false, true);
    }

    /* JADX INFO: renamed from: f */
    public int m17288f() {
        ArrayList arrayList = (ArrayList) this.f34532f;
        return ((StaggeredGridLayoutManager) this.f34533g).f2899w ? m17289g(0, arrayList.size(), false, true) : m17289g(arrayList.size() - 1, -1, false, true);
    }

    /* JADX INFO: renamed from: g */
    public int m17289g(int i11, int i12, boolean z9, boolean z11) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) this.f34533g;
        int iMo12699p = staggeredGridLayoutManager.f2894r.mo12699p();
        int iMo12695l = staggeredGridLayoutManager.f2894r.mo12695l();
        int i13 = i12 > i11 ? 1 : -1;
        while (i11 != i12) {
            View view = (View) ((ArrayList) this.f34532f).get(i11);
            int iMo12693j = staggeredGridLayoutManager.f2894r.mo12693j(view);
            int iMo12690g = staggeredGridLayoutManager.f2894r.mo12690g(view);
            boolean z12 = false;
            boolean z13 = !z11 ? iMo12693j >= iMo12695l : iMo12693j > iMo12695l;
            if (!z11 ? iMo12690g > iMo12699p : iMo12690g >= iMo12699p) {
                z12 = true;
            }
            if (z13 && z12) {
                if (z9) {
                    return AbstractC0589d0.m1953N(view);
                }
                if (iMo12693j < iMo12699p || iMo12690g > iMo12695l) {
                    return AbstractC0589d0.m1953N(view);
                }
            }
            i11 += i13;
        }
        return -1;
    }

    /* JADX INFO: renamed from: h */
    public Object m17290h(Object key) {
        Object objPut;
        AbstractC6405j.m14278f(key, "key");
        synchronized (((C3977g) this.f34533g)) {
            C0002b c0002b = (C0002b) this.f34532f;
            c0002b.getClass();
            Object obj = c0002b.f3a.get(key);
            if (obj != null) {
                this.f34530d++;
                return obj;
            }
            this.f34531e++;
            Object objMo17285c = mo17285c(key);
            if (objMo17285c == null) {
                return null;
            }
            synchronized (((C3977g) this.f34533g)) {
                C0002b c0002b2 = (C0002b) this.f34532f;
                c0002b2.getClass();
                objPut = c0002b2.f3a.put(key, objMo17285c);
                if (objPut != null) {
                    C0002b c0002b3 = (C0002b) this.f34532f;
                    c0002b3.getClass();
                    c0002b3.f3a.put(key, objPut);
                } else {
                    this.f34529c++;
                }
            }
            if (objPut != null) {
                mo17286d(false, key, objMo17285c, objPut);
                return objPut;
            }
            m17295m(this.f34528b);
            return objMo17285c;
        }
    }

    /* JADX INFO: renamed from: i */
    public int m17291i(int i11) {
        int i12 = this.f34529c;
        if (i12 != Integer.MIN_VALUE) {
            return i12;
        }
        if (((ArrayList) this.f34532f).size() == 0) {
            return i11;
        }
        m17283a();
        return this.f34529c;
    }

    /* JADX INFO: renamed from: j */
    public View m17292j(int i11, int i12) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) this.f34533g;
        ArrayList arrayList = (ArrayList) this.f34532f;
        View view = null;
        if (i12 != -1) {
            int size = arrayList.size() - 1;
            while (size >= 0) {
                View view2 = (View) arrayList.get(size);
                if ((staggeredGridLayoutManager.f2899w && AbstractC0589d0.m1953N(view2) >= i11) || ((!staggeredGridLayoutManager.f2899w && AbstractC0589d0.m1953N(view2) <= i11) || !view2.hasFocusable())) {
                    break;
                }
                size--;
                view = view2;
            }
            return view;
        }
        int size2 = arrayList.size();
        int i13 = 0;
        while (i13 < size2) {
            View view3 = (View) arrayList.get(i13);
            if ((staggeredGridLayoutManager.f2899w && AbstractC0589d0.m1953N(view3) <= i11) || ((!staggeredGridLayoutManager.f2899w && AbstractC0589d0.m1953N(view3) >= i11) || !view3.hasFocusable())) {
                break;
            }
            i13++;
            view = view3;
        }
        return view;
    }

    /* JADX INFO: renamed from: k */
    public int m17293k(int i11) {
        ArrayList arrayList = (ArrayList) this.f34532f;
        int i12 = this.f34528b;
        if (i12 != Integer.MIN_VALUE) {
            return i12;
        }
        if (arrayList.size() == 0) {
            return i11;
        }
        View view = (View) arrayList.get(0);
        C8158r0 c8158r0 = (C8158r0) view.getLayoutParams();
        this.f34528b = ((StaggeredGridLayoutManager) this.f34533g).f2894r.mo12693j(view);
        c8158r0.getClass();
        return this.f34528b;
    }

    /* JADX INFO: renamed from: l */
    public Object m17294l(Object key, Object value) {
        Object objPut;
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(value, "value");
        synchronized (((C3977g) this.f34533g)) {
            this.f34529c++;
            C0002b c0002b = (C0002b) this.f34532f;
            c0002b.getClass();
            objPut = c0002b.f3a.put(key, value);
            if (objPut != null) {
                this.f34529c--;
            }
        }
        if (objPut != null) {
            mo17286d(false, key, objPut, value);
        }
        m17295m(this.f34528b);
        return objPut;
    }

    /* JADX INFO: renamed from: m */
    public void m17295m(int i11) {
        Object key;
        Object value;
        while (true) {
            synchronized (((C3977g) this.f34533g)) {
                try {
                    if (this.f34529c < 0 || (((C0002b) this.f34532f).f3a.isEmpty() && this.f34529c != 0)) {
                        break;
                    }
                    if (this.f34529c > i11 && !((C0002b) this.f34532f).f3a.isEmpty()) {
                        Set setEntrySet = ((C0002b) this.f34532f).f3a.entrySet();
                        AbstractC6405j.m14277e(setEntrySet, "<get-entries>(...)");
                        Map.Entry entry = (Map.Entry) AbstractC7332o.m15721I(setEntrySet);
                        if (entry == null) {
                            return;
                        }
                        key = entry.getKey();
                        value = entry.getValue();
                        C0002b c0002b = (C0002b) this.f34532f;
                        c0002b.getClass();
                        AbstractC6405j.m14278f(key, "key");
                        c0002b.f3a.remove(key);
                        int i12 = this.f34529c;
                        AbstractC6405j.m14278f(value, "value");
                        this.f34529c = i12 - 1;
                    }
                    return;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            mo17286d(true, key, value, null);
        }
        throw new IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!");
    }

    public String toString() {
        String str;
        switch (this.f34527a) {
            case 1:
                synchronized (((C3977g) this.f34533g)) {
                    try {
                        int i11 = this.f34530d;
                        int i12 = this.f34531e + i11;
                        str = "LruCache[maxSize=" + this.f34528b + ",hits=" + this.f34530d + ",misses=" + this.f34531e + ",hitRate=" + (i12 != 0 ? (i11 * 100) / i12 : 0) + "%]";
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return str;
            default:
                return super.toString();
        }
    }

    public C8164u0(StaggeredGridLayoutManager staggeredGridLayoutManager, int i11) {
        this.f34527a = 0;
        this.f34533g = staggeredGridLayoutManager;
        this.f34532f = new ArrayList();
        this.f34528b = Integer.MIN_VALUE;
        this.f34529c = Integer.MIN_VALUE;
        this.f34530d = 0;
        this.f34531e = i11;
    }
}
