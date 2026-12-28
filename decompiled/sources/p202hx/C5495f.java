package p202hx;

import kotlin.jvm.internal.AbstractC6405j;
import p432rv.InterfaceC9216o0;
import pw.C8315k;
import rw.AbstractC9239a;
import rw.InterfaceC9244f;

/* JADX INFO: renamed from: hx.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C5495f {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9244f f25271a;

    /* JADX INFO: renamed from: b */
    public final C8315k f25272b;

    /* JADX INFO: renamed from: c */
    public final AbstractC9239a f25273c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC9216o0 f25274d;

    public C5495f(InterfaceC9244f nameResolver, C8315k classProto, AbstractC9239a abstractC9239a, InterfaceC9216o0 sourceElement) {
        AbstractC6405j.m14278f(nameResolver, "nameResolver");
        AbstractC6405j.m14278f(classProto, "classProto");
        AbstractC6405j.m14278f(sourceElement, "sourceElement");
        this.f25271a = nameResolver;
        this.f25272b = classProto;
        this.f25273c = abstractC9239a;
        this.f25274d = sourceElement;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5495f)) {
            return false;
        }
        C5495f c5495f = (C5495f) obj;
        return AbstractC6405j.m14274b(this.f25271a, c5495f.f25271a) && AbstractC6405j.m14274b(this.f25272b, c5495f.f25272b) && AbstractC6405j.m14274b(this.f25273c, c5495f.f25273c) && AbstractC6405j.m14274b(this.f25274d, c5495f.f25274d);
    }

    public final int hashCode() {
        return this.f25274d.hashCode() + ((this.f25273c.hashCode() + ((this.f25272b.hashCode() + (this.f25271a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ClassData(nameResolver=" + this.f25271a + ", classProto=" + this.f25272b + ", metadataVersion=" + this.f25273c + ", sourceElement=" + this.f25274d + ')';
    }
}
