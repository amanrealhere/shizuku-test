package p083d4;

import android.view.DisplayCutout;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import java.util.Objects;

/* JADX INFO: renamed from: d4.e */
/* JADX INFO: loaded from: classes.dex */
public final class C3870e {

    /* JADX INFO: renamed from: a */
    public final DisplayCutout f20439a;

    public C3870e(DisplayCutout displayCutout) {
        this.f20439a = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C3870e.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f20439a, ((C3870e) obj).f20439a);
    }

    public final int hashCode() {
        DisplayCutout displayCutout = this.f20439a;
        if (displayCutout == null) {
            return 0;
        }
        return displayCutout.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f20439a + ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT;
    }
}
