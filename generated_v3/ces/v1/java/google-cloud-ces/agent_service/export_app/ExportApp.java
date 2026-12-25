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

package com.google.cloud.ces.v1;

// [START ces_v1_agentservice_export_app]
import com.google.cloud.ces.v1.AgentServiceClient;
import com.google.cloud.ces.v1.AppName;
import com.google.cloud.ces.v1.ExportAppRequest;
import com.google.cloud.ces.v1.ExportAppResponse;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class ExportApp {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String appId = "example-app-id";
    exportApp(projectId, locationId, appId);
  }

  public static void exportApp(String projectId, String locationId, String appId) throws Exception {
    try (AgentServiceClient client = AgentServiceClient.create()) {
      String name = AppName.of(projectId, locationId, appId).toString();
      ExportAppRequest.ExportFormat exportFormat = ExportAppRequest.ExportFormat.JSON;

      ExportAppRequest request =
          ExportAppRequest.newBuilder()
              .setName(name)
              .setExportFormat(exportFormat)
              .build();

      // Initiate the long-running export operation and wait for its completion
      ExportAppResponse response = client.exportAppAsync(request).get(5, TimeUnit.MINUTES);

      System.out.println("App exported successfully: " + response);
    }
  }
}
// [END ces_v1_agentservice_export_app]