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

// [START migrationcenter_v1_migrationcenter_report_get]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.migrationcenter.v1.GetReportRequest;
import com.google.cloud.migrationcenter.v1.MigrationCenterClient;
import com.google.cloud.migrationcenter.v1.Report;
import com.google.cloud.migrationcenter.v1.ReportName;
import java.io.IOException;

public class GetReport {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String reportConfigId = "example-report_config_id";
    String reportId = "example-report_id";
    getReport(projectId, locationId, reportConfigId, reportId);
  }

  public static void getReport(
      String projectId, String locationId, String reportConfigId, String reportId)
      throws Exception {
    try (MigrationCenterClient client = MigrationCenterClient.create()) {
      String name = ReportName.of(projectId, locationId, reportConfigId, reportId).toString();

      GetReportRequest request = GetReportRequest.newBuilder().setName(name).build();
      Report report = client.getReport(request);

      System.out.println("Retrieved report: " + report.getName());
      System.out.println("Report state: " + report.getState());
      System.out.println("Report description: " + report.getDescription());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetReport request failed for report "
              + reportId
              + " in report config "
              + reportConfigId
              + ", location "
              + locationId
              + ", project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END migrationcenter_v1_migrationcenter_report_get]