package com.samsung.android.spen.pen.paintingcore;

import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0016\u0017J\b\u0010\u0011\u001a\u00020\u0012H&J\u0012\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H&R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\u0005\"\u0004\b\n\u0010\u0007R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\fX¦\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0018"}, m14256d2 = {"Lcom/samsung/android/spen/pen/paintingcore/SpenIPaintingPositioner;", "", "minScale", "", "getMinScale", "()F", "setMinScale", "(F)V", "maxScale", "getMaxScale", "setMaxScale", "contentScaleMode", "Lcom/samsung/android/spen/pen/paintingcore/SpenIPaintingPositioner$ContentScaleMode;", "getContentScaleMode", "()Lcom/samsung/android/spen/pen/paintingcore/SpenIPaintingPositioner$ContentScaleMode;", "setContentScaleMode", "(Lcom/samsung/android/spen/pen/paintingcore/SpenIPaintingPositioner$ContentScaleMode;)V", "lockRotation", "", "setPositionChangedListener", "listener", "Lcom/samsung/android/spen/pen/paintingcore/SpenIPaintingPositioner$PositionChangedListener;", "ContentScaleMode", "PositionChangedListener", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface SpenIPaintingPositioner {

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/spen/pen/paintingcore/SpenIPaintingPositioner$ContentScaleMode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "FIT_WIDTH", "FIT_HEIGHT", "FIT_OPTIMAL", "MATCH_PIXEL", "Companion", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public enum ContentScaleMode {
        FIT_WIDTH(0),
        FIT_HEIGHT(1),
        FIT_OPTIMAL(2),
        MATCH_PIXEL(3);

        private final int value;
        private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/spen/pen/paintingcore/SpenIPaintingPositioner$ContentScaleMode$Companion;", "", "<init>", "()V", "valueOf", "Lcom/samsung/android/spen/pen/paintingcore/SpenIPaintingPositioner$ContentScaleMode;", "value", "", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final ContentScaleMode valueOf(int value) {
                Object next;
                Iterator<E> it = ContentScaleMode.getEntries().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((ContentScaleMode) next).getValue() != value);
                ContentScaleMode contentScaleMode = (ContentScaleMode) next;
                return contentScaleMode == null ? ContentScaleMode.MATCH_PIXEL : contentScaleMode;
            }

            private Companion() {
            }
        }

        ContentScaleMode(int i11) {
            this.value = i11;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H&¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/spen/pen/paintingcore/SpenIPaintingPositioner$PositionChangedListener;", "", "onPositionChanged", "", "tX", "", "tY", WiggleAnimationConfig.KEY_SCALE, "rotation", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public interface PositionChangedListener {
        void onPositionChanged(float tX, float tY, float scale, float rotation);
    }

    ContentScaleMode getContentScaleMode();

    float getMaxScale();

    float getMinScale();

    void lockRotation();

    void setContentScaleMode(ContentScaleMode contentScaleMode);

    void setMaxScale(float f11);

    void setMinScale(float f11);

    void setPositionChangedListener(PositionChangedListener listener);
}
