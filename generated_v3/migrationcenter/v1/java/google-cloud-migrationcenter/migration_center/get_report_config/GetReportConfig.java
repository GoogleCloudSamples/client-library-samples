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

package com.google.cloud.migrationcenter.v1;

// [START migrationcenter_v1_migrationcenter_reportconfig_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.migrationcenter.v1.MigrationCenterClient;
import com.google.cloud.migrationcenter.v1.ReportConfig;

public class GetReportConfig {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String reportConfigId = "example-report-config-id";
    getReportConfig(projectId, locationId, reportConfigId);
  }

  public static void getReportConfig(
      String projectId, String locationId, String reportConfigId) throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (MigrationCenterClient client = MigrationCenterClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/reportConfigs/%s", projectId, locationId, reportConfigId);

      ReportConfig response = client.getReportConfig(name);

      System.out.println("Retrieved report config: " + response.getName());
      System.out.println("Display name: " + response.getDisplayName());
      System.out.println("Description: " + response.getDescription());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetReportConfig request failed for report config %s in project %s and location %s: %s",
              reportConfigId, projectId, locationId, e.getMessage()));
    }
  }
}
// [END migrationcenter_v1_migrationcenter_reportconfig_get]