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

package com.google.cloud.translate.v3;

// [START translate_v3_translationservice_examples_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.translate.v3.Example;
import com.google.cloud.translate.v3.ListExamplesRequest;
import com.google.cloud.translate.v3.TranslationServiceClient;
import java.io.IOException;

public class ListExamples {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String datasetId = "example-dataset_id";
    listExamples(projectId, locationId, datasetId);
  }

  public static void listExamples(String projectId, String locationId, String datasetId)
      throws Exception {
    try (TranslationServiceClient client = TranslationServiceClient.create()) {
      String parent =
          String.format("projects/%s/locations/%s/datasets/%s", projectId, locationId, datasetId);
      ListExamplesRequest request = ListExamplesRequest.newBuilder().setParent(parent).build();

      for (Example example : client.listExamples(request).iterateAll()) {
        System.out.println("Example name: " + example.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListExamples request failed for dataset "
              + datasetId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END translate_v3_translationservice_examples_list]