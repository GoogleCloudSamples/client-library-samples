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

package com.google.cloud.retail.v2alpha;

// [START retail_v2alpha_generativequestionservice_generativequestionsfeatureconfig_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.retail.v2alpha.GenerativeQuestionServiceClient;
import com.google.cloud.retail.v2alpha.GenerativeQuestionsFeatureConfig;
import com.google.cloud.retail.v2alpha.GetGenerativeQuestionsFeatureConfigRequest;

public class GetGenerativeQuestionsFeatureConfig {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String catalogId = "example-catalog_id";
    getGenerativeQuestionsFeatureConfig(projectId, locationId, catalogId);
  }

  public static void getGenerativeQuestionsFeatureConfig(
      String projectId, String locationId, String catalogId) throws Exception {
    // Initialize the client using Application Default Credentials (ADC).
    try (GenerativeQuestionServiceClient client = GenerativeQuestionServiceClient.create()) {
      String catalog =
          String.format("projects/%s/locations/%s/catalogs/%s", projectId, locationId, catalogId);

      GetGenerativeQuestionsFeatureConfigRequest request =
          GetGenerativeQuestionsFeatureConfigRequest.newBuilder()
              .setCatalog(catalog)
              .build();

      GenerativeQuestionsFeatureConfig response =
          client.getGenerativeQuestionsFeatureConfig(request);

      System.out.println("Feature config catalog: " + response.getCatalog());
      System.out.println("Feature enabled: " + response.getFeatureEnabled());
      System.out.println("Minimum products: " + response.getMinimumProducts());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetGenerativeQuestionsFeatureConfig request failed for catalog %s in location %s, project %s: %s",
              catalogId, locationId, projectId, e.getMessage()));
    }
  }
}
// [END retail_v2alpha_generativequestionservice_generativequestionsfeatureconfig_get]