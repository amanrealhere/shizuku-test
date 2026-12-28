package aq;

import androidx.room.C0648i0;
import com.sec.spac.shaded.google.protobuf.C3481n2;
import com.sec.spac.shaded.google.protobuf.InterfaceC3471l0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3483o0;
import fo.C4765c0;
import fo.C4771e0;
import fo.C4777g0;
import fo.C4783i0;
import fo.C4789k0;
import fo.C4798n0;
import fo.C4804p0;
import fo.C4810r0;
import fo.C4819u0;
import fo.C4827x0;
import fo.C4829y0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7315c0;
import mu.AbstractC7333p;
import p019ap.C0721a;
import p019ap.C0722b;
import p291ln.AbstractC6787x;
import p557xo.C12037a;
import p557xo.C12038b;
import p557xo.C12039c;
import p557xo.C12040d;
import p557xo.C12041e;
import p557xo.C12042f;
import p557xo.C12043g;
import p557xo.C12044h;
import p557xo.C12045i;

/* JADX INFO: renamed from: aq.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C0723a {

    /* JADX INFO: renamed from: a */
    public static final C0723a f3509a = new C0723a();

    /* JADX INFO: renamed from: a */
    public static Integer m2207a(Function0 function0, Function0 function1) {
        if (((Boolean) function0.invoke()).booleanValue()) {
            return (Integer) function1.invoke();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00da  */
    /* JADX INFO: renamed from: b */
    public static C12037a m2208b(C4765c0 c4765c0) {
        LinkedHashMap linkedHashMap;
        C12038b c12038b;
        LinkedHashMap linkedHashMap2;
        C12039c c12039c;
        LinkedHashMap linkedHashMap3;
        LinkedHashMap linkedHashMap4;
        int iM12217v = c4765c0.m12217v();
        C4777g0 c4777g0M12214s = c4765c0.m12214s();
        AbstractC6405j.m14277e(c4777g0M12214s, "getDelta(...)");
        String strM12231w = c4777g0M12214s.m12231w();
        AbstractC6405j.m14275c(strM12231w);
        LinkedHashMap linkedHashMap5 = null;
        String str = strM12231w.length() > 0 ? strM12231w : null;
        String strM12228s = c4777g0M12214s.m12228s();
        AbstractC6405j.m14275c(strM12228s);
        String str2 = strM12228s.length() > 0 ? strM12228s : null;
        String strM12230v = c4777g0M12214s.m12230v();
        AbstractC6405j.m14275c(strM12230v);
        String str3 = strM12230v.length() > 0 ? strM12230v : null;
        InterfaceC3483o0<C4789k0> interfaceC3483o0M12232x = c4777g0M12214s.m12232x();
        AbstractC6405j.m14277e(interfaceC3483o0M12232x, "getToolCallsList(...)");
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(interfaceC3483o0M12232x, 10));
        for (C4789k0 c4789k0 : interfaceC3483o0M12232x) {
            AbstractC6405j.m14275c(c4789k0);
            if (c4789k0.m12248x()) {
                C4783i0 c4783i0M12244t = c4789k0.m12244t();
                String strM12240v = c4783i0M12244t.m12242x() ? c4783i0M12244t.m12240v() : null;
                String strM12238s = c4783i0M12244t.m12241w() ? c4783i0M12244t.m12238s() : null;
                Map mapM12239u = c4783i0M12244t.m12239u();
                AbstractC6405j.m14275c(mapM12239u);
                if (mapM12239u.isEmpty()) {
                    mapM12239u = null;
                }
                if (mapM12239u != null) {
                    linkedHashMap4 = new LinkedHashMap(AbstractC7315c0.m15647a(mapM12239u.size()));
                    for (Map.Entry entry : mapM12239u.entrySet()) {
                        linkedHashMap4.put(entry.getKey(), AbstractC6787x.m14981b((C3481n2) entry.getValue()));
                    }
                } else {
                    linkedHashMap4 = null;
                }
                if (strM12240v == null && strM12238s == null && linkedHashMap4 == null) {
                    c12039c = null;
                } else {
                    c12039c = new C12039c(strM12240v, strM12238s, linkedHashMap4);
                }
            } else {
                c12039c = null;
            }
            Map mapM12243s = c4789k0.m12243s();
            AbstractC6405j.m14275c(mapM12243s);
            if (mapM12243s.isEmpty()) {
                mapM12243s = null;
            }
            if (mapM12243s != null) {
                LinkedHashMap linkedHashMap6 = new LinkedHashMap(AbstractC7315c0.m15647a(mapM12243s.size()));
                for (Map.Entry entry2 : mapM12243s.entrySet()) {
                    linkedHashMap6.put(entry2.getKey(), AbstractC6787x.m14981b((C3481n2) entry2.getValue()));
                }
                linkedHashMap3 = linkedHashMap6;
            } else {
                linkedHashMap3 = null;
            }
            arrayList.add(new C12040d(c4789k0.m12246v(), c4789k0.m12249y() ? c4789k0.m12245u() : null, c4789k0.m12250z() ? c4789k0.m12247w() : null, c12039c, linkedHashMap3));
        }
        Map mapM12229u = c4777g0M12214s.m12229u();
        AbstractC6405j.m14275c(mapM12229u);
        if (mapM12229u.isEmpty()) {
            mapM12229u = null;
        }
        if (mapM12229u != null) {
            LinkedHashMap linkedHashMap7 = new LinkedHashMap(AbstractC7315c0.m15647a(mapM12229u.size()));
            for (Map.Entry entry3 : mapM12229u.entrySet()) {
                linkedHashMap7.put(entry3.getKey(), AbstractC6787x.m14981b((C3481n2) entry3.getValue()));
            }
            linkedHashMap = linkedHashMap7;
        } else {
            linkedHashMap = null;
        }
        C12041e c12041e = new C12041e(str, str2, str3, arrayList, linkedHashMap);
        String strM12216u = c4765c0.m12216u();
        AbstractC6405j.m14275c(strM12216u);
        if (strM12216u.length() <= 0) {
            strM12216u = null;
        }
        if (c4765c0.m12219x()) {
            C4771e0 c4771e0M12218w = c4765c0.m12218w();
            AbstractC6405j.m14277e(c4771e0M12218w, "getLogprobs(...)");
            InterfaceC3483o0<C4804p0> interfaceC3483o0M12221s = c4771e0M12218w.m12221s();
            AbstractC6405j.m14277e(interfaceC3483o0M12221s, "getContentList(...)");
            ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(interfaceC3483o0M12221s, 10));
            for (C4804p0 c4804p0 : interfaceC3483o0M12221s) {
                AbstractC6405j.m14275c(c4804p0);
                arrayList2.add(m2210d(c4804p0));
            }
            InterfaceC3483o0<C4804p0> interfaceC3483o0M12223v = c4771e0M12218w.m12223v();
            AbstractC6405j.m14277e(interfaceC3483o0M12223v, "getRefusalList(...)");
            ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(interfaceC3483o0M12223v, 10));
            for (C4804p0 c4804p1 : interfaceC3483o0M12223v) {
                AbstractC6405j.m14275c(c4804p1);
                arrayList3.add(m2210d(c4804p1));
            }
            Map mapM12222u = c4771e0M12218w.m12222u();
            AbstractC6405j.m14275c(mapM12222u);
            if (mapM12222u.isEmpty()) {
                mapM12222u = null;
            }
            if (mapM12222u != null) {
                linkedHashMap2 = new LinkedHashMap(AbstractC7315c0.m15647a(mapM12222u.size()));
                for (Map.Entry entry4 : mapM12222u.entrySet()) {
                    linkedHashMap2.put(entry4.getKey(), AbstractC6787x.m14981b((C3481n2) entry4.getValue()));
                }
            } else {
                linkedHashMap2 = null;
            }
            c12038b = new C12038b(arrayList2, arrayList3, linkedHashMap2);
        } else {
            c12038b = null;
        }
        Map mapM12215t = c4765c0.m12215t();
        AbstractC6405j.m14275c(mapM12215t);
        if (mapM12215t.isEmpty()) {
            mapM12215t = null;
        }
        if (mapM12215t != null) {
            linkedHashMap5 = new LinkedHashMap(AbstractC7315c0.m15647a(mapM12215t.size()));
            for (Map.Entry entry5 : mapM12215t.entrySet()) {
                linkedHashMap5.put(entry5.getKey(), AbstractC6787x.m14981b((C3481n2) entry5.getValue()));
            }
        }
        return new C12037a(iM12217v, c12041e, strM12216u, c12038b, linkedHashMap5);
    }

    /* JADX INFO: renamed from: c */
    public static C12042f m2209c(C4798n0 c4798n0) {
        LinkedHashMap linkedHashMap;
        String strM12256u = c4798n0.m12256u();
        AbstractC6405j.m14275c(strM12256u);
        if (strM12256u.length() <= 0) {
            strM12256u = null;
        }
        Map mapM12255t = c4798n0.m12255t();
        AbstractC6405j.m14275c(mapM12255t);
        if (mapM12255t.isEmpty()) {
            mapM12255t = null;
        }
        if (mapM12255t != null) {
            linkedHashMap = new LinkedHashMap(AbstractC7315c0.m15647a(mapM12255t.size()));
            for (Map.Entry entry : mapM12255t.entrySet()) {
                linkedHashMap.put(entry.getKey(), AbstractC6787x.m14981b((C3481n2) entry.getValue()));
            }
        } else {
            linkedHashMap = null;
        }
        if (strM12256u == null && (linkedHashMap == null || linkedHashMap.isEmpty())) {
            return null;
        }
        return new C12042f(strM12256u, linkedHashMap);
    }

    /* JADX INFO: renamed from: d */
    public static C12043g m2210d(C4804p0 c4804p0) {
        LinkedHashMap linkedHashMap;
        String strM12260v = c4804p0.m12260v();
        AbstractC6405j.m14277e(strM12260v, "getToken(...)");
        double dM12259u = c4804p0.m12259u();
        InterfaceC3471l0 interfaceC3471l0M12257s = c4804p0.m12257s();
        AbstractC6405j.m14277e(interfaceC3471l0M12257s, "getBytesList(...)");
        InterfaceC3483o0 interfaceC3483o0M12261w = c4804p0.m12261w();
        AbstractC6405j.m14277e(interfaceC3483o0M12261w, "getTopLogprobsList(...)");
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(interfaceC3483o0M12261w, 10));
        Iterator<E> it = interfaceC3483o0M12261w.iterator();
        while (true) {
            linkedHashMap = null;
            if (!it.hasNext()) {
                break;
            }
            C4810r0 c4810r0 = (C4810r0) it.next();
            AbstractC6405j.m14275c(c4810r0);
            String strM12267v = c4810r0.m12267v();
            AbstractC6405j.m14277e(strM12267v, "getToken(...)");
            double dM12266u = c4810r0.m12266u();
            InterfaceC3471l0 interfaceC3471l0M12264s = c4810r0.m12264s();
            AbstractC6405j.m14277e(interfaceC3471l0M12264s, "getBytesList(...)");
            Map mapM12265t = c4810r0.m12265t();
            AbstractC6405j.m14275c(mapM12265t);
            if (mapM12265t.isEmpty()) {
                mapM12265t = null;
            }
            if (mapM12265t != null) {
                linkedHashMap = new LinkedHashMap(AbstractC7315c0.m15647a(mapM12265t.size()));
                for (Map.Entry entry : mapM12265t.entrySet()) {
                    linkedHashMap.put(entry.getKey(), AbstractC6787x.m14981b((C3481n2) entry.getValue()));
                }
            }
            arrayList.add(new C12044h(strM12267v, dM12266u, interfaceC3471l0M12264s, linkedHashMap));
        }
        Map mapM12258t = c4804p0.m12258t();
        AbstractC6405j.m14275c(mapM12258t);
        if (mapM12258t.isEmpty()) {
            mapM12258t = null;
        }
        if (mapM12258t != null) {
            linkedHashMap = new LinkedHashMap(AbstractC7315c0.m15647a(mapM12258t.size()));
            for (Map.Entry entry2 : mapM12258t.entrySet()) {
                linkedHashMap.put(entry2.getKey(), AbstractC6787x.m14981b((C3481n2) entry2.getValue()));
            }
        }
        return new C12043g(strM12260v, dM12259u, interfaceC3471l0M12257s, arrayList, linkedHashMap);
    }

    /* JADX INFO: renamed from: e */
    public static C12045i m2211e(C4829y0 c4829y0) {
        C0722b c0722b;
        C0721a c0721a;
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        LinkedHashMap linkedHashMap3;
        if (c4829y0.m12292C()) {
            C4827x0 c4827x0M12298x = c4829y0.m12298x();
            AbstractC6405j.m14277e(c4827x0M12298x, "getPromptTokensDetails(...)");
            Map mapM12286v = c4827x0M12298x.m12286v();
            AbstractC6405j.m14275c(mapM12286v);
            if (mapM12286v.isEmpty()) {
                mapM12286v = null;
            }
            if (mapM12286v != null) {
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(AbstractC7315c0.m15647a(mapM12286v.size()));
                for (Map.Entry entry : mapM12286v.entrySet()) {
                    linkedHashMap4.put(entry.getKey(), AbstractC6787x.m14981b((C3481n2) entry.getValue()));
                }
                linkedHashMap3 = linkedHashMap4;
            } else {
                linkedHashMap3 = null;
            }
            Integer numM2207a = m2207a(new C0648i0(0, c4827x0M12298x, C4827x0.class, "hasAudioTokens", "hasAudioTokens()Z", 0, 9), new C0648i0(0, c4827x0M12298x, C4827x0.class, "getAudioTokens", "getAudioTokens()I", 0, 10));
            Integer numM2207a2 = m2207a(new C0648i0(0, c4827x0M12298x, C4827x0.class, "hasCachedTokens", "hasCachedTokens()Z", 0, 11), new C0648i0(0, c4827x0M12298x, C4827x0.class, "getCachedTokens", "getCachedTokens()I", 0, 12));
            C0722b c0722b2 = new C0722b(numM2207a2, numM2207a, linkedHashMap3);
            if (numM2207a2 == null && numM2207a == null && (linkedHashMap3 == null || linkedHashMap3.isEmpty())) {
                c0722b2 = null;
            }
            c0722b = c0722b2;
        } else {
            c0722b = null;
        }
        if (c4829y0.m12290A()) {
            C4819u0 c4819u0M12295t = c4829y0.m12295t();
            AbstractC6405j.m14277e(c4819u0M12295t, "getCompletionTokensDetails(...)");
            Map mapM12276v = c4819u0M12295t.m12276v();
            AbstractC6405j.m14275c(mapM12276v);
            if (mapM12276v.isEmpty()) {
                mapM12276v = null;
            }
            if (mapM12276v != null) {
                LinkedHashMap linkedHashMap5 = new LinkedHashMap(AbstractC7315c0.m15647a(mapM12276v.size()));
                for (Map.Entry entry2 : mapM12276v.entrySet()) {
                    linkedHashMap5.put(entry2.getKey(), AbstractC6787x.m14981b((C3481n2) entry2.getValue()));
                }
                linkedHashMap2 = linkedHashMap5;
            } else {
                linkedHashMap2 = null;
            }
            Integer numM2207a3 = m2207a(new C0648i0(0, c4819u0M12295t, C4819u0.class, "hasReasoningTokens", "hasReasoningTokens()Z", 0, 1), new C0648i0(0, c4819u0M12295t, C4819u0.class, "getReasoningTokens", "getReasoningTokens()I", 0, 2));
            Integer numM2207a4 = m2207a(new C0648i0(0, c4819u0M12295t, C4819u0.class, "hasAudioTokens", "hasAudioTokens()Z", 0, 3), new C0648i0(0, c4819u0M12295t, C4819u0.class, "getAudioTokens", "getAudioTokens()I", 0, 4));
            Integer numM2207a5 = m2207a(new C0648i0(0, c4819u0M12295t, C4819u0.class, "hasAcceptedPredictionTokens", "hasAcceptedPredictionTokens()Z", 0, 5), new C0648i0(0, c4819u0M12295t, C4819u0.class, "getAcceptedPredictionTokens", "getAcceptedPredictionTokens()I", 0, 6));
            Integer numM2207a6 = m2207a(new C0648i0(0, c4819u0M12295t, C4819u0.class, "hasRejectedPredictionTokens", "hasRejectedPredictionTokens()Z", 0, 7), new C0648i0(0, c4819u0M12295t, C4819u0.class, "getRejectedPredictionTokens", "getRejectedPredictionTokens()I", 0, 8));
            C0721a c0721a2 = new C0721a(numM2207a3, numM2207a4, numM2207a5, numM2207a6, linkedHashMap2);
            if (numM2207a3 == null && numM2207a4 == null && numM2207a5 == null && numM2207a6 == null && (linkedHashMap2 == null || linkedHashMap2.isEmpty())) {
                c0721a2 = null;
            }
            c0721a = c0721a2;
        } else {
            c0721a = null;
        }
        Map mapM12296v = c4829y0.m12296v();
        AbstractC6405j.m14275c(mapM12296v);
        if (mapM12296v.isEmpty()) {
            mapM12296v = null;
        }
        if (mapM12296v != null) {
            LinkedHashMap linkedHashMap6 = new LinkedHashMap(AbstractC7315c0.m15647a(mapM12296v.size()));
            for (Map.Entry entry3 : mapM12296v.entrySet()) {
                linkedHashMap6.put(entry3.getKey(), AbstractC6787x.m14981b((C3481n2) entry3.getValue()));
            }
            linkedHashMap = linkedHashMap6;
        } else {
            linkedHashMap = null;
        }
        Integer numM2207a7 = m2207a(new C0648i0(0, c4829y0, C4829y0.class, "hasPromptTokens", "hasPromptTokens()Z", 0, 13), new C0648i0(0, c4829y0, C4829y0.class, "getPromptTokens", "getPromptTokens()I", 0, 14));
        Integer numM2207a8 = m2207a(new C0648i0(0, c4829y0, C4829y0.class, "hasCompletionTokens", "hasCompletionTokens()Z", 0, 15), new C0648i0(0, c4829y0, C4829y0.class, "getCompletionTokens", "getCompletionTokens()I", 0, 16));
        Integer numM2207a9 = m2207a(new C0648i0(0, c4829y0, C4829y0.class, "hasTotalTokens", "hasTotalTokens()Z", 0, 17), new C0648i0(0, c4829y0, C4829y0.class, "getTotalTokens", "getTotalTokens()I", 0, 18));
        C12045i c12045i = new C12045i(numM2207a7, numM2207a8, numM2207a9, c0722b, c0721a, linkedHashMap);
        if (numM2207a7 == null && numM2207a8 == null && numM2207a9 == null && c0722b == null && c0721a == null && (linkedHashMap == null || linkedHashMap.isEmpty())) {
            return null;
        }
        return c12045i;
    }
}
