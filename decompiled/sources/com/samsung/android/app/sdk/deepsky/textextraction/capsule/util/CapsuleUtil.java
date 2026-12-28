package com.samsung.android.app.sdk.deepsky.textextraction.capsule.util;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.net.Uri;
import androidx.fragment.app.C0436e0;
import com.samsung.android.app.sdk.deepsky.textextraction.R$drawable;
import com.samsung.android.app.sdk.deepsky.textextraction.R$string;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.data.CapsuleActionType;
import com.samsung.android.app.sdk.deepsky.textextraction.entity.EntityIconStyle;
import com.samsung.android.app.sdk.deepsky.textextraction.entity.EntityType;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0013\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0012J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0015\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u0019J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u001aJ)\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u0013\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u0013\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b \u0010!J\u001f\u0010%\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b#\u0010$J\u0017\u0010(\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b&\u0010'J\u0017\u0010,\u001a\u00020\b2\u0006\u0010)\u001a\u00020\bH\u0000¢\u0006\u0004\b*\u0010+J\u001f\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u000fH\u0000¢\u0006\u0004\b-\u0010.J!\u00102\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010/\u001a\u00020\u0016H\u0000¢\u0006\u0004\b0\u00101¨\u00063"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/util/CapsuleUtil;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/EntityType;", "entityType", "", "actionId", "Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/EntityIconStyle;", "iconStyle", "Landroid/net/Uri;", "getEntityIcon", "(Landroid/content/Context;Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/EntityType;Ljava/lang/String;Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/EntityIconStyle;)Landroid/net/Uri;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/data/CapsuleActionType;", "capsuleActionType", "getDefaultStyleIcon", "(Landroid/content/Context;Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/data/CapsuleActionType;)Landroid/net/Uri;", "getDefaultAppIcon", "getFallbackAppIcon", "type", "", "getEntityDescription", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/data/CapsuleActionType;)Ljava/lang/Integer;", "(Landroid/content/Context;Ljava/lang/String;Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/EntityIconStyle;)Landroid/net/Uri;", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/EntityIconStyle;)Landroid/net/Uri;", "getEntityIcon$deepsky_sdk_textextraction_9_5_40_release", "(Landroid/content/Context;Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/data/CapsuleActionType;Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/EntityIconStyle;)Landroid/net/Uri;", "Landroid/content/Intent;", "intent", "(Landroid/content/Context;Landroid/content/Intent;)Landroid/net/Uri;", "getCapsulePriority$deepsky_sdk_textextraction_9_5_40_release", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/data/CapsuleActionType;)I", "getCapsulePriority", "convertEntityTypeToCapsuleActionType$deepsky_sdk_textextraction_9_5_40_release", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/EntityType;Ljava/lang/String;)Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/data/CapsuleActionType;", "convertEntityTypeToCapsuleActionType", "convertCapsuleActionIdToCapsuleActionType$deepsky_sdk_textextraction_9_5_40_release", "(Ljava/lang/String;)Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/data/CapsuleActionType;", "convertCapsuleActionIdToCapsuleActionType", "entityActionId", "convertEntityActionIdToCapsuleActionId$deepsky_sdk_textextraction_9_5_40_release", "(Ljava/lang/String;)Ljava/lang/String;", "convertEntityActionIdToCapsuleActionId", "getEntityDescription$deepsky_sdk_textextraction_9_5_40_release", "(Landroid/content/Context;Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/data/CapsuleActionType;)Ljava/lang/String;", "resId", "getResourceUri$deepsky_sdk_textextraction_9_5_40_release", "(Landroid/content/Context;I)Landroid/net/Uri;", "getResourceUri", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class CapsuleUtil {
    public static final CapsuleUtil INSTANCE = new CapsuleUtil();

    @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[EntityIconStyle.values().length];
            try {
                iArr[EntityIconStyle.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EntityIconStyle.APP_ICON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[CapsuleActionType.values().length];
            try {
                iArr2[CapsuleActionType.ENTITY_CALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[CapsuleActionType.ENTITY_SEND_MESSAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[CapsuleActionType.ENTITY_ADD_CONTACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[CapsuleActionType.ENTITY_EMAIL.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[CapsuleActionType.ENTITY_WEBSITE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[CapsuleActionType.ENTITY_ADD_EVENT.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[CapsuleActionType.ENTITY_ADD_REMINDER.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[CapsuleActionType.ENTITY_MAP.ordinal()] = 8;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[CapsuleActionType.ENTITY_CONVERT_UNIT.ordinal()] = 9;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[CapsuleActionType.ENTITY_BANK_ACCOUNT_NUMBER.ordinal()] = 10;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[CapsuleActionType.WALLET_BOARDING_PASS.ordinal()] = 11;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[CapsuleActionType.WALLET_COUPON.ordinal()] = 12;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[CapsuleActionType.WALLET_MEMBERSHIP.ordinal()] = 13;
            } catch (NoSuchFieldError unused15) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[EntityType.values().length];
            try {
                iArr3[EntityType.PHONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr3[EntityType.EMAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr3[EntityType.URL.ordinal()] = 3;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr3[EntityType.DATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr3[EntityType.DATE_TIME.ordinal()] = 5;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr3[EntityType.ADDRESS.ordinal()] = 6;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr3[EntityType.UNIT.ordinal()] = 7;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr3[EntityType.BANK_ACCOUNT_NUMBER.ordinal()] = 8;
            } catch (NoSuchFieldError unused23) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    private CapsuleUtil() {
    }

    private final Uri getDefaultStyleIcon(Context context, CapsuleActionType capsuleActionType) {
        Integer numValueOf;
        switch (WhenMappings.$EnumSwitchMapping$1[capsuleActionType.ordinal()]) {
            case 1:
                numValueOf = Integer.valueOf(R$drawable.ic_call_phone);
                break;
            case 2:
                numValueOf = Integer.valueOf(R$drawable.ic_message);
                break;
            case 3:
                numValueOf = Integer.valueOf(R$drawable.ic_contact_people_phonebook_person);
                break;
            case 4:
                numValueOf = Integer.valueOf(R$drawable.ic_email_envelope);
                break;
            case 5:
                numValueOf = Integer.valueOf(R$drawable.ic_internet_web_globe);
                break;
            case 6:
                numValueOf = Integer.valueOf(R$drawable.ic_calendar_planner_schedule);
                break;
            case 7:
                numValueOf = Integer.valueOf(R$drawable.ic_reminder_checkshape_circle);
                break;
            case 8:
                numValueOf = Integer.valueOf(R$drawable.ic_location);
                break;
            case 9:
                numValueOf = Integer.valueOf(R$drawable.ic_unit_convert_ruler);
                break;
            case 10:
                numValueOf = Integer.valueOf(R$drawable.ic_money_transfer_bank_arrow_left_arrow_right);
                break;
            default:
                numValueOf = null;
                break;
        }
        if (numValueOf != null) {
            Uri resourceUri$deepsky_sdk_textextraction_9_5_40_release = INSTANCE.getResourceUri$deepsky_sdk_textextraction_9_5_40_release(context, numValueOf.intValue());
            if (resourceUri$deepsky_sdk_textextraction_9_5_40_release != null) {
                return resourceUri$deepsky_sdk_textextraction_9_5_40_release;
            }
        }
        Uri EMPTY = Uri.EMPTY;
        AbstractC6405j.m14277e(EMPTY, "EMPTY");
        return EMPTY;
    }

    private final Integer getEntityDescription(CapsuleActionType type) {
        switch (WhenMappings.$EnumSwitchMapping$1[type.ordinal()]) {
            case 1:
                return Integer.valueOf(R$string.entity_capsule_title_call);
            case 2:
                return Integer.valueOf(R$string.entity_capsule_title_send_message);
            case 3:
                return Integer.valueOf(R$string.entity_capsule_title_add_to_contact);
            case 4:
                return Integer.valueOf(R$string.entity_capsule_title_email);
            case 5:
                return Integer.valueOf(R$string.entity_capsule_title_website);
            case 6:
                return Integer.valueOf(R$string.entity_capsule_title_add_event);
            case 7:
                return Integer.valueOf(R$string.entity_capsule_title_add_reminder);
            case 8:
                return Integer.valueOf(R$string.entity_capsule_title_map);
            case 9:
                return Integer.valueOf(R$string.entity_capsule_title_convert);
            case 10:
                return Integer.valueOf(R$string.entity_capsule_title_transfer_money);
            default:
                return null;
        }
    }

    public static /* synthetic */ Uri getEntityIcon$deepsky_sdk_textextraction_9_5_40_release$default(CapsuleUtil capsuleUtil, Context context, CapsuleActionType capsuleActionType, EntityIconStyle entityIconStyle, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            entityIconStyle = EntityIconStyle.DEFAULT;
        }
        return capsuleUtil.getEntityIcon$deepsky_sdk_textextraction_9_5_40_release(context, capsuleActionType, entityIconStyle);
    }

    private final Uri getFallbackAppIcon(Context context, CapsuleActionType capsuleActionType) {
        int i11;
        switch (WhenMappings.$EnumSwitchMapping$1[capsuleActionType.ordinal()]) {
            case 1:
                i11 = R$drawable.ic_phone_app;
                break;
            case 2:
                i11 = R$drawable.ic_message_app;
                break;
            case 3:
                i11 = R$drawable.ic_contacts_app;
                break;
            case 4:
                i11 = R$drawable.ic_email_app_chooser;
                break;
            case 5:
                i11 = R$drawable.ic_samsung_internet_app;
                break;
            case 6:
                i11 = R$drawable.ic_calendar_app;
                break;
            case 7:
                i11 = R$drawable.ic_reminder_app;
                break;
            case 8:
                i11 = R$drawable.ic_map_app_chooser;
                break;
            case 9:
            default:
                Uri EMPTY = Uri.EMPTY;
                AbstractC6405j.m14277e(EMPTY, "EMPTY");
                return EMPTY;
            case 10:
                i11 = R$drawable.ic_money_transfer_app_chooser;
                break;
        }
        return getResourceUri$deepsky_sdk_textextraction_9_5_40_release(context, i11);
    }

    /* JADX INFO: renamed from: convertCapsuleActionIdToCapsuleActionType$deepsky_sdk_textextraction_9_5_40_release */
    public final CapsuleActionType m5315xae687a43(String actionId) {
        AbstractC6405j.m14278f(actionId, "actionId");
        int iHashCode = actionId.hashCode();
        if (iHashCode != 653222902) {
            if (iHashCode != 691810669) {
                if (iHashCode == 2024260678 && actionId.equals("Coupon")) {
                    return CapsuleActionType.WALLET_COUPON;
                }
            } else if (actionId.equals("Boardingpass")) {
                return CapsuleActionType.WALLET_BOARDING_PASS;
            }
        } else if (actionId.equals("Membership")) {
            return CapsuleActionType.WALLET_MEMBERSHIP;
        }
        return CapsuleActionType.OTHER;
    }

    /* JADX INFO: renamed from: convertEntityActionIdToCapsuleActionId$deepsky_sdk_textextraction_9_5_40_release */
    public final String m5316x1811228(String entityActionId) {
        AbstractC6405j.m14278f(entityActionId, "entityActionId");
        switch (entityActionId.hashCode()) {
            case -2059753723:
                return !entityActionId.equals("actions.intent.CREATE_MESSAGE") ? "" : "Send message";
            case -1826210545:
                return !entityActionId.equals("actions.intent.CREATE_CONTACT_POINT") ? "" : "Add contact";
            case -1499795887:
                return !entityActionId.equals("sec.actions.intent.CREATE_REMINDER") ? "" : "Add reminder";
            case 181427200:
                return !entityActionId.equals("actions.intent.CREATE_CALL") ? "" : "Call";
            case 931602683:
                return !entityActionId.equals("sec.actions.intent.CREATE_EVENT") ? "" : "Add event";
            default:
                return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0076  */
    /* JADX INFO: renamed from: convertEntityTypeToCapsuleActionType$deepsky_sdk_textextraction_9_5_40_release */
    public final CapsuleActionType m5317x341dd59e(EntityType entityType, String actionId) {
        CapsuleActionType capsuleActionType;
        AbstractC6405j.m14278f(entityType, "entityType");
        AbstractC6405j.m14278f(actionId, "actionId");
        switch (WhenMappings.$EnumSwitchMapping$2[entityType.ordinal()]) {
            case 1:
                int iHashCode = actionId.hashCode();
                if (iHashCode == 2092670) {
                    if (!actionId.equals("Call")) {
                        capsuleActionType = CapsuleActionType.ENTITY_CALL;
                    } else {
                        capsuleActionType = CapsuleActionType.ENTITY_CALL;
                    }
                } else if (iHashCode == 1412282255) {
                    if (!actionId.equals("Send message")) {
                        capsuleActionType = CapsuleActionType.ENTITY_CALL;
                    } else {
                        capsuleActionType = CapsuleActionType.ENTITY_SEND_MESSAGE;
                    }
                } else if (iHashCode == 1515827073 && actionId.equals("Add contact")) {
                    capsuleActionType = CapsuleActionType.ENTITY_ADD_CONTACT;
                } else {
                    capsuleActionType = CapsuleActionType.ENTITY_CALL;
                }
                break;
            case 2:
                capsuleActionType = CapsuleActionType.ENTITY_EMAIL;
                break;
            case 3:
                capsuleActionType = CapsuleActionType.ENTITY_WEBSITE;
                break;
            case 4:
            case 5:
                capsuleActionType = (actionId.equals("Add event") || !actionId.equals("Add reminder")) ? CapsuleActionType.ENTITY_ADD_EVENT : CapsuleActionType.ENTITY_ADD_REMINDER;
                break;
            case 6:
                capsuleActionType = CapsuleActionType.ENTITY_MAP;
                break;
            case 7:
                capsuleActionType = CapsuleActionType.ENTITY_CONVERT_UNIT;
                break;
            case 8:
                capsuleActionType = CapsuleActionType.ENTITY_BANK_ACCOUNT_NUMBER;
                break;
            default:
                capsuleActionType = CapsuleActionType.OTHER;
                break;
        }
        LibLogger.m5344i("CapsuleUtil", "convertToCapsuleActionType, type(" + entityType + "), actionId(" + actionId + ") => actionType(" + capsuleActionType + ")");
        return capsuleActionType;
    }

    public final int getCapsulePriority$deepsky_sdk_textextraction_9_5_40_release(CapsuleActionType capsuleActionType) {
        AbstractC6405j.m14278f(capsuleActionType, "capsuleActionType");
        switch (WhenMappings.$EnumSwitchMapping$1[capsuleActionType.ordinal()]) {
            case 1:
                return 9;
            case 2:
                return 2;
            case 3:
                return 1;
            case 4:
                return 4;
            case 5:
                return 8;
            case 6:
                return 5;
            case 7:
                return 3;
            case 8:
                return 7;
            case 9:
                return 6;
            case 10:
            case 11:
            case 12:
            case 13:
                return 10;
            default:
                return 0;
        }
    }

    public final Uri getDefaultAppIcon(Context context, Intent intent) {
        ActivityInfo activityInfo;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(intent, "intent");
        PackageManager packageManager = context.getPackageManager();
        ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, SpenSettingSelectionInfo.FIND_TYPE_LINK);
        if (resolveInfoResolveActivity != null && (activityInfo = resolveInfoResolveActivity.activityInfo) != null) {
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, SpenSettingSelectionInfo.FIND_TYPE_LINK);
            AbstractC6405j.m14277e(listQueryIntentActivities, "queryIntentActivities(...)");
            if (!listQueryIntentActivities.isEmpty()) {
                for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                    if (AbstractC6405j.m14274b(resolveInfo.activityInfo.packageName, activityInfo.packageName) && AbstractC6405j.m14274b(resolveInfo.activityInfo.name, activityInfo.name)) {
                        ApplicationInfo applicationInfo = activityInfo.applicationInfo;
                        int i11 = applicationInfo.icon;
                        if (i11 != 0) {
                            try {
                                Resources resourcesForApplication = packageManager.getResourcesForApplication(applicationInfo);
                                AbstractC6405j.m14277e(resourcesForApplication, "getResourcesForApplication(...)");
                                return new Uri.Builder().scheme("android.resource").authority(applicationInfo.packageName).appendPath(resourcesForApplication.getResourceTypeName(i11)).appendPath(resourcesForApplication.getResourceEntryName(i11)).build();
                            } catch (PackageManager.NameNotFoundException | Resources.NotFoundException unused) {
                                break;
                            }
                        }
                        return null;
                    }
                }
            }
        }
        return null;
    }

    public final String getEntityDescription$deepsky_sdk_textextraction_9_5_40_release(Context context, CapsuleActionType type) {
        String string;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(type, "type");
        Integer entityDescription = getEntityDescription(type);
        return (entityDescription == null || (string = context.getString(entityDescription.intValue())) == null) ? "" : string;
    }

    public final Uri getEntityIcon(Context context, String entityType, EntityIconStyle iconStyle) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(entityType, "entityType");
        AbstractC6405j.m14278f(iconStyle, "iconStyle");
        return getEntityIcon(context, entityType, "", iconStyle);
    }

    public final Uri getEntityIcon$deepsky_sdk_textextraction_9_5_40_release(Context context, CapsuleActionType capsuleActionType, EntityIconStyle iconStyle) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(capsuleActionType, "capsuleActionType");
        AbstractC6405j.m14278f(iconStyle, "iconStyle");
        int i11 = WhenMappings.$EnumSwitchMapping$0[iconStyle.ordinal()];
        if (i11 == 1) {
            return getDefaultStyleIcon(context, capsuleActionType);
        }
        if (i11 != 2) {
            throw new C0436e0(7);
        }
        Uri defaultAppIcon = getDefaultAppIcon(context, capsuleActionType);
        return defaultAppIcon == null ? getFallbackAppIcon(context, capsuleActionType) : defaultAppIcon;
    }

    public final Uri getResourceUri$deepsky_sdk_textextraction_9_5_40_release(Context context, int resId) {
        Resources resources;
        Uri uriBuild;
        if (context != null && (resources = context.getResources()) != null && (uriBuild = new Uri.Builder().scheme("android.resource").authority(resources.getResourcePackageName(resId)).appendPath(resources.getResourceTypeName(resId)).appendPath(resources.getResourceEntryName(resId)).build()) != null) {
            return uriBuild;
        }
        Uri EMPTY = Uri.EMPTY;
        AbstractC6405j.m14277e(EMPTY, "EMPTY");
        return EMPTY;
    }

    public final Uri getEntityIcon(Context context, String entityType, String actionId, EntityIconStyle iconStyle) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(entityType, "entityType");
        AbstractC6405j.m14278f(actionId, "actionId");
        AbstractC6405j.m14278f(iconStyle, "iconStyle");
        return getEntityIcon(context, EntityType.INSTANCE.toEntityType(entityType), actionId, iconStyle);
    }

    private final Uri getEntityIcon(Context context, EntityType entityType, String actionId, EntityIconStyle iconStyle) {
        return getEntityIcon$deepsky_sdk_textextraction_9_5_40_release(context, m5317x341dd59e(entityType, actionId), iconStyle);
    }

    private final Uri getDefaultAppIcon(Context context, CapsuleActionType capsuleActionType) {
        Intent intent;
        int i11 = WhenMappings.$EnumSwitchMapping$1[capsuleActionType.ordinal()];
        if (i11 == 1) {
            intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:"));
        } else if (i11 == 2) {
            intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:"));
        } else if (i11 == 4) {
            intent = new Intent("android.intent.action.SENDTO", Uri.parse("mailto:"));
        } else if (i11 == 5) {
            intent = new Intent("android.intent.action.VIEW", Uri.parse("https://"));
        } else {
            if (i11 != 8) {
                return null;
            }
            intent = new Intent("android.intent.action.VIEW", Uri.parse("geo:0,0"));
        }
        return getDefaultAppIcon(context, intent);
    }
}
