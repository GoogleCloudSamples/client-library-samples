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

package com.google.cloud.osconfig.v1;

// [START osconfig_v1_osconfigzonalservice_ospolicyassignmentreports_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.osconfig.v1.ListOSPolicyAssignmentReportsRequest;
import com.google.cloud.osconfig.v1.OSPolicyAssignmentReport;
import com.google.cloud.osconfig.v1.OsConfigZonalServiceClient;
import java.io.IOException;

public class ListOsPolicyAssignmentReports {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1-a";
    listOsPolicyAssignmentReports(projectId, locationId);
  }

  public static void listOsPolicyAssignmentReports(String projectId, String locationId)
      throws Exception {
    try (OsConfigZonalServiceClient client = OsConfigZonalServiceClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/instances/-/osPolicyAssignments/-",
              projectId,
              locationId);
      ListOSPolicyAssignmentReportsRequest request =
          ListOSPolicyAssignmentReportsRequest.newBuilder().setParent(parent).build();

      for (OSPolicyAssignmentReport report :
          client.listOSPolicyAssignmentReports(request).iterateAll()) {
        System.out.println("OS Policy Assignment Report: " + report.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListOSPolicyAssignmentReports failed for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create OsConfigZonalServiceClient: " + e.getMessage());
    }
  }
}
// [END osconfig_v1_osconfigzonalservice_ospolicyassignmentreports_list]