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

// [START discoveryengine_v1beta_aclconfigservice_aclconfig_update]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.discoveryengine.v1beta.AclConfig;
import com.google.cloud.discoveryengine.v1beta.AclConfigServiceClient;
import com.google.cloud.discoveryengine.v1beta.IdpConfig;
import com.google.cloud.discoveryengine.v1beta.UpdateAclConfigRequest;

public class UpdateAclConfig {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    updateAclConfig(projectId, locationId);
  }

  public static void updateAclConfig(String projectId, String locationId) throws Exception {
    try (AclConfigServiceClient client = AclConfigServiceClient.create()) {
      String name = String.format("projects/%s/locations/%s/aclConfig", projectId, locationId);

      // Retrieve the existing ACL configuration before updating because UpdateAclConfig performs a full replacement
      AclConfig existingAclConfig = client.getAclConfig(name);

      AclConfig aclConfig =
          existingAclConfig.toBuilder()
              .setName(name)
              .setIdpConfig(
                  IdpConfig.newBuilder()
                      .setIdpType(IdpConfig.IdpType.GSUITE)
                      .build())
              .build();

      UpdateAclConfigRequest request =
          UpdateAclConfigRequest.newBuilder()
              .setAclConfig(aclConfig)
              .build();

      AclConfig response = client.updateAclConfig(request);
      System.out.println("Updated ACL configuration: " + response.getName());
      System.out.println("IDP type: " + response.getIdpConfig().getIdpType());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: UpdateAclConfig request failed for ACL configuration in project %s, location %s: %s",
              projectId, locationId, e.getMessage()));
    }
  }
}
// [END discoveryengine_v1beta_aclconfigservice_aclconfig_update]