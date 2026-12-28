package com.samsung.android.app.sdk.deepsky.textextraction.result;

import android.app.RemoteAction;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.AlarmParameter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lu.C6864m;
import mu.AbstractC7329l;
import mu.AbstractC7337t;
import p522w9.AbstractC11267qe;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\u0018\u0000 \u001e2\u00020\u0001:\u0007\u001e\u001f !\"#$B1\b\u0016\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\n\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006%"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult;", "Landroid/os/Parcelable;", "", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$BlockInfo;", "blockInfoList", "", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$EntityInfo;", "entityInfoList", "", "languageTags", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "Landroid/os/Parcel;", "in", "(Landroid/os/Parcel;)V", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "Ljava/util/List;", "getBlockInfoList", "()Ljava/util/List;", "getEntityInfoList", "Ljava/lang/String;", "getLanguageTags", "()Ljava/lang/String;", "Companion", "CharInfo", "WordInfo", "LineInfo", "EntityInfo", "UnderlineInfo", "BlockInfo", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class OcrResult implements Parcelable {
    private final List<BlockInfo> blockInfoList;
    private final List<EntityInfo> entityInfoList;
    private final String languageTags;
    public static final Parcelable.Creator<OcrResult> CREATOR = new Parcelable.Creator<OcrResult>() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.result.OcrResult$Companion$CREATOR$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OcrResult createFromParcel(Parcel in2) {
            AbstractC6405j.m14278f(in2, "in");
            return new OcrResult(in2);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OcrResult[] newArray(int size) {
            return new OcrResult[size];
        }
    };

    public /* synthetic */ OcrResult(List list, List list2, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i11 & 2) != 0 ? new ArrayList() : list2, (i11 & 4) != 0 ? "" : str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final List<BlockInfo> getBlockInfoList() {
        return this.blockInfoList;
    }

    public final List<EntityInfo> getEntityInfoList() {
        return this.entityInfoList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        AbstractC6405j.m14278f(dest, "dest");
        dest.writeTypedList(this.blockInfoList);
        dest.writeTypedList(this.entityInfoList);
        dest.writeString(this.languageTags);
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\u0005\u0010\tJ\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0013"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$UnderlineInfo;", "Landroid/os/Parcelable;", "start", "Landroid/graphics/PointF;", "stop", "<init>", "(Landroid/graphics/PointF;Landroid/graphics/PointF;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getStart", "()Landroid/graphics/PointF;", "getStop", "writeToParcel", "", "flags", "", "describeContents", "CREATOR", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class UnderlineInfo implements Parcelable {

        /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final PointF start;
        private final PointF stop;

        /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.textextraction.result.OcrResult$UnderlineInfo$CREATOR, reason: from kotlin metadata */
        @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$UnderlineInfo$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$UnderlineInfo;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", CaptureRoutineContract.Tool.PARAM_SIZE, "", "(I)[Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$UnderlineInfo;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
        public static final class Companion implements Parcelable.Creator<UnderlineInfo> {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public UnderlineInfo createFromParcel(Parcel parcel) {
                AbstractC6405j.m14278f(parcel, "parcel");
                return new UnderlineInfo(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public UnderlineInfo[] newArray(int size) {
                return new UnderlineInfo[size];
            }
        }

        public UnderlineInfo(PointF pointF, PointF pointF2) {
            this.start = pointF;
            this.stop = pointF2;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public final PointF getStart() {
            return this.start;
        }

        public final PointF getStop() {
            return this.stop;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int flags) {
            AbstractC6405j.m14278f(parcel, "parcel");
            parcel.writeParcelable(this.start, flags);
            parcel.writeParcelable(this.stop, flags);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public UnderlineInfo(Parcel parcel) {
            this((PointF) parcel.readParcelable(PointF.class.getClassLoader()), (PointF) parcel.readParcelable(PointF.class.getClassLoader()));
            AbstractC6405j.m14278f(parcel, "parcel");
        }
    }

    @Metadata(m14255d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\u0018\u0000 !2\u00020\u0001:\u0001!B-\b\u0016\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\n\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$BlockInfo;", "Landroid/os/Parcelable;", "", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$LineInfo;", "lineInfoList", "Landroid/graphics/Rect;", ImageConst.KEY_RECT, "", "Landroid/graphics/Point;", "poly", "<init>", "(Ljava/util/List;Landroid/graphics/Rect;[Landroid/graphics/Point;)V", "Landroid/os/Parcel;", "in", "(Landroid/os/Parcel;)V", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "lineInfo", "Ljava/util/List;", "getLineInfo", "()Ljava/util/List;", "Landroid/graphics/Rect;", "getRect", "()Landroid/graphics/Rect;", "[Landroid/graphics/Point;", "getPoly", "()[Landroid/graphics/Point;", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class BlockInfo implements Parcelable {
        private final List<LineInfo> lineInfo;
        private final Point[] poly;
        private final Rect rect;
        public static final Parcelable.Creator<BlockInfo> CREATOR = new Parcelable.Creator<BlockInfo>() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.result.OcrResult$BlockInfo$Companion$CREATOR$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public OcrResult.BlockInfo createFromParcel(Parcel in2) {
                AbstractC6405j.m14278f(in2, "in");
                return new OcrResult.BlockInfo(in2);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public OcrResult.BlockInfo[] newArray(int size) {
                return new OcrResult.BlockInfo[size];
            }
        };

        public BlockInfo(List<LineInfo> lineInfoList, Rect rect, Point[] poly) {
            AbstractC6405j.m14278f(lineInfoList, "lineInfoList");
            AbstractC6405j.m14278f(rect, "rect");
            AbstractC6405j.m14278f(poly, "poly");
            this.lineInfo = lineInfoList;
            this.rect = rect;
            this.poly = poly;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public final List<LineInfo> getLineInfo() {
            return this.lineInfo;
        }

        public final Point[] getPoly() {
            return this.poly;
        }

        public final Rect getRect() {
            return this.rect;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            AbstractC6405j.m14278f(dest, "dest");
            dest.writeTypedList(this.lineInfo);
            dest.writeParcelable(this.rect, flags);
            dest.writeTypedArray(this.poly, flags);
        }

        public BlockInfo(Parcel in2) {
            AbstractC6405j.m14278f(in2, "in");
            ArrayList arrayList = new ArrayList();
            this.lineInfo = arrayList;
            in2.readTypedList(arrayList, LineInfo.CREATOR);
            Rect rect = (Rect) in2.readParcelable(Rect.class.getClassLoader());
            this.rect = rect == null ? new Rect() : rect;
            Point[] pointArr = (Point[]) in2.createTypedArray(Point.CREATOR);
            this.poly = pointArr == null ? new Point[0] : pointArr;
        }
    }

    @Metadata(m14255d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0016\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB'\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\t\u0010\rJ\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u001aH\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001d"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$CharInfo;", "Landroid/os/Parcelable;", "character", "", ImageConst.KEY_RECT, "Landroid/graphics/Rect;", "poly", "", "Landroid/graphics/Point;", "<init>", "(Ljava/lang/String;Landroid/graphics/Rect;[Landroid/graphics/Point;)V", "in", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getRect", "()Landroid/graphics/Rect;", "getPoly", "()[Landroid/graphics/Point;", "[Landroid/graphics/Point;", TextConst.KEY_PARAM_STRING, "getString", "()Ljava/lang/String;", "writeToParcel", "", "dest", "flags", "", "describeContents", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static class CharInfo implements Parcelable {
        private final Point[] poly;
        private final Rect rect;
        private final String string;
        public static final Parcelable.Creator<CharInfo> CREATOR = new Parcelable.Creator<CharInfo>() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.result.OcrResult$CharInfo$Companion$CREATOR$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public OcrResult.CharInfo createFromParcel(Parcel in2) {
                AbstractC6405j.m14278f(in2, "in");
                return new OcrResult.CharInfo(in2);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public OcrResult.CharInfo[] newArray(int size) {
                return new OcrResult.CharInfo[size];
            }
        };

        public CharInfo(String character, Rect rect, Point[] poly) {
            AbstractC6405j.m14278f(character, "character");
            AbstractC6405j.m14278f(rect, "rect");
            AbstractC6405j.m14278f(poly, "poly");
            this.string = character;
            this.rect = rect;
            this.poly = poly;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public final Point[] getPoly() {
            return this.poly;
        }

        public final Rect getRect() {
            return this.rect;
        }

        public final String getString() {
            return this.string;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            AbstractC6405j.m14278f(dest, "dest");
            dest.writeString(this.string);
            dest.writeParcelable(this.rect, flags);
            dest.writeTypedArray(this.poly, flags);
        }

        public CharInfo(Parcel in2) {
            AbstractC6405j.m14278f(in2, "in");
            this.string = in2.readString();
            Rect rect = (Rect) in2.readParcelable(Rect.class.getClassLoader());
            this.rect = rect == null ? new Rect() : rect;
            Point[] pointArr = (Point[]) in2.createTypedArray(Point.CREATOR);
            this.poly = pointArr == null ? new Point[0] : pointArr;
        }
    }

    @Metadata(m14255d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000e\u0018\u0000 !2\u00020\u0001:\u0001!B-\b\u0016\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\n\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$LineInfo;", "Landroid/os/Parcelable;", "", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$WordInfo;", "wordInfoList", "Landroid/graphics/Rect;", ImageConst.KEY_RECT, "", "Landroid/graphics/Point;", "poly", "<init>", "(Ljava/util/List;Landroid/graphics/Rect;[Landroid/graphics/Point;)V", "Landroid/os/Parcel;", "in", "(Landroid/os/Parcel;)V", "", "describeContents", "()I", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "wordInfo", "Ljava/util/List;", "getWordInfo", "()Ljava/util/List;", "Landroid/graphics/Rect;", "getRect", "()Landroid/graphics/Rect;", "[Landroid/graphics/Point;", "getPoly", "()[Landroid/graphics/Point;", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class LineInfo implements Parcelable {
        private final Point[] poly;
        private final Rect rect;
        private final List<WordInfo> wordInfo;
        public static final Parcelable.Creator<LineInfo> CREATOR = new Parcelable.Creator<LineInfo>() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.result.OcrResult$LineInfo$Companion$CREATOR$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public OcrResult.LineInfo createFromParcel(Parcel in2) {
                AbstractC6405j.m14278f(in2, "in");
                return new OcrResult.LineInfo(in2);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public OcrResult.LineInfo[] newArray(int size) {
                return new OcrResult.LineInfo[size];
            }
        };

        /* JADX WARN: Multi-variable type inference failed */
        public LineInfo(List<? extends WordInfo> wordInfoList, Rect rect, Point[] poly) {
            AbstractC6405j.m14278f(wordInfoList, "wordInfoList");
            AbstractC6405j.m14278f(rect, "rect");
            AbstractC6405j.m14278f(poly, "poly");
            this.wordInfo = wordInfoList;
            this.rect = rect;
            this.poly = poly;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public final Point[] getPoly() {
            return this.poly;
        }

        public final Rect getRect() {
            return this.rect;
        }

        public final List<WordInfo> getWordInfo() {
            return this.wordInfo;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            AbstractC6405j.m14278f(dest, "dest");
            dest.writeTypedList(this.wordInfo);
            dest.writeParcelable(this.rect, flags);
            dest.writeTypedArray(this.poly, flags);
        }

        public LineInfo(Parcel in2) {
            AbstractC6405j.m14278f(in2, "in");
            ArrayList arrayList = new ArrayList();
            this.wordInfo = arrayList;
            in2.readTypedList(arrayList, WordInfo.CREATOR);
            Rect rect = (Rect) in2.readParcelable(Rect.class.getClassLoader());
            this.rect = rect == null ? new Rect() : rect;
            Point[] pointArr = (Point[]) in2.createTypedArray(Point.CREATOR);
            this.poly = pointArr == null ? new Point[0] : pointArr;
        }
    }

    public OcrResult(List<BlockInfo> blockInfoList, List<EntityInfo> entityInfoList, String languageTags) {
        AbstractC6405j.m14278f(blockInfoList, "blockInfoList");
        AbstractC6405j.m14278f(entityInfoList, "entityInfoList");
        AbstractC6405j.m14278f(languageTags, "languageTags");
        this.blockInfoList = blockInfoList;
        this.entityInfoList = entityInfoList;
        this.languageTags = languageTags;
    }

    @Metadata(m14255d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0016\u0018\u0000 *2\u00020\u0001:\u0001*B-\b\u0016\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\n\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\"\u0010 \u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0011\"\u0004\b#\u0010$R\u0017\u0010&\u001a\u00020%8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006+"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$WordInfo;", "Landroid/os/Parcelable;", "", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$CharInfo;", "charInfo", "Landroid/graphics/Rect;", ImageConst.KEY_RECT, "", "Landroid/graphics/Point;", "poly", "<init>", "(Ljava/util/List;Landroid/graphics/Rect;[Landroid/graphics/Point;)V", "Landroid/os/Parcel;", "in", "(Landroid/os/Parcel;)V", "", "describeContents", "()I", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/util/List;", "getCharInfo", "()Ljava/util/List;", "Landroid/graphics/Rect;", "getRect", "()Landroid/graphics/Rect;", "[Landroid/graphics/Point;", "getPoly", "()[Landroid/graphics/Point;", AlarmParameter.FIELD_LABEL, "I", "getLabel", "setLabel", "(I)V", "", "wordString", "Ljava/lang/String;", "getWordString", "()Ljava/lang/String;", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static class WordInfo implements Parcelable {
        private final List<CharInfo> charInfo;
        private int label;
        private final Point[] poly;
        private final Rect rect;
        private final String wordString;
        public static final Parcelable.Creator<WordInfo> CREATOR = new Parcelable.Creator<WordInfo>() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.result.OcrResult$WordInfo$Companion$CREATOR$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public OcrResult.WordInfo createFromParcel(Parcel in2) {
                AbstractC6405j.m14278f(in2, "in");
                return new OcrResult.WordInfo(in2);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public OcrResult.WordInfo[] newArray(int size) {
                return new OcrResult.WordInfo[size];
            }
        };

        /* JADX WARN: Multi-variable type inference failed */
        public WordInfo(List<? extends CharInfo> charInfo, Rect rect, Point[] poly) {
            AbstractC6405j.m14278f(charInfo, "charInfo");
            AbstractC6405j.m14278f(rect, "rect");
            AbstractC6405j.m14278f(poly, "poly");
            this.charInfo = charInfo;
            this.rect = rect;
            this.poly = poly;
            this.label = -1;
            this.wordString = "";
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public final List<CharInfo> getCharInfo() {
            return this.charInfo;
        }

        public final Point[] getPoly() {
            return this.poly;
        }

        public final Rect getRect() {
            return this.rect;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            AbstractC6405j.m14278f(dest, "dest");
            dest.writeTypedList(this.charInfo);
            dest.writeParcelable(this.rect, flags);
            dest.writeTypedArray(this.poly, flags);
            dest.writeInt(this.label);
            dest.writeString(this.wordString);
        }

        public WordInfo(Parcel in2) {
            AbstractC6405j.m14278f(in2, "in");
            this.label = -1;
            ArrayList arrayList = new ArrayList();
            this.charInfo = arrayList;
            in2.readTypedList(arrayList, CharInfo.CREATOR);
            Rect rect = (Rect) in2.readParcelable(Rect.class.getClassLoader());
            this.rect = rect == null ? new Rect() : rect;
            Point[] pointArr = (Point[]) in2.createTypedArray(Point.CREATOR);
            this.poly = pointArr == null ? new Point[0] : pointArr;
            this.label = in2.readInt();
            String string = in2.readString();
            this.wordString = string == null ? "" : string;
        }
    }

    public OcrResult(Parcel in2) {
        AbstractC6405j.m14278f(in2, "in");
        ArrayList arrayList = new ArrayList();
        this.blockInfoList = arrayList;
        in2.readTypedList(arrayList, BlockInfo.CREATOR);
        ArrayList arrayList2 = new ArrayList();
        this.entityInfoList = arrayList2;
        in2.readTypedList(arrayList2, EntityInfo.INSTANCE);
        String string = in2.readString();
        this.languageTags = string == null ? "" : string;
    }

    @Metadata(m14255d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001c\u0018\u0000 52\u00020\u0001:\u00015B_\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00050\u0005\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\u0006\u0010\r\u001a\u00020\f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012B\u0011\b\u0016\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0011\u0010\u0015J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b\"\u0010!R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b$\u0010%R#\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00050\u00058\u0006¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b'\u0010(R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010,\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010\u001eR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010/\u001a\u0004\b0\u00101R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b\u0010\u00102\u001a\u0004\b3\u00104¨\u00066"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$EntityInfo;", "Landroid/os/Parcelable;", "", "text", "type", "", "Landroid/graphics/Rect;", "rects", "Landroid/graphics/Point;", "polys", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$UnderlineInfo;", "underlines", "", "score", "", "Landroid/app/RemoteAction;", "actions", "<init>", "(Ljava/lang/String;Ljava/lang/String;[Landroid/graphics/Rect;[[Landroid/graphics/Point;[Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$UnderlineInfo;FLjava/util/List;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "getFlattenedPoly", "()[Landroid/graphics/Point;", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "getType", "[Landroid/graphics/Rect;", "getRects", "()[Landroid/graphics/Rect;", "[[Landroid/graphics/Point;", "getPolys", "()[[Landroid/graphics/Point;", "[Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$UnderlineInfo;", "getUnderlines", "()[Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$UnderlineInfo;", AlarmParameter.FIELD_LABEL, "I", "getLabel", "F", "getScore", "()F", "Ljava/util/List;", "getActions", "()Ljava/util/List;", "CREATOR", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class EntityInfo implements Parcelable {

        /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final List<RemoteAction> actions;
        private final int label;
        private final Point[][] polys;
        private final Rect[] rects;
        private final float score;
        private final String text;
        private final String type;
        private final UnderlineInfo[] underlines;

        /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.textextraction.result.OcrResult$EntityInfo$CREATOR, reason: from kotlin metadata */
        @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$EntityInfo$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$EntityInfo;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", CaptureRoutineContract.Tool.PARAM_SIZE, "", "(I)[Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$EntityInfo;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
        public static final class Companion implements Parcelable.Creator<EntityInfo> {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public EntityInfo createFromParcel(Parcel parcel) {
                AbstractC6405j.m14278f(parcel, "parcel");
                return new EntityInfo(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public EntityInfo[] newArray(int size) {
                return new EntityInfo[size];
            }
        }

        public EntityInfo(String text, String type, Rect[] rects, Point[][] polys, UnderlineInfo[] underlines, float f11, List<RemoteAction> actions) {
            AbstractC6405j.m14278f(text, "text");
            AbstractC6405j.m14278f(type, "type");
            AbstractC6405j.m14278f(rects, "rects");
            AbstractC6405j.m14278f(polys, "polys");
            AbstractC6405j.m14278f(underlines, "underlines");
            AbstractC6405j.m14278f(actions, "actions");
            this.text = text;
            this.type = type;
            this.rects = rects;
            this.polys = polys;
            this.underlines = underlines;
            this.label = -1;
            this.score = f11;
            this.actions = actions;
        }

        private final Point[] getFlattenedPoly() {
            ArrayList arrayList = new ArrayList();
            for (Point[] pointArr : this.polys) {
                AbstractC7337t.m15789s(arrayList, pointArr);
            }
            return (Point[]) arrayList.toArray(new Point[0]);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public final List<RemoteAction> getActions() {
            return this.actions;
        }

        public final Point[][] getPolys() {
            return this.polys;
        }

        public final Rect[] getRects() {
            return this.rects;
        }

        public final float getScore() {
            return this.score;
        }

        public final String getText() {
            return this.text;
        }

        public final String getType() {
            return this.type;
        }

        public final UnderlineInfo[] getUnderlines() {
            return this.underlines;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int flags) {
            Object objM20541a;
            AbstractC6405j.m14278f(parcel, "parcel");
            parcel.writeString(this.text);
            parcel.writeString(this.type);
            try {
                objM20541a = (Rect) AbstractC7329l.m15705v(this.rects);
            } catch (Throwable th2) {
                objM20541a = AbstractC11267qe.m20541a(th2);
            }
            if (objM20541a instanceof C6864m) {
                objM20541a = null;
            }
            Rect rect = (Rect) objM20541a;
            if (rect == null) {
                rect = new Rect();
            }
            Point[] flattenedPoly = getFlattenedPoly();
            parcel.writeParcelable(rect, flags);
            parcel.writeTypedArray(flattenedPoly, flags);
            parcel.writeTypedArray(this.underlines, flags);
            parcel.writeInt(this.label);
            parcel.writeFloat(this.score);
            parcel.writeTypedList(this.actions);
        }

        public EntityInfo(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            String string = parcel.readString();
            this.text = string == null ? "" : string;
            String string2 = parcel.readString();
            this.type = string2 != null ? string2 : "";
            Rect rect = (Rect) parcel.readParcelable(Rect.class.getClassLoader());
            rect = rect == null ? new Rect() : rect;
            Point[] pointArr = (Point[]) parcel.createTypedArray(Point.CREATOR);
            pointArr = pointArr == null ? new Point[0] : pointArr;
            UnderlineInfo[] underlineInfoArr = (UnderlineInfo[]) parcel.createTypedArray(UnderlineInfo.INSTANCE);
            this.underlines = underlineInfoArr == null ? new UnderlineInfo[0] : underlineInfoArr;
            this.label = parcel.readInt();
            this.score = parcel.readFloat();
            ArrayList arrayList = new ArrayList();
            this.actions = arrayList;
            parcel.readTypedList(arrayList, RemoteAction.CREATOR);
            this.rects = new Rect[]{rect};
            ArrayList arrayList2 = new ArrayList();
            int length = pointArr.length / 4;
            for (int i11 = 0; i11 < length; i11++) {
                int i12 = i11 * 4;
                arrayList2.add(new Point[]{pointArr[i12], pointArr[i12 + 1], pointArr[i12 + 2], pointArr[i12 + 3]});
            }
            this.polys = (Point[][]) arrayList2.toArray(new Point[0][]);
        }
    }
}
