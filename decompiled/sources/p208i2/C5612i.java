package p208i2;

import bv.InterfaceC1205a;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import lu.InterfaceC6856e;
import p004a3.AbstractC0073a;
import p081d2.AbstractC3763k0;

/* JADX INFO: renamed from: i2.i */
/* JADX INFO: loaded from: classes.dex */
public final class C5612i implements Iterable, InterfaceC1205a {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f25615a = new LinkedHashMap();

    /* JADX INFO: renamed from: b */
    public boolean f25616b;

    /* JADX INFO: renamed from: c */
    public boolean f25617c;

    /* JADX INFO: renamed from: e */
    public final Object m13121e(C5622s c5622s) {
        Object obj = this.f25615a.get(c5622s);
        if (obj != null) {
            return obj;
        }
        throw new IllegalStateException("Key not present: " + c5622s + " - consider getOrElse or getOrNull");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5612i)) {
            return false;
        }
        C5612i c5612i = (C5612i) obj;
        return AbstractC6405j.m14274b(this.f25615a, c5612i.f25615a) && this.f25616b == c5612i.f25616b && this.f25617c == c5612i.f25617c;
    }

    /* JADX INFO: renamed from: f */
    public final void m13122f(C5622s c5622s, Object obj) {
        boolean z9 = obj instanceof C5604a;
        LinkedHashMap linkedHashMap = this.f25615a;
        if (!z9 || !linkedHashMap.containsKey(c5622s)) {
            linkedHashMap.put(c5622s, obj);
            return;
        }
        Object obj2 = linkedHashMap.get(c5622s);
        AbstractC6405j.m14276d(obj2, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
        C5604a c5604a = (C5604a) obj2;
        C5604a c5604a2 = (C5604a) obj;
        String str = c5604a2.f25576a;
        if (str == null) {
            str = c5604a.f25576a;
        }
        InterfaceC6856e interfaceC6856e = c5604a2.f25577b;
        if (interfaceC6856e == null) {
            interfaceC6856e = c5604a.f25577b;
        }
        linkedHashMap.put(c5622s, new C5604a(str, interfaceC6856e));
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f25617c) + AbstractC0073a.m151c(this.f25615a.hashCode() * 31, 31, this.f25616b);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f25615a.entrySet().iterator();
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        if (this.f25616b) {
            sb2.append("mergeDescendants=true");
            str = ArcCommonLog.TAG_COMMA;
        } else {
            str = "";
        }
        if (this.f25617c) {
            sb2.append(str);
            sb2.append("isClearingSemantics=true");
            str = ArcCommonLog.TAG_COMMA;
        }
        for (Map.Entry entry : this.f25615a.entrySet()) {
            C5622s c5622s = (C5622s) entry.getKey();
            Object value = entry.getValue();
            sb2.append(str);
            sb2.append(c5622s.f25676a);
            sb2.append(" : ");
            sb2.append(value);
            str = ArcCommonLog.TAG_COMMA;
        }
        return AbstractC3763k0.m11101s(this) + "{ " + ((Object) sb2) + " }";
    }
}
