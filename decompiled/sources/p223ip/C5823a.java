package p223ip;

import androidx.sqlite.p018db.SupportSQLiteDatabase;
import kotlin.jvm.internal.AbstractC6405j;
import p007a6.AbstractC0118a;

/* JADX INFO: renamed from: ip.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5823a extends AbstractC0118a {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f26331c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5823a(int i11, int i12, int i13) {
        super(i11, i12);
        this.f26331c = i13;
    }

    @Override // p007a6.AbstractC0118a
    /* JADX INFO: renamed from: b */
    public final void mo339b(SupportSQLiteDatabase db2) {
        switch (this.f26331c) {
            case 0:
                AbstractC6405j.m14278f(db2, "db");
                db2.execSQL("CREATE TABLE IF NOT EXISTS tlog_tile_cache (\n    tile_url TEXT NOT NULL,\n    tile_body BLOB NOT NULL,\n    last_used_epoch_ms INTEGER NOT NULL,\n    PRIMARY KEY(tile_url)\n)");
                db2.execSQL("CREATE INDEX IF NOT EXISTS index_tlog_tile_cache_last_used_epoch_ms\nON tlog_tile_cache(last_used_epoch_ms)");
                break;
            case 1:
                AbstractC6405j.m14278f(db2, "db");
                db2.execSQL("ALTER TABLE ott ADD COLUMN ltt_id INTEGER");
                db2.execSQL("UPDATE ott\nSET ltt_id = (\n    SELECT id FROM ltt ORDER BY id ASC LIMIT 1\n)\nWHERE ltt_id IS NULL");
                break;
            case 2:
                AbstractC6405j.m14278f(db2, "db");
                db2.execSQL("ALTER TABLE policy ADD COLUMN polling_interval_seconds INTEGER");
                break;
            case 3:
                AbstractC6405j.m14278f(db2, "db");
                db2.execSQL("CREATE TABLE IF NOT EXISTS spac_transparency_report_request_log (\n    request_id TEXT NOT NULL,\n    created_at_epoch_millis INTEGER NOT NULL,\n    completed_at_epoch_millis INTEGER,\n    operation TEXT NOT NULL,\n    workload_type TEXT NOT NULL,\n    model TEXT,\n    stream INTEGER NOT NULL,\n    execution_environment TEXT NOT NULL,\n    input_json TEXT NOT NULL,\n    inference_parameters_json TEXT NOT NULL,\n    status TEXT NOT NULL,\n    error_code INTEGER,\n    error_message TEXT,\n    attestations_json TEXT NOT NULL,\n    PRIMARY KEY(request_id)\n)");
                break;
            case 4:
                AbstractC6405j.m14278f(db2, "db");
                db2.execSQL("ALTER TABLE attestation ADD COLUMN reuse_count INTEGER NOT NULL DEFAULT 0");
                db2.execSQL("ALTER TABLE attestation ADD COLUMN first_used_at INTEGER");
                db2.execSQL("ALTER TABLE attestation ADD COLUMN last_used_at INTEGER");
                break;
            case 5:
                AbstractC6405j.m14278f(db2, "db");
                db2.execSQL("CREATE TABLE IF NOT EXISTS fpt (\n    fpt TEXT NOT NULL,\n    ttl_in_seconds INTEGER,\n    challenge_key_id TEXT NOT NULL,\n    fraud_nonce TEXT NOT NULL,\n    ltt_id INTEGER,\n    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    tokenValidationPolicyId TEXT,\n    expiresAtSeconds BLOB,\n    appId TEXT\n)");
                break;
            case 6:
                AbstractC6405j.m14278f(db2, "db");
                db2.execSQL("ALTER TABLE attestation ADD COLUMN checkpoint_digest TEXT");
                db2.execSQL("DELETE FROM attestation WHERE checkpoint_digest IS NULL");
                break;
            case 7:
                AbstractC6405j.m14278f(db2, "db");
                db2.execSQL("ALTER TABLE tokenValidationPolicy ADD COLUMN renewal_window_start_before_expiry_seconds INTEGER NOT NULL DEFAULT 0");
                db2.execSQL("ALTER TABLE tokenValidationPolicy ADD COLUMN renewal_window_end_before_expiry_seconds INTEGER NOT NULL DEFAULT 0");
                break;
            default:
                AbstractC6405j.m14278f(db2, "db");
                db2.execSQL("CREATE TABLE IF NOT EXISTS attestation_new (\n    node_id TEXT NOT NULL,\n    model TEXT NOT NULL,\n    bundle TEXT NOT NULL,\n    key_id TEXT NOT NULL,\n    expired_at INTEGER NOT NULL,\n    reuse_count INTEGER NOT NULL DEFAULT 0,\n    first_used_at INTEGER,\n    last_used_at INTEGER,\n    checkpoint_digest TEXT,\n    PRIMARY KEY(key_id, model)\n)");
                db2.execSQL("DROP TABLE attestation");
                db2.execSQL("ALTER TABLE attestation_new RENAME TO attestation");
                break;
        }
    }
}
