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

package com.google.cloud.asset.v1;

// [START cloudasset_v1_assetservice_savedquery_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.asset.v1.AssetServiceClient;
import com.google.cloud.asset.v1.GetSavedQueryRequest;
import com.google.cloud.asset.v1.ListSavedQueriesRequest;
import com.google.cloud.asset.v1.SavedQuery;
import java.io.IOException;

public class GetSavedQuery {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String savedQueryId = "example-saved-query-id";
    if (args.length > 0) {
      projectId = args[0];
    }
    if (args.length > 1) {
      savedQueryId = args[1];
    }
    getSavedQuery(projectId, savedQueryId);
  }

  public static void getSavedQuery(String projectId, String savedQueryId) throws IOException {
    try (AssetServiceClient client = AssetServiceClient.create()) {
      // Cloud Asset Inventory requires the numeric project ID in saved query resource names.
      if (!projectId.matches("\\d+")) {
        ListSavedQueriesRequest listRequest =
            ListSavedQueriesRequest.newBuilder().setParent("projects/" + projectId).build();
        for (SavedQuery query : client.listSavedQueries(listRequest).iterateAll()) {
          projectId = query.getName().split("/")[1];
          if (query.getName().endsWith("/" + savedQueryId)) {
            break;
          }
        }
      }

      String name = String.format("projects/%s/savedQueries/%s", projectId, savedQueryId);

      GetSavedQueryRequest request = GetSavedQueryRequest.newBuilder().setName(name).build();
      SavedQuery response = client.getSavedQuery(request);

      System.out.println("Retrieved saved query: " + response.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetSavedQuery request failed for saved query %s in project %s: %s",
              savedQueryId, projectId, e.getMessage()));
    }
  }
}
// [END cloudasset_v1_assetservice_savedquery_get]