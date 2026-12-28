package p461tq;

import com.sec.spac.core.data.local.p075db.dao.TiledLogTileCacheDao;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import tj.C9808m;

/* JADX INFO: renamed from: tq.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C9848m {

    /* JADX INFO: renamed from: c */
    public static final long f40383c = TimeUnit.DAYS.toMillis(30);

    /* JADX INFO: renamed from: a */
    public final TiledLogTileCacheDao f40384a;

    /* JADX INFO: renamed from: b */
    public final Function0 f40385b;

    public C9848m(TiledLogTileCacheDao dao) {
        C9808m c9808m = new C9808m(3);
        AbstractC6405j.m14278f(dao, "dao");
        this.f40384a = dao;
        this.f40385b = c9808m;
    }
}
