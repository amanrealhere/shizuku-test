package com.samsung.android.aidrawing.imagen.data.param;

import ad.InterfaceC0241b;
import androidx.annotation.Keep;
import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
@Keep
@Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0001¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0001HÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0001HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/data/param/EditParams;", "", "sampleCount", "", "negativePrompt", "", "guidanceScale", "editConfig", "<init>", "(ILjava/lang/String;ILjava/lang/Object;)V", "getSampleCount", "()I", "getNegativePrompt", "()Ljava/lang/String;", "getGuidanceScale", "getEditConfig", "()Ljava/lang/Object;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class EditParams {
    private final Object editConfig;

    @InterfaceC0241b("guidanceScale")
    private final int guidanceScale;

    @InterfaceC0241b("negativePrompt")
    private final String negativePrompt;

    @InterfaceC0241b("sampleCount")
    private final int sampleCount;

    public EditParams() {
        this(0, null, 0, null, 15, null);
    }

    public static /* synthetic */ EditParams copy$default(EditParams editParams, int i11, String str, int i12, Object obj, int i13, Object obj2) {
        if ((i13 & 1) != 0) {
            i11 = editParams.sampleCount;
        }
        if ((i13 & 2) != 0) {
            str = editParams.negativePrompt;
        }
        if ((i13 & 4) != 0) {
            i12 = editParams.guidanceScale;
        }
        if ((i13 & 8) != 0) {
            obj = editParams.editConfig;
        }
        return editParams.copy(i11, str, i12, obj);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSampleCount() {
        return this.sampleCount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNegativePrompt() {
        return this.negativePrompt;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getGuidanceScale() {
        return this.guidanceScale;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Object getEditConfig() {
        return this.editConfig;
    }

    public final EditParams copy(int sampleCount, String negativePrompt, int guidanceScale, Object editConfig) {
        AbstractC6405j.m14278f(negativePrompt, "negativePrompt");
        AbstractC6405j.m14278f(editConfig, "editConfig");
        return new EditParams(sampleCount, negativePrompt, guidanceScale, editConfig);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EditParams)) {
            return false;
        }
        EditParams editParams = (EditParams) other;
        return this.sampleCount == editParams.sampleCount && AbstractC6405j.m14274b(this.negativePrompt, editParams.negativePrompt) && this.guidanceScale == editParams.guidanceScale && AbstractC6405j.m14274b(this.editConfig, editParams.editConfig);
    }

    public final Object getEditConfig() {
        return this.editConfig;
    }

    public final int getGuidanceScale() {
        return this.guidanceScale;
    }

    public final String getNegativePrompt() {
        return this.negativePrompt;
    }

    public final int getSampleCount() {
        return this.sampleCount;
    }

    public int hashCode() {
        return this.editConfig.hashCode() + AbstractC2834b.m8485b(this.guidanceScale, AbstractC6317a.m14159c(Integer.hashCode(this.sampleCount) * 31, 31, this.negativePrompt), 31);
    }

    public String toString() {
        int i11 = this.sampleCount;
        String str = this.negativePrompt;
        int i12 = this.guidanceScale;
        Object obj = this.editConfig;
        StringBuilder sbM8499p = AbstractC2834b.m8499p("EditParams(sampleCount=", i11, ", negativePrompt=", str, ", guidanceScale=");
        sbM8499p.append(i12);
        sbM8499p.append(", editConfig=");
        sbM8499p.append(obj);
        sbM8499p.append(")");
        return sbM8499p.toString();
    }

    public EditParams(int i11, String negativePrompt, int i12, Object editConfig) {
        AbstractC6405j.m14278f(negativePrompt, "negativePrompt");
        AbstractC6405j.m14278f(editConfig, "editConfig");
        this.sampleCount = i11;
        this.negativePrompt = negativePrompt;
        this.guidanceScale = i12;
        this.editConfig = editConfig;
    }

    public /* synthetic */ EditParams(int i11, String str, int i12, String str2, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? 4 : i11, (i13 & 2) != 0 ? "" : str, (i13 & 4) != 0 ? 60 : i12, (i13 & 8) != 0 ? "" : str2);
    }
}
