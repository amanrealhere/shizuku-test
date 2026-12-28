package p371p9;

import android.os.IBinder;
import android.os.IInterface;
import java.lang.reflect.Field;
import p172g9.AbstractC5116s;
import p419r9.AbstractBinderC8925b;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: p9.b */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC8210b extends AbstractBinderC8925b implements InterfaceC8209a {

    /* JADX INFO: renamed from: i */
    public final Object f34635i;

    public BinderC8210b(Object obj) {
        super("com.google.android.gms.dynamic.IObjectWrapper", 1);
        this.f34635i = obj;
    }

    /* JADX INFO: renamed from: J */
    public static InterfaceC8209a m17308J(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
        return iInterfaceQueryLocalInterface instanceof InterfaceC8209a ? (InterfaceC8209a) iInterfaceQueryLocalInterface : new C8211c(iBinder, "com.google.android.gms.dynamic.IObjectWrapper", 1);
    }

    /* JADX INFO: renamed from: K */
    public static Object m17309K(InterfaceC8209a interfaceC8209a) {
        if (interfaceC8209a instanceof BinderC8210b) {
            return ((BinderC8210b) interfaceC8209a).f34635i;
        }
        IBinder iBinderAsBinder = interfaceC8209a.asBinder();
        Field[] declaredFields = iBinderAsBinder.getClass().getDeclaredFields();
        Field field = null;
        int i11 = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i11++;
                field = field2;
            }
        }
        if (i11 != 1) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(declaredFields.length, "Unexpected number of IObjectWrapper declared fields: "));
        }
        AbstractC5116s.m12595e(field);
        if (field.isAccessible()) {
            throw new IllegalArgumentException("IObjectWrapper declared field not private!");
        }
        field.setAccessible(true);
        try {
            return field.get(iBinderAsBinder);
        } catch (IllegalAccessException e2) {
            throw new IllegalArgumentException("Could not access the field in remoteBinder.", e2);
        } catch (NullPointerException e11) {
            throw new IllegalArgumentException("Binder object is null.", e11);
        }
    }
}
