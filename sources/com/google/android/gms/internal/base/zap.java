package com.google.android.gms.internal.base;

import android.os.Build;
import com.google.api.client.googleapis.media.MediaHttpDownloader;

public final class zap {
    public static final int zaa = (Build.VERSION.SDK_INT >= 31 ? MediaHttpDownloader.MAXIMUM_CHUNK_SIZE : 0);
}
