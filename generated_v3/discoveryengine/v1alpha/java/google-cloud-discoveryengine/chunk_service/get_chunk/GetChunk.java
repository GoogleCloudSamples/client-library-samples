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

package com.google.cloud.discoveryengine.v1alpha;

// [START discoveryengine_v1alpha_chunkservice_chunk_get]
import com.google.cloud.discoveryengine.v1alpha.Chunk;
import com.google.cloud.discoveryengine.v1alpha.ChunkName;
import com.google.cloud.discoveryengine.v1alpha.ChunkServiceClient;
import com.google.cloud.discoveryengine.v1alpha.ChunkServiceSettings;
import com.google.cloud.discoveryengine.v1alpha.GetChunkRequest;
import java.io.IOException;

public class GetChunk {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String dataStoreId = "example-data-store-id";
    String branchId = "default_branch";
    String documentId = "example-document-id";
    String chunkId = "example-chunk-id";
    getChunk(projectId, locationId, dataStoreId, branchId, documentId, chunkId);
  }

  public static void getChunk(
      String projectId,
      String locationId,
      String dataStoreId,
      String branchId,
      String documentId,
      String chunkId)
      throws IOException {
    ChunkServiceSettings.Builder settingsBuilder = ChunkServiceSettings.newBuilder();
    if (!"global".equals(locationId)) {
      settingsBuilder.setEndpoint(locationId + "-discoveryengine.googleapis.com:443");
    }

    try (ChunkServiceClient client = ChunkServiceClient.create(settingsBuilder.build())) {
      String name =
          ChunkName.ofProjectLocationCollectionDataStoreBranchDocumentChunkName(
                  projectId,
                  locationId,
                  "default_collection",
                  dataStoreId,
                  branchId,
                  documentId,
                  chunkId)
              .toString();

      GetChunkRequest request = GetChunkRequest.newBuilder().setName(name).build();

      Chunk chunk = client.getChunk(request);

      System.out.println("Chunk Name: " + chunk.getName());
      System.out.println("Chunk Content: " + chunk.getContent());
    }
  }
}
// [END discoveryengine_v1alpha_chunkservice_chunk_get]