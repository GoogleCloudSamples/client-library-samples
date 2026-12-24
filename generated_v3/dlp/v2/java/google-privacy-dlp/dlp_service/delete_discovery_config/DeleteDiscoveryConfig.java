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

package com.google.cloud.dlp.v2;

// [START dlp_v2_dlpservice_discoveryconfig_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.dlp.v2.DlpServiceClient;
import java.io.IOException;

public class DeleteDiscoveryConfig {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String discoveryConfigId = "example-discovery_config_id";
    deleteDiscoveryConfig(projectId, locationId, discoveryConfigId);
  }

  public static void deleteDiscoveryConfig(
      String projectId, String locationId, String discoveryConfigId) throws Exception {
    try (DlpServiceClient client = DlpServiceClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/discoveryConfigs/%s",
              projectId, locationId, discoveryConfigId);

      client.deleteDiscoveryConfig(name);
      System.out.println("Discovery config deleted: " + name);
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: DeleteDiscoveryConfig request failed for discovery config %s in project %s and location %s: %s",
              discoveryConfigId, projectId, locationId, e.getMessage()));
    }
  }
}
// [END dlp_v2_dlpservice_discoveryconfig_delete]