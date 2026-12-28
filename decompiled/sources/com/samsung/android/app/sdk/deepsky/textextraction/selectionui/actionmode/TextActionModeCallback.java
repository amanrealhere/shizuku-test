package com.samsung.android.app.sdk.deepsky.textextraction.selectionui.actionmode;

import android.R;
import android.app.Activity;
import android.app.ActivityOptions;
import android.app.KeyguardManager;
import android.app.PendingIntent;
import android.app.RemoteAction;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Insets;
import android.graphics.Rect;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.view.textclassifier.TextClassification;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.sdk.deepsky.textextraction.R$string;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.util.CapsuleUtil;
import com.samsung.android.app.sdk.deepsky.textextraction.entity.EntityType;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.helper.LockScreenHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.util.ClipboardUtil;
import com.samsung.android.app.sdk.deepsky.textextraction.util.EntityUtils;
import com.samsung.android.app.sdk.deepsky.textextraction.util.PackageHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.util.Rune;
import com.samsung.android.app.sdk.deepsky.textextraction.util.TaskBarUtils;
import com.samsung.android.app.sdk.deepsky.textextraction.util.sep.SemApiCompat;
import com.samsung.android.sdk.command.CommandContract;
import com.samsung.android.settings.external.ExternalSettingsProvider;
import eg.C4264b;
import eg.ViewOnClickListenerC4263a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import p200hv.C5478g;
import p200hv.C5479h;
import p257k3.AbstractC6317a;
import p522w9.AbstractC11346v1;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010%\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u0000 \u0081\u00012\u00020\u0001:\u0004\u0081\u0001\u0082\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0018\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010 \u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b \u0010\u001fJ\u001f\u0010#\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b%\u0010&J'\u0010)\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J]\u00105\u001a\u00020\f2\u0006\u0010,\u001a\u00020+2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020'0-2\u0006\u0010/\u001a\u00020\u00132\u0006\u00100\u001a\u00020\u00132\b\b\u0002\u00101\u001a\u00020\u00132\b\b\u0002\u00102\u001a\u00020\u00132\b\b\u0002\u00103\u001a\u00020\u00132\n\b\u0002\u00104\u001a\u0004\u0018\u00010+¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020+2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b9\u0010:J\u0019\u0010=\u001a\u00020\u00132\b\u0010<\u001a\u0004\u0018\u00010;H\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\fH\u0002¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\fH\u0002¢\u0006\u0004\bA\u0010@J\u0017\u0010B\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\bB\u0010&J\u000f\u0010C\u001a\u00020\fH\u0002¢\u0006\u0004\bC\u0010@J\u0019\u0010D\u001a\u00020\f2\b\u0010<\u001a\u0004\u0018\u00010;H\u0002¢\u0006\u0004\bD\u0010EJ!\u0010G\u001a\u00020\f2\b\u0010<\u001a\u0004\u0018\u00010;2\u0006\u0010F\u001a\u00020!H\u0002¢\u0006\u0004\bG\u0010HJ\u0017\u0010J\u001a\u00020\f2\u0006\u0010I\u001a\u00020!H\u0002¢\u0006\u0004\bJ\u0010KJ\u0017\u0010L\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\bL\u00108J\u0017\u0010M\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\bM\u0010NJ\u0017\u0010O\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\bO\u00108J7\u0010V\u001a\u00020!2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010Q\u001a\u00020P2\u0006\u0010S\u001a\u00020R2\u0006\u0010T\u001a\u00020R2\u0006\u0010U\u001a\u00020RH\u0002¢\u0006\u0004\bV\u0010WJ!\u0010\\\u001a\u00020[2\u0006\u0010X\u001a\u00020\u000f2\b\u0010Z\u001a\u0004\u0018\u00010YH\u0002¢\u0006\u0004\b\\\u0010]J\u000f\u0010^\u001a\u00020'H\u0002¢\u0006\u0004\b^\u0010_J\u0019\u0010a\u001a\u0004\u0018\u00010Y2\u0006\u0010`\u001a\u00020\u0013H\u0002¢\u0006\u0004\ba\u0010bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010cR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010eR \u0010g\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020[0f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u0018\u0010i\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010kR\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010lR\u0016\u0010m\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010lR\u0018\u00104\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010lR\u0018\u0010n\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010lR\u0016\u0010o\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bo\u0010pR&\u0010.\u001a\u0012\u0012\u0004\u0012\u00020'0qj\b\u0012\u0004\u0012\u00020'`r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010sR\u0016\u0010/\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010tR\u0016\u00100\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010tR\u0016\u00101\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010tR\u0016\u00102\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010tR\u0016\u00103\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010tR\u0016\u0010u\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010tR\u0014\u0010v\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010tR$\u0010x\u001a\u0004\u0018\u00010w8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R\u0016\u0010~\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010tR\u001f\u0010\u007f\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001¨\u0006\u0083\u0001"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/actionmode/TextActionModeCallback;", "Landroid/view/ActionMode$Callback2;", "Landroid/content/Context;", "context", "Landroid/view/View;", "view", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/actionmode/ActionModeListener;", "actionModeDelegate", "<init>", "(Landroid/content/Context;Landroid/view/View;Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/actionmode/ActionModeListener;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$OnToolbarMenuClickListener;", "listener", "", "setOnToolbarMenuClickListener", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$OnToolbarMenuClickListener;)V", "Landroid/app/PendingIntent;", "pendingIntent", "setPendingIntent", "(Landroid/app/PendingIntent;)V", "", "show", "setShowTranslateMenu", "(Z)V", "Lkotlin/Function0;", "setOnDestroyListener", "(Lkotlin/jvm/functions/Function0;)V", "Landroid/view/ActionMode;", "mode", "Landroid/view/Menu;", ExternalSettingsProvider.EXTRA_MENU, "onCreateActionMode", "(Landroid/view/ActionMode;Landroid/view/Menu;)Z", "onPrepareActionMode", "Landroid/view/MenuItem;", "item", "onActionItemClicked", "(Landroid/view/ActionMode;Landroid/view/MenuItem;)Z", "onDestroyActionMode", "(Landroid/view/ActionMode;)V", "Landroid/graphics/Rect;", "outRect", "onGetContentRect", "(Landroid/view/ActionMode;Landroid/view/View;Landroid/graphics/Rect;)V", "", "selectedText", "", "visibleWordsRect", "isVerticalSelection", "isAllTextSelected", "isMultiSelectMode", "isLongPressSelection", "isMultiSelectEnabled", "selectedHtml", "setSelectedTextInformation", "(Ljava/lang/String;Ljava/util/List;ZZZZZLjava/lang/String;)V", "logMenuItems", "(Landroid/view/Menu;)V", "getAssistCategory", "(Landroid/view/MenuItem;)Ljava/lang/String;", "Landroid/app/KeyguardManager;", "keyguardManager", "isScreenLocked", "(Landroid/app/KeyguardManager;)Z", "onCopyClicked", "()V", "onSelectAllClicked", "onMultiSelectClicked", "onTranslateClicked", "onShareClicked", "(Landroid/app/KeyguardManager;)V", "assistMenu", "onAssistMenuClicked", "(Landroid/app/KeyguardManager;Landroid/view/MenuItem;)V", "assistMenuItem", "onAssistMenuClickedInternal", "(Landroid/view/MenuItem;)V", "populateMenuWithItems", "canShowCopyMenu", "(Landroid/content/Context;)Z", "updateAssistMenuItems", "Landroid/app/RemoteAction;", CommandContract.KEY_ACTION, "", "itemId", "order", "showAsAction", "addAssistMenuItem", "(Landroid/view/Menu;Landroid/app/RemoteAction;III)Landroid/view/MenuItem;", "intent", "Landroid/content/Intent;", "textClassificationIntent", "Landroid/view/View$OnClickListener;", "createIntentOnClickListener", "(Landroid/app/PendingIntent;Landroid/content/Intent;)Landroid/view/View$OnClickListener;", "getCurrentWindowBoundsWithoutInsets", "()Landroid/graphics/Rect;", "requestFromLock", "makeChooserIntent", "(Z)Landroid/content/Intent;", "Landroid/content/Context;", "Landroid/view/View;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/actionmode/ActionModeListener;", "", "assistClickHandlers", "Ljava/util/Map;", "onToolbarMenuClickListener", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$OnToolbarMenuClickListener;", "Landroid/app/PendingIntent;", "Ljava/lang/String;", "lastSelectedText", "lastSelectedHtml", "lastSelectedMenuItem", "Landroid/view/MenuItem;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "Z", "isMenuDirty", "canTranslate", "Landroid/view/textclassifier/TextClassification;", "textClassification", "Landroid/view/textclassifier/TextClassification;", "getTextClassification", "()Landroid/view/textclassifier/TextClassification;", "setTextClassification", "(Landroid/view/textclassifier/TextClassification;)V", "showTranslateMenu", "onDestroyListener", "Lkotlin/jvm/functions/Function0;", "Companion", "MenuItemType", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class TextActionModeCallback extends ActionMode.Callback2 {
    private final ActionModeListener actionModeDelegate;
    private final Map<MenuItem, View.OnClickListener> assistClickHandlers;
    private final boolean canTranslate;
    private final Context context;
    private boolean isAllTextSelected;
    private boolean isLongPressSelection;
    private boolean isMenuDirty;
    private boolean isMultiSelectEnabled;
    private boolean isMultiSelectMode;
    private boolean isVerticalSelection;
    private String lastSelectedHtml;
    private MenuItem lastSelectedMenuItem;
    private String lastSelectedText;
    private Function0 onDestroyListener;
    private TextExtractionDrawHelper.OnToolbarMenuClickListener onToolbarMenuClickListener;
    private PendingIntent pendingIntent;
    private String selectedHtml;
    private String selectedText;
    private boolean showTranslateMenu;
    private TextClassification textClassification;
    private View view;
    private ArrayList<Rect> visibleWordsRect;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0082\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/actionmode/TextActionModeCallback$MenuItemType;", "", "id", "", "<init>", "(Ljava/lang/String;II)V", "getId", "()I", "COPY", "TRANSLATE", "SELECT_ALL", "MULTI_SELECT", "SHARE", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public enum MenuItemType {
        COPY(1),
        TRANSLATE(2),
        SELECT_ALL(3),
        MULTI_SELECT(4),
        SHARE(5);

        private final int id;
        private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/actionmode/TextActionModeCallback$MenuItemType$Companion;", "", "<init>", "()V", "fromId", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/actionmode/TextActionModeCallback$MenuItemType;", "id", "", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final MenuItemType fromId(int id2) {
                Object next;
                Iterator<E> it = MenuItemType.getEntries().iterator();
                while (it.hasNext()) {
                    next = it.next();
                    if (((MenuItemType) next).getId() == id2) {
                        return (MenuItemType) next;
                    }
                }
                next = null;
                return (MenuItemType) next;
            }

            private Companion() {
            }
        }

        MenuItemType(int i11) {
            this.id = i11;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final int getId() {
            return this.id;
        }
    }

    public TextActionModeCallback(Context context, View view, ActionModeListener actionModeDelegate) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(view, "view");
        AbstractC6405j.m14278f(actionModeDelegate, "actionModeDelegate");
        this.context = context;
        this.view = view;
        this.actionModeDelegate = actionModeDelegate;
        this.assistClickHandlers = new HashMap();
        this.selectedText = "";
        this.lastSelectedText = "";
        this.visibleWordsRect = new ArrayList<>();
        this.isMultiSelectEnabled = true;
        this.canTranslate = PackageHelper.INSTANCE.isPackageExists(context, "com.samsung.android.app.interpreter");
        this.showTranslateMenu = true;
    }

    public static final /* synthetic */ TextExtractionDrawHelper.ActionModeListener access$getActionModeListener$p(TextActionModeCallback textActionModeCallback) {
        textActionModeCallback.getClass();
        return null;
    }

    private final MenuItem addAssistMenuItem(Menu menu, RemoteAction action, int itemId, int order, int showAsAction) {
        MenuItem menuItemAdd = menu.add(R.id.textAssist, itemId, order, action.getTitle().toString());
        menuItemAdd.setContentDescription(action.getContentDescription());
        if (action.shouldShowIcon()) {
            menuItemAdd.setIcon(action.getIcon().loadDrawable(this.context));
        }
        menuItemAdd.setShowAsAction(showAsAction);
        Map<MenuItem, View.OnClickListener> map = this.assistClickHandlers;
        PendingIntent actionIntent = action.getActionIntent();
        AbstractC6405j.m14277e(actionIntent, "getActionIntent(...)");
        TextClassification textClassification = this.textClassification;
        map.put(menuItemAdd, createIntentOnClickListener(actionIntent, textClassification != null ? textClassification.getIntent() : null));
        return menuItemAdd;
    }

    private final boolean canShowCopyMenu(Context context) {
        return !SemApiCompat.INSTANCE.isAfw(context);
    }

    private final View.OnClickListener createIntentOnClickListener(PendingIntent intent, Intent textClassificationIntent) {
        return new ViewOnClickListenerC4263a(intent, this, textClassificationIntent, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createIntentOnClickListener$lambda$7(PendingIntent pendingIntent, TextActionModeCallback textActionModeCallback, Intent intent, View view) {
        try {
            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
            activityOptionsMakeBasic.setPendingIntentBackgroundActivityLaunchAllowed(true);
            pendingIntent.send(textActionModeCallback.context, 0, intent, null, null, null, activityOptionsMakeBasic.toBundle());
            TextExtractionDrawHelper.OnToolbarMenuClickListener onToolbarMenuClickListener = textActionModeCallback.onToolbarMenuClickListener;
            if (onToolbarMenuClickListener != null) {
                onToolbarMenuClickListener.onExternalAppCalled();
            }
        } catch (PendingIntent.CanceledException e2) {
            LibLogger.m5343e("TextActionModeCallback", "Error sending PendingIntent", e2);
        }
    }

    private final String getAssistCategory(MenuItem item) {
        int itemId = item.getItemId();
        TextClassification textClassification = this.textClassification;
        if (item.getGroupId() != 16908353 || textClassification == null) {
            return String.valueOf(itemId);
        }
        int i11 = itemId == 16908353 ? 0 : itemId - 5;
        List<RemoteAction> actions = textClassification.getActions();
        AbstractC6405j.m14277e(actions, "getActions(...)");
        RemoteAction remoteAction = (RemoteAction) AbstractC7332o.m15723K(i11, actions);
        if (remoteAction == null) {
            return String.valueOf(itemId);
        }
        CapsuleUtil capsuleUtil = CapsuleUtil.INSTANCE;
        EntityType.Companion companion = EntityType.INSTANCE;
        EntityUtils entityUtils = EntityUtils.INSTANCE;
        return capsuleUtil.m5317x341dd59e(companion.toEntityType(entityUtils.getEntityTypeId(textClassification, remoteAction)), capsuleUtil.m5316x1811228(entityUtils.getEntityActionId(textClassification, remoteAction))).name();
    }

    private final Rect getCurrentWindowBoundsWithoutInsets() {
        Object systemService = this.context.getSystemService("window");
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        WindowMetrics currentWindowMetrics = ((WindowManager) systemService).getCurrentWindowMetrics();
        AbstractC6405j.m14277e(currentWindowMetrics, "getCurrentWindowMetrics(...)");
        Insets insets = currentWindowMetrics.getWindowInsets().getInsets(WindowInsets.Type.navigationBars() | WindowInsets.Type.systemBars());
        AbstractC6405j.m14277e(insets, "getInsets(...)");
        Rect rect = new Rect(currentWindowMetrics.getBounds());
        TaskBarUtils taskBarUtils = TaskBarUtils.INSTANCE;
        if (taskBarUtils.isTaskBarAvailable(this.context) == TaskBarUtils.TaskBarMode.None) {
            rect.inset(insets);
            return rect;
        }
        Insets insetsOf = Insets.of(insets.left, insets.top, insets.right, taskBarUtils.getTaskBarCurrentSize(this.context));
        AbstractC6405j.m14277e(insetsOf, "of(...)");
        rect.inset(insetsOf);
        return rect;
    }

    private final boolean isScreenLocked(KeyguardManager keyguardManager) {
        return keyguardManager != null && keyguardManager.isKeyguardLocked();
    }

    private final void logMenuItems(Menu menu) {
        String assistCategory;
        C5479h c5479hM20600g = AbstractC11346v1.m20600g(0, menu.size());
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(c5479hM20600g, 10));
        Iterator it = c5479hM20600g.iterator();
        while (it.hasNext()) {
            MenuItem item = menu.getItem(((C5478g) it).nextInt());
            MenuItemType menuItemTypeFromId = MenuItemType.INSTANCE.fromId(item.getItemId());
            if (menuItemTypeFromId == null || (assistCategory = menuItemTypeFromId.name()) == null) {
                assistCategory = getAssistCategory(item);
            }
            arrayList.add(assistCategory);
        }
        LibLogger.m5341d("TextActionModeCallback", "menu items: " + arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Intent makeChooserIntent(boolean requestFromLock) {
        String str = requestFromLock ? this.lastSelectedText : this.selectedText;
        String str2 = requestFromLock ? this.lastSelectedHtml : this.selectedHtml;
        if (str.length() <= 0) {
            return null;
        }
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.removeExtra("android.intent.extra.TEXT");
        intent.putExtra("android.intent.extra.TEXT", str);
        if (str2 != null) {
            intent.putExtra("android.intent.extra.HTML_TEXT", str2);
        }
        PendingIntent pendingIntent = this.pendingIntent;
        if (pendingIntent == null || !(this.context instanceof Activity)) {
            return Intent.createChooser(intent, null);
        }
        return Intent.createChooser(intent, null, pendingIntent != null ? pendingIntent.getIntentSender() : null);
    }

    private final void onAssistMenuClicked(KeyguardManager keyguardManager, final MenuItem assistMenu) {
        this.actionModeDelegate.onAssistMenuClicked();
        if (!isScreenLocked(keyguardManager)) {
            onAssistMenuClickedInternal(assistMenu);
            return;
        }
        this.lastSelectedText = this.selectedText;
        this.lastSelectedHtml = this.selectedHtml;
        if (keyguardManager != null) {
            Context context = this.context;
            AbstractC6405j.m14276d(context, "null cannot be cast to non-null type android.app.Activity");
            keyguardManager.requestDismissKeyguard((Activity) context, new KeyguardManager.KeyguardDismissCallback() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.selectionui.actionmode.TextActionModeCallback.onAssistMenuClicked.1
                @Override // android.app.KeyguardManager.KeyguardDismissCallback
                public void onDismissSucceeded() {
                    TextActionModeCallback.this.onAssistMenuClickedInternal(assistMenu);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onAssistMenuClickedInternal(MenuItem assistMenuItem) {
        View.OnClickListener onClickListener = this.assistClickHandlers.get(assistMenuItem);
        if (onClickListener != null) {
            onClickListener.onClick(this.view);
        }
    }

    private final void onCopyClicked() {
        LockScreenHelper.requestDismissKeyguard$default(LockScreenHelper.INSTANCE, this.context, new C4264b(this, 1), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCopyClicked$lambda$1(TextActionModeCallback textActionModeCallback) {
        String str = textActionModeCallback.selectedHtml;
        if (str != null) {
            ClipboardUtil.INSTANCE.copyHtmlClipboard(textActionModeCallback.context, textActionModeCallback.selectedText, str);
        } else {
            ClipboardUtil.INSTANCE.copyClipboard(textActionModeCallback.context, textActionModeCallback.selectedText);
        }
        textActionModeCallback.actionModeDelegate.onCopyClicked();
        return Unit.f28134a;
    }

    private final void onMultiSelectClicked(ActionMode mode) {
        this.isMultiSelectMode = true;
        this.isMenuDirty = true;
        this.actionModeDelegate.onMultiSelectClicked();
        mode.invalidate();
    }

    private final void onSelectAllClicked() {
        this.actionModeDelegate.onSelectAllClicked();
    }

    private final void onShareClicked(KeyguardManager keyguardManager) {
        if (isScreenLocked(keyguardManager)) {
            this.lastSelectedText = this.selectedText;
            this.lastSelectedHtml = this.selectedHtml;
            if (keyguardManager != null) {
                Context context = this.context;
                AbstractC6405j.m14276d(context, "null cannot be cast to non-null type android.app.Activity");
                keyguardManager.requestDismissKeyguard((Activity) context, new KeyguardManager.KeyguardDismissCallback() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.selectionui.actionmode.TextActionModeCallback.onShareClicked.1
                    @Override // android.app.KeyguardManager.KeyguardDismissCallback
                    public void onDismissSucceeded() {
                        Intent intentMakeChooserIntent = TextActionModeCallback.this.makeChooserIntent(true);
                        if (intentMakeChooserIntent != null) {
                            TextActionModeCallback textActionModeCallback = TextActionModeCallback.this;
                            intentMakeChooserIntent.setFlags(268435456);
                            ((Activity) textActionModeCallback.context).startActivity(intentMakeChooserIntent);
                            TextExtractionDrawHelper.OnToolbarMenuClickListener onToolbarMenuClickListener = textActionModeCallback.onToolbarMenuClickListener;
                            if (onToolbarMenuClickListener != null) {
                                onToolbarMenuClickListener.onExternalAppCalled();
                            }
                            textActionModeCallback.actionModeDelegate.onShareClicked();
                            TextActionModeCallback.access$getActionModeListener$p(textActionModeCallback);
                        }
                        TextActionModeCallback.this.lastSelectedText = "";
                        TextActionModeCallback.this.lastSelectedHtml = null;
                    }
                });
                return;
            }
            return;
        }
        Intent intentMakeChooserIntent = makeChooserIntent(false);
        if (intentMakeChooserIntent != null) {
            intentMakeChooserIntent.setFlags(this.context instanceof Activity ? SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING : 268435456);
            this.context.startActivity(intentMakeChooserIntent);
            TextExtractionDrawHelper.OnToolbarMenuClickListener onToolbarMenuClickListener = this.onToolbarMenuClickListener;
            if (onToolbarMenuClickListener != null) {
                onToolbarMenuClickListener.onExternalAppCalled();
            }
            this.actionModeDelegate.onShareClicked();
        }
    }

    private final void onTranslateClicked() {
        LockScreenHelper.requestDismissKeyguard$default(LockScreenHelper.INSTANCE, this.context, new C4264b(this, 0), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onTranslateClicked$lambda$3(TextActionModeCallback textActionModeCallback) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.samsung.android.app.interpreter", "com.samsung.android.app.interpreter.translation.view.TranslationActivity"));
        intent.putExtra("android.intent.extra.TEXT", textActionModeCallback.selectedText);
        if (textActionModeCallback.context instanceof Activity) {
            intent.setFlags(SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING);
        } else {
            intent.setFlags(268435456);
        }
        try {
            textActionModeCallback.context.startActivity(intent);
            TextExtractionDrawHelper.OnToolbarMenuClickListener onToolbarMenuClickListener = textActionModeCallback.onToolbarMenuClickListener;
            if (onToolbarMenuClickListener != null) {
                onToolbarMenuClickListener.onExternalAppCalled();
            }
            textActionModeCallback.actionModeDelegate.onTranslateClicked();
        } catch (ActivityNotFoundException e2) {
            LibLogger.m5343e("TextActionModeCallback", "ActivityNotFoundException", e2);
        }
        return Unit.f28134a;
    }

    private final void populateMenuWithItems(Menu menu) {
        this.assistClickHandlers.clear();
        if (!this.isMultiSelectMode) {
            updateAssistMenuItems(menu);
        }
        if (canShowCopyMenu(this.context)) {
            MenuItemType menuItemType = MenuItemType.COPY;
            menu.add(0, menuItemType.getId(), menuItemType.getId(), R$string.copy);
        }
        if (this.showTranslateMenu && Rune.INSTANCE.getSUPPORT_TRANSLATION() && this.canTranslate) {
            MenuItemType menuItemType2 = MenuItemType.TRANSLATE;
            menu.add(0, menuItemType2.getId(), menuItemType2.getId(), R$string.translate).setShowAsAction(1);
        }
        if (!this.isAllTextSelected) {
            MenuItemType menuItemType3 = MenuItemType.SELECT_ALL;
            menu.add(0, menuItemType3.getId(), menuItemType3.getId(), R$string.selectAll);
        }
        if (Rune.INSTANCE.getSUPPORT_MULTI_SELECT() && this.isMultiSelectEnabled && !this.isMultiSelectMode && !this.isLongPressSelection) {
            MenuItemType menuItemType4 = MenuItemType.MULTI_SELECT;
            menu.add(0, menuItemType4.getId(), menuItemType4.getId(), R$string.multi_select);
        }
        MenuItemType menuItemType5 = MenuItemType.SHARE;
        menu.add(0, menuItemType5.getId(), menuItemType5.getId(), R$string.share);
    }

    public static /* synthetic */ void setSelectedTextInformation$default(TextActionModeCallback textActionModeCallback, String str, List list, boolean z9, boolean z11, boolean z12, boolean z13, boolean z14, String str2, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            z12 = false;
        }
        if ((i11 & 32) != 0) {
            z13 = false;
        }
        if ((i11 & 64) != 0) {
            z14 = true;
        }
        if ((i11 & 128) != 0) {
            str2 = null;
        }
        textActionModeCallback.setSelectedTextInformation(str, list, z9, z11, z12, z13, z14, str2);
    }

    private final void updateAssistMenuItems(Menu menu) {
        TextClassification textClassification = this.textClassification;
        if (textClassification != null) {
            if (textClassification.getActions().isEmpty()) {
                LibLogger.m5341d("TextActionModeCallback", "updateAssistMenuItems - Null or Empty, or screen is locked");
                return;
            }
            if (menu.findItem(R.id.textAssist) == null) {
                RemoteAction remoteAction = textClassification.getActions().get(0);
                AbstractC6405j.m14277e(remoteAction, "get(...)");
                addAssistMenuItem(menu, remoteAction, R.id.textAssist, 0, 2);
            }
            int size = textClassification.getActions().size();
            if (size <= 1 || menu.findItem(6) != null) {
                return;
            }
            int i11 = size > 3 ? 3 : size;
            for (int i12 = 1; i12 < i11; i12++) {
                RemoteAction remoteAction2 = textClassification.getActions().get(i12);
                AbstractC6405j.m14277e(remoteAction2, "get(...)");
                int i13 = i12 + 5;
                addAssistMenuItem(menu, remoteAction2, i13, i13, 0);
            }
        }
    }

    @Override // android.view.ActionMode.Callback
    public boolean onActionItemClicked(ActionMode mode, MenuItem item) {
        AbstractC6405j.m14278f(mode, "mode");
        AbstractC6405j.m14278f(item, "item");
        int itemId = item.getItemId();
        this.lastSelectedMenuItem = item;
        KeyguardManager keyguardManager = (KeyguardManager) this.context.getSystemService("keyguard");
        if (item.getGroupId() == 16908353) {
            onAssistMenuClicked(keyguardManager, item);
        }
        if (itemId == MenuItemType.COPY.getId()) {
            onCopyClicked();
            return true;
        }
        if (itemId == MenuItemType.SELECT_ALL.getId()) {
            onSelectAllClicked();
            return true;
        }
        if (itemId == MenuItemType.TRANSLATE.getId()) {
            onTranslateClicked();
            return true;
        }
        if (itemId == MenuItemType.SHARE.getId()) {
            onShareClicked(keyguardManager);
            return true;
        }
        if (itemId != MenuItemType.MULTI_SELECT.getId()) {
            return true;
        }
        onMultiSelectClicked(mode);
        return true;
    }

    @Override // android.view.ActionMode.Callback
    public boolean onCreateActionMode(ActionMode mode, Menu menu) {
        AbstractC6405j.m14278f(mode, "mode");
        AbstractC6405j.m14278f(menu, "menu");
        mode.setTitle("");
        mode.setSubtitle("");
        mode.setTitleOptionalHint(true);
        populateMenuWithItems(menu);
        logMenuItems(menu);
        return true;
    }

    @Override // android.view.ActionMode.Callback
    public void onDestroyActionMode(ActionMode mode) {
        AbstractC6405j.m14278f(mode, "mode");
        Function0 function0 = this.onDestroyListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // android.view.ActionMode.Callback2
    public void onGetContentRect(ActionMode mode, View view, Rect outRect) {
        AbstractC6405j.m14278f(mode, "mode");
        AbstractC6405j.m14278f(view, "view");
        AbstractC6405j.m14278f(outRect, "outRect");
        if (this.visibleWordsRect.isEmpty()) {
            return;
        }
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        Rect currentWindowBoundsWithoutInsets = getCurrentWindowBoundsWithoutInsets();
        currentWindowBoundsWithoutInsets.offset(-iArr[0], -iArr[1]);
        LibLogger.m5341d("TextActionModeCallback", AbstractC6317a.m14167k("current location in window: (", ArcCommonLog.TAG_COMMA, ")", iArr[0], iArr[1]));
        LibLogger.m5341d("TextActionModeCallback", "current window bounds: " + currentWindowBoundsWithoutInsets);
        Iterator<T> it = this.visibleWordsRect.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        int i11 = ((Rect) it.next()).left;
        while (it.hasNext()) {
            int i12 = ((Rect) it.next()).left;
            if (i11 > i12) {
                i11 = i12;
            }
        }
        int i13 = i11 - iArr[0];
        Iterator<T> it2 = this.visibleWordsRect.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        int i14 = ((Rect) it2.next()).top;
        while (it2.hasNext()) {
            int i15 = ((Rect) it2.next()).top;
            if (i14 > i15) {
                i14 = i15;
            }
        }
        int i16 = i14 - iArr[1];
        Iterator<T> it3 = this.visibleWordsRect.iterator();
        if (!it3.hasNext()) {
            throw new NoSuchElementException();
        }
        int i17 = ((Rect) it3.next()).right;
        while (it3.hasNext()) {
            int i18 = ((Rect) it3.next()).right;
            if (i17 < i18) {
                i17 = i18;
            }
        }
        int i19 = i17 - iArr[0];
        Iterator<T> it4 = this.visibleWordsRect.iterator();
        if (!it4.hasNext()) {
            throw new NoSuchElementException();
        }
        int i21 = ((Rect) it4.next()).bottom;
        while (it4.hasNext()) {
            int i22 = ((Rect) it4.next()).bottom;
            if (i21 < i22) {
                i21 = i22;
            }
        }
        Rect rect = new Rect(i13, i16, i19, i21 - iArr[1]);
        Rect rect2 = new Rect();
        if (!rect2.setIntersect(currentWindowBoundsWithoutInsets, rect)) {
            rect2 = rect;
        }
        if (this.isVerticalSelection) {
            rect2.top -= 30;
            rect2.bottom -= 30;
        }
        LibLogger.m5341d("TextActionModeCallback", "visibleRect: " + rect + " targetRect: " + rect2);
        outRect.set(rect2);
    }

    @Override // android.view.ActionMode.Callback
    public boolean onPrepareActionMode(ActionMode mode, Menu menu) {
        AbstractC6405j.m14278f(mode, "mode");
        AbstractC6405j.m14278f(menu, "menu");
        if (this.isMenuDirty) {
            menu.clear();
            populateMenuWithItems(menu);
            this.isMenuDirty = false;
            logMenuItems(menu);
            return true;
        }
        if (!this.isMultiSelectMode) {
            int size = menu.size();
            updateAssistMenuItems(menu);
            if (menu.size() != size) {
                logMenuItems(menu);
            }
        }
        return false;
    }

    public final void setOnDestroyListener(Function0 listener) {
        AbstractC6405j.m14278f(listener, "listener");
        this.onDestroyListener = listener;
    }

    public final void setOnToolbarMenuClickListener(TextExtractionDrawHelper.OnToolbarMenuClickListener listener) {
        AbstractC6405j.m14278f(listener, "listener");
        this.onToolbarMenuClickListener = listener;
    }

    public final void setPendingIntent(PendingIntent pendingIntent) {
        this.pendingIntent = pendingIntent;
    }

    public final void setSelectedTextInformation(String selectedText, List<Rect> visibleWordsRect, boolean isVerticalSelection, boolean isAllTextSelected, boolean isMultiSelectMode, boolean isLongPressSelection, boolean isMultiSelectEnabled, String selectedHtml) {
        AbstractC6405j.m14278f(selectedText, "selectedText");
        AbstractC6405j.m14278f(visibleWordsRect, "visibleWordsRect");
        this.selectedText = selectedText;
        this.selectedHtml = selectedHtml;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(visibleWordsRect, 10));
        Iterator<T> it = visibleWordsRect.iterator();
        while (it.hasNext()) {
            arrayList.add(new Rect((Rect) it.next()));
        }
        this.visibleWordsRect = new ArrayList<>(arrayList);
        this.isVerticalSelection = isVerticalSelection;
        if (this.isAllTextSelected != isAllTextSelected || this.isMultiSelectMode != isMultiSelectMode || this.isLongPressSelection != isLongPressSelection || this.isMultiSelectEnabled != isMultiSelectEnabled) {
            this.isMenuDirty = true;
        }
        this.isAllTextSelected = isAllTextSelected;
        this.isMultiSelectMode = isMultiSelectMode;
        this.isLongPressSelection = isLongPressSelection;
        this.isMultiSelectEnabled = isMultiSelectEnabled;
    }

    public final void setShowTranslateMenu(boolean show) {
        this.showTranslateMenu = show;
    }

    public final void setTextClassification(TextClassification textClassification) {
        this.textClassification = textClassification;
    }
}
