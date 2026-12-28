package vn;

import android.content.Context;
import android.graphics.Rect;
import android.provider.Settings;
import com.samsung.android.app.smartcapture.solution.model.BoundaryEntity;
import com.samsung.android.app.smartcapture.solution.model.BoundaryType;
import java.util.function.Function;

/* JADX INFO: renamed from: vn.b */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C10764b implements Function {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42942a;

    public /* synthetic */ C10764b(int i11) {
        this.f42942a = i11;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f42942a) {
            case 0:
                return (String) obj;
            case 1:
                return new BoundaryEntity((Rect) obj, BoundaryType.ICON);
            case 2:
                return new BoundaryEntity((Rect) obj, BoundaryType.IMAGE);
            case 3:
                return new BoundaryEntity((Rect) obj, BoundaryType.TABLE);
            case 4:
                return new BoundaryEntity((Rect) obj, BoundaryType.ROW);
            case 5:
                return new BoundaryEntity((Rect) obj, BoundaryType.COLUMN);
            default:
                return Settings.Secure.getString(((Context) obj).getContentResolver(), "android_id");
        }
    }
}
