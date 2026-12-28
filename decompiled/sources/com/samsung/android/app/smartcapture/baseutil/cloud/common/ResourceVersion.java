package com.samsung.android.app.smartcapture.baseutil.cloud.common;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import ne.C7540a;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11726g0;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/cloud/common/ResourceVersion;", "", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ResourceVersion implements Comparable<ResourceVersion> {

    /* JADX INFO: renamed from: a */
    public final String f12889a;

    /* JADX INFO: renamed from: b */
    public final int f12890b;

    /* JADX INFO: renamed from: c */
    public final int f12891c;

    /* JADX INFO: renamed from: d */
    public final int f12892d;

    public ResourceVersion(String versionName) {
        Object objM20541a;
        AbstractC6405j.m14278f(versionName, "versionName");
        this.f12889a = versionName;
        int i11 = 0;
        for (int i12 = 0; i12 < versionName.length(); i12++) {
            if (versionName.charAt(i12) == '.') {
                i11++;
            }
        }
        if (i11 < 2) {
            this.f12890b = 0;
            this.f12891c = 0;
            this.f12892d = 0;
            return;
        }
        try {
            List listM21661P = AbstractC12165o.m21661P(this.f12889a, new String[]{"."}, 6);
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listM21661P, 10));
            Iterator it = listM21661P.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
            }
            objM20541a = AbstractC7332o.m15762v0(arrayList);
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        List listM15780j = (List) (objM20541a instanceof C6864m ? null : objM20541a);
        listM15780j = listM15780j == null ? AbstractC7333p.m15780j(0, 0, 0) : listM15780j;
        this.f12890b = ((Number) listM15780j.get(0)).intValue();
        this.f12891c = ((Number) listM15780j.get(1)).intValue();
        this.f12892d = ((Number) listM15780j.get(2)).intValue();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(ResourceVersion other) {
        AbstractC6405j.m14278f(other, "other");
        Function1[] function1Arr = {new C7540a(3), new C7540a(4), new C7540a(5)};
        for (int i11 = 0; i11 < 3; i11++) {
            Function1 function1 = function1Arr[i11];
            int iM21021b = AbstractC11726g0.m21021b((Comparable) function1.invoke(this), (Comparable) function1.invoke(other));
            if (iM21021b != 0) {
                return iM21021b;
            }
        }
        return 0;
    }
}
