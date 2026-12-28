package sc;

import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import g10.C5031p;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p20.C8114d;
import p545x9.AbstractC11938x8;

/* JADX INFO: renamed from: sc.a */
/* JADX INFO: loaded from: classes.dex */
public final class C9434a {

    /* JADX INFO: renamed from: a */
    public final Set f38833a;

    /* JADX INFO: renamed from: b */
    public final Set f38834b;

    /* JADX INFO: renamed from: c */
    public final int f38835c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC9435b f38836d;

    /* JADX INFO: renamed from: e */
    public final Set f38837e;

    public C9434a(HashSet hashSet, HashSet hashSet2, int i11, InterfaceC9435b interfaceC9435b, HashSet hashSet3) {
        this.f38833a = Collections.unmodifiableSet(hashSet);
        this.f38834b = Collections.unmodifiableSet(hashSet2);
        this.f38835c = i11;
        this.f38836d = interfaceC9435b;
        this.f38837e = Collections.unmodifiableSet(hashSet3);
    }

    /* JADX INFO: renamed from: a */
    public static C5031p m18594a(Class cls) {
        return new C5031p(cls, new Class[0]);
    }

    /* JADX INFO: renamed from: b */
    public static C9434a m18595b(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(cls);
        for (Class cls2 : clsArr) {
            AbstractC11938x8.m21325a(cls2, "Null interface");
        }
        Collections.addAll(hashSet, clsArr);
        return new C9434a(new HashSet(hashSet), new HashSet(hashSet2), 0, new C8114d(9, obj), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.f38833a.toArray()) + ">{0, type=" + this.f38835c + ", deps=" + Arrays.toString(this.f38834b.toArray()) + ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT;
    }
}
