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

package com.google.cloud.cloudbuild.v1;

// [START cloudbuild_v1_cloudbuild_buildtrigger_update]
import com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient;
import com.google.cloudbuild.v1.BuildTrigger;
import com.google.cloudbuild.v1.UpdateBuildTriggerRequest;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateBuildTrigger {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String triggerId = "example-trigger-id";
    updateBuildTrigger(projectId, triggerId);
  }

  public static void updateBuildTrigger(String projectId, String triggerId) throws IOException {
    // Initialize the client. Reuse the client across requests where possible.
    try (CloudBuildClient client = CloudBuildClient.create()) {
      BuildTrigger existingTrigger = client.getBuildTrigger(projectId, triggerId);
      BuildTrigger trigger =
          existingTrigger.toBuilder()
              .setDescription("Updated description for build trigger")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      UpdateBuildTriggerRequest request =
          UpdateBuildTriggerRequest.newBuilder()
              .setProjectId(projectId)
              .setTriggerId(triggerId)
              .setTrigger(trigger)
              .setUpdateMask(updateMask)
              .build();

      BuildTrigger response = client.updateBuildTrigger(request);
      System.out.println("Updated build trigger: " + response.getId());
    }
  }
}
// [END cloudbuild_v1_cloudbuild_buildtrigger_update]