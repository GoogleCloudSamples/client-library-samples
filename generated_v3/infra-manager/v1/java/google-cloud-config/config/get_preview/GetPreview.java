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

// [START infra-manager_v1_config_preview_get]
import com.google.cloud.config.v1.ConfigClient;
import com.google.cloud.config.v1.GetPreviewRequest;
import com.google.cloud.config.v1.Preview;

public class GetPreview {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String previewId = "example-preview_id";
    getPreview(projectId, locationId, previewId);
  }

  /** Gets details about an Infrastructure Manager preview. */
  public static void getPreview(String projectId, String locationId, String previewId)
      throws Exception {
    try (ConfigClient client = ConfigClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/previews/%s", projectId, locationId, previewId);
      GetPreviewRequest request = GetPreviewRequest.newBuilder().setName(name).build();
      Preview preview = client.getPreview(request);
      System.out.println("Preview name: " + preview.getName());
      System.out.println("Preview state: " + preview.getState());
    }
  }
}
// [END infra-manager_v1_config_preview_get]