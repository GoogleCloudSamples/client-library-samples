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

package com.google.cloud.apihub.v1;

// [START apihub_v1_runtimeprojectattachmentservice_runtimeprojectattachments_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.apihub.v1.RuntimeProjectAttachment;
import com.google.cloud.apihub.v1.RuntimeProjectAttachmentServiceClient;

public class ListRuntimeProjectAttachments {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listRuntimeProjectAttachments(projectId, locationId);
  }

  public static void listRuntimeProjectAttachments(String projectId, String locationId)
      throws Exception {
    try (RuntimeProjectAttachmentServiceClient client =
        RuntimeProjectAttachmentServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      for (RuntimeProjectAttachment attachment :
          client.listRuntimeProjectAttachments(parent).iterateAll()) {
        System.out.println("Attachment: " + attachment.getName());
        System.out.println("Runtime Project: " + attachment.getRuntimeProject());
      }
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: ListRuntimeProjectAttachments failed for project %s in location %s: %s",
              projectId, locationId, e.getMessage()));
    }
  }
}
// [END apihub_v1_runtimeprojectattachmentservice_runtimeprojectattachments_list]