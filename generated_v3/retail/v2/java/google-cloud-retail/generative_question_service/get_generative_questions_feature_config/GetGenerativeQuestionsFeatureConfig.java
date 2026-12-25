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

// [START retail_v2_generativequestionservice_generativequestionsfeatureconfig_get]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2.GenerativeQuestionServiceClient;
import com.google.cloud.retail.v2.GenerativeQuestionsFeatureConfig;
import com.google.cloud.retail.v2.GetGenerativeQuestionsFeatureConfigRequest;

public class GetGenerativeQuestionsFeatureConfig {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String catalogId = "default_catalog";
    getGenerativeQuestionsFeatureConfig(projectId, locationId, catalogId);
  }

  public static void getGenerativeQuestionsFeatureConfig(
      String projectId, String locationId, String catalogId) throws Exception {
    try (GenerativeQuestionServiceClient client = GenerativeQuestionServiceClient.create()) {
      String catalog =
          String.format("projects/%s/locations/%s/catalogs/%s", projectId, locationId, catalogId);

      GetGenerativeQuestionsFeatureConfigRequest request =
          GetGenerativeQuestionsFeatureConfigRequest.newBuilder()
              .setCatalog(catalog)
              .build();

      GenerativeQuestionsFeatureConfig response =
          client.getGenerativeQuestionsFeatureConfig(request);

      System.out.println("Catalog: " + response.getCatalog());
      System.out.println("Feature enabled: " + response.getFeatureEnabled());
      System.out.println("Minimum products: " + response.getMinimumProducts());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetGenerativeQuestionsFeatureConfig request failed for catalog "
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
// [END retail_v2_generativequestionservice_generativequestionsfeatureconfig_get]