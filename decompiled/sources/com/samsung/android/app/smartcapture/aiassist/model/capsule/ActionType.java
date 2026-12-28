package com.samsung.android.app.smartcapture.aiassist.model.capsule;

import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0017\b\u0086\u0081\u0002\u0018\u0000 \u00022\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/model/capsule/ActionType;", "", "Companion", "ENTITY_CALL", "ENTITY_SEND_MESSAGE", "ENTITY_ADD_CONTACT", "ENTITY_WEBSITE", "ENTITY_EMAIL", "ENTITY_ADD_EVENT", "ENTITY_ADD_REMINDER", "ENTITY_CONVERT_UNIT", "ENTITY_MAP", "ENTITY_BANK_ACCOUNT_NUMBER", "ENTITY_VIEW_EVENT", "WALLET_COUPON", "WALLET_BOARDING_PASS", "WALLET_MEMBERSHIP", "TRANSLATE", "ADD_TO_NOTE", "COPY_ALL", "OTHER", "MULTIMODAL_ADD_EVENT", "MULTIMODAL_ADD_REMINDER", "MULTIMODAL_MUSIC", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ActionType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ActionType[] $VALUES;
    public static final ActionType ADD_TO_NOTE;
    public static final ActionType COPY_ALL;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final ActionType ENTITY_ADD_CONTACT;
    public static final ActionType ENTITY_ADD_EVENT;
    public static final ActionType ENTITY_ADD_REMINDER;
    public static final ActionType ENTITY_BANK_ACCOUNT_NUMBER;
    public static final ActionType ENTITY_CALL;
    public static final ActionType ENTITY_CONVERT_UNIT;
    public static final ActionType ENTITY_EMAIL;
    public static final ActionType ENTITY_MAP;
    public static final ActionType ENTITY_SEND_MESSAGE;
    public static final ActionType ENTITY_VIEW_EVENT;
    public static final ActionType ENTITY_WEBSITE;
    public static final ActionType MULTIMODAL_ADD_EVENT;
    public static final ActionType MULTIMODAL_ADD_REMINDER;
    public static final ActionType MULTIMODAL_MUSIC;
    public static final ActionType OTHER;
    public static final ActionType TRANSLATE;
    public static final ActionType WALLET_BOARDING_PASS;
    public static final ActionType WALLET_COUPON;
    public static final ActionType WALLET_MEMBERSHIP;

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/model/capsule/ActionType$Companion;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {

        @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
        public static final /* synthetic */ class WhenMappings {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f12011a;

            /* JADX INFO: renamed from: b */
            public static final /* synthetic */ int[] f12012b;

            static {
                int[] iArr = new int[Classification.values().length];
                try {
                    iArr[Classification.EVENT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Classification.RESERVATION.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Classification.MEDIA.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f12011a = iArr;
                int[] iArr2 = new int[ActionType.values().length];
                try {
                    iArr2[ActionType.MULTIMODAL_MUSIC.ordinal()] = 1;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr2[ActionType.MULTIMODAL_ADD_REMINDER.ordinal()] = 2;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr2[ActionType.MULTIMODAL_ADD_EVENT.ordinal()] = 3;
                } catch (NoSuchFieldError unused6) {
                }
                f12012b = iArr2;
            }
        }

        public /* synthetic */ Companion(int i11) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static ActionType m5982a(MultimodalEntity multimodalEntity) {
            int i11 = WhenMappings.f12011a[multimodalEntity.f16688c.ordinal()];
            if (i11 == 1 || i11 == 2) {
                return ActionType.MULTIMODAL_ADD_EVENT;
            }
            return i11 != 3 ? ActionType.OTHER : ActionType.MULTIMODAL_MUSIC;
        }

        private Companion() {
        }
    }

    static {
        ActionType actionType = new ActionType("ENTITY_CALL", 0);
        ENTITY_CALL = actionType;
        ActionType actionType2 = new ActionType("ENTITY_SEND_MESSAGE", 1);
        ENTITY_SEND_MESSAGE = actionType2;
        ActionType actionType3 = new ActionType("ENTITY_ADD_CONTACT", 2);
        ENTITY_ADD_CONTACT = actionType3;
        ActionType actionType4 = new ActionType("ENTITY_WEBSITE", 3);
        ENTITY_WEBSITE = actionType4;
        ActionType actionType5 = new ActionType("ENTITY_EMAIL", 4);
        ENTITY_EMAIL = actionType5;
        ActionType actionType6 = new ActionType("ENTITY_ADD_EVENT", 5);
        ENTITY_ADD_EVENT = actionType6;
        ActionType actionType7 = new ActionType("ENTITY_ADD_REMINDER", 6);
        ENTITY_ADD_REMINDER = actionType7;
        ActionType actionType8 = new ActionType("ENTITY_CONVERT_UNIT", 7);
        ENTITY_CONVERT_UNIT = actionType8;
        ActionType actionType9 = new ActionType("ENTITY_MAP", 8);
        ENTITY_MAP = actionType9;
        ActionType actionType10 = new ActionType("ENTITY_BANK_ACCOUNT_NUMBER", 9);
        ENTITY_BANK_ACCOUNT_NUMBER = actionType10;
        ActionType actionType11 = new ActionType("ENTITY_VIEW_EVENT", 10);
        ENTITY_VIEW_EVENT = actionType11;
        ActionType actionType12 = new ActionType("WALLET_COUPON", 11);
        WALLET_COUPON = actionType12;
        ActionType actionType13 = new ActionType("WALLET_BOARDING_PASS", 12);
        WALLET_BOARDING_PASS = actionType13;
        ActionType actionType14 = new ActionType("WALLET_MEMBERSHIP", 13);
        WALLET_MEMBERSHIP = actionType14;
        ActionType actionType15 = new ActionType("TRANSLATE", 14);
        TRANSLATE = actionType15;
        ActionType actionType16 = new ActionType("ADD_TO_NOTE", 15);
        ADD_TO_NOTE = actionType16;
        ActionType actionType17 = new ActionType("COPY_ALL", 16);
        COPY_ALL = actionType17;
        ActionType actionType18 = new ActionType("OTHER", 17);
        OTHER = actionType18;
        ActionType actionType19 = new ActionType("MULTIMODAL_ADD_EVENT", 18);
        MULTIMODAL_ADD_EVENT = actionType19;
        ActionType actionType20 = new ActionType("MULTIMODAL_ADD_REMINDER", 19);
        MULTIMODAL_ADD_REMINDER = actionType20;
        ActionType actionType21 = new ActionType("MULTIMODAL_MUSIC", 20);
        MULTIMODAL_MUSIC = actionType21;
        ActionType[] actionTypeArr = {actionType, actionType2, actionType3, actionType4, actionType5, actionType6, actionType7, actionType8, actionType9, actionType10, actionType11, actionType12, actionType13, actionType14, actionType15, actionType16, actionType17, actionType18, actionType19, actionType20, actionType21};
        $VALUES = actionTypeArr;
        $ENTRIES = AbstractC11664aa.m20951a(actionTypeArr);
        INSTANCE = new Companion(0);
    }

    public static ActionType valueOf(String str) {
        return (ActionType) Enum.valueOf(ActionType.class, str);
    }

    public static ActionType[] values() {
        return (ActionType[]) $VALUES.clone();
    }
}
