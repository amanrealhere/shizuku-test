package mn;

import android.content.SharedPreferences;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.C2157e;
import com.samsung.android.p064ia.support.C2740a;
import java.util.HashMap;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Supplier;
import p031b8.AbstractC1084g;
import p244jq.C6183c;
import p324nn.AbstractC7563a;
import p324nn.C7568f;

/* JADX INFO: renamed from: mn.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C7288c implements Supplier, Consumer {

    /* JADX INFO: renamed from: d */
    public static final HashMap f30822d;

    /* JADX INFO: renamed from: a */
    public final String f30823a;

    /* JADX INFO: renamed from: b */
    public final Object f30824b;

    /* JADX INFO: renamed from: c */
    public final AbstractC1084g f30825c;

    static {
        HashMap map = new HashMap();
        f30822d = map;
        map.put(Boolean.class, new C6183c(2));
        map.put(Float.class, new C6183c(3));
        map.put(Integer.class, new C6183c(4));
        map.put(Long.class, new C6183c(5));
        map.put(String.class, new C6183c(6));
        map.put(Set.class, new C6183c(7));
    }

    public C7288c(AbstractC1084g abstractC1084g, String str, Object obj) {
        this.f30825c = abstractC1084g;
        this.f30823a = str;
        this.f30824b = obj;
    }

    /* JADX INFO: renamed from: a */
    public final void m15614a() {
        ((SharedPreferences) this.f30825c.f4851b).edit().remove(this.f30823a).apply();
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i11 = 12;
        f30822d.entrySet().stream().filter(new C2740a(i11, obj)).findAny().ifPresent(new C2157e(i11, this, obj));
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        C7568f c7568f;
        Object obj = this.f30824b;
        try {
            Object obj2 = ((SharedPreferences) this.f30825c.f4851b).getAll().get(this.f30823a);
            if (obj2 == null) {
                obj2 = obj;
            }
            c7568f = new C7568f(obj2);
        } catch (Throwable th2) {
            th2.printStackTrace();
            c7568f = new C7568f(obj, AbstractC7563a.m16099a(th2));
        }
        return c7568f.f31666d;
    }
}
