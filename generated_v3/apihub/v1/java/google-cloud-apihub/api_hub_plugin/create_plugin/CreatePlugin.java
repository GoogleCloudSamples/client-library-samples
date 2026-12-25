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

// [START apihub_v1_apihubplugin_plugin_create]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.apihub.v1.ApiHubPluginClient;
import com.google.cloud.apihub.v1.LocationName;
import com.google.cloud.apihub.v1.Plugin;
import com.google.cloud.apihub.v1.PluginActionConfig;
import com.google.cloud.apihub.v1.PluginCategory;
import java.io.IOException;

public class CreatePlugin {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String pluginId = "example-plugin-id";
    createPlugin(projectId, locationId, pluginId);
  }

  public static void createPlugin(String projectId, String locationId, String pluginId)
      throws IOException {
    // Initialize client that will be automatically closed at the end of the block.
    try (ApiHubPluginClient client = ApiHubPluginClient.create()) {
      String parent = LocationName.of(projectId, locationId).toString();

      // The API requires at least one action configuration in the plugin definition.
      PluginActionConfig actionConfig =
          PluginActionConfig.newBuilder()
              .setId("example-action")
              .setDisplayName("Example Action")
              .setDescription("Example action description")
              .setTriggerMode(PluginActionConfig.TriggerMode.API_HUB_ON_DEMAND_TRIGGER)
              .build();

      Plugin plugin =
          Plugin.newBuilder()
              .setDisplayName("Example Plugin")
              .setPluginCategory(PluginCategory.API_GATEWAY)
              .addActionsConfig(actionConfig)
              .build();

      Plugin response = client.createPlugin(parent, plugin, pluginId);
      System.out.println("Created plugin: " + response.getName());
    } catch (ApiException e) {
      System.err.printf(
          "error: failed to create plugin %s in project %s location %s: %s%n",
          pluginId, projectId, locationId, e.getMessage());
      throw e;
    }
  }
}
// [END apihub_v1_apihubplugin_plugin_create]