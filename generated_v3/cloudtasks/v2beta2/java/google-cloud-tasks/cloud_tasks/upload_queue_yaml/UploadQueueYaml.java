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

package com.google.cloud.tasks.v2beta2;

// [START cloudtasks_v2beta2_cloudtasks_upload_queue_yaml]
import com.google.api.HttpBody;
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.tasks.v2beta2.CloudTasksClient;
import com.google.cloud.tasks.v2beta2.UploadQueueYamlRequest;
import com.google.protobuf.ByteString;

public class UploadQueueYaml {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    uploadQueueYaml(projectId);
  }

  public static void uploadQueueYaml(String projectId) throws Exception {
    try (CloudTasksClient client = CloudTasksClient.create()) {
      // Define the queue configuration in YAML format.
      String yamlContent = "queue:\n- name: demo-queue\n  rate: 5/s\n";
      HttpBody httpBody =
          HttpBody.newBuilder()
              .setContentType("application/x-yaml")
              .setData(ByteString.copyFromUtf8(yamlContent))
              .build();

      UploadQueueYamlRequest request =
          UploadQueueYamlRequest.newBuilder()
              .setAppId(projectId)
              .setHttpBody(httpBody)
              .build();

      client.uploadQueueYaml(request);
      System.out.println("Queue YAML configuration uploaded successfully for project: " + projectId);
    } catch (ApiException e) {
      System.err.println(
          "Error: UploadQueueYaml request failed for project " + projectId + ": " + e.getMessage());
    }
  }
}
// [END cloudtasks_v2beta2_cloudtasks_upload_queue_yaml]