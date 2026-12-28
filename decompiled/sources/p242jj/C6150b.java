package p242jj;

import androidx.room.C0624a0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: jj.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6150b implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f27448a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Function1 f27449b;

    public /* synthetic */ C6150b(C0624a0 c0624a0, int i11) {
        this.f27448a = i11;
        this.f27449b = c0624a0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i11 = this.f27448a;
        Function1 function1 = this.f27449b;
        switch (i11) {
            case 0:
                function1.invoke(Boolean.FALSE);
                break;
            default:
                function1.invoke(Boolean.TRUE);
                break;
        }
        return Unit.f28134a;
    }
}
