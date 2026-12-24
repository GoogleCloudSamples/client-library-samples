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

// [START discoveryengine_v1beta_aclconfigservice_aclconfig_get]
import com.google.cloud.discoveryengine.v1beta.AclConfig;
import com.google.cloud.discoveryengine.v1beta.AclConfigName;
import com.google.cloud.discoveryengine.v1beta.AclConfigServiceClient;
import java.io.IOException;

public class GetAclConfig {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "global";
    getAclConfig(projectId, locationId);
  }

  public static void getAclConfig(String projectId, String locationId) throws IOException {
    // Initialize the client. This client only needs to be created once and can be reused
    // for multiple requests.
    try (AclConfigServiceClient client = AclConfigServiceClient.create()) {
      String name = AclConfigName.of(projectId, locationId).toString();

      AclConfig response = client.getAclConfig(name);

      System.out.println("Retrieved ACL configuration: " + response.getName());
      System.out.println("IDP configuration: " + response.getIdpConfig());
    }
  }
}
// [END discoveryengine_v1beta_aclconfigservice_aclconfig_get]