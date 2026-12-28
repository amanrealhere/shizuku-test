package com.samsung.android.app.smartcapture.pinscreen.model;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/model/FileSaveResponse;", "", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class FileSaveResponse {

    /* JADX INFO: renamed from: a */
    public final boolean f13747a;

    /* JADX INFO: renamed from: b */
    public final String f13748b;

    public FileSaveResponse(boolean z9, String imageFilePath) {
        AbstractC6405j.m14278f(imageFilePath, "imageFilePath");
        this.f13747a = z9;
        this.f13748b = imageFilePath;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FileSaveResponse)) {
            return false;
        }
        FileSaveResponse fileSaveResponse = (FileSaveResponse) obj;
        return this.f13747a == fileSaveResponse.f13747a && AbstractC6405j.m14274b(this.f13748b, fileSaveResponse.f13748b);
    }

    public final int hashCode() {
        return this.f13748b.hashCode() + (Boolean.hashCode(this.f13747a) * 31);
    }

    public final String toString() {
        return "FileSaveResponse(isSaved=" + this.f13747a + ", imageFilePath=" + this.f13748b + ")";
    }
}
