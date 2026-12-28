package com.samsung.android.vexfwk.param;

import android.os.Parcel;
import android.os.Parcelable;
import com.samsung.android.vexfwk.metadata.IVexFwkMetadataConverter;
import java.util.function.Supplier;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p008a7.C0153r;
import p522w9.AbstractC11248pe;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0012\n\u0002\b\u0007\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u0010H\u0016¢\u0006\u0002\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0014J\u0015\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u0010H\u0002¢\u0006\u0002\u0010\u0011J\u0015\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010\u0014R\u001a\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkParamBaseParcelable;", "T", "Landroid/os/Parcelable;", "Lcom/samsung/android/vexfwk/metadata/IVexFwkMetadataConverter;", "creatorSupplier", "Ljava/util/function/Supplier;", "Landroid/os/Parcelable$Creator;", "<init>", "(Ljava/util/function/Supplier;)V", "creator", "getCreator", "()Landroid/os/Parcelable$Creator;", "creator$delegate", "Lkotlin/Lazy;", "from", "data", "", "([B)Landroid/os/Parcelable;", "to", "value", "(Landroid/os/Parcelable;)[B", "fromParcel", "toParcel", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public abstract class VexFwkParamBaseParcelable<T extends Parcelable> implements IVexFwkMetadataConverter<T> {

    /* JADX INFO: renamed from: creator$delegate, reason: from kotlin metadata */
    private final Lazy creator;
    private final Supplier<Parcelable.Creator<T>> creatorSupplier;

    public VexFwkParamBaseParcelable(Supplier<Parcelable.Creator<T>> creatorSupplier) {
        AbstractC6405j.m14278f(creatorSupplier, "creatorSupplier");
        this.creatorSupplier = creatorSupplier;
        this.creator = AbstractC11248pe.m20529b(new C0153r(13, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Parcelable.Creator creator_delegate$lambda$0(VexFwkParamBaseParcelable this$0) {
        AbstractC6405j.m14278f(this$0, "this$0");
        return this$0.creatorSupplier.get();
    }

    private final T fromParcel(byte[] data) {
        Parcel parcelObtain = Parcel.obtain();
        AbstractC6405j.m14277e(parcelObtain, "obtain(...)");
        parcelObtain.unmarshall(data, 0, data.length);
        parcelObtain.setDataPosition(0);
        T tCreateFromParcel = getCreator().createFromParcel(parcelObtain);
        parcelObtain.recycle();
        AbstractC6405j.m14275c(tCreateFromParcel);
        return tCreateFromParcel;
    }

    private final Parcelable.Creator<T> getCreator() {
        Object value = this.creator.getValue();
        AbstractC6405j.m14277e(value, "getValue(...)");
        return (Parcelable.Creator) value;
    }

    private final byte[] toParcel(T value) {
        Parcel parcelObtain = Parcel.obtain();
        AbstractC6405j.m14277e(parcelObtain, "obtain(...)");
        value.writeToParcel(parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        AbstractC6405j.m14275c(bArrMarshall);
        return bArrMarshall;
    }

    @Override // com.samsung.android.vexfwk.metadata.IVexFwkMetadataConverter
    public T from(byte[] data) {
        AbstractC6405j.m14278f(data, "data");
        return (T) fromParcel(data);
    }

    @Override // com.samsung.android.vexfwk.metadata.IVexFwkMetadataConverter
    /* JADX INFO: renamed from: to, reason: merged with bridge method [inline-methods] */
    public byte[] mo9746to(T value) {
        AbstractC6405j.m14278f(value, "value");
        return toParcel(value);
    }
}
