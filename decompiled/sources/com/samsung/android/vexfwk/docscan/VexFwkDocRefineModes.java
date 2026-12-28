package com.samsung.android.vexfwk.docscan;

import com.samsung.android.vexfwk.param.VexFwkDocumentRefinerModes;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/vexfwk/docscan/VexFwkDocRefineModes;", "", "<init>", "()V", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkDocRefineModes {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0003\f\r\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\u000f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/docscan/VexFwkDocRefineModes$Companion;", "", "<init>", "()V", "fromIntToEnhancementMode", "Lcom/samsung/android/vexfwk/docscan/VexFwkDocRefineModes$Companion$EnhancementMode;", "value", "", "fromIntToColorFilterType", "Lcom/samsung/android/vexfwk/docscan/VexFwkDocRefineModes$Companion$ColorFilterType;", "fromIntToTaskType", "Lcom/samsung/android/vexfwk/docscan/VexFwkDocRefineModes$Companion$TaskType;", "EnhancementMode", "ColorFilterType", "TaskType", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {

        @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/docscan/VexFwkDocRefineModes$Companion$ColorFilterType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "COLOR_FILTER_NONE", "COLOR_FILTER_LIGHT_AUTO", "COLOR_FILTER_GRAY", "COLOR_FILTER_BLACK_AND_WHITE", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public enum ColorFilterType {
            COLOR_FILTER_NONE(0),
            COLOR_FILTER_LIGHT_AUTO(1),
            COLOR_FILTER_GRAY(2),
            COLOR_FILTER_BLACK_AND_WHITE(3);

            private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());
            private final int value;

            ColorFilterType(int i11) {
                this.value = i11;
            }

            public static EnumEntries getEntries() {
                return $ENTRIES;
            }

            public final int getValue() {
                return this.value;
            }
        }

        @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/vexfwk/docscan/VexFwkDocRefineModes$Companion$EnhancementMode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "OFF", "ON", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public enum EnhancementMode {
            OFF(0),
            ON(1);

            private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());
            private final int value;

            EnhancementMode(int i11) {
                this.value = i11;
            }

            public static EnumEntries getEntries() {
                return $ENTRIES;
            }

            public final int getValue() {
                return this.value;
            }
        }

        @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0019\b\u0086\u0081\u0002\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001a¨\u0006\u001c"}, m14256d2 = {"Lcom/samsung/android/vexfwk/docscan/VexFwkDocRefineModes$Companion$TaskType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "TASK_DEWARP_AI", "TASK_SHADOW_REMOVAL", "TASK_DEBLUR", "TASK_DEWARP_CV", "TASK_FILTER_GRAY", "TASK_FILTER_BW", "TASK_FILTER_DOCUMENT", "TASK_TEXT_REFLECTION", "TASK_FILTER_SCANNER_FILTER", "TASK_REMOVER_WRINKLE", "TASK_REMOVER_MOIRE", "TASK_REMOVER_FINGER_AND_DOGEAR", "TASK_REMOVER_FINGER", "TASK_REMOVER_DOGEAR", "TASK_DETECTOR_MOIRE", "TASK_DETECTOR_FINGER_DOGEAR", "TASK_DETECTOR_FINGER", "TASK_DETECTOR_DOGEAR", "TASK_SHADOW_DEBLUR_FINGER_REMOVAL", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public enum TaskType {
            TASK_DEWARP_AI(1),
            TASK_SHADOW_REMOVAL(2),
            TASK_DEBLUR(3),
            TASK_DEWARP_CV(4),
            TASK_FILTER_GRAY(5),
            TASK_FILTER_BW(6),
            TASK_FILTER_DOCUMENT(7),
            TASK_TEXT_REFLECTION(8),
            TASK_FILTER_SCANNER_FILTER(9),
            TASK_REMOVER_WRINKLE(10),
            TASK_REMOVER_MOIRE(11),
            TASK_REMOVER_FINGER_AND_DOGEAR(12),
            TASK_REMOVER_FINGER(13),
            TASK_REMOVER_DOGEAR(14),
            TASK_DETECTOR_MOIRE(15),
            TASK_DETECTOR_FINGER_DOGEAR(16),
            TASK_DETECTOR_FINGER(17),
            TASK_DETECTOR_DOGEAR(18),
            TASK_SHADOW_DEBLUR_FINGER_REMOVAL(101);

            private final int value;
            private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);

            @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/docscan/VexFwkDocRefineModes$Companion$TaskType$Companion;", "", "<init>", "()V", "fromIntOrNull", "Lcom/samsung/android/vexfwk/docscan/VexFwkDocRefineModes$Companion$TaskType;", "value", "", "getTaskTypes", "", "mode", "Lcom/samsung/android/vexfwk/param/VexFwkDocumentRefinerModes;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
            public static final class Companion {

                @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[VexFwkDocumentRefinerModes.values().length];
                        try {
                            iArr[VexFwkDocumentRefinerModes.BATCH.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final TaskType fromIntOrNull(int value) {
                    Object next;
                    Iterator<E> it = TaskType.getEntries().iterator();
                    while (it.hasNext()) {
                        next = it.next();
                        if (((TaskType) next).getValue() == value) {
                            return (TaskType) next;
                        }
                    }
                    next = null;
                    return (TaskType) next;
                }

                public final List<TaskType> getTaskTypes(VexFwkDocumentRefinerModes mode) {
                    AbstractC6405j.m14278f(mode, "mode");
                    return WhenMappings.$EnumSwitchMapping$0[mode.ordinal()] == 1 ? AbstractC7332o.m15762v0(TaskType.getEntries()) : AbstractC7333p.m15780j(TaskType.TASK_DEWARP_AI, TaskType.TASK_DEWARP_CV, TaskType.TASK_FILTER_GRAY, TaskType.TASK_FILTER_BW, TaskType.TASK_FILTER_DOCUMENT, TaskType.TASK_SHADOW_DEBLUR_FINGER_REMOVAL);
                }

                private Companion() {
                }
            }

            TaskType(int i11) {
                this.value = i11;
            }

            public static final TaskType fromIntOrNull(int i11) {
                return INSTANCE.fromIntOrNull(i11);
            }

            public static EnumEntries getEntries() {
                return $ENTRIES;
            }

            public final int getValue() {
                return this.value;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ColorFilterType fromIntToColorFilterType(int value) {
            for (ColorFilterType colorFilterType : ColorFilterType.values()) {
                if (colorFilterType.getValue() == value) {
                    return colorFilterType;
                }
            }
            return null;
        }

        public final EnhancementMode fromIntToEnhancementMode(int value) {
            for (EnhancementMode enhancementMode : EnhancementMode.values()) {
                if (enhancementMode.getValue() == value) {
                    return enhancementMode;
                }
            }
            return null;
        }

        public final TaskType fromIntToTaskType(int value) {
            for (TaskType taskType : TaskType.values()) {
                if (taskType.getValue() == value) {
                    return taskType;
                }
            }
            return null;
        }

        private Companion() {
        }
    }
}
