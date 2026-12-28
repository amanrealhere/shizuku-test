package p303m5;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceScreen;
import androidx.preference.PreferenceViewHolder;
import androidx.preference.SeekBarPreference;
import androidx.preference.SeslSwitchPreferenceScreen;
import androidx.preference.SwitchPreference;
import androidx.preference.SwitchPreferenceCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import p012ab.RunnableC0209u;
import p083d4.AbstractC3898n0;
import p271kx.C6455o;
import p522w9.AbstractC11227oc;
import p578y9.AbstractC12433hb;
import p578y9.AbstractC12522mb;

/* JADX INFO: renamed from: m5.z */
/* JADX INFO: loaded from: classes.dex */
public class C7195z extends RecyclerView.Adapter implements InterfaceC7183n, InterfaceC7192w {
    private static final String TAG = "PreferenceGroupAdapter";
    private List<Integer> mAccessibilityPositionTable;
    private ViewGroup mParent;
    private final PreferenceGroup mPreferenceGroup;
    private final List<C7194y> mPreferenceResourceDescriptors;
    private List<Preference> mPreferences;
    private List<Preference> mVisiblePreferences;
    private final Runnable mSyncRunnable = new RunnableC0209u(28, this);
    private int mCategoryLayoutId = R.layout.sesl_preference_category;
    private boolean mIsCategoryAfter = false;
    private Preference mNextPreference = null;
    private Preference mNextGroupPreference = null;
    private int mParentWidth = 0;
    private final Handler mHandler = new Handler(Looper.getMainLooper());

    public C7195z(PreferenceGroup preferenceGroup) {
        this.mPreferenceGroup = preferenceGroup;
        preferenceGroup.f2542B2 = this;
        this.mPreferences = new ArrayList();
        this.mVisiblePreferences = new ArrayList();
        this.mPreferenceResourceDescriptors = new ArrayList();
        this.mAccessibilityPositionTable = new ArrayList();
        if (preferenceGroup instanceof PreferenceScreen) {
            setHasStableIds(((PreferenceScreen) preferenceGroup).f2599Y2);
        } else {
            setHasStableIds(true);
        }
        updatePreferences();
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList m15516a(PreferenceGroup preferenceGroup) {
        ArrayList arrayList = new ArrayList();
        ArrayList<Preference> arrayList2 = new ArrayList();
        int size = preferenceGroup.f2593S2.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            Preference preferenceM1660I = preferenceGroup.m1660I(i12);
            if (preferenceM1660I.f2580q2) {
                int i13 = preferenceGroup.f2597W2;
                if (i13 == Integer.MAX_VALUE || i11 < i13) {
                    arrayList.add(preferenceM1660I);
                } else {
                    arrayList2.add(preferenceM1660I);
                }
                if (preferenceM1660I instanceof PreferenceGroup) {
                    PreferenceGroup preferenceGroup2 = (PreferenceGroup) preferenceM1660I;
                    if (preferenceGroup2 instanceof PreferenceScreen) {
                        continue;
                    } else {
                        if (preferenceGroup.f2597W2 != Integer.MAX_VALUE && preferenceGroup2.f2597W2 != Integer.MAX_VALUE) {
                            throw new IllegalStateException("Nesting an expandable group inside of another expandable group is not supported!");
                        }
                        for (Preference preference : m15516a(preferenceGroup2)) {
                            int i14 = preferenceGroup.f2597W2;
                            if (i14 == Integer.MAX_VALUE || i11 < i14) {
                                arrayList.add(preference);
                            } else {
                                arrayList2.add(preference);
                            }
                            i11++;
                        }
                    }
                } else {
                    i11++;
                }
            }
        }
        int i15 = preferenceGroup.f2597W2;
        if (i15 == Integer.MAX_VALUE || i11 <= i15) {
            return arrayList;
        }
        Context context = preferenceGroup.f2565a;
        long j11 = preferenceGroup.f2567c;
        C7170f c7170f = new C7170f(context);
        c7170f.f2589y2 = R.layout.expand_button;
        Context context2 = c7170f.f2565a;
        Drawable drawableM20516a = AbstractC11227oc.m20516a(context2, R.drawable.ic_arrow_down_24dp);
        if (c7170f.f2560Q != drawableM20516a) {
            c7170f.f2560Q = drawableM20516a;
            c7170f.f2555M = 0;
            c7170f.mo1624k();
        }
        c7170f.f2555M = R.drawable.ic_arrow_down_24dp;
        c7170f.f2562X = context2.getResources().getConfiguration().densityDpi;
        c7170f.m1639C(context2.getString(R.string.expand_button_title));
        if (999 != c7170f.f2582s) {
            c7170f.f2582s = 999;
            C7195z c7195z = c7170f.f2542B2;
            if (c7195z != null) {
                c7195z.onPreferenceHierarchyChange(c7170f);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        CharSequence string = null;
        for (Preference preference2 : arrayList2) {
            CharSequence charSequence = preference2.f2548H;
            boolean z9 = preference2 instanceof PreferenceGroup;
            if (z9 && !TextUtils.isEmpty(charSequence)) {
                arrayList3.add((PreferenceGroup) preference2);
            }
            if (arrayList3.contains(preference2.f2544D2)) {
                if (z9) {
                    arrayList3.add((PreferenceGroup) preference2);
                }
            } else if (!TextUtils.isEmpty(charSequence)) {
                string = string == null ? charSequence : context2.getString(R.string.summary_collapsed_preference_list, string, charSequence);
            }
        }
        if (c7170f.f2547G2 != null) {
            throw new IllegalStateException("Preference already has a SummaryProvider set.");
        }
        if (!TextUtils.equals(c7170f.f2553L, string)) {
            c7170f.f2553L = string;
            c7170f.mo1624k();
        }
        c7170f.f30473Q2 = j11 + 1000000;
        c7170f.f2570f = new C6455o(this, preferenceGroup);
        arrayList.add(c7170f);
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public final void m15517b(ArrayList arrayList, PreferenceGroup preferenceGroup) {
        synchronized (preferenceGroup) {
            Collections.sort(preferenceGroup.f2593S2);
        }
        int size = preferenceGroup.f2593S2.size();
        for (int i11 = 0; i11 < size; i11++) {
            Preference preferenceM1660I = preferenceGroup.m1660I(i11);
            if (i11 == size - 1) {
                this.mNextPreference = null;
                if (this.mIsCategoryAfter && preferenceM1660I == this.mNextGroupPreference) {
                    this.mNextGroupPreference = null;
                }
            } else {
                this.mNextPreference = preferenceGroup.m1660I(i11 + 1);
                if (preferenceM1660I == this.mNextGroupPreference) {
                    this.mNextGroupPreference = null;
                }
            }
            boolean z9 = preferenceM1660I instanceof PreferenceCategory;
            if (z9 && !preferenceM1660I.f2554L2) {
                preferenceM1660I.f2550I2 = true;
                preferenceM1660I.f2552K2 = 15;
                preferenceM1660I.f2551J2 = true;
                preferenceM1660I.f2554L2 = true;
            }
            arrayList.add(preferenceM1660I);
            if (z9 && TextUtils.isEmpty(preferenceM1660I.f2548H) && this.mCategoryLayoutId == preferenceM1660I.f2589y2) {
                preferenceM1660I.f2589y2 = R.layout.sesl_preference_category_empty;
            }
            C7194y c7194y = new C7194y(preferenceM1660I);
            if (!this.mPreferenceResourceDescriptors.contains(c7194y)) {
                this.mPreferenceResourceDescriptors.add(c7194y);
            }
            if (preferenceM1660I instanceof PreferenceGroup) {
                PreferenceGroup preferenceGroup2 = (PreferenceGroup) preferenceM1660I;
                if (!(preferenceGroup2 instanceof PreferenceScreen)) {
                    this.mNextGroupPreference = this.mNextPreference;
                    m15517b(arrayList, preferenceGroup2);
                }
            }
            preferenceM1660I.f2542B2 = this;
        }
    }

    public Preference getItem(int i11) {
        if (i11 < 0 || i11 >= getItemCount()) {
            return null;
        }
        return this.mVisiblePreferences.get(i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mVisiblePreferences.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i11) {
        if (!hasStableIds() || getItem(i11) == null) {
            return -1L;
        }
        return getItem(i11).mo1647f();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        C7194y c7194y = new C7194y(getItem(i11));
        int iIndexOf = this.mPreferenceResourceDescriptors.indexOf(c7194y);
        if (iIndexOf != -1) {
            return iIndexOf;
        }
        int size = this.mPreferenceResourceDescriptors.size();
        this.mPreferenceResourceDescriptors.add(c7194y);
        return size;
    }

    public int getListWidth() {
        return this.mParentWidth;
    }

    @Override // p303m5.InterfaceC7192w
    public int getPreferenceAdapterPosition(String str) {
        int size = this.mVisiblePreferences.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (TextUtils.equals(str, this.mVisiblePreferences.get(i11).f2563Y)) {
                return i11;
            }
        }
        return -1;
    }

    public boolean isSwitchLayout(Preference preference) {
        int i11 = preference.f2589y2;
        if (i11 == R.layout.sesl_preference_switch && preference.f2590z2 == R.layout.sesl_preference_widget_switch) {
            return true;
        }
        return i11 == R.layout.sesl_preference_switch_screen && preference.f2590z2 == R.layout.sesl_switch_preference_screen_widget_divider;
    }

    @Override // p303m5.InterfaceC7183n
    public void onPreferenceChange(Preference preference) {
        int iIndexOf = this.mVisiblePreferences.indexOf(preference);
        if (iIndexOf != -1) {
            notifyItemChanged(iIndexOf, preference);
        }
    }

    @Override // p303m5.InterfaceC7183n
    public void onPreferenceHierarchyChange(Preference preference) {
        this.mHandler.removeCallbacks(this.mSyncRunnable);
        this.mHandler.post(this.mSyncRunnable);
    }

    @Override // p303m5.InterfaceC7183n
    public void onPreferenceVisibilityChange(Preference preference) {
        onPreferenceHierarchyChange(preference);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int seslGetAccessibilityItemCount() {
        List<Integer> list = this.mAccessibilityPositionTable;
        if (list != null && list.size() > 0) {
            List<Integer> list2 = this.mAccessibilityPositionTable;
            return list2.get(list2.size() - 1).intValue() + 1;
        }
        Iterator<Preference> it = this.mVisiblePreferences.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (it.next().f2589y2 == R.layout.sesl_preference_category_empty) {
                i11++;
            }
        }
        return getItemCount() - i11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int seslGetAccessibilityItemPosition(int i11) {
        List<Integer> list = this.mAccessibilityPositionTable;
        if (list == null || i11 >= list.size()) {
            return -1;
        }
        return this.mAccessibilityPositionTable.get(i11).intValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public boolean seslUseCustomAccessibilityPosition() {
        return true;
    }

    public void updatePreferences() {
        int i11;
        Iterator<Preference> it = this.mPreferences.iterator();
        while (it.hasNext()) {
            it.next().f2542B2 = null;
        }
        ArrayList arrayList = new ArrayList(this.mPreferences.size());
        this.mPreferences = arrayList;
        m15517b(arrayList, this.mPreferenceGroup);
        this.mVisiblePreferences = m15516a(this.mPreferenceGroup);
        ArrayList arrayList2 = new ArrayList();
        Iterator<Preference> it2 = this.mVisiblePreferences.iterator();
        int i12 = -1;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            if (it2.next().f2589y2 != R.layout.sesl_preference_category_empty) {
                i12++;
            }
            arrayList2.add(Integer.valueOf(Math.max(i12, 0)));
        }
        if (arrayList2.size() > 0 && ((Integer) AbstractC2834b.m8491h(1, arrayList2)).intValue() >= this.mVisiblePreferences.size()) {
            Log.w(TAG, "accessibilityPosition over visible size | last " + arrayList2.get(arrayList2.size() - 1) + " vsize " + this.mVisiblePreferences.size());
            for (i11 = 0; i11 < arrayList2.size(); i11++) {
                arrayList2.set(i11, Integer.valueOf(i11));
            }
        }
        this.mAccessibilityPositionTable = arrayList2;
        C7165c0 c7165c0 = this.mPreferenceGroup.f2566b;
        notifyDataSetChanged();
        Iterator<Preference> it3 = this.mPreferences.iterator();
        while (it3.hasNext()) {
            it3.next().getClass();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder, int i11) {
        int dimensionPixelSize;
        int paddingEnd;
        Preference item = getItem(i11);
        ColorStateList colorStateList = preferenceViewHolder.f2605w;
        View view = preferenceViewHolder.f2861a;
        if (preferenceViewHolder.f2600A != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null && layoutParams.height != preferenceViewHolder.f2600A.intValue()) {
                layoutParams.height = preferenceViewHolder.f2600A.intValue();
                view.setLayoutParams(layoutParams);
            }
            preferenceViewHolder.f2600A = null;
        }
        Drawable background = view.getBackground();
        Drawable drawable = preferenceViewHolder.f2604v;
        if (background != drawable) {
            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
            view.setBackground(drawable);
        }
        TextView textView = (TextView) preferenceViewHolder.m1662q(android.R.id.title);
        if (textView != null && colorStateList != null && !textView.getTextColors().equals(colorStateList)) {
            textView.setTextColor(colorStateList);
        }
        if (!isSwitchLayout(item)) {
            if ((item instanceof SeekBarPreference) && preferenceViewHolder.f2880t) {
                preferenceViewHolder.f2880t = false;
            }
            item.mo1620o(preferenceViewHolder);
            return;
        }
        int width = this.mParent.getWidth();
        this.mParentWidth = width;
        if (item instanceof SwitchPreference) {
            SwitchPreference switchPreference = (SwitchPreference) item;
            switchPreference.f2624Z2 = width;
            switchPreference.mo1620o(preferenceViewHolder);
            View viewFindViewById = view.findViewById(R.id.widget_frame);
            View viewFindViewById2 = view.findViewById(android.R.id.widget_frame);
            View viewFindViewById3 = view.findViewById(R.id.switch_widget);
            View viewFindViewById4 = view.findViewById(android.R.id.switch_widget);
            Context context = switchPreference.f2565a;
            Configuration configuration = context.getResources().getConfiguration();
            int i12 = configuration.screenWidthDp;
            int i13 = ((i12 > 320 || configuration.fontScale < 1.1f) && (i12 >= 411 || configuration.fontScale < 1.3f)) ? 2 : 1;
            if (i13 != 1) {
                viewFindViewById2.setVisibility(0);
                viewFindViewById.setVisibility(8);
                if (switchPreference.f2623Y2 != i13) {
                    switchPreference.f2623Y2 = i13;
                    ((TextView) view.findViewById(android.R.id.title)).requestLayout();
                }
                switchPreference.m1664I(viewFindViewById4);
                return;
            }
            switchPreference.f2623Y2 = i13;
            TextView textView2 = (TextView) view.findViewById(android.R.id.title);
            float fMeasureText = textView2.getPaint().measureText(textView2.getText().toString());
            TextView textView3 = (TextView) view.findViewById(android.R.id.summary);
            float fMeasureText2 = textView3.getPaint().measureText(textView3.getText().toString());
            if (textView3.getVisibility() == 8) {
                fMeasureText2 = 0.0f;
            }
            float paddingEnd2 = ((switchPreference.f2624Z2 - view.getPaddingEnd()) - view.getPaddingStart()) - context.getResources().getDimensionPixelSize(R.dimen.sesl_preference_item_switch_size);
            if (fMeasureText >= paddingEnd2 || fMeasureText2 >= paddingEnd2) {
                viewFindViewById.setVisibility(0);
                viewFindViewById2.setVisibility(8);
                textView2.requestLayout();
                SwitchCompat switchCompat = (SwitchCompat) viewFindViewById3;
                if (!switchCompat.m701c(switchPreference.f2632Q2) && switchPreference.f2632Q2 != switchCompat.isChecked() && view.hasWindowFocus() && AbstractC12522mb.m22032c(null, view) && !view.isTemporarilyDetached()) {
                    switchCompat.performHapticFeedback(AbstractC12433hb.m21947a(27));
                }
                switchPreference.m1664I(viewFindViewById3);
                SwitchCompat switchCompat2 = (SwitchCompat) viewFindViewById4;
                switchCompat2.setOnCheckedChangeListener(null);
                switchCompat2.setCheckedWithoutAnimation(switchPreference.f2632Q2);
                return;
            }
            viewFindViewById2.setVisibility(0);
            viewFindViewById.setVisibility(8);
            textView2.requestLayout();
            SwitchCompat switchCompat3 = (SwitchCompat) viewFindViewById4;
            if (!switchCompat3.m701c(switchPreference.f2632Q2) && switchPreference.f2632Q2 != switchCompat3.isChecked() && view.hasWindowFocus() && AbstractC12522mb.m22032c(null, view) && !view.isTemporarilyDetached()) {
                switchCompat3.performHapticFeedback(AbstractC12433hb.m21947a(27));
            }
            switchPreference.m1664I(viewFindViewById4);
            SwitchCompat switchCompat4 = (SwitchCompat) viewFindViewById3;
            switchCompat4.setOnCheckedChangeListener(null);
            switchCompat4.setCheckedWithoutAnimation(switchPreference.f2632Q2);
            return;
        }
        if (!(item instanceof SwitchPreferenceCompat)) {
            item.mo1620o(preferenceViewHolder);
            return;
        }
        SwitchPreferenceCompat switchPreferenceCompat = (SwitchPreferenceCompat) item;
        Context context2 = switchPreferenceCompat.f2565a;
        switchPreferenceCompat.f2630Z2 = width;
        switchPreferenceCompat.mo1620o(preferenceViewHolder);
        View viewFindViewById5 = view.findViewById(R.id.widget_frame);
        View viewFindViewById6 = view.findViewById(android.R.id.widget_frame);
        View viewFindViewById7 = view.findViewById(R.id.switch_widget);
        View viewFindViewById8 = view.findViewById(android.R.id.switch_widget);
        Configuration configuration2 = context2.getResources().getConfiguration();
        int i14 = configuration2.screenWidthDp;
        int i15 = ((i14 > 320 || configuration2.fontScale < 1.1f) && (i14 >= 411 || configuration2.fontScale < 1.3f)) ? 2 : 1;
        if (i15 != 1) {
            viewFindViewById6.setVisibility(0);
            viewFindViewById5.setVisibility(8);
            if (switchPreferenceCompat.f2629Y2 != i15) {
                switchPreferenceCompat.f2629Y2 = i15;
                ((TextView) view.findViewById(android.R.id.title)).requestLayout();
            }
            switchPreferenceCompat.m1665I(viewFindViewById8);
            return;
        }
        switchPreferenceCompat.f2629Y2 = i15;
        TextView textView4 = (TextView) view.findViewById(android.R.id.title);
        float fMeasureText3 = textView4.getPaint().measureText(textView4.getText().toString());
        TextView textView5 = (TextView) view.findViewById(android.R.id.summary);
        float fMeasureText4 = textView5.getPaint().measureText(textView5.getText().toString());
        if (textView5.getVisibility() == 8) {
            fMeasureText4 = 0.0f;
        }
        if (switchPreferenceCompat instanceof SeslSwitchPreferenceScreen) {
            dimensionPixelSize = context2.getResources().getDimensionPixelSize(R.dimen.sesl_preference_screen_item_switch_size);
            paddingEnd = viewFindViewById6.getPaddingEnd();
        } else {
            dimensionPixelSize = context2.getResources().getDimensionPixelSize(R.dimen.sesl_preference_item_switch_size);
            paddingEnd = viewFindViewById6.getPaddingEnd();
        }
        float paddingEnd3 = ((switchPreferenceCompat.f2630Z2 - view.getPaddingEnd()) - view.getPaddingStart()) - (paddingEnd + dimensionPixelSize);
        if (fMeasureText3 >= paddingEnd3 || fMeasureText4 >= paddingEnd3) {
            viewFindViewById5.setVisibility(0);
            viewFindViewById6.setVisibility(8);
            textView4.requestLayout();
            SwitchCompat switchCompat5 = (SwitchCompat) viewFindViewById7;
            if (!switchCompat5.m701c(switchPreferenceCompat.f2632Q2) && switchPreferenceCompat.f2632Q2 != switchCompat5.isChecked() && view.hasWindowFocus() && AbstractC12522mb.m22032c(null, view) && !view.isTemporarilyDetached()) {
                switchCompat5.performHapticFeedback(AbstractC12433hb.m21947a(27));
            }
            switchPreferenceCompat.m1665I(viewFindViewById7);
            SwitchCompat switchCompat6 = (SwitchCompat) viewFindViewById8;
            switchCompat6.setOnCheckedChangeListener(null);
            switchCompat6.setCheckedWithoutAnimation(switchPreferenceCompat.f2632Q2);
            return;
        }
        viewFindViewById6.setVisibility(0);
        viewFindViewById5.setVisibility(8);
        textView4.requestLayout();
        SwitchCompat switchCompat7 = (SwitchCompat) viewFindViewById8;
        if (!switchCompat7.m701c(switchPreferenceCompat.f2632Q2) && switchPreferenceCompat.f2632Q2 != switchCompat7.isChecked() && view.hasWindowFocus() && AbstractC12522mb.m22032c(null, view) && !view.isTemporarilyDetached()) {
            switchCompat7.performHapticFeedback(AbstractC12433hb.m21947a(27));
        }
        switchPreferenceCompat.m1665I(viewFindViewById8);
        SwitchCompat switchCompat8 = (SwitchCompat) viewFindViewById7;
        switchCompat8.setOnCheckedChangeListener(null);
        switchCompat8.setCheckedWithoutAnimation(switchPreferenceCompat.f2632Q2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public PreferenceViewHolder onCreateViewHolder(ViewGroup viewGroup, int i11) {
        C7194y c7194y = this.mPreferenceResourceDescriptors.get(i11);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        this.mParent = viewGroup;
        View viewInflate = layoutInflaterFrom.inflate(c7194y.f30546a, viewGroup, false);
        ViewGroup viewGroup2 = (ViewGroup) viewInflate.findViewById(android.R.id.widget_frame);
        if (viewGroup2 != null) {
            int i12 = c7194y.f30547b;
            if (i12 != 0) {
                layoutInflaterFrom.inflate(i12, viewGroup2);
            } else {
                viewGroup2.setVisibility(8);
            }
        }
        View viewFindViewById = viewInflate.findViewById(R.id.badge_frame);
        if (viewFindViewById != null) {
            if (c7194y.f30548c) {
                viewFindViewById.setVisibility(0);
            } else {
                viewFindViewById.setVisibility(8);
            }
        }
        return new PreferenceViewHolder(viewInflate);
    }

    public int getPreferenceAdapterPosition(Preference preference) {
        int size = this.mVisiblePreferences.size();
        for (int i11 = 0; i11 < size; i11++) {
            Preference preference2 = this.mVisiblePreferences.get(i11);
            if (preference2 != null && preference2.equals(preference)) {
                return i11;
            }
        }
        return -1;
    }
}
