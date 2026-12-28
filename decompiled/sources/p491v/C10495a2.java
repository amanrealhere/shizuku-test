package p491v;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import p464u.C9944h;
import p464u.C9949m;
import p464u.MenuC9947k;

/* JADX INFO: renamed from: v.a2 */
/* JADX INFO: loaded from: classes.dex */
public final class C10495a2 extends C10553l1 {

    /* JADX INFO: renamed from: p2 */
    public final int f41979p2;

    /* JADX INFO: renamed from: q2 */
    public final int f41980q2;

    /* JADX INFO: renamed from: r2 */
    public InterfaceC10623z1 f41981r2;

    /* JADX INFO: renamed from: s2 */
    public C9949m f41982s2;

    public C10495a2(Context context, boolean z9) {
        super(context, z9);
        if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
            this.f41979p2 = 21;
            this.f41980q2 = 22;
        } else {
            this.f41979p2 = 22;
            this.f41980q2 = 21;
        }
    }

    @Override // p491v.C10553l1, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        C9944h c9944h;
        int headersCount;
        int iPointToPosition;
        int i11;
        if (this.f41981r2 != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                headersCount = headerViewListAdapter.getHeadersCount();
                c9944h = (C9944h) headerViewListAdapter.getWrappedAdapter();
            } else {
                c9944h = (C9944h) adapter;
                headersCount = 0;
            }
            C9949m item = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i11 = iPointToPosition - headersCount) < 0 || i11 >= c9944h.getCount()) ? null : c9944h.getItem(i11);
            C9949m c9949m = this.f41982s2;
            if (c9949m != item) {
                MenuC9947k menuC9947k = c9944h.f40723a;
                if (c9949m != null) {
                    this.f41981r2.mo19794d(menuC9947k, c9949m);
                }
                this.f41982s2 = item;
                if (item != null) {
                    this.f41981r2.mo19795m(menuC9947k, item);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        AccessibilityNodeInfo.CollectionInfo collectionInfo;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (Build.VERSION.SDK_INT < 37 || !(getAdapter() instanceof C9944h) || (collectionInfo = accessibilityNodeInfo.getCollectionInfo()) == null || collectionInfo.getRowCount() != -1) {
            return;
        }
        int count = getCount();
        accessibilityNodeInfo.setCollectionInfo(new AccessibilityNodeInfo.CollectionInfo.Builder().setRowCount(count).setColumnCount(1).setItemCount(count).setHierarchical(collectionInfo.isHierarchical()).setSelectionMode(collectionInfo.getSelectionMode()).build());
    }

    @Override // p491v.C10553l1, android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i11, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i11 == this.f41979p2) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        }
        if (listMenuItemView == null || i11 != this.f41980q2) {
            return super.onKeyDown(i11, keyEvent);
        }
        setSelection(-1);
        ListAdapter adapter = getAdapter();
        (adapter instanceof HeaderViewListAdapter ? (C9944h) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (C9944h) adapter).f40723a.m19226c(false);
        return true;
    }

    public void setHoverListener(InterfaceC10623z1 interfaceC10623z1) {
        this.f41981r2 = interfaceC10623z1;
    }

    @Override // p491v.C10553l1, android.view.View
    public /* bridge */ /* synthetic */ void setPressed(boolean z9) {
        super.setPressed(z9);
    }

    @Override // p491v.C10553l1, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
