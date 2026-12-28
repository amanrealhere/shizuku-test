package com.samsung.android.core.p063ai.sdkcommon;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7332o;
import mu.C7339v;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 +2\u00020\u0001:\u0001+B?\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003¢\u0006\u0004\b\u000b\u0010\fB\t\b\u0016¢\u0006\u0004\b\u000b\u0010\rB\u0017\b\u0016\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u000b\u0010\u000eB3\b\u0016\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\u0004\b\u000b\u0010\u000fB%\b\u0016\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\u0004\b\u000b\u0010\u0010B!\b\u0016\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0012B\u0011\b\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u000b\u0010\u0015J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\nH\u0016J\b\u0010\u001f\u001a\u00020\nH\u0016J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\n0\u0003HÆ\u0003JI\u0010$\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003HÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020\nHÖ\u0001J\t\u0010*\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017¨\u0006,"}, m14256d2 = {"Lcom/samsung/android/core/ai/sdkcommon/TaskIOTensor;", "Landroid/os/Parcelable;", "promptIDs", "", "", "mPrompts", "Lcom/samsung/android/core/ai/sdkcommon/PromptTensor;", "mTensors", "Lcom/samsung/android/core/ai/sdkcommon/ImageTensor;", "mTokenIds", "", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "()V", "(Ljava/util/List;)V", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "(Ljava/util/List;Ljava/util/List;)V", "dummy", "(Ljava/util/List;Ljava/lang/String;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getPromptIDs", "()Ljava/util/List;", "getMPrompts", "getMTensors", "getMTokenIds", "writeToParcel", "", "dest", "flags", "describeContents", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "Companion", "scs-ai-4.0.76_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class TaskIOTensor implements Parcelable {
    private final List<PromptTensor> mPrompts;
    private final List<ImageTensor> mTensors;
    private final List<Integer> mTokenIds;
    private final List<String> promptIDs;
    public static final Parcelable.Creator<TaskIOTensor> CREATOR = new Parcelable.Creator<TaskIOTensor>() { // from class: com.samsung.android.core.ai.sdkcommon.TaskIOTensor$Companion$CREATOR$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TaskIOTensor createFromParcel(Parcel source) {
            AbstractC6405j.m14278f(source, "source");
            return new TaskIOTensor(source, (DefaultConstructorMarker) null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TaskIOTensor[] newArray(int size) {
            return new TaskIOTensor[size];
        }
    };

    public /* synthetic */ TaskIOTensor(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
        this(parcel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TaskIOTensor copy$default(TaskIOTensor taskIOTensor, List list, List list2, List list3, List list4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = taskIOTensor.promptIDs;
        }
        if ((i11 & 2) != 0) {
            list2 = taskIOTensor.mPrompts;
        }
        if ((i11 & 4) != 0) {
            list3 = taskIOTensor.mTensors;
        }
        if ((i11 & 8) != 0) {
            list4 = taskIOTensor.mTokenIds;
        }
        return taskIOTensor.copy(list, list2, list3, list4);
    }

    public final List<String> component1() {
        return this.promptIDs;
    }

    public final List<PromptTensor> component2() {
        return this.mPrompts;
    }

    public final List<ImageTensor> component3() {
        return this.mTensors;
    }

    public final List<Integer> component4() {
        return this.mTokenIds;
    }

    public final TaskIOTensor copy(List<String> promptIDs, List<PromptTensor> mPrompts, List<ImageTensor> mTensors, List<Integer> mTokenIds) {
        AbstractC6405j.m14278f(promptIDs, "promptIDs");
        AbstractC6405j.m14278f(mPrompts, "mPrompts");
        AbstractC6405j.m14278f(mTensors, "mTensors");
        AbstractC6405j.m14278f(mTokenIds, "mTokenIds");
        return new TaskIOTensor(promptIDs, mPrompts, mTensors, mTokenIds);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        ImageTensor imageTensor = (ImageTensor) AbstractC7332o.m15722J(this.mTensors);
        if (imageTensor != null) {
            return imageTensor.describeContents();
        }
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TaskIOTensor)) {
            return false;
        }
        TaskIOTensor taskIOTensor = (TaskIOTensor) other;
        return AbstractC6405j.m14274b(this.promptIDs, taskIOTensor.promptIDs) && AbstractC6405j.m14274b(this.mPrompts, taskIOTensor.mPrompts) && AbstractC6405j.m14274b(this.mTensors, taskIOTensor.mTensors) && AbstractC6405j.m14274b(this.mTokenIds, taskIOTensor.mTokenIds);
    }

    public final List<PromptTensor> getMPrompts() {
        return this.mPrompts;
    }

    public final List<ImageTensor> getMTensors() {
        return this.mTensors;
    }

    public final List<Integer> getMTokenIds() {
        return this.mTokenIds;
    }

    public final List<String> getPromptIDs() {
        return this.promptIDs;
    }

    public int hashCode() {
        return this.mTokenIds.hashCode() + AbstractC8471a.m17541b(AbstractC8471a.m17541b(this.promptIDs.hashCode() * 31, 31, this.mPrompts), 31, this.mTensors);
    }

    public String toString() {
        return "TaskIOTensor(promptIDs=" + this.promptIDs + ", mPrompts=" + this.mPrompts + ", mTensors=" + this.mTensors + ", mTokenIds=" + this.mTokenIds + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        AbstractC6405j.m14278f(dest, "dest");
        dest.writeStringList(this.promptIDs);
        dest.writeTypedList(this.mPrompts);
        dest.writeTypedList(this.mTensors);
        dest.writeList(this.mTokenIds);
    }

    public TaskIOTensor(List<String> promptIDs, List<PromptTensor> mPrompts, List<ImageTensor> mTensors, List<Integer> mTokenIds) {
        AbstractC6405j.m14278f(promptIDs, "promptIDs");
        AbstractC6405j.m14278f(mPrompts, "mPrompts");
        AbstractC6405j.m14278f(mTensors, "mTensors");
        AbstractC6405j.m14278f(mTokenIds, "mTokenIds");
        this.promptIDs = promptIDs;
        this.mPrompts = mPrompts;
        this.mTensors = mTensors;
        this.mTokenIds = mTokenIds;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TaskIOTensor() {
        C7339v c7339v = C7339v.f30921a;
        this(c7339v, c7339v, c7339v, c7339v);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TaskIOTensor(List<PromptTensor> mPrompts) {
        AbstractC6405j.m14278f(mPrompts, "mPrompts");
        C7339v c7339v = C7339v.f30921a;
        this(c7339v, mPrompts, c7339v, c7339v);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TaskIOTensor(List<String> promptIDs, List<PromptTensor> mPrompts, List<ImageTensor> mTensors) {
        this(promptIDs, mPrompts, mTensors, C7339v.f30921a);
        AbstractC6405j.m14278f(promptIDs, "promptIDs");
        AbstractC6405j.m14278f(mPrompts, "mPrompts");
        AbstractC6405j.m14278f(mTensors, "mTensors");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TaskIOTensor(List<String> promptIDs, List<ImageTensor> mTensors) {
        AbstractC6405j.m14278f(promptIDs, "promptIDs");
        AbstractC6405j.m14278f(mTensors, "mTensors");
        C7339v c7339v = C7339v.f30921a;
        this(promptIDs, c7339v, mTensors, c7339v);
    }

    public /* synthetic */ TaskIOTensor(List list, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((List<Integer>) list, (i11 & 2) != 0 ? "" : str);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TaskIOTensor(List<Integer> mTokenIds, String dummy) {
        AbstractC6405j.m14278f(mTokenIds, "mTokenIds");
        AbstractC6405j.m14278f(dummy, "dummy");
        C7339v c7339v = C7339v.f30921a;
        this(c7339v, c7339v, c7339v, mTokenIds);
    }

    private TaskIOTensor(Parcel parcel) {
        List listCreateStringArrayList = parcel.createStringArrayList();
        List list = C7339v.f30921a;
        listCreateStringArrayList = listCreateStringArrayList == null ? list : listCreateStringArrayList;
        List listCreateTypedArrayList = parcel.createTypedArrayList(PromptTensor.CREATOR);
        listCreateTypedArrayList = listCreateTypedArrayList == null ? list : listCreateTypedArrayList;
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(ImageTensor.CREATOR);
        list = arrayListCreateTypedArrayList != null ? arrayListCreateTypedArrayList : list;
        ArrayList arrayList = new ArrayList();
        parcel.readList(arrayList, Integer.TYPE.getClassLoader());
        this((List<String>) listCreateStringArrayList, (List<PromptTensor>) listCreateTypedArrayList, (List<ImageTensor>) list, arrayList);
    }
}
