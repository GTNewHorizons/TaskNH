package com.eldrinn.tasknh.navigator;

import java.util.Collection;

import com.eldrinn.tasknh.data.Task;
import com.gtnewhorizons.navigator.api.NavigatorApi;

public final class NavigatorIntegration {

    private NavigatorIntegration() {}

    public static void register() {
        NavigatorApi.registerLayerManager(TaskLayerManager.INSTANCE);
    }

    public static void refreshFromCache(Collection<Task> tasks) {
        TaskLayerManager.INSTANCE.refreshFromCache(tasks);
    }
}
