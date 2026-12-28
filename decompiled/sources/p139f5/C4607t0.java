package p139f5;

import ac.AbstractC0220f;
import ac.C0231q;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Objects;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import p084d5.AbstractC3927a;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: f5.t0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4607t0 {

    /* JADX INFO: renamed from: c */
    public static final C0231q f22684c = AbstractC0220f.m523v(40010);

    /* JADX INFO: renamed from: d */
    public static final C0231q f22685d = AbstractC0220f.m521r(Integer.valueOf(SQLiteDatabase.SQLITE_MAX_LIKE_PATTERN_LENGTH), 50001, 50002, 50003, 50004, 50005, 50006);

    /* JADX INFO: renamed from: e */
    public static final String f22686e;

    /* JADX INFO: renamed from: f */
    public static final String f22687f;

    /* JADX INFO: renamed from: g */
    public static final String f22688g;

    /* JADX INFO: renamed from: a */
    public final int f22689a;

    /* JADX INFO: renamed from: b */
    public final String f22690b;

    static {
        int i11 = AbstractC3933g.f20530a;
        f22686e = Integer.toString(0, 36);
        f22687f = Integer.toString(1, 36);
        f22688g = Integer.toString(2, 36);
    }

    public C4607t0(int i11) {
        AbstractC3927a.m11351b("commandCode shouldn't be COMMAND_CODE_CUSTOM", i11 != 0);
        this.f22689a = i11;
        this.f22690b = "";
        Bundle bundle = Bundle.EMPTY;
    }

    /* JADX INFO: renamed from: a */
    public static C4607t0 m12059a(Bundle bundle) {
        int i11 = bundle.getInt(f22686e, 0);
        if (i11 != 0) {
            return new C4607t0(i11);
        }
        String string = bundle.getString(f22687f);
        string.getClass();
        Bundle bundle2 = bundle.getBundle(f22688g);
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        return new C4607t0(bundle2, string);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C4607t0)) {
            return false;
        }
        C4607t0 c4607t0 = (C4607t0) obj;
        return this.f22689a == c4607t0.f22689a && TextUtils.equals(this.f22690b, c4607t0.f22690b);
    }

    public final int hashCode() {
        return Objects.hash(this.f22690b, Integer.valueOf(this.f22689a));
    }

    public C4607t0(Bundle bundle, String str) {
        this.f22689a = 0;
        str.getClass();
        this.f22690b = str;
        bundle.getClass();
        new Bundle(bundle);
    }
}
