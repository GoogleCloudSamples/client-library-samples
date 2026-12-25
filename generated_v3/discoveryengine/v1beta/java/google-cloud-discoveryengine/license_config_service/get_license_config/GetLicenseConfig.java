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

// [START discoveryengine_v1beta_licenseconfigservice_licenseconfig_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.discoveryengine.v1beta.GetLicenseConfigRequest;
import com.google.cloud.discoveryengine.v1beta.LicenseConfig;
import com.google.cloud.discoveryengine.v1beta.LicenseConfigName;
import com.google.cloud.discoveryengine.v1beta.LicenseConfigServiceClient;
import java.io.IOException;

public class GetLicenseConfig {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String licenseConfigId = "example-license_config_id";
    getLicenseConfig(projectId, locationId, licenseConfigId);
  }

  public static void getLicenseConfig(String projectId, String locationId, String licenseConfigId)
      throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (LicenseConfigServiceClient client = LicenseConfigServiceClient.create()) {
      String name =
          LicenseConfigName.of(projectId, locationId, licenseConfigId).toString();
      GetLicenseConfigRequest request =
          GetLicenseConfigRequest.newBuilder().setName(name).build();

      LicenseConfig response = client.getLicenseConfig(request);
      System.out.println("License config retrieved: " + response.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the license config exists and the ID is correct: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetLicenseConfig request failed for license config "
              + licenseConfigId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END discoveryengine_v1beta_licenseconfigservice_licenseconfig_get]