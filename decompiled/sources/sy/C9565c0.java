package sy;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import p330ny.InterfaceC7696a;
import p409qy.InterfaceC8733c;
import p409qy.InterfaceC8734d;
import p463ty.AbstractC9913l;
import p545x9.AbstractC11747h9;
import p545x9.AbstractC11756i6;
import py.C8352e;
import py.C8355h;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: sy.c0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9565c0 implements InterfaceC7696a {

    /* JADX INFO: renamed from: a */
    public static final C9565c0 f39267a = new C9565c0();

    /* JADX INFO: renamed from: b */
    public static final C8355h f39268b = AbstractC11756i6.m21069c("kotlinx.serialization.json.JsonPrimitive", C8352e.f35392j, new InterfaceC8354g[0]);

    @Override // p330ny.InterfaceC7696a
    public final Object deserialize(InterfaceC8733c interfaceC8733c) {
        AbstractC9575m abstractC9575mMo18714m = AbstractC11747h9.m21056b(interfaceC8733c).mo18714m();
        if (abstractC9575mMo18714m instanceof AbstractC9563b0) {
            return (AbstractC9563b0) abstractC9575mMo18714m;
        }
        StringBuilder sb2 = new StringBuilder("Unexpected JSON element, expected JsonPrimitive, had ");
        throw AbstractC9913l.m19161c(-1, abstractC9575mMo18714m.toString(), AbstractC2834b.m8498o(AbstractC6416u.f28156a, abstractC9575mMo18714m.getClass(), sb2));
    }

    @Override // p330ny.InterfaceC7696a
    public final InterfaceC8354g getDescriptor() {
        return f39268b;
    }

    @Override // p330ny.InterfaceC7696a
    public final void serialize(InterfaceC8734d interfaceC8734d, Object obj) {
        AbstractC9563b0 value = (AbstractC9563b0) obj;
        AbstractC6405j.m14278f(value, "value");
        AbstractC11747h9.m21055a(interfaceC8734d);
        if (value instanceof C9583u) {
            interfaceC8734d.mo17926f(C9584v.f39307a, C9583u.INSTANCE);
        } else {
            interfaceC8734d.mo17926f(C9581s.f39305a, (C9580r) value);
        }
    }
}
