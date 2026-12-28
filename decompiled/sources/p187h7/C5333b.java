package p187h7;

import androidx.room.AbstractC0638f;
import kotlin.jvm.internal.AbstractC6405j;
import p113e6.InterfaceC4197a;
import p522w9.AbstractC11121j1;
import p578y9.AbstractC12365df;
import p606z6.C13032e;
import p606z6.C13038h;

/* JADX INFO: renamed from: h7.b */
/* JADX INFO: loaded from: classes.dex */
public final class C5333b extends AbstractC0638f {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24720a;

    public /* synthetic */ C5333b(int i11) {
        this.f24720a = i11;
    }

    @Override // androidx.room.AbstractC0638f
    public final void bind(InterfaceC4197a statement, Object obj) {
        switch (this.f24720a) {
            case 0:
                C5332a c5332a = (C5332a) obj;
                AbstractC6405j.m14278f(statement, "statement");
                statement.mo2056u(1, c5332a.f24718a);
                statement.mo2056u(2, c5332a.f24719b);
                break;
            case 1:
                C5335d c5335d = (C5335d) obj;
                AbstractC6405j.m14278f(statement, "statement");
                statement.mo2056u(1, c5335d.f24723a);
                statement.bindLong(2, c5335d.f24724b.longValue());
                break;
            case 2:
                C5339h c5339h = (C5339h) obj;
                AbstractC6405j.m14278f(statement, "statement");
                statement.mo2056u(1, c5339h.f24731a);
                statement.bindLong(2, c5339h.f24732b);
                statement.bindLong(3, c5339h.f24733c);
                break;
            case 3:
                C5343l c5343l = (C5343l) obj;
                AbstractC6405j.m14278f(statement, "statement");
                statement.mo2056u(1, c5343l.f24741a);
                statement.mo2056u(2, c5343l.f24742b);
                break;
            case 4:
                C5345n c5345n = (C5345n) obj;
                AbstractC6405j.m14278f(statement, "statement");
                statement.mo2056u(1, c5345n.f24745a);
                C13038h c13038h = C13038h.f48185b;
                statement.bindBlob(2, AbstractC12365df.m21892c(c5345n.f24746b));
                break;
            case 5:
                C5349r c5349r = (C5349r) obj;
                AbstractC6405j.m14278f(statement, "statement");
                statement.mo2056u(1, c5349r.f24770a);
                statement.bindLong(2, AbstractC11121j1.m20425k(c5349r.f24771b));
                statement.mo2056u(3, c5349r.f24772c);
                statement.mo2056u(4, c5349r.f24773d);
                C13038h c13038h2 = C13038h.f48185b;
                statement.bindBlob(5, AbstractC12365df.m21892c(c5349r.f24774e));
                statement.bindBlob(6, AbstractC12365df.m21892c(c5349r.f24775f));
                statement.bindLong(7, c5349r.f24776g);
                statement.bindLong(8, c5349r.f24777h);
                statement.bindLong(9, c5349r.f24778i);
                statement.bindLong(10, c5349r.f24780k);
                statement.bindLong(11, AbstractC11121j1.m20415a(c5349r.f24781l));
                statement.bindLong(12, c5349r.f24782m);
                statement.bindLong(13, c5349r.f24783n);
                statement.bindLong(14, c5349r.f24784o);
                statement.bindLong(15, c5349r.f24785p);
                statement.bindLong(16, c5349r.f24786q ? 1L : 0L);
                statement.bindLong(17, AbstractC11121j1.m20423i(c5349r.f24787r));
                statement.bindLong(18, c5349r.f24788s);
                statement.bindLong(19, c5349r.f24789t);
                statement.bindLong(20, c5349r.f24790u);
                statement.bindLong(21, c5349r.f24791v);
                statement.bindLong(22, c5349r.f24792w);
                String str = c5349r.f24793x;
                if (str == null) {
                    statement.bindNull(23);
                } else {
                    statement.mo2056u(23, str);
                }
                Boolean bool = c5349r.f24794y;
                Integer numValueOf = bool != null ? Integer.valueOf(bool.booleanValue() ? 1 : 0) : null;
                if (numValueOf == null) {
                    statement.bindNull(24);
                } else {
                    statement.bindLong(24, numValueOf.intValue());
                }
                C13032e c13032e = c5349r.f24779j;
                statement.bindLong(25, AbstractC11121j1.m20422h(c13032e.f48163a));
                statement.bindBlob(26, AbstractC11121j1.m20417c(c13032e.f48164b));
                statement.bindLong(27, c13032e.f48165c ? 1L : 0L);
                statement.bindLong(28, c13032e.f48166d ? 1L : 0L);
                statement.bindLong(29, c13032e.f48167e ? 1L : 0L);
                statement.bindLong(30, c13032e.f48168f ? 1L : 0L);
                statement.bindLong(31, c13032e.f48169g);
                statement.bindLong(32, c13032e.f48170h);
                statement.bindBlob(33, AbstractC11121j1.m20424j(c13032e.f48171i));
                break;
            default:
                C5355x c5355x = (C5355x) obj;
                AbstractC6405j.m14278f(statement, "statement");
                statement.mo2056u(1, c5355x.f24806a);
                statement.mo2056u(2, c5355x.f24807b);
                break;
        }
    }

    @Override // androidx.room.AbstractC0638f
    public final String createQuery() {
        switch (this.f24720a) {
            case 0:
                return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
            case 1:
                return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
            case 2:
                return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
            case 3:
                return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
            case 4:
                return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
            case 5:
                return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`trace_tag`,`backoff_on_system_interruptions`,`required_network_type`,`required_network_request`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            default:
                return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }
    }
}
