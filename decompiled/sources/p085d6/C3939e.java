package p085d6;

import android.os.Bundle;
import androidx.lifecycle.C0545k;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import p537x.C11577b;
import p537x.C11578c;
import p537x.C11581f;

/* JADX INFO: renamed from: d6.e */
/* JADX INFO: loaded from: classes.dex */
public final class C3939e {

    /* JADX INFO: renamed from: b */
    public boolean f20542b;

    /* JADX INFO: renamed from: c */
    public Bundle f20543c;

    /* JADX INFO: renamed from: d */
    public boolean f20544d;

    /* JADX INFO: renamed from: e */
    public C3935a f20545e;

    /* JADX INFO: renamed from: a */
    public final C11581f f20541a = new C11581f();

    /* JADX INFO: renamed from: f */
    public boolean f20546f = true;

    /* JADX INFO: renamed from: a */
    public final Bundle m11370a(String key) {
        AbstractC6405j.m14278f(key, "key");
        if (!this.f20544d) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        }
        Bundle bundle = this.f20543c;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle.getBundle(key);
        Bundle bundle3 = this.f20543c;
        if (bundle3 != null) {
            bundle3.remove(key);
        }
        Bundle bundle4 = this.f20543c;
        if (bundle4 != null && !bundle4.isEmpty()) {
            return bundle2;
        }
        this.f20543c = null;
        return bundle2;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC3938d m11371b() {
        String str;
        InterfaceC3938d interfaceC3938d;
        Iterator it = this.f20541a.iterator();
        do {
            C11577b c11577b = (C11577b) it;
            if (!c11577b.hasNext()) {
                return null;
            }
            Map.Entry components = (Map.Entry) c11577b.next();
            AbstractC6405j.m14277e(components, "components");
            str = (String) components.getKey();
            interfaceC3938d = (InterfaceC3938d) components.getValue();
        } while (!AbstractC6405j.m14274b(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return interfaceC3938d;
    }

    /* JADX INFO: renamed from: c */
    public final void m11372c(String str, InterfaceC3938d provider) {
        Object obj;
        AbstractC6405j.m14278f(provider, "provider");
        C11581f c11581f = this.f20541a;
        C11578c c11578cMo20849e = c11581f.mo20849e(str);
        if (c11578cMo20849e != null) {
            obj = c11578cMo20849e.f44808b;
        } else {
            C11578c c11578c = new C11578c(str, provider);
            c11581f.f44817d++;
            C11578c c11578c2 = c11581f.f44815b;
            if (c11578c2 == null) {
                c11581f.f44814a = c11578c;
                c11581f.f44815b = c11578c;
            } else {
                c11578c2.f44809c = c11578c;
                c11578c.f44810d = c11578c2;
                c11581f.f44815b = c11578c;
            }
            obj = null;
        }
        if (((InterfaceC3938d) obj) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m11373d() {
        if (!this.f20546f) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        C3935a c3935a = this.f20545e;
        if (c3935a == null) {
            c3935a = new C3935a(this);
        }
        this.f20545e = c3935a;
        try {
            C0545k.class.getDeclaredConstructor(null);
            C3935a c3935a2 = this.f20545e;
            if (c3935a2 != null) {
                ((LinkedHashSet) c3935a2.f20538b).add(C0545k.class.getName());
            }
        } catch (NoSuchMethodException e2) {
            throw new IllegalArgumentException("Class " + C0545k.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
        }
    }
}
