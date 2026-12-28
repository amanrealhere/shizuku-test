package com.samsung.android.vexfwk.param;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import com.samsung.android.scs.p069ai.sdkcommon.tts.C2848a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.C7339v;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0004\u0015\u0016\u0017\u0018B/\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\r¨\u0006\u0019"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrAdditionalMeta;", "Landroid/os/Parcelable;", "tableInfoList", "", "Lcom/samsung/android/vexfwk/param/VexFwkOcrAdditionalMeta$TableInfo;", "lineCurveInfo", "", "isHandWritten", "<init>", "(Ljava/util/List;Ljava/util/List;Z)V", "getTableInfoList", "()Ljava/util/List;", "getLineCurveInfo", "()Z", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "TableCellInfo", "TableRowInfo", "TableInfo", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkOcrAdditionalMeta implements Parcelable {
    private final boolean isHandWritten;
    private final List<Boolean> lineCurveInfo;
    private final List<TableInfo> tableInfoList;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<VexFwkOcrAdditionalMeta> CREATOR = new Creator();

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrAdditionalMeta$Companion;", "Lcom/samsung/android/vexfwk/param/VexFwkParamBaseParcelable;", "Lcom/samsung/android/vexfwk/param/VexFwkOcrAdditionalMeta;", "<init>", "()V", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion extends VexFwkParamBaseParcelable<VexFwkOcrAdditionalMeta> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            super(new C2848a(16));
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<VexFwkOcrAdditionalMeta> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VexFwkOcrAdditionalMeta createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            int i11 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i11);
            int iM17542c = 0;
            while (iM17542c != i11) {
                iM17542c = AbstractC8471a.m17542c(TableInfo.CREATOR, parcel, arrayList, iM17542c, 1);
            }
            int i12 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i12);
            for (int i13 = 0; i13 != i12; i13++) {
                arrayList2.add(Boolean.valueOf(parcel.readInt() != 0));
            }
            return new VexFwkOcrAdditionalMeta(arrayList, arrayList2, parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VexFwkOcrAdditionalMeta[] newArray(int i11) {
            return new VexFwkOcrAdditionalMeta[i11];
        }
    }

    @Metadata(m14255d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096\u0002J\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0012R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrAdditionalMeta$TableInfo;", "Landroid/os/Parcelable;", "tableRowInfo", "", "Lcom/samsung/android/vexfwk/param/VexFwkOcrAdditionalMeta$TableRowInfo;", "tableBoundary", "Landroid/graphics/Rect;", "<init>", "(Ljava/util/List;Landroid/graphics/Rect;)V", "getTableRowInfo", "()Ljava/util/List;", "getTableBoundary", "()Landroid/graphics/Rect;", "equals", "", "other", "", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class TableInfo implements Parcelable {
        public static final Parcelable.Creator<TableInfo> CREATOR = new Creator();
        private final Rect tableBoundary;
        private final List<TableRowInfo> tableRowInfo;

        @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final class Creator implements Parcelable.Creator<TableInfo> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final TableInfo createFromParcel(Parcel parcel) {
                AbstractC6405j.m14278f(parcel, "parcel");
                int i11 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i11);
                int iM17542c = 0;
                while (iM17542c != i11) {
                    iM17542c = AbstractC8471a.m17542c(TableRowInfo.CREATOR, parcel, arrayList, iM17542c, 1);
                }
                return new TableInfo(arrayList, (Rect) parcel.readParcelable(TableInfo.class.getClassLoader()));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final TableInfo[] newArray(int i11) {
                return new TableInfo[i11];
            }
        }

        public TableInfo(List<TableRowInfo> tableRowInfo, Rect tableBoundary) {
            AbstractC6405j.m14278f(tableRowInfo, "tableRowInfo");
            AbstractC6405j.m14278f(tableBoundary, "tableBoundary");
            this.tableRowInfo = tableRowInfo;
            this.tableBoundary = tableBoundary;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TableInfo) && this.tableRowInfo.size() == ((TableInfo) other).tableRowInfo.size();
        }

        public final Rect getTableBoundary() {
            return this.tableBoundary;
        }

        public final List<TableRowInfo> getTableRowInfo() {
            return this.tableRowInfo;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            AbstractC6405j.m14278f(dest, "dest");
            Iterator itM17558s = AbstractC8471a.m17558s(dest, this.tableRowInfo);
            while (itM17558s.hasNext()) {
                ((TableRowInfo) itM17558s.next()).writeToParcel(dest, flags);
            }
            dest.writeParcelable(this.tableBoundary, flags);
        }
    }

    @Metadata(m14255d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0002J\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000eR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0014"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrAdditionalMeta$TableRowInfo;", "Landroid/os/Parcelable;", "tableCellInfo", "", "Lcom/samsung/android/vexfwk/param/VexFwkOcrAdditionalMeta$TableCellInfo;", "<init>", "(Ljava/util/List;)V", "getTableCellInfo", "()Ljava/util/List;", "equals", "", "other", "", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class TableRowInfo implements Parcelable {
        public static final Parcelable.Creator<TableRowInfo> CREATOR = new Creator();
        private final List<TableCellInfo> tableCellInfo;

        @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final class Creator implements Parcelable.Creator<TableRowInfo> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final TableRowInfo createFromParcel(Parcel parcel) {
                AbstractC6405j.m14278f(parcel, "parcel");
                int i11 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i11);
                int iM17542c = 0;
                while (iM17542c != i11) {
                    iM17542c = AbstractC8471a.m17542c(TableCellInfo.CREATOR, parcel, arrayList, iM17542c, 1);
                }
                return new TableRowInfo(arrayList);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final TableRowInfo[] newArray(int i11) {
                return new TableRowInfo[i11];
            }
        }

        public TableRowInfo(List<TableCellInfo> tableCellInfo) {
            AbstractC6405j.m14278f(tableCellInfo, "tableCellInfo");
            this.tableCellInfo = tableCellInfo;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TableRowInfo) && this.tableCellInfo.size() == ((TableRowInfo) other).tableCellInfo.size();
        }

        public final List<TableCellInfo> getTableCellInfo() {
            return this.tableCellInfo;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            AbstractC6405j.m14278f(dest, "dest");
            Iterator itM17558s = AbstractC8471a.m17558s(dest, this.tableCellInfo);
            while (itM17558s.hasNext()) {
                ((TableCellInfo) itM17558s.next()).writeToParcel(dest, flags);
            }
        }
    }

    public VexFwkOcrAdditionalMeta(List<TableInfo> tableInfoList, List<Boolean> lineCurveInfo, boolean z9) {
        AbstractC6405j.m14278f(tableInfoList, "tableInfoList");
        AbstractC6405j.m14278f(lineCurveInfo, "lineCurveInfo");
        this.tableInfoList = tableInfoList;
        this.lineCurveInfo = lineCurveInfo;
        this.isHandWritten = z9;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final List<Boolean> getLineCurveInfo() {
        return this.lineCurveInfo;
    }

    public final List<TableInfo> getTableInfoList() {
        return this.tableInfoList;
    }

    /* JADX INFO: renamed from: isHandWritten, reason: from getter */
    public final boolean getIsHandWritten() {
        return this.isHandWritten;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        AbstractC6405j.m14278f(dest, "dest");
        Iterator itM17558s = AbstractC8471a.m17558s(dest, this.tableInfoList);
        while (itM17558s.hasNext()) {
            ((TableInfo) itM17558s.next()).writeToParcel(dest, flags);
        }
        Iterator itM17558s2 = AbstractC8471a.m17558s(dest, this.lineCurveInfo);
        while (itM17558s2.hasNext()) {
            dest.writeInt(((Boolean) itM17558s2.next()).booleanValue() ? 1 : 0);
        }
        dest.writeInt(this.isHandWritten ? 1 : 0);
    }

    @Metadata(m14255d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0096\u0002J\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrAdditionalMeta$TableCellInfo;", "Landroid/os/Parcelable;", "cellBoundary", "Landroid/graphics/Rect;", "cellText", "", "<init>", "(Landroid/graphics/Rect;Ljava/lang/String;)V", "getCellBoundary", "()Landroid/graphics/Rect;", "getCellText", "()Ljava/lang/String;", "equals", "", "other", "", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class TableCellInfo implements Parcelable {
        public static final Parcelable.Creator<TableCellInfo> CREATOR = new Creator();
        private final Rect cellBoundary;
        private final String cellText;

        @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final class Creator implements Parcelable.Creator<TableCellInfo> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final TableCellInfo createFromParcel(Parcel parcel) {
                AbstractC6405j.m14278f(parcel, "parcel");
                return new TableCellInfo((Rect) parcel.readParcelable(TableCellInfo.class.getClassLoader()), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final TableCellInfo[] newArray(int i11) {
                return new TableCellInfo[i11];
            }
        }

        public TableCellInfo(Rect cellBoundary, String cellText) {
            AbstractC6405j.m14278f(cellBoundary, "cellBoundary");
            AbstractC6405j.m14278f(cellText, "cellText");
            this.cellBoundary = cellBoundary;
            this.cellText = cellText;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TableCellInfo)) {
                return false;
            }
            TableCellInfo tableCellInfo = (TableCellInfo) other;
            return AbstractC6405j.m14274b(this.cellText, tableCellInfo.cellText) && AbstractC6405j.m14274b(this.cellBoundary, tableCellInfo.cellBoundary);
        }

        public final Rect getCellBoundary() {
            return this.cellBoundary;
        }

        public final String getCellText() {
            return this.cellText;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            AbstractC6405j.m14278f(dest, "dest");
            dest.writeParcelable(this.cellBoundary, flags);
            dest.writeString(this.cellText);
        }

        public /* synthetic */ TableCellInfo(Rect rect, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(rect, (i11 & 2) != 0 ? "" : str);
        }
    }

    public /* synthetic */ VexFwkOcrAdditionalMeta(List list, List list2, boolean z9, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i11 & 2) != 0 ? C7339v.f30921a : list2, (i11 & 4) != 0 ? false : z9);
    }
}
