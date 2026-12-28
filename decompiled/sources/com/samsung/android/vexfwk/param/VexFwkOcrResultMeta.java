package com.samsung.android.vexfwk.param;

import android.graphics.Point;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.scs.p069ai.sdkcommon.tts.C2848a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lu.InterfaceC6854c;
import p566xx.AbstractC12165o;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0005\u0014\u0015\u0016\u0017\u0018B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0002J\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000eR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0019"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMeta;", "Landroid/os/Parcelable;", "blockInfoList", "", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMeta$BlockInfo;", "<init>", "(Ljava/util/List;)V", "getBlockInfoList", "()Ljava/util/List;", "equals", "", "other", "", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "CharInfo", "WordInfo", "LineInfo", "BlockInfo", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
@InterfaceC6854c
public final class VexFwkOcrResultMeta implements Parcelable {
    private final List<BlockInfo> blockInfoList;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<VexFwkOcrResultMeta> CREATOR = new Creator();

    @Metadata(m14255d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0096\u0002J\u0006\u0010\u0016\u001a\u00020\u0017J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0017R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMeta$CharInfo;", "Landroid/os/Parcelable;", TextConst.KEY_PARAM_STRING, "", ImageConst.KEY_RECT, "Landroid/graphics/Rect;", "poly", "", "Landroid/graphics/Point;", "<init>", "(Ljava/lang/String;Landroid/graphics/Rect;[Landroid/graphics/Point;)V", "getString", "()Ljava/lang/String;", "getRect", "()Landroid/graphics/Rect;", "getPoly", "()[Landroid/graphics/Point;", "[Landroid/graphics/Point;", "equals", "", "other", "", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class CharInfo implements Parcelable {
        public static final Parcelable.Creator<CharInfo> CREATOR = new Creator();
        private final Point[] poly;
        private final Rect rect;
        private final String string;

        @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final class Creator implements Parcelable.Creator<CharInfo> {
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.os.Parcelable.Creator
            public final CharInfo createFromParcel(Parcel parcel) {
                AbstractC6405j.m14278f(parcel, "parcel");
                String string = parcel.readString();
                Rect rect = (Rect) parcel.readParcelable(CharInfo.class.getClassLoader());
                int i11 = parcel.readInt();
                Point[] pointArr = new Point[i11];
                for (int i12 = 0; i12 != i11; i12++) {
                    pointArr[i12] = parcel.readParcelable(CharInfo.class.getClassLoader());
                }
                return new CharInfo(string, rect, pointArr);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final CharInfo[] newArray(int i11) {
                return new CharInfo[i11];
            }
        }

        public CharInfo(String str, Rect rect, Point[] poly) {
            AbstractC6405j.m14278f(rect, "rect");
            AbstractC6405j.m14278f(poly, "poly");
            this.string = str;
            this.rect = rect;
            this.poly = poly;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CharInfo)) {
                return false;
            }
            CharInfo charInfo = (CharInfo) other;
            return AbstractC6405j.m14274b(this.string, charInfo.string) && AbstractC6405j.m14274b(this.rect, charInfo.rect) && Arrays.equals(this.poly, charInfo.poly);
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
        public final void writeToParcel(Parcel dest, int flags) {
            AbstractC6405j.m14278f(dest, "dest");
            dest.writeString(this.string);
            dest.writeParcelable(this.rect, flags);
            Point[] pointArr = this.poly;
            int length = pointArr.length;
            dest.writeInt(length);
            for (int i11 = 0; i11 != length; i11++) {
                dest.writeParcelable(pointArr[i11], flags);
            }
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMeta$Companion;", "Lcom/samsung/android/vexfwk/param/VexFwkParamBaseParcelable;", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMeta;", "<init>", "()V", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion extends VexFwkParamBaseParcelable<VexFwkOcrResultMeta> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            super(new C2848a(17));
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<VexFwkOcrResultMeta> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VexFwkOcrResultMeta createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            int i11 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i11);
            int iM17542c = 0;
            while (iM17542c != i11) {
                iM17542c = AbstractC8471a.m17542c(BlockInfo.CREATOR, parcel, arrayList, iM17542c, 1);
            }
            return new VexFwkOcrResultMeta(arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VexFwkOcrResultMeta[] newArray(int i11) {
            return new VexFwkOcrResultMeta[i11];
        }
    }

    @Metadata(m14255d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0096\u0002J\u0006\u0010\u001b\u001a\u00020\u001cJ\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u001cR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0013\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\""}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMeta$LineInfo;", "Landroid/os/Parcelable;", "wordInfo", "", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMeta$WordInfo;", ImageConst.KEY_RECT, "Landroid/graphics/Rect;", "poly", "", "Landroid/graphics/Point;", "<init>", "(Ljava/util/List;Landroid/graphics/Rect;[Landroid/graphics/Point;)V", "getWordInfo", "()Ljava/util/List;", "getRect", "()Landroid/graphics/Rect;", "getPoly", "()[Landroid/graphics/Point;", "[Landroid/graphics/Point;", TextConst.KEY_PARAM_STRING, "", "getString", "()Ljava/lang/String;", "equals", "", "other", "", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class LineInfo implements Parcelable {
        public static final Parcelable.Creator<LineInfo> CREATOR = new Creator();
        private final Point[] poly;
        private final Rect rect;
        private final List<WordInfo> wordInfo;

        @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final class Creator implements Parcelable.Creator<LineInfo> {
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.os.Parcelable.Creator
            public final LineInfo createFromParcel(Parcel parcel) {
                AbstractC6405j.m14278f(parcel, "parcel");
                int i11 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i11);
                int iM17542c = 0;
                while (iM17542c != i11) {
                    iM17542c = AbstractC8471a.m17542c(WordInfo.CREATOR, parcel, arrayList, iM17542c, 1);
                }
                Rect rect = (Rect) parcel.readParcelable(LineInfo.class.getClassLoader());
                int i12 = parcel.readInt();
                Point[] pointArr = new Point[i12];
                for (int i13 = 0; i13 != i12; i13++) {
                    pointArr[i13] = parcel.readParcelable(LineInfo.class.getClassLoader());
                }
                return new LineInfo(arrayList, rect, pointArr);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final LineInfo[] newArray(int i11) {
                return new LineInfo[i11];
            }
        }

        public LineInfo(List<WordInfo> wordInfo, Rect rect, Point[] poly) {
            AbstractC6405j.m14278f(wordInfo, "wordInfo");
            AbstractC6405j.m14278f(rect, "rect");
            AbstractC6405j.m14278f(poly, "poly");
            this.wordInfo = wordInfo;
            this.rect = rect;
            this.poly = poly;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LineInfo)) {
                return false;
            }
            LineInfo lineInfo = (LineInfo) other;
            if (this.wordInfo.size() != lineInfo.wordInfo.size()) {
                return false;
            }
            int size = this.wordInfo.size();
            for (int i11 = 0; i11 < size; i11++) {
                if (!this.wordInfo.get(i11).equals(lineInfo.wordInfo.get(i11))) {
                    return false;
                }
            }
            return AbstractC6405j.m14274b(this.rect, lineInfo.rect) && Arrays.equals(this.poly, lineInfo.poly);
        }

        public final Point[] getPoly() {
            return this.poly;
        }

        public final Rect getRect() {
            return this.rect;
        }

        public final String getString() {
            StringBuilder sb2 = new StringBuilder();
            Iterator<WordInfo> it = this.wordInfo.iterator();
            while (it.hasNext()) {
                sb2.append(it.next().getString());
                sb2.append(" ");
            }
            String string = sb2.toString();
            AbstractC6405j.m14277e(string, "toString(...)");
            return AbstractC12165o.m21669X(string).toString();
        }

        public final List<WordInfo> getWordInfo() {
            return this.wordInfo;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            AbstractC6405j.m14278f(dest, "dest");
            Iterator itM17558s = AbstractC8471a.m17558s(dest, this.wordInfo);
            while (itM17558s.hasNext()) {
                ((WordInfo) itM17558s.next()).writeToParcel(dest, flags);
            }
            dest.writeParcelable(this.rect, flags);
            Point[] pointArr = this.poly;
            int length = pointArr.length;
            dest.writeInt(length);
            for (int i11 = 0; i11 != length; i11++) {
                dest.writeParcelable(pointArr[i11], flags);
            }
        }
    }

    @Metadata(m14255d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0096\u0002J\u0006\u0010\u001b\u001a\u00020\u001cJ\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u001cR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0013\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\""}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMeta$WordInfo;", "Landroid/os/Parcelable;", "charInfo", "", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMeta$CharInfo;", ImageConst.KEY_RECT, "Landroid/graphics/Rect;", "poly", "", "Landroid/graphics/Point;", "<init>", "(Ljava/util/List;Landroid/graphics/Rect;[Landroid/graphics/Point;)V", "getCharInfo", "()Ljava/util/List;", "getRect", "()Landroid/graphics/Rect;", "getPoly", "()[Landroid/graphics/Point;", "[Landroid/graphics/Point;", TextConst.KEY_PARAM_STRING, "", "getString", "()Ljava/lang/String;", "equals", "", "other", "", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class WordInfo implements Parcelable {
        public static final Parcelable.Creator<WordInfo> CREATOR = new Creator();
        private final List<CharInfo> charInfo;
        private final Point[] poly;
        private final Rect rect;

        @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final class Creator implements Parcelable.Creator<WordInfo> {
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.os.Parcelable.Creator
            public final WordInfo createFromParcel(Parcel parcel) {
                AbstractC6405j.m14278f(parcel, "parcel");
                int i11 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i11);
                int iM17542c = 0;
                while (iM17542c != i11) {
                    iM17542c = AbstractC8471a.m17542c(CharInfo.CREATOR, parcel, arrayList, iM17542c, 1);
                }
                Rect rect = (Rect) parcel.readParcelable(WordInfo.class.getClassLoader());
                int i12 = parcel.readInt();
                Point[] pointArr = new Point[i12];
                for (int i13 = 0; i13 != i12; i13++) {
                    pointArr[i13] = parcel.readParcelable(WordInfo.class.getClassLoader());
                }
                return new WordInfo(arrayList, rect, pointArr);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final WordInfo[] newArray(int i11) {
                return new WordInfo[i11];
            }
        }

        public WordInfo(List<CharInfo> charInfo, Rect rect, Point[] poly) {
            AbstractC6405j.m14278f(charInfo, "charInfo");
            AbstractC6405j.m14278f(rect, "rect");
            AbstractC6405j.m14278f(poly, "poly");
            this.charInfo = charInfo;
            this.rect = rect;
            this.poly = poly;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WordInfo)) {
                return false;
            }
            WordInfo wordInfo = (WordInfo) other;
            if (this.charInfo.size() != wordInfo.charInfo.size()) {
                return false;
            }
            int size = this.charInfo.size();
            for (int i11 = 0; i11 < size; i11++) {
                if (!this.charInfo.get(i11).equals(wordInfo.charInfo.get(i11))) {
                    return false;
                }
            }
            return AbstractC6405j.m14274b(this.rect, wordInfo.rect) && Arrays.equals(this.poly, wordInfo.poly);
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

        public final String getString() {
            StringBuilder sb2 = new StringBuilder();
            Iterator<CharInfo> it = this.charInfo.iterator();
            while (it.hasNext()) {
                sb2.append(it.next().getString());
            }
            String string = sb2.toString();
            AbstractC6405j.m14277e(string, "toString(...)");
            return AbstractC12165o.m21669X(string).toString();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            AbstractC6405j.m14278f(dest, "dest");
            Iterator itM17558s = AbstractC8471a.m17558s(dest, this.charInfo);
            while (itM17558s.hasNext()) {
                ((CharInfo) itM17558s.next()).writeToParcel(dest, flags);
            }
            dest.writeParcelable(this.rect, flags);
            Point[] pointArr = this.poly;
            int length = pointArr.length;
            dest.writeInt(length);
            for (int i11 = 0; i11 != length; i11++) {
                dest.writeParcelable(pointArr[i11], flags);
            }
        }
    }

    public VexFwkOcrResultMeta(List<BlockInfo> blockInfoList) {
        AbstractC6405j.m14278f(blockInfoList, "blockInfoList");
        this.blockInfoList = blockInfoList;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VexFwkOcrResultMeta)) {
            return false;
        }
        VexFwkOcrResultMeta vexFwkOcrResultMeta = (VexFwkOcrResultMeta) other;
        if (this.blockInfoList.size() != vexFwkOcrResultMeta.blockInfoList.size()) {
            return false;
        }
        int size = this.blockInfoList.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (!this.blockInfoList.get(i11).equals(vexFwkOcrResultMeta.blockInfoList.get(i11))) {
                return false;
            }
        }
        return true;
    }

    public final List<BlockInfo> getBlockInfoList() {
        return this.blockInfoList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        AbstractC6405j.m14278f(dest, "dest");
        Iterator itM17558s = AbstractC8471a.m17558s(dest, this.blockInfoList);
        while (itM17558s.hasNext()) {
            ((BlockInfo) itM17558s.next()).writeToParcel(dest, flags);
        }
    }

    @Metadata(m14255d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B?\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0096\u0002J\u0006\u0010$\u001a\u00020\u000bJ\u0016\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u000bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001b¨\u0006*"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMeta$BlockInfo;", "Landroid/os/Parcelable;", "lineInfo", "", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMeta$LineInfo;", ImageConst.KEY_RECT, "Landroid/graphics/Rect;", "poly", "", "Landroid/graphics/Point;", "isTabular", "", "translatedText", "", "<init>", "(Ljava/util/List;Landroid/graphics/Rect;[Landroid/graphics/Point;ILjava/lang/String;)V", "getLineInfo", "()Ljava/util/List;", "getRect", "()Landroid/graphics/Rect;", "getPoly", "()[Landroid/graphics/Point;", "[Landroid/graphics/Point;", "()I", "setTabular", "(I)V", "getTranslatedText", "()Ljava/lang/String;", "setTranslatedText", "(Ljava/lang/String;)V", TextConst.KEY_PARAM_STRING, "getString", "equals", "", "other", "", "describeContents", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class BlockInfo implements Parcelable {
        public static final Parcelable.Creator<BlockInfo> CREATOR = new Creator();
        private int isTabular;
        private final List<LineInfo> lineInfo;
        private final Point[] poly;
        private final Rect rect;
        private String translatedText;

        @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final class Creator implements Parcelable.Creator<BlockInfo> {
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.os.Parcelable.Creator
            public final BlockInfo createFromParcel(Parcel parcel) {
                AbstractC6405j.m14278f(parcel, "parcel");
                int i11 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i11);
                int iM17542c = 0;
                while (iM17542c != i11) {
                    iM17542c = AbstractC8471a.m17542c(LineInfo.CREATOR, parcel, arrayList, iM17542c, 1);
                }
                Rect rect = (Rect) parcel.readParcelable(BlockInfo.class.getClassLoader());
                int i12 = parcel.readInt();
                Point[] pointArr = new Point[i12];
                for (int i13 = 0; i13 != i12; i13++) {
                    pointArr[i13] = parcel.readParcelable(BlockInfo.class.getClassLoader());
                }
                return new BlockInfo(arrayList, rect, pointArr, parcel.readInt(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final BlockInfo[] newArray(int i11) {
                return new BlockInfo[i11];
            }
        }

        public BlockInfo(List<LineInfo> lineInfo, Rect rect, Point[] poly, int i11, String translatedText) {
            AbstractC6405j.m14278f(lineInfo, "lineInfo");
            AbstractC6405j.m14278f(rect, "rect");
            AbstractC6405j.m14278f(poly, "poly");
            AbstractC6405j.m14278f(translatedText, "translatedText");
            this.lineInfo = lineInfo;
            this.rect = rect;
            this.poly = poly;
            this.isTabular = i11;
            this.translatedText = translatedText;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BlockInfo)) {
                return false;
            }
            BlockInfo blockInfo = (BlockInfo) other;
            if (this.lineInfo.size() != blockInfo.lineInfo.size()) {
                return false;
            }
            int size = this.lineInfo.size();
            for (int i11 = 0; i11 < size; i11++) {
                if (!this.lineInfo.get(i11).equals(blockInfo.lineInfo.get(i11))) {
                    return false;
                }
            }
            return AbstractC6405j.m14274b(this.rect, blockInfo.rect) && Arrays.equals(this.poly, blockInfo.poly) && this.isTabular == blockInfo.isTabular;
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

        public final String getString() {
            StringBuilder sb2 = new StringBuilder();
            Iterator<LineInfo> it = this.lineInfo.iterator();
            while (it.hasNext()) {
                sb2.append(it.next().getString());
                sb2.append("\n");
            }
            String string = sb2.toString();
            AbstractC6405j.m14277e(string, "toString(...)");
            return AbstractC12165o.m21669X(string).toString();
        }

        public final String getTranslatedText() {
            return this.translatedText;
        }

        /* JADX INFO: renamed from: isTabular, reason: from getter */
        public final int getIsTabular() {
            return this.isTabular;
        }

        public final void setTabular(int i11) {
            this.isTabular = i11;
        }

        public final void setTranslatedText(String str) {
            AbstractC6405j.m14278f(str, "<set-?>");
            this.translatedText = str;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            AbstractC6405j.m14278f(dest, "dest");
            Iterator itM17558s = AbstractC8471a.m17558s(dest, this.lineInfo);
            while (itM17558s.hasNext()) {
                ((LineInfo) itM17558s.next()).writeToParcel(dest, flags);
            }
            dest.writeParcelable(this.rect, flags);
            Point[] pointArr = this.poly;
            int length = pointArr.length;
            dest.writeInt(length);
            for (int i11 = 0; i11 != length; i11++) {
                dest.writeParcelable(pointArr[i11], flags);
            }
            dest.writeInt(this.isTabular);
            dest.writeString(this.translatedText);
        }

        public /* synthetic */ BlockInfo(List list, Rect rect, Point[] pointArr, int i11, String str, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, rect, pointArr, (i12 & 8) != 0 ? 0 : i11, (i12 & 16) != 0 ? "" : str);
        }
    }
}
