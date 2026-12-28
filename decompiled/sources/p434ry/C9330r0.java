package p434ry;

import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p330ny.C7703h;
import p330ny.InterfaceC7696a;
import p409qy.InterfaceC8731a;
import p409qy.InterfaceC8732b;
import p409qy.InterfaceC8733c;
import p409qy.InterfaceC8734d;
import p545x9.AbstractC11756i6;
import py.C8348a;
import py.C8355h;
import py.C8358k;
import py.InterfaceC8354g;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: ry.r0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9330r0 implements InterfaceC7696a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC7696a f38333a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC7696a f38334b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f38335c;

    /* JADX INFO: renamed from: d */
    public final C8355h f38336d;

    public C9330r0(InterfaceC7696a interfaceC7696a, InterfaceC7696a interfaceC7696a2, byte b9) {
        this.f38333a = interfaceC7696a;
        this.f38334b = interfaceC7696a2;
    }

    @Override // p330ny.InterfaceC7696a
    public final Object deserialize(InterfaceC8733c interfaceC8733c) {
        Object c9327q0;
        Object obj = AbstractC9354z0.f38378c;
        InterfaceC8354g descriptor = getDescriptor();
        InterfaceC8731a interfaceC8731aMo17909b = interfaceC8733c.mo17909b(descriptor);
        Object objMo17887l = obj;
        Object objMo17887l2 = objMo17887l;
        while (true) {
            int iMo17878B = interfaceC8731aMo17909b.mo17878B(getDescriptor());
            if (iMo17878B == -1) {
                if (objMo17887l == obj) {
                    throw new C7703h("Element 'key' is missing");
                }
                if (objMo17887l2 == obj) {
                    throw new C7703h("Element 'value' is missing");
                }
                switch (this.f38335c) {
                    case 0:
                        c9327q0 = new C9327q0(objMo17887l, objMo17887l2);
                        break;
                    default:
                        c9327q0 = new Pair(objMo17887l, objMo17887l2);
                        break;
                }
                interfaceC8731aMo17909b.mo17881c(descriptor);
                return c9327q0;
            }
            if (iMo17878B == 0) {
                objMo17887l = interfaceC8731aMo17909b.mo17887l(getDescriptor(), 0, this.f38333a, null);
            } else {
                if (iMo17878B != 1) {
                    throw new C7703h(AbstractC8471a.m17545f(iMo17878B, "Invalid index: "));
                }
                objMo17887l2 = interfaceC8731aMo17909b.mo17887l(getDescriptor(), 1, this.f38334b, null);
            }
        }
    }

    @Override // p330ny.InterfaceC7696a
    public final InterfaceC8354g getDescriptor() {
        switch (this.f38335c) {
            case 0:
                break;
        }
        return this.f38336d;
    }

    @Override // p330ny.InterfaceC7696a
    public final void serialize(InterfaceC8734d interfaceC8734d, Object obj) {
        Object key;
        Object value;
        InterfaceC8732b interfaceC8732bMo17924b = interfaceC8734d.mo17924b(getDescriptor());
        InterfaceC8354g descriptor = getDescriptor();
        InterfaceC7696a interfaceC7696a = this.f38333a;
        switch (this.f38335c) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                AbstractC6405j.m14278f(entry, "<this>");
                key = entry.getKey();
                break;
            default:
                Pair pair = (Pair) obj;
                AbstractC6405j.m14278f(pair, "<this>");
                key = pair.f28131a;
                break;
        }
        interfaceC8732bMo17924b.mo17899r(descriptor, 0, interfaceC7696a, key);
        InterfaceC8354g descriptor2 = getDescriptor();
        InterfaceC7696a interfaceC7696a2 = this.f38334b;
        switch (this.f38335c) {
            case 0:
                Map.Entry entry2 = (Map.Entry) obj;
                AbstractC6405j.m14278f(entry2, "<this>");
                value = entry2.getValue();
                break;
            default:
                Pair pair2 = (Pair) obj;
                AbstractC6405j.m14278f(pair2, "<this>");
                value = pair2.f28132b;
                break;
        }
        interfaceC8732bMo17924b.mo17899r(descriptor2, 1, interfaceC7696a2, value);
        interfaceC8732bMo17924b.mo17895c(getDescriptor());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C9330r0(final InterfaceC7696a interfaceC7696a, final InterfaceC7696a interfaceC7696a2, int i11) {
        this(interfaceC7696a, interfaceC7696a2, (byte) 0);
        this.f38335c = i11;
        switch (i11) {
            case 1:
                this(interfaceC7696a, interfaceC7696a2, (byte) 0);
                final int i12 = 1;
                this.f38336d = AbstractC11756i6.m21067a("kotlin.Pair", new InterfaceC8354g[0], new Function1() { // from class: ry.p0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        C8348a buildSerialDescriptor = (C8348a) obj;
                        switch (i12) {
                            case 0:
                                AbstractC6405j.m14278f(buildSerialDescriptor, "$this$buildSerialDescriptor");
                                C8348a.m17471a(buildSerialDescriptor, "key", interfaceC7696a.getDescriptor());
                                C8348a.m17471a(buildSerialDescriptor, "value", interfaceC7696a2.getDescriptor());
                                break;
                            default:
                                AbstractC6405j.m14278f(buildSerialDescriptor, "$this$buildClassSerialDescriptor");
                                C8348a.m17471a(buildSerialDescriptor, "first", interfaceC7696a.getDescriptor());
                                C8348a.m17471a(buildSerialDescriptor, "second", interfaceC7696a2.getDescriptor());
                                break;
                        }
                        return Unit.f28134a;
                    }
                });
                break;
            default:
                final int i13 = 0;
                this.f38336d = AbstractC11756i6.m21068b("kotlin.collections.Map.Entry", C8358k.f35409d, new InterfaceC8354g[0], new Function1() { // from class: ry.p0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        C8348a buildSerialDescriptor = (C8348a) obj;
                        switch (i13) {
                            case 0:
                                AbstractC6405j.m14278f(buildSerialDescriptor, "$this$buildSerialDescriptor");
                                C8348a.m17471a(buildSerialDescriptor, "key", interfaceC7696a.getDescriptor());
                                C8348a.m17471a(buildSerialDescriptor, "value", interfaceC7696a2.getDescriptor());
                                break;
                            default:
                                AbstractC6405j.m14278f(buildSerialDescriptor, "$this$buildClassSerialDescriptor");
                                C8348a.m17471a(buildSerialDescriptor, "first", interfaceC7696a.getDescriptor());
                                C8348a.m17471a(buildSerialDescriptor, "second", interfaceC7696a2.getDescriptor());
                                break;
                        }
                        return Unit.f28134a;
                    }
                });
                break;
        }
    }
}
