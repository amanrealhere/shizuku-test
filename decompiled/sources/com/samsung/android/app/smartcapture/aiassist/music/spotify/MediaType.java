package com.samsung.android.app.smartcapture.aiassist.music.spotify;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/music/spotify/MediaType;", "", "TRACK", "ARTIST", "ALBUM", "PLAYLIST", "PODCAST", "EPISODE", "STATION", "AUDIOBOOK", "CHAPTER", "UNKNOWN", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class MediaType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MediaType[] $VALUES;
    public static final MediaType ALBUM;
    public static final MediaType ARTIST;
    public static final MediaType AUDIOBOOK;
    public static final MediaType CHAPTER;
    public static final MediaType EPISODE;
    public static final MediaType PLAYLIST;
    public static final MediaType PODCAST;
    public static final MediaType STATION;
    public static final MediaType TRACK;
    public static final MediaType UNKNOWN;

    static {
        MediaType mediaType = new MediaType("TRACK", 0);
        TRACK = mediaType;
        MediaType mediaType2 = new MediaType("ARTIST", 1);
        ARTIST = mediaType2;
        MediaType mediaType3 = new MediaType("ALBUM", 2);
        ALBUM = mediaType3;
        MediaType mediaType4 = new MediaType("PLAYLIST", 3);
        PLAYLIST = mediaType4;
        MediaType mediaType5 = new MediaType("PODCAST", 4);
        PODCAST = mediaType5;
        MediaType mediaType6 = new MediaType("EPISODE", 5);
        EPISODE = mediaType6;
        MediaType mediaType7 = new MediaType("STATION", 6);
        STATION = mediaType7;
        MediaType mediaType8 = new MediaType("AUDIOBOOK", 7);
        AUDIOBOOK = mediaType8;
        MediaType mediaType9 = new MediaType("CHAPTER", 8);
        CHAPTER = mediaType9;
        MediaType mediaType10 = new MediaType("UNKNOWN", 9);
        UNKNOWN = mediaType10;
        MediaType[] mediaTypeArr = {mediaType, mediaType2, mediaType3, mediaType4, mediaType5, mediaType6, mediaType7, mediaType8, mediaType9, mediaType10};
        $VALUES = mediaTypeArr;
        $ENTRIES = AbstractC11664aa.m20951a(mediaTypeArr);
    }

    public static MediaType valueOf(String str) {
        return (MediaType) Enum.valueOf(MediaType.class, str);
    }

    public static MediaType[] values() {
        return (MediaType[]) $VALUES.clone();
    }
}
