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

// [START apihub_v1_apihubplugin_disable_plugin]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.apihub.v1.ApiHubPluginClient;
import com.google.cloud.apihub.v1.Plugin;
import com.google.cloud.apihub.v1.PluginName;
import java.io.IOException;

public class DisablePlugin {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String pluginId = "example-plugin-id";
    disablePlugin(projectId, locationId, pluginId);
  }

  /** Disables an API Hub plugin and prints the updated plugin details. */
  public static void disablePlugin(String projectId, String locationId, String pluginId)
      throws IOException {
    try (ApiHubPluginClient client = ApiHubPluginClient.create()) {
      String name = PluginName.of(projectId, locationId, pluginId).toString();
      Plugin response = client.disablePlugin(name);
      System.out.println("Creation Date: " + response.getCreateTime());
      System.out.println("Display Name: " + response.getDisplayName());
      System.out.println("Ownership Type: " + response.getOwnershipType());
      System.out.println("Resource ID: " + response.getName());
      System.out.println("State: " + response.getState());
    } catch (ApiException e) {
      System.err.println(
          "error: failed to disable plugin "
              + pluginId
              + " in project "
              + projectId
              + " location "
              + locationId
              + ": "
              + e.getMessage());
      throw e;
    }
  }
}
// [END apihub_v1_apihubplugin_disable_plugin]