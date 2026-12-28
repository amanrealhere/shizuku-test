package p585yh;

import com.samsung.android.app.smartcapture.aiassist.model.datacollector.DataCollector;
import com.samsung.android.app.smartcapture.solution.model.OnScreenEntity;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.reflect.KClass;

/* JADX INFO: renamed from: yh.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C12807a implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f47379a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ KClass f47380b;

    public /* synthetic */ C12807a(KClass kClass, int i11) {
        this.f47379a = i11;
        this.f47380b = kClass;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zEquals;
        int i11 = this.f47379a;
        KClass kClass = this.f47380b;
        OnScreenEntity it = (OnScreenEntity) obj;
        switch (i11) {
            case 0:
                DataCollector.Companion companion = DataCollector.f12077d;
                AbstractC6405j.m14278f(it, "it");
                zEquals = AbstractC6416u.f28156a.mo14287b(it.getClass()).equals(kClass);
                break;
            default:
                DataCollector.Companion companion2 = DataCollector.f12077d;
                AbstractC6405j.m14278f(it, "it");
                zEquals = AbstractC6416u.f28156a.mo14287b(it.getClass()).equals(kClass);
                break;
        }
        return Boolean.valueOf(zEquals);
    }
}
