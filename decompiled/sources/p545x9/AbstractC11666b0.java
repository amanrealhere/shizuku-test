package p545x9;

import com.samsung.android.sdk.scs.base.utils.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import mu.C7339v;
import p355os.AbstractC7975c0;
import p355os.C7973b0;
import p355os.C7979e0;
import p355os.InterfaceC8002z;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;

/* JADX INFO: renamed from: x9.b0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11666b0 {
    /* JADX INFO: renamed from: a */
    public static final void m20953a(C7973b0 c7973b0, StringBuilder sb2) {
        List listM15779i;
        sb2.append(c7973b0.f33849a.f33865a);
        String str = c7973b0.f33849a.f33865a;
        if (str.equals("file")) {
            CharSequence charSequence = c7973b0.f33850b;
            String strM20955c = m20955c(c7973b0);
            sb2.append("://");
            sb2.append(charSequence);
            if (!AbstractC12165o.m21662Q(strM20955c, '/')) {
                sb2.append('/');
            }
            sb2.append((CharSequence) strM20955c);
            return;
        }
        if (str.equals("mailto")) {
            StringBuilder sb3 = new StringBuilder();
            String str2 = c7973b0.f33853e;
            String str3 = c7973b0.f33854f;
            if (str2 != null) {
                sb3.append(str2);
                if (str3 != null) {
                    sb3.append(':');
                    sb3.append(str3);
                }
                sb3.append(Log.TAG_SEPARATOR);
            }
            CharSequence string = sb3.toString();
            AbstractC6405j.m14277e(string, "StringBuilder().apply(builderAction).toString()");
            CharSequence charSequence2 = c7973b0.f33850b;
            sb2.append(":");
            sb2.append(string);
            sb2.append(charSequence2);
            return;
        }
        sb2.append("://");
        sb2.append(m20954b(c7973b0));
        String encodedPath = m20955c(c7973b0);
        InterfaceC8002z encodedQueryParameters = c7973b0.f33857i;
        boolean z9 = c7973b0.f33852d;
        AbstractC6405j.m14278f(encodedPath, "encodedPath");
        AbstractC6405j.m14278f(encodedQueryParameters, "encodedQueryParameters");
        if (!AbstractC12165o.m21648C(encodedPath) && !AbstractC12172v.m21694o(encodedPath, "/", false)) {
            sb2.append('/');
        }
        sb2.append((CharSequence) encodedPath);
        if (!encodedQueryParameters.isEmpty() || z9) {
            sb2.append("?");
        }
        Set<Map.Entry> setEntries = encodedQueryParameters.entries();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : setEntries) {
            String str4 = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list.isEmpty()) {
                listM15779i = AbstractC7333p.m15779i(new Pair(str4, null));
            } else {
                ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new Pair(str4, (String) it.next()));
                }
                listM15779i = arrayList2;
            }
            AbstractC7337t.m15788r(arrayList, listM15779i);
        }
        AbstractC7332o.m15726N(arrayList, sb2, "&", null, null, C7979e0.f33870b, 60);
        if (c7973b0.f33855g.length() > 0) {
            sb2.append('#');
            sb2.append(c7973b0.f33855g);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final String m20954b(C7973b0 c7973b0) {
        AbstractC6405j.m14278f(c7973b0, "<this>");
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        String str = c7973b0.f33853e;
        String str2 = c7973b0.f33854f;
        if (str != null) {
            sb3.append(str);
            if (str2 != null) {
                sb3.append(':');
                sb3.append(str2);
            }
            sb3.append(Log.TAG_SEPARATOR);
        }
        String string = sb3.toString();
        AbstractC6405j.m14277e(string, "StringBuilder().apply(builderAction).toString()");
        sb2.append(string);
        sb2.append(c7973b0.f33850b);
        int i11 = c7973b0.f33851c;
        if (i11 != 0 && i11 != c7973b0.f33849a.f33866b) {
            sb2.append(":");
            sb2.append(String.valueOf(c7973b0.f33851c));
        }
        String string2 = sb2.toString();
        AbstractC6405j.m14277e(string2, "StringBuilder().apply(builderAction).toString()");
        return string2;
    }

    /* JADX INFO: renamed from: c */
    public static final String m20955c(C7973b0 c7973b0) {
        List list = c7973b0.f33856h;
        if (list.isEmpty()) {
            return "";
        }
        if (list.size() == 1) {
            return ((CharSequence) AbstractC7332o.m15720H(list)).length() == 0 ? "/" : (String) AbstractC7332o.m15720H(list);
        }
        return AbstractC7332o.m15727O(list, "/", null, null, null, 62);
    }

    /* JADX INFO: renamed from: d */
    public static final void m20956d(C7973b0 c7973b0, String value) {
        List listM15766x0;
        AbstractC6405j.m14278f(c7973b0, "<this>");
        AbstractC6405j.m14278f(value, "value");
        if (AbstractC12165o.m21648C(value)) {
            listM15766x0 = C7339v.f30921a;
        } else {
            listM15766x0 = value.equals("/") ? AbstractC7975c0.f33861a : AbstractC7332o.m15766x0(AbstractC12165o.m21660O(value, new char[]{'/'}));
        }
        AbstractC6405j.m14278f(listM15766x0, "<set-?>");
        c7973b0.f33856h = listM15766x0;
    }
}
