package p005a4;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: a4.g */
/* JADX INFO: loaded from: classes.dex */
public final class CallableC0095g implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f253a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f254b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Context f255c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f256d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f257e;

    public /* synthetic */ CallableC0095g(String str, Context context, Object obj, int i11, int i12) {
        this.f253a = i12;
        this.f254b = str;
        this.f255c = context;
        this.f257e = obj;
        this.f256d = i11;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f253a) {
            case 0:
                return AbstractC0098j.m304b(this.f254b, this.f255c, List.of((C0094f) this.f257e), this.f256d);
            default:
                try {
                    return AbstractC0098j.m304b(this.f254b, this.f255c, (ArrayList) this.f257e, this.f256d);
                } catch (Throwable unused) {
                    return new C0097i(-3);
                }
        }
    }
}
