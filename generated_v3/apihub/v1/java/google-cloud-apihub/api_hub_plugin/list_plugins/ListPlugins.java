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

// [START apihub_v1_apihubplugin_plugins_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.apihub.v1.ApiHubPluginClient;
import com.google.cloud.apihub.v1.Plugin;
import java.io.IOException;

public class ListPlugins {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    listPlugins(projectId, locationId);
  }

  public static void listPlugins(String projectId, String locationId) throws Exception {
    try (ApiHubPluginClient client = ApiHubPluginClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      for (Plugin plugin : client.listPlugins(parent).iterateAll()) {
        System.out.println("Plugin name: " + plugin.getName());
        System.out.println("Display name: " + plugin.getDisplayName());
      }
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: ListPlugins request failed for location %s in project %s: %s",
              locationId, projectId, e.getMessage()));
    }
  }
}
// [END apihub_v1_apihubplugin_plugins_list]