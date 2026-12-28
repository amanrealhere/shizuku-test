package p283ld;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p474u9.AbstractC10237q7;

/* JADX INFO: renamed from: ld.c */
/* JADX INFO: loaded from: classes.dex */
public final class C6730c {

    /* JADX INFO: renamed from: a */
    public final HashMap f29317a = new HashMap();

    public C6730c(Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C6729b c6729b = (C6729b) it.next();
            HashMap map = this.f29317a;
            c6729b.getClass();
            map.put(AbstractC6728a.class, c6729b.f29316a);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m14873a(String str) {
        if (TextUtils.isEmpty(str)) {
            AbstractC10237q7.m19506i("Failure to build logs [setting preference] : Setting key cannot be null.");
        }
        HashMap map = this.f29317a;
        if (!map.containsKey("samsung_capture_sa_status_shared_prefs") && !TextUtils.isEmpty("samsung_capture_sa_status_shared_prefs")) {
            map.put("samsung_capture_sa_status_shared_prefs", new HashSet());
        } else if (TextUtils.isEmpty("samsung_capture_sa_status_shared_prefs")) {
            AbstractC10237q7.m19506i("Failure to build logs [setting preference] : Preference name cannot be null.");
        }
        ((Set) map.get("samsung_capture_sa_status_shared_prefs")).add(str);
    }

    public C6730c() {
    }
}
