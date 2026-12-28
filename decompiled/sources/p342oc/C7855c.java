package p342oc;

import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import java.util.Arrays;
import p392qc.C8562c;

/* JADX INFO: renamed from: oc.c */
/* JADX INFO: loaded from: classes.dex */
public final class C7855c extends AbstractC7853a {

    /* JADX INFO: renamed from: a */
    public final C7854b f32724a;

    public C7855c(C7854b c7854b) {
        if (c7854b.f36196a) {
            throw new C8562c(null, "mutable instance");
        }
        this.f32724a = c7854b;
    }

    @Override // p392qc.InterfaceC8568i
    /* JADX INFO: renamed from: a */
    public final String mo13896a() {
        return this.f32724a.m17674f("{", ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT, true);
    }

    @Override // p342oc.AbstractC7853a
    /* JADX INFO: renamed from: d */
    public final int mo16605d(AbstractC7853a abstractC7853a) {
        return this.f32724a.compareTo(((C7855c) abstractC7853a).f32724a);
    }

    @Override // p342oc.AbstractC7853a
    /* JADX INFO: renamed from: e */
    public final String mo16606e() {
        return "array";
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7855c)) {
            return false;
        }
        return this.f32724a.equals(((C7855c) obj).f32724a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f32724a.f36185b);
    }

    public final String toString() {
        return this.f32724a.m17674f("array{", ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT, false);
    }
}
