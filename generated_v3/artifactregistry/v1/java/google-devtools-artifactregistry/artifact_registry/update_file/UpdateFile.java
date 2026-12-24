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

// [START artifactregistry_v1_artifactregistry_file_update]
import com.google.api.gax.rpc.ApiException;
import com.google.devtools.artifactregistry.v1.ArtifactRegistryClient;
import com.google.devtools.artifactregistry.v1.File;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateFile {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String repositoryId = "example-repository-id";
    String fileId = "example-file-id";
    updateFile(projectId, locationId, repositoryId, fileId);
  }

  public static void updateFile(
      String projectId, String locationId, String repositoryId, String fileId) throws Exception {
    try (ArtifactRegistryClient client = ArtifactRegistryClient.create()) {
      FieldMask updateMask = FieldMask.newBuilder().addPaths("annotations").build();
      String fileName =
          String.format(
              "projects/%s/locations/%s/repositories/%s/files/%s",
              projectId, locationId, repositoryId, fileId);
      File file =
          File.newBuilder()
              .setName(fileName)
              .putAnnotations("status", "verified")
              .build();

      File updatedFile = client.updateFile(file, updateMask);
      System.out.println("Updated file: " + updatedFile.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateFile request failed for file "
              + fileId
              + " in repository "
              + repositoryId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create ArtifactRegistryClient: " + e.getMessage());
    }
  }
}
// [END artifactregistry_v1_artifactregistry_file_update]