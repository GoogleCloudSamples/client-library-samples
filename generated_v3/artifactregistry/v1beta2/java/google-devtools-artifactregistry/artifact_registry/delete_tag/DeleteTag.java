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

package com.google.devtools.artifactregistry.v1beta2;

// [START artifactregistry_v1beta2_artifactregistry_tag_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.devtools.artifactregistry.v1beta2.ArtifactRegistryClient;
import com.google.devtools.artifactregistry.v1beta2.DeleteTagRequest;

public class DeleteTag {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String repositoryId = "example-repository-id";
    String packageId = "example-package-id";
    String tagId = "example-tag-id";
    deleteTag(projectId, locationId, repositoryId, packageId, tagId);
  }

  public static void deleteTag(
      String projectId, String locationId, String repositoryId, String packageId, String tagId)
      throws Exception {
    try (ArtifactRegistryClient client = ArtifactRegistryClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/repositories/%s/packages/%s/tags/%s",
              projectId, locationId, repositoryId, packageId, tagId);
      DeleteTagRequest request = DeleteTagRequest.newBuilder().setName(name).build();

      client.deleteTag(request);
      System.out.println("Deleted tag: " + tagId);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteTag request failed for tag "
              + tagId
              + " in repository "
              + repositoryId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END artifactregistry_v1beta2_artifactregistry_tag_delete]