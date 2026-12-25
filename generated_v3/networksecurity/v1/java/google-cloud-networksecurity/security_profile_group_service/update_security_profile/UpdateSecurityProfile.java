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

// [START networksecurity_v1_securityprofilegroupservice_securityprofile_update]
import com.google.api.gax.rpc.ApiException;
import com.google.protobuf.FieldMask;
import java.util.concurrent.ExecutionException;

public class UpdateSecurityProfile {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String securityProfileId = "example-security_profile_id";
    updateSecurityProfile(projectId, locationId, securityProfileId);
  }

  public static void updateSecurityProfile(
      String projectId, String locationId, String securityProfileId) throws Exception {
    try (SecurityProfileGroupServiceClient client = SecurityProfileGroupServiceClient.create()) {
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();
      SecurityProfile securityProfile =
          SecurityProfile.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/locations/%s/securityProfiles/%s",
                      projectId, locationId, securityProfileId))
              .setDescription("Updated security profile description")
              .build();

      // UpdateSecurityProfile is a long-running operation; wait for it to complete.
      SecurityProfile response =
          client.updateSecurityProfileAsync(securityProfile, updateMask).get();
      System.out.println("Updated security profile: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: UpdateSecurityProfile request failed for security profile %s in project %s"
                  + " and location %s: %s",
              securityProfileId, projectId, locationId, e.getMessage()));
    } catch (ExecutionException e) {
      System.err.println(
          String.format(
              "Error: UpdateSecurityProfile operation failed for security profile %s in project %s"
                  + " and location %s: %s",
              securityProfileId, projectId, locationId, e.getMessage()));
    } catch (InterruptedException e) {
      System.err.println(
          String.format(
              "Error: UpdateSecurityProfile operation interrupted for security profile %s in project %s"
                  + " and location %s: %s",
              securityProfileId, projectId, locationId, e.getMessage()));
      Thread.currentThread().interrupt();
    }
  }
}
// [END networksecurity_v1_securityprofilegroupservice_securityprofile_update]