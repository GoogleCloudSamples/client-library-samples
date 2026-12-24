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

// [START apihub_v1_apihubplugin_plugininstance_update]
import com.google.cloud.apihub.v1.ApiHubPluginClient;
import com.google.cloud.apihub.v1.PluginInstance;
import com.google.cloud.apihub.v1.PluginInstanceName;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdatePluginInstance {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String pluginId = "example-plugin-id";
    String pluginInstanceId = "example-plugin-instance-id";
    updatePluginInstance(projectId, locationId, pluginId, pluginInstanceId);
  }

  /** Updates the display name of an API Hub plugin instance. */
  public static void updatePluginInstance(
      String projectId, String locationId, String pluginId, String pluginInstanceId)
      throws IOException {
    try (ApiHubPluginClient client = ApiHubPluginClient.create()) {
      PluginInstance pluginInstance =
          PluginInstance.newBuilder()
              .setName(
                  PluginInstanceName.of(projectId, locationId, pluginId, pluginInstanceId)
                      .toString())
              .setDisplayName("Updated Plugin Instance")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();

      PluginInstance response = client.updatePluginInstance(pluginInstance, updateMask);
      System.out.println("Updated plugin instance: " + response.getName());
      System.out.println("Display name: " + response.getDisplayName());
    }
  }
}
// [END apihub_v1_apihubplugin_plugininstance_update]