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

// [START websecurityscanner_v1beta_websecurityscanner_stop_scan_run]
import com.google.cloud.websecurityscanner.v1beta.ScanRun;
import com.google.cloud.websecurityscanner.v1beta.StopScanRunRequest;
import com.google.cloud.websecurityscanner.v1beta.WebSecurityScannerClient;
import java.io.IOException;

public class StopScanRun {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String scanConfigId = "example-scan-config-id";
    String scanRunId = "example-scan-run-id";
    stopScanRun(projectId, scanConfigId, scanRunId);
  }

  public static void stopScanRun(String projectId, String scanConfigId, String scanRunId)
      throws Exception {
    try (WebSecurityScannerClient client = WebSecurityScannerClient.create()) {
      String name =
          String.format(
              "projects/%s/scanConfigs/%s/scanRuns/%s", projectId, scanConfigId, scanRunId);

      StopScanRunRequest request = StopScanRunRequest.newBuilder().setName(name).build();
      ScanRun response = client.stopScanRun(request);

      System.out.println("Scan run stopped: " + response.getName());
      System.out.println("Execution state: " + response.getExecutionState());
    }
  }
}
// [END websecurityscanner_v1beta_websecurityscanner_stop_scan_run]