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

// [START cloudasset_v1_assetservice_savedqueries_list]
package com.google.cloud.cloudasset.v1;

import com.google.cloud.asset.v1.AssetServiceClient;
import com.google.cloud.asset.v1.SavedQuery;
import java.io.IOException;

public class ListSavedQueries {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    listSavedQueries(projectId);
  }

  public static void listSavedQueries(String projectId) throws IOException {
    try (AssetServiceClient client = AssetServiceClient.create()) {
      String parent = String.format("projects/%s", projectId);

      for (SavedQuery savedQuery : client.listSavedQueries(parent).iterateAll()) {
        System.out.println("Saved query name: " + savedQuery.getName());
        System.out.println("Description: " + savedQuery.getDescription());
      }
    }
  }
}
// [END cloudasset_v1_assetservice_savedqueries_list]