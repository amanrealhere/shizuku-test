package com.sec.spac.core.data.local.p075db;

import androidx.room.RoomDatabase;
import com.sec.spac.core.data.local.p075db.dao.AttestationDao;
import com.sec.spac.core.data.local.p075db.dao.FPTDao;
import com.sec.spac.core.data.local.p075db.dao.KeyDao;
import com.sec.spac.core.data.local.p075db.dao.LTTDao;
import com.sec.spac.core.data.local.p075db.dao.OTTDao;
import com.sec.spac.core.data.local.p075db.dao.PolicyDao;
import com.sec.spac.core.data.local.p075db.dao.SpacTransparencyReportDao;
import com.sec.spac.core.data.local.p075db.dao.TiledLogTileCacheDao;
import com.sec.spac.core.data.local.p075db.dao.TokenValidationPolicyDao;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b!\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/sec/spac/core/data/local/db/AppDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "ip/b", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public abstract class AppDatabase extends RoomDatabase {
    /* JADX INFO: renamed from: b */
    public abstract AttestationDao mo10071b();

    /* JADX INFO: renamed from: c */
    public abstract FPTDao mo10072c();

    /* JADX INFO: renamed from: d */
    public abstract KeyDao mo10073d();

    /* JADX INFO: renamed from: e */
    public abstract LTTDao mo10074e();

    /* JADX INFO: renamed from: f */
    public abstract OTTDao mo10075f();

    /* JADX INFO: renamed from: g */
    public abstract PolicyDao mo10076g();

    /* JADX INFO: renamed from: h */
    public abstract SpacTransparencyReportDao mo10077h();

    /* JADX INFO: renamed from: i */
    public abstract TiledLogTileCacheDao mo10078i();

    /* JADX INFO: renamed from: j */
    public abstract TokenValidationPolicyDao mo10079j();
}
