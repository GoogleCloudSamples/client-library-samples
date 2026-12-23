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

// [START auditmanager_v1_auditmanager_auditschedules_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.auditmanager.v1.AuditManagerClient;
import com.google.cloud.auditmanager.v1.AuditSchedule;
import com.google.cloud.auditmanager.v1.ListAuditSchedulesRequest;
import java.io.IOException;

public class ListAuditSchedules {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    listAuditSchedules(projectId, locationId);
  }

  public static void listAuditSchedules(String projectId, String locationId) throws Exception {
    try (AuditManagerClient client = AuditManagerClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      ListAuditSchedulesRequest request =
          ListAuditSchedulesRequest.newBuilder().setParent(parent).build();

      for (AuditSchedule auditSchedule : client.listAuditSchedules(request).iterateAll()) {
        System.out.println("Audit schedule: " + auditSchedule.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListAuditSchedules request failed for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println("Error: Failed to create AuditManagerClient: " + e.getMessage());
    }
  }
}
// [END auditmanager_v1_auditmanager_auditschedules_list]