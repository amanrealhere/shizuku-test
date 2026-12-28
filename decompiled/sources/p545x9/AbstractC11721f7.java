package p545x9;

import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import p330ny.C7703h;
import p330ny.InterfaceC7696a;
import p409qy.InterfaceC8731a;
import p409qy.InterfaceC8733c;
import p434ry.C9291e1;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: x9.f7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11721f7 implements InterfaceC8733c, InterfaceC8731a {
    @Override // p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: A */
    public float mo17907A() {
        m20996E();
        throw null;
    }

    @Override // p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: C */
    public double mo17908C() {
        m20996E();
        throw null;
    }

    @Override // p409qy.InterfaceC8731a
    /* JADX INFO: renamed from: D */
    public double mo17879D(C9291e1 descriptor, int i11) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        return mo17908C();
    }

    /* JADX INFO: renamed from: E */
    public void m20996E() {
        throw new C7703h(AbstractC6416u.f28156a.mo14287b(getClass()) + " can't retrieve untyped values");
    }

    @Override // p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: b */
    public InterfaceC8731a mo17909b(InterfaceC8354g descriptor) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        return this;
    }

    /* JADX INFO: renamed from: c */
    public void mo17881c(InterfaceC8354g descriptor) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
    }

    @Override // p409qy.InterfaceC8731a
    /* JADX INFO: renamed from: d */
    public boolean mo17882d(InterfaceC8354g descriptor, int i11) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        return mo17910f();
    }

    @Override // p409qy.InterfaceC8731a
    /* JADX INFO: renamed from: e */
    public String mo17883e(InterfaceC8354g descriptor, int i11) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        return mo17914o();
    }

    @Override // p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: f */
    public boolean mo17910f() {
        m20996E();
        throw null;
    }

    @Override // p409qy.InterfaceC8731a
    /* JADX INFO: renamed from: g */
    public float mo17884g(C9291e1 descriptor, int i11) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        return mo17907A();
    }

    @Override // p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: h */
    public char mo17911h() {
        m20996E();
        throw null;
    }

    @Override // p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: i */
    public int mo17912i(InterfaceC8354g enumDescriptor) {
        AbstractC6405j.m14278f(enumDescriptor, "enumDescriptor");
        m20996E();
        throw null;
    }

    @Override // p409qy.InterfaceC8731a
    /* JADX INFO: renamed from: j */
    public byte mo17885j(C9291e1 descriptor, int i11) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        return mo17919w();
    }

    @Override // p409qy.InterfaceC8731a
    /* JADX INFO: renamed from: k */
    public InterfaceC8733c mo17886k(C9291e1 descriptor, int i11) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        return mo17918v(descriptor.mo17479m(i11));
    }

    /* JADX INFO: renamed from: l */
    public Object mo17887l(InterfaceC8354g descriptor, int i11, InterfaceC7696a deserializer, Object obj) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        AbstractC6405j.m14278f(deserializer, "deserializer");
        return mo17917r(deserializer);
    }

    @Override // p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: n */
    public abstract int mo17913n();

    @Override // p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: o */
    public String mo17914o() {
        m20996E();
        throw null;
    }

    @Override // p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: p */
    public abstract long mo17915p();

    @Override // p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: q */
    public boolean mo17916q() {
        return true;
    }

    @Override // p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: r */
    public Object mo17917r(InterfaceC7696a deserializer) {
        AbstractC6405j.m14278f(deserializer, "deserializer");
        return deserializer.deserialize(this);
    }

    @Override // p409qy.InterfaceC8731a
    /* JADX INFO: renamed from: s */
    public long mo17888s(InterfaceC8354g descriptor, int i11) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        return mo17915p();
    }

    @Override // p409qy.InterfaceC8731a
    /* JADX INFO: renamed from: t */
    public int mo17889t(InterfaceC8354g descriptor, int i11) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        return mo17913n();
    }

    @Override // p409qy.InterfaceC8731a
    /* JADX INFO: renamed from: u */
    public Object mo17890u(InterfaceC8354g descriptor, int i11, InterfaceC7696a deserializer, Object obj) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        AbstractC6405j.m14278f(deserializer, "deserializer");
        if (deserializer.getDescriptor().mo17474h() || mo17916q()) {
            return mo17917r(deserializer);
        }
        return null;
    }

    @Override // p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: v */
    public InterfaceC8733c mo17918v(InterfaceC8354g descriptor) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        return this;
    }

    @Override // p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: w */
    public abstract byte mo17919w();

    @Override // p409qy.InterfaceC8731a
    /* JADX INFO: renamed from: x */
    public short mo17891x(C9291e1 descriptor, int i11) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        return mo17920z();
    }

    @Override // p409qy.InterfaceC8731a
    /* JADX INFO: renamed from: y */
    public char mo17892y(C9291e1 descriptor, int i11) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        return mo17911h();
    }

    @Override // p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: z */
    public abstract short mo17920z();
}
