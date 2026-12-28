package p395qg;

import com.samsung.android.app.settings.developermenu.DeveloperMenuComponentKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p450t0.C9629d;
import p450t0.C9663o;

/* JADX INFO: renamed from: qg.n */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C8585n implements Function2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36233a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Function0 f36234b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Function1 f36235c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f36236d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f36237e;

    public /* synthetic */ C8585n(Function0 function0, Function1 function1, String str, int i11, int i12) {
        this.f36233a = i12;
        this.f36234b = function0;
        this.f36235c = function1;
        this.f36236d = str;
        this.f36237e = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i11 = this.f36233a;
        C9663o c9663o = (C9663o) obj;
        ((Integer) obj2).getClass();
        switch (i11) {
            case 0:
                DeveloperMenuComponentKt.m5530l(this.f36234b, this.f36235c, this.f36236d, c9663o, C9629d.m18758P(this.f36237e | 1));
                break;
            default:
                DeveloperMenuComponentKt.m5524f(this.f36234b, this.f36235c, this.f36236d, c9663o, C9629d.m18758P(this.f36237e | 1));
                break;
        }
        return Unit.f28134a;
    }
}
