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

// [START apihub_v1_apihubplugin_enable_plugin]
import com.google.cloud.apihub.v1.ApiHubPluginClient;
import com.google.cloud.apihub.v1.EnablePluginRequest;
import com.google.cloud.apihub.v1.Plugin;
import com.google.cloud.apihub.v1.PluginName;
import java.io.IOException;

public class EnablePlugin {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String pluginId = "example-plugin-id";
    enablePlugin(projectId, locationId, pluginId);
  }

  public static void enablePlugin(String projectId, String locationId, String pluginId)
      throws IOException {
    // Initialize the client using Application Default Credentials (ADC).
    try (ApiHubPluginClient client = ApiHubPluginClient.create()) {
      String name = PluginName.of(projectId, locationId, pluginId).toString();

      EnablePluginRequest request = EnablePluginRequest.newBuilder()
          .setName(name)
          .build();

      Plugin response = client.enablePlugin(request);

      System.out.println("Plugin name: " + response.getName());
      System.out.println("Plugin state: " + response.getState());
    }
  }
}
// [END apihub_v1_apihubplugin_enable_plugin]