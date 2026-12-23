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

// [START networksecurity_v1_securityprofilegroupservice_securityprofilegroup_update]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.networksecurity.v1.SecurityProfileGroup;
import com.google.cloud.networksecurity.v1.SecurityProfileGroupServiceClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateSecurityProfileGroup {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String securityProfileGroupId = "example-security_profile_group_id";
    updateSecurityProfileGroup(projectId, locationId, securityProfileGroupId);
  }

  public static void updateSecurityProfileGroup(
      String projectId, String locationId, String securityProfileGroupId) throws Exception {
    try (SecurityProfileGroupServiceClient client = SecurityProfileGroupServiceClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/securityProfileGroups/%s",
              projectId, locationId, securityProfileGroupId);

      SecurityProfileGroup securityProfileGroup =
          SecurityProfileGroup.newBuilder()
              .setName(name)
              .setDescription("Updated security profile group description")
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      SecurityProfileGroup response =
          client.updateSecurityProfileGroupAsync(securityProfileGroup, updateMask).get(5, TimeUnit.MINUTES);
      System.out.println("Updated security profile group: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateSecurityProfileGroup request failed for security profile group "
              + securityProfileGroupId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      System.err.println(
          "Error: UpdateSecurityProfileGroup operation failed for security profile group "
              + securityProfileGroupId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END networksecurity_v1_securityprofilegroupservice_securityprofilegroup_update]