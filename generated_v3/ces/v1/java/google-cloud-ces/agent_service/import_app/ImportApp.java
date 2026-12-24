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

// [START ces_v1_agentservice_import_app]
import com.google.cloud.ces.v1.AgentServiceClient;
import com.google.cloud.ces.v1.AgentServiceSettings;
import com.google.cloud.ces.v1.ImportAppRequest;
import com.google.cloud.ces.v1.ImportAppResponse;

public class ImportApp {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String gcsUri = "gs://example-bucket/example-app.zip";
    importApp(projectId, locationId, gcsUri);
  }

  /** Imports a CES app from a Cloud Storage archive. */
  public static void importApp(String projectId, String locationId, String gcsUri)
      throws Exception {
    AgentServiceSettings settings = AgentServiceSettings.newHttpJsonBuilder().build();

    try (AgentServiceClient client = AgentServiceClient.create(settings)) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      ImportAppRequest request =
          ImportAppRequest.newBuilder()
              .setParent(parent)
              .setGcsUri(gcsUri)
              .build();

      ImportAppResponse response = client.importAppAsync(request).get();
      System.out.println("App Name: " + response.getName());
    }
  }
}
// [END ces_v1_agentservice_import_app]