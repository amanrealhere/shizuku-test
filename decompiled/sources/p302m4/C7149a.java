package p302m4;

import im.C5685a;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7315c0;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p115e8.C4206c;

/* JADX INFO: renamed from: m4.a */
/* JADX INFO: loaded from: classes.dex */
public final class C7149a {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f30429a;

    /* JADX INFO: renamed from: b */
    public final C4206c f30430b;

    public C7149a(LinkedHashMap linkedHashMap, boolean z9) {
        this.f30429a = linkedHashMap;
        this.f30430b = new C4206c(z9);
    }

    /* JADX INFO: renamed from: a */
    public final Map m15492a() {
        Pair pair;
        Set<Map.Entry> setEntrySet = this.f30429a.entrySet();
        int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(setEntrySet, 10));
        if (iM15647a < 16) {
            iM15647a = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM15647a);
        for (Map.Entry entry : setEntrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                Object key = entry.getKey();
                byte[] bArr = (byte[]) value;
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                AbstractC6405j.m14277e(bArrCopyOf, "copyOf(...)");
                pair = new Pair(key, bArrCopyOf);
            } else {
                pair = new Pair(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(pair.f28131a, pair.f28132b);
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        AbstractC6405j.m14277e(mapUnmodifiableMap, "unmodifiableMap(...)");
        return mapUnmodifiableMap;
    }

    /* JADX INFO: renamed from: b */
    public final void m15493b() {
        if (((AtomicBoolean) this.f30430b.f21320b).get()) {
            throw new IllegalStateException("Do mutate preferences once returned to DataStore.");
        }
    }

    /* JADX INFO: renamed from: c */
    public final Object m15494c(C7154f key) {
        AbstractC6405j.m14278f(key, "key");
        Object obj = this.f30429a.get(key);
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        AbstractC6405j.m14277e(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    /* JADX INFO: renamed from: d */
    public final void m15495d(C7154f key) {
        AbstractC6405j.m14278f(key, "key");
        m15493b();
        this.f30429a.remove(key);
    }

    /* JADX INFO: renamed from: e */
    public final void m15496e(C7154f key, Object obj) {
        AbstractC6405j.m14278f(key, "key");
        m15497f(key, obj);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005d  */
    public final boolean equals(Object obj) {
        boolean zM14274b;
        if (obj instanceof C7149a) {
            LinkedHashMap linkedHashMap = ((C7149a) obj).f30429a;
            LinkedHashMap linkedHashMap2 = this.f30429a;
            if (linkedHashMap != linkedHashMap2) {
                if (linkedHashMap.size() == linkedHashMap2.size()) {
                    if (!linkedHashMap.isEmpty()) {
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            Object obj2 = linkedHashMap2.get(entry.getKey());
                            if (obj2 != null) {
                                Object value = entry.getValue();
                                if (!(value instanceof byte[])) {
                                    zM14274b = AbstractC6405j.m14274b(value, obj2);
                                } else if ((obj2 instanceof byte[]) && Arrays.equals((byte[]) value, (byte[]) obj2)) {
                                    zM14274b = true;
                                } else {
                                    zM14274b = false;
                                }
                            } else {
                                zM14274b = false;
                            }
                            if (!zM14274b) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m15497f(C7154f key, Object obj) {
        AbstractC6405j.m14278f(key, "key");
        m15493b();
        if (obj == null) {
            m15495d(key);
            return;
        }
        boolean z9 = obj instanceof Set;
        LinkedHashMap linkedHashMap = this.f30429a;
        if (z9) {
            Set setUnmodifiableSet = Collections.unmodifiableSet(AbstractC7332o.m15711A0((Set) obj));
            AbstractC6405j.m14277e(setUnmodifiableSet, "unmodifiableSet(...)");
            linkedHashMap.put(key, setUnmodifiableSet);
        } else {
            if (!(obj instanceof byte[])) {
                linkedHashMap.put(key, obj);
                return;
            }
            byte[] bArr = (byte[]) obj;
            byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            AbstractC6405j.m14277e(bArrCopyOf, "copyOf(...)");
            linkedHashMap.put(key, bArrCopyOf);
        }
    }

    public final int hashCode() {
        Iterator it = this.f30429a.entrySet().iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            iHashCode += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return iHashCode;
    }

    public final String toString() {
        return AbstractC7332o.m15727O(this.f30429a.entrySet(), ",\n", "{\n", "\n}", new C5685a(25), 24);
    }

    public /* synthetic */ C7149a(boolean z9) {
        this(new LinkedHashMap(), z9);
    }
}
