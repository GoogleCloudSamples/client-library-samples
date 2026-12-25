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

// [START networksecurity_v1_securityprofilegroupservice_securityprofile_get]
import com.google.cloud.networksecurity.v1.GetSecurityProfileRequest;
import com.google.cloud.networksecurity.v1.SecurityProfile;
import com.google.cloud.networksecurity.v1.SecurityProfileGroupServiceClient;

public class GetSecurityProfile {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String securityProfileId = "example-security-profile-id";
    getSecurityProfile(projectId, locationId, securityProfileId);
  }

  public static void getSecurityProfile(
      String projectId, String locationId, String securityProfileId) throws Exception {
    try (SecurityProfileGroupServiceClient client = SecurityProfileGroupServiceClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/securityProfiles/%s",
              projectId, locationId, securityProfileId);

      GetSecurityProfileRequest request =
          GetSecurityProfileRequest.newBuilder().setName(name).build();

      SecurityProfile response = client.getSecurityProfile(request);
      System.out.println("Retrieved Security Profile: " + response.getName());
    }
  }
}
// [END networksecurity_v1_securityprofilegroupservice_securityprofile_get]