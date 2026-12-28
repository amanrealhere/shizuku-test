package lb;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import p167g4.AbstractC5050c;
import p167g4.C5049b;

/* JADX INFO: renamed from: lb.y */
/* JADX INFO: loaded from: classes.dex */
public final class C6692y extends AbstractC5050c {
    public static final Parcelable.Creator<C6692y> CREATOR = new C5049b(5);

    /* JADX INFO: renamed from: c */
    public CharSequence f29235c;

    /* JADX INFO: renamed from: d */
    public boolean f29236d;

    public C6692y(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f29235c = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f29236d = parcel.readInt() == 1;
    }

    public final String toString() {
        return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f29235c) + ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT;
    }

    @Override // p167g4.AbstractC5050c, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        TextUtils.writeToParcel(this.f29235c, parcel, i11);
        parcel.writeInt(this.f29236d ? 1 : 0);
    }
}
