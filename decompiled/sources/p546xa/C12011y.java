package p546xa;

import android.graphics.Rect;
import android.view.View;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import p495v3.AbstractC10659a;

/* JADX INFO: renamed from: xa.y */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C12011y implements Function2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45781a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC12005u0 f45782b;

    public /* synthetic */ C12011y(AbstractC12005u0 abstractC12005u0, int i11) {
        this.f45781a = i11;
        this.f45782b = abstractC12005u0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        View view = (View) obj;
        Rect rect = (Rect) obj2;
        switch (this.f45781a) {
            case 0:
                AbstractC6405j.m14278f(view, "view");
                AbstractC6405j.m14278f(rect, "rect");
                LinkedHashMap linkedHashMap = this.f45782b.f45579n2;
                if (linkedHashMap.containsKey(view)) {
                    linkedHashMap.put(view, rect);
                }
                break;
            default:
                AbstractC6405j.m14278f(view, "view");
                AbstractC6405j.m14278f(rect, "rect");
                AbstractC10659a.m20000a(this.f45782b, "OnPreDrawListener invalidateRect " + view.getClass().getSimpleName() + ' ' + view.getTag() + ' ' + rect);
                break;
        }
        return Unit.f28134a;
    }
}
