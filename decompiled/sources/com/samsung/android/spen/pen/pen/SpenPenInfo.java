package com.samsung.android.spen.pen.pen;

import com.samsung.android.settings.search.provider.SearchIndexablesContract;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\t¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/spen/pen/pen/SpenPenInfo;", "", "<init>", "()V", "name", "", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", SearchIndexablesContract.BaseColumns.COLUMN_CLASS_NAME, "getClassName", "setClassName", "version", "", "getVersion", "()I", "setVersion", "(I)V", "iconImageUri", "getIconImageUri", "setIconImageUri", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class SpenPenInfo {
    private String className;
    private String iconImageUri;
    private String name;
    private int version;

    public final String getClassName() {
        return this.className;
    }

    public final String getIconImageUri() {
        return this.iconImageUri;
    }

    public final String getName() {
        return this.name;
    }

    public final int getVersion() {
        return this.version;
    }

    public final void setClassName(String str) {
        this.className = str;
    }

    public final void setIconImageUri(String str) {
        this.iconImageUri = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setVersion(int i11) {
        this.version = i11;
    }
}
