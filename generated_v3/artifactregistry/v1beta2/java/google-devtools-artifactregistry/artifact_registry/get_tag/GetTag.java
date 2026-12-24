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

package com.google.cloud.artifactregistry.v1beta2;

// [START artifactregistry_v1beta2_artifactregistry_tag_get]
import com.google.devtools.artifactregistry.v1beta2.ArtifactRegistryClient;
import com.google.devtools.artifactregistry.v1beta2.GetTagRequest;
import com.google.devtools.artifactregistry.v1beta2.Tag;
import java.io.IOException;

public class GetTag {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String repositoryId = "example-repository-id";
    String packageId = "example-package-id";
    String tagId = "example-tag-id";
    getTag(projectId, locationId, repositoryId, packageId, tagId);
  }

  public static void getTag(
      String projectId, String locationId, String repositoryId, String packageId, String tagId)
      throws IOException {
    try (ArtifactRegistryClient client = ArtifactRegistryClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/repositories/%s/packages/%s/tags/%s",
              projectId, locationId, repositoryId, packageId, tagId);
      GetTagRequest request = GetTagRequest.newBuilder().setName(name).build();

      Tag response = client.getTag(request);
      System.out.println("Tag: " + response.getName());
      System.out.println("Version: " + response.getVersion());
    }
  }
}
// [END artifactregistry_v1beta2_artifactregistry_tag_get]