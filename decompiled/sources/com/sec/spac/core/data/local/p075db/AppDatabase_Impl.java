package com.sec.spac.core.data.local.p075db;

import androidx.room.InvalidationTracker;
import androidx.room.RoomOpenDelegateMarker;
import com.sec.spac.core.data.local.p075db.dao.AttestationDao;
import com.sec.spac.core.data.local.p075db.dao.AttestationDao_Impl;
import com.sec.spac.core.data.local.p075db.dao.FPTDao;
import com.sec.spac.core.data.local.p075db.dao.FPTDao_Impl;
import com.sec.spac.core.data.local.p075db.dao.KeyDao;
import com.sec.spac.core.data.local.p075db.dao.KeyDao_Impl;
import com.sec.spac.core.data.local.p075db.dao.LTTDao;
import com.sec.spac.core.data.local.p075db.dao.LTTDao_Impl;
import com.sec.spac.core.data.local.p075db.dao.OTTDao;
import com.sec.spac.core.data.local.p075db.dao.OTTDao_Impl;
import com.sec.spac.core.data.local.p075db.dao.PolicyDao;
import com.sec.spac.core.data.local.p075db.dao.PolicyDao_Impl;
import com.sec.spac.core.data.local.p075db.dao.SpacTransparencyReportDao;
import com.sec.spac.core.data.local.p075db.dao.SpacTransparencyReportDao_Impl;
import com.sec.spac.core.data.local.p075db.dao.TiledLogTileCacheDao;
import com.sec.spac.core.data.local.p075db.dao.TiledLogTileCacheDao_Impl;
import com.sec.spac.core.data.local.p075db.dao.TokenValidationPolicyDao;
import com.sec.spac.core.data.local.p075db.dao.TokenValidationPolicyDao_Impl;
import com.sec.spac.core.domain.model.ProactiveRenewalPolicy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p008a7.C0164y;

/* JADX INFO: loaded from: classes2.dex */
public final class AppDatabase_Impl extends AppDatabase {

    /* JADX INFO: renamed from: a */
    public volatile PolicyDao_Impl f18837a;

    /* JADX INFO: renamed from: b */
    public volatile KeyDao_Impl f18838b;

    /* JADX INFO: renamed from: c */
    public volatile LTTDao_Impl f18839c;

    /* JADX INFO: renamed from: d */
    public volatile AttestationDao_Impl f18840d;

    /* JADX INFO: renamed from: e */
    public volatile OTTDao_Impl f18841e;

    /* JADX INFO: renamed from: f */
    public volatile FPTDao_Impl f18842f;

    /* JADX INFO: renamed from: g */
    public volatile TokenValidationPolicyDao_Impl f18843g;

    /* JADX INFO: renamed from: h */
    public volatile TiledLogTileCacheDao_Impl f18844h;

    /* JADX INFO: renamed from: i */
    public volatile SpacTransparencyReportDao_Impl f18845i;

    @Override // com.sec.spac.core.data.local.p075db.AppDatabase
    /* JADX INFO: renamed from: b */
    public final AttestationDao mo10071b() {
        AttestationDao_Impl attestationDao_Impl;
        if (this.f18840d != null) {
            return this.f18840d;
        }
        synchronized (this) {
            try {
                if (this.f18840d == null) {
                    this.f18840d = new AttestationDao_Impl(this);
                }
                attestationDao_Impl = this.f18840d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return attestationDao_Impl;
    }

    @Override // com.sec.spac.core.data.local.p075db.AppDatabase
    /* JADX INFO: renamed from: c */
    public final FPTDao mo10072c() {
        FPTDao_Impl fPTDao_Impl;
        if (this.f18842f != null) {
            return this.f18842f;
        }
        synchronized (this) {
            try {
                if (this.f18842f == null) {
                    this.f18842f = new FPTDao_Impl(this);
                }
                fPTDao_Impl = this.f18842f;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return fPTDao_Impl;
    }

    @Override // androidx.room.RoomDatabase
    public final void clearAllTables() {
        performClear(true, "attestation", "policy", "keys", ProactiveRenewalPolicy.TOKEN_LTT, ProactiveRenewalPolicy.TOKEN_OTT, ProactiveRenewalPolicy.TOKEN_FPT, "tokenValidationPolicy", "tlog_tile_cache", "spac_transparency_report_request_log");
    }

    @Override // androidx.room.RoomDatabase
    public final InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "attestation", "policy", "keys", ProactiveRenewalPolicy.TOKEN_LTT, ProactiveRenewalPolicy.TOKEN_OTT, ProactiveRenewalPolicy.TOKEN_FPT, "tokenValidationPolicy", "tlog_tile_cache", "spac_transparency_report_request_log");
    }

    @Override // androidx.room.RoomDatabase
    public final RoomOpenDelegateMarker createOpenDelegate() {
        return new C0164y(this);
    }

    @Override // com.sec.spac.core.data.local.p075db.AppDatabase
    /* JADX INFO: renamed from: d */
    public final KeyDao mo10073d() {
        KeyDao_Impl keyDao_Impl;
        if (this.f18838b != null) {
            return this.f18838b;
        }
        synchronized (this) {
            try {
                if (this.f18838b == null) {
                    this.f18838b = new KeyDao_Impl(this);
                }
                keyDao_Impl = this.f18838b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return keyDao_Impl;
    }

    @Override // com.sec.spac.core.data.local.p075db.AppDatabase
    /* JADX INFO: renamed from: e */
    public final LTTDao mo10074e() {
        LTTDao_Impl lTTDao_Impl;
        if (this.f18839c != null) {
            return this.f18839c;
        }
        synchronized (this) {
            try {
                if (this.f18839c == null) {
                    this.f18839c = new LTTDao_Impl(this);
                }
                lTTDao_Impl = this.f18839c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return lTTDao_Impl;
    }

    @Override // com.sec.spac.core.data.local.p075db.AppDatabase
    /* JADX INFO: renamed from: f */
    public final OTTDao mo10075f() {
        OTTDao_Impl oTTDao_Impl;
        if (this.f18841e != null) {
            return this.f18841e;
        }
        synchronized (this) {
            try {
                if (this.f18841e == null) {
                    this.f18841e = new OTTDao_Impl(this);
                }
                oTTDao_Impl = this.f18841e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return oTTDao_Impl;
    }

    @Override // com.sec.spac.core.data.local.p075db.AppDatabase
    /* JADX INFO: renamed from: g */
    public final PolicyDao mo10076g() {
        PolicyDao_Impl policyDao_Impl;
        if (this.f18837a != null) {
            return this.f18837a;
        }
        synchronized (this) {
            try {
                if (this.f18837a == null) {
                    this.f18837a = new PolicyDao_Impl(this);
                }
                policyDao_Impl = this.f18837a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return policyDao_Impl;
    }

    @Override // androidx.room.RoomDatabase
    public final List getAutoMigrations(Map map) {
        return new ArrayList();
    }

    @Override // androidx.room.RoomDatabase
    public final Set getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    public final Map getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(PolicyDao.class, PolicyDao_Impl.getRequiredConverters());
        map.put(KeyDao.class, KeyDao_Impl.getRequiredConverters());
        map.put(LTTDao.class, LTTDao_Impl.getRequiredConverters());
        map.put(AttestationDao.class, AttestationDao_Impl.getRequiredConverters());
        map.put(OTTDao.class, OTTDao_Impl.getRequiredConverters());
        map.put(FPTDao.class, FPTDao_Impl.getRequiredConverters());
        map.put(TokenValidationPolicyDao.class, TokenValidationPolicyDao_Impl.getRequiredConverters());
        map.put(TiledLogTileCacheDao.class, TiledLogTileCacheDao_Impl.getRequiredConverters());
        map.put(SpacTransparencyReportDao.class, SpacTransparencyReportDao_Impl.getRequiredConverters());
        return map;
    }

    @Override // com.sec.spac.core.data.local.p075db.AppDatabase
    /* JADX INFO: renamed from: h */
    public final SpacTransparencyReportDao mo10077h() {
        SpacTransparencyReportDao_Impl spacTransparencyReportDao_Impl;
        if (this.f18845i != null) {
            return this.f18845i;
        }
        synchronized (this) {
            try {
                if (this.f18845i == null) {
                    this.f18845i = new SpacTransparencyReportDao_Impl(this);
                }
                spacTransparencyReportDao_Impl = this.f18845i;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return spacTransparencyReportDao_Impl;
    }

    @Override // com.sec.spac.core.data.local.p075db.AppDatabase
    /* JADX INFO: renamed from: i */
    public final TiledLogTileCacheDao mo10078i() {
        TiledLogTileCacheDao_Impl tiledLogTileCacheDao_Impl;
        if (this.f18844h != null) {
            return this.f18844h;
        }
        synchronized (this) {
            try {
                if (this.f18844h == null) {
                    this.f18844h = new TiledLogTileCacheDao_Impl(this);
                }
                tiledLogTileCacheDao_Impl = this.f18844h;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return tiledLogTileCacheDao_Impl;
    }

    @Override // com.sec.spac.core.data.local.p075db.AppDatabase
    /* JADX INFO: renamed from: j */
    public final TokenValidationPolicyDao mo10079j() {
        TokenValidationPolicyDao_Impl tokenValidationPolicyDao_Impl;
        if (this.f18843g != null) {
            return this.f18843g;
        }
        synchronized (this) {
            try {
                if (this.f18843g == null) {
                    this.f18843g = new TokenValidationPolicyDao_Impl(this);
                }
                tokenValidationPolicyDao_Impl = this.f18843g;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return tokenValidationPolicyDao_Impl;
    }
}
