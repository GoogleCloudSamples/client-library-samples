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

package com.google.cloud.cloudasset.v1;

// [START cloudasset_v1_assetservice_savedquery_update]
import com.google.cloud.asset.v1.AssetServiceClient;
import com.google.cloud.asset.v1.SavedQuery;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateSavedQuery {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String savedQueryId = "example-saved-query-id";
    updateSavedQuery(projectId, savedQueryId);
  }

  // Updates an existing saved query description using Cloud Asset Inventory.
  public static void updateSavedQuery(String projectId, String savedQueryId) throws IOException {
    try (AssetServiceClient client = AssetServiceClient.create()) {
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();
      SavedQuery savedQuery =
          SavedQuery.newBuilder()
              .setName(String.format("projects/%s/savedQueries/%s", projectId, savedQueryId))
              .setDescription("Updated description for the saved query")
              .build();

      SavedQuery response = client.updateSavedQuery(savedQuery, updateMask);
      System.out.println("Updated saved query: " + response.getName());
    }
  }
}
// [END cloudasset_v1_assetservice_savedquery_update]