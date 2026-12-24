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

package com.google.cloud.storage.v2;

// [START storage_v2_storagecontrol_projectintelligenceconfig_get]
import com.google.storage.control.v2.IntelligenceConfig;
import com.google.storage.control.v2.StorageControlClient;
import java.io.IOException;

public class GetProjectIntelligenceConfig {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "global";
    getProjectIntelligenceConfig(projectId, locationId);
  }

  /** Retrieves the Storage Intelligence configuration for a project. */
  public static void getProjectIntelligenceConfig(String projectId, String locationId)
      throws IOException {
    // Initializes client with Application Default Credentials
    try (StorageControlClient client = StorageControlClient.create()) {
      String name =
          String.format("projects/%s/locations/%s/intelligenceConfig", projectId, locationId);

      IntelligenceConfig response = client.getProjectIntelligenceConfig(name);
      System.out.println("Resource ID: " + response.getName());
      System.out.println("Edition Config: " + response.getEditionConfig());
    }
  }
}
// [END storage_v2_storagecontrol_projectintelligenceconfig_get]