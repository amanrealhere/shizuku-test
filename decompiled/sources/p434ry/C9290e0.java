package p434ry;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7313b0;
import p257k3.AbstractC6317a;
import p330ny.InterfaceC7696a;
import p409qy.InterfaceC8731a;
import p409qy.InterfaceC8732b;
import p409qy.InterfaceC8734d;
import py.AbstractC8353f;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: ry.e0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9290e0 extends AbstractC9273a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC7696a f38271a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC7696a f38272b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f38273c;

    /* JADX INFO: renamed from: d */
    public final C9286d0 f38274d;

    public C9290e0(InterfaceC7696a interfaceC7696a, InterfaceC7696a interfaceC7696a2, byte b9) {
        this.f38271a = interfaceC7696a;
        this.f38272b = interfaceC7696a2;
    }

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: a */
    public final Object mo18498a() {
        switch (this.f38273c) {
            case 0:
                return new HashMap();
            default:
                return new LinkedHashMap();
        }
    }

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: b */
    public final int mo18499b(Object obj) {
        int size;
        switch (this.f38273c) {
            case 0:
                HashMap map = (HashMap) obj;
                AbstractC6405j.m14278f(map, "<this>");
                size = map.size();
                break;
            default:
                LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
                AbstractC6405j.m14278f(linkedHashMap, "<this>");
                size = linkedHashMap.size();
                break;
        }
        return size * 2;
    }

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: c */
    public final Iterator mo18500c(Object obj) {
        switch (this.f38273c) {
            case 0:
                Map map = (Map) obj;
                AbstractC6405j.m14278f(map, "<this>");
                return map.entrySet().iterator();
            default:
                Map map2 = (Map) obj;
                AbstractC6405j.m14278f(map2, "<this>");
                return map2.entrySet().iterator();
        }
    }

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: d */
    public final int mo18501d(Object obj) {
        switch (this.f38273c) {
            case 0:
                Map map = (Map) obj;
                AbstractC6405j.m14278f(map, "<this>");
                return map.size();
            default:
                Map map2 = (Map) obj;
                AbstractC6405j.m14278f(map2, "<this>");
                return map2.size();
        }
    }

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: f */
    public final void mo18503f(InterfaceC8731a interfaceC8731a, int i11, Object obj) {
        Map builder = (Map) obj;
        AbstractC6405j.m14278f(builder, "builder");
        Object objMo17887l = interfaceC8731a.mo17887l(getDescriptor(), i11, this.f38271a, null);
        int iMo17878B = interfaceC8731a.mo17878B(getDescriptor());
        if (iMo17878B != i11 + 1) {
            throw new IllegalArgumentException(AbstractC6317a.m14163g(i11, iMo17878B, "Value must follow key in a map, index for key: ", ", returned index for value: ").toString());
        }
        boolean zContainsKey = builder.containsKey(objMo17887l);
        InterfaceC7696a interfaceC7696a = this.f38272b;
        builder.put(objMo17887l, (!zContainsKey || (interfaceC7696a.getDescriptor().mo17472f() instanceof AbstractC8353f)) ? interfaceC8731a.mo17887l(getDescriptor(), iMo17878B, interfaceC7696a, null) : interfaceC8731a.mo17887l(getDescriptor(), iMo17878B, interfaceC7696a, AbstractC7313b0.m15637d(objMo17887l, builder)));
    }

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: g */
    public final Object mo18504g(Object obj) {
        switch (this.f38273c) {
            case 0:
                AbstractC6405j.m14278f(null, "<this>");
                return new HashMap((Map) null);
            default:
                AbstractC6405j.m14278f(null, "<this>");
                return new LinkedHashMap((Map) null);
        }
    }

    @Override // p330ny.InterfaceC7696a
    public final InterfaceC8354g getDescriptor() {
        switch (this.f38273c) {
            case 0:
                break;
        }
        return this.f38274d;
    }

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: h */
    public final Object mo18505h(Object obj) {
        switch (this.f38273c) {
            case 0:
                HashMap map = (HashMap) obj;
                AbstractC6405j.m14278f(map, "<this>");
                return map;
            default:
                LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
                AbstractC6405j.m14278f(linkedHashMap, "<this>");
                return linkedHashMap;
        }
    }

    @Override // p330ny.InterfaceC7696a
    public final void serialize(InterfaceC8734d interfaceC8734d, Object obj) {
        int iMo18501d = mo18501d(obj);
        InterfaceC8354g descriptor = getDescriptor();
        InterfaceC8732b interfaceC8732bMo17930j = interfaceC8734d.mo17930j(descriptor, iMo18501d);
        Iterator itMo18500c = mo18500c(obj);
        int i11 = 0;
        while (itMo18500c.hasNext()) {
            Map.Entry entry = (Map.Entry) itMo18500c.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i12 = i11 + 1;
            interfaceC8732bMo17930j.mo17899r(getDescriptor(), i11, this.f38271a, key);
            i11 += 2;
            interfaceC8732bMo17930j.mo17899r(getDescriptor(), i12, this.f38272b, value);
        }
        interfaceC8732bMo17930j.mo17895c(descriptor);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C9290e0(InterfaceC7696a kSerializer, InterfaceC7696a vSerializer, int i11) {
        this(kSerializer, vSerializer, (byte) 0);
        this.f38273c = i11;
        switch (i11) {
            case 1:
                AbstractC6405j.m14278f(kSerializer, "kSerializer");
                AbstractC6405j.m14278f(vSerializer, "vSerializer");
                this(kSerializer, vSerializer, (byte) 0);
                InterfaceC8354g keyDesc = kSerializer.getDescriptor();
                InterfaceC8354g valueDesc = vSerializer.getDescriptor();
                AbstractC6405j.m14278f(keyDesc, "keyDesc");
                AbstractC6405j.m14278f(valueDesc, "valueDesc");
                this.f38274d = new C9286d0("kotlin.collections.LinkedHashMap", keyDesc, valueDesc);
                break;
            default:
                AbstractC6405j.m14278f(kSerializer, "kSerializer");
                AbstractC6405j.m14278f(vSerializer, "vSerializer");
                InterfaceC8354g keyDesc2 = kSerializer.getDescriptor();
                InterfaceC8354g valueDesc2 = vSerializer.getDescriptor();
                AbstractC6405j.m14278f(keyDesc2, "keyDesc");
                AbstractC6405j.m14278f(valueDesc2, "valueDesc");
                this.f38274d = new C9286d0("kotlin.collections.HashMap", keyDesc2, valueDesc2);
                break;
        }
    }
}
