package bf;

import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.sketchedit.SGEComponent;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: bf.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1130a implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4992a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ SGEComponent f4993b;

    public /* synthetic */ C1130a(SGEComponent sGEComponent, int i11) {
        this.f4992a = i11;
        this.f4993b = sGEComponent;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws IOException {
        Throwable it = (Throwable) obj;
        switch (this.f4992a) {
            case 0:
                AbstractC6405j.m14278f(it, "it");
                LoggerBase loggerBase = this.f4993b.f9485d;
                it.printStackTrace();
                StringBuilder sb2 = new StringBuilder("handleEvent error : ");
                Unit unit = Unit.f28134a;
                sb2.append(unit);
                loggerBase.m4852c(sb2.toString(), new Object[0]);
                return unit;
            default:
                AbstractC6405j.m14278f(it, "it");
                LoggerBase loggerBase2 = this.f4993b.f9485d;
                it.printStackTrace();
                StringBuilder sb3 = new StringBuilder("handleEvent error : ");
                Unit unit2 = Unit.f28134a;
                sb3.append(unit2);
                loggerBase2.m4852c(sb3.toString(), new Object[0]);
                return unit2;
        }
    }
}
