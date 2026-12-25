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

// [START dlp_v2_dlpservice_discoveryconfig_update]
import com.google.cloud.dlp.v2.DlpServiceClient;
import com.google.privacy.dlp.v2.DiscoveryConfig;
import com.google.privacy.dlp.v2.UpdateDiscoveryConfigRequest;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateDiscoveryConfig {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String discoveryConfigId = "example-discovery_config_id";
    updateDiscoveryConfig(projectId, locationId, discoveryConfigId);
  }

  public static void updateDiscoveryConfig(
      String projectId, String locationId, String discoveryConfigId) throws Exception {
    try (DlpServiceClient client = DlpServiceClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/discoveryConfigs/%s",
              projectId, locationId, discoveryConfigId);
      DiscoveryConfig discoveryConfig =
          DiscoveryConfig.newBuilder().setDisplayName("Updated Discovery Config").build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();

      UpdateDiscoveryConfigRequest request =
          UpdateDiscoveryConfigRequest.newBuilder()
              .setName(name)
              .setDiscoveryConfig(discoveryConfig)
              .setUpdateMask(updateMask)
              .build();

      DiscoveryConfig response = client.updateDiscoveryConfig(request);
      System.out.printf("Updated discovery config: %s%n", response.getName());
      System.out.printf("Display name: %s%n", response.getDisplayName());
    }
  }
}
// [END dlp_v2_dlpservice_discoveryconfig_update]