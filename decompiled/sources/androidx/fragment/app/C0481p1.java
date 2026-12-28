package androidx.fragment.app;

import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: androidx.fragment.app.p1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0481p1 {

    /* JADX INFO: renamed from: d */
    public C0457j1 f2040d;

    /* JADX INFO: renamed from: a */
    public final ArrayList f2037a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public final HashMap f2038b = new HashMap();

    /* JADX INFO: renamed from: c */
    public final HashMap f2039c = new HashMap();

    /* JADX INFO: renamed from: e */
    public int f2041e = 0;

    /* JADX INFO: renamed from: a */
    public final void m1420a(Fragment fragment) {
        if (this.f2037a.contains(fragment)) {
            throw new IllegalStateException("Fragment already added: " + fragment);
        }
        synchronized (this.f2037a) {
            this.f2037a.add(fragment);
        }
        fragment.mAdded = true;
    }

    /* JADX INFO: renamed from: b */
    public final Fragment m1421b(String str) {
        C0477o1 c0477o1 = (C0477o1) this.f2038b.get(str);
        if (c0477o1 != null) {
            return c0477o1.f2024c;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final Fragment m1422c(String str) {
        Fragment fragmentFindFragmentByWho;
        for (C0477o1 c0477o1 : this.f2038b.values()) {
            if (c0477o1 != null && (fragmentFindFragmentByWho = c0477o1.f2024c.findFragmentByWho(str)) != null) {
                return fragmentFindFragmentByWho;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final ArrayList m1423d() {
        ArrayList arrayList = new ArrayList();
        for (C0477o1 c0477o1 : this.f2038b.values()) {
            if (c0477o1 != null) {
                arrayList.add(c0477o1);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public final ArrayList m1424e() {
        ArrayList arrayList = new ArrayList();
        for (C0477o1 c0477o1 : this.f2038b.values()) {
            if (c0477o1 != null) {
                arrayList.add(c0477o1.f2024c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public final List m1425f() {
        ArrayList arrayList;
        if (this.f2037a.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.f2037a) {
            arrayList = new ArrayList(this.f2037a);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public final void m1426g(C0477o1 c0477o1) {
        Fragment fragment = c0477o1.f2024c;
        String str = fragment.mWho;
        HashMap map = this.f2038b;
        if (map.get(str) != null) {
            return;
        }
        map.put(fragment.mWho, c0477o1);
        Log.d("FragmentManager", this + " put " + fragment + " to Active Fragments, mActive size: " + map.size());
        if (fragment.mRetainInstanceChangedWhileDetached) {
            if (fragment.mRetainInstance) {
                C0457j1 c0457j1 = this.f2040d;
                HashMap map2 = c0457j1.f1928b;
                if (c0457j1.f1933s) {
                    if (AbstractC0441f1.m1276J(2)) {
                        Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
                    }
                } else if (!map2.containsKey(fragment.mWho)) {
                    map2.put(fragment.mWho, fragment);
                    if (AbstractC0441f1.m1276J(2)) {
                        Log.v("FragmentManager", "Updating retained Fragments: Added " + fragment);
                    }
                }
            } else {
                this.f2040d.m1343i(fragment);
            }
            fragment.mRetainInstanceChangedWhileDetached = false;
        }
        if (AbstractC0441f1.m1276J(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + fragment);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m1427h(C0477o1 c0477o1) {
        Fragment fragment = c0477o1.f2024c;
        if (fragment.mRetainInstance) {
            this.f2040d.m1343i(fragment);
        }
        String str = fragment.mWho;
        HashMap map = this.f2038b;
        if (map.get(str) != c0477o1) {
            return;
        }
        C0477o1 c0477o2 = (C0477o1) map.put(fragment.mWho, null);
        Log.d("FragmentManager", this + "put null to Active Fragments, mActive size: " + map.size() + ", fragment: " + fragment);
        if (c0477o2 != null && AbstractC0441f1.m1276J(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + fragment);
        }
    }

    /* JADX INFO: renamed from: i */
    public final Bundle m1428i(Bundle bundle, String str) {
        HashMap map = this.f2039c;
        return bundle != null ? (Bundle) map.put(str, bundle) : (Bundle) map.remove(str);
    }
}
