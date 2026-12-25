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

package com.google.cloud.retail.v2;

// [START retail_v2_generativequestionservice_generativequestionconfigs_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2.CatalogName;
import com.google.cloud.retail.v2.GenerativeQuestionConfig;
import com.google.cloud.retail.v2.GenerativeQuestionServiceClient;
import com.google.cloud.retail.v2.ListGenerativeQuestionConfigsRequest;
import com.google.cloud.retail.v2.ListGenerativeQuestionConfigsResponse;

public class ListGenerativeQuestionConfigs {

  public static void main(String[] args) throws Exception {
    // Provide the Google Cloud project ID.
    String projectId = "example-project-id";
    // Specify the Google Cloud location; Retail uses 'global'.
    String locationId = "global";
    // Provide the Retail catalog ID, typically 'default_catalog'.
    String catalogId = "default_catalog";

    listGenerativeQuestionConfigs(projectId, locationId, catalogId);
  }

  public static void listGenerativeQuestionConfigs(
      String projectId, String locationId, String catalogId) throws Exception {
    // Initialize the client using Application Default Credentials (ADC).
    try (GenerativeQuestionServiceClient client = GenerativeQuestionServiceClient.create()) {
      String parent = CatalogName.of(projectId, locationId, catalogId).toString();

      ListGenerativeQuestionConfigsRequest request =
          ListGenerativeQuestionConfigsRequest.newBuilder().setParent(parent).build();

      ListGenerativeQuestionConfigsResponse response =
          client.listGenerativeQuestionConfigs(request);

      for (GenerativeQuestionConfig config : response.getGenerativeQuestionConfigsList()) {
        System.out.println("Facet: " + config.getFacet());
        System.out.println("Final Question: " + config.getFinalQuestion());
        System.out.println("Allowed in Conversation: " + config.getAllowedInConversation());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListGenerativeQuestionConfigs request failed for catalog "
              + catalogId
              + " in project "
              + projectId
              + " at location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END retail_v2_generativequestionservice_generativequestionconfigs_list]