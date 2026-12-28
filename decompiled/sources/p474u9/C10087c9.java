package p474u9;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.ocr.service.OCRServiceConstant;
import java.lang.reflect.InvocationTargetException;
import p306m8.C7238b;
import p319n8.C7514b;
import p522w9.C10967ah;
import p545x9.C11844pa;
import p578y9.C12545ng;
import p581yc.InterfaceC12799a;
import sc.C9444k;

/* JADX INFO: renamed from: u9.c9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C10087c9 implements InterfaceC12799a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f41140a;

    /* JADX INFO: renamed from: b */
    public final Object f41141b;

    public /* synthetic */ C10087c9(int i11, Object obj) {
        this.f41140a = i11;
        this.f41141b = obj;
    }

    @Override // p581yc.InterfaceC12799a
    public final Object get() {
        switch (this.f41140a) {
            case 0:
                return ((C7238b) this.f41141b).m15571x(new C7514b(OCRServiceConstant.KEY_PARAM_JSON), C10120f9.f41189e);
            case 1:
                return ((C7238b) this.f41141b).m15571x(new C7514b("proto"), C10120f9.f41188d);
            case 2:
                return ((C7238b) this.f41141b).m15571x(new C7514b(OCRServiceConstant.KEY_PARAM_JSON), new C10967ah(3));
            case 3:
                return ((C7238b) this.f41141b).m15571x(new C7514b("proto"), new C10967ah(2));
            case 4:
                return ((C7238b) this.f41141b).m15571x(new C7514b(OCRServiceConstant.KEY_PARAM_JSON), C11844pa.f45427e);
            case 5:
                return ((C7238b) this.f41141b).m15571x(new C7514b("proto"), C11844pa.f45426d);
            case 6:
                return ((C7238b) this.f41141b).m15571x(new C7514b(OCRServiceConstant.KEY_PARAM_JSON), new C12545ng(3));
            case 7:
                return ((C7238b) this.f41141b).m15571x(new C7514b("proto"), new C12545ng(2));
            default:
                String str = (String) this.f41141b;
                try {
                    Class<?> cls = Class.forName(str);
                    if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                        return (ComponentRegistrar) cls.getDeclaredConstructor(null).newInstance(null);
                    }
                    throw new C9444k("Class " + str + " is not an instance of com.google.firebase.components.ComponentRegistrar");
                } catch (ClassNotFoundException unused) {
                    Log.w("ComponentDiscovery", "Class " + str + " is not an found.");
                    return null;
                } catch (IllegalAccessException e2) {
                    throw new C9444k(AbstractC2834b.m8493j("Could not instantiate ", str, "."), e2);
                } catch (InstantiationException e11) {
                    throw new C9444k(AbstractC2834b.m8493j("Could not instantiate ", str, "."), e11);
                } catch (NoSuchMethodException e12) {
                    throw new C9444k(AbstractC2834b.m8492i("Could not instantiate ", str), e12);
                } catch (InvocationTargetException e13) {
                    throw new C9444k(AbstractC2834b.m8492i("Could not instantiate ", str), e13);
                }
        }
    }
}
