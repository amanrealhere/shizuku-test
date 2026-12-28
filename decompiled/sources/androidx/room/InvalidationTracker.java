package androidx.room;

import af.C0244b;
import android.content.Intent;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import p008a7.C0153r;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: loaded from: classes.dex */
public final class InvalidationTracker {

    /* JADX INFO: renamed from: a */
    public final RoomDatabase f3101a;

    /* JADX INFO: renamed from: b */
    public final String[] f3102b;

    /* JADX INFO: renamed from: c */
    public final C0667o1 f3103c;

    /* JADX INFO: renamed from: d */
    public final LinkedHashMap f3104d;

    /* JADX INFO: renamed from: e */
    public final ReentrantLock f3105e;

    /* JADX INFO: renamed from: f */
    public final C0244b f3106f;

    /* JADX INFO: renamed from: g */
    public final C0244b f3107g;

    /* JADX INFO: renamed from: h */
    public Intent f3108h;

    /* JADX INFO: renamed from: i */
    public C0674s f3109i;

    /* JADX INFO: renamed from: j */
    public final Object f3110j;

    public InvalidationTracker(RoomDatabase roomDatabase, HashMap map, HashMap map2, String... strArr) {
        this.f3101a = roomDatabase;
        this.f3102b = strArr;
        C0667o1 c0667o1 = new C0667o1(roomDatabase, map, map2, strArr, roomDatabase.getUseTempTrackingTable$room_runtime(), new C0656l(1, this, InvalidationTracker.class, "notifyInvalidatedObservers", "notifyInvalidatedObservers(Ljava/util/Set;)V", 0, 0));
        this.f3103c = c0667o1;
        this.f3104d = new LinkedHashMap();
        this.f3105e = new ReentrantLock();
        this.f3106f = new C0244b(this);
        this.f3107g = new C0244b(this);
        AbstractC6405j.m14277e(Collections.newSetFromMap(new IdentityHashMap()), "newSetFromMap(...)");
        this.f3110j = new Object();
        c0667o1.f3272k = new C0153r(3, this);
    }

    /* JADX INFO: renamed from: a */
    public final Object m2046a(AbstractC9534h abstractC9534h) {
        Object objM2084f = this.f3103c.m2084f(abstractC9534h);
        return objM2084f == EnumC9174a.COROUTINE_SUSPENDED ? objM2084f : Unit.f28134a;
    }
}
