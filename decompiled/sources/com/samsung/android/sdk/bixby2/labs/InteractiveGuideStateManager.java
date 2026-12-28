package com.samsung.android.sdk.bixby2.labs;

import androidx.fragment.app.C0436e0;
import com.samsung.android.sdk.bixby2.InteractiveGuideStateListener;
import com.samsung.android.sdk.bixby2.LogUtil;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0016B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000bJ\u0006\u0010\u0010\u001a\u00020\u000eJ\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000bJ\u0016\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m14256d2 = {"Lcom/samsung/android/sdk/bixby2/labs/InteractiveGuideStateManager;", "", "()V", "TAG", "", "currentState", "Lcom/samsung/android/sdk/bixby2/labs/InteractiveGuideStateManager$State;", "lastTimeStamp", "", "listenerList", "", "Lcom/samsung/android/sdk/bixby2/InteractiveGuideStateListener;", "timeToLive", "addStateListener", "", "listener", "clearListener", "isInteractiveGuideRunning", "", "removeStateListener", "updateCurrentState", "newState", "State", "bixbyappsdk_release"}, m14257k = 1, m14258mv = {1, 9, 0}, m14260xi = 48)
public final class InteractiveGuideStateManager {
    private static final String TAG = "InteractiveGuideStateManager";
    private static volatile long lastTimeStamp;
    private static volatile long timeToLive;
    public static final InteractiveGuideStateManager INSTANCE = new InteractiveGuideStateManager();
    private static final List<InteractiveGuideStateListener> listenerList = new CopyOnWriteArrayList();
    private static volatile State currentState = State.FINISHED;

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/sdk/bixby2/labs/InteractiveGuideStateManager$State;", "", "(Ljava/lang/String;I)V", "STARTED", "FINISHED", "bixbyappsdk_release"}, m14257k = 1, m14258mv = {1, 9, 0}, m14260xi = 48)
    public enum State {
        STARTED,
        FINISHED;

        private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(m14257k = 3, m14258mv = {1, 9, 0}, m14260xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[State.values().length];
            try {
                iArr[State.STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[State.FINISHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private InteractiveGuideStateManager() {
    }

    public final void addStateListener(InteractiveGuideStateListener listener) {
        AbstractC6405j.m14278f(listener, "listener");
        listenerList.add(listener);
    }

    public final void clearListener() {
        listenerList.clear();
    }

    public final boolean isInteractiveGuideRunning() {
        int i11 = WhenMappings.$EnumSwitchMapping$0[currentState.ordinal()];
        boolean z9 = false;
        if (i11 != 1) {
            if (i11 != 2) {
                throw new C0436e0(7);
            }
        } else if (System.currentTimeMillis() - lastTimeStamp <= timeToLive) {
            z9 = true;
        }
        if (!z9) {
            currentState = State.FINISHED;
        }
        LogUtil.m8530i(TAG, "isInteractiveGuideRunning : " + z9 + " state : " + currentState);
        return z9;
    }

    public final void removeStateListener(InteractiveGuideStateListener listener) {
        AbstractC6405j.m14278f(listener, "listener");
        listenerList.remove(listener);
    }

    public final void updateCurrentState(State newState, long timeToLive2) {
        AbstractC6405j.m14278f(newState, "newState");
        LogUtil.m8530i(TAG, "updateCurrentState : " + currentState + " -> " + newState + ", timeToLive[" + timeToLive2 + ']');
        State state = currentState;
        currentState = newState;
        int i11 = WhenMappings.$EnumSwitchMapping$0[newState.ordinal()];
        if (i11 == 1) {
            lastTimeStamp = System.currentTimeMillis();
            timeToLive = timeToLive2;
            if (state != newState) {
                Iterator<T> it = listenerList.iterator();
                while (it.hasNext()) {
                    ((InteractiveGuideStateListener) it.next()).onStarted();
                }
                return;
            }
            return;
        }
        if (i11 != 2) {
            return;
        }
        timeToLive = 0L;
        lastTimeStamp = 0L;
        if (state != newState) {
            Iterator<T> it2 = listenerList.iterator();
            while (it2.hasNext()) {
                ((InteractiveGuideStateListener) it2.next()).onFinished();
            }
        }
    }
}
