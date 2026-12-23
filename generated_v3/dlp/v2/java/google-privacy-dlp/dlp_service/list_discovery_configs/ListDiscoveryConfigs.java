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

// [START dlp_v2_dlpservice_discoveryconfigs_list]
import com.google.cloud.dlp.v2.DlpServiceClient;
import com.google.privacy.dlp.v2.DiscoveryConfig;
import com.google.privacy.dlp.v2.ListDiscoveryConfigsRequest;
import com.google.privacy.dlp.v2.LocationName;
import java.io.IOException;

public class ListDiscoveryConfigs {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    listDiscoveryConfigs(projectId, locationId);
  }

  public static void listDiscoveryConfigs(String projectId, String locationId) throws Exception {
    try (DlpServiceClient client = DlpServiceClient.create()) {
      String parent = LocationName.of(projectId, locationId).toString();

      ListDiscoveryConfigsRequest request =
          ListDiscoveryConfigsRequest.newBuilder().setParent(parent).build();

      for (DiscoveryConfig discoveryConfig : client.listDiscoveryConfigs(request).iterateAll()) {
        System.out.println("Discovery config: " + discoveryConfig.getName());
        System.out.println("Status: " + discoveryConfig.getStatus());
        System.out.println("Display name: " + discoveryConfig.getDisplayName());
      }
    }
  }
}
// [END dlp_v2_dlpservice_discoveryconfigs_list]