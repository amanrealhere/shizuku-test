package com.samsung.android.sesl.AIPresenceView;

import com.samsung.android.sesl.widget.AIPresenceView;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7333p;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/sesl/AIPresenceView/AIPresenceViewPreset;", "", "()V", "Companion", "graphic-solution_release"}, m14257k = 1, m14258mv = {1, 9, 0}, m14260xi = 48)
public final class AIPresenceViewPreset {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Map<PresetType, AIPresenceView.Preset> presets;

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u0005R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/sesl/AIPresenceView/AIPresenceViewPreset$Companion;", "", "()V", "presets", "", "Lcom/samsung/android/sesl/AIPresenceView/PresetType;", "Lcom/samsung/android/sesl/widget/AIPresenceView$Preset;", "getPreset", "type", "graphic-solution_release"}, m14257k = 1, m14258mv = {1, 9, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AIPresenceView.Preset getPreset(PresetType type) {
            AbstractC6405j.m14278f(type, "type");
            return (AIPresenceView.Preset) AIPresenceViewPreset.presets.get(type);
        }

        private Companion() {
        }
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        presets = linkedHashMap;
        PresetType presetType = PresetType.NOTIFICATION;
        List listM15780j = AbstractC7333p.m15780j(new AIPresenceView.LightData(5.0f, 76.0f, 99.0f, 47.0f, -47551, 1.2f, 0.897f, 0.0f), new AIPresenceView.LightData(60.0f, 104.0f, 58.0f, 77.0f, -38613, 1.266f, 0.768f, 0.0f), new AIPresenceView.LightData(99.599976f, 85.0f, 104.0f, 57.0f, -13312, 0.92f, 0.935f, 0.0f), new AIPresenceView.LightData(140.0f, 94.0f, 86.0f, 70.0f, -7807422, 1.222f, 0.865f, 0.0f), new AIPresenceView.LightData(159.0f, 72.0f, 54.0f, 149.0f, -15811488, 1.328f, 0.866f, 0.3600006f), new AIPresenceView.LightData(172.79999f, -18.0f, 54.0f, 50.0f, -16733765, 1.612f, 0.727f, 0.0f), new AIPresenceView.LightData(156.0f, -48.0f, 88.0f, 79.0f, -13531393, 1.512f, 0.553f, 0.0f), new AIPresenceView.LightData(-56.400024f, 106.0f, 196.0f, 88.0f, -431146, 1.082f, 0.92f, 0.0f), new AIPresenceView.LightData(-133.20001f, 102.0f, 176.0f, 85.0f, -13531393, 1.06f, 1.0f, 0.0f), new AIPresenceView.LightData(-170.4f, 75.599976f, 179.0f, 73.0f, -13531393, 1.4f, 0.538f, 17.64f), new AIPresenceView.LightData(-174.0f, 7.0f, 68.0f, 232.0f, -13531393, 1.65f, 1.0f, 0.0f), new AIPresenceView.LightData(-234.0f, -103.20001f, 220.0f, 190.0f, -13531393, 1.22f, 0.711f, 0.0f), new AIPresenceView.LightData(55.0f, -115.0f, 602.0f, 98.0f, -13531393, 0.684f, 0.845f, 0.0f), new AIPresenceView.LightData(241.20001f, -154.79999f, 235.0f, 247.0f, -13531393, 1.198f, 0.099f, 0.0f));
        AIPresenceView.AnimationMode animationMode = AIPresenceView.AnimationMode.VISIBILITY_SWEEP;
        linkedHashMap.put(presetType, new AIPresenceView.Preset(listM15780j, new AIPresenceView.ViewData(320.32f, 136.0f, 36.2f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.05f, 70.0f, 10.0f, 100.0f, 50.302f, 0.704f, 4, 0.059f, 14.599998f, animationMode, 4000L, -1.0f, -0.14f)));
        linkedHashMap.put(PresetType.NUDGE, new AIPresenceView.Preset(AbstractC7333p.m15780j(new AIPresenceView.LightData(-79.20001f, -10.799988f, 70.0f, 111.0f, -11674640, 1.762f, 0.799f, -3.2400055f), new AIPresenceView.LightData(-61.200012f, 58.799988f, 85.0f, 85.0f, -11674640, 1.074f, 0.8f, -80.64f), new AIPresenceView.LightData(145.20001f, 98.400024f, 110.0f, 110.0f, -39319, 1.1f, 1.0f, -115.56f), new AIPresenceView.LightData(97.20001f, 25.200012f, 100.0f, 100.0f, -39318, 0.754f, 0.6f, 0.0f), new AIPresenceView.LightData(0.0f, 49.200012f, 80.0f, 80.0f, -8097799, 1.058f, 0.8f, -2.5200043f), new AIPresenceView.LightData(0.0f, -62.400024f, 130.0f, 112.0f, -11565825, 0.846f, 0.7f, 0.0f)), new AIPresenceView.ViewData(133.867f, 36.0f, 26.0f, 0.0f, 0.698f, 0.1f, 0.845f, 0.546f, 0.05f, 70.0f, 10.0f, 100.0f, 200.0f, 0.95f, 5, 0.03f, 15.0f, AIPresenceView.AnimationMode.BORDER_TRAVEL, 4019L, -1.0f, 0.0f)));
        linkedHashMap.put(PresetType.NOWBAR, new AIPresenceView.Preset(AbstractC7333p.m15780j(new AIPresenceView.LightData(5.0f, 76.0f, 99.0f, 47.0f, -47551, 1.2f, 0.897f, 0.0f), new AIPresenceView.LightData(60.0f, 104.0f, 58.0f, 77.0f, -38613, 1.266f, 0.768f, 0.0f), new AIPresenceView.LightData(99.599976f, 85.0f, 104.0f, 57.0f, -13312, 0.92f, 0.935f, 0.0f), new AIPresenceView.LightData(140.0f, 94.0f, 86.0f, 70.0f, -7807422, 1.222f, 0.865f, 0.0f), new AIPresenceView.LightData(159.0f, 72.0f, 54.0f, 149.0f, -15811488, 1.328f, 0.866f, 0.3600006f), new AIPresenceView.LightData(172.79999f, -18.0f, 54.0f, 50.0f, -16733765, 1.612f, 0.727f, 0.0f), new AIPresenceView.LightData(156.0f, -48.0f, 88.0f, 79.0f, -13531393, 1.512f, 0.553f, 0.0f), new AIPresenceView.LightData(-56.400024f, 106.0f, 196.0f, 88.0f, -431146, 1.082f, 0.92f, 0.0f), new AIPresenceView.LightData(-133.20001f, 102.0f, 176.0f, 85.0f, -13531393, 1.06f, 1.0f, 0.0f), new AIPresenceView.LightData(-170.4f, 75.599976f, 179.0f, 73.0f, -13531393, 1.4f, 0.538f, 17.64f), new AIPresenceView.LightData(-174.0f, 7.0f, 68.0f, 232.0f, -13531393, 1.65f, 1.0f, 0.0f), new AIPresenceView.LightData(-234.0f, -103.20001f, 220.0f, 190.0f, -13531393, 1.22f, 0.711f, 0.0f), new AIPresenceView.LightData(55.0f, -115.0f, 602.0f, 98.0f, -13531393, 0.684f, 0.845f, 0.0f), new AIPresenceView.LightData(241.20001f, -154.79999f, 235.0f, 247.0f, -13531393, 1.198f, 0.099f, 0.0f)), new AIPresenceView.ViewData(320.32f, 136.0f, 36.2f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.05f, 70.0f, 10.0f, 100.0f, 50.302f, 0.704f, 4, 0.059f, 14.599998f, animationMode, 4000L, -1.0f, -0.14f)));
        PresetType presetType2 = PresetType.BUTTON_LIGHT_SUBTLE;
        List listM15780j2 = AbstractC7333p.m15780j(new AIPresenceView.LightData(-72.0f, -31.200012f, 206.0f, 151.0f, -4326747, 1.352f, 0.92f, 0.0f), new AIPresenceView.LightData(-62.400024f, 22.799988f, 119.0f, 37.0f, -7805213, 1.0f, 0.96f, 0.0f), new AIPresenceView.LightData(63.0f, 43.0f, 213.0f, 105.0f, -4017409, 1.0f, 0.919f, 0.0f), new AIPresenceView.LightData(39.599976f, -13.0f, 177.0f, 42.0f, -11565825, 1.0f, 0.95f, 0.0f));
        AIPresenceView.AnimationMode animationMode2 = AIPresenceView.AnimationMode.NONE;
        linkedHashMap.put(presetType2, new AIPresenceView.Preset(listM15780j2, new AIPresenceView.ViewData(165.0f, 44.0f, 22.0f, 0.0f, 0.75f, 0.01f, 0.95f, 0.7f, 0.05f, 70.0f, 10.0f, 100.0f, 200.0f, 0.95f, 5, 0.03f, 15.0f, animationMode2, 4019L, -1.0f, 0.003000021f)));
        linkedHashMap.put(PresetType.BUTTON_LIGHT_BOLD, new AIPresenceView.Preset(AbstractC7333p.m15780j(new AIPresenceView.LightData(-72.0f, -31.200012f, 206.0f, 151.0f, -4326747, 1.352f, 0.92f, 0.0f), new AIPresenceView.LightData(-62.400024f, 22.799988f, 119.0f, 37.0f, -7805213, 1.0f, 0.96f, 0.0f), new AIPresenceView.LightData(63.0f, 43.0f, 213.0f, 105.0f, -4017409, 1.0f, 0.919f, 0.0f), new AIPresenceView.LightData(39.599976f, -13.0f, 177.0f, 42.0f, -11565825, 1.0f, 0.95f, 0.0f)), new AIPresenceView.ViewData(165.0f, 44.0f, 22.0f, 0.0f, 0.75f, 0.01f, 0.93f, 0.53999996f, 0.05f, 70.0f, 10.0f, 100.0f, 200.0f, 0.95f, 5, 0.03f, 15.0f, animationMode2, 4019L, -1.0f, 0.003000021f)));
        linkedHashMap.put(PresetType.BUTTON_DARK_SUBTLE, new AIPresenceView.Preset(AbstractC7333p.m15780j(new AIPresenceView.LightData(-72.0f, -31.200012f, 206.0f, 151.0f, -4326747, 1.352f, 0.92f, 0.0f), new AIPresenceView.LightData(-62.400024f, 22.799988f, 119.0f, 37.0f, -7805213, 1.0f, 0.96f, 0.0f), new AIPresenceView.LightData(63.0f, 43.0f, 213.0f, 105.0f, -4017409, 1.0f, 0.919f, 0.0f), new AIPresenceView.LightData(39.599976f, -13.0f, 177.0f, 42.0f, -11565825, 1.0f, 0.95f, 0.0f)), new AIPresenceView.ViewData(165.0f, 44.0f, 22.0f, 0.0f, 0.75f, 0.01f, 0.96f, 0.78f, 0.05f, 70.0f, 10.0f, 100.0f, 200.0f, 0.95f, 5, 0.03f, 15.0f, animationMode2, 4019L, -1.0f, 0.003000021f)));
        linkedHashMap.put(PresetType.BUTTON_DARK_BOLD, new AIPresenceView.Preset(AbstractC7333p.m15780j(new AIPresenceView.LightData(-72.0f, -31.200012f, 206.0f, 151.0f, -4326747, 1.352f, 0.92f, 0.0f), new AIPresenceView.LightData(-62.400024f, 22.799988f, 119.0f, 37.0f, -7805213, 1.0f, 0.96f, 0.0f), new AIPresenceView.LightData(63.0f, 43.0f, 213.0f, 105.0f, -4017409, 1.0f, 0.919f, 0.0f), new AIPresenceView.LightData(39.599976f, -13.0f, 177.0f, 42.0f, -11565825, 1.0f, 0.95f, 0.0f)), new AIPresenceView.ViewData(165.0f, 44.0f, 22.0f, 0.0f, 0.75f, 0.01f, 0.92f, 0.514f, 0.05f, 70.0f, 10.0f, 100.0f, 200.0f, 0.95f, 5, 0.03f, 15.0f, animationMode2, 4019L, -1.0f, 0.003000021f)));
    }
}
