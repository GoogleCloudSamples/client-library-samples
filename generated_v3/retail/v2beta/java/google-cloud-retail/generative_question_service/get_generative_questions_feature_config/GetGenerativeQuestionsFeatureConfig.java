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

// [START retail_v2beta_generativequestionservice_generativequestionsfeatureconfig_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.retail.v2beta.CatalogName;
import com.google.cloud.retail.v2beta.GenerativeQuestionServiceClient;
import com.google.cloud.retail.v2beta.GenerativeQuestionsFeatureConfig;
import com.google.cloud.retail.v2beta.GetGenerativeQuestionsFeatureConfigRequest;

public class GetGenerativeQuestionsFeatureConfig {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String catalogId = "example-catalog-id";
    getGenerativeQuestionsFeatureConfig(projectId, locationId, catalogId);
  }

  public static void getGenerativeQuestionsFeatureConfig(
      String projectId, String locationId, String catalogId) throws Exception {
    try (GenerativeQuestionServiceClient client = GenerativeQuestionServiceClient.create()) {
      String catalog = CatalogName.of(projectId, locationId, catalogId).toString();
      GetGenerativeQuestionsFeatureConfigRequest request =
          GetGenerativeQuestionsFeatureConfigRequest.newBuilder().setCatalog(catalog).build();

      GenerativeQuestionsFeatureConfig response =
          client.getGenerativeQuestionsFeatureConfig(request);

      System.out.println("Catalog: " + response.getCatalog());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the catalog exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetGenerativeQuestionsFeatureConfig request failed for catalog "
              + catalogId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END retail_v2beta_generativequestionservice_generativequestionsfeatureconfig_get]