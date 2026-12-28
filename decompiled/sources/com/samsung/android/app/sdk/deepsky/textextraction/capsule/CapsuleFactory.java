package com.samsung.android.app.sdk.deepsky.textextraction.capsule;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.app.RemoteAction;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.app.sdk.deepsky.textextraction.R$drawable;
import com.samsung.android.app.sdk.deepsky.textextraction.R$string;
import com.samsung.android.app.sdk.deepsky.textextraction.action.ActionManager;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.data.CapsuleActionType;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.event.UnifiedCapsuleListener;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.AiSuggestionCapsule;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.Capsule;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.CopyAllCapsule;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.EntityCapsule;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.ShareCapsule;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.TranslateCapsule;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.ViewTableCapsule;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.util.CapsuleUtil;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.viewtable.ViewTableResultViewDialog;
import com.samsung.android.app.sdk.deepsky.textextraction.entity.EntityType;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.result.EntityData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.helper.LockScreenHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageTranslator;
import com.samsung.android.app.sdk.deepsky.textextraction.util.Rune;
import com.samsung.android.app.sdk.deepsky.textextraction.util.sep.SemApiCompat;
import com.samsung.android.sdk.command.CommandContract;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7315c0;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p015ak.C0270e;
import p094dg.DialogInterfaceOnDismissListenerC3994c;
import p551xf.C12019a;
import p551xf.C12020b;
import p551xf.C12021c;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p610zc.C13113q;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 O2\u00020\u0001:\u0001OB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ/\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b \u0010\u0018J\u001d\u0010$\u001a\u00020#2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u0015H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020(2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b)\u0010*J\u001f\u0010.\u001a\u00020-2\u0006\u0010,\u001a\u00020+2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b.\u0010/J\u001f\u00101\u001a\u0002002\u0006\u0010,\u001a\u00020+2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b1\u00102J%\u00106\u001a\b\u0012\u0004\u0012\u0002050\u00152\u0006\u00104\u001a\u0002032\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b6\u00107J\u001f\u0010:\u001a\u00020+2\u0006\u00109\u001a\u0002082\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b:\u0010;J'\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0>2\u0006\u00109\u001a\u0002082\u0006\u0010=\u001a\u00020<H\u0002¢\u0006\u0004\b?\u0010@J\u0017\u0010C\u001a\u00020\b2\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bC\u0010DJ'\u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0>2\u0006\u00109\u001a\u0002082\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bE\u0010FR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010GR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010HR\u0016\u0010I\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010K\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010JR\u0018\u0010M\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010N¨\u0006P"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/CapsuleFactory;", "", "Landroid/content/Context;", "context", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/CapsuleManager;", "capsuleManager", "<init>", "(Landroid/content/Context;Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/CapsuleManager;)V", "", CaptureRoutineContract.Tool.PARAM_ENABLED, "", "setViewTableEnabled", "(Z)V", "dismissViewTable", "()V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData;", "textData", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageTranslator;", "imageTranslator", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/event/UnifiedCapsuleListener;", "listener", "", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/Capsule;", "createCapsules", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData;Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageTranslator;Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/event/UnifiedCapsuleListener;)Ljava/util/List;", "Landroid/net/Uri;", "imageUri", "Lzc/q;", "data", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/AiSuggestionCapsule;", "createAiSuggestionCapsule", "(Landroid/net/Uri;Lzc/q;)Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/AiSuggestionCapsule;", "createGeneralCapsules", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$TableInfo;", "tableList", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/ViewTableCapsule;", "createViewTableCapsule", "(Ljava/util/List;)Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/ViewTableCapsule;", "canShowCopyCapsule", "(Landroid/content/Context;)Z", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/TranslateCapsule;", "createTranslateCapsule", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/event/UnifiedCapsuleListener;)Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/TranslateCapsule;", "", "text", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/CopyAllCapsule;", "createCopyAllCapsule", "(Ljava/lang/String;Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/event/UnifiedCapsuleListener;)Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/CopyAllCapsule;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/ShareCapsule;", "createShareCapsule", "(Ljava/lang/String;Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/event/UnifiedCapsuleListener;)Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/ShareCapsule;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/EntityData;", "entityData", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/EntityCapsule;", "createEntityCapsules", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/EntityData;Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/event/UnifiedCapsuleListener;)Ljava/util/List;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/data/CapsuleActionType;", "actionType", "normalizeEntityText", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/data/CapsuleActionType;Ljava/lang/String;)Ljava/lang/String;", "Landroid/app/RemoteAction;", CommandContract.KEY_ACTION, "Lkotlin/Function0;", "createEntityCapsuleListener", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/data/CapsuleActionType;Landroid/app/RemoteAction;)Lkotlin/jvm/functions/Function0;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/action/ActionManager;", "actionManager", "canCreateAiSuggestionCapsule", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/action/ActionManager;)Z", "createAiSuggestionCapsuleListener", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/data/CapsuleActionType;Lcom/samsung/android/app/sdk/deepsky/textextraction/action/ActionManager;)Lkotlin/jvm/functions/Function0;", "Landroid/content/Context;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/CapsuleManager;", "viewTableDarkMode", "Z", "isViewTableEnabled", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/ViewTableResultViewDialog;", "viewTableDialog", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/ViewTableResultViewDialog;", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class CapsuleFactory {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final CapsuleManager capsuleManager;
    private final Context context;
    private boolean isViewTableEnabled;
    private boolean viewTableDarkMode;
    private ViewTableResultViewDialog viewTableDialog;

    @Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0002\b\u000eJ\f\u0010\u000f\u001a\u00020\r*\u00020\nH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/CapsuleFactory$Companion;", "", "<init>", "()V", "TAG", "", "MAXIMUM_BLOCK_SIZE_FOR_GENERAL_CAPSULE", "", "getViewTables", "", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$TableInfo;", "tableList", "isEnabled", "", "getViewTables$deepsky_sdk_textextraction_9_5_40_release", "hasReadableText", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final boolean hasReadableText(OcrData.TableInfo tableInfo) {
            List<OcrData.TableRowInfo> rowList = tableInfo.getRowList();
            if (rowList != null && rowList.isEmpty()) {
                return false;
            }
            Iterator<T> it = rowList.iterator();
            while (it.hasNext()) {
                List<OcrData.TableCellInfo> cellList = ((OcrData.TableRowInfo) it.next()).getCellList();
                if (cellList == null || !cellList.isEmpty()) {
                    Iterator<T> it2 = cellList.iterator();
                    while (it2.hasNext()) {
                        if (!AbstractC12165o.m21648C(((OcrData.TableCellInfo) it2.next()).getText())) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }

        public final List<OcrData.TableInfo> getViewTables$deepsky_sdk_textextraction_9_5_40_release(List<OcrData.TableInfo> tableList, boolean isEnabled) {
            AbstractC6405j.m14278f(tableList, "tableList");
            boolean zIsEmpty = tableList.isEmpty();
            C7339v c7339v = C7339v.f30921a;
            if (zIsEmpty) {
                return c7339v;
            }
            if (!isEnabled) {
                LibLogger.m5344i("CapsuleFactory", "do not add View table capsule for " + tableList.size() + " table(s) because it is disabled by the application");
                return c7339v;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : tableList) {
                if (CapsuleFactory.INSTANCE.hasReadableText((OcrData.TableInfo) obj)) {
                    arrayList.add(obj);
                }
            }
            int size = tableList.size() - arrayList.size();
            if (size > 0) {
                LibLogger.m5344i("CapsuleFactory", "do not add View table capsule for " + size + " table(s) with no readable cell text");
            }
            return arrayList;
        }

        private Companion() {
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CapsuleActionType.values().length];
            try {
                iArr[CapsuleActionType.ENTITY_WEBSITE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public CapsuleFactory(Context context, CapsuleManager capsuleManager) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(capsuleManager, "capsuleManager");
        this.context = context;
        this.capsuleManager = capsuleManager;
        this.isViewTableEnabled = true;
    }

    private final boolean canCreateAiSuggestionCapsule(ActionManager actionManager) {
        String classification = actionManager.getClassification();
        if (!ActionManager.INSTANCE.isValidClassification(classification)) {
            LibLogger.m5344i("CapsuleFactory", "Invalid classification: " + classification);
            return false;
        }
        if (actionManager.isSupportAction()) {
            return true;
        }
        LibLogger.m5344i("CapsuleFactory", "Unsupported action: " + classification);
        return false;
    }

    private final boolean canShowCopyCapsule(Context context) {
        return !SemApiCompat.INSTANCE.isAfw(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createAiSuggestionCapsule$lambda$24(CapsuleFactory capsuleFactory, CapsuleActionType actionType) {
        AbstractC6405j.m14278f(actionType, "actionType");
        CapsuleHelper.CapsuleListener capsuleListener = capsuleFactory.capsuleManager.getCapsuleListener();
        if (capsuleListener != null) {
            capsuleListener.onClickEntityBack(actionType);
        }
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createAiSuggestionCapsule$lambda$25(CapsuleFactory capsuleFactory, CapsuleActionType actionType) {
        AbstractC6405j.m14278f(actionType, "actionType");
        CapsuleHelper.CapsuleListener capsuleListener = capsuleFactory.capsuleManager.getCapsuleListener();
        if (capsuleListener != null) {
            capsuleListener.onClickEntityNext(actionType);
        }
        return Unit.f28134a;
    }

    private final Function0 createAiSuggestionCapsuleListener(CapsuleActionType actionType, ActionManager actionManager) {
        return new C12021c(this, actionType, actionManager, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createAiSuggestionCapsuleListener$lambda$27(CapsuleFactory capsuleFactory, CapsuleActionType capsuleActionType, ActionManager actionManager) {
        LockScreenHelper.requestDismissKeyguard$default(LockScreenHelper.INSTANCE, capsuleFactory.context, new C12021c(capsuleFactory, capsuleActionType, actionManager, 1), null, 4, null);
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createAiSuggestionCapsuleListener$lambda$27$lambda$26(CapsuleFactory capsuleFactory, CapsuleActionType capsuleActionType, ActionManager actionManager) {
        CapsuleHelper.CapsuleListener capsuleListener = capsuleFactory.capsuleManager.getCapsuleListener();
        if (capsuleListener != null) {
            capsuleListener.onClick(capsuleActionType);
        }
        actionManager.runAction();
        return Unit.f28134a;
    }

    private final CopyAllCapsule createCopyAllCapsule(String text, UnifiedCapsuleListener listener) {
        String string = this.context.getString(R$string.add_to_copy_all);
        AbstractC6405j.m14277e(string, "getString(...)");
        return new CopyAllCapsule(null, string, CapsuleActionType.COPY_ALL, CapsuleUtil.INSTANCE.getResourceUri$deepsky_sdk_textextraction_9_5_40_release(this.context, R$drawable.ic_copy_rectangle_portrait_on_rectangle_portrait), listener, 0, text, 33, null);
    }

    private final Function0 createEntityCapsuleListener(CapsuleActionType actionType, RemoteAction action) {
        return new C12020b(this, actionType, action, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createEntityCapsuleListener$lambda$16(CapsuleFactory capsuleFactory, CapsuleActionType capsuleActionType, RemoteAction remoteAction) {
        LockScreenHelper.requestDismissKeyguard$default(LockScreenHelper.INSTANCE, capsuleFactory.context, new C12020b(capsuleFactory, capsuleActionType, remoteAction, 1), null, 4, null);
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createEntityCapsuleListener$lambda$16$lambda$15(CapsuleFactory capsuleFactory, CapsuleActionType capsuleActionType, RemoteAction remoteAction) throws PendingIntent.CanceledException {
        CapsuleHelper.CapsuleListener capsuleListener = capsuleFactory.capsuleManager.getCapsuleListener();
        if (capsuleListener != null) {
            capsuleListener.onClick(capsuleActionType);
        }
        ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
        activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(1);
        remoteAction.getActionIntent().send(activityOptionsMakeBasic.toBundle());
        return Unit.f28134a;
    }

    private final List<EntityCapsule> createEntityCapsules(EntityData entityData, UnifiedCapsuleListener listener) {
        List<EntityData.EntityInfo> entityList = entityData.getEntityList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : entityList) {
            EntityData.EntityInfo entityInfo = (EntityData.EntityInfo) obj;
            CapsuleUtil capsuleUtil = CapsuleUtil.INSTANCE;
            CapsuleActionType capsuleActionTypeM5317x341dd59e = capsuleUtil.m5317x341dd59e(EntityType.INSTANCE.toEntityType(entityInfo.getType()), capsuleUtil.m5316x1811228(entityInfo.getActionId()));
            Object arrayList = linkedHashMap.get(capsuleActionTypeM5317x341dd59e);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(capsuleActionTypeM5317x341dd59e, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (!((List) entry.getValue()).isEmpty()) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(AbstractC7315c0.m15647a(linkedHashMap2.size()));
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            Object key = entry2.getKey();
            List list = (List) entry2.getValue();
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (hashSet.add(((EntityData.EntityInfo) obj2).getText())) {
                    arrayList2.add(obj2);
                }
            }
            linkedHashMap3.put(key, arrayList2);
        }
        ArrayList arrayList3 = new ArrayList(linkedHashMap3.size());
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            CapsuleActionType capsuleActionType = (CapsuleActionType) entry3.getKey();
            List<EntityData.EntityInfo> list2 = (List) entry3.getValue();
            String string = capsuleActionType.toString();
            CapsuleUtil capsuleUtil2 = CapsuleUtil.INSTANCE;
            String entityDescription$deepsky_sdk_textextraction_9_5_40_release = capsuleUtil2.getEntityDescription$deepsky_sdk_textextraction_9_5_40_release(this.context, capsuleActionType);
            Uri entityIcon$deepsky_sdk_textextraction_9_5_40_release$default = CapsuleUtil.getEntityIcon$deepsky_sdk_textextraction_9_5_40_release$default(capsuleUtil2, this.context, capsuleActionType, null, 4, null);
            ArrayList arrayList4 = new ArrayList();
            for (EntityData.EntityInfo entityInfo2 : list2) {
                Pair pair = entityInfo2.getAction() != null ? new Pair(normalizeEntityText(capsuleActionType, entityInfo2.getText()), createEntityCapsuleListener(capsuleActionType, entityInfo2.getAction())) : null;
                if (pair != null) {
                    arrayList4.add(pair);
                }
            }
            int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(arrayList4, 10));
            if (iM15647a < 16) {
                iM15647a = 16;
            }
            LinkedHashMap linkedHashMap4 = new LinkedHashMap(iM15647a);
            for (Object obj3 : arrayList4) {
                String string2 = UUID.randomUUID().toString();
                AbstractC6405j.m14277e(string2, "toString(...)");
                linkedHashMap4.put(string2, obj3);
            }
            arrayList3.add(new EntityCapsule(string, entityDescription$deepsky_sdk_textextraction_9_5_40_release, capsuleActionType, entityIcon$deepsky_sdk_textextraction_9_5_40_release$default, listener, null, linkedHashMap4, new C12019a(this, 0), new C12019a(this, 1), CapsuleUtil.INSTANCE.getCapsulePriority$deepsky_sdk_textextraction_9_5_40_release(capsuleActionType), 32, null));
        }
        return arrayList3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createEntityCapsules$lambda$12$lambda$10(CapsuleFactory capsuleFactory, CapsuleActionType actionType) {
        AbstractC6405j.m14278f(actionType, "actionType");
        CapsuleHelper.CapsuleListener capsuleListener = capsuleFactory.capsuleManager.getCapsuleListener();
        if (capsuleListener != null) {
            capsuleListener.onClickEntityBack(actionType);
        }
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createEntityCapsules$lambda$12$lambda$11(CapsuleFactory capsuleFactory, CapsuleActionType actionType) {
        AbstractC6405j.m14278f(actionType, "actionType");
        CapsuleHelper.CapsuleListener capsuleListener = capsuleFactory.capsuleManager.getCapsuleListener();
        if (capsuleListener != null) {
            capsuleListener.onClickEntityNext(actionType);
        }
        return Unit.f28134a;
    }

    private final List<Capsule> createGeneralCapsules(TextData textData, ImageTranslator imageTranslator, UnifiedCapsuleListener listener) {
        ArrayList arrayList = new ArrayList();
        OcrData ocrData = textData.getOcrData();
        String string = ocrData.toString();
        if (imageTranslator == null || !imageTranslator.isTranslationAvailable(textData)) {
            LibLogger.m5345w("CapsuleFactory", "do not add Translate capsule due to translation unavailable");
        } else {
            arrayList.add(createTranslateCapsule(listener));
        }
        if (ocrData.getBlockList().size() > 10) {
            LibLogger.m5345w("CapsuleFactory", "do not add CopyAll capsule due to large block size");
        } else if (canShowCopyCapsule(this.context)) {
            arrayList.add(createCopyAllCapsule(string, listener));
        } else {
            LibLogger.m5345w("CapsuleFactory", "do not add CopyAll capsule due to afw mode");
        }
        arrayList.add(createShareCapsule(string, listener));
        if (Rune.INSTANCE.getSUPPORT_VIEW_TABLE()) {
            List<OcrData.TableInfo> viewTables$deepsky_sdk_textextraction_9_5_40_release = INSTANCE.getViewTables$deepsky_sdk_textextraction_9_5_40_release(ocrData.getTableList(), this.isViewTableEnabled);
            if (!viewTables$deepsky_sdk_textextraction_9_5_40_release.isEmpty()) {
                arrayList.add(createViewTableCapsule(viewTables$deepsky_sdk_textextraction_9_5_40_release));
            }
        }
        return arrayList;
    }

    private final ShareCapsule createShareCapsule(String text, UnifiedCapsuleListener listener) {
        String string = this.context.getString(R$string.share);
        AbstractC6405j.m14277e(string, "getString(...)");
        return new ShareCapsule(null, string, CapsuleActionType.SHARE, CapsuleUtil.INSTANCE.getResourceUri$deepsky_sdk_textextraction_9_5_40_release(this.context, R$drawable.ic_share_point_3_connected_dotted), listener, 0, text, 33, null);
    }

    private final TranslateCapsule createTranslateCapsule(UnifiedCapsuleListener listener) {
        String string = this.context.getString(R$string.translate);
        AbstractC6405j.m14277e(string, "getString(...)");
        return new TranslateCapsule(null, string, CapsuleActionType.TRANSLATE, CapsuleUtil.INSTANCE.getResourceUri$deepsky_sdk_textextraction_9_5_40_release(this.context, R$drawable.ic_translate_square_on_square_arrow_a), listener, null, 0, 97, null);
    }

    private final ViewTableCapsule createViewTableCapsule(List<OcrData.TableInfo> tableList) {
        String string = CapsuleActionType.VIEW_TABLE.toString();
        String string2 = this.context.getString(R$string.view_table);
        AbstractC6405j.m14277e(string2, "getString(...)");
        return new ViewTableCapsule(string, string2, CapsuleUtil.INSTANCE.getResourceUri$deepsky_sdk_textextraction_9_5_40_release(this.context, R$drawable.ic_view_table), 11, tableList, new C0270e(25, this, tableList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createViewTableCapsule$lambda$3(CapsuleFactory capsuleFactory, List list) {
        CapsuleHelper.CapsuleListener capsuleListener = capsuleFactory.capsuleManager.getCapsuleListener();
        if (capsuleListener != null) {
            capsuleListener.onClick(CapsuleActionType.VIEW_TABLE);
        }
        ViewTableResultViewDialog viewTableResultViewDialog = new ViewTableResultViewDialog(capsuleFactory.context, list, capsuleFactory.viewTableDarkMode);
        capsuleFactory.viewTableDialog = viewTableResultViewDialog;
        viewTableResultViewDialog.setOnDismissListener(new DialogInterfaceOnDismissListenerC3994c(1, capsuleFactory, viewTableResultViewDialog));
        viewTableResultViewDialog.show();
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createViewTableCapsule$lambda$3$lambda$2$lambda$1(CapsuleFactory capsuleFactory, ViewTableResultViewDialog viewTableResultViewDialog, DialogInterface dialogInterface) {
        if (capsuleFactory.viewTableDialog == viewTableResultViewDialog) {
            capsuleFactory.viewTableDialog = null;
        }
    }

    private final String normalizeEntityText(CapsuleActionType actionType, String text) {
        String string = AbstractC12165o.m21669X(AbstractC12172v.m21691l(text, "\n", "", false)).toString();
        return WhenMappings.$EnumSwitchMapping$0[actionType.ordinal()] == 1 ? AbstractC12172v.m21691l(AbstractC12172v.m21691l(string, "http://", "", false), "https://", "", false) : string;
    }

    public final AiSuggestionCapsule createAiSuggestionCapsule(Uri imageUri, C13113q data) {
        AbstractC6405j.m14278f(imageUri, "imageUri");
        AbstractC6405j.m14278f(data, "data");
        ActionManager actionManager = new ActionManager(this.context, imageUri, data);
        if (!canCreateAiSuggestionCapsule(actionManager)) {
            return null;
        }
        CapsuleActionType capsuleActionTypeM5315xae687a43 = CapsuleUtil.INSTANCE.m5315xae687a43(actionManager.getClassification());
        String string = UUID.randomUUID().toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        String title = actionManager.getTitle();
        Uri iconUri$default = ActionManager.getIconUri$default(actionManager, null, 1, null);
        CapsuleManager capsuleManager = this.capsuleManager;
        List listM15779i = AbstractC7333p.m15779i(new Pair(actionManager.getTitle(), createAiSuggestionCapsuleListener(capsuleActionTypeM5315xae687a43, actionManager)));
        int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(listM15779i, 10));
        if (iM15647a < 16) {
            iM15647a = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM15647a);
        for (Object obj : listM15779i) {
            String string2 = UUID.randomUUID().toString();
            AbstractC6405j.m14277e(string2, "toString(...)");
            linkedHashMap.put(string2, obj);
        }
        return new AiSuggestionCapsule(string, title, capsuleActionTypeM5315xae687a43, iconUri$default, capsuleManager, null, linkedHashMap, CapsuleUtil.INSTANCE.getCapsulePriority$deepsky_sdk_textextraction_9_5_40_release(capsuleActionTypeM5315xae687a43), new C12019a(this, 2), new C12019a(this, 3), 32, null);
    }

    public final List<Capsule> createCapsules(TextData textData, ImageTranslator imageTranslator, UnifiedCapsuleListener listener) {
        List<EntityCapsule> listCreateEntityCapsules;
        AbstractC6405j.m14278f(textData, "textData");
        AbstractC6405j.m14278f(listener, "listener");
        List<Capsule> listCreateGeneralCapsules = createGeneralCapsules(textData, imageTranslator, listener);
        EntityData entityData = textData.getEntityData();
        if (entityData == null || (listCreateEntityCapsules = createEntityCapsules(entityData, listener)) == null) {
            listCreateEntityCapsules = C7339v.f30921a;
        }
        return AbstractC7332o.m15744f0(listCreateGeneralCapsules, listCreateEntityCapsules);
    }

    public final void dismissViewTable() {
        ViewTableResultViewDialog viewTableResultViewDialog = this.viewTableDialog;
        if (viewTableResultViewDialog != null) {
            viewTableResultViewDialog.dismissNow();
        }
    }

    public final void setViewTableEnabled(boolean enabled) {
        this.isViewTableEnabled = enabled;
    }
}
