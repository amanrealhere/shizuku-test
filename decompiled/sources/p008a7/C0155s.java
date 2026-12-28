package p008a7;

import android.text.TextUtils;
import androidx.room.ExecutorC0625a1;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p578y9.AbstractC12419gf;
import p578y9.AbstractC12437hf;
import p606z6.AbstractC13055p0;
import p606z6.C13035f0;
import p606z6.C13066y;
import p606z6.EnumC13048m;

/* JADX INFO: renamed from: a7.s */
/* JADX INFO: loaded from: classes.dex */
public final class C0155s extends AbstractC12437hf {

    /* JADX INFO: renamed from: j */
    public static final String f430j = C13066y.m22548g("WorkContinuationImpl");

    /* JADX INFO: renamed from: a */
    public final C0120a0 f431a;

    /* JADX INFO: renamed from: b */
    public final String f432b;

    /* JADX INFO: renamed from: c */
    public final EnumC13048m f433c;

    /* JADX INFO: renamed from: d */
    public final List f434d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f435e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f436f = new ArrayList();

    /* JADX INFO: renamed from: g */
    public final List f437g;

    /* JADX INFO: renamed from: h */
    public boolean f438h;

    /* JADX INFO: renamed from: i */
    public C13035f0 f439i;

    public C0155s(C0120a0 c0120a0, String str, EnumC13048m enumC13048m, List list, List list2) {
        this.f431a = c0120a0;
        this.f432b = str;
        this.f433c = enumC13048m;
        this.f434d = list;
        this.f437g = list2;
        this.f435e = new ArrayList(list.size());
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                this.f436f.addAll(((C0155s) it.next()).f436f);
            }
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (enumC13048m == EnumC13048m.REPLACE && ((AbstractC13055p0) list.get(i11)).f48213b.f24790u != Long.MAX_VALUE) {
                throw new IllegalArgumentException("Next Schedule Time Override must be used with ExistingPeriodicWorkPolicyUPDATE (preferably) or KEEP");
            }
            String strM22543a = ((AbstractC13055p0) list.get(i11)).m22543a();
            this.f435e.add(strM22543a);
            this.f436f.add(strM22543a);
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m381b(C0155s c0155s, HashSet hashSet) {
        hashSet.addAll(c0155s.f435e);
        HashSet hashSetM382c = m382c(c0155s);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (hashSetM382c.contains((String) it.next())) {
                return true;
            }
        }
        List list = c0155s.f437g;
        if (list != null && !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (m381b((C0155s) it2.next(), hashSet)) {
                    return true;
                }
            }
        }
        hashSet.removeAll(c0155s.f435e);
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static HashSet m382c(C0155s c0155s) {
        HashSet hashSet = new HashSet();
        List list = c0155s.f437g;
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                hashSet.addAll(((C0155s) it.next()).f435e);
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: a */
    public final C13035f0 m383a() {
        if (this.f438h) {
            C13066y.m22547e().m22554h(f430j, "Already enqueued work ids (" + TextUtils.join(ArcCommonLog.TAG_COMMA, this.f435e) + ")");
        } else {
            C0120a0 c0120a0 = this.f431a;
            this.f439i = AbstractC12419gf.m21939a(c0120a0.f314b.f3439s, "EnqueueRunnable_" + this.f433c.name(), (ExecutorC0625a1) c0120a0.f316d.f3519b, new C0153r(0, this));
        }
        return this.f439i;
    }
}
