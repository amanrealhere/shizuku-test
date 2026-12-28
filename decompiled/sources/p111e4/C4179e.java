package p111e4;

import android.R;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityNodeInfo;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: e4.e */
/* JADX INFO: loaded from: classes.dex */
public final class C4179e {

    /* JADX INFO: renamed from: a */
    public final AccessibilityNodeInfo f21294a;

    /* JADX INFO: renamed from: b */
    public int f21295b = -1;

    /* JADX INFO: renamed from: c */
    public int f21296c = -1;

    public C4179e(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f21294a = accessibilityNodeInfo;
    }

    /* JADX INFO: renamed from: d */
    public static String m11578d(int i11) {
        if (i11 == 1) {
            return "ACTION_FOCUS";
        }
        if (i11 == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i11) {
            case 4:
                return "ACTION_SELECT";
            case 8:
                return "ACTION_CLEAR_SELECTION";
            case 16:
                return "ACTION_CLICK";
            case 32:
                return "ACTION_LONG_CLICK";
            case 64:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case 128:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case 256:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case 512:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case SpenSettingSelectionInfo.FIND_TYPE_FORMULA /* 1024 */:
                return "ACTION_NEXT_HTML_ELEMENT";
            case SpenSettingSelectionInfo.FIND_TYPE_TABLE /* 2048 */:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case SpenSettingSelectionInfo.FIND_TYPE_WEB /* 4096 */:
                return "ACTION_SCROLL_FORWARD";
            case SpenSettingSelectionInfo.FIND_TYPE_PAINTING /* 8192 */:
                return "ACTION_SCROLL_BACKWARD";
            case 16384:
                return "ACTION_COPY";
            case SpenSettingSelectionInfo.FIND_TYPE_VIDEO /* 32768 */:
                return "ACTION_PASTE";
            case SpenSettingSelectionInfo.FIND_TYPE_LINK /* 65536 */:
                return "ACTION_CUT";
            case SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH /* 131072 */:
                return "ACTION_SET_SELECTION";
            case SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN /* 262144 */:
                return "ACTION_EXPAND";
            case SpenSettingSelectionInfo.FIND_TYPE_PLOT /* 524288 */:
                return "ACTION_COLLAPSE";
            case 2097152:
                return "ACTION_SET_TEXT";
            case R.id.accessibilityActionMoveWindow:
                return "ACTION_MOVE_WINDOW";
            case R.id.accessibilityActionScrollInDirection:
                return "ACTION_SCROLL_IN_DIRECTION";
            default:
                switch (i11) {
                    case R.id.accessibilityActionShowOnScreen:
                        return "ACTION_SHOW_ON_SCREEN";
                    case R.id.accessibilityActionScrollToPosition:
                        return "ACTION_SCROLL_TO_POSITION";
                    case R.id.accessibilityActionScrollUp:
                        return "ACTION_SCROLL_UP";
                    case R.id.accessibilityActionScrollLeft:
                        return "ACTION_SCROLL_LEFT";
                    case R.id.accessibilityActionScrollDown:
                        return "ACTION_SCROLL_DOWN";
                    case R.id.accessibilityActionScrollRight:
                        return "ACTION_SCROLL_RIGHT";
                    case R.id.accessibilityActionContextClick:
                        return "ACTION_CONTEXT_CLICK";
                    case R.id.accessibilityActionSetProgress:
                        return "ACTION_SET_PROGRESS";
                    default:
                        switch (i11) {
                            case R.id.accessibilityActionShowTooltip:
                                return "ACTION_SHOW_TOOLTIP";
                            case R.id.accessibilityActionHideTooltip:
                                return "ACTION_HIDE_TOOLTIP";
                            case R.id.accessibilityActionPageUp:
                                return "ACTION_PAGE_UP";
                            case R.id.accessibilityActionPageDown:
                                return "ACTION_PAGE_DOWN";
                            case R.id.accessibilityActionPageLeft:
                                return "ACTION_PAGE_LEFT";
                            case R.id.accessibilityActionPageRight:
                                return "ACTION_PAGE_RIGHT";
                            case R.id.accessibilityActionPressAndHold:
                                return "ACTION_PRESS_AND_HOLD";
                            default:
                                switch (i11) {
                                    case R.id.accessibilityActionImeEnter:
                                        return "ACTION_IME_ENTER";
                                    case R.id.accessibilityActionDragStart:
                                        return "ACTION_DRAG_START";
                                    case R.id.accessibilityActionDragDrop:
                                        return "ACTION_DRAG_DROP";
                                    case R.id.accessibilityActionDragCancel:
                                        return "ACTION_DRAG_CANCEL";
                                    default:
                                        return "ACTION_UNKNOWN";
                                }
                        }
                }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m11579a(int i11) {
        this.f21294a.addAction(i11);
    }

    /* JADX INFO: renamed from: b */
    public final void m11580b(C4176b c4176b) {
        this.f21294a.addAction((AccessibilityNodeInfo.AccessibilityAction) c4176b.f21288a);
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList m11581c(String str) {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f21294a;
        ArrayList<Integer> integerArrayList = accessibilityNodeInfo.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        accessibilityNodeInfo.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public final CharSequence m11582e() {
        boolean zIsEmpty = m11581c("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
        AccessibilityNodeInfo accessibilityNodeInfo = this.f21294a;
        if (zIsEmpty) {
            return accessibilityNodeInfo.getText();
        }
        ArrayList arrayListM11581c = m11581c("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        ArrayList arrayListM11581c2 = m11581c("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        ArrayList arrayListM11581c3 = m11581c("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        ArrayList arrayListM11581c4 = m11581c("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        SpannableString spannableString = new SpannableString(TextUtils.substring(accessibilityNodeInfo.getText(), 0, accessibilityNodeInfo.getText().length()));
        for (int i11 = 0; i11 < arrayListM11581c.size(); i11++) {
            spannableString.setSpan(new C4175a(((Integer) arrayListM11581c4.get(i11)).intValue(), this, accessibilityNodeInfo.getExtras().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), ((Integer) arrayListM11581c.get(i11)).intValue(), ((Integer) arrayListM11581c2.get(i11)).intValue(), ((Integer) arrayListM11581c3.get(i11)).intValue());
        }
        return spannableString;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C4179e)) {
            return false;
        }
        C4179e c4179e = (C4179e) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = c4179e.f21294a;
        AccessibilityNodeInfo accessibilityNodeInfo2 = this.f21294a;
        if (accessibilityNodeInfo2 == null) {
            if (accessibilityNodeInfo != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo2.equals(accessibilityNodeInfo)) {
            return false;
        }
        return this.f21296c == c4179e.f21296c && this.f21295b == c4179e.f21295b;
    }

    /* JADX INFO: renamed from: f */
    public final void m11583f(String str) {
        this.f21294a.setClassName(str);
    }

    /* JADX INFO: renamed from: g */
    public final void m11584g(C4178d c4178d) {
        this.f21294a.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) c4178d.f21293b);
    }

    /* JADX INFO: renamed from: h */
    public final void m11585h(CharSequence charSequence) {
        this.f21294a.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", charSequence);
    }

    public final int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f21294a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public final void m11586i(boolean z9) {
        this.f21294a.setScrollable(z9);
    }

    /* JADX INFO: renamed from: j */
    public final void m11587j(CharSequence charSequence) {
        this.f21294a.setText(charSequence);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        Rect rect = new Rect();
        AccessibilityNodeInfo accessibilityNodeInfo = this.f21294a;
        accessibilityNodeInfo.getBoundsInParent(rect);
        sb2.append("; boundsInParent: " + rect);
        accessibilityNodeInfo.getBoundsInScreen(rect);
        sb2.append("; boundsInScreen: " + rect);
        accessibilityNodeInfo.getBoundsInWindow(rect);
        sb2.append("; boundsInWindow: " + rect);
        sb2.append("; packageName: ");
        sb2.append(accessibilityNodeInfo.getPackageName());
        sb2.append("; className: ");
        sb2.append(accessibilityNodeInfo.getClassName());
        sb2.append("; text: ");
        sb2.append(m11582e());
        sb2.append("; error: ");
        sb2.append(accessibilityNodeInfo.getError());
        sb2.append("; maxTextLength: ");
        sb2.append(accessibilityNodeInfo.getMaxTextLength());
        sb2.append("; stateDescription: ");
        sb2.append(accessibilityNodeInfo.getStateDescription());
        sb2.append("; contentDescription: ");
        sb2.append(accessibilityNodeInfo.getContentDescription());
        sb2.append("; supplementalDescription: ");
        int i11 = Build.VERSION.SDK_INT;
        sb2.append(i11 >= 36 ? AbstractC4177c.m11574c(accessibilityNodeInfo) : accessibilityNodeInfo.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.SUPPLEMENTAL_DESCRIPTION_KEY"));
        sb2.append("; tooltipText: ");
        sb2.append(accessibilityNodeInfo.getTooltipText());
        sb2.append("; viewIdResName: ");
        sb2.append(accessibilityNodeInfo.getViewIdResourceName());
        sb2.append("; uniqueId: ");
        sb2.append(accessibilityNodeInfo.getUniqueId());
        sb2.append("; checkable: ");
        sb2.append(accessibilityNodeInfo.isCheckable());
        sb2.append("; checked: ");
        int iM11572a = i11 >= 36 ? AbstractC4177c.m11572a(accessibilityNodeInfo) : accessibilityNodeInfo.getExtras().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.CHECKED_KEY", accessibilityNodeInfo.isChecked() ? 1 : 0);
        String str = "PARTIAL";
        sb2.append(iM11572a == 1 ? "TRUE" : iM11572a == 2 ? "PARTIAL" : "FALSE");
        sb2.append("; fieldRequired: ");
        sb2.append(i11 >= 36 ? AbstractC4177c.m11575d(accessibilityNodeInfo) : accessibilityNodeInfo.getExtras().getBoolean("androidx.view.accessibility.AccessibilityNodeInfoCompat.IS_REQUIRED_KEY"));
        sb2.append("; focusable: ");
        sb2.append(accessibilityNodeInfo.isFocusable());
        sb2.append("; focused: ");
        sb2.append(accessibilityNodeInfo.isFocused());
        sb2.append("; selected: ");
        sb2.append(accessibilityNodeInfo.isSelected());
        sb2.append("; clickable: ");
        sb2.append(accessibilityNodeInfo.isClickable());
        sb2.append("; longClickable: ");
        sb2.append(accessibilityNodeInfo.isLongClickable());
        sb2.append("; contextClickable: ");
        sb2.append(accessibilityNodeInfo.isContextClickable());
        sb2.append("; expandedState: ");
        int iM11573b = i11 >= 36 ? AbstractC4177c.m11573b(accessibilityNodeInfo) : accessibilityNodeInfo.getExtras().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.EXPANDED_STATE_KEY", 0);
        if (iM11573b == 0) {
            str = "UNDEFINED";
        } else if (iM11573b == 1) {
            str = "COLLAPSED";
        } else if (iM11573b != 2) {
            str = iM11573b != 3 ? "UNKNOWN" : "FULL";
        }
        sb2.append(str);
        sb2.append("; enabled: ");
        sb2.append(accessibilityNodeInfo.isEnabled());
        sb2.append("; password: ");
        sb2.append(accessibilityNodeInfo.isPassword());
        sb2.append("; scrollable: " + accessibilityNodeInfo.isScrollable());
        sb2.append("; containerTitle: ");
        sb2.append(accessibilityNodeInfo.getContainerTitle());
        sb2.append("; granularScrollingSupported: ");
        Bundle extras = accessibilityNodeInfo.getExtras();
        sb2.append(extras != null && (extras.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & 67108864) == 67108864);
        sb2.append("; importantForAccessibility: ");
        sb2.append(accessibilityNodeInfo.isImportantForAccessibility());
        sb2.append("; visible: ");
        sb2.append(accessibilityNodeInfo.isVisibleToUser());
        sb2.append("; isTextSelectable: ");
        sb2.append(accessibilityNodeInfo.isTextSelectable());
        sb2.append("; accessibilityDataSensitive: ");
        sb2.append(accessibilityNodeInfo.isAccessibilityDataSensitive());
        sb2.append("; [");
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = accessibilityNodeInfo.getActionList();
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i12 = 0; i12 < size; i12++) {
            arrayList.add(new C4176b(actionList.get(i12), 0, null, null, null));
        }
        for (int i13 = 0; i13 < arrayList.size(); i13++) {
            C4176b c4176b = (C4176b) arrayList.get(i13);
            int iM11571a = c4176b.m11571a();
            Object obj = c4176b.f21288a;
            String strM11578d = m11578d(iM11571a);
            if (strM11578d.equals("ACTION_UNKNOWN") && ((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel() != null) {
                strM11578d = ((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel().toString();
            }
            sb2.append(strM11578d);
            if (i13 != arrayList.size() - 1) {
                sb2.append(ArcCommonLog.TAG_COMMA);
            }
        }
        sb2.append("]");
        return sb2.toString();
    }
}
