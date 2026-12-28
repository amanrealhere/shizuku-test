package cd;

import com.samsung.android.ocr.AbstractC2834b;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p119ed.AbstractC4227c;
import p193hd.C5414c;
import p610zc.AbstractC13102g0;
import p610zc.C13111o;

/* JADX INFO: renamed from: cd.d0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1636d0 {

    /* JADX INFO: renamed from: a */
    public final String f6588a;

    /* JADX INFO: renamed from: b */
    public final Field f6589b;

    /* JADX INFO: renamed from: c */
    public final String f6590c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f6591d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Method f6592e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AbstractC13102g0 f6593f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ AbstractC13102g0 f6594g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ boolean f6595h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ boolean f6596i;

    public C1636d0(String str, Field field, boolean z9, Method method, AbstractC13102g0 abstractC13102g0, AbstractC13102g0 abstractC13102g1, boolean z11, boolean z12) {
        this.f6591d = z9;
        this.f6592e = method;
        this.f6593f = abstractC13102g0;
        this.f6594g = abstractC13102g1;
        this.f6595h = z11;
        this.f6596i = z12;
        this.f6588a = str;
        this.f6589b = field;
        this.f6590c = field.getName();
    }

    /* JADX INFO: renamed from: a */
    public final void m3481a(C5414c c5414c, Object obj) throws IllegalAccessException {
        Object objInvoke;
        boolean z9 = this.f6591d;
        Field field = this.f6589b;
        Method method = this.f6592e;
        if (z9) {
            if (method == null) {
                C1651i0.m3486b(obj, field);
            } else {
                C1651i0.m3486b(obj, method);
            }
        }
        if (method != null) {
            try {
                objInvoke = method.invoke(obj, null);
            } catch (InvocationTargetException e2) {
                throw new C13111o(AbstractC2834b.m8493j("Accessor ", AbstractC4227c.m11703d(method, false), " threw exception"), e2.getCause());
            }
        } else {
            objInvoke = field.get(obj);
        }
        if (objInvoke == obj) {
            return;
        }
        c5414c.mo3535r(this.f6588a);
        this.f6593f.mo2772c(c5414c, objInvoke);
    }
}
