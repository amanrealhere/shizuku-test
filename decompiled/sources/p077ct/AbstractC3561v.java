package p077ct;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;

/* JADX INFO: renamed from: ct.v */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3561v implements InterfaceC3559t {

    /* JADX INFO: renamed from: c */
    public final Map f19392c;

    public AbstractC3561v(Map values) {
        AbstractC6405j.m14278f(values, "values");
        C3546g c3546g = new C3546g();
        for (Map.Entry entry : values.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i11 = 0; i11 < size; i11++) {
                arrayList.add((String) list.get(i11));
            }
            c3546g.put(str, arrayList);
        }
        this.f19392c = c3546g;
    }

    @Override // p077ct.InterfaceC3559t
    public final Set entries() {
        Set setEntrySet = this.f19392c.entrySet();
        AbstractC6405j.m14278f(setEntrySet, "<this>");
        Set setUnmodifiableSet = Collections.unmodifiableSet(setEntrySet);
        AbstractC6405j.m14277e(setUnmodifiableSet, "unmodifiableSet(this)");
        return setUnmodifiableSet;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InterfaceC3559t)) {
            return false;
        }
        InterfaceC3559t interfaceC3559t = (InterfaceC3559t) obj;
        if (true != interfaceC3559t.mo10781l()) {
            return false;
        }
        return entries().equals(interfaceC3559t.entries());
    }

    public final int hashCode() {
        Set setEntries = entries();
        return setEntries.hashCode() + (Boolean.hashCode(true) * 961);
    }

    @Override // p077ct.InterfaceC3559t
    public final boolean isEmpty() {
        return this.f19392c.isEmpty();
    }

    @Override // p077ct.InterfaceC3559t
    /* JADX INFO: renamed from: l */
    public final boolean mo10781l() {
        return true;
    }

    @Override // p077ct.InterfaceC3559t
    /* JADX INFO: renamed from: m */
    public final void mo10782m(Function2 function2) {
        for (Map.Entry entry : this.f19392c.entrySet()) {
            function2.invoke((String) entry.getKey(), (List) entry.getValue());
        }
    }

    @Override // p077ct.InterfaceC3559t
    /* JADX INFO: renamed from: n */
    public final String mo10783n(String str) {
        List list = (List) this.f19392c.get(str);
        if (list != null) {
            return (String) AbstractC7332o.m15722J(list);
        }
        return null;
    }
}
