package androidx.work;

import aq.C0726b0;
import java.util.AbstractCollection;
import java.util.HashSet;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.coroutines.CoroutineContext;
import p499v8.C10725d;
import p606z6.C13038h;
import p606z6.C13042j;
import p606z6.InterfaceC13052o;

/* JADX INFO: loaded from: classes.dex */
public final class WorkerParameters {

    /* JADX INFO: renamed from: a */
    public final UUID f3443a;

    /* JADX INFO: renamed from: b */
    public final C13038h f3444b;

    /* JADX INFO: renamed from: c */
    public final HashSet f3445c;

    /* JADX INFO: renamed from: d */
    public final C10725d f3446d;

    /* JADX INFO: renamed from: e */
    public final int f3447e;

    /* JADX INFO: renamed from: f */
    public final Executor f3448f;

    /* JADX INFO: renamed from: g */
    public final CoroutineContext f3449g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC13052o f3450h;

    /* JADX INFO: renamed from: i */
    public final int f3451i;

    public WorkerParameters(UUID uuid, C13038h c13038h, AbstractCollection abstractCollection, C10725d c10725d, int i11, int i12, ExecutorService executorService, CoroutineContext coroutineContext, C0726b0 c0726b0, C13042j c13042j, InterfaceC13052o interfaceC13052o) {
        this.f3443a = uuid;
        this.f3444b = c13038h;
        this.f3445c = new HashSet(abstractCollection);
        this.f3446d = c10725d;
        this.f3447e = i11;
        this.f3451i = i12;
        this.f3448f = executorService;
        this.f3449g = coroutineContext;
        this.f3450h = interfaceC13052o;
    }
}
