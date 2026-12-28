package p008a7;

import androidx.room.AbstractC0675s0;
import androidx.room.C0673r0;
import androidx.room.RoomDatabase;
import androidx.sqlite.SQLiteConnection;
import androidx.work.impl.WorkDatabase_Impl;
import com.samsung.android.sdk.globalpostprocmgr.IGPPDBInterface;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import com.sec.spac.core.data.local.p075db.AppDatabase_Impl;
import com.sec.spac.core.domain.model.ProactiveRenewalPolicy;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p046c6.C1569i;
import p046c6.C1570j;
import p046c6.C1571k;
import p046c6.C1572l;
import p474u9.AbstractC10122g0;
import p474u9.AbstractC10184l7;
import p474u9.AbstractC10319z;

/* JADX INFO: renamed from: a7.y */
/* JADX INFO: loaded from: classes.dex */
public final class C0164y extends AbstractC0675s0 {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f467d = 0;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ RoomDatabase f468e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0164y(AppDatabase_Impl appDatabase_Impl) {
        super(10, "89c9727fa13f796630417d06f469df5a", "4aad9ad864049ad32c1897ebe18adf99");
        this.f468e = appDatabase_Impl;
    }

    /* JADX INFO: renamed from: h */
    private final void m390h(SQLiteConnection sQLiteConnection) {
    }

    /* JADX INFO: renamed from: i */
    private final void m391i(SQLiteConnection sQLiteConnection) {
    }

    /* JADX INFO: renamed from: j */
    private final C0673r0 m392j(SQLiteConnection connection) {
        AbstractC6405j.m14278f(connection, "connection");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("work_spec_id", new C1569i("work_spec_id", "TEXT", true, 1, null, 1));
        linkedHashMap.put("prerequisite_id", new C1569i("prerequisite_id", "TEXT", true, 2, null, 1));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new C1570j("WorkSpec", "CASCADE", "CASCADE", AbstractC7333p.m15779i("work_spec_id"), AbstractC7333p.m15779i("id")));
        linkedHashSet.add(new C1570j("WorkSpec", "CASCADE", "CASCADE", AbstractC7333p.m15779i("prerequisite_id"), AbstractC7333p.m15779i("id")));
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        linkedHashSet2.add(new C1571k("index_Dependency_work_spec_id", false, AbstractC7333p.m15779i("work_spec_id"), AbstractC7333p.m15779i("ASC")));
        linkedHashSet2.add(new C1571k("index_Dependency_prerequisite_id", false, AbstractC7333p.m15779i("prerequisite_id"), AbstractC7333p.m15779i("ASC")));
        C1572l c1572l = new C1572l("Dependency", linkedHashMap, linkedHashSet, linkedHashSet2);
        C1572l c1572lM19365a = AbstractC10122g0.m19365a("Dependency", connection);
        if (!c1572l.equals(c1572lM19365a)) {
            return new C0673r0(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + c1572l + "\n Found:\n" + c1572lM19365a);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("id", new C1569i("id", "TEXT", true, 1, null, 1));
        linkedHashMap2.put("state", new C1569i("state", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("worker_class_name", new C1569i("worker_class_name", "TEXT", true, 0, null, 1));
        linkedHashMap2.put("input_merger_class_name", new C1569i("input_merger_class_name", "TEXT", true, 0, null, 1));
        linkedHashMap2.put("input", new C1569i("input", "BLOB", true, 0, null, 1));
        linkedHashMap2.put("output", new C1569i("output", "BLOB", true, 0, null, 1));
        linkedHashMap2.put("initial_delay", new C1569i("initial_delay", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("interval_duration", new C1569i("interval_duration", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("flex_duration", new C1569i("flex_duration", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("run_attempt_count", new C1569i("run_attempt_count", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("backoff_policy", new C1569i("backoff_policy", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("backoff_delay_duration", new C1569i("backoff_delay_duration", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("last_enqueue_time", new C1569i("last_enqueue_time", "INTEGER", true, 0, "-1", 1));
        linkedHashMap2.put("minimum_retention_duration", new C1569i("minimum_retention_duration", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("schedule_requested_at", new C1569i("schedule_requested_at", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("run_in_foreground", new C1569i("run_in_foreground", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("out_of_quota_policy", new C1569i("out_of_quota_policy", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("period_count", new C1569i("period_count", "INTEGER", true, 0, "0", 1));
        linkedHashMap2.put("generation", new C1569i("generation", "INTEGER", true, 0, "0", 1));
        linkedHashMap2.put("next_schedule_time_override", new C1569i("next_schedule_time_override", "INTEGER", true, 0, "9223372036854775807", 1));
        linkedHashMap2.put("next_schedule_time_override_generation", new C1569i("next_schedule_time_override_generation", "INTEGER", true, 0, "0", 1));
        linkedHashMap2.put("stop_reason", new C1569i("stop_reason", "INTEGER", true, 0, "-256", 1));
        linkedHashMap2.put("trace_tag", new C1569i("trace_tag", "TEXT", false, 0, null, 1));
        linkedHashMap2.put("backoff_on_system_interruptions", new C1569i("backoff_on_system_interruptions", "INTEGER", false, 0, null, 1));
        linkedHashMap2.put("required_network_type", new C1569i("required_network_type", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("required_network_request", new C1569i("required_network_request", "BLOB", true, 0, "x''", 1));
        linkedHashMap2.put("requires_charging", new C1569i("requires_charging", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("requires_device_idle", new C1569i("requires_device_idle", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("requires_battery_not_low", new C1569i("requires_battery_not_low", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("requires_storage_not_low", new C1569i("requires_storage_not_low", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("trigger_content_update_delay", new C1569i("trigger_content_update_delay", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("trigger_max_content_delay", new C1569i("trigger_max_content_delay", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("content_uri_triggers", new C1569i("content_uri_triggers", "BLOB", true, 0, null, 1));
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        LinkedHashSet linkedHashSet4 = new LinkedHashSet();
        linkedHashSet4.add(new C1571k("index_WorkSpec_schedule_requested_at", false, AbstractC7333p.m15779i("schedule_requested_at"), AbstractC7333p.m15779i("ASC")));
        linkedHashSet4.add(new C1571k("index_WorkSpec_last_enqueue_time", false, AbstractC7333p.m15779i("last_enqueue_time"), AbstractC7333p.m15779i("ASC")));
        C1572l c1572l2 = new C1572l("WorkSpec", linkedHashMap2, linkedHashSet3, linkedHashSet4);
        C1572l c1572lM19365a2 = AbstractC10122g0.m19365a("WorkSpec", connection);
        if (!c1572l2.equals(c1572lM19365a2)) {
            return new C0673r0(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + c1572l2 + "\n Found:\n" + c1572lM19365a2);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put("tag", new C1569i("tag", "TEXT", true, 1, null, 1));
        linkedHashMap3.put("work_spec_id", new C1569i("work_spec_id", "TEXT", true, 2, null, 1));
        LinkedHashSet linkedHashSet5 = new LinkedHashSet();
        linkedHashSet5.add(new C1570j("WorkSpec", "CASCADE", "CASCADE", AbstractC7333p.m15779i("work_spec_id"), AbstractC7333p.m15779i("id")));
        LinkedHashSet linkedHashSet6 = new LinkedHashSet();
        linkedHashSet6.add(new C1571k("index_WorkTag_work_spec_id", false, AbstractC7333p.m15779i("work_spec_id"), AbstractC7333p.m15779i("ASC")));
        C1572l c1572l3 = new C1572l("WorkTag", linkedHashMap3, linkedHashSet5, linkedHashSet6);
        C1572l c1572lM19365a3 = AbstractC10122g0.m19365a("WorkTag", connection);
        if (!c1572l3.equals(c1572lM19365a3)) {
            return new C0673r0(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + c1572l3 + "\n Found:\n" + c1572lM19365a3);
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        linkedHashMap4.put("work_spec_id", new C1569i("work_spec_id", "TEXT", true, 1, null, 1));
        linkedHashMap4.put("generation", new C1569i("generation", "INTEGER", true, 2, "0", 1));
        linkedHashMap4.put("system_id", new C1569i("system_id", "INTEGER", true, 0, null, 1));
        LinkedHashSet linkedHashSet7 = new LinkedHashSet();
        linkedHashSet7.add(new C1570j("WorkSpec", "CASCADE", "CASCADE", AbstractC7333p.m15779i("work_spec_id"), AbstractC7333p.m15779i("id")));
        C1572l c1572l4 = new C1572l("SystemIdInfo", linkedHashMap4, linkedHashSet7, new LinkedHashSet());
        C1572l c1572lM19365a4 = AbstractC10122g0.m19365a("SystemIdInfo", connection);
        if (!c1572l4.equals(c1572lM19365a4)) {
            return new C0673r0(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + c1572l4 + "\n Found:\n" + c1572lM19365a4);
        }
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        linkedHashMap5.put("name", new C1569i("name", "TEXT", true, 1, null, 1));
        linkedHashMap5.put("work_spec_id", new C1569i("work_spec_id", "TEXT", true, 2, null, 1));
        LinkedHashSet linkedHashSet8 = new LinkedHashSet();
        linkedHashSet8.add(new C1570j("WorkSpec", "CASCADE", "CASCADE", AbstractC7333p.m15779i("work_spec_id"), AbstractC7333p.m15779i("id")));
        LinkedHashSet linkedHashSet9 = new LinkedHashSet();
        linkedHashSet9.add(new C1571k("index_WorkName_work_spec_id", false, AbstractC7333p.m15779i("work_spec_id"), AbstractC7333p.m15779i("ASC")));
        C1572l c1572l5 = new C1572l("WorkName", linkedHashMap5, linkedHashSet8, linkedHashSet9);
        C1572l c1572lM19365a5 = AbstractC10122g0.m19365a("WorkName", connection);
        if (!c1572l5.equals(c1572lM19365a5)) {
            return new C0673r0(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + c1572l5 + "\n Found:\n" + c1572lM19365a5);
        }
        LinkedHashMap linkedHashMap6 = new LinkedHashMap();
        linkedHashMap6.put("work_spec_id", new C1569i("work_spec_id", "TEXT", true, 1, null, 1));
        linkedHashMap6.put("progress", new C1569i("progress", "BLOB", true, 0, null, 1));
        LinkedHashSet linkedHashSet10 = new LinkedHashSet();
        linkedHashSet10.add(new C1570j("WorkSpec", "CASCADE", "CASCADE", AbstractC7333p.m15779i("work_spec_id"), AbstractC7333p.m15779i("id")));
        C1572l c1572l6 = new C1572l("WorkProgress", linkedHashMap6, linkedHashSet10, new LinkedHashSet());
        C1572l c1572lM19365a6 = AbstractC10122g0.m19365a("WorkProgress", connection);
        if (!c1572l6.equals(c1572lM19365a6)) {
            return new C0673r0(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + c1572l6 + "\n Found:\n" + c1572lM19365a6);
        }
        LinkedHashMap linkedHashMap7 = new LinkedHashMap();
        linkedHashMap7.put("key", new C1569i("key", "TEXT", true, 1, null, 1));
        linkedHashMap7.put("long_value", new C1569i("long_value", "INTEGER", false, 0, null, 1));
        C1572l c1572l7 = new C1572l("Preference", linkedHashMap7, new LinkedHashSet(), new LinkedHashSet());
        C1572l c1572lM19365a7 = AbstractC10122g0.m19365a("Preference", connection);
        if (c1572l7.equals(c1572lM19365a7)) {
            return new C0673r0(true, (String) null);
        }
        return new C0673r0(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + c1572l7 + "\n Found:\n" + c1572lM19365a7);
    }

    @Override // androidx.room.AbstractC0675s0
    /* JADX INFO: renamed from: a */
    public final void mo393a(SQLiteConnection connection) {
        switch (this.f467d) {
            case 0:
                AbstractC6405j.m14278f(connection, "connection");
                AbstractC10184l7.m19463a("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )", connection);
                AbstractC10184l7.m19463a("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)", connection);
                AbstractC10184l7.m19463a("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)", connection);
                AbstractC10184l7.m19463a("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL DEFAULT -1, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807, `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0, `stop_reason` INTEGER NOT NULL DEFAULT -256, `trace_tag` TEXT, `backoff_on_system_interruptions` INTEGER, `required_network_type` INTEGER NOT NULL, `required_network_request` BLOB NOT NULL DEFAULT x'', `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))", connection);
                AbstractC10184l7.m19463a("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)", connection);
                AbstractC10184l7.m19463a("CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)", connection);
                AbstractC10184l7.m19463a("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )", connection);
                AbstractC10184l7.m19463a("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)", connection);
                AbstractC10184l7.m19463a("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )", connection);
                AbstractC10184l7.m19463a("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )", connection);
                AbstractC10184l7.m19463a("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)", connection);
                AbstractC10184l7.m19463a("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )", connection);
                AbstractC10184l7.m19463a("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))", connection);
                AbstractC10184l7.m19463a("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)", connection);
                AbstractC10184l7.m19463a("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '08b926448d86528e697981ddd30459f7')", connection);
                break;
            default:
                AbstractC10184l7.m19463a("CREATE TABLE IF NOT EXISTS `attestation` (`node_id` TEXT NOT NULL, `model` TEXT NOT NULL, `bundle` TEXT NOT NULL, `key_id` TEXT NOT NULL, `expired_at` INTEGER NOT NULL, `reuse_count` INTEGER NOT NULL, `first_used_at` INTEGER, `last_used_at` INTEGER, `checkpoint_digest` TEXT, PRIMARY KEY(`key_id`, `model`))", connection);
                AbstractC10184l7.m19463a("CREATE TABLE IF NOT EXISTS `policy` (`service_name` TEXT NOT NULL, `endpoint_address` TEXT NOT NULL, `ohttp_gateway_endpoint` TEXT, `polling_interval_seconds` INTEGER, `policy_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", connection);
                AbstractC10184l7.m19463a("CREATE TABLE IF NOT EXISTS `keys` (`key_id` TEXT NOT NULL, `policy_id` INTEGER NOT NULL, `public_key` TEXT NOT NULL, `algorithm` TEXT NOT NULL, `not_before` INTEGER, PRIMARY KEY(`key_id`), FOREIGN KEY(`policy_id`) REFERENCES `policy`(`policy_id`) ON UPDATE NO ACTION ON DELETE CASCADE )", connection);
                AbstractC10184l7.m19463a("CREATE INDEX IF NOT EXISTS `idx_policy_id` ON `keys` (`policy_id`)", connection);
                AbstractC10184l7.m19463a("CREATE TABLE IF NOT EXISTS `ltt` (`ltt` TEXT NOT NULL, `ttl_in_seconds` INTEGER, `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `tokenValidationPolicyId` TEXT, `expiresAtSeconds` BLOB, `appId` TEXT)", connection);
                AbstractC10184l7.m19463a("CREATE TABLE IF NOT EXISTS `ott` (`ott` TEXT NOT NULL, `ott_salt` TEXT NOT NULL, `ttl_in_seconds` INTEGER, `ltt_id` INTEGER, `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `tokenValidationPolicyId` TEXT, `expiresAtSeconds` BLOB, `appId` TEXT)", connection);
                AbstractC10184l7.m19463a("CREATE TABLE IF NOT EXISTS `fpt` (`fpt` TEXT NOT NULL, `ttl_in_seconds` INTEGER, `challenge_key_id` TEXT NOT NULL, `fraud_nonce` TEXT NOT NULL, `ltt_id` INTEGER, `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `tokenValidationPolicyId` TEXT, `expiresAtSeconds` BLOB, `appId` TEXT)", connection);
                AbstractC10184l7.m19463a("CREATE TABLE IF NOT EXISTS `tokenValidationPolicy` (`token_name` TEXT NOT NULL, `token_validation_policy_id` TEXT NOT NULL, `validity_seconds` INTEGER NOT NULL, `window_size_seconds` INTEGER NOT NULL, `renewal_window_start_before_expiry_seconds` INTEGER NOT NULL DEFAULT 0, `renewal_window_end_before_expiry_seconds` INTEGER NOT NULL DEFAULT 0, PRIMARY KEY(`token_name`))", connection);
                AbstractC10184l7.m19463a("CREATE TABLE IF NOT EXISTS `tlog_tile_cache` (`tile_url` TEXT NOT NULL, `tile_body` BLOB NOT NULL, `last_used_epoch_ms` INTEGER NOT NULL, PRIMARY KEY(`tile_url`))", connection);
                AbstractC10184l7.m19463a("CREATE INDEX IF NOT EXISTS `index_tlog_tile_cache_last_used_epoch_ms` ON `tlog_tile_cache` (`last_used_epoch_ms`)", connection);
                AbstractC10184l7.m19463a("CREATE TABLE IF NOT EXISTS `spac_transparency_report_request_log` (`request_id` TEXT NOT NULL, `created_at_epoch_millis` INTEGER NOT NULL, `completed_at_epoch_millis` INTEGER, `operation` TEXT NOT NULL, `workload_type` TEXT NOT NULL, `model` TEXT, `stream` INTEGER NOT NULL, `execution_environment` TEXT NOT NULL, `input_json` TEXT NOT NULL, `inference_parameters_json` TEXT NOT NULL, `status` TEXT NOT NULL, `error_code` INTEGER, `error_message` TEXT, `attestations_json` TEXT NOT NULL, PRIMARY KEY(`request_id`))", connection);
                AbstractC10184l7.m19463a("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)", connection);
                AbstractC10184l7.m19463a("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '89c9727fa13f796630417d06f469df5a')", connection);
                break;
        }
    }

    @Override // androidx.room.AbstractC0675s0
    /* JADX INFO: renamed from: b */
    public final void mo394b(SQLiteConnection connection) {
        switch (this.f467d) {
            case 0:
                AbstractC6405j.m14278f(connection, "connection");
                AbstractC10184l7.m19463a("DROP TABLE IF EXISTS `Dependency`", connection);
                AbstractC10184l7.m19463a("DROP TABLE IF EXISTS `WorkSpec`", connection);
                AbstractC10184l7.m19463a("DROP TABLE IF EXISTS `WorkTag`", connection);
                AbstractC10184l7.m19463a("DROP TABLE IF EXISTS `SystemIdInfo`", connection);
                AbstractC10184l7.m19463a("DROP TABLE IF EXISTS `WorkName`", connection);
                AbstractC10184l7.m19463a("DROP TABLE IF EXISTS `WorkProgress`", connection);
                AbstractC10184l7.m19463a("DROP TABLE IF EXISTS `Preference`", connection);
                break;
            default:
                AbstractC10184l7.m19463a("DROP TABLE IF EXISTS `attestation`", connection);
                AbstractC10184l7.m19463a("DROP TABLE IF EXISTS `policy`", connection);
                AbstractC10184l7.m19463a("DROP TABLE IF EXISTS `keys`", connection);
                AbstractC10184l7.m19463a("DROP TABLE IF EXISTS `ltt`", connection);
                AbstractC10184l7.m19463a("DROP TABLE IF EXISTS `ott`", connection);
                AbstractC10184l7.m19463a("DROP TABLE IF EXISTS `fpt`", connection);
                AbstractC10184l7.m19463a("DROP TABLE IF EXISTS `tokenValidationPolicy`", connection);
                AbstractC10184l7.m19463a("DROP TABLE IF EXISTS `tlog_tile_cache`", connection);
                AbstractC10184l7.m19463a("DROP TABLE IF EXISTS `spac_transparency_report_request_log`", connection);
                break;
        }
    }

    @Override // androidx.room.AbstractC0675s0
    /* JADX INFO: renamed from: c */
    public final void mo395c(SQLiteConnection connection) {
        switch (this.f467d) {
            case 0:
                AbstractC6405j.m14278f(connection, "connection");
                break;
        }
    }

    @Override // androidx.room.AbstractC0675s0
    /* JADX INFO: renamed from: d */
    public final void mo396d(SQLiteConnection connection) {
        switch (this.f467d) {
            case 0:
                AbstractC6405j.m14278f(connection, "connection");
                AbstractC10184l7.m19463a("PRAGMA foreign_keys = ON", connection);
                ((WorkDatabase_Impl) this.f468e).internalInitInvalidationTracker(connection);
                break;
            default:
                AbstractC10184l7.m19463a("PRAGMA foreign_keys = ON", connection);
                ((AppDatabase_Impl) this.f468e).internalInitInvalidationTracker(connection);
                break;
        }
    }

    @Override // androidx.room.AbstractC0675s0
    /* JADX INFO: renamed from: e */
    public final void mo397e(SQLiteConnection connection) {
        switch (this.f467d) {
            case 0:
                AbstractC6405j.m14278f(connection, "connection");
                break;
        }
    }

    @Override // androidx.room.AbstractC0675s0
    /* JADX INFO: renamed from: f */
    public final void mo398f(SQLiteConnection connection) {
        switch (this.f467d) {
            case 0:
                AbstractC6405j.m14278f(connection, "connection");
                AbstractC10319z.m19573a(connection);
                break;
            default:
                AbstractC10319z.m19573a(connection);
                break;
        }
    }

    @Override // androidx.room.AbstractC0675s0
    /* JADX INFO: renamed from: g */
    public final C0673r0 mo399g(SQLiteConnection sQLiteConnection) {
        switch (this.f467d) {
            case 0:
                return m392j(sQLiteConnection);
            default:
                HashMap map = new HashMap(9);
                map.put("node_id", new C1569i("node_id", "TEXT", true, 0, null, 1));
                map.put("model", new C1569i("model", "TEXT", true, 2, null, 1));
                map.put("bundle", new C1569i("bundle", "TEXT", true, 0, null, 1));
                map.put("key_id", new C1569i("key_id", "TEXT", true, 1, null, 1));
                map.put("expired_at", new C1569i("expired_at", "INTEGER", true, 0, null, 1));
                map.put("reuse_count", new C1569i("reuse_count", "INTEGER", true, 0, null, 1));
                map.put("first_used_at", new C1569i("first_used_at", "INTEGER", false, 0, null, 1));
                map.put("last_used_at", new C1569i("last_used_at", "INTEGER", false, 0, null, 1));
                map.put("checkpoint_digest", new C1569i("checkpoint_digest", "TEXT", false, 0, null, 1));
                C1572l c1572l = new C1572l("attestation", map, new HashSet(0), new HashSet(0));
                C1572l c1572lM19365a = AbstractC10122g0.m19365a("attestation", sQLiteConnection);
                if (!c1572l.equals(c1572lM19365a)) {
                    return new C0673r0(false, "attestation(com.sec.spac.core.data.local.db.model.AttestationModel).\n Expected:\n" + c1572l + "\n Found:\n" + c1572lM19365a);
                }
                HashMap map2 = new HashMap(5);
                map2.put("service_name", new C1569i("service_name", "TEXT", true, 0, null, 1));
                map2.put("endpoint_address", new C1569i("endpoint_address", "TEXT", true, 0, null, 1));
                map2.put("ohttp_gateway_endpoint", new C1569i("ohttp_gateway_endpoint", "TEXT", false, 0, null, 1));
                map2.put("polling_interval_seconds", new C1569i("polling_interval_seconds", "INTEGER", false, 0, null, 1));
                map2.put("policy_id", new C1569i("policy_id", "INTEGER", true, 1, null, 1));
                C1572l c1572l2 = new C1572l("policy", map2, new HashSet(0), new HashSet(0));
                C1572l c1572lM19365a2 = AbstractC10122g0.m19365a("policy", sQLiteConnection);
                if (!c1572l2.equals(c1572lM19365a2)) {
                    return new C0673r0(false, "policy(com.sec.spac.core.data.local.db.model.PolicyModel).\n Expected:\n" + c1572l2 + "\n Found:\n" + c1572lM19365a2);
                }
                HashMap map3 = new HashMap(5);
                map3.put("key_id", new C1569i("key_id", "TEXT", true, 1, null, 1));
                map3.put("policy_id", new C1569i("policy_id", "INTEGER", true, 0, null, 1));
                map3.put("public_key", new C1569i("public_key", "TEXT", true, 0, null, 1));
                map3.put("algorithm", new C1569i("algorithm", "TEXT", true, 0, null, 1));
                map3.put("not_before", new C1569i("not_before", "INTEGER", false, 0, null, 1));
                HashSet hashSet = new HashSet(1);
                hashSet.add(new C1570j("policy", "CASCADE", "NO ACTION", Arrays.asList("policy_id"), Arrays.asList("policy_id")));
                HashSet hashSet2 = new HashSet(1);
                hashSet2.add(new C1571k("idx_policy_id", false, Arrays.asList("policy_id"), Arrays.asList("ASC")));
                C1572l c1572l3 = new C1572l("keys", map3, hashSet, hashSet2);
                C1572l c1572lM19365a3 = AbstractC10122g0.m19365a("keys", sQLiteConnection);
                if (!c1572l3.equals(c1572lM19365a3)) {
                    return new C0673r0(false, "keys(com.sec.spac.core.data.local.db.model.KeyModel).\n Expected:\n" + c1572l3 + "\n Found:\n" + c1572lM19365a3);
                }
                HashMap map4 = new HashMap(6);
                map4.put(ProactiveRenewalPolicy.TOKEN_LTT, new C1569i(ProactiveRenewalPolicy.TOKEN_LTT, "TEXT", true, 0, null, 1));
                map4.put("ttl_in_seconds", new C1569i("ttl_in_seconds", "INTEGER", false, 0, null, 1));
                map4.put("id", new C1569i("id", "INTEGER", true, 1, null, 1));
                map4.put("tokenValidationPolicyId", new C1569i("tokenValidationPolicyId", "TEXT", false, 0, null, 1));
                map4.put("expiresAtSeconds", new C1569i("expiresAtSeconds", "BLOB", false, 0, null, 1));
                map4.put("appId", new C1569i("appId", "TEXT", false, 0, null, 1));
                C1572l c1572l4 = new C1572l(ProactiveRenewalPolicy.TOKEN_LTT, map4, new HashSet(0), new HashSet(0));
                C1572l c1572lM19365a4 = AbstractC10122g0.m19365a(ProactiveRenewalPolicy.TOKEN_LTT, sQLiteConnection);
                if (!c1572l4.equals(c1572lM19365a4)) {
                    return new C0673r0(false, "ltt(com.sec.spac.core.data.local.db.model.LTTModel).\n Expected:\n" + c1572l4 + "\n Found:\n" + c1572lM19365a4);
                }
                HashMap map5 = new HashMap(8);
                map5.put(ProactiveRenewalPolicy.TOKEN_OTT, new C1569i(ProactiveRenewalPolicy.TOKEN_OTT, "TEXT", true, 0, null, 1));
                map5.put("ott_salt", new C1569i("ott_salt", "TEXT", true, 0, null, 1));
                map5.put("ttl_in_seconds", new C1569i("ttl_in_seconds", "INTEGER", false, 0, null, 1));
                map5.put("ltt_id", new C1569i("ltt_id", "INTEGER", false, 0, null, 1));
                map5.put("id", new C1569i("id", "INTEGER", true, 1, null, 1));
                map5.put("tokenValidationPolicyId", new C1569i("tokenValidationPolicyId", "TEXT", false, 0, null, 1));
                map5.put("expiresAtSeconds", new C1569i("expiresAtSeconds", "BLOB", false, 0, null, 1));
                map5.put("appId", new C1569i("appId", "TEXT", false, 0, null, 1));
                C1572l c1572l5 = new C1572l(ProactiveRenewalPolicy.TOKEN_OTT, map5, new HashSet(0), new HashSet(0));
                C1572l c1572lM19365a5 = AbstractC10122g0.m19365a(ProactiveRenewalPolicy.TOKEN_OTT, sQLiteConnection);
                if (!c1572l5.equals(c1572lM19365a5)) {
                    return new C0673r0(false, "ott(com.sec.spac.core.data.local.db.model.OTTModel).\n Expected:\n" + c1572l5 + "\n Found:\n" + c1572lM19365a5);
                }
                HashMap map6 = new HashMap(9);
                map6.put(ProactiveRenewalPolicy.TOKEN_FPT, new C1569i(ProactiveRenewalPolicy.TOKEN_FPT, "TEXT", true, 0, null, 1));
                map6.put("ttl_in_seconds", new C1569i("ttl_in_seconds", "INTEGER", false, 0, null, 1));
                map6.put("challenge_key_id", new C1569i("challenge_key_id", "TEXT", true, 0, null, 1));
                map6.put("fraud_nonce", new C1569i("fraud_nonce", "TEXT", true, 0, null, 1));
                map6.put("ltt_id", new C1569i("ltt_id", "INTEGER", false, 0, null, 1));
                map6.put("id", new C1569i("id", "INTEGER", true, 1, null, 1));
                map6.put("tokenValidationPolicyId", new C1569i("tokenValidationPolicyId", "TEXT", false, 0, null, 1));
                map6.put("expiresAtSeconds", new C1569i("expiresAtSeconds", "BLOB", false, 0, null, 1));
                map6.put("appId", new C1569i("appId", "TEXT", false, 0, null, 1));
                C1572l c1572l6 = new C1572l(ProactiveRenewalPolicy.TOKEN_FPT, map6, new HashSet(0), new HashSet(0));
                C1572l c1572lM19365a6 = AbstractC10122g0.m19365a(ProactiveRenewalPolicy.TOKEN_FPT, sQLiteConnection);
                if (!c1572l6.equals(c1572lM19365a6)) {
                    return new C0673r0(false, "fpt(com.sec.spac.core.data.local.db.model.FPTModel).\n Expected:\n" + c1572l6 + "\n Found:\n" + c1572lM19365a6);
                }
                HashMap map7 = new HashMap(6);
                map7.put("token_name", new C1569i("token_name", "TEXT", true, 1, null, 1));
                map7.put("token_validation_policy_id", new C1569i("token_validation_policy_id", "TEXT", true, 0, null, 1));
                map7.put("validity_seconds", new C1569i("validity_seconds", "INTEGER", true, 0, null, 1));
                map7.put("window_size_seconds", new C1569i("window_size_seconds", "INTEGER", true, 0, null, 1));
                map7.put("renewal_window_start_before_expiry_seconds", new C1569i("renewal_window_start_before_expiry_seconds", "INTEGER", true, 0, "0", 1));
                map7.put("renewal_window_end_before_expiry_seconds", new C1569i("renewal_window_end_before_expiry_seconds", "INTEGER", true, 0, "0", 1));
                C1572l c1572l7 = new C1572l("tokenValidationPolicy", map7, new HashSet(0), new HashSet(0));
                C1572l c1572lM19365a7 = AbstractC10122g0.m19365a("tokenValidationPolicy", sQLiteConnection);
                if (!c1572l7.equals(c1572lM19365a7)) {
                    return new C0673r0(false, "tokenValidationPolicy(com.sec.spac.core.data.local.db.model.TokenValidationPolicyModel).\n Expected:\n" + c1572l7 + "\n Found:\n" + c1572lM19365a7);
                }
                HashMap map8 = new HashMap(3);
                map8.put("tile_url", new C1569i("tile_url", "TEXT", true, 1, null, 1));
                map8.put("tile_body", new C1569i("tile_body", "BLOB", true, 0, null, 1));
                map8.put("last_used_epoch_ms", new C1569i("last_used_epoch_ms", "INTEGER", true, 0, null, 1));
                HashSet hashSet3 = new HashSet(0);
                HashSet hashSet4 = new HashSet(1);
                hashSet4.add(new C1571k("index_tlog_tile_cache_last_used_epoch_ms", false, Arrays.asList("last_used_epoch_ms"), Arrays.asList("ASC")));
                C1572l c1572l8 = new C1572l("tlog_tile_cache", map8, hashSet3, hashSet4);
                C1572l c1572lM19365a8 = AbstractC10122g0.m19365a("tlog_tile_cache", sQLiteConnection);
                if (!c1572l8.equals(c1572lM19365a8)) {
                    return new C0673r0(false, "tlog_tile_cache(com.sec.spac.core.data.local.db.model.TiledLogTileCacheModel).\n Expected:\n" + c1572l8 + "\n Found:\n" + c1572lM19365a8);
                }
                HashMap map9 = new HashMap(14);
                map9.put(IParameterKey.REQUEST_ID, new C1569i(IParameterKey.REQUEST_ID, "TEXT", true, 1, null, 1));
                map9.put("created_at_epoch_millis", new C1569i("created_at_epoch_millis", "INTEGER", true, 0, null, 1));
                map9.put("completed_at_epoch_millis", new C1569i("completed_at_epoch_millis", "INTEGER", false, 0, null, 1));
                map9.put("operation", new C1569i("operation", "TEXT", true, 0, null, 1));
                map9.put("workload_type", new C1569i("workload_type", "TEXT", true, 0, null, 1));
                map9.put("model", new C1569i("model", "TEXT", false, 0, null, 1));
                map9.put("stream", new C1569i("stream", "INTEGER", true, 0, null, 1));
                map9.put("execution_environment", new C1569i("execution_environment", "TEXT", true, 0, null, 1));
                map9.put("input_json", new C1569i("input_json", "TEXT", true, 0, null, 1));
                map9.put("inference_parameters_json", new C1569i("inference_parameters_json", "TEXT", true, 0, null, 1));
                map9.put(IGPPDBInterface.IRequestQueue.FIELD_REQUEST_STATUS, new C1569i(IGPPDBInterface.IRequestQueue.FIELD_REQUEST_STATUS, "TEXT", true, 0, null, 1));
                map9.put("error_code", new C1569i("error_code", "INTEGER", false, 0, null, 1));
                map9.put("error_message", new C1569i("error_message", "TEXT", false, 0, null, 1));
                map9.put("attestations_json", new C1569i("attestations_json", "TEXT", true, 0, null, 1));
                C1572l c1572l9 = new C1572l("spac_transparency_report_request_log", map9, new HashSet(0), new HashSet(0));
                C1572l c1572lM19365a9 = AbstractC10122g0.m19365a("spac_transparency_report_request_log", sQLiteConnection);
                if (c1572l9.equals(c1572lM19365a9)) {
                    return new C0673r0(true, (String) null);
                }
                return new C0673r0(false, "spac_transparency_report_request_log(com.sec.spac.core.data.local.db.model.SpacTransparencyReportLogModel).\n Expected:\n" + c1572l9 + "\n Found:\n" + c1572lM19365a9);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0164y(WorkDatabase_Impl workDatabase_Impl) {
        super(24, "08b926448d86528e697981ddd30459f7", "149fd8ad55885d3fe3549a37a0163243");
        this.f468e = workDatabase_Impl;
    }
}
