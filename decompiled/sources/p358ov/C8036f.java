package p358ov;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import p295lx.AbstractC6977b0;

/* JADX INFO: renamed from: ov.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C8036f implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f34009a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC8039i f34010b;

    public /* synthetic */ C8036f(AbstractC8039i abstractC8039i, int i11) {
        this.f34009a = i11;
        this.f34010b = abstractC8039i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f34009a) {
            case 0:
                AbstractC8039i abstractC8039i = this.f34010b;
                return Arrays.asList(abstractC8039i.m17091l().mo16221E(AbstractC8047q.f34099l), abstractC8039i.m17091l().mo16221E(AbstractC8047q.f34101n), abstractC8039i.m17091l().mo16221E(AbstractC8047q.f34102o), abstractC8039i.m17091l().mo16221E(AbstractC8047q.f34100m));
            default:
                EnumMap enumMap = new EnumMap(EnumC8042l.class);
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                for (EnumC8042l enumC8042l : EnumC8042l.values()) {
                    String strM19776b = enumC8042l.m17106f().m19776b();
                    if (strM19776b == null) {
                        AbstractC8039i.m17075a(47);
                        throw null;
                    }
                    AbstractC8039i abstractC8039i2 = this.f34010b;
                    AbstractC6977b0 abstractC6977b0Mo14055n = abstractC8039i2.m17090k(strM19776b).mo14055n();
                    if (abstractC6977b0Mo14055n == null) {
                        AbstractC8039i.m17075a(48);
                        throw null;
                    }
                    String strM19776b2 = enumC8042l.m17104d().m19776b();
                    if (strM19776b2 == null) {
                        AbstractC8039i.m17075a(47);
                        throw null;
                    }
                    AbstractC6977b0 abstractC6977b0Mo14055n2 = abstractC8039i2.m17090k(strM19776b2).mo14055n();
                    if (abstractC6977b0Mo14055n2 == null) {
                        AbstractC8039i.m17075a(48);
                        throw null;
                    }
                    enumMap.put(enumC8042l, abstractC6977b0Mo14055n2);
                    map.put(abstractC6977b0Mo14055n, abstractC6977b0Mo14055n2);
                    map2.put(abstractC6977b0Mo14055n2, abstractC6977b0Mo14055n);
                }
                return new C8038h(enumMap, map, map2);
        }
    }
}
