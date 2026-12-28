package ps;

import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p004a3.AbstractC0073a;
import p359ow.C8055d;
import p545x9.AbstractC11900u6;

/* JADX INFO: renamed from: ps.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C8262h {

    /* JADX INFO: renamed from: e */
    public static final C8262h f34812e;

    /* JADX INFO: renamed from: f */
    public static final C8055d f34813f;

    /* JADX INFO: renamed from: a */
    public final boolean f34814a;

    /* JADX INFO: renamed from: b */
    public final boolean f34815b;

    /* JADX INFO: renamed from: c */
    public final boolean f34816c;

    /* JADX INFO: renamed from: d */
    public final List f34817d;

    static {
        C8262h c8262h = new C8262h(14);
        C8262h c8262h2 = new C8262h(13);
        f34812e = c8262h2;
        f34813f = AbstractC11900u6.m21291a(AbstractC7333p.m15780j(new Pair(ExtensionConst.VALUE_SCS_OP_CLOSE, c8262h), new Pair("keep-alive", c8262h2), new Pair("upgrade", new C8262h(11))), C8260f.f34806b, C8261g.f34807c);
    }

    public C8262h(boolean z9, boolean z11, boolean z12, List list) {
        this.f34814a = z9;
        this.f34815b = z11;
        this.f34816c = z12;
        this.f34817d = list;
    }

    /* JADX INFO: renamed from: a */
    public final String m17355a() throws IOException {
        StringBuilder sb2 = new StringBuilder();
        List list = this.f34817d;
        ArrayList arrayList = new ArrayList(list.size() + 3);
        if (this.f34814a) {
            arrayList.add(ExtensionConst.VALUE_SCS_OP_CLOSE);
        }
        if (this.f34815b) {
            arrayList.add("keep-alive");
        }
        if (this.f34816c) {
            arrayList.add("Upgrade");
        }
        if (!list.isEmpty()) {
            arrayList.addAll(list);
        }
        AbstractC7332o.m15726N(arrayList, sb2, null, null, null, null, 126);
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C8262h.class != obj.getClass()) {
            return false;
        }
        C8262h c8262h = (C8262h) obj;
        return this.f34814a == c8262h.f34814a && this.f34815b == c8262h.f34815b && this.f34816c == c8262h.f34816c && AbstractC6405j.m14274b(this.f34817d, c8262h.f34817d);
    }

    public final int hashCode() {
        return this.f34817d.hashCode() + AbstractC0073a.m151c(AbstractC0073a.m151c(Boolean.hashCode(this.f34814a) * 31, 31, this.f34815b), 31, this.f34816c);
    }

    public final String toString() {
        if (!this.f34817d.isEmpty()) {
            return m17355a();
        }
        boolean z9 = this.f34816c;
        boolean z11 = this.f34815b;
        boolean z12 = this.f34814a;
        if (z12 && !z11 && !z9) {
            return ExtensionConst.VALUE_SCS_OP_CLOSE;
        }
        if (z12 || !z11 || z9) {
            return (!z12 && z11 && z9) ? "keep-alive, Upgrade" : m17355a();
        }
        return "keep-alive";
    }

    public /* synthetic */ C8262h(int i11) {
        this((i11 & 1) == 0, (i11 & 2) == 0, (i11 & 4) == 0, C7339v.f30921a);
    }
}
