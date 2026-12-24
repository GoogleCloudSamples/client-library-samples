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

// [START cloudasset_v1_assetservice_savedquery_delete]
import com.google.cloud.asset.v1.AssetServiceClient;
import java.io.IOException;

public class DeleteSavedQuery {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String savedQueryId = "example-saved-query-id";
    deleteSavedQuery(projectId, savedQueryId);
  }

  public static void deleteSavedQuery(String projectId, String savedQueryId) throws IOException {
    try (AssetServiceClient client = AssetServiceClient.create()) {
      String name = String.format("projects/%s/savedQueries/%s", projectId, savedQueryId);
      client.deleteSavedQuery(name);
      System.out.println("Deleted saved query: " + name);
    }
  }
}
// [END cloudasset_v1_assetservice_savedquery_delete]