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

// [START networksecurity_v1_securityprofilegroupservice_securityprofiles_list]
import com.google.cloud.networksecurity.v1.ListSecurityProfilesRequest;
import com.google.cloud.networksecurity.v1.OrganizationSecurityProfileGroupServiceClient;
import com.google.cloud.networksecurity.v1.SecurityProfile;
import java.io.IOException;

public class ListSecurityProfiles {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listSecurityProfiles(projectId, locationId);
  }

  public static void listSecurityProfiles(String projectId, String locationId) throws IOException {
    try (OrganizationSecurityProfileGroupServiceClient client =
        OrganizationSecurityProfileGroupServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      ListSecurityProfilesRequest request =
          ListSecurityProfilesRequest.newBuilder().setParent(parent).build();
      for (SecurityProfile securityProfile : client.listSecurityProfiles(request).iterateAll()) {
        System.out.println("Security profile name: " + securityProfile.getName());
      }
    }
  }
}
// [END networksecurity_v1_securityprofilegroupservice_securityprofiles_list]