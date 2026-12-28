package ar;

import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p233j4.C6043b0;

/* JADX INFO: renamed from: ar.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0757a implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3675a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ File f3676b;

    public /* synthetic */ C0757a(File file, int i11) {
        this.f3675a = i11;
        this.f3676b = file;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i11 = this.f3675a;
        File file = this.f3676b;
        switch (i11) {
            case 0:
                return file;
            default:
                synchronized (C6043b0.f26991e) {
                    C6043b0.f26990d.remove(file.getAbsolutePath());
                }
                return Unit.f28134a;
        }
    }
}
