package com.samsung.android.sesl.visualeffect.lighteffects.radialgrad;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7313b0;
import mu.AbstractC7333p;
import nu.C7657g;
import p200hv.C5478g;
import p200hv.C5479h;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006J\u000e\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006J \u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\u000f0\t\"\u0004\b\u0000\u0010\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u000f0\tJ,\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002H\u000f0\u0005\"\u0004\b\u0000\u0010\u000f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002H\u000f0\u0005J \u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u000f0\t\"\u0004\b\u0000\u0010\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u000f0\tJ\u0006\u0010\u0015\u001a\u00020\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/lighteffects/radialgrad/SpotIndexManager;", "", "<init>", "()V", "USER_TO_RENDER_INDEX", "", "", "RENDER_TO_USER_INDEX", "RENDER_ORDER", "", "userToRenderIndex", "userIndex", "renderToUserIndex", "renderIndex", "convertToRenderOrder", "T", "userOrderData", "convertToRenderOrderMap", "userOrderMap", "convertToUserOrder", "renderOrderData", "getDebugInfo", "", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class SpotIndexManager {
    public static final SpotIndexManager INSTANCE = new SpotIndexManager();
    private static final Map<Integer, Integer> USER_TO_RENDER_INDEX = AbstractC7313b0.m15640g(new Pair(0, 0), new Pair(1, 3), new Pair(2, 1), new Pair(3, 2));
    private static final Map<Integer, Integer> RENDER_TO_USER_INDEX = AbstractC7313b0.m15640g(new Pair(0, 0), new Pair(1, 2), new Pair(2, 3), new Pair(3, 1));
    private static final List<Integer> RENDER_ORDER = AbstractC7333p.m15780j(0, 2, 3, 1);

    private SpotIndexManager() {
    }

    public final <T> List<T> convertToRenderOrder(List<? extends T> userOrderData) {
        AbstractC6405j.m14278f(userOrderData, "userOrderData");
        if (userOrderData.size() != 4) {
            throw new IllegalArgumentException("Data list must have exactly 4 elements");
        }
        List<Integer> list = RENDER_ORDER;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(userOrderData.get(((Number) it.next()).intValue()));
        }
        return arrayList;
    }

    public final <T> Map<Integer, T> convertToRenderOrderMap(Map<Integer, ? extends T> userOrderMap) {
        AbstractC6405j.m14278f(userOrderMap, "userOrderMap");
        C7657g c7657g = new C7657g();
        for (int i11 = 0; i11 < 4; i11++) {
            T t5 = userOrderMap.get(Integer.valueOf(INSTANCE.renderToUserIndex(i11)));
            if (t5 != null) {
                c7657g.put(Integer.valueOf(i11), t5);
            }
        }
        return c7657g.m16186b();
    }

    public final <T> List<T> convertToUserOrder(List<? extends T> renderOrderData) {
        AbstractC6405j.m14278f(renderOrderData, "renderOrderData");
        if (renderOrderData.size() != 4) {
            throw new IllegalArgumentException("Data list must have exactly 4 elements");
        }
        C5479h c5479h = new C5479h(0, 3, 1);
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(c5479h, 10));
        Iterator<T> it = c5479h.iterator();
        while (it.hasNext()) {
            arrayList.add(renderOrderData.get(INSTANCE.userToRenderIndex(((C5478g) it).nextInt())));
        }
        return arrayList;
    }

    public final String getDebugInfo() {
        StringBuilder sb2 = new StringBuilder("=== Spot Index Mapping ===\n");
        sb2.append("User -> Render: " + USER_TO_RENDER_INDEX);
        sb2.append('\n');
        sb2.append("Render -> User: " + RENDER_TO_USER_INDEX);
        sb2.append('\n');
        sb2.append("Render Order (Z-order): " + RENDER_ORDER);
        sb2.append("\nZ-depth: A(0) -> C(2) -> D(3) -> B(1)\n");
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        return string;
    }

    public final int renderToUserIndex(int renderIndex) {
        if (renderIndex < 0 || renderIndex >= 4) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(renderIndex, "Render index must be between 0 and 3, but was ").toString());
        }
        Integer num = RENDER_TO_USER_INDEX.get(Integer.valueOf(renderIndex));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final int userToRenderIndex(int userIndex) {
        if (userIndex < 0 || userIndex >= 4) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(userIndex, "User index must be between 0 and 3, but was ").toString());
        }
        Integer num = USER_TO_RENDER_INDEX.get(Integer.valueOf(userIndex));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }
}
