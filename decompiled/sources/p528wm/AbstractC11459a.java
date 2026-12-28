package p528wm;

import android.text.TextUtils;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import cx.C3576b;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import p038bx.AbstractC1226e;
import p328nw.C7668g;
import p406qv.C8708d;
import p432rv.InterfaceC9196f;
import p474u9.AbstractC10217o7;
import p489uw.C10469b;
import p522w9.AbstractC11193mg;

/* JADX INFO: renamed from: wm.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC11459a {
    /* JADX INFO: renamed from: a */
    public static String m20698a(int i11, String str) {
        if (str == null || str.length() <= i11) {
            return str;
        }
        AbstractC10217o7.m19478d("length over, target: " + str + ", limit: " + i11);
        return str.substring(0, i11);
    }

    /* JADX INFO: renamed from: b */
    public static HashMap m20699b(Map map) {
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (TextUtils.isEmpty(str)) {
                AbstractC10217o7.m19478d("key is empty");
            } else {
                map2.put(m20698a(100, str), m20698a(SpenSettingSelectionInfo.FIND_TYPE_FORMULA, str2));
            }
        }
        return map2;
    }

    /* JADX INFO: renamed from: c */
    public static final String m20700c(InterfaceC9196f classDescriptor, String jvmDescriptor) {
        AbstractC6405j.m14278f(classDescriptor, "classDescriptor");
        AbstractC6405j.m14278f(jvmDescriptor, "jvmDescriptor");
        String str = C8708d.f36538a;
        C10469b c10469bM17865f = C8708d.m17865f(AbstractC1226e.m2946g(classDescriptor).f41884a);
        String internalName = c10469bM17865f != null ? C3576b.m10791e(c10469bM17865f) : AbstractC11193mg.m20492a(classDescriptor, C7668g.f32124c);
        AbstractC6405j.m14278f(internalName, "internalName");
        return internalName + '.' + jvmDescriptor;
    }
}
