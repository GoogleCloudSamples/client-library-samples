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

package com.google.cloud.config.v1;

// [START infra-manager_v1_config_resourcechange_get]
import com.google.cloud.config.v1.ConfigClient;
import com.google.cloud.config.v1.ResourceChange;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class GetResourceChange {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String previewId = "example-preview_id";
    String resourceChangeId = "example-resource_change_id";
    getResourceChange(projectId, locationId, previewId, resourceChangeId);
  }

  public static void getResourceChange(
      String projectId, String locationId, String previewId, String resourceChangeId)
      throws Exception {
    // Initialize client that will be automatically closed at the end of the block.
    try (ConfigClient client = ConfigClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/previews/%s/resourceChanges/%s",
              projectId, locationId, previewId, resourceChangeId);

      ResourceChange resourceChange = client.getResourceChange(name);
      System.out.println("Resource change name: " + resourceChange.getName());
    }
  }
}
// [END infra-manager_v1_config_resourcechange_get]