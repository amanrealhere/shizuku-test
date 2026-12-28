package com.samsung.android.app.sdk.deepsky.textextraction.selectionui.handle;

import androidx.fragment.app.C0436e0;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.handle.draw.EndHandle;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.handle.draw.HandleDrawStrategy;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.handle.draw.MovingEndHandle;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.handle.draw.MovingRtlEndHandle;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.handle.draw.MovingRtlStartHandle;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.handle.draw.MovingStartHandle;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.handle.draw.RtlEndHandle;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.handle.draw.RtlStartHandle;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.handle.draw.StartHandle;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/handle/HandleDrawStrategyFactory;", "", "<init>", "()V", "createDrawStrategy", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/handle/draw/HandleDrawStrategy;", "handleType", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/handle/Handle$HandleType;", "movingState", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/handle/Handle$MovingState;", "isMovingHandleEnabled", "", "isLeftToRight", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class HandleDrawStrategyFactory {
    public static final HandleDrawStrategyFactory INSTANCE = new HandleDrawStrategyFactory();

    @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Handle.HandleType.values().length];
            try {
                iArr[Handle.HandleType.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Handle.HandleType.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private HandleDrawStrategyFactory() {
    }

    public final HandleDrawStrategy createDrawStrategy(Handle.HandleType handleType, Handle.MovingState movingState, boolean isMovingHandleEnabled, boolean isLeftToRight) {
        AbstractC6405j.m14278f(handleType, "handleType");
        AbstractC6405j.m14278f(movingState, "movingState");
        if (isMovingHandleEnabled && movingState == Handle.MovingState.MOVING) {
            if (isLeftToRight) {
                int i11 = WhenMappings.$EnumSwitchMapping$0[handleType.ordinal()];
                if (i11 == 1) {
                    return new MovingStartHandle();
                }
                if (i11 == 2) {
                    return new MovingEndHandle();
                }
                throw new C0436e0(7);
            }
            int i12 = WhenMappings.$EnumSwitchMapping$0[handleType.ordinal()];
            if (i12 == 1) {
                return new MovingRtlStartHandle();
            }
            if (i12 == 2) {
                return new MovingRtlEndHandle();
            }
            throw new C0436e0(7);
        }
        if (isLeftToRight) {
            int i13 = WhenMappings.$EnumSwitchMapping$0[handleType.ordinal()];
            if (i13 == 1) {
                return new StartHandle();
            }
            if (i13 == 2) {
                return new EndHandle();
            }
            throw new C0436e0(7);
        }
        int i14 = WhenMappings.$EnumSwitchMapping$0[handleType.ordinal()];
        if (i14 == 1) {
            return new RtlStartHandle();
        }
        if (i14 == 2) {
            return new RtlEndHandle();
        }
        throw new C0436e0(7);
    }
}
