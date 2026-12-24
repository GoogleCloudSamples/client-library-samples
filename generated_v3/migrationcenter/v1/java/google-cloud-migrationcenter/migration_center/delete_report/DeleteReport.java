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

// [START migrationcenter_v1_migrationcenter_report_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.migrationcenter.v1.MigrationCenterClient;
import com.google.cloud.migrationcenter.v1.ReportName;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class DeleteReport {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String reportConfigId = "example-report_config_id";
    String reportId = "example-report_id";
    deleteReport(projectId, locationId, reportConfigId, reportId);
  }

  public static void deleteReport(
      String projectId, String locationId, String reportConfigId, String reportId)
      throws Exception {
    try (MigrationCenterClient client = MigrationCenterClient.create()) {
      String name = ReportName.of(projectId, locationId, reportConfigId, reportId).toString();

      // DeleteReport is a long-running operation; wait for it to complete.
      client.deleteReportAsync(name).get();
      System.out.println("Report deleted successfully: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteReport request failed for report "
              + reportId
              + " in report config "
              + reportConfigId
              + ", project "
              + projectId
              + ", location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      System.err.println(
          "Error: DeleteReport operation was interrupted for report "
              + reportId
              + " in report config "
              + reportConfigId
              + ", project "
              + projectId
              + ", location "
              + locationId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (ExecutionException e) {
      System.err.println(
          "Error: DeleteReport operation failed to execute for report "
              + reportId
              + " in report config "
              + reportConfigId
              + ", project "
              + projectId
              + ", location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create MigrationCenterClient for project "
              + projectId
              + ", location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END migrationcenter_v1_migrationcenter_report_delete]