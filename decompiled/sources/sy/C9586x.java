package sy;

import bv.InterfaceC1205a;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p330ny.InterfaceC7702g;
import p426rm.C8956d;

/* JADX INFO: renamed from: sy.x */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7702g(with = C9588z.class)
public final class C9586x extends AbstractC9575m implements Map<String, AbstractC9575m>, InterfaceC1205a {
    public static final C9585w Companion = new C9585w();

    /* JADX INFO: renamed from: a */
    public final Map f39309a;

    public C9586x(Map content) {
        AbstractC6405j.m14278f(content, "content");
        this.f39309a = content;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ AbstractC9575m compute(String str, BiFunction<? super String, ? super AbstractC9575m, ? extends AbstractC9575m> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ AbstractC9575m computeIfAbsent(String str, Function<? super String, ? extends AbstractC9575m> function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ AbstractC9575m computeIfPresent(String str, BiFunction<? super String, ? super AbstractC9575m, ? extends AbstractC9575m> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return this.f39309a.containsKey((String) obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        if (!(obj instanceof AbstractC9575m)) {
            return false;
        }
        return this.f39309a.containsValue((AbstractC9575m) obj);
    }

    @Override // java.util.Map
    public final Set<Map.Entry<String, AbstractC9575m>> entrySet() {
        return this.f39309a.entrySet();
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return AbstractC6405j.m14274b(this.f39309a, obj);
    }

    @Override // java.util.Map
    public final AbstractC9575m get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return (AbstractC9575m) this.f39309a.get((String) obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.f39309a.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f39309a.isEmpty();
    }

    @Override // java.util.Map
    public final Set<String> keySet() {
        return this.f39309a.keySet();
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ AbstractC9575m merge(String str, AbstractC9575m abstractC9575m, BiFunction<? super AbstractC9575m, ? super AbstractC9575m, ? extends AbstractC9575m> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ AbstractC9575m put(String str, AbstractC9575m abstractC9575m) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends String, ? extends AbstractC9575m> map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ AbstractC9575m putIfAbsent(String str, AbstractC9575m abstractC9575m) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final AbstractC9575m remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ AbstractC9575m replace(String str, AbstractC9575m abstractC9575m) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void replaceAll(BiFunction<? super String, ? super AbstractC9575m, ? extends AbstractC9575m> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final int size() {
        return this.f39309a.size();
    }

    public final String toString() {
        return AbstractC7332o.m15727O(this.f39309a.entrySet(), ",", "{", ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT, new C8956d(11), 24);
    }

    @Override // java.util.Map
    public final Collection<AbstractC9575m> values() {
        return this.f39309a.values();
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ boolean replace(String str, AbstractC9575m abstractC9575m, AbstractC9575m abstractC9575m2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
