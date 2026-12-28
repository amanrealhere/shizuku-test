package p041c1;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;
import mu.AbstractC7313b0;
import mu.AbstractC7333p;
import p003a2.C0069z0;
import p004a3.C0076d;
import p474u9.AbstractC10289w;
import p578y9.AbstractC12524md;

/* JADX INFO: renamed from: c1.k */
/* JADX INFO: loaded from: classes.dex */
public final class C1326k implements InterfaceC1325j {

    /* JADX INFO: renamed from: a */
    public final AbstractC6406k f5459a;

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f5460b;

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap f5461c;

    /* JADX WARN: Multi-variable type inference failed */
    public C1326k(Map map, Function1 function1) {
        this.f5459a = (AbstractC6406k) function1;
        this.f5460b = map != null ? AbstractC7313b0.m15646m(map) : new LinkedHashMap();
        this.f5461c = new LinkedHashMap();
    }

    @Override // p041c1.InterfaceC1325j
    /* JADX INFO: renamed from: a */
    public final C0076d mo3039a(String str, C0069z0 c0069z0) {
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            if (!AbstractC12524md.m22042c(str.charAt(i11))) {
                LinkedHashMap linkedHashMap = this.f5461c;
                Object arrayList = linkedHashMap.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(str, arrayList);
                }
                ((List) arrayList).add(c0069z0);
                return new C0076d(this, str, c0069z0, 4);
            }
        }
        throw new IllegalArgumentException("Registered key is empty or blank");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.k] */
    @Override // p041c1.InterfaceC1325j
    /* JADX INFO: renamed from: b */
    public final boolean mo3040b(Object obj) {
        return ((Boolean) this.f5459a.invoke(obj)).booleanValue();
    }

    @Override // p041c1.InterfaceC1325j
    /* JADX INFO: renamed from: c */
    public final Object mo3041c(String str) {
        LinkedHashMap linkedHashMap = this.f5460b;
        List list = (List) linkedHashMap.remove(str);
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (list.size() > 1) {
            linkedHashMap.put(str, list.subList(1, list.size()));
        }
        return list.get(0);
    }

    /* JADX INFO: renamed from: d */
    public final Map m3042d() {
        LinkedHashMap linkedHashMapM15646m = AbstractC7313b0.m15646m(this.f5460b);
        for (Map.Entry entry : this.f5461c.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list.size() == 1) {
                Object objInvoke = ((Function0) list.get(0)).invoke();
                if (objInvoke == null) {
                    continue;
                } else {
                    if (!mo3040b(objInvoke)) {
                        throw new IllegalStateException(AbstractC10289w.m19552a(objInvoke).toString());
                    }
                    linkedHashMapM15646m.put(str, AbstractC7333p.m15771a(objInvoke));
                }
            } else {
                int size = list.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i11 = 0; i11 < size; i11++) {
                    Object objInvoke2 = ((Function0) list.get(i11)).invoke();
                    if (objInvoke2 != null && !mo3040b(objInvoke2)) {
                        throw new IllegalStateException(AbstractC10289w.m19552a(objInvoke2).toString());
                    }
                    arrayList.add(objInvoke2);
                }
                linkedHashMapM15646m.put(str, arrayList);
            }
        }
        return linkedHashMapM15646m;
    }
}
