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

// [START storageinsights_v1_storageinsights_reportconfigs_list]
import com.google.cloud.storageinsights.v1.ReportConfig;
import com.google.cloud.storageinsights.v1.StorageInsightsClient;

public class ListReportConfigs {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    listReportConfigs(projectId, locationId);
  }

  public static void listReportConfigs(String projectId, String locationId) throws Exception {
    try (StorageInsightsClient client = StorageInsightsClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      for (ReportConfig reportConfig : client.listReportConfigs(parent).iterateAll()) {
        System.out.println("Report config: " + reportConfig.getName());
      }
    }
  }
}
// [END storageinsights_v1_storageinsights_reportconfigs_list]