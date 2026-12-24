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

package com.google.devtools.artifactregistry.v1;

// [START artifactregistry_v1_artifactregistry_attachment_get]
import com.google.api.gax.rpc.ApiException;
import com.google.devtools.artifactregistry.v1.ArtifactRegistryClient;
import com.google.devtools.artifactregistry.v1.Attachment;
import com.google.devtools.artifactregistry.v1.AttachmentName;
import com.google.devtools.artifactregistry.v1.GetAttachmentRequest;

public class GetAttachment {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String repositoryId = "example-repository-id";
    String attachmentId = "example-attachment-id";
    getAttachment(projectId, locationId, repositoryId, attachmentId);
  }

  public static void getAttachment(
      String projectId, String locationId, String repositoryId, String attachmentId)
      throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (ArtifactRegistryClient client = ArtifactRegistryClient.create()) {
      String name =
          AttachmentName.of(projectId, locationId, repositoryId, attachmentId).toString();

      GetAttachmentRequest request = GetAttachmentRequest.newBuilder().setName(name).build();

      Attachment attachment = client.getAttachment(request);
      System.out.println("Retrieved attachment: " + attachment.getName());
      System.out.println("Target: " + attachment.getTarget());
      System.out.println("Type: " + attachment.getType());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetAttachment request failed for attachment "
              + attachmentId
              + " in repository "
              + repositoryId
              + ", location "
              + locationId
              + ", project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END artifactregistry_v1_artifactregistry_attachment_get]