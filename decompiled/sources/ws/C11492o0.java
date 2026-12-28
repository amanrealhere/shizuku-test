package ws;

import kotlin.jvm.internal.AbstractC6405j;
import lt.C6846d;

/* JADX INFO: renamed from: ws.o0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C11492o0 {

    /* JADX INFO: renamed from: a */
    public final EnumC11496q0 f44492a;

    /* JADX INFO: renamed from: b */
    public final EnumC11514z0 f44493b;

    /* JADX INFO: renamed from: c */
    public final C6846d f44494c;

    public C11492o0(EnumC11496q0 type, EnumC11514z0 version, C6846d packet) {
        AbstractC6405j.m14278f(type, "type");
        AbstractC6405j.m14278f(version, "version");
        AbstractC6405j.m14278f(packet, "packet");
        this.f44492a = type;
        this.f44493b = version;
        this.f44494c = packet;
    }

    public C11492o0(EnumC11496q0 enumC11496q0, C6846d c6846d) {
        this(enumC11496q0, EnumC11514z0.TLS12, c6846d);
    }
}
