package p431rt;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.TreeMap;

/* JADX INFO: renamed from: rt.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C9167k {

    /* JADX INFO: renamed from: b */
    public static final List f38026b;

    /* JADX INFO: renamed from: c */
    public static final C9167k f38027c;

    /* JADX INFO: renamed from: d */
    public static final C9167k f38028d;

    /* JADX INFO: renamed from: e */
    public static final C9167k f38029e;

    /* JADX INFO: renamed from: f */
    public static final C9167k f38030f;

    /* JADX INFO: renamed from: g */
    public static final C9167k f38031g;

    /* JADX INFO: renamed from: h */
    public static final C9167k f38032h;

    /* JADX INFO: renamed from: i */
    public static final C9167k f38033i;

    /* JADX INFO: renamed from: j */
    public static final C9167k f38034j;

    /* JADX INFO: renamed from: a */
    public final EnumC9166j f38035a;

    static {
        TreeMap treeMap = new TreeMap();
        for (EnumC9166j enumC9166j : EnumC9166j.values()) {
            C9167k c9167k = (C9167k) treeMap.put(Integer.valueOf(enumC9166j.m18454b()), new C9167k(enumC9166j));
            if (c9167k != null) {
                throw new IllegalStateException("Code value duplication between " + c9167k.f38035a.name() + " & " + enumC9166j.name());
            }
        }
        f38026b = Collections.unmodifiableList(new ArrayList(treeMap.values()));
        f38027c = EnumC9166j.OK.m18453a();
        EnumC9166j.CANCELLED.m18453a();
        f38028d = EnumC9166j.UNKNOWN.m18453a();
        f38029e = EnumC9166j.INVALID_ARGUMENT.m18453a();
        EnumC9166j.DEADLINE_EXCEEDED.m18453a();
        f38030f = EnumC9166j.NOT_FOUND.m18453a();
        EnumC9166j.ALREADY_EXISTS.m18453a();
        f38031g = EnumC9166j.PERMISSION_DENIED.m18453a();
        f38032h = EnumC9166j.UNAUTHENTICATED.m18453a();
        EnumC9166j.RESOURCE_EXHAUSTED.m18453a();
        f38033i = EnumC9166j.FAILED_PRECONDITION.m18453a();
        EnumC9166j.ABORTED.m18453a();
        EnumC9166j.OUT_OF_RANGE.m18453a();
        EnumC9166j.UNIMPLEMENTED.m18453a();
        EnumC9166j.INTERNAL.m18453a();
        f38034j = EnumC9166j.UNAVAILABLE.m18453a();
        EnumC9166j.DATA_LOSS.m18453a();
    }

    public C9167k(EnumC9166j enumC9166j) {
        this.f38035a = enumC9166j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof C9167k) && this.f38035a == ((C9167k) obj).f38035a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f38035a, null});
    }

    public final String toString() {
        return "Status{canonicalCode=" + this.f38035a + ", description=null}";
    }
}
