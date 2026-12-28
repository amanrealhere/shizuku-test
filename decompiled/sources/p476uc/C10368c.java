package p476uc;

import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.Map;
import t00.C9699a;

/* JADX INFO: renamed from: uc.c */
/* JADX INFO: loaded from: classes.dex */
public final class C10368c {

    /* JADX INFO: renamed from: a */
    public final String f41542a;

    /* JADX INFO: renamed from: b */
    public final Map f41543b;

    public C10368c(String str, Map map) {
        this.f41542a = str;
        this.f41543b = map;
    }

    /* JADX INFO: renamed from: a */
    public static C9699a m19626a(String str) {
        return new C9699a(str, 4);
    }

    /* JADX INFO: renamed from: c */
    public static C10368c m19627c(String str) {
        return new C10368c(str, Collections.EMPTY_MAP);
    }

    /* JADX INFO: renamed from: b */
    public final Annotation m19628b(Class cls) {
        return (Annotation) this.f41543b.get(cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10368c)) {
            return false;
        }
        C10368c c10368c = (C10368c) obj;
        return this.f41542a.equals(c10368c.f41542a) && this.f41543b.equals(c10368c.f41543b);
    }

    public final int hashCode() {
        return this.f41543b.hashCode() + (this.f41542a.hashCode() * 31);
    }

    public final String toString() {
        return "FieldDescriptor{name=" + this.f41542a + ", properties=" + this.f41543b.values() + ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT;
    }
}
