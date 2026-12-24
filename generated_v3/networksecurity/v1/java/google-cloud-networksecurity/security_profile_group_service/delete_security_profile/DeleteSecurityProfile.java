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

// [START networksecurity_v1_securityprofilegroupservice_securityprofile_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.networksecurity.v1.SecurityProfileGroupServiceClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class DeleteSecurityProfile {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String securityProfileId = "example-security_profile_id";
    deleteSecurityProfile(projectId, locationId, securityProfileId);
  }

  public static void deleteSecurityProfile(
      String projectId, String locationId, String securityProfileId) throws Exception {
    try (SecurityProfileGroupServiceClient client = SecurityProfileGroupServiceClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/securityProfiles/%s",
              projectId, locationId, securityProfileId);

      // DeleteSecurityProfile is a long-running operation; wait for it to complete.
      client.deleteSecurityProfileAsync(name).get();
      System.out.println("Deleted security profile: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: DeleteSecurityProfile operation failed for security profile %s in project %s at location %s: %s",
              securityProfileId, projectId, locationId, e.getMessage()));
    } catch (InterruptedException | ExecutionException e) {
      System.err.println(
          String.format(
              "Error: DeleteSecurityProfile operation failed for security profile %s in project %s at location %s: %s",
              securityProfileId, projectId, locationId, e.getMessage()));
      if (e instanceof InterruptedException) {
        Thread.currentThread().interrupt();
      }
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to create SecurityProfileGroupServiceClient for project %s: %s",
              projectId, e.getMessage()));
    }
  }
}
// [END networksecurity_v1_securityprofilegroupservice_securityprofile_delete]