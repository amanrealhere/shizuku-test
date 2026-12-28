package tw;

import com.samsung.android.ocr.AbstractC2834b;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p004a3.AbstractC0073a;
import p474u9.AbstractC10177l0;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12602r1;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: tw.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9894b {

    /* JADX INFO: renamed from: a */
    public static final String f40556a = AbstractC7332o.m15727O(AbstractC7333p.m15780j('k', 'o', 't', 'l', 'i', 'n'), "", null, null, null, 62);

    /* JADX INFO: renamed from: b */
    public static final LinkedHashMap f40557b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List listM15780j = AbstractC7333p.m15780j("Boolean", "Z", "Char", "C", "Byte", "B", "Short", "S", "Int", "I", "Float", "F", "Long", "J", "Double", "D");
        int iM22135a = AbstractC12602r1.m22135a(0, listM15780j.size() - 1, 2);
        if (iM22135a >= 0) {
            int i11 = 0;
            while (true) {
                StringBuilder sb2 = new StringBuilder();
                String str = f40556a;
                sb2.append(str);
                sb2.append('/');
                sb2.append((String) listM15780j.get(i11));
                int i12 = i11 + 1;
                linkedHashMap.put(sb2.toString(), listM15780j.get(i12));
                StringBuilder sb3 = new StringBuilder();
                sb3.append(str);
                sb3.append('/');
                linkedHashMap.put(AbstractC0073a.m167s(sb3, (String) listM15780j.get(i11), "Array"), "[" + ((String) listM15780j.get(i12)));
                if (i11 == iM22135a) {
                    break;
                } else {
                    i11 += 2;
                }
            }
        }
        linkedHashMap.put(f40556a + "/Unit", "V");
        m19127a("Any", "java/lang/Object", linkedHashMap);
        m19127a("Nothing", "java/lang/Void", linkedHashMap);
        m19127a("Annotation", "java/lang/annotation/Annotation", linkedHashMap);
        for (String str2 : AbstractC7333p.m15780j("String", "CharSequence", "Throwable", "Cloneable", "Number", "Comparable", "Enum")) {
            m19127a(str2, "java/lang/" + str2, linkedHashMap);
        }
        for (String str3 : AbstractC7333p.m15780j("Iterator", "Collection", "List", "Set", "Map", "ListIterator")) {
            m19127a(AbstractC2834b.m8492i("collections/", str3), "java/util/" + str3, linkedHashMap);
            m19127a("collections/Mutable" + str3, "java/util/" + str3, linkedHashMap);
        }
        m19127a("collections/Iterable", "java/lang/Iterable", linkedHashMap);
        m19127a("collections/MutableIterable", "java/lang/Iterable", linkedHashMap);
        m19127a("collections/Map.Entry", "java/util/Map$Entry", linkedHashMap);
        m19127a("collections/MutableMap.MutableEntry", "java/util/Map$Entry", linkedHashMap);
        for (int i13 = 0; i13 < 23; i13++) {
            String strM17545f = AbstractC8471a.m17545f(i13, "Function");
            StringBuilder sb4 = new StringBuilder();
            String str4 = f40556a;
            sb4.append(str4);
            sb4.append("/jvm/functions/Function");
            sb4.append(i13);
            m19127a(strM17545f, sb4.toString(), linkedHashMap);
            m19127a("reflect/KFunction" + i13, str4 + "/reflect/KFunction", linkedHashMap);
        }
        for (String str5 : AbstractC7333p.m15780j("Char", "Byte", "Short", "Int", "Float", "Long", "Double", "String", "Enum")) {
            m19127a(AbstractC10177l0.m19441g(str5, ".Companion"), AbstractC0073a.m168t(new StringBuilder(), f40556a, "/jvm/internal/", str5, "CompanionObject"), linkedHashMap);
        }
        f40557b = linkedHashMap;
    }

    /* JADX INFO: renamed from: a */
    public static final void m19127a(String str, String str2, LinkedHashMap linkedHashMap) {
        linkedHashMap.put(f40556a + '/' + str, "L" + str2 + ';');
    }

    /* JADX INFO: renamed from: b */
    public static final String m19128b(String classId) {
        AbstractC6405j.m14278f(classId, "classId");
        String str = (String) f40557b.get(classId);
        if (str != null) {
            return str;
        }
        return "L" + AbstractC12172v.m21692m(classId, '.', '$') + ';';
    }
}
