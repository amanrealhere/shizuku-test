package com.samsung.android.app.sdk.deepsky.objectcapture.p056ui;

import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.settings.external.DynamicActionBar.DynamicActionBarProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J;\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010!\u001a\u00020\b2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\t\u0010$\u001a\u00020\u0006HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\t\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0017\"\u0004\b\u001a\u0010\u0019¨\u0006%"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ToolbarMenuItem;", "", "id", "", "order", "title", "", "useDefaultOption", "", "isEnabled", "<init>", "(IILjava/lang/String;ZZ)V", "getId", "()I", "setId", "(I)V", "getOrder", "setOrder", DynamicActionBarProvider.METHOD_GET_DATA, "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getUseDefaultOption", "()Z", "setUseDefaultOption", "(Z)V", "setEnabled", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class ToolbarMenuItem {
    private int id;
    private boolean isEnabled;
    private int order;
    private String title;
    private boolean useDefaultOption;

    public ToolbarMenuItem(int i11, int i12, String title, boolean z9, boolean z11) {
        AbstractC6405j.m14278f(title, "title");
        this.id = i11;
        this.order = i12;
        this.title = title;
        this.useDefaultOption = z9;
        this.isEnabled = z11;
    }

    public static /* synthetic */ ToolbarMenuItem copy$default(ToolbarMenuItem toolbarMenuItem, int i11, int i12, String str, boolean z9, boolean z11, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = toolbarMenuItem.id;
        }
        if ((i13 & 2) != 0) {
            i12 = toolbarMenuItem.order;
        }
        if ((i13 & 4) != 0) {
            str = toolbarMenuItem.title;
        }
        if ((i13 & 8) != 0) {
            z9 = toolbarMenuItem.useDefaultOption;
        }
        if ((i13 & 16) != 0) {
            z11 = toolbarMenuItem.isEnabled;
        }
        boolean z12 = z11;
        String str2 = str;
        return toolbarMenuItem.copy(i11, i12, str2, z9, z12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getOrder() {
        return this.order;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getUseDefaultOption() {
        return this.useDefaultOption;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    public final ToolbarMenuItem copy(int id2, int order, String title, boolean useDefaultOption, boolean isEnabled) {
        AbstractC6405j.m14278f(title, "title");
        return new ToolbarMenuItem(id2, order, title, useDefaultOption, isEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ToolbarMenuItem)) {
            return false;
        }
        ToolbarMenuItem toolbarMenuItem = (ToolbarMenuItem) other;
        return this.id == toolbarMenuItem.id && this.order == toolbarMenuItem.order && AbstractC6405j.m14274b(this.title, toolbarMenuItem.title) && this.useDefaultOption == toolbarMenuItem.useDefaultOption && this.isEnabled == toolbarMenuItem.isEnabled;
    }

    public final int getId() {
        return this.id;
    }

    public final int getOrder() {
        return this.order;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean getUseDefaultOption() {
        return this.useDefaultOption;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isEnabled) + AbstractC0073a.m151c(AbstractC6317a.m14159c(AbstractC2834b.m8485b(this.order, Integer.hashCode(this.id) * 31, 31), 31, this.title), 31, this.useDefaultOption);
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    public final void setEnabled(boolean z9) {
        this.isEnabled = z9;
    }

    public final void setId(int i11) {
        this.id = i11;
    }

    public final void setOrder(int i11) {
        this.order = i11;
    }

    public final void setTitle(String str) {
        AbstractC6405j.m14278f(str, "<set-?>");
        this.title = str;
    }

    public final void setUseDefaultOption(boolean z9) {
        this.useDefaultOption = z9;
    }

    public String toString() {
        int i11 = this.id;
        int i12 = this.order;
        String str = this.title;
        boolean z9 = this.useDefaultOption;
        boolean z11 = this.isEnabled;
        StringBuilder sbM8502s = AbstractC2834b.m8502s("ToolbarMenuItem(id=", ", order=", ", title=", i11, i12);
        sbM8502s.append(str);
        sbM8502s.append(", useDefaultOption=");
        sbM8502s.append(z9);
        sbM8502s.append(", isEnabled=");
        sbM8502s.append(z11);
        sbM8502s.append(")");
        return sbM8502s.toString();
    }

    public /* synthetic */ ToolbarMenuItem(int i11, int i12, String str, boolean z9, boolean z11, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, i12, str, z9, (i13 & 16) != 0 ? true : z11);
    }
}
