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

// [START auditmanager_v1_auditmanager_enroll_resource]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.auditmanager.v1.AuditManagerClient;
import com.google.cloud.auditmanager.v1.EnrollResourceRequest;
import com.google.cloud.auditmanager.v1.EnrollResourceRequest.EligibleDestination;
import com.google.cloud.auditmanager.v1.Enrollment;
import java.io.IOException;

public class EnrollResource {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String bucketId = "example-bucket-id";
    enrollResource(projectId, locationId, bucketId);
  }

  public static void enrollResource(String projectId, String locationId, String bucketId)
      throws IOException {
    try (AuditManagerClient client = AuditManagerClient.create()) {
      EligibleDestination destinations =
          EligibleDestination.newBuilder().setEligibleGcsBucket("gs://" + bucketId).build();
      String scope = String.format("projects/%s/locations/%s", projectId, locationId);

      EnrollResourceRequest request =
          EnrollResourceRequest.newBuilder()
              .setScope(scope)
              .addDestinations(destinations)
              .build();

      Enrollment response = client.enrollResource(request);
      System.out.println("Resource enrolled successfully: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: EnrollResource request failed for project "
              + projectId
              + " at location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END auditmanager_v1_auditmanager_enroll_resource]