package com.samsung.android.vexfwk.param;

import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\u0018\u00002\u00020\u0001:\u0001)B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003BQ\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0012\"\u0004\b$\u0010\u0014R\u001a\u0010\u000e\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0012\"\u0004\b&\u0010\u0014R\u001a\u0010\u000f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0012\"\u0004\b(\u0010\u0014¨\u0006*"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkWineBoxInfo;", "", "<init>", "()V", "left", "", "top", "right", "bottom", "score", "", "tag", "Lcom/samsung/android/vexfwk/param/VexFwkWineBoxInfo$Tag;", IParameterKey.SRC_HEIGHT, IParameterKey.SRC_WIDTH, "trackId", "(IIIIFLcom/samsung/android/vexfwk/param/VexFwkWineBoxInfo$Tag;III)V", "getLeft", "()I", "setLeft", "(I)V", "getTop", "setTop", "getRight", "setRight", "getBottom", "setBottom", "getScore", "()F", "setScore", "(F)V", "getTag", "()Lcom/samsung/android/vexfwk/param/VexFwkWineBoxInfo$Tag;", "setTag", "(Lcom/samsung/android/vexfwk/param/VexFwkWineBoxInfo$Tag;)V", "getHeight", "setHeight", "getWidth", "setWidth", "getTrackId", "setTrackId", "Tag", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkWineBoxInfo {
    private int bottom;
    private int height;
    private int left;
    private int right;
    private float score;
    private Tag tag;
    private int top;
    private int trackId;
    private int width;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000b\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkWineBoxInfo$Tag;", "", "mValue", "", "<init>", "(Ljava/lang/String;II)V", "getMValue", "()I", "WINE", "WINE_LABEL", "INVALID", "getValue", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public enum Tag {
        WINE(0),
        WINE_LABEL(1),
        INVALID(-1);

        private final int mValue;
        private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\bH\u0007¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkWineBoxInfo$Tag$Companion;", "", "<init>", "()V", "toTag", "Lcom/samsung/android/vexfwk/param/VexFwkWineBoxInfo$Tag;", "x", "", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final Tag toTag(String x2) {
                AbstractC6405j.m14278f(x2, "x");
                if (x2.equals("Wine")) {
                    return Tag.WINE;
                }
                return x2.equals("wine_label") ? Tag.WINE_LABEL : Tag.INVALID;
            }

            private Companion() {
            }

            public final Tag toTag(int x2) {
                if (x2 == 0) {
                    return Tag.WINE;
                }
                if (x2 != 1) {
                    return Tag.INVALID;
                }
                return Tag.WINE_LABEL;
            }
        }

        Tag(int i11) {
            this.mValue = i11;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static final Tag toTag(int i11) {
            return INSTANCE.toTag(i11);
        }

        public final int getMValue() {
            return this.mValue;
        }

        public final int getValue() {
            return this.mValue;
        }

        public static final Tag toTag(String str) {
            return INSTANCE.toTag(str);
        }
    }

    public VexFwkWineBoxInfo() {
        this.tag = Tag.INVALID;
    }

    public final int getBottom() {
        return this.bottom;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getLeft() {
        return this.left;
    }

    public final int getRight() {
        return this.right;
    }

    public final float getScore() {
        return this.score;
    }

    public final Tag getTag() {
        return this.tag;
    }

    public final int getTop() {
        return this.top;
    }

    public final int getTrackId() {
        return this.trackId;
    }

    public final int getWidth() {
        return this.width;
    }

    public final void setBottom(int i11) {
        this.bottom = i11;
    }

    public final void setHeight(int i11) {
        this.height = i11;
    }

    public final void setLeft(int i11) {
        this.left = i11;
    }

    public final void setRight(int i11) {
        this.right = i11;
    }

    public final void setScore(float f11) {
        this.score = f11;
    }

    public final void setTag(Tag tag) {
        AbstractC6405j.m14278f(tag, "<set-?>");
        this.tag = tag;
    }

    public final void setTop(int i11) {
        this.top = i11;
    }

    public final void setTrackId(int i11) {
        this.trackId = i11;
    }

    public final void setWidth(int i11) {
        this.width = i11;
    }

    public VexFwkWineBoxInfo(int i11, int i12, int i13, int i14, float f11, Tag tag, int i15, int i16, int i17) {
        AbstractC6405j.m14278f(tag, "tag");
        Tag.Companion companion = Tag.INSTANCE;
        this.left = i11;
        this.top = i12;
        this.right = i13;
        this.bottom = i14;
        this.score = f11;
        this.tag = tag;
        this.height = i15;
        this.width = i16;
        this.trackId = i17;
    }
}
