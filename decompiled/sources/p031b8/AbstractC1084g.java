package p031b8;

import android.content.Context;
import android.view.View;
import android.view.animation.PathInterpolator;
import b50.AbstractC1064d;
import com.samsung.android.app.smartcapture.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Supplier;
import kotlin.jvm.internal.AbstractC6405j;
import mn.AbstractC7286a;
import mu.AbstractC7332o;
import p003a2.C0056t;
import p004a3.C0076d;
import p077ct.C3546g;
import p077ct.InterfaceC3559t;
import p077ct.InterfaceC3560u;
import p159fx.InterfaceC4908d;
import p214i8.C5662a;
import p295lx.AbstractC7022x;
import p328nw.InterfaceC7675n;
import p328nw.InterfaceC7676o;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.AbstractC8808z;
import p410qz.C8805x0;
import p489uw.C10469b;
import p489uw.C10473f;
import p491v.InterfaceC10592t0;
import p545x9.AbstractC11757i7;
import p545x9.AbstractC11902u8;
import sv.InterfaceC9535a;
import sv.InterfaceC9542h;
import zw.C13194f;

/* JADX INFO: renamed from: b8.g */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1084g implements InterfaceC1083f, InterfaceC3560u, InterfaceC4908d, InterfaceC7676o, InterfaceC9535a, InterfaceC10592t0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4850a;

    /* JADX INFO: renamed from: b */
    public Object f4851b;

    public /* synthetic */ AbstractC1084g(int i11, Object obj) {
        this.f4850a = i11;
        this.f4851b = obj;
    }

    /* JADX INFO: renamed from: E0 */
    public static /* synthetic */ void m2695E0(int i11) {
        String str = (i11 == 1 || i11 == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 1 || i11 == 2) ? 2 : 3];
        if (i11 == 1 || i11 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
        } else {
            objArr[0] = "receiverType";
        }
        if (i11 == 1) {
            objArr[1] = "getType";
        } else if (i11 != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
        } else {
            objArr[1] = "getOriginal";
        }
        if (i11 != 1 && i11 != 2) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i11 != 1 && i11 != 2) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: F0 */
    public static /* synthetic */ void m2696F0(int i11) {
        String str = i11 != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i11 != 1 ? 3 : 2];
        if (i11 != 1) {
            objArr[0] = "annotations";
        } else {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        }
        if (i11 != 1) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        } else {
            objArr[1] = "getAnnotations";
        }
        if (i11 != 1) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i11 == 1) {
            throw new IllegalStateException(str2);
        }
    }

    @Override // p031b8.InterfaceC1083f
    /* JADX INFO: renamed from: A0 */
    public List mo2685A0() {
        return (List) this.f4851b;
    }

    @Override // p031b8.InterfaceC1083f
    /* JADX INFO: renamed from: C0 */
    public boolean mo2686C0() {
        List list = (List) this.f4851b;
        return list.isEmpty() || (list.size() == 1 && ((C5662a) list.get(0)).m13188c());
    }

    /* JADX INFO: renamed from: G0 */
    public void m2697G0(String name, String value) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(value, "value");
        mo2712V0(value);
        m2701K0(name).add(value);
    }

    /* JADX INFO: renamed from: H0 */
    public void m2698H0(InterfaceC3559t stringValues) {
        AbstractC6405j.m14278f(stringValues, "stringValues");
        stringValues.mo10782m(new C0056t(3, this));
    }

    @Override // p077ct.InterfaceC3560u
    /* JADX INFO: renamed from: I */
    public void mo2546I(String name, List values) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(values, "values");
        List listM2701K0 = m2701K0(name);
        Iterator it = values.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            mo2712V0(str);
            listM2701K0.add(str);
        }
    }

    /* JADX INFO: renamed from: I0 */
    public abstract void mo2699I0(C0076d c0076d);

    /* JADX INFO: renamed from: J0 */
    public void m2700J0(AbstractC8792t abstractC8792t) {
        if (!((Class) this.f4851b).isInstance(abstractC8792t)) {
            throw new IllegalArgumentException("unexpected object: ".concat(AbstractC1064d.m2661v(abstractC8792t)));
        }
    }

    /* JADX INFO: renamed from: K0 */
    public List m2701K0(String str) {
        Map map = (Map) this.f4851b;
        List list = (List) map.get(str);
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        mo2711U0(str);
        map.put(str, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: L0 */
    public AbstractC8792t m2702L0(byte[] bArr) throws IOException {
        AbstractC8792t abstractC8792tM18030y = AbstractC8792t.m18030y(bArr);
        m2700J0(abstractC8792tM18030y);
        return abstractC8792tM18030y;
    }

    /* JADX INFO: renamed from: M0 */
    public AbstractC8792t mo2703M0(AbstractC8801w abstractC8801w) {
        throw new IllegalStateException("unexpected implicit constructed encoding");
    }

    /* JADX INFO: renamed from: N0 */
    public AbstractC8792t mo2704N0(C8805x0 c8805x0) {
        throw new IllegalStateException("unexpected implicit primitive encoding");
    }

    /* JADX INFO: renamed from: O0 */
    public String m2705O0(String str) {
        List listMo2560n0 = mo2560n0(str);
        if (listMo2560n0 != null) {
            return (String) AbstractC7332o.m15722J(listMo2560n0);
        }
        return null;
    }

    @Override // p328nw.InterfaceC7676o
    /* JADX INFO: renamed from: P */
    public void mo2230P(Object obj) {
        if (obj instanceof String) {
            ((ArrayList) this.f4851b).add((String) obj);
        }
    }

    /* JADX INFO: renamed from: P0 */
    public abstract String mo2706P0();

    /* JADX INFO: renamed from: Q0 */
    public AbstractC8792t m2707Q0(AbstractC8808z abstractC8808z, boolean z9) {
        AbstractC11757i7.m21070a(abstractC8808z);
        AbstractC8792t abstractC8792tM18058C = abstractC8808z.m18058C(z9, this);
        m2700J0(abstractC8792tM18058C);
        return abstractC8792tM18058C;
    }

    @Override // p328nw.InterfaceC7676o
    /* JADX INFO: renamed from: R */
    public void mo2232R(C13194f c13194f) {
    }

    /* JADX INFO: renamed from: R0 */
    public abstract void mo2708R0();

    /* JADX INFO: renamed from: S0 */
    public abstract void mo2709S0();

    /* JADX INFO: renamed from: T0 */
    public void m2710T0(Object obj, boolean z9) {
        Set set = (Set) this.f4851b;
        int size = set.size();
        if (z9) {
            set.add(obj);
            if (size == 0) {
                mo2708R0();
                return;
            }
            return;
        }
        if (set.remove(obj) && size == 1) {
            mo2709S0();
        }
    }

    /* JADX INFO: renamed from: U0 */
    public void mo2711U0(String name) {
        AbstractC6405j.m14278f(name, "name");
    }

    /* JADX INFO: renamed from: V0 */
    public void mo2712V0(String value) {
        AbstractC6405j.m14278f(value, "value");
    }

    /* JADX INFO: renamed from: W0 */
    public abstract void mo2713W0(String[] strArr);

    @Override // p077ct.InterfaceC3560u
    public void clear() {
        ((Map) this.f4851b).clear();
    }

    @Override // p077ct.InterfaceC3560u
    public boolean contains(String name) {
        AbstractC6405j.m14278f(name, "name");
        return ((Map) this.f4851b).containsKey(name);
    }

    @Override // p077ct.InterfaceC3560u
    public Set entries() {
        Set setEntrySet = ((Map) this.f4851b).entrySet();
        AbstractC6405j.m14278f(setEntrySet, "<this>");
        Set setUnmodifiableSet = Collections.unmodifiableSet(setEntrySet);
        AbstractC6405j.m14277e(setUnmodifiableSet, "unmodifiableSet(this)");
        return setUnmodifiableSet;
    }

    public boolean equals(Object obj) {
        switch (this.f4850a) {
            case 6:
                return this == obj;
            default:
                return super.equals(obj);
        }
    }

    @Override // sv.InterfaceC9535a
    public InterfaceC9542h getAnnotations() {
        InterfaceC9542h interfaceC9542h = (InterfaceC9542h) this.f4851b;
        if (interfaceC9542h != null) {
            return interfaceC9542h;
        }
        m2696F0(1);
        throw null;
    }

    @Override // p159fx.InterfaceC4908d
    public AbstractC7022x getType() {
        AbstractC7022x abstractC7022x = (AbstractC7022x) this.f4851b;
        if (abstractC7022x != null) {
            return abstractC7022x;
        }
        m2695E0(1);
        throw null;
    }

    @Override // p328nw.InterfaceC7676o
    /* JADX INFO: renamed from: i0 */
    public void mo2257i0(C10469b c10469b, C10473f c10473f) {
    }

    @Override // p077ct.InterfaceC3560u
    public boolean isEmpty() {
        return ((Map) this.f4851b).isEmpty();
    }

    @Override // p328nw.InterfaceC7676o
    /* JADX INFO: renamed from: k0 */
    public InterfaceC7675n mo2261k0(C10469b c10469b) {
        return null;
    }

    @Override // p077ct.InterfaceC3560u
    /* JADX INFO: renamed from: l */
    public boolean mo2557l() {
        return true;
    }

    @Override // p328nw.InterfaceC7676o
    /* JADX INFO: renamed from: m */
    public void mo2714m() {
        mo2713W0((String[]) ((ArrayList) this.f4851b).toArray(new String[0]));
    }

    @Override // p077ct.InterfaceC3560u
    /* JADX INFO: renamed from: n0 */
    public List mo2560n0(String name) {
        AbstractC6405j.m14278f(name, "name");
        return (List) ((Map) this.f4851b).get(name);
    }

    @Override // p077ct.InterfaceC3560u
    public Set names() {
        return ((Map) this.f4851b).keySet();
    }

    public String toString() {
        switch (this.f4850a) {
            case 0:
                StringBuilder sb2 = new StringBuilder();
                List list = (List) this.f4851b;
                if (!list.isEmpty()) {
                    sb2.append("values=");
                    sb2.append(Arrays.toString(list.toArray()));
                }
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public AbstractC1084g(String str) {
        this.f4850a = 4;
        this.f4851b = ((Context) ((Supplier) AbstractC7286a.f30820a.f28242b).get()).getSharedPreferences(str, 0);
    }

    public AbstractC1084g(InterfaceC9542h interfaceC9542h) {
        this.f4850a = 9;
        if (interfaceC9542h != null) {
            this.f4851b = interfaceC9542h;
        } else {
            m2696F0(0);
            throw null;
        }
    }

    public AbstractC1084g(AbstractC7022x abstractC7022x) {
        this.f4850a = 2;
        if (abstractC7022x != null) {
            this.f4851b = abstractC7022x;
        } else {
            m2695E0(0);
            throw null;
        }
    }

    public AbstractC1084g(View view) {
        this.f4850a = 8;
        new PathInterpolator(0.1f, 0.1f, 0.0f, 1.0f);
        this.f4851b = view;
        Context context = view.getContext();
        AbstractC11902u8.m21296c(context, R.attr.motionDurationMedium2, 300);
        AbstractC11902u8.m21296c(context, R.attr.motionDurationShort3, 150);
        AbstractC11902u8.m21296c(context, R.attr.motionDurationShort2, 100);
    }

    public AbstractC1084g(int i11) {
        this.f4850a = i11;
        switch (i11) {
            case 3:
                break;
            case 4:
            case 6:
            default:
                this.f4851b = new C3546g();
                break;
            case 5:
                this.f4851b = new ArrayList();
                break;
            case 7:
                this.f4851b = Collections.newSetFromMap(new IdentityHashMap());
                break;
        }
    }
}
