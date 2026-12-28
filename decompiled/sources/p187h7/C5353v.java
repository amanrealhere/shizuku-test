package p187h7;

import androidx.room.AbstractC0635e;
import kotlin.jvm.internal.AbstractC6405j;
import p113e6.InterfaceC4197a;
import p522w9.AbstractC11121j1;
import p578y9.AbstractC12365df;
import p606z6.C13032e;
import p606z6.C13038h;

/* JADX INFO: renamed from: h7.v */
/* JADX INFO: loaded from: classes.dex */
public final class C5353v extends AbstractC0635e {
    @Override // androidx.room.AbstractC0635e
    public final void bind(InterfaceC4197a statement, Object obj) {
        C5349r c5349r = (C5349r) obj;
        AbstractC6405j.m14278f(statement, "statement");
        String str = c5349r.f24770a;
        statement.mo2056u(1, str);
        statement.bindLong(2, AbstractC11121j1.m20425k(c5349r.f24771b));
        statement.mo2056u(3, c5349r.f24772c);
        statement.mo2056u(4, c5349r.f24773d);
        C13038h c13038h = C13038h.f48185b;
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
        String str2 = c5349r.f24793x;
        if (str2 == null) {
            statement.bindNull(23);
        } else {
            statement.mo2056u(23, str2);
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
        statement.mo2056u(34, str);
    }

    @Override // androidx.room.AbstractC0635e
    public final String createQuery() {
        return "UPDATE OR ABORT `WorkSpec` SET `id` = ?,`state` = ?,`worker_class_name` = ?,`input_merger_class_name` = ?,`input` = ?,`output` = ?,`initial_delay` = ?,`interval_duration` = ?,`flex_duration` = ?,`run_attempt_count` = ?,`backoff_policy` = ?,`backoff_delay_duration` = ?,`last_enqueue_time` = ?,`minimum_retention_duration` = ?,`schedule_requested_at` = ?,`run_in_foreground` = ?,`out_of_quota_policy` = ?,`period_count` = ?,`generation` = ?,`next_schedule_time_override` = ?,`next_schedule_time_override_generation` = ?,`stop_reason` = ?,`trace_tag` = ?,`backoff_on_system_interruptions` = ?,`required_network_type` = ?,`required_network_request` = ?,`requires_charging` = ?,`requires_device_idle` = ?,`requires_battery_not_low` = ?,`requires_storage_not_low` = ?,`trigger_content_update_delay` = ?,`trigger_max_content_delay` = ?,`content_uri_triggers` = ? WHERE `id` = ?";
    }
}
