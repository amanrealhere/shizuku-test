package p358ov;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7313b0;
import mu.AbstractC7332o;
import p295lx.AbstractC7022x;
import p295lx.AbstractC7027z0;
import p432rv.InterfaceC9197f0;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9209l;
import p488uv.AbstractC10426b0;
import p489uw.C10473f;

/* JADX INFO: renamed from: ov.u */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8051u {

    /* JADX INFO: renamed from: a */
    public static final Set f34107a;

    /* JADX INFO: renamed from: b */
    public static final HashMap f34108b;

    /* JADX INFO: renamed from: c */
    public static final HashMap f34109c;

    /* JADX INFO: renamed from: d */
    public static final LinkedHashSet f34110d;

    static {
        EnumC8050t[] enumC8050tArrValues = EnumC8050t.values();
        ArrayList arrayList = new ArrayList(enumC8050tArrValues.length);
        for (EnumC8050t enumC8050t : enumC8050tArrValues) {
            arrayList.add(enumC8050t.m17115c());
        }
        f34107a = AbstractC7332o.m15711A0(arrayList);
        EnumC8049s[] enumC8049sArrValues = EnumC8049s.values();
        ArrayList arrayList2 = new ArrayList(enumC8049sArrValues.length);
        for (EnumC8049s enumC8049s : enumC8049sArrValues) {
            arrayList2.add(enumC8049s.m17112a());
        }
        AbstractC7332o.m15711A0(arrayList2);
        f34108b = new HashMap();
        f34109c = new HashMap();
        AbstractC7313b0.m15638e(new Pair(EnumC8049s.UBYTEARRAY, C10473f.m19773e("ubyteArrayOf")), new Pair(EnumC8049s.USHORTARRAY, C10473f.m19773e("ushortArrayOf")), new Pair(EnumC8049s.UINTARRAY, C10473f.m19773e("uintArrayOf")), new Pair(EnumC8049s.ULONGARRAY, C10473f.m19773e("ulongArrayOf")));
        EnumC8050t[] enumC8050tArrValues2 = EnumC8050t.values();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (EnumC8050t enumC8050t2 : enumC8050tArrValues2) {
            linkedHashSet.add(enumC8050t2.m17113a().m19758f());
        }
        f34110d = linkedHashSet;
        for (EnumC8050t enumC8050t3 : EnumC8050t.values()) {
            f34108b.put(enumC8050t3.m17113a(), enumC8050t3.m17114b());
            f34109c.put(enumC8050t3.m17114b(), enumC8050t3.m17113a());
        }
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m17116a(AbstractC7022x abstractC7022x) {
        InterfaceC9203i interfaceC9203iMo13435f;
        if (AbstractC7027z0.m15237l(abstractC7022x) || (interfaceC9203iMo13435f = abstractC7022x.mo15168i0().mo13435f()) == null) {
            return false;
        }
        InterfaceC9209l interfaceC9209lMo14041j = interfaceC9203iMo13435f.mo14041j();
        return (interfaceC9209lMo14041j instanceof InterfaceC9197f0) && AbstractC6405j.m14274b(((AbstractC10426b0) ((InterfaceC9197f0) interfaceC9209lMo14041j)).f41696f, AbstractC8047q.f34099l) && f34107a.contains(interfaceC9203iMo13435f.getName());
    }
}
