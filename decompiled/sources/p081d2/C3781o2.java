package p081d2;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import kotlin.Unit;
import p106dy.C4061j;

/* JADX INFO: renamed from: d2.o2 */
/* JADX INFO: loaded from: classes.dex */
public final class C3781o2 extends ContentObserver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C4061j f20143a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3781o2(C4061j c4061j, Handler handler) {
        super(handler);
        this.f20143a = c4061j;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z9, Uri uri) {
        this.f20143a.mo11473c(Unit.f28134a);
    }
}
