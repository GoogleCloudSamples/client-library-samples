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

package com.google.cloud.discoveryengine.v1beta;

// [START discoveryengine_v1beta_licenseconfigservice_licenseconfigs_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.discoveryengine.v1beta.LicenseConfig;
import com.google.cloud.discoveryengine.v1beta.LicenseConfigServiceClient;
import com.google.cloud.discoveryengine.v1beta.ListLicenseConfigsRequest;
import java.io.IOException;

public class ListLicenseConfigs {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listLicenseConfigs(projectId, locationId);
  }

  public static void listLicenseConfigs(String projectId, String locationId) throws Exception {
    try (LicenseConfigServiceClient client = LicenseConfigServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      ListLicenseConfigsRequest request =
          ListLicenseConfigsRequest.newBuilder()
              .setParent(parent)
              .build();

      for (LicenseConfig licenseConfig : client.listLicenseConfigs(request).iterateAll()) {
        System.out.println("License config: " + licenseConfig.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListLicenseConfigs request failed for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END discoveryengine_v1beta_licenseconfigservice_licenseconfigs_list]