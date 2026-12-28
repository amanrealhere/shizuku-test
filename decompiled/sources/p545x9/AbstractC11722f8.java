package p545x9;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p010a9.C0178c;
import pw.C8291b0;
import pw.C8292b1;
import pw.C8314j0;
import pw.C8315k;
import pw.C8330r0;
import pw.C8334t0;
import pw.C8338v0;
import pw.C8344y0;

/* JADX INFO: renamed from: x9.f8 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11722f8 {
    /* JADX INFO: renamed from: a */
    public static final C8334t0 m20997a(C8334t0 c8334t0, C0178c c0178c) {
        AbstractC6405j.m14278f(c8334t0, "<this>");
        int i11 = c8334t0.f35261c;
        if ((i11 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) == 1024) {
            return c8334t0.f35256V1;
        }
        if ((i11 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) == 2048) {
            return c0178c.m409a(c8334t0.f35265h2);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX INFO: renamed from: b */
    public static final List m20998b(C8315k c8315k, C0178c c0178c) {
        AbstractC6405j.m14278f(c8315k, "<this>");
        List list = c8315k.f35130Y;
        boolean zIsEmpty = list.isEmpty();
        ?? arrayList = list;
        if (zIsEmpty) {
            arrayList = 0;
        }
        if (arrayList == 0) {
            List<Integer> list2 = c8315k.f35131Z;
            AbstractC6405j.m14277e(list2, "getContextReceiverTypeIdList(...)");
            arrayList = new ArrayList(AbstractC7333p.m15774d(list2, 10));
            for (Integer num : list2) {
                AbstractC6405j.m14275c(num);
                arrayList.add(c0178c.m409a(num.intValue()));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX INFO: renamed from: c */
    public static final List m20999c(C8291b0 c8291b0, C0178c c0178c) {
        AbstractC6405j.m14278f(c8291b0, "<this>");
        List list = c8291b0.f34908X;
        boolean zIsEmpty = list.isEmpty();
        ?? arrayList = list;
        if (zIsEmpty) {
            arrayList = 0;
        }
        if (arrayList == 0) {
            List<Integer> list2 = c8291b0.f34909Y;
            AbstractC6405j.m14277e(list2, "getContextReceiverTypeIdList(...)");
            arrayList = new ArrayList(AbstractC7333p.m15774d(list2, 10));
            for (Integer num : list2) {
                AbstractC6405j.m14275c(num);
                arrayList.add(c0178c.m409a(num.intValue()));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX INFO: renamed from: d */
    public static final List m21000d(C8314j0 c8314j0, C0178c c0178c) {
        AbstractC6405j.m14278f(c8314j0, "<this>");
        List list = c8314j0.f35100X;
        boolean zIsEmpty = list.isEmpty();
        ?? arrayList = list;
        if (zIsEmpty) {
            arrayList = 0;
        }
        if (arrayList == 0) {
            List<Integer> list2 = c8314j0.f35101Y;
            AbstractC6405j.m14277e(list2, "getContextReceiverTypeIdList(...)");
            arrayList = new ArrayList(AbstractC7333p.m15774d(list2, 10));
            for (Integer num : list2) {
                AbstractC6405j.m14275c(num);
                arrayList.add(c0178c.m409a(num.intValue()));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public static final C8334t0 m21001e(C8338v0 c8338v0, C0178c c0178c) {
        int i11 = c8338v0.f35306c;
        if ((i11 & 16) == 16) {
            C8334t0 c8334t0 = c8338v0.f35298L;
            AbstractC6405j.m14277e(c8334t0, "getExpandedType(...)");
            return c8334t0;
        }
        if ((i11 & 32) == 32) {
            return c0178c.m409a(c8338v0.f35299M);
        }
        throw new IllegalStateException("No expandedType in ProtoBuf.TypeAlias");
    }

    /* JADX INFO: renamed from: f */
    public static final C8334t0 m21002f(C8334t0 c8334t0, C0178c c0178c) {
        AbstractC6405j.m14278f(c8334t0, "<this>");
        int i11 = c8334t0.f35261c;
        if ((i11 & 4) == 4) {
            return c8334t0.f35269s;
        }
        if ((i11 & 8) == 8) {
            return c0178c.m409a(c8334t0.f35252H);
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static final C8334t0 m21003g(C8315k c8315k, C0178c c0178c) {
        AbstractC6405j.m14278f(c8315k, "<this>");
        int i11 = c8315k.f35133c;
        if ((i11 & 16) == 16) {
            return c8315k.f35145p2;
        }
        if ((i11 & 32) == 32) {
            return c0178c.m409a(c8315k.f35146q2);
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static final C8334t0 m21004h(C8334t0 c8334t0, C0178c c0178c) {
        AbstractC6405j.m14278f(c8334t0, "<this>");
        int i11 = c8334t0.f35261c;
        if ((i11 & 256) == 256) {
            return c8334t0.f35258Y;
        }
        if ((i11 & 512) == 512) {
            return c0178c.m409a(c8334t0.f35259Z);
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static final C8334t0 m21005i(C8291b0 c8291b0, C0178c typeTable) {
        AbstractC6405j.m14278f(c8291b0, "<this>");
        AbstractC6405j.m14278f(typeTable, "typeTable");
        int i11 = c8291b0.f34912c;
        if ((i11 & 32) == 32) {
            return c8291b0.f34905M;
        }
        if ((i11 & 64) == 64) {
            return typeTable.m409a(c8291b0.f34906Q);
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static final C8334t0 m21006j(C8314j0 c8314j0, C0178c c0178c) {
        AbstractC6405j.m14278f(c8314j0, "<this>");
        int i11 = c8314j0.f35104c;
        if ((i11 & 32) == 32) {
            return c8314j0.f35097M;
        }
        if ((i11 & 64) == 64) {
            return c0178c.m409a(c8314j0.f35098Q);
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public static final C8334t0 m21007k(C8291b0 c8291b0, C0178c typeTable) {
        AbstractC6405j.m14278f(c8291b0, "<this>");
        AbstractC6405j.m14278f(typeTable, "typeTable");
        int i11 = c8291b0.f34912c;
        if ((i11 & 8) == 8) {
            C8334t0 c8334t0 = c8291b0.f34925s;
            AbstractC6405j.m14277e(c8334t0, "getReturnType(...)");
            return c8334t0;
        }
        if ((i11 & 16) == 16) {
            return typeTable.m409a(c8291b0.f34903H);
        }
        throw new IllegalStateException("No returnType in ProtoBuf.Function");
    }

    /* JADX INFO: renamed from: l */
    public static final C8334t0 m21008l(C8314j0 c8314j0, C0178c typeTable) {
        AbstractC6405j.m14278f(c8314j0, "<this>");
        AbstractC6405j.m14278f(typeTable, "typeTable");
        int i11 = c8314j0.f35104c;
        if ((i11 & 8) == 8) {
            C8334t0 c8334t0 = c8314j0.f35119s;
            AbstractC6405j.m14277e(c8334t0, "getReturnType(...)");
            return c8334t0;
        }
        if ((i11 & 16) == 16) {
            return typeTable.m409a(c8314j0.f35095H);
        }
        throw new IllegalStateException("No returnType in ProtoBuf.Property");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX INFO: renamed from: m */
    public static final List m21009m(C8315k c8315k, C0178c c0178c) {
        AbstractC6405j.m14278f(c8315k, "<this>");
        List list = c8315k.f35124H;
        boolean zIsEmpty = list.isEmpty();
        ?? arrayList = list;
        if (zIsEmpty) {
            arrayList = 0;
        }
        if (arrayList == 0) {
            List<Integer> list2 = c8315k.f35125L;
            AbstractC6405j.m14277e(list2, "getSupertypeIdList(...)");
            arrayList = new ArrayList(AbstractC7333p.m15774d(list2, 10));
            for (Integer num : list2) {
                AbstractC6405j.m14275c(num);
                arrayList.add(c0178c.m409a(num.intValue()));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: n */
    public static final C8334t0 m21010n(C8330r0 c8330r0, C0178c c0178c) {
        int i11 = c8330r0.f35229b;
        if ((i11 & 2) == 2) {
            return c8330r0.f35231d;
        }
        if ((i11 & 4) == 4) {
            return c0178c.m409a(c8330r0.f35232e);
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    public static final C8334t0 m21011o(C8292b1 c8292b1, C0178c typeTable) {
        AbstractC6405j.m14278f(c8292b1, "<this>");
        AbstractC6405j.m14278f(typeTable, "typeTable");
        int i11 = c8292b1.f34935c;
        if ((i11 & 4) == 4) {
            C8334t0 c8334t0 = c8292b1.f34938f;
            AbstractC6405j.m14277e(c8334t0, "getType(...)");
            return c8334t0;
        }
        if ((i11 & 8) == 8) {
            return typeTable.m409a(c8292b1.f34939s);
        }
        throw new IllegalStateException("No type in ProtoBuf.ValueParameter");
    }

    /* JADX INFO: renamed from: p */
    public static final C8334t0 m21012p(C8338v0 c8338v0, C0178c c0178c) {
        int i11 = c8338v0.f35306c;
        if ((i11 & 4) == 4) {
            C8334t0 c8334t0 = c8338v0.f35310s;
            AbstractC6405j.m14277e(c8334t0, "getUnderlyingType(...)");
            return c8334t0;
        }
        if ((i11 & 8) == 8) {
            return c0178c.m409a(c8338v0.f35297H);
        }
        throw new IllegalStateException("No underlyingType in ProtoBuf.TypeAlias");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX INFO: renamed from: q */
    public static final List m21013q(C8344y0 c8344y0, C0178c c0178c) {
        AbstractC6405j.m14278f(c8344y0, "<this>");
        List list = c8344y0.f35337H;
        boolean zIsEmpty = list.isEmpty();
        ?? arrayList = list;
        if (zIsEmpty) {
            arrayList = 0;
        }
        if (arrayList == 0) {
            List<Integer> list2 = c8344y0.f35338L;
            AbstractC6405j.m14277e(list2, "getUpperBoundIdList(...)");
            arrayList = new ArrayList(AbstractC7333p.m15774d(list2, 10));
            for (Integer num : list2) {
                AbstractC6405j.m14275c(num);
                arrayList.add(c0178c.m409a(num.intValue()));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: r */
    public static final C8334t0 m21014r(C8292b1 c8292b1, C0178c c0178c) {
        AbstractC6405j.m14278f(c8292b1, "<this>");
        int i11 = c8292b1.f34935c;
        if ((i11 & 16) == 16) {
            return c8292b1.f34928H;
        }
        if ((i11 & 32) == 32) {
            return c0178c.m409a(c8292b1.f34929L);
        }
        return null;
    }
}
