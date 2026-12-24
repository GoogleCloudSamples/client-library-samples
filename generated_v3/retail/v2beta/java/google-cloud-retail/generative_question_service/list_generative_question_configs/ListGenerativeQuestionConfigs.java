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

package com.google.cloud.retail.v2beta;

// [START retail_v2beta_generativequestionservice_generativequestionconfigs_list]
import com.google.api.gax.rpc.ApiException;
import java.io.IOException;

public class ListGenerativeQuestionConfigs {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String catalogId = "example-catalog-id";
    listGenerativeQuestionConfigs(projectId, locationId, catalogId);
  }

  public static void listGenerativeQuestionConfigs(
      String projectId, String locationId, String catalogId) throws Exception {
    try (GenerativeQuestionServiceClient client = GenerativeQuestionServiceClient.create()) {
      String parent =
          String.format("projects/%s/locations/%s/catalogs/%s", projectId, locationId, catalogId);

      ListGenerativeQuestionConfigsRequest request =
          ListGenerativeQuestionConfigsRequest.newBuilder().setParent(parent).build();

      ListGenerativeQuestionConfigsResponse response =
          client.listGenerativeQuestionConfigs(request);

      System.out.printf(
          "Retrieved %d generative question config(s):%n",
          response.getGenerativeQuestionConfigsCount());
      for (GenerativeQuestionConfig config : response.getGenerativeQuestionConfigsList()) {
        System.out.println("Facet: " + config.getFacet());
        System.out.println("Final Question: " + config.getFinalQuestion());
        System.out.println("Allowed in Conversation: " + config.getAllowedInConversation());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListGenerativeQuestionConfigs request failed for catalog "
              + catalogId
              + " in location "
              + locationId
              + " under project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to initialize GenerativeQuestionServiceClient: " + e.getMessage());
    }
  }
}
// [END retail_v2beta_generativequestionservice_generativequestionconfigs_list]