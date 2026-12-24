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

package com.google.cloud.websecurityscanner.v1;

// [START websecurityscanner_v1_websecurityscanner_stop_scan_run]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.websecurityscanner.v1.ScanRun;
import com.google.cloud.websecurityscanner.v1.StopScanRunRequest;
import com.google.cloud.websecurityscanner.v1.WebSecurityScannerClient;
import java.io.IOException;

public class StopScanRun {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String scanConfigId = "example-scan_config_id";
    String scanRunId = "example-scan_run_id";
    stopScanRun(projectId, scanConfigId, scanRunId);
  }

  public static void stopScanRun(String projectId, String scanConfigId, String scanRunId)
      throws Exception {
    try (WebSecurityScannerClient client = WebSecurityScannerClient.create()) {
      String scanRunName =
          String.format(
              "projects/%s/scanConfigs/%s/scanRuns/%s", projectId, scanConfigId, scanRunId);
      StopScanRunRequest request =
          StopScanRunRequest.newBuilder().setName(scanRunName).build();

      ScanRun response = client.stopScanRun(request);
      System.out.println("Stopped scan run: " + response.getName());
      System.out.println("Execution state: " + response.getExecutionState());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the scan run exists and the IDs are correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: StopScanRun request failed for scan run "
              + scanRunId
              + " in scan config "
              + scanConfigId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END websecurityscanner_v1_websecurityscanner_stop_scan_run]