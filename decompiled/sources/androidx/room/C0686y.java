package androidx.room;

import java.util.Set;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7325h0;
import mu.C7341x;
import p004a3.C0080h;

/* JADX INFO: renamed from: androidx.room.y */
/* JADX INFO: loaded from: classes.dex */
public final class C0686y {

    /* JADX INFO: renamed from: a */
    public final C0080h f3321a;

    /* JADX INFO: renamed from: b */
    public final int[] f3322b;

    /* JADX INFO: renamed from: c */
    public final String[] f3323c;

    /* JADX INFO: renamed from: d */
    public final Set f3324d;

    public C0686y(C0080h observer, int[] tableIds, String[] tableNames) {
        AbstractC6405j.m14278f(observer, "observer");
        AbstractC6405j.m14278f(tableIds, "tableIds");
        AbstractC6405j.m14278f(tableNames, "tableNames");
        this.f3321a = observer;
        this.f3322b = tableIds;
        this.f3323c = tableNames;
        if (tableIds.length != tableNames.length) {
            throw new IllegalStateException("Check failed.");
        }
        this.f3324d = !(tableNames.length == 0) ? AbstractC7325h0.m15659g(tableNames[0]) : C7341x.f30923a;
    }
}
