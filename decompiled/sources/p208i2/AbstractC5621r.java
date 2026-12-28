package p208i2;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6407l;
import kotlin.jvm.internal.C6417v;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: i2.r */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5621r {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ KProperty[] f25675a;

    static {
        C6407l c6407l = new C6407l(AbstractC5621r.class, "stateDescription", "getStateDescription(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1);
        C6417v c6417v = AbstractC6416u.f28156a;
        f25675a = new KProperty[]{c6417v.mo14290e(c6407l), AbstractC2834b.m8488e(AbstractC5621r.class, "progressBarRangeInfo", "getProgressBarRangeInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ProgressBarRangeInfo;", 1, c6417v), AbstractC2834b.m8488e(AbstractC5621r.class, "paneTitle", "getPaneTitle(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1, c6417v), AbstractC2834b.m8488e(AbstractC5621r.class, "liveRegion", "getLiveRegion(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1, c6417v), AbstractC2834b.m8488e(AbstractC5621r.class, "focused", "getFocused(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC5621r.class, "isContainer", "isContainer(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC5621r.class, "isTraversalGroup", "isTraversalGroup(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC5621r.class, "contentType", "getContentType(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/autofill/ContentType;", 1, c6417v), AbstractC2834b.m8488e(AbstractC5621r.class, "contentDataType", "getContentDataType(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1, c6417v), AbstractC2834b.m8488e(AbstractC5621r.class, "traversalIndex", "getTraversalIndex(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)F", 1, c6417v), AbstractC2834b.m8488e(AbstractC5621r.class, "horizontalScrollAxisRange", "getHorizontalScrollAxisRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;", 1, c6417v), AbstractC2834b.m8488e(AbstractC5621r.class, "verticalScrollAxisRange", "getVerticalScrollAxisRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;", 1, c6417v), AbstractC2834b.m8488e(AbstractC5621r.class, "role", "getRole(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1, c6417v), AbstractC2834b.m8488e(AbstractC5621r.class, "testTag", "getTestTag(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1, c6417v), AbstractC2834b.m8488e(AbstractC5621r.class, "textSubstitution", "getTextSubstitution(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;", 1, c6417v), AbstractC2834b.m8488e(AbstractC5621r.class, "isShowingTextSubstitution", "isShowingTextSubstitution(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC5621r.class, "editableText", "getEditableText(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;", 1, c6417v), AbstractC2834b.m8488e(AbstractC5621r.class, "textSelectionRange", "getTextSelectionRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)J", 1, c6417v), AbstractC2834b.m8488e(AbstractC5621r.class, "imeAction", "getImeAction(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1, c6417v), AbstractC2834b.m8488e(AbstractC5621r.class, "selected", "getSelected(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC5621r.class, "collectionInfo", "getCollectionInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionInfo;", 1, c6417v), AbstractC2834b.m8488e(AbstractC5621r.class, "collectionItemInfo", "getCollectionItemInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionItemInfo;", 1, c6417v), AbstractC2834b.m8488e(AbstractC5621r.class, "toggleableState", "getToggleableState(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/state/ToggleableState;", 1, c6417v), AbstractC2834b.m8488e(AbstractC5621r.class, "isEditable", "isEditable(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1, c6417v), AbstractC2834b.m8488e(AbstractC5621r.class, "maxTextLength", "getMaxTextLength(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1, c6417v), AbstractC2834b.m8488e(AbstractC5621r.class, "customActions", "getCustomActions(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/util/List;", 1, c6417v)};
        C5622s c5622s = C5619p.f25648a;
        C5622s c5622s2 = AbstractC5611h.f25589a;
    }

    /* JADX INFO: renamed from: a */
    public static final C5622s m13140a(String str) {
        C5622s c5622s = new C5622s(str);
        c5622s.f25678c = true;
        return c5622s;
    }

    /* JADX INFO: renamed from: b */
    public static final C5622s m13141b(String str, Function2 function2) {
        return new C5622s(str, true, function2);
    }

    /* JADX INFO: renamed from: c */
    public static final void m13142c(C5612i c5612i, int i11) {
        C5622s c5622s = C5619p.f25665r;
        KProperty kProperty = f25675a[12];
        c5622s.m13143a(c5612i, new C5609f(i11));
    }
}
