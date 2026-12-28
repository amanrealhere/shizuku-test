package com.samsung.android.scs.p069ai.sdkcommon.image.localization;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class BoundaryInternal implements Parcelable {
    public static final Parcelable.Creator<BoundaryInternal> CREATOR = new Parcelable.Creator<BoundaryInternal>() { // from class: com.samsung.android.scs.ai.sdkcommon.image.localization.BoundaryInternal.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BoundaryInternal createFromParcel(Parcel parcel) {
            return BoundaryInternal.readBoundaryRectsFromParcel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BoundaryInternal[] newArray(int i11) {
            return new BoundaryInternal[i11];
        }
    };
    private Rect mBlockRect;
    private int mBlockType;
    private List<BoundaryInternal> mChildBlocks;

    private BoundaryInternal() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static BoundaryInternal readBoundaryRectsFromParcel(Parcel parcel) {
        BoundaryInternal boundaryInternal = new BoundaryInternal();
        boundaryInternal.mBlockRect = new Rect(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
        boundaryInternal.mBlockType = parcel.readInt();
        int i11 = parcel.readInt();
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < i11; i12++) {
            arrayList.add(readBoundaryRectsFromParcel(parcel));
        }
        boundaryInternal.mChildBlocks = arrayList;
        return boundaryInternal;
    }

    private void writeBoundaryRectsToParcel(Parcel parcel, BoundaryInternal boundaryInternal) {
        parcel.writeInt(boundaryInternal.mBlockRect.left);
        parcel.writeInt(boundaryInternal.mBlockRect.top);
        parcel.writeInt(boundaryInternal.mBlockRect.right);
        parcel.writeInt(boundaryInternal.mBlockRect.bottom);
        parcel.writeInt(boundaryInternal.mBlockType);
        List<BoundaryInternal> list = boundaryInternal.mChildBlocks;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(list.size());
        if (boundaryInternal.mChildBlocks.size() > 0) {
            Iterator<BoundaryInternal> it = boundaryInternal.mChildBlocks.iterator();
            while (it.hasNext()) {
                writeBoundaryRectsToParcel(parcel, it.next());
            }
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Rect getBlockRect() {
        return this.mBlockRect;
    }

    public int getBlockType() {
        return this.mBlockType;
    }

    public List<BoundaryInternal> getChildBlocks() {
        return this.mChildBlocks;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        writeBoundaryRectsToParcel(parcel, this);
    }

    public BoundaryInternal(Rect rect, int i11, List<BoundaryInternal> list) {
        this.mBlockRect = rect;
        this.mBlockType = i11;
        this.mChildBlocks = list;
    }
}
