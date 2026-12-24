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

// [START infra-manager_v1_config_resourcechanges_list]
import com.google.cloud.config.v1.ConfigClient;
import com.google.cloud.config.v1.ResourceChange;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class ListResourceChanges {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String previewId = "example-preview_id";
    listResourceChanges(projectId, locationId, previewId);
  }

  /**
   * Lists resource changes for an Infrastructure Manager preview.
   *
   * @param projectId Google Cloud project ID where the preview exists.
   * @param locationId Google Cloud region where the preview exists.
   * @param previewId ID of the existing preview.
   * @throws Exception if the RPC call fails.
   */
  public static void listResourceChanges(String projectId, String locationId, String previewId)
      throws Exception {
    try (ConfigClient client = ConfigClient.create()) {
      String parent =
          String.format("projects/%s/locations/%s/previews/%s", projectId, locationId, previewId);

      for (ResourceChange resourceChange : client.listResourceChanges(parent).iterateAll()) {
        System.out.println("Name: " + resourceChange.getName());
        System.out.println("Intent: " + resourceChange.getIntent());
      }
    }
  }
}
// [END infra-manager_v1_config_resourcechanges_list]