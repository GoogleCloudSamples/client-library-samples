// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.google.cloud.apihub.v1;

// [START apihub_v1_apihubplugin_plugininstances_list]
import com.google.cloud.apihub.v1.ApiHubPluginClient;
import com.google.cloud.apihub.v1.PluginInstance;
import java.io.IOException;

public class ListPluginInstances {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String pluginId = "example-plugin-id";
    listPluginInstances(projectId, locationId, pluginId);
  }

  public static void listPluginInstances(String projectId, String locationId, String pluginId)
      throws IOException {
    String parent =
        String.format("projects/%s/locations/%s/plugins/%s", projectId, locationId, pluginId);

    // Initialize client using try-with-resources for automatic cleanup.
    try (ApiHubPluginClient client = ApiHubPluginClient.create()) {
      int count = 0;
      for (PluginInstance pluginInstance : client.listPluginInstances(parent).iterateAll()) {
        count++;
        System.out.println("Plugin instance name: " + pluginInstance.getName());
        System.out.println("Display name: " + pluginInstance.getDisplayName());
        System.out.println("State: " + pluginInstance.getState());
      }
      System.out.println("Total plugin instances listed: " + count);
    }
  }
}
// [END apihub_v1_apihubplugin_plugininstances_list]