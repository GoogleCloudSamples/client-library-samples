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

// [START artifactregistry_v1beta2_artifactregistry_files_list]
import com.google.devtools.artifactregistry.v1beta2.ArtifactRegistryClient;
import com.google.devtools.artifactregistry.v1beta2.File;
import java.io.IOException;

public class ListFiles {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String repositoryId = "example-repository-id";
    listFiles(projectId, locationId, repositoryId);
  }

  public static void listFiles(String projectId, String locationId, String repositoryId)
      throws IOException {
    try (ArtifactRegistryClient client = ArtifactRegistryClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/repositories/%s", projectId, locationId, repositoryId);

      for (File file : client.listFiles(parent).iterateAll()) {
        System.out.println("File name: " + file.getName());
        System.out.println("Size: " + file.getSizeBytes() + " bytes");
        System.out.println("Create time: " + file.getCreateTime());
      }
    }
  }
}
// [END artifactregistry_v1beta2_artifactregistry_files_list]