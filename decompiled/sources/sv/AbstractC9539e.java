package sv;

import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7313b0;
import mu.C7339v;
import p358ov.AbstractC8039i;
import p358ov.AbstractC8046p;
import p358ov.C8037g;
import p489uw.C10469b;
import p489uw.C10470c;
import p489uw.C10473f;
import zw.C13188a;
import zw.C13190b;
import zw.C13197i;
import zw.C13213y;

/* JADX INFO: renamed from: sv.e */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9539e {

    /* JADX INFO: renamed from: a */
    public static final C10473f f39171a = C10473f.m19773e(Contract.MESSAGE);

    /* JADX INFO: renamed from: b */
    public static final C10473f f39172b = C10473f.m19773e("replaceWith");

    /* JADX INFO: renamed from: c */
    public static final C10473f f39173c = C10473f.m19773e("level");

    /* JADX INFO: renamed from: d */
    public static final C10473f f39174d = C10473f.m19773e("expression");

    /* JADX INFO: renamed from: e */
    public static final C10473f f39175e = C10473f.m19773e("imports");

    /* JADX INFO: renamed from: a */
    public static final C9544j m18698a(AbstractC8039i abstractC8039i, String message, String replaceWith, String str) {
        AbstractC6405j.m14278f(abstractC8039i, "<this>");
        AbstractC6405j.m14278f(message, "message");
        AbstractC6405j.m14278f(replaceWith, "replaceWith");
        C9544j c9544j = new C9544j(abstractC8039i, AbstractC8046p.f34076o, AbstractC7313b0.m15640g(new Pair(f39174d, new C13213y(replaceWith)), new Pair(f39175e, new C13190b(C7339v.f30921a, new C8037g(abstractC8039i, 1)))));
        C10470c c10470c = AbstractC8046p.f34074m;
        Pair pair = new Pair(f39171a, new C13213y(message));
        Pair pair2 = new Pair(f39172b, new C13188a((Object) c9544j));
        C10470c topLevelFqName = AbstractC8046p.f34075n;
        AbstractC6405j.m14278f(topLevelFqName, "topLevelFqName");
        return new C9544j(abstractC8039i, c10470c, AbstractC7313b0.m15640g(pair, pair2, new Pair(f39173c, new C13197i(new C10469b(topLevelFqName.m19761b(), topLevelFqName.f41884a.m19768g()), C10473f.m19773e(str)))));
    }
}
