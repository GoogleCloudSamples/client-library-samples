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

// [START cloudasset_v1_assetservice_savedquery_create]
import com.google.api.gax.rpc.AlreadyExistsException;
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.asset.v1.AssetServiceClient;
import com.google.cloud.asset.v1.IamPolicyAnalysisQuery;
import com.google.cloud.asset.v1.SavedQuery;
import java.io.IOException;

public class CreateSavedQuery {

  public static void main(String[] args) throws Exception {
    String savedQueryId = "example-saved-query-id";
    String projectId = "example-project-id";
    createSavedQuery(savedQueryId, projectId);
  }

  public static void createSavedQuery(String savedQueryId, String projectId) throws Exception {
    try (AssetServiceClient client = AssetServiceClient.create()) {
      String parent = String.format("projects/%s", projectId);

      IamPolicyAnalysisQuery.AccessSelector accessSelector =
          IamPolicyAnalysisQuery.AccessSelector.newBuilder()
              .addRoles("roles/owner")
              .build();

      IamPolicyAnalysisQuery analysisQuery =
          IamPolicyAnalysisQuery.newBuilder()
              .setScope(parent)
              .setAccessSelector(accessSelector)
              .build();

      SavedQuery.QueryContent queryContent =
          SavedQuery.QueryContent.newBuilder()
              .setIamPolicyAnalysisQuery(analysisQuery)
              .build();

      SavedQuery savedQuery =
          SavedQuery.newBuilder()
              .setDescription("Saved query for IAM policy analysis")
              .setContent(queryContent)
              .build();

      SavedQuery response = client.createSavedQuery(parent, savedQuery, savedQueryId);
      System.out.println("Created saved query: " + response.getName());
    } catch (AlreadyExistsException e) {
      System.err.println("Error: Verify that the saved query ID is unique: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateSavedQuery request failed for query "
              + savedQueryId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create AssetServiceClient for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END cloudasset_v1_assetservice_savedquery_create]