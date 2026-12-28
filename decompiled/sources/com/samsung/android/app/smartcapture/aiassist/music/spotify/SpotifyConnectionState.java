package com.samsung.android.app.smartcapture.aiassist.music.spotify;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/music/spotify/SpotifyConnectionState;", "", "CONNECTED", "DISCONNECTED", "NOT_FOUND", "ERROR", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SpotifyConnectionState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SpotifyConnectionState[] $VALUES;
    public static final SpotifyConnectionState CONNECTED;
    public static final SpotifyConnectionState DISCONNECTED;
    public static final SpotifyConnectionState ERROR;
    public static final SpotifyConnectionState NOT_FOUND;

    static {
        SpotifyConnectionState spotifyConnectionState = new SpotifyConnectionState("CONNECTED", 0);
        CONNECTED = spotifyConnectionState;
        SpotifyConnectionState spotifyConnectionState2 = new SpotifyConnectionState("DISCONNECTED", 1);
        DISCONNECTED = spotifyConnectionState2;
        SpotifyConnectionState spotifyConnectionState3 = new SpotifyConnectionState("NOT_FOUND", 2);
        NOT_FOUND = spotifyConnectionState3;
        SpotifyConnectionState spotifyConnectionState4 = new SpotifyConnectionState("ERROR", 3);
        ERROR = spotifyConnectionState4;
        SpotifyConnectionState[] spotifyConnectionStateArr = {spotifyConnectionState, spotifyConnectionState2, spotifyConnectionState3, spotifyConnectionState4};
        $VALUES = spotifyConnectionStateArr;
        $ENTRIES = AbstractC11664aa.m20951a(spotifyConnectionStateArr);
    }

    public static SpotifyConnectionState valueOf(String str) {
        return (SpotifyConnectionState) Enum.valueOf(SpotifyConnectionState.class, str);
    }

    public static SpotifyConnectionState[] values() {
        return (SpotifyConnectionState[]) $VALUES.clone();
    }
}
