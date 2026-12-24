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

// [START infra-manager_v1_config_preview_create]
import com.google.cloud.config.v1.ConfigClient;
import com.google.cloud.config.v1.CreatePreviewRequest;
import com.google.cloud.config.v1.Preview;
import com.google.cloud.config.v1.TerraformBlueprint;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class CreatePreview {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String previewId = "example-preview-id";
    String serviceAccount =
        "projects/example-project-id/serviceAccounts/example-sa@example-project-id.iam.gserviceaccount.com";
    createPreview(projectId, locationId, previewId, serviceAccount);
  }

  /** Creates an Infrastructure Manager preview from a Terraform blueprint in Cloud Storage. */
  public static void createPreview(
      String projectId, String locationId, String previewId, String serviceAccount)
      throws Exception {
    try (ConfigClient client = ConfigClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      String gcsSource =
          (previewId != null && !previewId.isEmpty())
              ? String.format("gs://%s-%s/terraform-source.tar.gz", projectId, previewId)
              : String.format("gs://%s-terraform-blueprint/terraform-source.tar.gz", projectId);

      Preview preview =
          Preview.newBuilder()
              .setServiceAccount(serviceAccount)
              .setTerraformBlueprint(
                  TerraformBlueprint.newBuilder().setGcsSource(gcsSource).build())
              .build();

      CreatePreviewRequest.Builder requestBuilder =
          CreatePreviewRequest.newBuilder().setParent(parent).setPreview(preview);
      if (previewId != null && !previewId.isEmpty()) {
        requestBuilder.setPreviewId(previewId);
      }

      // Initiate the operation and wait for completion.
      Preview response = client.createPreviewAsync(requestBuilder.build()).get(10, TimeUnit.MINUTES);

      System.out.println("Create time: " + response.getCreateTime());
      System.out.println("Preview created successfully: " + response.getName());
      System.out.println("Preview state: " + response.getState());
    }
  }
}
// [END infra-manager_v1_config_preview_create]