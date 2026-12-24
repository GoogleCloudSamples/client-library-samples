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

package com.google.cloud.websecurityscanner.v1beta;

// [START websecurityscanner_v1beta_websecurityscanner_findingtypestats_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.websecurityscanner.v1beta.FindingTypeStats;
import com.google.cloud.websecurityscanner.v1beta.ListFindingTypeStatsRequest;
import com.google.cloud.websecurityscanner.v1beta.ListFindingTypeStatsResponse;
import com.google.cloud.websecurityscanner.v1beta.WebSecurityScannerClient;
import java.io.IOException;

public class ListFindingTypeStats {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String scanConfigId = "example-scan-config-id";
    String scanRunId = "example-scan-run-id";
    listFindingTypeStats(projectId, scanConfigId, scanRunId);
  }

  public static void listFindingTypeStats(String projectId, String scanConfigId, String scanRunId)
      throws Exception {
    try (WebSecurityScannerClient client = WebSecurityScannerClient.create()) {
      String parent =
          String.format(
              "projects/%s/scanConfigs/%s/scanRuns/%s", projectId, scanConfigId, scanRunId);
      ListFindingTypeStatsRequest request =
          ListFindingTypeStatsRequest.newBuilder().setParent(parent).build();
      ListFindingTypeStatsResponse response = client.listFindingTypeStats(request);
      for (FindingTypeStats findingTypeStats : response.getFindingTypeStatsList()) {
        System.out.printf(
            "Finding type: %s, Count: %d%n",
            findingTypeStats.getFindingType(), findingTypeStats.getFindingCount());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListFindingTypeStats request failed for scan run "
              + scanRunId
              + " under scan config "
              + scanConfigId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END websecurityscanner_v1beta_websecurityscanner_findingtypestats_list]