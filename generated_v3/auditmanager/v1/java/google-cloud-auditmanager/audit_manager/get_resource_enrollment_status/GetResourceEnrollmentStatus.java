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

package com.google.cloud.auditmanager.v1;

// [START auditmanager_v1_auditmanager_resourceenrollmentstatus_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.auditmanager.v1.AuditManagerClient;
import com.google.cloud.auditmanager.v1.GetResourceEnrollmentStatusRequest;
import com.google.cloud.auditmanager.v1.ResourceEnrollmentStatus;
import java.io.IOException;

public class GetResourceEnrollmentStatus {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String resourceEnrollmentStatusId = "example-resource_enrollment_status_id";
    getResourceEnrollmentStatus(projectId, locationId, resourceEnrollmentStatusId);
  }

  public static void getResourceEnrollmentStatus(
      String projectId, String locationId, String resourceEnrollmentStatusId) throws Exception {
    // Initialize the client using Application Default Credentials
    try (AuditManagerClient client = AuditManagerClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/resourceEnrollmentStatuses/%s",
              projectId, locationId, resourceEnrollmentStatusId);

      GetResourceEnrollmentStatusRequest request =
          GetResourceEnrollmentStatusRequest.newBuilder().setName(name).build();

      ResourceEnrollmentStatus response = client.getResourceEnrollmentStatus(request);
      System.out.println("Resource enrollment status retrieved: " + response.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetResourceEnrollmentStatus request failed for resource %s in location %s and"
                  + " project %s: %s",
              resourceEnrollmentStatusId, locationId, projectId, e.getMessage()));
    }
  }
}
// [END auditmanager_v1_auditmanager_resourceenrollmentstatus_get]