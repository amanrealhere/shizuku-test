package com.samsung.android.core.p063ai.sdkcommon;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SharedMemory;
import android.util.Log;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import java.nio.ByteBuffer;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 72\u00020\u0001:\u00017BO\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010B\u0011\b\u0012\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u000f\u0010\u0013J\u0018\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\u0007H\u0016J\b\u0010'\u001a\u00020\u0007H\u0016J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0007HÆ\u0003J\t\u0010+\u001a\u00020\u0007HÆ\u0003J\t\u0010,\u001a\u00020\u0007HÆ\u0003J\t\u0010-\u001a\u00020\u0007HÆ\u0003J\t\u0010.\u001a\u00020\fHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u000eHÆ\u0003J]\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u000104HÖ\u0003J\t\u00105\u001a\u00020\u0007HÖ\u0001J\t\u00106\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u00068"}, m14256d2 = {"Lcom/samsung/android/core/ai/sdkcommon/ImageTensor;", "Landroid/os/Parcelable;", "tensorName", "", "tensorData", "Landroid/os/SharedMemory;", "batch", "", IParameterKey.SRC_HEIGHT, IParameterKey.SRC_WIDTH, "channel", "dataType", "Lcom/samsung/android/core/ai/sdkcommon/TensorPrecisionType;", "byteData", "", "<init>", "(Ljava/lang/String;Landroid/os/SharedMemory;IIIILcom/samsung/android/core/ai/sdkcommon/TensorPrecisionType;[B)V", "inParcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getTensorName", "()Ljava/lang/String;", "getTensorData", "()Landroid/os/SharedMemory;", "getBatch", "()I", "setBatch", "(I)V", "getHeight", "getWidth", "getChannel", "getDataType", "()Lcom/samsung/android/core/ai/sdkcommon/TensorPrecisionType;", "getByteData", "()[B", "writeToParcel", "", "dest", "flags", "describeContents", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "toString", "Companion", "scs-ai-4.0.76_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class ImageTensor implements Parcelable {
    private static final int FLAG_INLINE_DATA = 0;
    private static final int FLAG_NO_DATA = -1;
    private static final int FLAG_SHARED_MEM = 1;
    private static final int MAX_INLINE_BYTE_SIZE = 8192;
    private static final String TAG = "ImageTensor";
    private int batch;
    private final byte[] byteData;
    private final int channel;
    private final TensorPrecisionType dataType;
    private final int height;
    private final SharedMemory tensorData;
    private final String tensorName;
    private final int width;
    public static final Parcelable.Creator<ImageTensor> CREATOR = new Parcelable.Creator<ImageTensor>() { // from class: com.samsung.android.core.ai.sdkcommon.ImageTensor$Companion$CREATOR$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ImageTensor createFromParcel(Parcel source) {
            AbstractC6405j.m14278f(source, "source");
            return new ImageTensor(source, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ImageTensor[] newArray(int size) {
            return new ImageTensor[size];
        }
    };

    public /* synthetic */ ImageTensor(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
        this(parcel);
    }

    public static /* synthetic */ ImageTensor copy$default(ImageTensor imageTensor, String str, SharedMemory sharedMemory, int i11, int i12, int i13, int i14, TensorPrecisionType tensorPrecisionType, byte[] bArr, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            str = imageTensor.tensorName;
        }
        if ((i15 & 2) != 0) {
            sharedMemory = imageTensor.tensorData;
        }
        if ((i15 & 4) != 0) {
            i11 = imageTensor.batch;
        }
        if ((i15 & 8) != 0) {
            i12 = imageTensor.height;
        }
        if ((i15 & 16) != 0) {
            i13 = imageTensor.width;
        }
        if ((i15 & 32) != 0) {
            i14 = imageTensor.channel;
        }
        if ((i15 & 64) != 0) {
            tensorPrecisionType = imageTensor.dataType;
        }
        if ((i15 & 128) != 0) {
            bArr = imageTensor.byteData;
        }
        TensorPrecisionType tensorPrecisionType2 = tensorPrecisionType;
        byte[] bArr2 = bArr;
        int i16 = i13;
        int i17 = i14;
        return imageTensor.copy(str, sharedMemory, i11, i12, i16, i17, tensorPrecisionType2, bArr2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTensorName() {
        return this.tensorName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SharedMemory getTensorData() {
        return this.tensorData;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getBatch() {
        return this.batch;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getChannel() {
        return this.channel;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TensorPrecisionType getDataType() {
        return this.dataType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final byte[] getByteData() {
        return this.byteData;
    }

    public final ImageTensor copy(String tensorName, SharedMemory tensorData, int batch, int height, int width, int channel, TensorPrecisionType dataType, byte[] byteData) {
        AbstractC6405j.m14278f(tensorName, "tensorName");
        AbstractC6405j.m14278f(dataType, "dataType");
        return new ImageTensor(tensorName, tensorData, batch, height, width, channel, dataType, byteData);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageTensor)) {
            return false;
        }
        ImageTensor imageTensor = (ImageTensor) other;
        return AbstractC6405j.m14274b(this.tensorName, imageTensor.tensorName) && AbstractC6405j.m14274b(this.tensorData, imageTensor.tensorData) && this.batch == imageTensor.batch && this.height == imageTensor.height && this.width == imageTensor.width && this.channel == imageTensor.channel && this.dataType == imageTensor.dataType && AbstractC6405j.m14274b(this.byteData, imageTensor.byteData);
    }

    public final int getBatch() {
        return this.batch;
    }

    public final byte[] getByteData() {
        return this.byteData;
    }

    public final int getChannel() {
        return this.channel;
    }

    public final TensorPrecisionType getDataType() {
        return this.dataType;
    }

    public final int getHeight() {
        return this.height;
    }

    public final SharedMemory getTensorData() {
        return this.tensorData;
    }

    public final String getTensorName() {
        return this.tensorName;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        int iHashCode = this.tensorName.hashCode() * 31;
        SharedMemory sharedMemory = this.tensorData;
        int iHashCode2 = (this.dataType.hashCode() + AbstractC2834b.m8485b(this.channel, AbstractC2834b.m8485b(this.width, AbstractC2834b.m8485b(this.height, AbstractC2834b.m8485b(this.batch, (iHashCode + (sharedMemory == null ? 0 : sharedMemory.hashCode())) * 31, 31), 31), 31), 31)) * 31;
        byte[] bArr = this.byteData;
        return iHashCode2 + (bArr != null ? Arrays.hashCode(bArr) : 0);
    }

    public final void setBatch(int i11) {
        this.batch = i11;
    }

    public String toString() {
        String str = this.tensorName;
        SharedMemory sharedMemory = this.tensorData;
        int i11 = this.batch;
        int i12 = this.height;
        int i13 = this.width;
        int i14 = this.channel;
        TensorPrecisionType tensorPrecisionType = this.dataType;
        String string = Arrays.toString(this.byteData);
        StringBuilder sb2 = new StringBuilder("ImageTensor(tensorName=");
        sb2.append(str);
        sb2.append(", tensorData=");
        sb2.append(sharedMemory);
        sb2.append(", batch=");
        AbstractC6317a.m14178v(sb2, i11, ", height=", i12, ", width=");
        AbstractC6317a.m14178v(sb2, i13, ", channel=", i14, ", dataType=");
        sb2.append(tensorPrecisionType);
        sb2.append(", byteData=");
        sb2.append(string);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        AbstractC6405j.m14278f(dest, "dest");
        dest.writeString(this.tensorName);
        dest.writeParcelable(this.tensorData, flags);
        dest.writeInt(this.batch);
        dest.writeInt(this.height);
        dest.writeInt(this.width);
        dest.writeInt(this.channel);
        dest.writeInt(this.dataType.ordinal());
        byte[] bArr = this.byteData;
        if (bArr == null) {
            dest.writeInt(-1);
            return;
        }
        if (bArr.length <= 8192) {
            dest.writeInt(0);
            dest.writeByteArray(bArr);
            return;
        }
        dest.writeInt(1);
        try {
            SharedMemory sharedMemoryCreate = SharedMemory.create(TAG, bArr.length);
            AbstractC6405j.m14277e(sharedMemoryCreate, "create(...)");
            ByteBuffer byteBufferMapReadWrite = sharedMemoryCreate.mapReadWrite();
            AbstractC6405j.m14277e(byteBufferMapReadWrite, "mapReadWrite(...)");
            byteBufferMapReadWrite.put(bArr);
            SharedMemory.unmap(byteBufferMapReadWrite);
            dest.writeParcelable(sharedMemoryCreate, flags);
            sharedMemoryCreate.close();
        } catch (Exception e2) {
            Log.e(TAG, "Failed to write SharedMemory", e2);
            dest.writeParcelable(null, flags);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ImageTensor(String tensorName, SharedMemory sharedMemory, int i11, int i12, int i13, int i14, TensorPrecisionType dataType) {
        this(tensorName, sharedMemory, i11, i12, i13, i14, dataType, null, 128, null);
        AbstractC6405j.m14278f(tensorName, "tensorName");
        AbstractC6405j.m14278f(dataType, "dataType");
    }

    public ImageTensor(String tensorName, SharedMemory sharedMemory, int i11, int i12, int i13, int i14, TensorPrecisionType dataType, byte[] bArr) {
        AbstractC6405j.m14278f(tensorName, "tensorName");
        AbstractC6405j.m14278f(dataType, "dataType");
        this.tensorName = tensorName;
        this.tensorData = sharedMemory;
        this.batch = i11;
        this.height = i12;
        this.width = i13;
        this.channel = i14;
        this.dataType = dataType;
        this.byteData = bArr;
    }

    public /* synthetic */ ImageTensor(String str, SharedMemory sharedMemory, int i11, int i12, int i13, int i14, TensorPrecisionType tensorPrecisionType, byte[] bArr, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, sharedMemory, i11, i12, i13, i14, tensorPrecisionType, (i15 & 128) != 0 ? null : bArr);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private ImageTensor(Parcel parcel) {
        String string = parcel.readString();
        String str = string == null ? "" : string;
        SharedMemory sharedMemory = (SharedMemory) parcel.readParcelable(SharedMemory.class.getClassLoader(), SharedMemory.class);
        int i11 = parcel.readInt();
        int i12 = parcel.readInt();
        int i13 = parcel.readInt();
        int i14 = parcel.readInt();
        int i15 = parcel.readInt();
        EnumEntries entries = TensorPrecisionType.getEntries();
        TensorPrecisionType tensorPrecisionType = (TensorPrecisionType) ((i15 < 0 || i15 >= entries.size()) ? TensorPrecisionType.FP32 : entries.get(i15));
        int i16 = parcel.readInt();
        byte[] bArrCreateByteArray = null;
        if (i16 != -1) {
            if (i16 == 0) {
                bArrCreateByteArray = parcel.createByteArray();
            } else if (i16 != 1) {
                Log.w(TAG, "Unknown byteData flag: " + i16);
            } else {
                SharedMemory sharedMemory2 = (SharedMemory) parcel.readParcelable(SharedMemory.class.getClassLoader(), SharedMemory.class);
                if (sharedMemory2 != null) {
                    try {
                        Log.e(TAG, "Failed to read SharedMemory");
                        ByteBuffer byteBufferMapReadOnly = sharedMemory2.mapReadOnly();
                        AbstractC6405j.m14277e(byteBufferMapReadOnly, "mapReadOnly(...)");
                        byte[] bArr = new byte[sharedMemory2.getSize()];
                        byteBufferMapReadOnly.get(bArr);
                        SharedMemory.unmap(byteBufferMapReadOnly);
                        sharedMemory2.close();
                        bArrCreateByteArray = bArr;
                    } catch (Exception e2) {
                        Log.e(TAG, "Failed to read SharedMemory", e2);
                    }
                }
            }
        }
        this(str, sharedMemory, i11, i12, i13, i14, tensorPrecisionType, bArrCreateByteArray);
    }
}
