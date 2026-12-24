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

package com.google.cloud.networksecurity.v1;

// [START networksecurity_v1_securityprofilegroupservice_securityprofilegroup_get]
import com.google.cloud.networksecurity.v1.SecurityProfileGroup;
import com.google.cloud.networksecurity.v1.SecurityProfileGroupServiceClient;
import java.io.IOException;

public class GetSecurityProfileGroup {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "global";
    String securityProfileGroupId = "example-security-profile-group-id";
    getSecurityProfileGroup(projectId, locationId, securityProfileGroupId);
  }

  public static void getSecurityProfileGroup(
      String projectId, String locationId, String securityProfileGroupId) throws IOException {
    String name =
        String.format(
            "projects/%s/locations/%s/securityProfileGroups/%s",
            projectId, locationId, securityProfileGroupId);

    try (SecurityProfileGroupServiceClient client = SecurityProfileGroupServiceClient.create()) {
      SecurityProfileGroup response = client.getSecurityProfileGroup(name);
      System.out.println("Security Profile Group name: " + response.getName());
    }
  }
}
// [END networksecurity_v1_securityprofilegroupservice_securityprofilegroup_get]