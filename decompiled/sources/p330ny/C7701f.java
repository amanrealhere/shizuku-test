package p330ny;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.reflect.KClass;
import lu.EnumC6861j;
import mu.AbstractC7313b0;
import mu.AbstractC7315c0;
import mu.AbstractC7329l;
import mu.C7339v;
import p015ak.C0270e;
import p409qy.InterfaceC8731a;
import p409qy.InterfaceC8734d;
import p434ry.AbstractC9277b;
import p522w9.AbstractC11248pe;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: ny.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C7701f extends AbstractC9277b {

    /* JADX INFO: renamed from: a */
    public final KClass f32181a;

    /* JADX INFO: renamed from: b */
    public List f32182b;

    /* JADX INFO: renamed from: c */
    public final Object f32183c;

    /* JADX INFO: renamed from: d */
    public final Map f32184d;

    /* JADX INFO: renamed from: e */
    public final LinkedHashMap f32185e;

    public C7701f(String str, KClass baseClass, KClass[] kClassArr, InterfaceC7696a[] interfaceC7696aArr) {
        AbstractC6405j.m14278f(baseClass, "baseClass");
        this.f32181a = baseClass;
        this.f32182b = C7339v.f30921a;
        this.f32183c = AbstractC11248pe.m20528a(EnumC6861j.PUBLICATION, new C0270e(17, str, this));
        if (kClassArr.length != interfaceC7696aArr.length) {
            throw new IllegalArgumentException("All subclasses of sealed class " + baseClass.mo14268k() + " should be marked @Serializable");
        }
        Map mapM15645l = AbstractC7313b0.m15645l(AbstractC7329l.m15684R(kClassArr, interfaceC7696aArr));
        this.f32184d = mapM15645l;
        Set<Map.Entry> setEntrySet = mapM15645l.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : setEntrySet) {
            String strMo17473g = ((InterfaceC7696a) entry.getValue()).getDescriptor().mo17473g();
            Object obj = linkedHashMap.get(strMo17473g);
            if (obj == null) {
                linkedHashMap.containsKey(strMo17473g);
            }
            Map.Entry entry2 = (Map.Entry) obj;
            if (entry2 != null) {
                throw new IllegalStateException(("Multiple sealed subclasses of '" + this.f32181a + "' have the same serial name '" + strMo17473g + "': '" + entry2.getKey() + "', '" + entry.getKey() + '\'').toString());
            }
            linkedHashMap.put(strMo17473g, entry);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(AbstractC7315c0.m15647a(linkedHashMap.size()));
        for (Map.Entry entry3 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry3.getKey(), (InterfaceC7696a) ((Map.Entry) entry3.getValue()).getValue());
        }
        this.f32185e = linkedHashMap2;
    }

    @Override // p434ry.AbstractC9277b
    /* JADX INFO: renamed from: a */
    public final InterfaceC7696a mo16256a(InterfaceC8731a interfaceC8731a, String str) {
        InterfaceC7696a interfaceC7696a = (InterfaceC7696a) this.f32185e.get(str);
        if (interfaceC7696a != null) {
            return interfaceC7696a;
        }
        super.mo16256a(interfaceC8731a, str);
        return null;
    }

    @Override // p434ry.AbstractC9277b
    /* JADX INFO: renamed from: b */
    public final InterfaceC7696a mo16257b(InterfaceC8734d interfaceC8734d, Object value) {
        InterfaceC7696a interfaceC7696a;
        AbstractC6405j.m14278f(value, "value");
        InterfaceC7696a interfaceC7696a2 = (InterfaceC7696a) this.f32184d.get(AbstractC6416u.f28156a.mo14287b(value.getClass()));
        if (interfaceC7696a2 != null) {
            interfaceC7696a = interfaceC7696a2;
        } else {
            super.mo16257b(interfaceC8734d, value);
            interfaceC7696a = null;
        }
        if (interfaceC7696a != null) {
            return interfaceC7696a;
        }
        return null;
    }

    @Override // p434ry.AbstractC9277b
    /* JADX INFO: renamed from: c */
    public final KClass mo16255c() {
        return this.f32181a;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p330ny.InterfaceC7696a
    public final InterfaceC8354g getDescriptor() {
        return (InterfaceC8354g) this.f32183c.getValue();
    }
}
