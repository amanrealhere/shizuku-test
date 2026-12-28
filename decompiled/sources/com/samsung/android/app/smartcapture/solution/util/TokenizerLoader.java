package com.samsung.android.app.smartcapture.solution.util;

import android.content.Context;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7313b0;
import mu.AbstractC7315c0;
import mu.AbstractC7325h0;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import mu.C7340w;
import mu.C7341x;
import ne.C7540a;
import p200hv.C5479h;
import p434ry.C9290e0;
import p434ry.C9306j0;
import p434ry.C9325p1;
import p545x9.AbstractC11759i9;
import p566xx.AbstractC12151a;
import p566xx.AbstractC12165o;
import p566xx.C12163m;
import p566xx.EnumC12164n;
import p578y9.AbstractC12417gd;
import p578y9.AbstractC12453id;
import q00.AbstractC8471a;
import sy.C9579q;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/util/TokenizerLoader;", "", "<init>", "()V", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TokenizerLoader {

    /* JADX INFO: renamed from: a */
    public static final TokenizerLoader f17666a = new TokenizerLoader();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f17667b;

    /* JADX INFO: renamed from: c */
    public static final C9579q f17668c;

    /* JADX INFO: renamed from: d */
    public static Map f17669d;

    /* JADX INFO: renamed from: e */
    public static Map f17670e;

    /* JADX INFO: renamed from: f */
    public static TokenizerJson f17671f;

    /* JADX INFO: renamed from: g */
    public static TokenizerConfig f17672g;

    /* JADX INFO: renamed from: h */
    public static final LinkedHashMap f17673h;

    /* JADX INFO: renamed from: i */
    public static String f17674i;

    /* JADX INFO: renamed from: j */
    public static String f17675j;

    /* JADX INFO: renamed from: k */
    public static String f17676k;

    /* JADX INFO: renamed from: l */
    public static String f17677l;

    /* JADX INFO: renamed from: m */
    public static int f17678m;

    /* JADX INFO: renamed from: n */
    public static int f17679n;

    /* JADX INFO: renamed from: o */
    public static int f17680o;

    /* JADX INFO: renamed from: p */
    public static int f17681p;

    /* JADX INFO: renamed from: q */
    public static C12163m f17682q;

    /* JADX INFO: renamed from: r */
    public static Map f17683r;

    /* JADX INFO: renamed from: s */
    public static final C12163m f17684s;

    /* JADX INFO: renamed from: t */
    public static final LinkedHashMap f17685t;

    static {
        Logger.f13199a.getClass();
        f17667b = Logger.Companion.m6513b("TokenizerLoader");
        f17668c = AbstractC11759i9.m21073a(new C7540a(17));
        f17673h = new LinkedHashMap();
        f17684s = new C12163m("'s|'t|'re|'ve|'m|'ll|'d|[\\p{L}]+|[\\p{N}]|[^\\s\\p{L}\\p{N}]+", AbstractC7325h0.m15659g(EnumC12164n.IGNORE_CASE));
        f17685t = new LinkedHashMap();
    }

    private TokenizerLoader() {
    }

    /* JADX INFO: renamed from: a */
    public static String m8308a() {
        String str = f17675j;
        if (str != null) {
            return str;
        }
        AbstractC6405j.m14283k("eosToken");
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public static Set m8309b(ArrayList arrayList) {
        if (arrayList.size() < 2) {
            return C7341x.f30923a;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size() - 1;
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            linkedHashSet.add(new Pair(obj, arrayList.get(i11)));
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: c */
    public static TokenizerConfig m8310c() {
        TokenizerConfig tokenizerConfig = f17672g;
        if (tokenizerConfig != null) {
            return tokenizerConfig;
        }
        AbstractC6405j.m14283k("tokenizerConfig");
        throw null;
    }

    /* JADX INFO: renamed from: d */
    public static Map m8311d() {
        Map map = f17669d;
        if (map != null) {
            return map;
        }
        AbstractC6405j.m14283k("vocab");
        throw null;
    }

    /* JADX INFO: renamed from: e */
    public static void m8312e(Context context, String str, String str2, String str3) throws IOException {
        Map mapM15645l;
        Pattern pattern;
        String str4;
        List list;
        AbstractC6405j.m14278f(context, "context");
        String strM8313f = m8313f(str);
        C9579q c9579q = f17668c;
        c9579q.getClass();
        TokenizerJson tokenizerJson = (TokenizerJson) c9579q.m18712a(strM8313f, TokenizerJson.INSTANCE.serializer());
        AbstractC6405j.m14278f(tokenizerJson, "<set-?>");
        f17671f = tokenizerJson;
        Map map = (Map) c9579q.m18712a(m8313f(str2), new C9290e0(C9325p1.f38324a, C9306j0.f38297a, 1));
        AbstractC6405j.m14278f(map, "<set-?>");
        f17669d = map;
        Set<Map.Entry> setEntrySet = map.entrySet();
        int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(setEntrySet, 10));
        if (iM15647a < 16) {
            iM15647a = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM15647a);
        for (Map.Entry entry : setEntrySet) {
            linkedHashMap.put(Integer.valueOf(((Number) entry.getValue()).intValue()), (String) entry.getKey());
        }
        TokenizerConfig tokenizerConfig = (TokenizerConfig) c9579q.m18712a(m8313f(str3), TokenizerConfig.INSTANCE.serializer());
        AbstractC6405j.m14278f(tokenizerConfig, "<set-?>");
        f17672g = tokenizerConfig;
        TokenizerJson tokenizerJson2 = f17671f;
        if (tokenizerJson2 == null) {
            AbstractC6405j.m14283k("tokenizerJson");
            throw null;
        }
        Model model = tokenizerJson2.f17663b;
        if (model == null || (list = model.f17641a) == null) {
            mapM15645l = C7340w.f30922a;
        } else {
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
            int i11 = 0;
            for (Object obj : list) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    AbstractC7333p.m15785o();
                    throw null;
                }
                String str5 = (String) obj;
                List listM21661P = AbstractC12165o.m21661P(str5, new String[]{" "}, 6);
                if (listM21661P.size() != 2) {
                    throw new IllegalArgumentException("Invalid merge rule format in tokenizer.json: ".concat(str5).toString());
                }
                arrayList.add(new Pair(new Pair(listM21661P.get(0), listM21661P.get(1)), Integer.valueOf(i11)));
                i11 = i12;
            }
            mapM15645l = AbstractC7313b0.m15645l(arrayList);
        }
        f17670e = mapM15645l;
        String str6 = m8310c().f17657b.f17653a;
        AbstractC6405j.m14278f(str6, "<set-?>");
        f17674i = str6;
        String str7 = m8310c().f17658c.f17653a;
        AbstractC6405j.m14278f(str7, "<set-?>");
        f17675j = str7;
        String str8 = m8310c().f17656a.f17653a;
        AbstractC6405j.m14278f(str8, "<set-?>");
        f17676k = str8;
        f17677l = m8308a();
        Map mapM8311d = m8311d();
        String str9 = f17674i;
        if (str9 == null) {
            AbstractC6405j.m14283k("bosToken");
            throw null;
        }
        Integer num = (Integer) mapM8311d.get(str9);
        if (num == null) {
            String str10 = f17674i;
            if (str10 != null) {
                throw new IllegalArgumentException(AbstractC2834b.m8493j("BOS token '", str10, "' not found in vocab."));
            }
            AbstractC6405j.m14283k("bosToken");
            throw null;
        }
        f17678m = num.intValue();
        Integer num2 = (Integer) m8311d().get(m8308a());
        if (num2 == null) {
            throw new IllegalArgumentException(AbstractC2834b.m8493j("EOS token '", m8308a(), "' not found in vocab."));
        }
        f17679n = num2.intValue();
        Map mapM8311d2 = m8311d();
        String str11 = f17676k;
        if (str11 == null) {
            AbstractC6405j.m14283k("unkToken");
            throw null;
        }
        Integer num3 = (Integer) mapM8311d2.get(str11);
        if (num3 == null) {
            String str12 = f17676k;
            if (str12 != null) {
                throw new IllegalArgumentException(AbstractC2834b.m8493j("UNK token '", str12, "' not found in vocab."));
            }
            AbstractC6405j.m14283k("unkToken");
            throw null;
        }
        int iIntValue = num3.intValue();
        f17680o = iIntValue;
        f17681p = f17679n;
        String str13 = f17676k;
        if (str13 == null) {
            AbstractC6405j.m14283k("unkToken");
            throw null;
        }
        Integer numValueOf = Integer.valueOf(iIntValue);
        LinkedHashMap linkedHashMap2 = f17673h;
        linkedHashMap2.put(str13, numValueOf);
        String str14 = f17674i;
        if (str14 == null) {
            AbstractC6405j.m14283k("bosToken");
            throw null;
        }
        linkedHashMap2.put(str14, Integer.valueOf(f17678m));
        linkedHashMap2.put(m8308a(), Integer.valueOf(f17679n));
        String str15 = f17677l;
        if (str15 == null) {
            AbstractC6405j.m14283k("padToken");
            throw null;
        }
        linkedHashMap2.put(str15, Integer.valueOf(f17681p));
        TokenizerJson tokenizerJson3 = f17671f;
        if (tokenizerJson3 == null) {
            AbstractC6405j.m14283k("tokenizerJson");
            throw null;
        }
        PreTokenizer preTokenizer = tokenizerJson3.f17664c;
        C12163m c12163m = (preTokenizer == null || (pattern = preTokenizer.f17648b) == null || (str4 = pattern.f17645a) == null) ? f17684s : new C12163m(str4, AbstractC7329l.m15683Q(new EnumC12164n[]{EnumC12164n.IGNORE_CASE, EnumC12164n.DOT_MATCHES_ALL}));
        AbstractC6405j.m14278f(c12163m, "<set-?>");
        f17682q = c12163m;
        LoggerBase loggerBase = f17667b;
        loggerBase.mo6511c("Tokenizer initialized:", new Object[0]);
        String str16 = f17674i;
        if (str16 == null) {
            AbstractC6405j.m14283k("bosToken");
            throw null;
        }
        loggerBase.mo6511c("  BOS Token: '" + str16 + "' (ID: " + f17678m + ")", new Object[0]);
        loggerBase.mo6511c("  EOS Token: '" + m8308a() + "' (ID: " + f17679n + ")", new Object[0]);
        String str17 = f17676k;
        if (str17 == null) {
            AbstractC6405j.m14283k("unkToken");
            throw null;
        }
        loggerBase.mo6511c("  UNK Token: '" + str17 + "' (ID: " + f17680o + ")", new Object[0]);
        loggerBase.mo6511c(AbstractC8471a.m17545f(m8311d().size(), "  Vocab Size: "), new Object[0]);
        Map map2 = f17670e;
        if (map2 == null) {
            AbstractC6405j.m14283k("merges");
            throw null;
        }
        loggerBase.mo6511c(AbstractC8471a.m17545f(map2.size(), "  Merge Rules: "), new Object[0]);
        C12163m c12163m2 = f17682q;
        if (c12163m2 == null) {
            AbstractC6405j.m14283k("currentPreTokenizerPattern");
            throw null;
        }
        String strPattern = c12163m2.f46120a.pattern();
        AbstractC6405j.m14277e(strPattern, "pattern(...)");
        loggerBase.mo6511c("  Pre-tokenizer Regex: ".concat(strPattern), new Object[0]);
        ArrayList arrayList2 = new ArrayList();
        AbstractC7337t.m15788r(arrayList2, new C5479h(33, 126, 1));
        AbstractC7337t.m15788r(arrayList2, new C5479h(MOCRLang.PUNJABI, 172, 1));
        AbstractC7337t.m15788r(arrayList2, new C5479h(174, ScoverState.TYPE_NFC_SMART_COVER, 1));
        ArrayList arrayListM15766x0 = AbstractC7332o.m15766x0(arrayList2);
        int i13 = 0;
        for (int i14 = 0; i14 < 256; i14++) {
            if (!arrayList2.contains(Integer.valueOf(i14))) {
                arrayList2.add(Integer.valueOf(i14));
                arrayListM15766x0.add(Integer.valueOf(i13 + 256));
                i13++;
            }
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Pair pair : AbstractC7332o.m15715C0(arrayList2, arrayListM15766x0)) {
            linkedHashMap3.put(Byte.valueOf((byte) ((Number) pair.f28131a).intValue()), String.valueOf((char) ((Number) pair.f28132b).intValue()));
        }
        Map mapM15644k = AbstractC7313b0.m15644k(linkedHashMap3);
        f17683r = mapM15644k;
        Set<Map.Entry> setEntrySet2 = mapM15644k.entrySet();
        int iM15647a2 = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(setEntrySet2, 10));
        LinkedHashMap linkedHashMap4 = new LinkedHashMap(iM15647a2 >= 16 ? iM15647a2 : 16);
        for (Map.Entry entry2 : setEntrySet2) {
            linkedHashMap4.put((String) entry2.getValue(), Byte.valueOf(((Number) entry2.getKey()).byteValue()));
        }
    }

    /* JADX INFO: renamed from: f */
    public static String m8313f(String str) throws IOException {
        File file = new File(str);
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), AbstractC12151a.f46090a), SpenSettingSelectionInfo.FIND_TYPE_PAINTING);
        try {
            String strM21966a = AbstractC12453id.m21966a(bufferedReader);
            bufferedReader.close();
            return strM21966a;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12417gd.m21935a(bufferedReader, th2);
                throw th3;
            }
        }
    }
}
