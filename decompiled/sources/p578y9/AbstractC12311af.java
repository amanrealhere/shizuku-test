package p578y9;

import androidx.lifecycle.C0550m0;
import androidx.room.C0667o1;
import androidx.room.C0668p;
import androidx.room.C0674s;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p086d7.C3952j;
import p106dy.EnumC4052c;
import p131ey.AbstractC4374e1;
import p131ey.AbstractC4385i0;
import p131ey.C4372e;
import p131ey.InterfaceC4387j;
import p405qu.C8703g;
import p605z5.C13006i;

/* JADX INFO: renamed from: y9.af */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12311af {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final C13006i m21843a(RoomDatabase db2, String[] strArr, Function1 function1) {
        AbstractC6405j.m14278f(db2, "db");
        InvalidationTracker invalidationTracker = db2.getInvalidationTracker();
        String[] tables = (String[]) Arrays.copyOf(strArr, strArr.length);
        invalidationTracker.getClass();
        AbstractC6405j.m14278f(tables, "tables");
        C0667o1 c0667o1 = invalidationTracker.f3103c;
        Pair pairM2085g = c0667o1.m2085g(tables);
        String[] resolvedTableNames = (String[]) pairM2085g.f28131a;
        int[] tableIds = (int[]) pairM2085g.f28132b;
        AbstractC6405j.m14278f(resolvedTableNames, "resolvedTableNames");
        AbstractC6405j.m14278f(tableIds, "tableIds");
        InterfaceC4387j c3952j = new C3952j(new C0550m0((Object) c0667o1, (Object) tableIds, (Object) resolvedTableNames, (Continuation) (0 == true ? 1 : 0), 3));
        C0674s c0674s = invalidationTracker.f3109i;
        C0668p c0668p = c0674s != null ? new C0668p(c0674s.f3288h, resolvedTableNames, 0) : null;
        if (c0668p != null) {
            int i11 = AbstractC4385i0.f21810a;
            c3952j = new C4372e(AbstractC7329l.m15685b(new InterfaceC4387j[]{c3952j, c0668p}), C8703g.f36530a, -2, EnumC4052c.SUSPEND);
        }
        return new C13006i(AbstractC4374e1.m11840g(c3952j, -1), db2, function1);
    }
}
