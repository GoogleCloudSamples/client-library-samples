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

package com.google.cloud.storageinsights.v1;

// [START storageinsights_v1_storageinsights_reportdetails_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.storageinsights.v1.ReportDetail;
import com.google.cloud.storageinsights.v1.StorageInsightsClient;

public class ListReportDetails {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String reportConfigId = "example-report_config_id";
    listReportDetails(projectId, locationId, reportConfigId);
  }

  public static void listReportDetails(String projectId, String locationId, String reportConfigId)
      throws Exception {
    try (StorageInsightsClient client = StorageInsightsClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/reportConfigs/%s", projectId, locationId, reportConfigId);

      for (ReportDetail reportDetail : client.listReportDetails(parent).iterateAll()) {
        System.out.println("Report detail: " + reportDetail.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListReportDetails request failed for report config "
              + reportConfigId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END storageinsights_v1_storageinsights_reportdetails_list]