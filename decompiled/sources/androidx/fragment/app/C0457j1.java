package androidx.fragment.app;

import android.util.Log;
import androidx.lifecycle.AbstractC0522b1;
import androidx.lifecycle.C0534f1;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: androidx.fragment.app.j1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0457j1 extends AbstractC0522b1 {

    /* JADX INFO: renamed from: H */
    public static final C0453i1 f1927H = new C0453i1(0);

    /* JADX INFO: renamed from: e */
    public final boolean f1931e;

    /* JADX INFO: renamed from: b */
    public final HashMap f1928b = new HashMap();

    /* JADX INFO: renamed from: c */
    public final HashMap f1929c = new HashMap();

    /* JADX INFO: renamed from: d */
    public final HashMap f1930d = new HashMap();

    /* JADX INFO: renamed from: f */
    public boolean f1932f = false;

    /* JADX INFO: renamed from: s */
    public boolean f1933s = false;

    public C0457j1(boolean z9) {
        this.f1931e = z9;
    }

    @Override // androidx.lifecycle.AbstractC0522b1
    /* JADX INFO: renamed from: d */
    public final void mo1339d() {
        if (AbstractC0441f1.m1276J(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f1932f = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0457j1.class == obj.getClass()) {
            C0457j1 c0457j1 = (C0457j1) obj;
            if (this.f1928b.equals(c0457j1.f1928b) && this.f1929c.equals(c0457j1.f1929c) && this.f1930d.equals(c0457j1.f1930d)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m1340f(Fragment fragment, boolean z9) {
        if (AbstractC0441f1.m1276J(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + fragment);
        }
        m1342h(fragment.mWho, z9);
    }

    /* JADX INFO: renamed from: g */
    public final void m1341g(String str, boolean z9) {
        if (AbstractC0441f1.m1276J(3)) {
            AbstractC0073a.m145A("Clearing non-config state for saved state of Fragment ", str, "FragmentManager");
        }
        m1342h(str, z9);
    }

    /* JADX INFO: renamed from: h */
    public final void m1342h(String str, boolean z9) {
        HashMap map = this.f1929c;
        C0457j1 c0457j1 = (C0457j1) map.get(str);
        if (c0457j1 != null) {
            if (z9) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(c0457j1.f1929c.keySet());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    c0457j1.m1341g((String) it.next(), true);
                }
            }
            c0457j1.mo1339d();
            map.remove(str);
        }
        HashMap map2 = this.f1930d;
        C0534f1 c0534f1 = (C0534f1) map2.get(str);
        if (c0534f1 != null) {
            c0534f1.m1503a();
            map2.remove(str);
        }
    }

    public final int hashCode() {
        return this.f1930d.hashCode() + ((this.f1929c.hashCode() + (this.f1928b.hashCode() * 31)) * 31);
    }

    /* JADX INFO: renamed from: i */
    public final void m1343i(Fragment fragment) {
        if (this.f1933s) {
            if (AbstractC0441f1.m1276J(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f1928b.remove(fragment.mWho) == null || !AbstractC0441f1.m1276J(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + fragment);
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FragmentManagerViewModel{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("} Fragments (");
        Iterator it = this.f1928b.values().iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            if (it.hasNext()) {
                sb2.append(ArcCommonLog.TAG_COMMA);
            }
        }
        sb2.append(") Child Non Config (");
        Iterator it2 = this.f1929c.keySet().iterator();
        while (it2.hasNext()) {
            sb2.append((String) it2.next());
            if (it2.hasNext()) {
                sb2.append(ArcCommonLog.TAG_COMMA);
            }
        }
        sb2.append(") ViewModelStores (");
        Iterator it3 = this.f1930d.keySet().iterator();
        while (it3.hasNext()) {
            sb2.append((String) it3.next());
            if (it3.hasNext()) {
                sb2.append(ArcCommonLog.TAG_COMMA);
            }
        }
        sb2.append(')');
        return sb2.toString();
    }
}
