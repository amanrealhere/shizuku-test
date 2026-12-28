package p330ny;

import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KClass;
import lu.EnumC6861j;
import p233j4.C6078q0;
import p434ry.AbstractC9277b;
import p522w9.AbstractC11248pe;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: ny.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C7699d extends AbstractC9277b {

    /* JADX INFO: renamed from: a */
    public final KClass f32177a;

    /* JADX INFO: renamed from: b */
    public final Object f32178b;

    public C7699d(KClass baseClass) {
        AbstractC6405j.m14278f(baseClass, "baseClass");
        this.f32177a = baseClass;
        this.f32178b = AbstractC11248pe.m20528a(EnumC6861j.PUBLICATION, new C6078q0(7, this));
    }

    @Override // p434ry.AbstractC9277b
    /* JADX INFO: renamed from: c */
    public final KClass mo16255c() {
        return this.f32177a;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p330ny.InterfaceC7696a
    public final InterfaceC8354g getDescriptor() {
        return (InterfaceC8354g) this.f32178b.getValue();
    }

    public final String toString() {
        return "kotlinx.serialization.PolymorphicSerializer(baseClass: " + this.f32177a + ')';
    }
}
