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

// [START apihub_v1_apihubplugin_plugininstance_delete]
import com.google.cloud.apihub.v1.ApiHubPluginClient;
import com.google.cloud.apihub.v1.PluginInstanceName;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeletePluginInstance {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String pluginId = "example-plugin_id";
    String instanceId = "example-instance_id";
    deletePluginInstance(projectId, locationId, pluginId, instanceId);
  }

  public static void deletePluginInstance(
      String projectId, String locationId, String pluginId, String instanceId) throws Exception {
    try (ApiHubPluginClient client = ApiHubPluginClient.create()) {
      String name = PluginInstanceName.of(projectId, locationId, pluginId, instanceId).toString();
      client.deletePluginInstanceAsync(name).get();
      System.out.println("Plugin instance deleted successfully: " + name);
    }
  }
}
// [END apihub_v1_apihubplugin_plugininstance_delete]