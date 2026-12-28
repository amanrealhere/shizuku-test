package com.samsung.android.vexfwk.param;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.os.Parcel;
import android.os.Parcelable;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.vexfwk.metadata.IVexFwkMetadataConverter;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7332o;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\f\u001a\u00020\rJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\rHÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001b"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkParamPath;", "Landroid/os/Parcelable;", "pathData", "", "<init>", "([F)V", "getPathData", "()[F", "toPath", "Landroid/graphics/Path;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class VexFwkParamPath implements Parcelable {
    private final float[] pathData;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<VexFwkParamPath> CREATOR = new Creator();

    @Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0002¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkParamPath$Companion;", "Lcom/samsung/android/vexfwk/metadata/IVexFwkMetadataConverter;", "Landroid/graphics/Path;", "<init>", "()V", "from", "data", "", "to", "value", "fromPath", "Lcom/samsung/android/vexfwk/param/VexFwkParamPath;", "path", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion implements IVexFwkMetadataConverter<Path> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final VexFwkParamPath fromPath(Path path) {
            Float fValueOf = Float.valueOf(4.0f);
            Float fValueOf2 = Float.valueOf(1.0f);
            AbstractC6405j.m14278f(path, "path");
            PathMeasure pathMeasure = new PathMeasure(path, false);
            float[] fArr = new float[2];
            ArrayList arrayList = new ArrayList();
            Float fValueOf3 = Float.valueOf(0.0f);
            boolean z9 = true;
            for (float f11 = 0.0f; f11 < pathMeasure.getLength(); f11 += 0.5f) {
                pathMeasure.getPosTan(f11, fArr, null);
                if (z9) {
                    arrayList.add(fValueOf3);
                    arrayList.add(Float.valueOf(fArr[0]));
                    arrayList.add(Float.valueOf(fArr[1]));
                    z9 = false;
                } else {
                    arrayList.add(fValueOf2);
                    arrayList.add(Float.valueOf(fArr[0]));
                    arrayList.add(Float.valueOf(fArr[1]));
                }
            }
            if (pathMeasure.isClosed() && !z9) {
                arrayList.add(fValueOf);
            }
            while (pathMeasure.nextContour()) {
                float length = pathMeasure.getLength();
                boolean z11 = true;
                for (float f12 = 0.0f; f12 < length; f12 += 0.5f) {
                    pathMeasure.getPosTan(f12, fArr, null);
                    if (z11) {
                        arrayList.add(fValueOf3);
                        arrayList.add(Float.valueOf(fArr[0]));
                        arrayList.add(Float.valueOf(fArr[1]));
                        z11 = false;
                    } else {
                        arrayList.add(fValueOf2);
                        arrayList.add(Float.valueOf(fArr[0]));
                        arrayList.add(Float.valueOf(fArr[1]));
                    }
                }
                if (pathMeasure.isClosed() && !z11) {
                    arrayList.add(fValueOf);
                }
            }
            if (arrayList.isEmpty()) {
                arrayList.add(fValueOf3);
                arrayList.add(fValueOf3);
                arrayList.add(fValueOf3);
            }
            return new VexFwkParamPath(AbstractC7332o.m15758t0(arrayList));
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.samsung.android.vexfwk.metadata.IVexFwkMetadataConverter
        public Path from(byte[] data) {
            AbstractC6405j.m14278f(data, "data");
            Parcel parcelObtain = Parcel.obtain();
            AbstractC6405j.m14277e(parcelObtain, "obtain(...)");
            try {
                parcelObtain.unmarshall(data, 0, data.length);
                parcelObtain.setDataPosition(0);
                int i11 = parcelObtain.readInt();
                if (i11 < 0) {
                    throw new IllegalArgumentException(("Invalid path data size: " + i11).toString());
                }
                float[] fArr = new float[i11];
                parcelObtain.readFloatArray(fArr);
                Path path = new VexFwkParamPath(fArr).toPath();
                parcelObtain.recycle();
                return path;
            } catch (Throwable th2) {
                parcelObtain.recycle();
                throw th2;
            }
        }

        @Override // com.samsung.android.vexfwk.metadata.IVexFwkMetadataConverter
        /* JADX INFO: renamed from: to, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public byte[] mo9746to(Path value) {
            AbstractC6405j.m14278f(value, "value");
            VexFwkParamPath vexFwkParamPathFromPath = fromPath(value);
            Parcel parcelObtain = Parcel.obtain();
            AbstractC6405j.m14277e(parcelObtain, "obtain(...)");
            try {
                parcelObtain.writeInt(vexFwkParamPathFromPath.getPathData().length);
                parcelObtain.writeFloatArray(vexFwkParamPathFromPath.getPathData());
                byte[] bArrMarshall = parcelObtain.marshall();
                AbstractC6405j.m14277e(bArrMarshall, "marshall(...)");
                return bArrMarshall;
            } finally {
                parcelObtain.recycle();
            }
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<VexFwkParamPath> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VexFwkParamPath createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            return new VexFwkParamPath(parcel.createFloatArray());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VexFwkParamPath[] newArray(int i11) {
            return new VexFwkParamPath[i11];
        }
    }

    public VexFwkParamPath(float[] pathData) {
        AbstractC6405j.m14278f(pathData, "pathData");
        this.pathData = pathData;
    }

    public static /* synthetic */ VexFwkParamPath copy$default(VexFwkParamPath vexFwkParamPath, float[] fArr, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            fArr = vexFwkParamPath.pathData;
        }
        return vexFwkParamPath.copy(fArr);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float[] getPathData() {
        return this.pathData;
    }

    public final VexFwkParamPath copy(float[] pathData) {
        AbstractC6405j.m14278f(pathData, "pathData");
        return new VexFwkParamPath(pathData);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof VexFwkParamPath) && AbstractC6405j.m14274b(this.pathData, ((VexFwkParamPath) other).pathData);
    }

    public final float[] getPathData() {
        return this.pathData;
    }

    public int hashCode() {
        return Arrays.hashCode(this.pathData);
    }

    public final Path toPath() {
        Path path = new Path();
        int i11 = 0;
        while (true) {
            float[] fArr = this.pathData;
            if (i11 < fArr.length) {
                int i12 = (int) fArr[i11];
                if (i12 == 0) {
                    int i13 = i11 + 2;
                    if (i13 >= fArr.length) {
                        break;
                    }
                    path.moveTo(fArr[i11 + 1], fArr[i13]);
                    i11 += 3;
                } else if (i12 == 1) {
                    int i14 = i11 + 2;
                    if (i14 >= fArr.length) {
                        break;
                    }
                    path.lineTo(fArr[i11 + 1], fArr[i14]);
                    i11 += 3;
                } else if (i12 == 2) {
                    int i15 = i11 + 4;
                    if (i15 >= fArr.length) {
                        break;
                    }
                    path.quadTo(fArr[i11 + 1], fArr[i11 + 2], fArr[i11 + 3], fArr[i15]);
                    i11 += 5;
                } else if (i12 == 3) {
                    int i16 = i11 + 6;
                    if (i16 >= fArr.length) {
                        break;
                    }
                    path.cubicTo(fArr[i11 + 1], fArr[i11 + 2], fArr[i11 + 3], fArr[i11 + 4], fArr[i11 + 5], fArr[i16]);
                    i11 += 7;
                } else {
                    if (i12 != 4) {
                        break;
                    }
                    path.close();
                    i11++;
                }
            } else {
                break;
            }
        }
        return path;
    }

    public String toString() {
        return AbstractC2834b.m8493j("VexFwkParamPath(pathData=", Arrays.toString(this.pathData), ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        AbstractC6405j.m14278f(dest, "dest");
        dest.writeFloatArray(this.pathData);
    }
}
