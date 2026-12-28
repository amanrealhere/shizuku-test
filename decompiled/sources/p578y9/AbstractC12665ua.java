package p578y9;

import bd.C1115k;
import bd.C1116l;
import bd.C1117m;
import com.google.gson.JsonElement;
import com.samsung.android.ocr.AbstractC2834b;
import com.sec.spac.core.domain.model.tuf.TufFileMeta;
import com.sec.spac.core.domain.model.tuf.TufKey;
import com.sec.spac.core.domain.model.tuf.TufMetadataRole;
import com.sec.spac.core.domain.model.tuf.TufRoleDelegation;
import com.sec.spac.core.domain.model.tuf.TufSignedMetadata;
import com.sec.spac.core.domain.model.tuf.TufTargetInfo;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7315c0;
import mu.AbstractC7333p;
import mu.C7339v;
import mu.C7340w;
import p376pp.C8250i;
import p500v9.C10736h;
import p507vq.AbstractC10773b;
import p566xx.AbstractC12151a;
import p566xx.AbstractC12172v;
import p566xx.EnumC12164n;
import p610zc.C13109m;
import p610zc.C13113q;

/* JADX INFO: renamed from: y9.ua */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12665ua {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v6, types: [mu.v] */
    /* JADX WARN: Type inference failed for: r13v7, types: [java.util.ArrayList] */
    /* JADX INFO: renamed from: a */
    public static TufSignedMetadata m22177a(TufMetadataRole role, String fileName, byte[] bArr) throws C8250i {
        Instant instant;
        Map linkedHashMap;
        JsonElement jsonElementM22587A;
        Map linkedHashMap2;
        ?? arrayList;
        Map map;
        String strMo3828t;
        AbstractC6405j.m14278f(role, "role");
        AbstractC6405j.m14278f(fileName, "fileName");
        String str = new String(bArr, AbstractC12151a.f46090a);
        C13113q c13113qM22589C = AbstractC12634sf.m22163c(str).m3825q().m22589C("signed");
        if (c13113qM22589C == null) {
            throw new C8250i("Missing 'signed' in ".concat(fileName), 0);
        }
        String str2 = "version";
        JsonElement jsonElementM22587A2 = c13113qM22589C.m22587A("version");
        if (jsonElementM22587A2 == null) {
            throw new C8250i("Missing version in ".concat(fileName), 0);
        }
        int iMo3823l = jsonElementM22587A2.mo3823l();
        JsonElement jsonElementM22587A3 = c13113qM22589C.m22587A("spec_version");
        String strMo3828t2 = jsonElementM22587A3 != null ? jsonElementM22587A3.mo3828t() : null;
        JsonElement jsonElementM22587A4 = c13113qM22589C.m22587A("expires");
        if (jsonElementM22587A4 == null || (strMo3828t = jsonElementM22587A4.mo3828t()) == null) {
            instant = null;
        } else {
            instant = Instant.parse(strMo3828t);
            AbstractC6405j.m14277e(instant, "parse(...)");
        }
        C13113q c13113qM22589C2 = c13113qM22589C.m22589C("keys");
        Map linkedHashMap3 = C7340w.f30922a;
        if (c13113qM22589C2 == null) {
            linkedHashMap = linkedHashMap3;
        } else {
            Set setEntrySet = c13113qM22589C2.f48318a.entrySet();
            int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(setEntrySet, 10));
            if (iM15647a < 16) {
                iM15647a = 16;
            }
            linkedHashMap = new LinkedHashMap(iM15647a);
            Iterator it = ((C1116l) setEntrySet).iterator();
            while (((C1115k) it).hasNext()) {
                C1117m c1117mM2789b = ((C1115k) it).m2789b();
                String str3 = (String) c1117mM2789b.getKey();
                C13113q c13113qM3825q = ((JsonElement) c1117mM2789b.getValue()).m3825q();
                C13113q c13113qM22589C3 = c13113qM3825q.m22589C("keyval");
                AbstractC6405j.m14275c(str3);
                JsonElement jsonElementM22587A5 = c13113qM3825q.m22587A("keytype");
                String strMo3828t3 = jsonElementM22587A5 != null ? jsonElementM22587A5.mo3828t() : null;
                if (strMo3828t3 == null) {
                    strMo3828t3 = "";
                }
                JsonElement jsonElementM22587A6 = c13113qM3825q.m22587A("scheme");
                String strMo3828t4 = jsonElementM22587A6 != null ? jsonElementM22587A6.mo3828t() : null;
                if (strMo3828t4 == null) {
                    strMo3828t4 = "";
                }
                String strMo3828t5 = (c13113qM22589C3 == null || (jsonElementM22587A = c13113qM22589C3.m22587A("public")) == null) ? null : jsonElementM22587A.mo3828t();
                if (strMo3828t5 == null) {
                    strMo3828t5 = "";
                }
                linkedHashMap.put(str3, new TufKey(str3, strMo3828t3, strMo3828t4, strMo3828t5));
            }
        }
        C13113q c13113qM22589C4 = c13113qM22589C.m22589C("roles");
        if (c13113qM22589C4 == null) {
            linkedHashMap2 = linkedHashMap3;
        } else {
            Set setEntrySet2 = c13113qM22589C4.f48318a.entrySet();
            int iM15647a2 = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(setEntrySet2, 10));
            if (iM15647a2 < 16) {
                iM15647a2 = 16;
            }
            linkedHashMap2 = new LinkedHashMap(iM15647a2);
            for (Iterator it2 = ((C1116l) setEntrySet2).iterator(); ((C1115k) it2).hasNext(); it2 = it2) {
                C1117m c1117mM2789b2 = ((C1115k) it2).m2789b();
                String str4 = (String) c1117mM2789b2.getKey();
                C13113q c13113qM3825q2 = ((JsonElement) c1117mM2789b2.getValue()).m3825q();
                C13109m c13109mM22588B = c13113qM3825q2.m22588B("keyids");
                if (c13109mM22588B != null) {
                    arrayList = new ArrayList(AbstractC7333p.m15774d(c13109mM22588B, 10));
                    Iterator it3 = c13109mM22588B.f48316a.iterator();
                    while (it3.hasNext()) {
                        arrayList.add(((JsonElement) it3.next()).mo3828t());
                    }
                } else {
                    arrayList = 0;
                }
                if (arrayList == 0) {
                    arrayList = C7339v.f30921a;
                }
                JsonElement jsonElementM22587A7 = c13113qM3825q2.m22587A("threshold");
                linkedHashMap2.put(str4, new TufRoleDelegation(jsonElementM22587A7 != null ? jsonElementM22587A7.mo3823l() : 1, arrayList));
            }
        }
        C13113q c13113qM22589C5 = c13113qM22589C.m22589C("meta");
        if (c13113qM22589C5 == null) {
            map = linkedHashMap3;
        } else {
            Set setEntrySet3 = c13113qM22589C5.f48318a.entrySet();
            int iM15647a3 = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(setEntrySet3, 10));
            if (iM15647a3 < 16) {
                iM15647a3 = 16;
            }
            LinkedHashMap linkedHashMap4 = new LinkedHashMap(iM15647a3);
            Iterator it4 = ((C1116l) setEntrySet3).iterator();
            while (((C1115k) it4).hasNext()) {
                C1117m c1117mM2789b3 = ((C1115k) it4).m2789b();
                String str5 = (String) c1117mM2789b3.getKey();
                C13113q c13113qM3825q3 = ((JsonElement) c1117mM2789b3.getValue()).m3825q();
                JsonElement jsonElementM22587A8 = c13113qM3825q3.m22587A(str2);
                int iMo3823l2 = jsonElementM22587A8 != null ? jsonElementM22587A8.mo3823l() : 0;
                JsonElement jsonElementM22587A9 = c13113qM3825q3.m22587A("length");
                linkedHashMap4.put(str5, new TufFileMeta(iMo3823l2, jsonElementM22587A9 != null ? jsonElementM22587A9.mo3827s() : 0L, m22180d(c13113qM3825q3)));
                it4 = it4;
                str2 = str2;
                linkedHashMap2 = linkedHashMap2;
            }
            map = linkedHashMap4;
        }
        Map map2 = linkedHashMap2;
        C13113q c13113qM22589C6 = c13113qM22589C.m22589C("targets");
        if (c13113qM22589C6 != null) {
            Set setEntrySet4 = c13113qM22589C6.f48318a.entrySet();
            int iM15647a4 = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(setEntrySet4, 10));
            linkedHashMap3 = new LinkedHashMap(iM15647a4 < 16 ? 16 : iM15647a4);
            Iterator it5 = ((C1116l) setEntrySet4).iterator();
            while (((C1115k) it5).hasNext()) {
                C1117m c1117mM2789b4 = ((C1115k) it5).m2789b();
                String str6 = (String) c1117mM2789b4.getKey();
                C13113q c13113qM3825q4 = ((JsonElement) c1117mM2789b4.getValue()).m3825q();
                JsonElement jsonElementM22587A10 = c13113qM3825q4.m22587A("length");
                linkedHashMap3.put(str6, new TufTargetInfo(jsonElementM22587A10 != null ? jsonElementM22587A10.mo3827s() : 0L, m22180d(c13113qM3825q4)));
            }
        }
        return new TufSignedMetadata(role, fileName, iMo3823l, strMo3828t2, instant, str, bArr, null, linkedHashMap, map2, map, linkedHashMap3);
    }

    /* JADX INFO: renamed from: b */
    public static Pair m22178b(TufSignedMetadata timestamp) {
        AbstractC6405j.m14278f(timestamp, "timestamp");
        return m22179c(timestamp.getMeta(), TufMetadataRole.SNAPSHOT);
    }

    /* JADX INFO: renamed from: c */
    public static Pair m22179c(Map meta, TufMetadataRole role) {
        String str;
        String str2;
        Object next;
        String str3;
        AbstractC6405j.m14278f(meta, "meta");
        AbstractC6405j.m14278f(role, "role");
        int[] iArr = AbstractC10773b.f42962a;
        int i11 = iArr[role.ordinal()];
        if (i11 != 1) {
            str = i11 == 2 ? "targets.json" : "snapshot.json";
            return null;
        }
        int i12 = iArr[role.ordinal()];
        if (i12 != 1) {
            str2 = i12 == 2 ? ".targets.json" : ".snapshot.json";
            return null;
        }
        Iterator it = meta.entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            str3 = (String) ((Map.Entry) next).getKey();
            if (AbstractC12172v.m21687h(str3, str, true)) {
                break;
            }
        } while (!AbstractC12172v.m21686g(str3, str2, true));
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            String input = (String) entry.getKey();
            TufFileMeta tufFileMeta = (TufFileMeta) entry.getValue();
            String pattern = AbstractC2834b.m8493j("^\\d+\\", AbstractC12172v.m21691l(str2, ".", "\\.", false), "$");
            EnumC12164n option = EnumC12164n.IGNORE_CASE;
            AbstractC6405j.m14278f(pattern, "pattern");
            AbstractC6405j.m14278f(option, "option");
            Pattern patternCompile = Pattern.compile(pattern, C10736h.m20068b(option.m21645a()));
            AbstractC6405j.m14277e(patternCompile, "compile(...)");
            AbstractC6405j.m14278f(input, "input");
            if (!patternCompile.matcher(input).matches()) {
                input = role.m10359a(Integer.valueOf(tufFileMeta.getVersion()));
            }
            return new Pair(input, tufFileMeta);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static Map m22180d(C13113q c13113q) {
        C13113q c13113qM22589C = c13113q.m22589C("hashes");
        if (c13113qM22589C == null) {
            return C7340w.f30922a;
        }
        Set setEntrySet = c13113qM22589C.f48318a.entrySet();
        int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(setEntrySet, 10));
        if (iM15647a < 16) {
            iM15647a = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM15647a);
        Iterator it = ((C1116l) setEntrySet).iterator();
        while (((C1115k) it).hasNext()) {
            C1117m c1117mM2789b = ((C1115k) it).m2789b();
            linkedHashMap.put((String) c1117mM2789b.getKey(), ((JsonElement) c1117mM2789b.getValue()).mo3828t());
        }
        return linkedHashMap;
    }
}
