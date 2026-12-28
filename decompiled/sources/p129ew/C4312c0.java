package p129ew;

import kotlin.jvm.internal.AbstractC6405j;
import p257k3.AbstractC6317a;
import p489uw.C10473f;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: ew.c0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4312c0 {

    /* JADX INFO: renamed from: a */
    public final String f21579a;

    /* JADX INFO: renamed from: b */
    public final C10473f f21580b;

    /* JADX INFO: renamed from: c */
    public final String f21581c;

    /* JADX INFO: renamed from: d */
    public final String f21582d;

    /* JADX INFO: renamed from: e */
    public final String f21583e;

    public C4312c0(String classInternalName, C10473f c10473f, String str, String str2) {
        AbstractC6405j.m14278f(classInternalName, "classInternalName");
        this.f21579a = classInternalName;
        this.f21580b = c10473f;
        this.f21581c = str;
        this.f21582d = str2;
        String jvmDescriptor = c10473f + '(' + str + ')' + str2;
        AbstractC6405j.m14278f(jvmDescriptor, "jvmDescriptor");
        this.f21583e = classInternalName + '.' + jvmDescriptor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4312c0)) {
            return false;
        }
        C4312c0 c4312c0 = (C4312c0) obj;
        return AbstractC6405j.m14274b(this.f21579a, c4312c0.f21579a) && AbstractC6405j.m14274b(this.f21580b, c4312c0.f21580b) && AbstractC6405j.m14274b(this.f21581c, c4312c0.f21581c) && AbstractC6405j.m14274b(this.f21582d, c4312c0.f21582d);
    }

    public final int hashCode() {
        return this.f21582d.hashCode() + AbstractC6317a.m14159c((this.f21580b.hashCode() + (this.f21579a.hashCode() * 31)) * 31, 31, this.f21581c);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("NameAndSignature(classInternalName=");
        sb2.append(this.f21579a);
        sb2.append(", name=");
        sb2.append(this.f21580b);
        sb2.append(", parameters=");
        sb2.append(this.f21581c);
        sb2.append(", returnType=");
        return AbstractC8471a.m17550k(sb2, this.f21582d, ')');
    }
}
