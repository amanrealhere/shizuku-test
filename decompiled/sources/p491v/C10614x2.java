package p491v;

import android.graphics.drawable.Drawable;
import android.util.IntProperty;

/* JADX INFO: renamed from: v.x2 */
/* JADX INFO: loaded from: classes.dex */
public final class C10614x2 extends IntProperty {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42365a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Drawable f42366b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C10614x2(Drawable drawable, int i11) {
        super("visual_progress");
        this.f42365a = i11;
        this.f42366b = drawable;
    }

    @Override // android.util.Property
    public final Integer get(Object obj) {
        switch (this.f42365a) {
            case 0:
                return Integer.valueOf(((C10619y2) obj).f42415e);
            default:
                return Integer.valueOf(((C10496a3) obj).f41984b);
        }
    }

    @Override // android.util.IntProperty
    public final void setValue(Object obj, int i11) {
        switch (this.f42365a) {
            case 0:
                ((C10619y2) obj).f42415e = i11;
                ((C10619y2) this.f42366b).invalidateSelf();
                break;
            default:
                ((C10496a3) obj).f41984b = i11;
                ((C10496a3) this.f42366b).invalidateSelf();
                break;
        }
    }
}
