package p559xq;

import android.content.Context;
import android.content.SharedPreferences;
import com.samsung.android.ocr.AbstractC2834b;
import com.sec.spac.core.infra.storage.C3405b;
import com.sec.spac.core.infra.storage.C3409f;
import com.sec.spac.core.infra.storage.C3413j;
import com.sec.spac.core.infra.storage.C3417n;
import gd.C5130a;
import java.time.Duration;
import java.util.List;
import java.util.UUID;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6866o;
import mu.AbstractC7333p;
import p008a7.C0154r0;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p035bp.C1184a;
import p035bp.C1186c;
import p035bp.C1187d;
import p035bp.C1188e;
import p035bp.C1189f;
import p035bp.EnumC1185b;
import p099dq.AbstractC4012c;
import p187h7.C5351t;
import p233j4.C6078q0;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p457t9.C9781v;
import p522w9.AbstractC11248pe;
import p566xx.AbstractC12165o;
import p610zc.C13107k;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: xq.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C12077q {

    /* JADX INFO: renamed from: e */
    public static final C9781v f45972e = new C9781v();

    /* JADX INFO: renamed from: f */
    public static final Object f45973f = new Object();

    /* JADX INFO: renamed from: g */
    public static volatile String f45974g;

    /* JADX INFO: renamed from: a */
    public final Context f45975a;

    /* JADX INFO: renamed from: b */
    public final C3417n f45976b;

    /* JADX INFO: renamed from: c */
    public final C13107k f45977c;

    /* JADX INFO: renamed from: d */
    public final C6866o f45978d;

    public C12077q(Context context, C3417n preferences) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(preferences, "preferences");
        this.f45975a = context;
        this.f45976b = preferences;
        this.f45977c = new C13107k();
        AbstractC0878d0.m2345C(preferences.f19132i, null, null, new C3413j(preferences, null, 1), 3);
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.sec.spac.user.preferences", 0);
        if ((sharedPreferences.contains("dummy_sak_root_certificate") || sharedPreferences.contains("dummy_sak_intermediate_certificate") || sharedPreferences.contains("dummy_sak_intermediate_private_key")) && !sharedPreferences.edit().remove("dummy_sak_root_certificate").remove("dummy_sak_intermediate_certificate").remove("dummy_sak_intermediate_private_key").commit()) {
            AbstractC4012c.m11454f("UserManager", "Failed to purge legacy plaintext dummy SAK credentials", null);
        }
        this.f45978d = AbstractC11248pe.m20529b(new C6078q0(22, this));
    }

    /* JADX INFO: renamed from: a */
    public final String m21509a() {
        if (f45974g == null) {
            synchronized (f45973f) {
                if (f45974g == null) {
                    f45974g = this.f45976b.m10396e("app_id", "");
                }
            }
        }
        String str = f45974g;
        return str == null ? "" : str;
    }

    /* JADX INFO: renamed from: b */
    public final Object m21510b(String str, AbstractC9529c abstractC9529c) {
        Unit unit;
        synchronized (f45973f) {
            f45974g = str;
            unit = Unit.f28134a;
        }
        Object objM10394c = this.f45976b.m10394c(new C5351t(str, 12), abstractC9529c);
        return objM10394c == EnumC9174a.COROUTINE_SUSPENDED ? objM10394c : unit;
    }

    /* JADX INFO: renamed from: c */
    public final String m21511c() throws Throwable {
        C3417n c3417n = this.f45976b;
        Continuation continuation = null;
        String strM10396e = c3417n.m10396e("app_instance_id", null);
        if (strM10396e != null) {
            return strM10396e;
        }
        String string = UUID.randomUUID().toString();
        c3417n.m10403l();
        C3409f c3409f = new C3409f();
        c3409f.m10390c("app_instance_id", string);
        c3417n.m10397f(c3409f);
        c3417n.m10400i("edit(commit=true)");
        C6237f c6237f = AbstractC0899k0.f3948a;
        AbstractC0878d0.m2349G(ExecutorC6236e.f27668c, new C0154r0(c3417n, continuation, 5));
        return string;
    }

    /* JADX INFO: renamed from: d */
    public final List m21512d(String str) {
        try {
            return (List) this.f45977c.m22572e(str, new C5130a<List<? extends String>>() { // from class: com.sec.spac.internal.d$c
            }.getType());
        } catch (Exception e2) {
            AbstractC4012c.m11454f("UserManager", "Falling back to legacy persisted policy endpoint: " + e2.getMessage(), null);
            if (AbstractC12165o.m21648C(str)) {
                str = null;
            }
            if (str != null) {
                return AbstractC7333p.m15779i(str);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public final Long m21513e() {
        C3417n c3417n = this.f45976b;
        c3417n.m10403l();
        if (c3417n.f19131h.containsKey("last_policy_fetched_at")) {
            return Long.valueOf(c3417n.m10392a(0L, "last_policy_fetched_at"));
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final C1187d m21514f() {
        String strM10396e;
        String strM10396e2;
        List listM21512d;
        EnumC1185b value;
        List list;
        List list2;
        C3417n c3417n = this.f45976b;
        String strM10396e3 = c3417n.m10396e("app_name", null);
        if (strM10396e3 == null || (strM10396e = c3417n.m10396e("app_id", null)) == null || (strM10396e2 = c3417n.m10396e("policy_endpoint", null)) == null || (listM21512d = m21512d(strM10396e2)) == null) {
            return null;
        }
        String strM10396e4 = c3417n.m10396e("log_level", "ERROR");
        try {
            AbstractC6405j.m14275c(strM10396e4);
            value = EnumC1185b.valueOf(strM10396e4);
        } catch (Exception unused) {
            value = EnumC1185b.ERROR;
        }
        C1186c c1186c = new C1186c();
        c1186c.f5043d = EnumC1185b.ERROR;
        c1186c.f5044e = new C1188e(null, null, null, null);
        c1186c.f5045f = new C1184a();
        c1186c.f5047h = new C1189f(100, 0L, false);
        c1186c.f5040a = strM10396e3;
        c1186c.f5041b = strM10396e;
        c1186c.f5042c = listM21512d;
        c1186c.f5046g = true;
        AbstractC6405j.m14278f(value, "value");
        c1186c.f5043d = value;
        String strM10396e5 = c3417n.m10396e("models", null);
        if (strM10396e5 != null) {
            try {
                list = (List) this.f45977c.m22572e(strM10396e5, new C5130a<List<? extends String>>() { // from class: com.sec.spac.internal.d$b
                }.getType());
            } catch (Exception e2) {
                AbstractC2834b.m8480A("Failed to parse persisted models JSON: ", e2.getMessage(), "UserManager", null);
                list = null;
            }
            list2 = list;
        } else {
            list2 = null;
        }
        if (list2 != null && !list2.isEmpty()) {
            c1186c.f5048i = list2;
        }
        c3417n.m10403l();
        Duration durationOfSeconds = c3417n.f19131h.containsKey("timeout_connect") ? Duration.ofSeconds(c3417n.m10392a(60L, "timeout_connect")) : null;
        c3417n.m10403l();
        Duration durationOfSeconds2 = c3417n.f19131h.containsKey("timeout_read") ? Duration.ofSeconds(c3417n.m10392a(600L, "timeout_read")) : null;
        c3417n.m10403l();
        Duration durationOfSeconds3 = c3417n.f19131h.containsKey("timeout_write") ? Duration.ofSeconds(c3417n.m10392a(300L, "timeout_write")) : null;
        c3417n.m10403l();
        c1186c.f5044e = new C1188e(durationOfSeconds, durationOfSeconds2, durationOfSeconds3, c3417n.f19131h.containsKey("timeout_request") ? Duration.ofSeconds(c3417n.m10392a(600L, "timeout_request")) : null);
        C3405b c3405b = (C3405b) this.f45978d.getValue();
        synchronized (c3405b.f19080b) {
            c3405b.m10382a();
        }
        try {
            return c1186c.m2862a();
        } catch (IllegalStateException e11) {
            AbstractC2834b.m8480A("Failed to restore persisted SPAC config: ", e11.getMessage(), "UserManager", null);
            return null;
        }
    }
}
