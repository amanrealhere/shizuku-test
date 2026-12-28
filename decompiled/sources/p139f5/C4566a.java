package p139f5;

import android.net.Uri;
import android.os.Bundle;
import java.util.Objects;
import p084d5.AbstractC3927a;
import p146fc.C4725a;

/* JADX INFO: renamed from: f5.a */
/* JADX INFO: loaded from: classes.dex */
public final class C4566a {

    /* JADX INFO: renamed from: a */
    public final int f22462a;

    /* JADX INFO: renamed from: b */
    public C4607t0 f22463b;

    /* JADX INFO: renamed from: d */
    public final int f22465d;

    /* JADX INFO: renamed from: e */
    public Uri f22466e;

    /* JADX INFO: renamed from: i */
    public C4725a f22470i;

    /* JADX INFO: renamed from: f */
    public CharSequence f22467f = "";

    /* JADX INFO: renamed from: g */
    public Bundle f22468g = Bundle.EMPTY;

    /* JADX INFO: renamed from: c */
    public int f22464c = -1;

    /* JADX INFO: renamed from: h */
    public boolean f22469h = true;

    public C4566a(int i11, int i12) {
        this.f22462a = i11;
        this.f22465d = i12;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x008a  */
    /* JADX INFO: renamed from: a */
    public final C4569b m11997a() {
        int i11;
        int i12 = 1;
        boolean z9 = this.f22463b == null;
        int i13 = this.f22464c;
        if (!(z9 != (i13 == -1))) {
            throw new IllegalStateException("Exactly one of sessionCommand and playerCommand should be set");
        }
        if (this.f22470i == null) {
            String str = C4569b.f22484j;
            if (i13 != 1 && (i11 = this.f22462a) != 57399 && i11 != 57396) {
                if (i13 == 11 || i13 == 7) {
                    i12 = 2;
                } else {
                    i12 = 6;
                    if (i13 == 6 || i11 == 57413 || i11 == 57376 || i11 == 57410 || i11 == 57435 || i11 == 57433 || i11 == 1040473 || i11 == 57434) {
                        i12 = 2;
                    } else if (i13 == 12 || i13 == 9 || i13 == 8 || i11 == 57412 || i11 == 57375 || i11 == 63220 || i11 == 57432 || i11 == 57430 || i11 == 1040470 || i11 == 57431) {
                        i12 = 3;
                    }
                }
            }
            this.f22470i = new C4725a(new int[]{i12});
        }
        return new C4569b(this.f22463b, this.f22464c, this.f22462a, this.f22465d, this.f22466e, this.f22467f, this.f22468g, this.f22469h, this.f22470i);
    }

    /* JADX INFO: renamed from: b */
    public final void m11998b(Uri uri) {
        AbstractC3927a.m11351b("Only content or resource Uris are supported for CommandButton", Objects.equals(uri.getScheme(), "content") || Objects.equals(uri.getScheme(), "android.resource"));
        this.f22466e = uri;
    }

    /* JADX INFO: renamed from: c */
    public final void m11999c(C4607t0 c4607t0) {
        AbstractC3927a.m11351b("playerCommands is already set. Only one of sessionCommand and playerCommand should be set.", this.f22464c == -1);
        this.f22463b = c4607t0;
    }
}
