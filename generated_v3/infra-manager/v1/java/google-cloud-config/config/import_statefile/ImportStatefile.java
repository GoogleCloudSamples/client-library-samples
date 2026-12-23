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

// [START infra-manager_v1_config_import_statefile]
package com.google.cloud.config.v1;

import com.google.cloud.config.v1.ConfigClient;
import com.google.cloud.config.v1.ImportStatefileRequest;
import com.google.cloud.config.v1.Statefile;
import java.io.IOException;

public class ImportStatefile {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String deploymentId = "example-deployment-id";
    long lockId = 123456789L;
    importStatefile(projectId, locationId, deploymentId, lockId);
  }

  public static void importStatefile(
      String projectId, String locationId, String deploymentId, long lockId) throws IOException {
    try (ConfigClient client = ConfigClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/deployments/%s", projectId, locationId, deploymentId);

      ImportStatefileRequest request =
          ImportStatefileRequest.newBuilder()
              .setParent(parent)
              .setLockId(lockId)
              .build();

      Statefile response = client.importStatefile(request);
      System.out.println("Signed URI: " + response.getSignedUri());
    }
  }
}
// [END infra-manager_v1_config_import_statefile]