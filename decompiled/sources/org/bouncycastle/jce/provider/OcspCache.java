package org.bouncycastle.jce.provider;

import java.text.ParseException;
import java.util.Collections;
import java.util.Date;
import java.util.Map;
import java.util.WeakHashMap;
import p410qz.AbstractC8801w;
import p410qz.C8762j;
import p568xz.C12175a;
import p568xz.C12176b;
import p568xz.C12183i;
import p568xz.C12185k;

/* JADX INFO: loaded from: classes2.dex */
class OcspCache {

    /* JADX INFO: renamed from: a */
    public static final Map f33756a = Collections.synchronizedMap(new WeakHashMap());

    /* JADX INFO: renamed from: a */
    public static boolean m16958a(C12175a c12175a, Date date, C12176b c12176b) {
        AbstractC8801w abstractC8801w = C12183i.m21703q(c12175a.f46121a).f46144e;
        for (int i11 = 0; i11 != abstractC8801w.size(); i11++) {
            C12185k c12185kM21705q = C12185k.m21705q(abstractC8801w.mo18042F(i11));
            if (c12176b.equals(c12185kM21705q.f46148a)) {
                C8762j c8762j = c12185kM21705q.f46151d;
                if (c8762j == null) {
                    return true;
                }
                try {
                    if (date.after(c8762j.m17981E())) {
                        break;
                    }
                    return true;
                } catch (ParseException unused) {
                    break;
                }
            }
        }
        return false;
    }
}
