package com.samsung.android.aidrawing.imagen.data.param.imagen;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Keep
@Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/data/param/imagen/EditConfig;", "", "editMode", "", "guidanceScale", "", "<init>", "(Ljava/lang/String;I)V", "getEditMode", "()Ljava/lang/String;", "getGuidanceScale", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class EditConfig {
    private final String editMode;
    private final int guidanceScale;

    public EditConfig(String editMode, int i11) {
        AbstractC6405j.m14278f(editMode, "editMode");
        this.editMode = editMode;
        this.guidanceScale = i11;
    }

    public static /* synthetic */ EditConfig copy$default(EditConfig editConfig, String str, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = editConfig.editMode;
        }
        if ((i12 & 2) != 0) {
            i11 = editConfig.guidanceScale;
        }
        return editConfig.copy(str, i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEditMode() {
        return this.editMode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getGuidanceScale() {
        return this.guidanceScale;
    }

    public final EditConfig copy(String editMode, int guidanceScale) {
        AbstractC6405j.m14278f(editMode, "editMode");
        return new EditConfig(editMode, guidanceScale);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EditConfig)) {
            return false;
        }
        EditConfig editConfig = (EditConfig) other;
        return AbstractC6405j.m14274b(this.editMode, editConfig.editMode) && this.guidanceScale == editConfig.guidanceScale;
    }

    public final String getEditMode() {
        return this.editMode;
    }

    public final int getGuidanceScale() {
        return this.guidanceScale;
    }

    public int hashCode() {
        return Integer.hashCode(this.guidanceScale) + (this.editMode.hashCode() * 31);
    }

    public String toString() {
        return "EditConfig(editMode=" + this.editMode + ", guidanceScale=" + this.guidanceScale + ")";
    }
}
