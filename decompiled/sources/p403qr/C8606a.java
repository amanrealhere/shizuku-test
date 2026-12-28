package p403qr;

import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: qr.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C8606a {

    /* JADX INFO: renamed from: b */
    public static final C8606a f36290b = new C8606a(new IdentityHashMap());

    /* JADX INFO: renamed from: a */
    public final IdentityHashMap f36291a;

    public C8606a(IdentityHashMap identityHashMap) {
        this.f36291a = identityHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C8606a.class != obj.getClass()) {
            return false;
        }
        IdentityHashMap identityHashMap = ((C8606a) obj).f36291a;
        IdentityHashMap identityHashMap2 = this.f36291a;
        if (identityHashMap2.size() != identityHashMap.size()) {
            return false;
        }
        for (Map.Entry entry : identityHashMap2.entrySet()) {
            if (!identityHashMap.containsKey(entry.getKey()) || !Objects.equals(entry.getValue(), identityHashMap.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int iHash = 0;
        for (Map.Entry entry : this.f36291a.entrySet()) {
            iHash += Objects.hash(entry.getKey(), entry.getValue());
        }
        return iHash;
    }

    public final String toString() {
        return this.f36291a.toString();
    }
}
