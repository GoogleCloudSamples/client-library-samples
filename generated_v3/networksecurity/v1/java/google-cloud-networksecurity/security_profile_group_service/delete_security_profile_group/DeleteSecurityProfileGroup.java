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

// [START networksecurity_v1_securityprofilegroupservice_securityprofilegroup_delete]
import com.google.cloud.networksecurity.v1.SecurityProfileGroupName;
import com.google.cloud.networksecurity.v1.SecurityProfileGroupServiceClient;

public class DeleteSecurityProfileGroup {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String securityProfileGroupId = "example-security-profile-group-id";
    deleteSecurityProfileGroup(projectId, locationId, securityProfileGroupId);
  }

  /** Deletes a security profile group in the specified project and location. */
  public static void deleteSecurityProfileGroup(
      String projectId, String locationId, String securityProfileGroupId) throws Exception {
    try (SecurityProfileGroupServiceClient client = SecurityProfileGroupServiceClient.create()) {
      String name =
          SecurityProfileGroupName.ofProjectLocationSecurityProfileGroupName(
                  projectId, locationId, securityProfileGroupId)
              .toString();
      // DeleteSecurityProfileGroup is a long-running operation; wait for it to complete.
      client.deleteSecurityProfileGroupAsync(name).get();
      System.out.println("Deleted security profile group: " + name);
    }
  }
}
// [END networksecurity_v1_securityprofilegroupservice_securityprofilegroup_delete]